package com.orbit.launcher

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.File
import java.net.HttpURLConnection
import java.net.URL
import java.security.MessageDigest

object MinecraftGameFilesInstaller {
    suspend fun installLibrariesAndAssets(
        metadataFile: File,
        appFilesDir: File,
        onProgress: suspend (stage: String, completed: Int, total: Int) -> Unit
    ) = withContext(Dispatchers.IO) {
        val metadata = JSONObject(metadataFile.readText())
        val libraries = metadata.optJSONArray("libraries")
        val libraryJobs = mutableListOf<Triple<String, String, String>>()

        if (libraries != null) {
            for (index in 0 until libraries.length()) {
                val library = libraries.getJSONObject(index)
                val artifact = library.optJSONObject("downloads")?.optJSONObject("artifact")
                    ?: continue
                val path = artifact.optString("path")
                val address = artifact.optString("url")
                val hash = artifact.optString("sha1")
                if (path.isBlank() || address.isBlank()) continue
                libraryJobs.add(Triple(path, address, hash))
            }
        }

        val librariesRoot = File(appFilesDir, "minecraft/libraries")
        var completed = 0
        val totalJobs = libraryJobs.size + 1
        for ((relativePath, address, hash) in libraryJobs) {
            val destination = safeChild(librariesRoot, relativePath)
            if (!destination.exists() || hash.isBlank() || !sha1(destination).equals(hash, true)) {
                downloadVerified(address, destination, hash)
            }
            completed++
            withContext(Dispatchers.Main) {
                onProgress("Bibliotecas", completed, totalJobs)
            }
        }

        val assetIndex = metadata.optJSONObject("assetIndex")
            ?: throw IllegalStateException("Esta versão não informa o índice de assets.")
        val indexId = assetIndex.optString("id")
        val indexUrl = assetIndex.optString("url")
        if (indexId.isBlank() || indexUrl.isBlank()) {
            throw IllegalStateException("Índice de assets inválido.")
        }

        val indexFile = File(appFilesDir, "minecraft/assets/indexes/$indexId.json")
        if (!indexFile.exists()) downloadVerified(indexUrl, indexFile, assetIndex.optString("sha1"))
        val objects = JSONObject(indexFile.readText()).optJSONObject("objects")
            ?: throw IllegalStateException("Índice de assets sem objetos.")
        val assetsRoot = File(appFilesDir, "minecraft/assets/objects")
        val entries = objects.keys().asSequence().toList()
        val assetTotal = entries.size.coerceAtLeast(1)
        var assetCompleted = 0

        for (name in entries) {
            val item = objects.getJSONObject(name)
            val hash = item.optString("hash")
            if (!hash.matches(Regex("[a-fA-F0-9]{40}"))) continue
            val prefix = hash.substring(0, 2)
            val destination = File(File(assetsRoot, prefix), hash)
            if (!destination.exists() || !sha1(destination).equals(hash, true)) {
                val address = "https://resources.download.minecraft.net/$prefix/$hash"
                downloadVerified(address, destination, hash)
            }
            assetCompleted++
            withContext(Dispatchers.Main) {
                onProgress("Assets", assetCompleted, assetTotal)
            }
        }
        withContext(Dispatchers.Main) {
            onProgress("Arquivos básicos concluídos", totalJobs, totalJobs)
        }
    }

    private fun safeChild(root: File, relativePath: String): File {
        val base = root.canonicalFile
        val target = File(base, relativePath).canonicalFile
        if (!target.path.startsWith(base.path + File.separator)) {
            throw IllegalStateException("Caminho de biblioteca inválido.")
        }
        return target
    }

    private fun downloadVerified(address: String, destination: File, expectedSha1: String) {
        destination.parentFile?.let {
            if (!it.exists() && !it.mkdirs()) {
                throw IllegalStateException("Não foi possível criar pasta de arquivos do jogo.")
            }
        }
        val temporary = File(destination.parentFile, destination.name + ".part")
        val connection = (URL(address).openConnection() as HttpURLConnection).apply {
            connectTimeout = 20000
            readTimeout = 45000
        }
        try {
            val status = connection.responseCode
            if (status !in 200..299) {
                throw IllegalStateException("Download de dependência falhou: HTTP $status.")
            }
            connection.inputStream.use { input ->
                temporary.outputStream().buffered().use { output ->
                    input.copyTo(output)
                }
            }
            if (expectedSha1.isNotBlank() && !sha1(temporary).equals(expectedSha1, true)) {
                throw IllegalStateException("Uma dependência falhou na verificação SHA-1.")
            }
            if (destination.exists() && !destination.delete()) {
                throw IllegalStateException("Não foi possível substituir um arquivo antigo.")
            }
            if (!temporary.renameTo(destination)) {
                throw IllegalStateException("Não foi possível salvar uma dependência.")
            }
        } catch (error: Exception) {
            temporary.delete()
            throw error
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
