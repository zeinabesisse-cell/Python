package com.example.myapp.security

import android.content.Context

class SessionManager(context: Context) {
    private val prefs = context.getSharedPreferences("myapp_session", Context.MODE_PRIVATE)

    fun startSession() {
        prefs.edit().putBoolean("active", true).apply()
    }

    fun stopSession() {
        prefs.edit().putBoolean("active", false).apply()
    }

    fun isActive(): Boolean = prefs.getBoolean("active", false)
}
