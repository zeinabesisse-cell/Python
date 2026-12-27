package com.example.myapp.capture

import android.content.Context
import android.media.MediaRecorder
import java.io.File

class MicrophoneCapture(context: Context) {
    private var recording = false
    private val mediaRecorder: MediaRecorder = MediaRecorder().apply {
        setAudioSource(MediaRecorder.AudioSource.MIC)
        setOutputFormat(MediaRecorder.OutputFormat.DEFAULT)
        setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
        setOutputFile(File(context.cacheDir, "microphone_capture.aac").absolutePath)
    }

    fun startRecording() {
        mediaRecorder.prepare()
        mediaRecorder.start()
        recording = true
    }

    fun stopRecording() {
        if (recording) {
            mediaRecorder.stop()
            recording = false
        }
        mediaRecorder.release()
    }

    fun isRecording(): Boolean {
        return recording
    }
}