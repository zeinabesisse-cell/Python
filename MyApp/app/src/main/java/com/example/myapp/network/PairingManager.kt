package com.example.myapp.network

class PairingManager {
    var pairedDeviceId: String? = null
        private set

    fun pair(deviceId: String) {
        pairedDeviceId = deviceId
    }

    fun unpair() {
        pairedDeviceId = null
    }
}
