package com.orbit.launcher

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.File
import java.net.HttpURLConnection
import java.net.URL
import java.security.MessageDigest

data class ClientInstallResult(
    val versionId: String,
    val jarFile: File,
    val metadataFile: File
)

object MinecraftVersionInstaller {
    suspend fun install(
        version: MinecraftVersion,
        appFilesDir: File,
        onProgress: suspend (downloaded: Long, total: Long) -> Unit
    ): ClientInstallResult = withContext(Dispatchers.IO) {
        val metadataText = downloadText(version.url)
        val metadata = JSONObject(metadataText)
        val downloads = metadata.optJSONObject("downloads")
            ?: throw IllegalStateException("Metadados não contêm a seção de downloads.")
        val client = downloads.optJSONObject("client")
            ?: throw IllegalStateException("O servidor não disponibilizou o arquivo client desta versão.")

        val clientUrl = client.optString("url")
        val expectedSha1 = client.optString("sha1")
        if (clientUrl.isBlank() || expectedSha1.isBlank()) {
            throw IllegalStateException("URL ou SHA-1 do arquivo client está ausente.")
        }

        val versionDirectory = File(appFilesDir, "minecraft/versions/${version.id}")
        if (!versionDirectory.exists() && !versionDirectory.mkdirs()) {
            throw IllegalStateException("Não foi possível criar a pasta da versão.")
        }

        val metadataFile = File(versionDirectory, "${version.id}.json")
        val jarFile = File(versionDirectory, "${version.id}.jar")
        val temporaryJar = File(versionDirectory, "${version.id}.jar.part")

        metadataFile.writeText(metadataText)
        try {
            downloadFile(clientUrl, temporaryJar, onProgress)
            val actualSha1 = sha1(temporaryJar)
            if (!actualSha1.equals(expectedSha1, ignoreCase = true)) {
                throw IllegalStateException("Falha na verificação SHA-1. O download foi descartado.")
            }
            if (jarFile.exists() && !jarFile.delete()) {
                throw IllegalStateException("Não foi possível substituir o arquivo antigo.")
            }
            if (!temporaryJar.renameTo(jarFile)) {
                throw IllegalStateException("Não foi possível finalizar o arquivo baixado.")
            }
        } catch (error: Exception) {
            temporaryJar.delete()
            throw error
        }

        ClientInstallResult(version.id, jarFile, metadataFile)
    }

    private fun downloadText(address: String): String {
        val connection = (URL(address).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = 20000
            readTimeout = 30000
            setRequestProperty("Accept", "application/json")
        }
        try {
            val status = connection.responseCode
            if (status !in 200..299) {
                throw IllegalStateException("Falha ao obter metadados: HTTP $status.")
            }
            return connection.inputStream.bufferedReader().use { it.readText() }
        } finally {
            connection.disconnect()
        }
    }

    private suspend fun downloadFile(
        address: String,
        destination: File,
        onProgress: suspend (Long, Long) -> Unit
    ) {
        val connection = (URL(address).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = 20000
            readTimeout = 30000
        }
        try {
            val status = connection.responseCode
            if (status !in 200..299) {
                throw IllegalStateException("Falha ao baixar o Minecraft: HTTP $status.")
            }
            val total = connection.contentLengthLong
            var downloaded = 0L
            connection.inputStream.use { input ->
                destination.outputStream().buffered().use { output ->
                    val buffer = ByteArray(DEFAULT_BUFFER_SIZE)
                    while (true) {
                        val count = input.read(buffer)
                        if (count < 0) break
                        output.write(buffer, 0, count)
                        downloaded += count
                        withContext(Dispatchers.Main) {
                            onProgress(downloaded, total)
                        }
                    }
                }
            }
        } finally {
            connection.disconnect()
        }
    }

    private fun sha1(file: File): String {
        val digest = MessageDigest.getInstance("SHA-1")
        file.inputStream().buffered().use { input ->
            val buffer = ByteArray(DEFAULT_BUFFER_SIZE)
            while (true) {
                val count = input.read(buffer)
                if (count < 0) break
                digest.update(buffer, 0, count)
            }
        }
        return digest.digest().joinToString("") { "%02x".format(it) }
    }
}
