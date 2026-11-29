package com.mimi.assistant.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.mimi.assistant.ui.theme.Hairline
import com.mimi.assistant.ui.theme.NeonBlue
import com.mimi.assistant.ui.theme.NeonPurple
import com.mimi.assistant.ui.theme.Panel
import com.mimi.assistant.ui.theme.TextHigh
import com.mimi.assistant.ui.theme.TextMuted

@Composable
fun InputBar(
    value: String,
    onValueChange: (String) -> Unit,
    onSend: () -> Unit,
    onMic: () -> Unit,
    micActive: Boolean,
    modifier: Modifier = Modifier
) {
    Row(
        modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.weight(1f),
            placeholder = { Text("Type or say a command", color = TextMuted) },
            singleLine = true,
            shape = RoundedCornerShape(28.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = NeonBlue,
                unfocusedBorderColor = Hairline,
                focusedTextColor = TextHigh,
                unfocusedTextColor = TextHigh,
                cursorColor = NeonBlue,
                focusedContainerColor = Panel,
                unfocusedContainerColor = Panel
            ),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
            keyboardActions = KeyboardActions(onSend = { onSend() }),
            trailingIcon = {
                IconButton(onClick = onSend, enabled = value.isNotBlank()) {
                    Icon(
                        Icons.AutoMirrored.Filled.Send,
                        contentDescription = "Send",
                        tint = if (value.isNotBlank()) NeonBlue else TextMuted
                    )
                }
            }
        )
        MicButton(onClick = onMic, active = micActive)
    }
}

@Composable
fun MicButton(onClick: () -> Unit, active: Boolean, modifier: Modifier = Modifier) {
    Box(
        modifier
            .size(56.dp)
            .clip(CircleShape)
            .background(Brush.linearGradient(listOf(NeonBlue, NeonPurple)))
            .then(if (active) Modifier.border(2.dp, Color.White, CircleShape) else Modifier)
            .clickable(role = Role.Button, onClick = onClick)
            .semantics { contentDescription = if (active) "Stop listening" else "Start listening" },
        contentAlignment = Alignment.Center
    ) {
        Canvas(Modifier.size(26.dp)) {
            val w = size.width
            val h = size.height
            val ink = Color.Black
            drawRoundRect(
                color = ink,
                topLeft = Offset(w * 0.38f, h * 0.10f),
                size = Size(w * 0.24f, h * 0.45f),
                cornerRadius = CornerRadius(w * 0.12f)
            )
            drawArc(
                color = ink,
                startAngle = 0f,
                sweepAngle = 180f,
                useCenter = false,
                topLeft = Offset(w * 0.26f, h * 0.28f),
                size = Size(w * 0.48f, h * 0.44f),
                style = Stroke(width = w * 0.07f, cap = StrokeCap.Round)
            )
            drawLine(
                color = ink,
                start = Offset(w * 0.5f, h * 0.72f),
                end = Offset(w * 0.5f, h * 0.88f),
                strokeWidth = w * 0.07f,
                cap = StrokeCap.Round
            )
        }
    }
}
