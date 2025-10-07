package com.jvrcoding.echojournal.echos.di

import com.jvrcoding.echojournal.echos.data.audio.AndroidAudioPlayer
import com.jvrcoding.echojournal.echos.data.echo.RoomEchoDataSource
import com.jvrcoding.echojournal.echos.data.recording.AndroidVoiceRecorder
import com.jvrcoding.echojournal.echos.data.recording.InternalRecordingStorage
import com.jvrcoding.echojournal.echos.data.settings.DataStoreSettings
import com.jvrcoding.echojournal.echos.domain.audio.AudioPlayer
import com.jvrcoding.echojournal.echos.domain.echo.EchoDataSource
import com.jvrcoding.echojournal.echos.domain.recording.RecordingStorage
import com.jvrcoding.echojournal.echos.domain.recording.VoiceRecorder
import com.jvrcoding.echojournal.echos.domain.settings.SettingsPreferences
import com.jvrcoding.echojournal.echos.presentation.create_echo.CreateEchoViewModel
import com.jvrcoding.echojournal.echos.presentation.echos.EchosViewModel
import com.jvrcoding.echojournal.echos.presentation.settings.SettingsViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val echoModule = module {
    singleOf(::AndroidVoiceRecorder) bind VoiceRecorder::class
    singleOf(::InternalRecordingStorage) bind RecordingStorage::class
    singleOf(::AndroidAudioPlayer) bind AudioPlayer::class
    singleOf(::RoomEchoDataSource) bind EchoDataSource::class
    singleOf(::DataStoreSettings) bind SettingsPreferences::class

    viewModelOf(::EchosViewModel)
    viewModelOf(::CreateEchoViewModel)
    viewModelOf(::SettingsViewModel)
}