package com.mimi.assistant.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.mimi.assistant.ui.UiState
import com.mimi.assistant.ui.components.InputBar
import com.mimi.assistant.ui.components.MessageBubble
import com.mimi.assistant.ui.components.MimiOrb
import com.mimi.assistant.ui.components.OrbState
import com.mimi.assistant.ui.components.VoiceWaveform
import com.mimi.assistant.ui.theme.Hairline
import com.mimi.assistant.ui.theme.NeonBlue
import com.mimi.assistant.ui.theme.NeonPurple
import com.mimi.assistant.ui.theme.Panel
import com.mimi.assistant.ui.theme.StatusGreen
import com.mimi.assistant.ui.theme.TextHigh
import com.mimi.assistant.ui.theme.TextMuted

private val quickActions = listOf(
    "YouTube kholo",
    "Remind me at 8 PM",
    "Open WhatsApp",
    "Explain this code"
)

@Composable
fun HomeScreen(ui: UiState, onSend: (String) -> Unit, onMic: () -> Unit) {
    var draft by rememberSaveable { mutableStateOf("") }

    Column(
        Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp)
            .imePadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("MIMI", style = MaterialTheme.typography.headlineMedium, color = TextHigh)
            StatusPill(ui.orb)
        }

        BoxWithConstraints(
            Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            MimiOrb(ui.orb, size = minOf(maxHeight, maxWidth, 260.dp))
        }

        VoiceWaveform(active = ui.orb == OrbState.Listening || ui.orb == OrbState.Speaking)
        Spacer(Modifier.height(12.dp))

        Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            ui.messages.takeLast(2).forEach { MessageBubble(it) }
        }
        Spacer(Modifier.height(12.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(quickActions) { label ->
                val shape = RoundedCornerShape(50)
                Text(
                    label,
                    style = MaterialTheme.typography.labelMedium,
                    color = TextHigh,
                    modifier = Modifier
                        .clip(shape)
                        .border(1.dp, Hairline, shape)
                        .clickable { draft = label }
                        .padding(horizontal = 14.dp, vertical = 8.dp)
                )
            }
        }
        Spacer(Modifier.height(10.dp))

        InputBar(
            value = draft,
            onValueChange = { draft = it },
            onSend = {
                onSend(draft)
                draft = ""
            },
            onMic = onMic,
            micActive = ui.orb == OrbState.Listening
        )
        Spacer(Modifier.height(10.dp))
    }
}

@Composable
private fun StatusPill(state: OrbState) {
    val (label, dot) = when (state) {
        OrbState.Idle -> "Ready" to StatusGreen
        OrbState.Listening -> "Listening" to NeonBlue
        OrbState.Thinking -> "Thinking" to NeonPurple
        OrbState.Speaking -> "Speaking" to NeonPurple
    }
    val shape = RoundedCornerShape(50)
    Row(
        Modifier
            .clip(shape)
            .background(Panel)
            .border(1.dp, Hairline, shape)
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Spacer(Modifier.size(8.dp).background(dot, CircleShape))
        Text(label, style = MaterialTheme.typography.labelMedium, color = TextMuted)
    }
}
