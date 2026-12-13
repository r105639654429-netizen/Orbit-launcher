package com.orbit.launcher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val OrbitBackground = Color(0xFF080B12)
private val OrbitPanel = Color(0xFF111827)
private val OrbitIce = Color(0xFFBDEBFF)
private val OrbitMuted = Color(0xFF8B9AAF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { OrbitHome() } }
    }
}

@Composable
private fun OrbitHome() {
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
                IconButton(onClick = { }) {
                    Icon(Icons.Default.Menu, contentDescription = "Menu",
                        tint = OrbitIce, modifier = Modifier.size(28.dp))
                }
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
                    Text("Versão selecionada: 1.21.4", color = OrbitMuted, fontSize = 13.sp)
                }
                Spacer(Modifier.height(24.dp))
                Button(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth().height(58.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = OrbitIce, contentColor = Color(0xFF07111B)
                    )
                ) {
                    Text("JOGAR", fontSize = 17.sp, fontWeight = FontWeight.Black,
                        letterSpacing = 3.sp)
                }
                Spacer(Modifier.height(14.dp))
                Text("O mecanismo de execução será integrado na próxima etapa.",
                    color = OrbitMuted, fontSize = 11.sp)
            }

            Text("ORBIT LAUNCHER  •  v0.1.0", color = OrbitMuted, fontSize = 10.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally))
        }
    }
}
