package com.example.myapp.network

import java.io.BufferedReader
import java.io.InputStream
import java.io.InputStreamReader
import java.io.OutputStream
import java.net.Socket

class LocalConnection(
    host: String = "localhost",
    port: Int = 8080
) {
    private val socket: Socket = Socket(host, port)
    private val inputStream: InputStream = socket.getInputStream()
    private val outputStream: OutputStream = socket.getOutputStream()

    fun send(data: String) {
        outputStream.write(data.toByteArray())
        outputStream.flush()
    }

    fun receive(): String {
        val reader = BufferedReader(InputStreamReader(inputStream))
        return reader.readLine() ?: ""
    }

    fun disconnect() {
        socket.close()
    }
}