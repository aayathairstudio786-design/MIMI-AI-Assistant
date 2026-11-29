package com.mimi.assistant.ui.screens

import androidx.compose.runtime.Composable

@Composable
fun TasksScreen() = PhaseScreen(
    title = "Tasks",
    intro = "Reminders and saved notes are not active yet. They need the database and alarm scheduling first.",
    plan = listOf(
        "Phase 7" to "Scheduled reminders with notifications, repeat rules, priority and history",
        "Phase 7" to "Saved notes, kept separate from reminders"
    )
)
