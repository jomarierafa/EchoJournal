package com.jvrcoding.echojournal.echos.data.echo

import com.jvrcoding.echojournal.core.database.echo.EchoEntity
import com.jvrcoding.echojournal.core.database.echo_topic_relation.EchoWithTopics
import com.jvrcoding.echojournal.core.database.topic.TopicEntity
import com.jvrcoding.echojournal.echos.domain.echo.Echo
import java.time.Instant
import kotlin.time.Duration.Companion.milliseconds

fun EchoWithTopics.toEcho(): Echo {
    return Echo(
        mood = echo.mood,
        title = echo.title,
        note = echo.note,
        topics = topics.map { it.topic },
        audioFilePath = echo.audioFilePath,
        audioPlaybackLength = echo.audioPlaybackLength.milliseconds,
        audioAmplitudes = echo.audioAmplitudes,
        recordedAt = Instant.ofEpochMilli(this.echo.recordedAt),
        id = echo.echoId
    )
}

fun Echo.toEchoWithTopics(): EchoWithTopics {
    return EchoWithTopics(
        echo = EchoEntity(
            echoId = id ?: 0,
            title = title,
            mood = mood,
            recordedAt = recordedAt.toEpochMilli(),
            note = note,
            audioFilePath = audioFilePath,
            audioPlaybackLength = audioPlaybackLength.inWholeMilliseconds,
            audioAmplitudes = audioAmplitudes
        ),
        topics = topics.map { TopicEntity(it) }
    )
}