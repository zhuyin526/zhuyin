package com.tianjizi.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tianjizi.app.rules.RuleUpdateWorker

val InkNavy = Color(0xFF0A1226)
val Gold = Color(0xFFE8BE60)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        RuleUpdateWorker.schedule(this)
        setContent { TianJiHome() }
    }
}

@Composable
fun TianJiHome() {
    var connected by remember { mutableStateOf(false) }
    var mode by remember { mutableStateOf("规则") }
    Column(
        Modifier.fillMaxSize().background(InkNavy).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("天机子", color = Gold, fontSize = 34.sp)
        Text("洞察天机 · 智能分流", color = Color(0xFF9FB4D8), fontSize = 14.sp)
        Spacer(Modifier.height(48.dp))
        Button(
            onClick = { connected = !connected },
            shape = CircleShape,
            modifier = Modifier.size(180.dp),
            colors = ButtonDefaults.buttonColors(containerColor = if (connected) Gold else Color(0xFF1B2A4A))
        ) { Text(if (connected) "已连接" else "连接", color = if (connected) InkNavy else Gold, fontSize = 22.sp) }
        Spacer(Modifier.height(32.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            listOf("规则", "全局", "直连").forEach { m ->
                FilterChip(selected = mode == m, onClick = { mode = m }, label = { Text(m) })
            }
        }
        Spacer(Modifier.height(24.dp))
        Text("当前节点: 自动选优 · 延迟 -- ms", color = Color.White)
        Text("规则集: 双源自动更新已开启", color = Color(0xFF9FB4D8), fontSize = 13.sp)
    }
}
