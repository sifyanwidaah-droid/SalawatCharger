package com.salawat.charger.data

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class SalawatSettings(
    val serviceEnabled: Boolean = true,
    val selectedPhraseId: String = SalawatPhrases.all.first().id,
    val soundEnabled: Boolean = true,
    val vibrationEnabled: Boolean = true,
    val notificationEnabled: Boolean = true,
    val totalCount: Int = 0,
    val todayCount: Int = 0,
    val lastTriggeredTime: Long = 0L
)

class SalawatPreferences(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val _state = MutableStateFlow(readState())
    val state: StateFlow<SalawatSettings> = _state.asStateFlow()

    private val listener = SharedPreferences.OnSharedPreferenceChangeListener { _, _ ->
        _state.value = readState()
    }

    init {
        prefs.registerOnSharedPreferenceChangeListener(listener)
    }

    private fun todayKey(): String =
        SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    private fun readState(): SalawatSettings {
        val savedDay = prefs.getString(KEY_TODAY_DATE, "")
        val currentDay = todayKey()
        val todayCount = if (savedDay == currentDay) prefs.getInt(KEY_TODAY_COUNT, 0) else 0

        return SalawatSettings(
            serviceEnabled = prefs.getBoolean(KEY_SERVICE_ENABLED, true),
            selectedPhraseId = prefs.getString(KEY_PHRASE_ID, SalawatPhrases.all.first().id)
                ?: SalawatPhrases.all.first().id,
            soundEnabled = prefs.getBoolean(KEY_SOUND_ENABLED, true),
            vibrationEnabled = prefs.getBoolean(KEY_VIBRATION_ENABLED, true),
            notificationEnabled = prefs.getBoolean(KEY_NOTIFICATION_ENABLED, true),
            totalCount = prefs.getInt(KEY_TOTAL_COUNT, 0),
            todayCount = todayCount,
            lastTriggeredTime = prefs.getLong(KEY_LAST_TIME, 0L)
        )
    }

    fun setServiceEnabled(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_SERVICE_ENABLED, enabled).apply()
    }

    fun setSelectedPhrase(phraseId: String) {
        prefs.edit().putString(KEY_PHRASE_ID, phraseId).apply()
    }

    fun setSoundEnabled(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_SOUND_ENABLED, enabled).apply()
    }

    fun setVibrationEnabled(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_VIBRATION_ENABLED, enabled).apply()
    }

    fun setNotificationEnabled(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_NOTIFICATION_ENABLED, enabled).apply()
    }

    fun recordSalawat() {
        val currentDay = todayKey()
        val savedDay = prefs.getString(KEY_TODAY_DATE, "")
        val newToday = if (savedDay == currentDay) prefs.getInt(KEY_TODAY_COUNT, 0) + 1 else 1
        val newTotal = prefs.getInt(KEY_TOTAL_COUNT, 0) + 1

        prefs.edit()
            .putString(KEY_TODAY_DATE, currentDay)
            .putInt(KEY_TODAY_COUNT, newToday)
            .putInt(KEY_TOTAL_COUNT, newTotal)
            .putLong(KEY_LAST_TIME, System.currentTimeMillis())
            .apply()
    }

    fun resetCounters() {
        prefs.edit()
            .putInt(KEY_TOTAL_COUNT, 0)
            .putInt(KEY_TODAY_COUNT, 0)
            .putLong(KEY_LAST_TIME, 0L)
            .apply()
    }

    fun current(): SalawatSettings = readState()

    companion object {
        private const val PREFS_NAME = "salawat_charger_prefs"
        private const val KEY_SERVICE_ENABLED = "service_enabled"
        private const val KEY_PHRASE_ID = "selected_phrase_id"
        private const val KEY_SOUND_ENABLED = "sound_enabled"
        private const val KEY_VIBRATION_ENABLED = "vibration_enabled"
        private const val KEY_NOTIFICATION_ENABLED = "notification_enabled"
        private const val KEY_TOTAL_COUNT = "total_count"
        private const val KEY_TODAY_COUNT = "today_count"
        private const val KEY_TODAY_DATE = "today_date"
        private const val KEY_LAST_TIME = "last_triggered_time"
    }
}
