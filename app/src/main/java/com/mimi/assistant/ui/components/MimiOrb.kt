package com.mimi.assistant.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.mimi.assistant.ui.theme.NeonBlue
import com.mimi.assistant.ui.theme.NeonPurple

enum class OrbState { Idle, Listening, Thinking, Speaking }

@Composable
fun MimiOrb(state: OrbState, modifier: Modifier = Modifier, size: Dp = 220.dp) {
    val pulsePeriod = when (state) {
        OrbState.Idle -> 4200
        OrbState.Listening -> 1500
        OrbState.Thinking -> 2400
        OrbState.Speaking -> 1000
    }
    val transition = rememberInfiniteTransition(label = "orb")
    val pulse by transition.animateFloat(
        initialValue = 0.94f,
        targetValue = 1.06f,
        animationSpec = infiniteRepeatable(
            animation = tween(pulsePeriod, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )
    val spin by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(pulsePeriod * 6, easing = LinearEasing)
        ),
        label = "spin"
    )

    Canvas(modifier.size(size)) {
        val c = center
        val r = this.size.minDimension / 2f
        val core = r * 0.52f * pulse

        // Outer glow
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    NeonBlue.copy(alpha = 0.38f),
                    NeonPurple.copy(alpha = 0.16f),
                    Color.Transparent
                ),
                center = c,
                radius = r
            ),
            radius = r,
            center = c
        )
        // Spinning colour body
        rotate(degrees = spin, pivot = c) {
            drawCircle(
                brush = Brush.sweepGradient(listOf(NeonBlue, NeonPurple, NeonBlue), center = c),
                radius = core,
                center = c
            )
        }
        // Soft highlight for depth
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color.White.copy(alpha = 0.55f), Color.Transparent),
                center = Offset(c.x - core * 0.3f, c.y - core * 0.3f),
                radius = core * 0.95f
            ),
            radius = core,
            center = c
        )
        // Thin ring
        drawCircle(
            color = Color.White.copy(alpha = 0.22f),
            radius = core * 1.2f,
            center = c,
            style = Stroke(width = 1.5.dp.toPx())
        )
    }
}
