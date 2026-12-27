package com.example.myapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import com.example.myapp.security.PermissionManager
import com.example.myapp.security.SessionManager
import com.example.myapp.ui.PermissionScreen
import com.example.myapp.ui.StatusView

class MainActivity : Activity() {
    private val permissionManager by lazy { PermissionManager(this) }
    private val sessionManager by lazy { SessionManager(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val statusView = StatusView(this)
        val permissionScreen = PermissionScreen(this) {
            permissionManager.requestRequiredPermissions(this)
        }
        val openDemoButton = Button(this).apply {
            text = "Ouvrir la démonstration"
            setOnClickListener {
                sessionManager.startSession()
                startActivity(Intent(this@MainActivity, DemoActivity::class.java))
            }
        }

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 64, 48, 48)
            addView(statusView)
            addView(permissionScreen)
            addView(openDemoButton)
        }
        setContentView(root)
        statusView.updateStatus(permissionManager.hasAllPermissions(), sessionManager.isActive())
    }
}
