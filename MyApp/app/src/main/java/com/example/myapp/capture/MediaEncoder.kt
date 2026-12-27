package com.example.myapp.capture

import android.media.MediaFormat

class MediaEncoder {
    fun createAudioFormat(sampleRate: Int = 44100, channelCount: Int = 1): MediaFormat {
        return MediaFormat.createAudioFormat(MediaFormat.MIMETYPE_AUDIO_AAC, sampleRate, channelCount)
    }
}
