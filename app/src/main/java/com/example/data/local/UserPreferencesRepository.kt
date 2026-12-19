package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.jaolorDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "jaolor_khoi_prefs"
)

data class UserPreferences(
    val isPremium: Boolean = false,
    val isWatchConnected: Boolean = true,
    val watchName: String = "Watch S9",
    val watchBatteryPercent: Int = 82,
    val currentHeartRate: Int = 78,
    val watchVibrateEnabled: Boolean = true,
    val watchUnknownOnlyEnabled: Boolean = true,
    val phoneAlertSoundEnabled: Boolean = false,
    val notificationsEnabled: Boolean = true,
    val monthlyBlockedCount: Int = 38,
    val userName: String = "สมชาย ใจดี",
    val userEmail: String = "somchai@example.com"
)

class UserPreferencesRepository(private val context: Context) {
    private object Keys {
        val IS_PREMIUM = booleanPreferencesKey("is_premium")
        val IS_WATCH_CONNECTED = booleanPreferencesKey("is_watch_connected")
        val WATCH_VIBRATE = booleanPreferencesKey("watch_vibrate")
        val WATCH_UNKNOWN_ONLY = booleanPreferencesKey("watch_unknown_only")
        val PHONE_ALERT_SOUND = booleanPreferencesKey("phone_alert_sound")
        val NOTIFICATIONS_ENABLED = booleanPreferencesKey("notifications_enabled")
        val MONTHLY_BLOCKED_COUNT = intPreferencesKey("monthly_blocked_count")
        val USER_NAME = stringPreferencesKey("user_name")
        val USER_EMAIL = stringPreferencesKey("user_email")
    }

    val preferencesFlow: Flow<UserPreferences> = context.jaolorDataStore.data.map { prefs ->
        UserPreferences(
            isPremium = prefs[Keys.IS_PREMIUM] ?: false,
            isWatchConnected = prefs[Keys.IS_WATCH_CONNECTED] ?: true,
            watchVibrateEnabled = prefs[Keys.WATCH_VIBRATE] ?: true,
            watchUnknownOnlyEnabled = prefs[Keys.WATCH_UNKNOWN_ONLY] ?: true,
            phoneAlertSoundEnabled = prefs[Keys.PHONE_ALERT_SOUND] ?: false,
            notificationsEnabled = prefs[Keys.NOTIFICATIONS_ENABLED] ?: true,
            monthlyBlockedCount = prefs[Keys.MONTHLY_BLOCKED_COUNT] ?: 38,
            userName = prefs[Keys.USER_NAME] ?: "สมชาย ใจดี",
            userEmail = prefs[Keys.USER_EMAIL] ?: "somchai@example.com"
        )
    }

    suspend fun setPremium(enabled: Boolean) {
        context.jaolorDataStore.edit { it[Keys.IS_PREMIUM] = enabled }
    }

    suspend fun setWatchConnected(connected: Boolean) {
        context.jaolorDataStore.edit { it[Keys.IS_WATCH_CONNECTED] = connected }
    }

    suspend fun setWatchVibrate(enabled: Boolean) {
        context.jaolorDataStore.edit { it[Keys.WATCH_VIBRATE] = enabled }
    }

    suspend fun setWatchUnknownOnly(enabled: Boolean) {
        context.jaolorDataStore.edit { it[Keys.WATCH_UNKNOWN_ONLY] = enabled }
    }

    suspend fun setPhoneAlertSound(enabled: Boolean) {
        context.jaolorDataStore.edit { it[Keys.PHONE_ALERT_SOUND] = enabled }
    }

    suspend fun setNotificationsEnabled(enabled: Boolean) {
        context.jaolorDataStore.edit { it[Keys.NOTIFICATIONS_ENABLED] = enabled }
    }

    suspend fun incrementMonthlyBlocked() {
        context.jaolorDataStore.edit { prefs ->
            val current = prefs[Keys.MONTHLY_BLOCKED_COUNT] ?: 38
            prefs[Keys.MONTHLY_BLOCKED_COUNT] = current + 1
        }
    }
}
