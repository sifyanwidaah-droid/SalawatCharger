package com.salawat.charger.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.salawat.charger.data.SalawatPreferences
import com.salawat.charger.service.ChargingMonitorService

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED ||
            intent.action == "android.intent.action.QUICKBOOT_POWERON"
        ) {
            val prefs = SalawatPreferences(context)
            if (prefs.current().serviceEnabled) {
                ChargingMonitorService.start(context)
            }
        }
    }
}
