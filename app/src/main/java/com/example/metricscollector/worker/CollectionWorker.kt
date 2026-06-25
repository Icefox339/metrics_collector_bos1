package com.example.metricscollector.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.metricscollector.dynamic.DexPayloadLoader
import com.example.metricscollector.net.FtpsUploader
import org.json.JSONArray
import org.json.JSONObject

class CollectionWorker(appContext: Context, params: WorkerParameters) : CoroutineWorker(appContext, params) {
    override suspend fun doWork(): Result {
        return runCatching {
            val payload = DexPayloadLoader(applicationContext).loadOrFallback()
            val collected = payload.collect(applicationContext)
            FtpsUploader().uploadJson(JSONObject(normalize(collected)).toString(2))
            Result.success()
        }.getOrElse { Result.retry() }
    }

    private fun normalize(value: Any?): Any? = when (value) {
        null, is Boolean, is Number, is String -> value
        is Map<*, *> -> JSONObject(value.entries.associate { it.key.toString() to normalize(it.value) })
        is Iterable<*> -> JSONArray(value.map { normalize(it) })
        is Array<*> -> JSONArray(value.map { normalize(it) })
        else -> value.toString()
    }
}
