package com.mimi.assistant.ui.screens

import androidx.compose.runtime.Composable

@Composable
fun AppsScreen() = PhaseScreen(
    title = "Apps",
    intro = "App launching is not active yet.",
    plan = listOf(
        "Phase 4" to "Installed app list and launching by voice or tap",
        "Phase 5" to "Calling, WhatsApp and SMS with confirmation before anything is sent",
        "Phase 6" to "YouTube search and playback"
    )
)
