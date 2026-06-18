package com.hetanshis.whowantstobeamillionaire

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import com.hetanshis.whowantstobeamillionaire.ui.theme.*
import java.text.NumberFormat
import java.util.Locale

// Activity used when the player loses near the end (final or late questions)
class LoseFinalActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Retrieve values passed from the last question screen
        val wrongOn = intent.getIntExtra("wrong_on", -1)
        val earned = intent.getIntExtra("earned", 0)
        // Display the final losing UI using Jetpack Compose
        setContent {
            MillionaireAppTheme {
                // Using the composable screen that shows the late-game losing message
                LoseScreenFinal(
                    title = "You lost!",
                    message = "So close! You missed the final question (Q$wrongOn).",
                    earned = earned
                ) {
                    // Restart the game from Question 1 if the player chooses to retry
                    startActivity(Intent(this, Question1Activity::class.java))
                    finish()
                }
            }
        }
    }
}

@Composable
private fun LoseScreenFinal(title: String, message: String, earned: Int, onRetry: () -> Unit) {
    // Background gradient for consistency with the rest of the game
    val gradient = Brush.linearGradient(listOf(AppDeepBlue, AppRoyalBlue))
    // Convert the earned amount into a readable USD value
    val currency = NumberFormat.getCurrencyInstance(Locale.US).format(earned)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Heading shown when the player loses
        Text(title, style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))

        // Message explaining which final question they missed
        Text(message, style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(8.dp))
        // Shows the guaranteed amount they keep (final losses usually still award money)
        Text("You leave with $currency", style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(20.dp))
        // Retry button lets them play again from the beginning
        Button(
            onClick = onRetry,
            colors = ButtonDefaults.buttonColors(containerColor = AppButtonBg, contentColor = AppDarkText),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.fillMaxWidth()
        ) { Text("Try Again", style = MaterialTheme.typography.bodyLarge) }
    }
}
