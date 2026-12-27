package com.example.myapp.ui

import android.content.Context
import android.widget.TextView

class StatusView(context: Context) : TextView(context) {
    init {
        textSize = 18f
        setPadding(0, 0, 0, 32)
    }

    fun updateStatus(permissionsGranted: Boolean, sessionActive: Boolean) {
        val permLabel = if (permissionsGranted) "Accordées" else "En attente"
        val sessionLabel = if (sessionActive) "Active" else "Arrêtée"
        text = "Permissions : $permLabel\nSession : $sessionLabel"
    }
}
