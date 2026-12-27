package com.example.myapp

import android.app.Activity
import android.content.Intent
import android.os.Build
import android.os.Bundle
import com.example.myapp.security.SessionManager
import com.example.myapp.service.DemoForegroundService
import com.example.myapp.ui.DemoScreen

class DemoActivity : Activity() {
    private val sessionManager by lazy { SessionManager(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val serviceIntent = Intent(this, DemoForegroundService::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(serviceIntent)
        } else {
            startService(serviceIntent)
        }

        val screen = DemoScreen(this) {
            stopService(serviceIntent)
            sessionManager.stopSession()
            finish()
        }
        setContentView(screen)
    }
}
