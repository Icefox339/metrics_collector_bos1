package com.example.metricscollector.dynamic

import android.content.Context
import com.example.metricscollector.BuildConfig
import dalvik.system.DexClassLoader
import java.io.File
import java.net.URL
import java.security.MessageDigest

class DexPayloadLoader(private val context: Context) {
    fun loadOrFallback(): CollectorPayload {
        return runCatching { downloadAndLoad() }.getOrElse { BuiltInSafePayload() }
    }

    private fun downloadAndLoad(): CollectorPayload {
        require(BuildConfig.DEX_SHA256 != "CHANGE_ME_AFTER_BUILDING_PAYLOAD") {
            "DEX hash pin is not configured"
        }
        val dexFile = File(context.codeCacheDir, "collector_payload.dex")
        URL(BuildConfig.DEX_URL).openStream().use { input -> dexFile.outputStream().use { input.copyTo(it) } }
        val actualHash = sha256(dexFile.readBytes())
        require(actualHash.equals(BuildConfig.DEX_SHA256, ignoreCase = true)) { "DEX SHA-256 mismatch" }

        val optimizedDir = File(context.codeCacheDir, "payload_opt").apply { mkdirs() }
        val classLoader = DexClassLoader(dexFile.absolutePath, optimizedDir.absolutePath, null, context.classLoader)
        val clazz = classLoader.loadClass("com.example.payload.SafePayload")
        return clazz.getDeclaredConstructor().newInstance() as CollectorPayload
    }

    private fun sha256(bytes: ByteArray): String = MessageDigest.getInstance("SHA-256")
        .digest(bytes)
        .joinToString("") { "%02x".format(it) }
}
