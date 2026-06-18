package com.hetanshis.whowantstobeamillionaire

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hetanshis.whowantstobeamillionaire.ui.theme.*
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlin.random.Random

// Activity shown when the player answers the final question correctly
class WinActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Quick toast to celebrate the win as soon as the screen loads
        Toast.makeText(this, "🎉 You won $1,000,000!", Toast.LENGTH_LONG).show()

        // Build the full celebration screen using Jetpack Compose UI
        setContent {
            MillionaireAppTheme {
                WinScreen(
                    onPlayAgain = {
                        // Restart the game from the first question
                        startActivity(Intent(this, Question1Activity::class.java))
                        finish()
                    }
                )
            }
        }
    }
}

@Composable
private fun WinScreen(onPlayAgain: () -> Unit) {

    // Animated gradient background
    val bgShift by rememberInfiniteTransition(label = "bg")
        .animateFloat(
            initialValue = 0f,
            targetValue = 1000f,
            animationSpec = infiniteRepeatable(
                animation = tween(8000),
                repeatMode = RepeatMode.Reverse
            ),
            label = "bgShift"
        )

    // Background gradient with motion applied
    val gradient = Brush.linearGradient(
        0.0f to AppDeepBlue,
        0.5f to AppRoyalBlue,
        1.0f to AppDeepBlue,
        start = Offset(bgShift, 0f),
        end = Offset(0f, bgShift)
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
            .padding(20.dp)
    ) {

        // Animated confetti drawn behind everything else
        ConfettiLayer(
            modifier = Modifier
                .fillMaxSize()
                .align(Alignment.Center)
        )

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // Title uses a small pulsing effect to feel lively
            val pulse by rememberInfiniteTransition(label = "title")
                .animateFloat(
                    initialValue = 0.95f,
                    targetValue = 1.08f,
                    animationSpec = infiniteRepeatable(
                        tween(900, easing = FastOutSlowInEasing),
                        RepeatMode.Reverse
                    ),
                    label = "titleScale"
                )

            Text(
                text = "Congratulations!",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontSize = 32.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = AppGold
                ),
                modifier = Modifier.graphicsLayerScale(pulse)
            )

            Spacer(Modifier.height(8.dp))

            // Emoji bounce animation before revealing the prize text
            var showAmount by remember { mutableStateOf(false) }
            val bounce = remember { Animatable(0f) }

            LaunchedEffect(Unit) {
                bounce.snapTo(0f)
                bounce.animateTo(
                    1f,
                    animationSpec = spring(
                        stiffness = Spring.StiffnessLow,
                        dampingRatio = Spring.DampingRatioLowBouncy
                    )
                )
                // After the bounce ends, show the amount
                showAmount = true
            }

            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .offset(y = (-8).dp)
                    .graphicsLayerScale(0.6f + 0.4f * bounce.value)
            ) {
                Text(text = "🤑", fontSize = 64.sp)
            }

            // Fade-in text that reveals the $1,000,000 prize
            AnimatedVisibility(
                visible = showAmount,
                enter = fadeIn(tween(500)),
                exit = fadeOut()
            ) {
                Text(
                    text = "You are a Millionaire!\n$1,000,000",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = AppDarkText
                    ),
                    modifier = Modifier.padding(top = 6.dp),
                    lineHeight = 26.sp
                )
            }

            Spacer(Modifier.height(24.dp))

            // Button to restart the game
            Button(
                onClick = onPlayAgain,
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppButtonBg,
                    contentColor = AppDarkText
                ),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.fillMaxWidth(0.65f)
            ) {
                Text("Play Again", style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}


// Draws and animates multiple confetti particles across the screen
@Composable
private fun ConfettiLayer(
    modifier: Modifier = Modifier,
    particleCount: Int = 120
) {
    val particles = remember { mutableStateListOf<Confetti>() }

    // Color palette used for the confetti pieces
    val colors = remember {
        listOf(
            AppGold, AppMint, Color(0xFFFF6B6B),
            Color(0xFFB28DFF), Color(0xFF4DD0E1), Color(0xFFFFD166)
        )
    }

    // Create all particles once when the composable enters composition
    LaunchedEffect(Unit) {
        val rnd = Random(System.currentTimeMillis())
        repeat(particleCount) { particles += Confetti.random(rnd, colors) }
    }

    // Update particle positions over time
    LaunchedEffect(particles) {
        val ctx = currentCoroutineContext()
        while (ctx.isActive) {
            particles.forEach { c ->
                c.y += c.speed / 60f                                   // falling down
                c.x += kotlin.math.sin(c.t * c.swaySpeed) * 0.9f       // horizontal sway
                c.t += 1f / 60f
                c.rotation = (c.rotation + c.spinSpeed).let { if (it > 360f) it - 360f else it }

                // Reset particle when it falls off screen
                if (c.y > c.canvasHeight + 24f) c.resetTop()
            }
            delay(16L) // ~60fps
        }
    }

    // Draw the rectangular confetti pieces with rotation
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        particles.forEach { p ->
            p.canvasWidth = w
            p.canvasHeight = h

            rotate(p.rotation, pivot = Offset(p.x, p.y)) {
                drawRect(
                    color = p.color,
                    topLeft = Offset(p.x, p.y),
                    size = androidx.compose.ui.geometry.Size(p.size, p.size * 0.35f)
                )
            }
        }
    }
}

private data class Confetti(
    var x: Float,
    var y: Float,
    var size: Float,
    var color: Color,
    var rotation: Float,
    var spinSpeed: Float,
    var speed: Float,
    var swaySpeed: Float,
    var t: Float = 0f,
    var canvasWidth: Float = 1080f,
    var canvasHeight: Float = 1920f
) {

    // Reset a particle to the top
    fun resetTop() {
        x = (0..canvasWidth.toInt()).random().toFloat()
        y = -20f
        size = 6f + Random.nextFloat() * 12f
        rotation = Random.nextFloat() * 360f
        spinSpeed = 2f + Random.nextFloat() * 6f
        speed = 120f + Random.nextFloat() * 260f
        swaySpeed = 1.5f + Random.nextFloat() * 2.5f
        t = 0f
    }

    // Create a new confetti particle
    companion object {
        fun random(rnd: Random, colors: List<Color>): Confetti {
            return Confetti(
                x = rnd.nextFloat() * 1080f,
                y = -rnd.nextFloat() * 800f,
                size = 6f + rnd.nextFloat() * 12f,
                color = colors[rnd.nextInt(colors.size)],
                rotation = rnd.nextFloat() * 360f,
                spinSpeed = 2f + rnd.nextFloat() * 6f,
                speed = 120f + rnd.nextFloat() * 260f,
                swaySpeed = 1.5f + rnd.nextFloat() * 2.5f
            )
        }
    }
}


// Scales a composable using graphicsLayer
private fun Modifier.graphicsLayerScale(scale: Float) =
    this.graphicsLayer {
        scaleX = scale
        scaleY = scale
    }
