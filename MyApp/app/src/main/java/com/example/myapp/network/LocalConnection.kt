package com.example.myapp.network

class LocalConnection {
    var connected: Boolean = false
        private set

    fun connect(host: String, port: Int): Boolean {
        connected = host.isNotBlank() && port in 1..65535
        return connected
    }

    fun disconnect() {
        connected = false
    }
}
