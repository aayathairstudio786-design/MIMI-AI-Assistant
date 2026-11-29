package com.mimi.assistant.ui.screens

import androidx.compose.runtime.Composable

@Composable
fun SettingsScreen() = PhaseScreen(
    title = "Settings",
    intro = "Nothing here can be changed yet. Each group appears with the feature it controls.",
    plan = listOf(
        "Phase 2" to "Gemini API key, model, response language, personality, connection test",
        "Phase 3" to "Voice, wake word and microphone controls",
        "Phase 9" to "Permissions, privacy, theme, backup, about"
    )
)
