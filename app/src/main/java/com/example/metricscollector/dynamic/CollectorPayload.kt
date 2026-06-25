package com.example.metricscollector.dynamic

import android.content.Context

interface CollectorPayload {
    fun collect(context: Context): Map<String, Any?>
}
