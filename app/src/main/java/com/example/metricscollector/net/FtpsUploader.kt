package com.example.metricscollector.net

import com.example.metricscollector.BuildConfig
import org.apache.commons.net.ftp.FTPSClient
import java.io.ByteArrayInputStream
import java.nio.charset.StandardCharsets
import java.time.Instant

class FtpsUploader {
    fun uploadJson(json: String) {
        val client = FTPSClient(false)
        client.connect(BuildConfig.FTPS_HOST, BuildConfig.FTPS_PORT)
        check(client.login(BuildConfig.FTPS_USER, BuildConfig.FTPS_PASSWORD)) { "FTPS login failed" }
        client.execPBSZ(0)
        client.execPROT("P")
        client.enterLocalPassiveMode()
        client.setFileType(FTPSClient.BINARY_FILE_TYPE)
        val name = "metrics-${Instant.now().toString().replace(':', '-')}.json"
        ByteArrayInputStream(json.toByteArray(StandardCharsets.UTF_8)).use { input ->
            check(client.storeFile(name, input)) { "FTPS upload failed: ${client.replyString}" }
        }
        client.logout()
        client.disconnect()
    }
}
