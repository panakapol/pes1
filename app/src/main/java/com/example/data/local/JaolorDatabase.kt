package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        ScamRecordEntity::class,
        EmergencyContactEntity::class,
        NotificationAlertEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class JaolorDatabase : RoomDatabase() {
    abstract fun scamRecordDao(): ScamRecordDao
    abstract fun emergencyContactDao(): EmergencyContactDao
    abstract fun notificationAlertDao(): NotificationAlertDao

    companion object {
        @Volatile
        private var INSTANCE: JaolorDatabase? = null

        fun getInstance(context: Context): JaolorDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    JaolorDatabase::class.java,
                    "jaolor_khoi_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
