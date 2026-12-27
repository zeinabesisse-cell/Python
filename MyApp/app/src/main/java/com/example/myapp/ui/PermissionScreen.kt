package com.example.myapp.ui

import android.content.Context
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class PermissionScreen(
    context: Context,
    onRequestClick: () -> Unit
) : LinearLayout(context) {
    init {
        orientation = VERTICAL
        setPadding(0, 0, 0, 32)
        addView(TextView(context).apply {
            text = "MyApp a besoin de la caméra et du micro après votre accord."
        })
        addView(Button(context).apply {
            text = "Autoriser caméra et micro"
            setOnClickListener { onRequestClick() }
        })
    }
}
