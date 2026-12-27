package com.example.myapp.capture

import android.media.MediaCodec
import android.media.MediaFormat
import java.nio.ByteBuffer

class MediaEncoder {
    private val mediaCodec: MediaCodec =
        MediaCodec.createEncoderByType(MediaFormat.MIMETYPE_AUDIO_AAC)
    private var inputBuffers: Array<ByteBuffer> = emptyArray()
    private var outputBuffers: Array<ByteBuffer> = emptyArray()

    init {
        val format = MediaFormat.createAudioFormat(
            MediaFormat.MIMETYPE_AUDIO_AAC,
            44100,
            1
        )
        format.setInteger(MediaFormat.KEY_BIT_RATE, 64000)
        format.setInteger(MediaFormat.KEY_SAMPLE_RATE, 44100)
        format.setInteger(MediaFormat.KEY_CHANNEL_COUNT, 1)
        format.setInteger(MediaFormat.KEY_AAC_OBJECT_TYPE, MediaFormat.AAC_OBJECT_TYPE_MP4_AAC)

        mediaCodec.configure(format, null, null, MediaCodec.CONFIGURE_FLAG_ENCODE)
    }

    fun startEncoding() {
        mediaCodec.start()
        inputBuffers = mediaCodec.inputBuffers
        outputBuffers = mediaCodec.outputBuffers
    }

    fun encodeAudio(input: ByteArray): ByteArray {
        val inputIndex = mediaCodec.dequeueInputBuffer(1000)
        if (inputIndex < 0) {
            return ByteArray(0)
        }

        val inputBuffer = inputBuffers[inputIndex]
        inputBuffer.clear()
        val bytesToWrite = minOf(input.size, inputBuffer.remaining())
        inputBuffer.put(input, 0, bytesToWrite)
        mediaCodec.queueInputBuffer(inputIndex, 0, bytesToWrite, 0, 0)

        val bufferInfo = MediaCodec.BufferInfo()
        val outputIndex = mediaCodec.dequeueOutputBuffer(bufferInfo, 1000)
        if (outputIndex < 0) {
            return ByteArray(0)
        }

        val outputBuffer = outputBuffers[outputIndex]
        outputBuffer.position(bufferInfo.offset)
        outputBuffer.limit(bufferInfo.offset + bufferInfo.size)
        val output = ByteArray(bufferInfo.size)
        outputBuffer.get(output)
        mediaCodec.releaseOutputBuffer(outputIndex, false)
        return output
    }

    fun stopEncoding() {
        mediaCodec.stop()
        mediaCodec.release()
    }
}