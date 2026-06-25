package com.example.metricscollector

import android.app.Application
import com.example.metricscollector.worker.CollectionScheduler

class MetricsCollectorApp : Application() {
    override fun onCreate() {
        super.onCreate()
        CollectionScheduler.schedule(this)
    }
}
