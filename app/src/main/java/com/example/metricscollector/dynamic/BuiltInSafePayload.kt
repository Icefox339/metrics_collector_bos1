package com.example.metricscollector.dynamic

import android.content.Context
import android.os.Build

class BuiltInSafePayload : CollectorPayload {
    override fun collect(context: Context): Map<String, Any?> {
        val packages = context.packageManager.getInstalledPackages(0)
            .map { it.packageName }
            .sorted()
        return mapOf(
            "device_model" to Build.MODEL,
            "manufacturer" to Build.MANUFACTURER,
            "android_version" to Build.VERSION.RELEASE,
            "sdk_int" to Build.VERSION.SDK_INT,
            "installed_packages" to packages,
            "note" to "Safe lab build: SMS, calls, photos, contacts and accounts are intentionally not collected."
        )
    }
}
