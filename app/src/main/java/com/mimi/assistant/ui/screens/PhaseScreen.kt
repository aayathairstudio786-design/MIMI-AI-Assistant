package com.mimi.assistant.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mimi.assistant.ui.components.GlowCard
import com.mimi.assistant.ui.theme.TextHigh
import com.mimi.assistant.ui.theme.TextMuted

/** Shared layout for sections whose logic is built in a later phase. Lists exactly what will arrive and when. */
@Composable
fun PhaseScreen(title: String, intro: String, plan: List<Pair<String, String>>) {
    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(title, style = MaterialTheme.typography.titleMedium, color = TextHigh)
        Text(intro, style = MaterialTheme.typography.bodyMedium, color = TextMuted)
        plan.forEach { (phase, what) ->
            GlowCard {
                Text(phase, style = MaterialTheme.typography.labelMedium, color = TextMuted)
                Text(what, style = MaterialTheme.typography.bodyLarge, color = TextHigh)
            }
        }
    }
}
