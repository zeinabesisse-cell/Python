package com.example.myapp.network

import android.content.Context
import com.example.myapp.security.PermissionManager
import com.example.myapp.security.SessionManager

class PairingManager(private val context: Context) {
    private val sessionManager = SessionManager()

    fun checkConnection(): Boolean {
        if (!PermissionManager.isCameraPermissionGranted(context)) {
            return false
        }
        if (!PermissionManager.isMicrophonePermissionGranted(context)) {
            return false
        }
        return sessionManager.isSessionActive()
    }
}