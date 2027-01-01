package com.salawat.charger

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build

class SalawatApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        createNotificationChannels()
    }

    private fun createNotificationChannels() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val manager = getSystemService(NotificationManager::class.java) ?: return

            val monitorChannel = NotificationChannel(
                CHANNEL_MONITOR,
                getString(R.string.notif_channel_monitor),
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = getString(R.string.notif_channel_monitor_desc)
                setShowBadge(false)
            }

            val salawatChannel = NotificationChannel(
                CHANNEL_SALAWAT,
                getString(R.string.notif_channel_salawat),
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = getString(R.string.notif_channel_salawat_desc)
                enableVibration(false) // Handled explicitly according to user toggle
            }

            manager.createNotificationChannel(monitorChannel)
            manager.createNotificationChannel(salawatChannel)
        }
    }

    companion object {
        const val CHANNEL_MONITOR = "salawat_monitor_channel"
        const val CHANNEL_SALAWAT = "salawat_alert_channel"
    }
}
