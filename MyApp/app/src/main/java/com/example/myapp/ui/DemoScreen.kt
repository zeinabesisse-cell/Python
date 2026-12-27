package com.example.myapp.ui

import android.content.Context
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class DemoScreen(
    context: Context,
    onStopClick: () -> Unit
) : LinearLayout(context) {
    init {
        orientation = VERTICAL
        setPadding(48, 64, 48, 48)
        addView(TextView(context).apply {
            text = "Service au premier plan actif (notification visible)."
            textSize = 18f
        })
        addView(Button(context).apply {
            text = "Arrêter le service"
            setOnClickListener { onStopClick() }
        })
    }
}
