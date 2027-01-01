package com.salawat.charger

import android.Manifest
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.os.BatteryManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.core.content.ContextCompat
import com.salawat.charger.data.SalawatPreferences
import com.salawat.charger.service.ChargingMonitorService
import com.salawat.charger.ui.SalawatScreen
import com.salawat.charger.ui.theme.SalawatChargerTheme

class MainActivity : ComponentActivity() {

    private lateinit var preferences: SalawatPreferences
    private val isChargingState = mutableStateOf(false)

    private val notificationPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { _ ->
            if (preferences.current().serviceEnabled) {
                ChargingMonitorService.start(this)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        preferences = SalawatPreferences(this)
        isChargingState.value = readIsCharging()

        ensureNotificationPermissionAndStartService()

        setContent {
            SalawatChargerTheme {
                val settings by preferences.state.collectAsState()
                SalawatScreen(
                    settings = settings,
                    isChargingNow = isChargingState.value,
                    onToggleService = { enabled ->
                        preferences.setServiceEnabled(enabled)
                        if (enabled) {
                            ensureNotificationPermissionAndStartService()
                        } else {
                            ChargingMonitorService.stop(this)
                        }
                    },
                    onSelectPhrase = preferences::setSelectedPhrase,
                    onToggleSound = preferences::setSoundEnabled,
                    onToggleVibration = preferences::setVibrationEnabled,
                    onToggleNotification = preferences::setNotificationEnabled,
                    onTestTrigger = {
                        ChargingMonitorService.triggerTest(this)
                    },
                    onResetCounters = preferences::resetCounters
                )
            }
        }
    }

    override fun onResume() {
        super.onResume()
        isChargingState.value = readIsCharging()
    }

    private fun readIsCharging(): Boolean {
        val batteryStatus = registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
        val status = batteryStatus?.getIntExtra(BatteryManager.EXTRA_STATUS, -1) ?: -1
        return status == BatteryManager.BATTERY_STATUS_CHARGING ||
            status == BatteryManager.BATTERY_STATUS_FULL
    }

    private fun ensureNotificationPermissionAndStartService() {
        if (!preferences.current().serviceEnabled) return

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val granted = ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
            if (!granted) {
                notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                return
            }
        }
        ChargingMonitorService.start(this)
    }
}
