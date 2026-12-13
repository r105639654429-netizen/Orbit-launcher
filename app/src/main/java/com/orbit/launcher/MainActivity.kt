package com.orbit.launcher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

private val OrbitBackground = Color(0xFF080B12)
private val OrbitPanel = Color(0xFF111827)
private val OrbitIce = Color(0xFFBDEBFF)
private val OrbitMuted = Color(0xFF8B9AAF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { OrbitApp() } }
    }
}

@Composable
private fun OrbitApp() {
    var showVersions by remember { mutableStateOf(false) }
    var selectedVersion by remember { mutableStateOf("1.21.4") }

    if (showVersions) {
        VersionPicker(
            selectedVersion = selectedVersion,
            onBack = { showVersions = false },
            onSelect = {
                selectedVersion = it
                showVersions = false
            }
        )
    } else {
        OrbitHome(
            selectedVersion = selectedVersion,
            onOpenVersions = { showVersions = true }
        )
    }
}

@Composable
private fun OrbitHome(selectedVersion: String, onOpenVersions: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var installing by remember { mutableStateOf(false) }
    var progress by remember { mutableFloatStateOf(0f) }
    var status by remember { mutableStateOf("O instalador prepara somente o arquivo client do Minecraft.") }
    var statusIsError by remember { mutableStateOf(false) }

    Surface(Modifier.fillMaxSize(), color = OrbitBackground) {
        Column(
            Modifier.fillMaxSize().padding(22.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("ORBIT", color = OrbitIce, fontSize = 27.sp,
                        fontWeight = FontWeight.Black, letterSpacing = 4.sp)
                    Text("JAVA EDITION LAUNCHER", color = OrbitMuted,
                        fontSize = 10.sp, letterSpacing = 2.sp)
                }
                Text("v0.3.0", color = OrbitMuted, fontSize = 11.sp)
            }

            Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Column(
                    Modifier.fillMaxWidth()
                        .background(OrbitPanel, RoundedCornerShape(22.dp))
                        .padding(22.dp)
                ) {
                    Text("PRONTO PARA EXPLORAR?", color = OrbitIce,
                        fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                    Spacer(Modifier.height(12.dp))
                    Text("Minecraft Java", color = Color.White,
                        fontSize = 23.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(5.dp))
                    Text("Versão selecionada: $selectedVersion", color = OrbitMuted, fontSize = 13.sp)
                    Spacer(Modifier.height(16.dp))
                    OutlinedButton(
                        onClick = onOpenVersions,
                        modifier = Modifier.fillMaxWidth(),
                        enabled = !installing,
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = OrbitIce)
                    ) { Text("ESCOLHER VERSÃO") }
                }
                Spacer(Modifier.height(16.dp))
                Button(
                    onClick = {
                        scope.launch {
                            installing = true
                            progress = 0f
                            statusIsError = false
                            status = "Obtendo metadados oficiais..."
                            try {
                                val version = MojangVersionRepository.fetchVersions()
                                    .firstOrNull { it.id == selectedVersion }
                                    ?: throw IllegalStateException("Versão não encontrada no manifesto oficial.")
                                val result = MinecraftVersionInstaller.install(
                                    version = version,
                                    appFilesDir = context.filesDir
                                ) { downloaded, total ->
                                    if (total > 0L) {
                                        progress = (downloaded.toFloat() / total.toFloat()).coerceIn(0f, 1f) * 0.25f
                                        status = "Baixando arquivo principal: ${(progress * 4 * 100).toInt()}%"
                                    } else {
                                        status = "Baixando arquivo principal..."
                                    }
                                }
                                status = "Baixando bibliotecas e assets..."
                                MinecraftGameFilesInstaller.installLibrariesAndAssets(
                                    metadataFile = result.metadataFile,
                                    appFilesDir = context.filesDir
                                ) { stage, completed, total ->
                                    progress = 0.25f + (completed.toFloat() / total.coerceAtLeast(1)) * 0.75f
                                    status = "$stage: $completed/$total"
                                }
                                progress = 1f
                                status = "Arquivos principais, bibliotecas e assets de ${result.versionId} preparados."
                            } catch (error: Exception) {
                                statusIsError = true
                                status = error.message ?: "Não foi possível baixar esta versão."
                            } finally {
                                installing = false
                            }
                        }
                    },
                    enabled = !installing,
                    modifier = Modifier.fillMaxWidth().height(58.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = OrbitIce, contentColor = Color(0xFF07111B)
                    )
                ) {
                    Text(if (installing) "BAIXANDO..." else "BAIXAR VERSÃO",
                        fontSize = 16.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
                }
                if (installing) {
                    Spacer(Modifier.height(12.dp))
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier.fillMaxWidth(),
                        color = OrbitIce,
                        trackColor = OrbitPanel
                    )
                }
                Spacer(Modifier.height(10.dp))
                Text(status, color = if (statusIsError) Color(0xFFFF8A8A) else OrbitMuted,
                    fontSize = 11.sp)
                Spacer(Modifier.height(12.dp))
                OutlinedButton(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = false
                ) { Text("JOGAR — EM DESENVOLVIMENTO") }
                Spacer(Modifier.height(8.dp))
                Text("O JAR baixado ainda não é suficiente para iniciar o jogo.",
                    color = OrbitMuted, fontSize = 10.sp)
            }

            Text("ORBIT LAUNCHER  •  v0.3.0", color = OrbitMuted, fontSize = 10.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally))
        }
    }
}

@Composable
private fun VersionPicker(
    selectedVersion: String,
    onBack: () -> Unit,
    onSelect: (String) -> Unit
) {
    val scope = rememberCoroutineScope()
    var versions by remember { mutableStateOf<List<MinecraftVersion>>(emptyList()) }
    var loading by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }

    fun loadVersions() {
        scope.launch {
            loading = true
            error = null
            try {
                versions = MojangVersionRepository.fetchVersions()
            } catch (e: Exception) {
                error = e.message ?: "Não foi possível carregar as versões."
            } finally {
                loading = false
            }
        }
    }

    LaunchedEffect(Unit) { loadVersions() }

    Surface(Modifier.fillMaxSize(), color = OrbitBackground) {
        Column(Modifier.fillMaxSize().padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Voltar", tint = OrbitIce)
                }
                Text("VERSÕES DO MINECRAFT", color = OrbitIce,
                    fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(Modifier.weight(1f))
                IconButton(onClick = { loadVersions() }, enabled = !loading) {
                    Icon(Icons.Default.Refresh, contentDescription = "Atualizar", tint = OrbitIce)
                }
            }
            Text("Selecione uma versão disponível no manifesto oficial.",
                color = OrbitMuted, fontSize = 12.sp, modifier = Modifier.padding(8.dp))
            if (loading) {
                LinearProgressIndicator(
                    Modifier.fillMaxWidth(),
                    color = OrbitIce,
                    trackColor = OrbitPanel
                )
                Text("Buscando versões...", color = OrbitMuted,
                    modifier = Modifier.padding(12.dp))
            }
            error?.let {
                Text(it, color = Color(0xFFFF8A8A), modifier = Modifier.padding(12.dp))
                OutlinedButton(onClick = { loadVersions() }) { Text("TENTAR NOVAMENTE") }
            }
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(versions, key = { it.id }) { version ->
                    Row(
                        Modifier.fillMaxWidth()
                            .background(OrbitPanel, RoundedCornerShape(12.dp))
                            .clickable { onSelect(version.id) }
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text(version.id, color = Color.White,
                                fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
                            Text(
                                if (version.type == "release") "Versão estável"
                                else if (version.type == "snapshot") "Snapshot"
                                else version.type.uppercase(),
                                color = OrbitMuted, fontSize = 11.sp
                            )
                        }
                        if (version.id == selectedVersion) {
                            Text("SELECIONADA", color = OrbitIce,
                                fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
