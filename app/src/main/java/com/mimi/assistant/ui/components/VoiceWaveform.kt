package com.mimi.assistant.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.unit.dp
import com.mimi.assistant.ui.theme.NeonBlue
import com.mimi.assistant.ui.theme.NeonPurple
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.sin

@Composable
fun VoiceWaveform(active: Boolean, modifier: Modifier = Modifier, bars: Int = 30) {
    val transition = rememberInfiniteTransition(label = "wave")
    val phase by transition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * PI).toFloat(),
        animationSpec = infiniteRepeatable(tween(1400, easing = LinearEasing)),
        label = "phase"
    )

    Canvas(modifier.fillMaxWidth().height(48.dp)) {
        val slot = size.width / bars
        for (i in 0 until bars) {
            val shape = 0.6f + 0.4f * abs(sin(i * 0.9f))
            val amp = if (active) 0.2f + 0.8f * abs(sin(phase + i * 0.45f)) * shape else 0.07f
            val h = size.height * amp
            val x = slot * i + slot / 2f
            drawLine(
                color = lerp(NeonBlue, NeonPurple, i / (bars - 1f)),
                start = Offset(x, size.height / 2f - h / 2f),
                end = Offset(x, size.height / 2f + h / 2f),
                strokeWidth = slot * 0.45f,
                cap = StrokeCap.Round
            )
        }
    }
}
