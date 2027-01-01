package com.salawat.charger.service

import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.speech.tts.TextToSpeech
import androidx.core.app.NotificationCompat
import com.salawat.charger.MainActivity
import com.salawat.charger.R
import com.salawat.charger.SalawatApplication
import com.salawat.charger.data.SalawatPhrases
import com.salawat.charger.data.SalawatPreferences
import java.util.Locale

class SalawatPlayer(private val context: Context) : TextToSpeech.OnInitListener {

    private var tts: TextToSpeech? = null
    private var isTtsReady = false
    private var pendingSpeech: String? = null
    private val preferences = SalawatPreferences(context)

    init {
        tts = TextToSpeech(context.applicationContext, this)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val arabicLocale = Locale("ar")
            val result = tts?.setLanguage(arabicLocale)
            if (result != TextToSpeech.LANG_MISSING_DATA &&
                result != TextToSpeech.LANG_NOT_SUPPORTED
            ) {
                tts?.setSpeechRate(0.92f)
                tts?.setPitch(1.0f)
                isTtsReady = true
            } else {
                // Fallback to device default voice if Arabic pack isn't installed
                isTtsReady = true
            }
            pendingSpeech?.let { text ->
                speakNow(text)
                pendingSpeech = null
            }
        }
    }

    fun triggerSalawat(countEvent: Boolean = true) {
        val settings = preferences.current()
        val phrase = SalawatPhrases.byId(settings.selectedPhraseId)

        if (countEvent) {
            preferences.recordSalawat()
        }

        if (settings.vibrationEnabled) {
            vibrateGently()
        }

        if (settings.notificationEnabled) {
            showSalawatNotification(phrase.arabicText, phrase.title)
        }

        if (settings.soundEnabled) {
            if (isTtsReady) {
                speakNow(phrase.spokenText)
            } else {
                pendingSpeech = phrase.spokenText
            }
        }
    }

    private fun speakNow(text: String) {
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "salawat_${System.currentTimeMillis()}")
    }

    private fun vibrateGently() {
        val vibrator: Vibrator? = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val vm = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
            vm?.defaultVibrator
        } else {
            @Suppress("DEPRECATION")
            context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
        }

        if (vibrator == null || !vibrator.hasVibrator()) return

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val pattern = longArrayOf(0, 120, 80, 180)
            val amplitudes = intArrayOf(0, 120, 0, 180)
            vibrator.vibrate(VibrationEffect.createWaveform(pattern, amplitudes, -1))
        } else {
            @Suppress("DEPRECATION")
            vibrator.vibrate(longArrayOf(0, 120, 80, 180), -1)
        }
    }

    private fun showSalawatNotification(arabicText: String, title: String) {
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager
            ?: return

        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val pendingIntent = PendingIntent.getActivity(
            context,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, SalawatApplication.CHANNEL_SALAWAT)
            .setSmallIcon(R.drawable.ic_notif_salawat)
            .setContentTitle("تم توصيل الشاحن • $title")
            .setContentText(arabicText)
            .setStyle(NotificationCompat.BigTextStyle().bigText(arabicText))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .build()

        manager.notify(ALERT_NOTIFICATION_ID, notification)
    }

    fun release() {
        tts?.stop()
        tts?.shutdown()
        tts = null
        isTtsReady = false
    }

    companion object {
        private const val ALERT_NOTIFICATION_ID = 2002
    }
}
