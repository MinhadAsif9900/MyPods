package com.mypods.app.ui.screens

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Headset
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
fun EarbudsScreen() {
    val context = LocalContext.current
    var hasPermission by remember { mutableStateOf(BluetoothHelper.hasConnectPermission(context)) }
    var devices by remember { mutableStateOf<List<PodDevice>>(emptyList()) }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasPermission = granted
        if (granted) devices = BluetoothHelper.getBondedDevices(context)
    }

    LaunchedEffect(hasPermission) {
        if (hasPermission) devices = BluetoothHelper.getBondedDevices(context)
    }

    Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
        Text("Earbuds", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(20.dp))

        if (!hasPermission && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            Text(
                "Bluetooth permission is needed to see your paired earbuds.",
                color = Color.Gray
            )
            Spacer(modifier = Modifier.height(12.dp))
            Button(
                onClick = { permissionLauncher.launch(Manifest.permission.BLUETOOTH_CONNECT) },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF1A1A))
            ) {
                Text("Grant Bluetooth Permission")
            }
        } else if (!BluetoothHelper.isBluetoothEnabled()) {
            Text("Bluetooth is turned off. Turn it on to see paired devices.", color = Color.Gray)
        } else if (devices.isEmpty()) {
            Text("No paired audio devices found. Pair your earbuds in system Bluetooth settings first.", color = Color.Gray)
        } else {
            LazyColumn {
                items(devices) { device ->
                    EarbudRow(device)
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }
    }
}

@Composable
private fun EarbudRow(device: PodDevice) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF121212))
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Filled.Headset, contentDescription = device.name, tint = Color(0xFFFF1A1A))
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(device.name, color = Color.White, fontWeight = FontWeight.SemiBold)
                Text(device.address, color = Color.Gray, fontSize = 12.sp)
            }
        }
    }
}
