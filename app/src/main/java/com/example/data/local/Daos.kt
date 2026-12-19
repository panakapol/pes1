package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ScamRecordDao {
    @Query("SELECT * FROM scam_records ORDER BY updatedAt DESC")
    fun observeAll(): Flow<List<ScamRecordEntity>>

    @Query("SELECT * FROM scam_records WHERE recordType = :type AND normalizedKey = :normalizedKey LIMIT 1")
    suspend fun findByKey(type: String, normalizedKey: String): ScamRecordEntity?

    @Query("SELECT * FROM scam_records WHERE recordType = :type AND normalizedKey = :normalizedKey AND bankName = :bankName LIMIT 1")
    suspend fun findBankAccount(type: String, normalizedKey: String, bankName: String): ScamRecordEntity?

    @Query("SELECT COUNT(*) FROM scam_records")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(record: ScamRecordEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(records: List<ScamRecordEntity>)
}

@Dao
interface EmergencyContactDao {
    @Query("SELECT * FROM emergency_contacts ORDER BY isPrimary DESC, id ASC")
    fun observeAll(): Flow<List<EmergencyContactEntity>>

    @Query("SELECT COUNT(*) FROM emergency_contacts")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(contact: EmergencyContactEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(contacts: List<EmergencyContactEntity>)

    @Query("DELETE FROM emergency_contacts WHERE id = :id")
    suspend fun deleteById(id: Int)
}

@Dao
interface NotificationAlertDao {
    @Query("SELECT * FROM notification_alerts ORDER BY id DESC")
    fun observeAll(): Flow<List<NotificationAlertEntity>>

    @Query("SELECT COUNT(*) FROM notification_alerts")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(alert: NotificationAlertEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(alerts: List<NotificationAlertEntity>)

    @Query("UPDATE notification_alerts SET isRead = 1")
    suspend fun markAllRead()
}
