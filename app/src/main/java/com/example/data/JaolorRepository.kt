package com.example.data

import com.example.data.local.EmergencyContactDao
import com.example.data.local.EmergencyContactEntity
import com.example.data.local.NotificationAlertDao
import com.example.data.local.NotificationAlertEntity
import com.example.data.local.RecordType
import com.example.data.local.ScamRecordDao
import com.example.data.local.ScamRecordEntity
import com.example.data.local.UserPreferences
import com.example.data.local.UserPreferencesRepository
import kotlinx.coroutines.flow.Flow

class JaolorRepository(
    private val scamRecordDao: ScamRecordDao,
    private val emergencyContactDao: EmergencyContactDao,
    private val notificationAlertDao: NotificationAlertDao,
    private val preferencesRepository: UserPreferencesRepository
) {
    val allScamRecords: Flow<List<ScamRecordEntity>> = scamRecordDao.observeAll()
    val emergencyContacts: Flow<List<EmergencyContactEntity>> = emergencyContactDao.observeAll()
    val notifications: Flow<List<NotificationAlertEntity>> = notificationAlertDao.observeAll()
    val userPreferences: Flow<UserPreferences> = preferencesRepository.preferencesFlow

    suspend fun ensureSeedData() {
        if (scamRecordDao.count() == 0) {
            scamRecordDao.insertAll(
                listOf(
                    ScamRecordEntity(
                        recordType = RecordType.PHONE,
                        normalizedKey = "0812345678",
                        displayNumber = "081-234-5678",
                        isHighRisk = true,
                        reportCount = 38,
                        firstSeenText = "3 วันที่แล้ว",
                        scamPattern = "แอบอ้างเจ้าหน้าที่รัฐ"
                    ),
                    ScamRecordEntity(
                        recordType = RecordType.PHONE,
                        normalizedKey = "0928889911",
                        displayNumber = "092-888-9911",
                        isHighRisk = true,
                        reportCount = 19,
                        firstSeenText = "1 สัปดาห์ที่แล้ว",
                        scamPattern = "ชวนลงทุนกำไรสูงเกินจริง"
                    ),
                    ScamRecordEntity(
                        recordType = RecordType.PHONE,
                        normalizedKey = "0634567890",
                        displayNumber = "063-456-7890",
                        isHighRisk = true,
                        reportCount = 12,
                        firstSeenText = "2 วันที่แล้ว",
                        scamPattern = "ลิงก์พัสดุและ SMS ปลอม"
                    ),
                    ScamRecordEntity(
                        recordType = RecordType.PHONE,
                        normalizedKey = "0987654321",
                        displayNumber = "098-765-4321",
                        isHighRisk = true,
                        reportCount = 27,
                        firstSeenText = "5 วันที่แล้ว",
                        scamPattern = "แอบอ้างเป็นญาติขอเงินด่วน"
                    ),
                    ScamRecordEntity(
                        recordType = RecordType.BANK,
                        normalizedKey = "1234567890",
                        displayNumber = "123-4-56789-0",
                        bankName = "ธนาคารกสิกรไทย",
                        isHighRisk = false,
                        reportCount = 0,
                        firstSeenText = "ตรวจสอบวันนี้",
                        scamPattern = ""
                    ),
                    ScamRecordEntity(
                        recordType = RecordType.BANK,
                        normalizedKey = "9876543210",
                        displayNumber = "987-6-54321-0",
                        bankName = "ธนาคารกรุงไทย",
                        isHighRisk = true,
                        reportCount = 14,
                        firstSeenText = "4 วันที่แล้ว",
                        scamPattern = "บัญชีม้าหลอกโอนเงินออนไลน์"
                    ),
                    ScamRecordEntity(
                        recordType = RecordType.BANK,
                        normalizedKey = "5551234567",
                        displayNumber = "555-1-23456-7",
                        bankName = "ธนาคารไทยพาณิชย์",
                        isHighRisk = true,
                        reportCount = 22,
                        firstSeenText = "6 วันที่แล้ว",
                        scamPattern = "ชวนลงทุนกำไรสูงเกินจริง"
                    )
                )
            )
        }

        if (emergencyContactDao.count() == 0) {
            emergencyContactDao.insertAll(
                listOf(
                    EmergencyContactEntity(
                        name = "แม่",
                        phoneNumber = "089-412-3456",
                        isPrimary = true
                    ),
                    EmergencyContactEntity(
                        name = "พี่ชาย",
                        phoneNumber = "086-778-9012",
                        isPrimary = false
                    )
                )
            )
        }

        if (notificationAlertDao.count() == 0) {
            notificationAlertDao.insertAll(
                listOf(
                    NotificationAlertEntity(
                        title = "กันสายเสี่ยงสำเร็จ",
                        message = "บล็อกสาย 081-234-5678 (แอบอ้างเจ้าหน้าที่รัฐ) อัตโนมัติแล้ว",
                        timeLabel = "15 นาทีที่แล้ว",
                        isWarning = true,
                        isRead = false
                    ),
                    NotificationAlertEntity(
                        title = "Smartwatch เชื่อมต่อพร้อมเฝ้าดู",
                        message = "Watch S9 อ่านชีพจรปกติ 78 BPM แบตเตอรี่ 82%",
                        timeLabel = "1 ชั่วโมงที่แล้ว",
                        isWarning = false,
                        isRead = false
                    ),
                    NotificationAlertEntity(
                        title = "อัปเดตฐานข้อมูลมิจฉาชีพ",
                        message = "เพิ่มเบอร์และบัญชีต้องสงสัยใหม่ 142 รายการประจำสัปดาห์",
                        timeLabel = "เมื่อวาน",
                        isWarning = false,
                        isRead = true
                    )
                )
            )
        }
    }

    suspend fun lookupPhone(rawInput: String): ScamRecordEntity {
        val digits = normalizeDigits(rawInput)
        val existing = scamRecordDao.findByKey(RecordType.PHONE, digits)
        return existing ?: ScamRecordEntity(
            recordType = RecordType.PHONE,
            normalizedKey = digits,
            displayNumber = formatPhoneDisplay(digits, rawInput),
            isHighRisk = false,
            reportCount = 0,
            firstSeenText = "ยังไม่พบรายงาน",
            scamPattern = ""
        )
    }

    suspend fun lookupBankAccount(bankName: String, rawInput: String): ScamRecordEntity {
        val digits = normalizeDigits(rawInput)
        val existing = scamRecordDao.findBankAccount(RecordType.BANK, digits, bankName)
            ?: scamRecordDao.findByKey(RecordType.BANK, digits)
        return existing ?: ScamRecordEntity(
            recordType = RecordType.BANK,
            normalizedKey = digits,
            displayNumber = formatBankDisplay(digits, rawInput),
            bankName = bankName,
            isHighRisk = false,
            reportCount = 0,
            firstSeenText = "ยังไม่พบรายงาน",
            scamPattern = ""
        )
    }

    suspend fun reportScam(
        recordType: String,
        rawInput: String,
        bankName: String,
        pattern: String
    ): ScamRecordEntity {
        val digits = normalizeDigits(rawInput)
        val existing = if (recordType == RecordType.BANK) {
            scamRecordDao.findBankAccount(recordType, digits, bankName)
                ?: scamRecordDao.findByKey(recordType, digits)
        } else {
            scamRecordDao.findByKey(recordType, digits)
        }

        val updated = if (existing != null) {
            existing.copy(
                isHighRisk = true,
                reportCount = existing.reportCount + 1,
                firstSeenText = if (existing.reportCount == 0) "เมื่อสักครู่" else existing.firstSeenText,
                scamPattern = pattern.ifBlank { existing.scamPattern.ifBlank { "มิจฉาชีพ" } },
                reportedByUser = true,
                updatedAt = System.currentTimeMillis()
            )
        } else {
            ScamRecordEntity(
                recordType = recordType,
                normalizedKey = digits,
                displayNumber = if (recordType == RecordType.PHONE) {
                    formatPhoneDisplay(digits, rawInput)
                } else {
                    formatBankDisplay(digits, rawInput)
                },
                bankName = if (recordType == RecordType.BANK) bankName else "",
                isHighRisk = true,
                reportCount = 1,
                firstSeenText = "เมื่อสักครู่",
                scamPattern = pattern,
                reportedByUser = true,
                updatedAt = System.currentTimeMillis()
            )
        }

        scamRecordDao.insert(updated)
        preferencesRepository.incrementMonthlyBlocked()
        notificationAlertDao.insert(
            NotificationAlertEntity(
                title = "บันทึกรายงานเรียบร้อย",
                message = "เพิ่ม ${updated.displayNumber} เข้ารายการเฝ้าระวังแล้ว ($pattern)",
                timeLabel = "เมื่อสักครู่",
                isWarning = true,
                isRead = false
            )
        )
        return updated
    }

    suspend fun addEmergencyContact(name: String, phone: String) {
        emergencyContactDao.insert(
            EmergencyContactEntity(
                name = name.trim(),
                phoneNumber = phone.trim(),
                isPrimary = false
            )
        )
    }

    suspend fun deleteEmergencyContact(id: Int) {
        emergencyContactDao.deleteById(id)
    }

    suspend fun markAllNotificationsRead() {
        notificationAlertDao.markAllRead()
    }

    suspend fun setPremium(enabled: Boolean) = preferencesRepository.setPremium(enabled)
    suspend fun setWatchConnected(connected: Boolean) = preferencesRepository.setWatchConnected(connected)
    suspend fun setWatchVibrate(enabled: Boolean) = preferencesRepository.setWatchVibrate(enabled)
    suspend fun setWatchUnknownOnly(enabled: Boolean) = preferencesRepository.setWatchUnknownOnly(enabled)
    suspend fun setPhoneAlertSound(enabled: Boolean) = preferencesRepository.setPhoneAlertSound(enabled)
    suspend fun setNotificationsEnabled(enabled: Boolean) = preferencesRepository.setNotificationsEnabled(enabled)

    companion object {
        fun normalizeDigits(input: String): String = input.filter { it.isDigit() }

        fun formatPhoneDisplay(digits: String, fallback: String): String {
            return if (digits.length == 10) {
                "${digits.substring(0, 3)}-${digits.substring(3, 6)}-${digits.substring(6, 10)}"
            } else {
                fallback.trim().ifBlank { digits }
            }
        }

        fun formatBankDisplay(digits: String, fallback: String): String {
            return if (digits.length == 10) {
                "${digits.substring(0, 3)}-${digits.substring(3, 4)}-${digits.substring(4, 9)}-${digits.substring(9, 10)}"
            } else {
                fallback.trim().ifBlank { digits }
            }
        }
    }
}
