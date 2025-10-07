package com.jvrcoding.echojournal.echos.domain.audio

import kotlinx.coroutines.flow.StateFlow

interface AudioPlayer {
    val activeTrack: StateFlow<AudioTrack?>
    fun play(filePath: String, onCompleted: () -> Unit)
    fun pause()
    fun resume()
    fun stop()
}