package com.jvrcoding.echojournal.echos.presentation.echos.models

import com.jvrcoding.echojournal.core.presentation.util.UiText
import com.jvrcoding.echojournal.echos.presentation.models.EchoUi

data class EchoDaySection(
    val dateHeader: UiText,
    val echos: List<EchoUi>
)
