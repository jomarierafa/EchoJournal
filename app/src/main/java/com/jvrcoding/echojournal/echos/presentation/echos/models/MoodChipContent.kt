package com.jvrcoding.echojournal.echos.presentation.echos.models

import com.jvrcoding.echojournal.R
import com.jvrcoding.echojournal.core.presentation.util.UiText

data class MoodChipContent(
    val iconsRes: List<Int> = emptyList(),
    val title: UiText = UiText.StringResource(R.string.all_moods)
)
