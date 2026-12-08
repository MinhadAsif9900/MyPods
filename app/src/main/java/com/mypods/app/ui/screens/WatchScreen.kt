package com.mypods.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Watch
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mypods.app.bluetooth.BluetoothHelper
import com.mypods.app.bluetooth.PodDevice

@Composable
fun WatchScreen() {
    val context = LocalContext.current
    var devices by remember { mutableStateOf<List<PodDevice>>(emptyList()) }

    LaunchedEffect(Unit) {
        if (BluetoothHelper.hasConnectPermission(context)) {
            devices = BluetoothHelper.getBondedDevices(context).filter { !it.isAudioDevice }
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
        Text("Ultra 2 Watch", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(20.dp))

        if (!BluetoothHelper.hasConnectPermission(context)) {
            Text("Grant Bluetooth permission from the Earbuds tab first.", color = Color.Gray)
        } else if (devices.isEmpty()) {
            Text(
                "No paired watch found. Pair your Ultra 2 in system Bluetooth settings.\n\nNote: battery, steps, heart rate and watch-face transfer need the watch's own protocol - these unlock once that's identified.",
                color = Color.Gray
            )
        } else {
            LazyColumn {
                items(devices) { device ->
                    WatchRow(device)
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }
    }
}

@Composable
private fun WatchRow(device: PodDevice) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF121212))
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Filled.Watch, contentDescription = device.name, tint = Color(0xFFFF1A1A))
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(device.name, color = Color.White, fontWeight = FontWeight.SemiBold)
                Text(device.address, color = Color.Gray, fontSize = 12.sp)
            }
        }
    }
}
