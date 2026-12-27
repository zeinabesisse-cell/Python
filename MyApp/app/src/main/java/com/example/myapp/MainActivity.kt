package com.example.myapp

import android.content.Context
import com.example.myapp.security.PermissionManager
import com.example.myapp.security.SessionManager
import com.example.myapp.ui.DemoScreen
import com.example.myapp.ui.PermissionScreen
import com.example.myapp.service.DemoForegroundService
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.os.Bundle

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Check if permissions are granted
        if (PermissionManager.isCameraPermissionGranted(this) && 
PermissionManager.isMicrophonePermissionGranted(this)) {
            // Start demo screen
            startActivity(Intent(this, DemoScreen::class.java))
        } else {
            // Show permission screen
            startActivity(Intent(this, PermissionScreen::class.java))
        }

        // Check session status
        val sessionManager = SessionManager()
        if (sessionManager.isSessionActive()) {
            // Session is active
        } else {
            // Save new session
            sessionManager.saveSession("session123")
        }

        // Start foreground service for streaming
        startService(Intent(this, DemoForegroundService::class.java))
    }
}