package com.example.myapp.ui

import android.content.Context
import android.widget.TextView

class DemoScreen(context: Context) : TextView(context) {
    init {
        text = "Demo Screen Content"
    }
}