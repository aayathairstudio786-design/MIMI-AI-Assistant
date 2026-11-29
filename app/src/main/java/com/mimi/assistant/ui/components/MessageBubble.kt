package com.mimi.assistant.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import com.mimi.assistant.ui.ChatMessage
import com.mimi.assistant.ui.theme.NeonBlue
import com.mimi.assistant.ui.theme.NeonPurple
import com.mimi.assistant.ui.theme.PanelRaised
import com.mimi.assistant.ui.theme.TextHigh

@Composable
fun MessageBubble(message: ChatMessage, modifier: Modifier = Modifier) {
    val shape = RoundedCornerShape(18.dp)
    val fill = if (message.fromUser) {
        Brush.linearGradient(listOf(NeonBlue.copy(alpha = 0.28f), NeonPurple.copy(alpha = 0.28f)))
    } else {
        Brush.linearGradient(listOf(PanelRaised, PanelRaised))
    }
    Row(
        modifier.fillMaxWidth(),
        horizontalArrangement = if (message.fromUser) Arrangement.End else Arrangement.Start
    ) {
        Box(
            Modifier
                .widthIn(max = 300.dp)
                .background(fill, shape)
                .padding(horizontal = 14.dp, vertical = 10.dp)
        ) {
            Text(message.text, style = MaterialTheme.typography.bodyMedium, color = TextHigh)
        }
    }
}
