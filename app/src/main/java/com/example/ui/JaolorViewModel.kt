package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.JaolorRepository
import com.example.data.ScamTipsCatalog
import com.example.data.local.EmergencyContactEntity
import com.example.data.local.JaolorDatabase
import com.example.data.local.NotificationAlertEntity
import com.example.data.local.RecordType
import com.example.data.local.ScamRecordEntity
import com.example.data.local.UserPreferences
import com.example.data.local.UserPreferencesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class MainTab(val route: String) {
    HOME("home"),
    CHECK("check"),
    TIPS("tips"),
    EMERGENCY("emergency"),
    ACCOUNT("account")
}

enum class CheckTabMode {
    PHONE,
    BANK
}

enum class CallSimulationMode {
    INCOMING_UNKNOWN,
    ACTIVE_HEART_RATE,
    ACTIVE_BREATHING
}

enum class WatchPreviewState {
    WATCHING,
    HIGH_HEART_RATE,
    FAST_BREATHING,
    SOS_COUNTDOWN
}

data class CheckFormState(
    val mode: CheckTabMode = CheckTabMode.PHONE,
    val phoneQuery: String = "081-234-5678",
    val bankQuery: String = "123-4-56789-0",
    val selectedBank: String = ScamTipsCatalog.thaiBanks.first(),
    val phoneResult: ScamRecordEntity? = null,
    val bankResult: ScamRecordEntity? = null,
    val statusMessage: String? = null
)

data class JaolorUiState(
    val preferences: UserPreferences = UserPreferences(),
    val scamRecords: List<ScamRecordEntity> = emptyList(),
    val emergencyContacts: List<EmergencyContactEntity> = emptyList(),
    val notifications: List<NotificationAlertEntity> = emptyList(),
    val checkForm: CheckFormState = CheckFormState(),
    val checkedEmergencySteps: Set<Int> = emptySet(),
    val activeCallSimulation: CallSimulationMode? = null,
    val watchPreviewState: WatchPreviewState = WatchPreviewState.WATCHING,
    val isSignedOutNotice: Boolean = false
)

class JaolorViewModel(application: Application) : AndroidViewModel(application) {
    private val database = JaolorDatabase.getInstance(application)
    private val repository = JaolorRepository(
        scamRecordDao = database.scamRecordDao(),
        emergencyContactDao = database.emergencyContactDao(),
        notificationAlertDao = database.notificationAlertDao(),
        preferencesRepository = UserPreferencesRepository(application)
    )

    private val checkFormFlow = MutableStateFlow(CheckFormState())
    private val checkedStepsFlow = MutableStateFlow<Set<Int>>(emptySet())
    private val callSimFlow = MutableStateFlow<CallSimulationMode?>(null)
    private val watchPreviewFlow = MutableStateFlow(WatchPreviewState.WATCHING)
    private val signedOutFlow = MutableStateFlow(false)

    private val coreDataFlow = combine(
        repository.userPreferences,
        repository.allScamRecords,
        repository.emergencyContacts,
        repository.notifications
    ) { prefs, records, contacts, alerts ->
        CoreDataBundle(prefs, records, contacts, alerts)
    }

    private val uiInteractionFlow = combine(
        checkFormFlow,
        checkedStepsFlow,
        callSimFlow,
        watchPreviewFlow,
        signedOutFlow
    ) { checkForm, checkedSteps, callSim, watchState, signedOut ->
        InteractionBundle(checkForm, checkedSteps, callSim, watchState, signedOut)
    }

    val uiState: StateFlow<JaolorUiState> = combine(
        coreDataFlow,
        uiInteractionFlow
    ) { core, interaction ->
        JaolorUiState(
            preferences = core.prefs,
            scamRecords = core.records,
            emergencyContacts = core.contacts,
            notifications = core.alerts,
            checkForm = interaction.checkForm,
            checkedEmergencySteps = interaction.checkedSteps,
            activeCallSimulation = interaction.callSim,
            watchPreviewState = interaction.watchState,
            isSignedOutNotice = interaction.signedOut
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = JaolorUiState()
    )

    init {
        viewModelScope.launch {
            repository.ensureSeedData()
            // Preload initial example check results matching Brand Sheet Pages 3 & 4
            val initialPhone = repository.lookupPhone("081-234-5678")
            val initialBank = repository.lookupBankAccount("ธนาคารกสิกรไทย", "123-4-56789-0")
            checkFormFlow.update {
                it.copy(
                    phoneResult = initialPhone,
                    bankResult = initialBank
                )
            }
        }
    }

    fun selectCheckMode(mode: CheckTabMode) {
        checkFormFlow.update { it.copy(mode = mode, statusMessage = null) }
    }

    fun updatePhoneQuery(query: String) {
        checkFormFlow.update { it.copy(phoneQuery = query, statusMessage = null) }
    }

    fun updateBankQuery(query: String) {
        checkFormFlow.update { it.copy(bankQuery = query, statusMessage = null) }
    }

    fun selectBank(bankName: String) {
        checkFormFlow.update { it.copy(selectedBank = bankName, statusMessage = null) }
    }

    fun quickCheckFromHome(query: String) {
        val digits = JaolorRepository.normalizeDigits(query)
        val looksLikePhone = digits.startsWith("0") && digits.length in 9..10
        val mode = if (looksLikePhone || digits.isEmpty()) CheckTabMode.PHONE else CheckTabMode.BANK
        checkFormFlow.update {
            if (mode == CheckTabMode.PHONE) {
                it.copy(mode = mode, phoneQuery = query.ifBlank { it.phoneQuery }, statusMessage = null)
            } else {
                it.copy(mode = mode, bankQuery = query, statusMessage = null)
            }
        }
        if (digits.isNotEmpty()) {
            performCheck(mode)
        }
    }

    fun performCheck(modeOverride: CheckTabMode? = null) {
        val current = checkFormFlow.value
        val activeMode = modeOverride ?: current.mode
        viewModelScope.launch {
            if (activeMode == CheckTabMode.PHONE) {
                val digits = JaolorRepository.normalizeDigits(current.phoneQuery)
                if (digits.length < 4) {
                    checkFormFlow.update { it.copy(statusMessage = "กรุณากรอกเบอร์โทรอย่างน้อย 4 หลัก") }
                    return@launch
                }
                val result = repository.lookupPhone(current.phoneQuery)
                checkFormFlow.update {
                    it.copy(
                        phoneQuery = result.displayNumber,
                        phoneResult = result,
                        statusMessage = null
                    )
                }
            } else {
                val digits = JaolorRepository.normalizeDigits(current.bankQuery)
                if (digits.length < 4) {
                    checkFormFlow.update { it.copy(statusMessage = "กรุณากรอกเลขบัญชีอย่างน้อย 4 หลัก") }
                    return@launch
                }
                val result = repository.lookupBankAccount(current.selectedBank, current.bankQuery)
                checkFormFlow.update {
                    it.copy(
                        bankQuery = result.displayNumber,
                        bankResult = result,
                        statusMessage = null
                    )
                }
            }
        }
    }

    fun reportCurrentCheckItem(pattern: String) {
        val current = checkFormFlow.value
        viewModelScope.launch {
            if (current.mode == CheckTabMode.PHONE) {
                val digits = JaolorRepository.normalizeDigits(current.phoneQuery)
                if (digits.length < 4) return@launch
                val updated = repository.reportScam(
                    recordType = RecordType.PHONE,
                    rawInput = current.phoneQuery,
                    bankName = "",
                    pattern = pattern
                )
                checkFormFlow.update {
                    it.copy(
                        phoneResult = updated,
                        statusMessage = "รายงานเบอร์ ${updated.displayNumber} เรียบร้อยแล้ว ขอบคุณที่ช่วยปกป้องคนอื่นเด้อ!"
                    )
                }
            } else {
                val digits = JaolorRepository.normalizeDigits(current.bankQuery)
                if (digits.length < 4) return@launch
                val updated = repository.reportScam(
                    recordType = RecordType.BANK,
                    rawInput = current.bankQuery,
                    bankName = current.selectedBank,
                    pattern = pattern
                )
                checkFormFlow.update {
                    it.copy(
                        bankResult = updated,
                        statusMessage = "รายงานบัญชี ${updated.displayNumber} เรียบร้อยแล้ว ขอบคุณที่ช่วยปกป้องคนอื่นเด้อ!"
                    )
                }
            }
        }
    }

    fun clearStatusMessage() {
        checkFormFlow.update { it.copy(statusMessage = null) }
    }

    fun toggleEmergencyStep(stepNumber: Int) {
        checkedStepsFlow.update { current ->
            if (stepNumber in current) current - stepNumber else current + stepNumber
        }
    }

    fun addEmergencyContact(name: String, phone: String) {
        if (name.isBlank() || phone.isBlank()) return
        viewModelScope.launch {
            repository.addEmergencyContact(name, phone)
        }
    }

    fun removeEmergencyContact(id: Int) {
        viewModelScope.launch {
            repository.deleteEmergencyContact(id)
        }
    }

    fun markNotificationsRead() {
        viewModelScope.launch {
            repository.markAllNotificationsRead()
        }
    }

    fun activatePremium(enabled: Boolean) {
        viewModelScope.launch {
            repository.setPremium(enabled)
        }
    }

    fun toggleWatchConnected() {
        val next = !uiState.value.preferences.isWatchConnected
        viewModelScope.launch {
            repository.setWatchConnected(next)
        }
    }

    fun setWatchVibrate(enabled: Boolean) {
        viewModelScope.launch { repository.setWatchVibrate(enabled) }
    }

    fun setWatchUnknownOnly(enabled: Boolean) {
        viewModelScope.launch { repository.setWatchUnknownOnly(enabled) }
    }

    fun setPhoneAlertSound(enabled: Boolean) {
        viewModelScope.launch { repository.setPhoneAlertSound(enabled) }
    }

    fun setNotificationsEnabled(enabled: Boolean) {
        viewModelScope.launch { repository.setNotificationsEnabled(enabled) }
    }

    fun startCallSimulation(mode: CallSimulationMode) {
        callSimFlow.value = mode
    }

    fun dismissCallSimulation() {
        callSimFlow.value = null
    }

    fun selectWatchPreviewState(state: WatchPreviewState) {
        watchPreviewFlow.value = state
    }

    fun triggerSignOutDemo() {
        signedOutFlow.value = true
    }

    fun clearSignOutNotice() {
        signedOutFlow.value = false
    }

    private data class CoreDataBundle(
        val prefs: UserPreferences,
        val records: List<ScamRecordEntity>,
        val contacts: List<EmergencyContactEntity>,
        val alerts: List<NotificationAlertEntity>
    )

    private data class InteractionBundle(
        val checkForm: CheckFormState,
        val checkedSteps: Set<Int>,
        val callSim: CallSimulationMode?,
        val watchState: WatchPreviewState,
        val signedOut: Boolean
    )
}
