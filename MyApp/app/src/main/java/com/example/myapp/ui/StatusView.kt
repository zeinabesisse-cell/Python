package com.example.myapp.ui

import android.content.Context
import android.graphics.Color
import android.util.AttributeSet
import android.widget.TextView

class StatusView(context: Context, attrs: AttributeSet?) : TextView(context, attrs)
{
    init {
        text = "Status View"
        textSize = 16f
        setTextColor(Color.BLACK)
    }
}