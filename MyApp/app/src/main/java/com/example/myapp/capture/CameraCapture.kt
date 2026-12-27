package com.example.myapp.capture

class CameraCapture {
    var isRunning: Boolean = false
        private set

    fun start() {
        isRunning = true
    }

    fun stop() {
        isRunning = false
    }
}
