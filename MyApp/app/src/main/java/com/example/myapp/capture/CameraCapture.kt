package com.example.myapp.capture

import android.hardware.Camera
import android.util.Log

class CameraCapture {
    private val camera: Camera? = Camera.open()

    fun startCamera() {
        if (camera != null) {
            camera.apply {
                try {
                    this.startPreview()
                    Log.d("CameraCapture", "Camera started")
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
    }

    fun captureImage() {
        camera?.let {
            val parameters = it.parameters
            parameters.setPictureSize(640, 480)
            it.takePicture(null, null, object : Camera.ShutterCallback {
                override fun onShutter() {
                    Log.d("CameraCapture", "Shutter callback triggered")
                }
            }, null)
        }
    }

    fun releaseCamera() {
        camera?.release()
    }
}