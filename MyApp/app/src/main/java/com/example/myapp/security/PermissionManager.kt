package com.example.myapp.security

import android.content.Context
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat
import android.Manifest

class PermissionManager {
    companion object {
        fun isCameraPermissionGranted(context: Context): Boolean {
            return ContextCompat.checkSelfPermission(context, 
Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
        }

        fun isMicrophonePermissionGranted(context: Context): Boolean {
            return ContextCompat.checkSelfPermission(context, 
Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
        }
    }
}