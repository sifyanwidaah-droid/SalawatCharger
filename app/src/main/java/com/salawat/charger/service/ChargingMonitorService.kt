package com.salawat.charger.service

import android.app.Notification
import android.app.PendingIntent
import android.app.Service
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import com.salawat.charger.MainActivity
import com.salawat.charger.R
import com.salawat.charger.SalawatApplication
import com.salawat.charger.data.SalawatPreferences

class ChargingMonitorService : Service() {

    private lateinit var salawatPlayer: SalawatPlayer
    private lateinit var preferences: SalawatPreferences
    private var receiverRegistered = false
    private var lastEventTimestamp = 0L

    private val powerReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            if (intent?.action == Intent.ACTION_POWER_CONNECTED) {
                val now = System.currentTimeMillis()
                // Debounce duplicate broadcasts that some chargers emit within 2 seconds
                if (now - lastEventTimestamp < DEBOUNCE_MS) return
                lastEventTimestamp = now

                if (preferences.current().serviceEnabled) {
                    salawatPlayer.triggerSalawat(countEvent = true)
                }
            }
        }
    }

    override fun onCreate() {
        super.onCreate()
        preferences = SalawatPreferences(this)
        salawatPlayer = SalawatPlayer(this)

        startForegroundSafely(buildMonitorNotification())
        registerPowerReceiver()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_TEST_SALAWAT -> {
                salawatPlayer.triggerSalawat(countEvent = true)
            }
            ACTION_STOP -> {
                stopForeground(STOP_FOREGROUND_REMOVE)
                stopSelf()
                return START_NOT_STICKY
            }
        }
        return START_STICKY
    }

    private fun startForegroundSafely(notification: Notification) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            startForeground(
                MONITOR_NOTIFICATION_ID,
                notification,
                ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE
            )
        } else {
            startForeground(MONITOR_NOTIFICATION_ID, notification)
        }
    }

    private fun buildMonitorNotification(): Notification {
        val openAppIntent = Intent(this, MainActivity::class.java)
        val pendingIntent = PendingIntent.getActivity(
            this,
            1,
            openAppIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val testIntent = Intent(this, ChargingMonitorService::class.java).apply {
            action = ACTION_TEST_SALAWAT
        }
        val testPendingIntent = PendingIntent.getService(
            this,
            2,
            testIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        return NotificationCompat.Builder(this, SalawatApplication.CHANNEL_MONITOR)
            .setSmallIcon(R.drawable.ic_notif_salawat)
            .setContentTitle(getString(R.string.monitor_notif_title))
            .setContentText(getString(R.string.monitor_notif_text))
            .setOngoing(true)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .setContentIntent(pendingIntent)
            .addAction(R.drawable.ic_notif_salawat, "صلِّ الآن", testPendingIntent)
            .build()
    }

    private fun registerPowerReceiver() {
        if (receiverRegistered) return
        val filter = IntentFilter(Intent.ACTION_POWER_CONNECTED)
        ContextCompat.registerReceiver(
            this,
            powerReceiver,
            filter,
            ContextCompat.RECEIVER_NOT_EXPORTED
        )
        receiverRegistered = true
    }

    override fun onDestroy() {
        if (receiverRegistered) {
            unregisterReceiver(powerReceiver)
            receiverRegistered = false
        }
        salawatPlayer.release()
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    companion object {
        const val ACTION_START = "com.salawat.charger.action.START"
        const val ACTION_STOP = "com.salawat.charger.action.STOP"
        const val ACTION_TEST_SALAWAT = "com.salawat.charger.action.TEST_SALAWAT"

        private const val MONITOR_NOTIFICATION_ID = 1001
        private const val DEBOUNCE_MS = 2500L

        fun start(context: Context) {
            val intent = Intent(context, ChargingMonitorService::class.java).apply {
                action = ACTION_START
            }
            ContextCompat.startForegroundService(context, intent)
        }

        fun stop(context: Context) {
            val intent = Intent(context, ChargingMonitorService::class.java).apply {
                action = ACTION_STOP
            }
            context.startService(intent)
        }

        fun triggerTest(context: Context) {
            val intent = Intent(context, ChargingMonitorService::class.java).apply {
                action = ACTION_TEST_SALAWAT
            }
            ContextCompat.startForegroundService(context, intent)
        }
    }
}
