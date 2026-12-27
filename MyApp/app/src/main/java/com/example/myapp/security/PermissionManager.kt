package com.example.myapp.security

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build

class PermissionManager(private val context: Context) {
    private val requiredPermissions = arrayOf(
        Manifest.permission.CAMERA,
        Manifest.permission.RECORD_AUDIO
    )

    fun hasAllPermissions(): Boolean = requiredPermissions.all {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            context.checkSelfPermission(it) == PackageManager.PERMISSION_GRANTED
        } else {
            true
        }
    }

    fun requestRequiredPermissions(activity: Activity, requestCode: Int = 100) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            activity.requestPermissions(requiredPermissions, requestCode)
        }
    }
}
