package com.example.payload

import android.content.Context
import android.os.Build
import com.example.metricscollector.dynamic.CollectorPayload

class SafePayload : CollectorPayload {
    override fun collect(context: Context): Map<String, Any?> = mapOf(
        "module" to "downloaded_dex",
        "device_model" to Build.MODEL,
        "android_version" to Build.VERSION.RELEASE,
        "sdk_int" to Build.VERSION.SDK_INT
    )
}
