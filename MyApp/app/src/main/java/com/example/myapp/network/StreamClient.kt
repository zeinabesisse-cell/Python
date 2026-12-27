package com.example.myapp.network

class StreamClient {
    private val localConnection = LocalConnection()

    fun sendData(data: String) {
        localConnection.send(data)
    }

    fun receiveData(): String {
        return localConnection.receive()
    }

    fun disconnect() {
        localConnection.disconnect()
    }
}