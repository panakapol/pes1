package com.example

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.CallSimulationMode
import com.example.ui.JaolorViewModel
import com.example.ui.MainTab
import com.example.ui.components.JaolorBottomNavBar
import com.example.ui.screens.AccountScreen
import com.example.ui.screens.CallGuardScreen
import com.example.ui.screens.CheckScreen
import com.example.ui.screens.EmergencyScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.PackageScreen
import com.example.ui.screens.PremiumSuccessScreen
import com.example.ui.screens.SmartwatchScreen
import com.example.ui.screens.TipsScreen
import com.example.ui.theme.JaolorKhoiTheme
import com.example.ui.theme.LocalJaolorColors

private enum class SubDestination {
    SMARTWATCH,
    PACKAGE,
    PREMIUM_SUCCESS
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        )
        setContent {
            JaolorKhoiTheme {
                JaolorKhoiApp()
            }
        }
    }
}

@Composable
fun JaolorKhoiApp(
    viewModel: JaolorViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val colors = LocalJaolorColors.current
    var currentTab by rememberSaveable { mutableStateOf(MainTab.HOME) }
    var activeSubDestination by rememberSaveable { mutableStateOf<SubDestination?>(null) }
    var autoOpenAddEmergencyContact by rememberSaveable { mutableStateOf(false) }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 700.dp

        Box(modifier = Modifier.fillMaxSize()) {
            Row(modifier = Modifier.fillMaxSize()) {
                if (useNavigationRail) {
                    JaolorNavigationRail(
                        currentTab = currentTab,
                        onSelectTab = { tab ->
                            activeSubDestination = null
                            currentTab = tab
                        }
                    )
                }

                Scaffold(
                    modifier = Modifier.weight(1f),
                    containerColor = colors.creamBackground,
                    contentWindowInsets = WindowInsets(0, 0, 0, 0),
                    bottomBar = {
                        if (!useNavigationRail) {
                            JaolorBottomNavBar(
                                currentTab = currentTab,
                                onSelectTab = { tab ->
                                    activeSubDestination = null
                                    currentTab = tab
                                }
                            )
                        }
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        when (activeSubDestination ?: currentTab) {
                            SubDestination.SMARTWATCH -> {
                                SmartwatchScreen(
                                    preferences = uiState.preferences,
                                    watchPreviewState = uiState.watchPreviewState,
                                    onSelectWatchPreview = viewModel::selectWatchPreviewState,
                                    onToggleConnected = viewModel::toggleWatchConnected,
                                    onToggleVibrate = viewModel::setWatchVibrate,
                                    onToggleUnknownOnly = viewModel::setWatchUnknownOnly,
                                    onTogglePhoneSound = viewModel::setPhoneAlertSound,
                                    onLaunchCallSimulation = viewModel::startCallSimulation,
                                    onBack = { activeSubDestination = null }
                                )
                            }

                            SubDestination.PACKAGE -> {
                                PackageScreen(
                                    isPremium = uiState.preferences.isPremium,
                                    onActivatePremium = viewModel::activatePremium,
                                    onPremiumActivated = {
                                        activeSubDestination = SubDestination.PREMIUM_SUCCESS
                                    },
                                    onBack = { activeSubDestination = null }
                                )
                            }

                            SubDestination.PREMIUM_SUCCESS -> {
                                PremiumSuccessScreen(
                                    emergencyContactCount = uiState.emergencyContacts.size,
                                    onConnectSmartwatch = {
                                        activeSubDestination = SubDestination.SMARTWATCH
                                    },
                                    onTryHeartRateAlert = {
                                        viewModel.startCallSimulation(CallSimulationMode.ACTIVE_HEART_RATE)
                                    },
                                    onAddEmergencyContactNow = {
                                        activeSubDestination = null
                                        currentTab = MainTab.EMERGENCY
                                        autoOpenAddEmergencyContact = true
                                    },
                                    onGoHome = {
                                        activeSubDestination = null
                                        currentTab = MainTab.HOME
                                    },
                                    onBack = { activeSubDestination = null }
                                )
                            }

                            MainTab.HOME -> {
                                HomeScreen(
                                    uiState = uiState,
                                    onQuickSearch = { query ->
                                        viewModel.quickCheckFromHome(query)
                                        currentTab = MainTab.CHECK
                                    },
                                    onOpenCheck = { mode ->
                                        viewModel.selectCheckMode(mode)
                                        currentTab = MainTab.CHECK
                                    },
                                    onOpenEmergency = { currentTab = MainTab.EMERGENCY },
                                    onOpenSmartwatch = {
                                        currentTab = MainTab.ACCOUNT
                                        activeSubDestination = SubDestination.SMARTWATCH
                                    },
                                    onOpenPremium = {
                                        currentTab = MainTab.ACCOUNT
                                        activeSubDestination = SubDestination.PACKAGE
                                    },
                                    onOpenTips = { currentTab = MainTab.TIPS },
                                    onLaunchCallSimulation = viewModel::startCallSimulation,
                                    onMarkNotificationsRead = viewModel::markNotificationsRead
                                )
                            }

                            MainTab.CHECK -> {
                                CheckScreen(
                                    formState = uiState.checkForm,
                                    onSelectMode = viewModel::selectCheckMode,
                                    onPhoneQueryChange = viewModel::updatePhoneQuery,
                                    onBankQueryChange = viewModel::updateBankQuery,
                                    onSelectBank = viewModel::selectBank,
                                    onPerformCheck = { viewModel.performCheck() },
                                    onReportCurrentItem = viewModel::reportCurrentCheckItem
                                )
                            }

                            MainTab.TIPS -> {
                                TipsScreen()
                            }

                            MainTab.EMERGENCY -> {
                                EmergencyScreen(
                                    contacts = uiState.emergencyContacts,
                                    checkedSteps = uiState.checkedEmergencySteps,
                                    isPremium = uiState.preferences.isPremium,
                                    autoOpenAddContact = autoOpenAddEmergencyContact,
                                    onConsumeAutoOpen = { autoOpenAddEmergencyContact = false },
                                    onOpenPremium = {
                                        currentTab = MainTab.ACCOUNT
                                        activeSubDestination = SubDestination.PACKAGE
                                    },
                                    onToggleStep = viewModel::toggleEmergencyStep,
                                    onAddContact = viewModel::addEmergencyContact,
                                    onRemoveContact = viewModel::removeEmergencyContact
                                )
                            }

                            MainTab.ACCOUNT -> {
                                AccountScreen(
                                    uiState = uiState,
                                    onOpenPremium = { activeSubDestination = SubDestination.PACKAGE },
                                    onOpenSmartwatch = { activeSubDestination = SubDestination.SMARTWATCH },
                                    onOpenEmergencyContacts = { currentTab = MainTab.EMERGENCY },
                                    onToggleNotifications = viewModel::setNotificationsEnabled,
                                    onSignOutRequested = viewModel::triggerSignOutDemo,
                                    onClearSignOutNotice = viewModel::clearSignOutNotice
                                )
                            }
                        }
                    }
                }
            }

            // Full-screen Call Guard Simulation Overlay (Pages 5, 6, 11)
            uiState.activeCallSimulation?.let { mode ->
                CallGuardScreen(
                    mode = mode,
                    onSwitchMode = viewModel::startCallSimulation,
                    onDismiss = viewModel::dismissCallSimulation
                )
            }
        }
    }
}

@Composable
private fun JaolorNavigationRail(
    currentTab: MainTab,
    onSelectTab: (MainTab) -> Unit
) {
    val colors = LocalJaolorColors.current
    val items = listOf(
        Triple(MainTab.HOME, R.string.nav_home, Pair(Icons.Rounded.Home, Icons.Outlined.Home)),
        Triple(MainTab.CHECK, R.string.nav_check, Pair(Icons.Rounded.Search, Icons.Outlined.Search)),
        Triple(MainTab.TIPS, R.string.nav_tips, Pair(Icons.Rounded.Lightbulb, Icons.Outlined.Lightbulb)),
        Triple(MainTab.EMERGENCY, R.string.nav_emergency, Pair(Icons.Rounded.Phone, Icons.Outlined.Phone)),
        Triple(MainTab.ACCOUNT, R.string.nav_account, Pair(Icons.Rounded.Person, Icons.Outlined.Person))
    )

    NavigationRail(
        containerColor = colors.navBarBackground
    ) {
        items.forEach { (tab, labelRes, icons) ->
            val selected = currentTab == tab
            NavigationRailItem(
                selected = selected,
                onClick = { onSelectTab(tab) },
                icon = {
                    Icon(
                        imageVector = if (selected) icons.first else icons.second,
                        contentDescription = stringResource(labelRes)
                    )
                },
                label = { Text(stringResource(labelRes)) },
                colors = NavigationRailItemDefaults.colors(
                    selectedIconColor = colors.primaryOrange,
                    selectedTextColor = colors.primaryOrange,
                    indicatorColor = colors.navActivePill,
                    unselectedIconColor = colors.inkSecondary,
                    unselectedTextColor = colors.inkSecondary
                )
            )
        }
    }
}
