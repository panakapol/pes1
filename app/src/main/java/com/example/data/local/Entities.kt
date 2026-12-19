package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

object RecordType {
    const val PHONE = "PHONE"
    const val BANK = "BANK"
}

@Entity(tableName = "scam_records")
data class ScamRecordEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val recordType: String,
    val normalizedKey: String,
    val displayNumber: String,
    val bankName: String = "",
    val isHighRisk: Boolean,
    val reportCount: Int,
    val firstSeenText: String,
    val scamPattern: String,
    val reportedByUser: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "emergency_contacts")
data class EmergencyContactEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val phoneNumber: String,
    val isPrimary: Boolean = false
)

@Entity(tableName = "notification_alerts")
data class NotificationAlertEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val message: String,
    val timeLabel: String,
    val isWarning: Boolean,
    val isRead: Boolean = false
)
