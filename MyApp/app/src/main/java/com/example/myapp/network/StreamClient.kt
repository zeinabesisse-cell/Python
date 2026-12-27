package com.example.myapp.network

class StreamClient(private val connection: LocalConnection) {
    fun sendFrame(data: ByteArray): Boolean = connection.connected && data.isNotEmpty()
}
