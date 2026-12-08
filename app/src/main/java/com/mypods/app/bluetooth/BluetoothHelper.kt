package com.mypods.app.bluetooth

import android.annotation.SuppressLint
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.content.ContextCompat

data class PodDevice(
    val name: String,
    val address: String,
    val isAudioDevice: Boolean
)

object BluetoothHelper {

    fun hasConnectPermission(context: Context): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            ContextCompat.checkSelfPermission(
                context,
                android.Manifest.permission.BLUETOOTH_CONNECT
            ) == PackageManager.PERMISSION_GRANTED
        } else {
            true // BLUETOOTH permission is granted at install time pre-Android 12
        }
    }

    fun isBluetoothEnabled(): Boolean {
        val adapter = BluetoothAdapter.getDefaultAdapter()
        return adapter != null && adapter.isEnabled
    }

    /**
     * Returns real paired/bonded devices from the system Bluetooth settings.
     * No simulated or placeholder data - if nothing is paired, the list is empty.
     */
    @SuppressLint("MissingPermission")
    fun getBondedDevices(context: Context): List<PodDevice> {
        if (!hasConnectPermission(context)) return emptyList()
        val adapter = BluetoothAdapter.getDefaultAdapter() ?: return emptyList()
        if (!adapter.isEnabled) return emptyList()

        return adapter.bondedDevices.map { device: BluetoothDevice ->
            val deviceClass = device.bluetoothClass?.majorDeviceClass
            val isAudio = deviceClass == android.bluetooth.BluetoothClass.Device.Major.AUDIO_VIDEO
            PodDevice(
                name = device.name ?: "Unknown device",
                address = device.address,
                isAudioDevice = isAudio
            )
        }
    }
}
