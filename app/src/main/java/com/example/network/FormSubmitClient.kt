package com.example.network

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL

object FormSubmitClient {
    private const val ENDPOINT = "https://formsubmit.co/ajax/thecodespark3464@gmail.com"
    const val SUPPORT_EMAIL = "thecodespark3464@gmail.com"

    suspend fun submitEnquiry(
        subject: String,
        fields: Map<String, String>
    ): Result<String> = withContext(Dispatchers.IO) {
        runCatching {
            val url = URL(ENDPOINT)
            val connection = (url.openConnection() as HttpURLConnection).apply {
                requestMethod = "POST"
                connectTimeout = 10_000
                readTimeout = 10_000
                doOutput = true
                setRequestProperty("Content-Type", "application/json")
                setRequestProperty("Accept", "application/json")
            }

            val payload = JSONObject().apply {
                put("_subject", subject)
                put("_template", "table")
                put("_captcha", "false")
                fields.forEach { (k, v) -> put(k, v) }
            }

            OutputStreamWriter(connection.outputStream, Charsets.UTF_8).use { writer ->
                writer.write(payload.toString())
                writer.flush()
            }

            val status = connection.responseCode
            val stream = if (status in 200..299) connection.inputStream else connection.errorStream
            val body = stream?.bufferedReader()?.use { it.readText() }.orEmpty()
            connection.disconnect()

            if (status in 200..299) {
                "Submitted successfully to TheCodeSpark Admissions Desk."
            } else {
                error("HTTP $status: $body")
            }
        }
    }
}
