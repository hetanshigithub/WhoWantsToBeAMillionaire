package com.hetanshis.whowantstobeamillionaire

// Activity shown when the player loses before reaching any safe money level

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
import com.hetanshis.whowantstobeamillionaire.ui.theme.AppButtonBg
import com.hetanshis.whowantstobeamillionaire.ui.theme.AppDarkText
import com.hetanshis.whowantstobeamillionaire.ui.theme.AppDeepBlue
import com.hetanshis.whowantstobeamillionaire.ui.theme.AppRoyalBlue
import com.hetanshis.whowantstobeamillionaire.ui.theme.MillionaireAppTheme
import java.text.NumberFormat
import java.util.Locale
// Use layout for early losing message

class LoseEarlyActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val wrongOn = intent.getIntExtra("wrong_on", -1)
        val total = intent.getIntExtra("total", 10)
        val earned = intent.getIntExtra("earned", 0)

        // Showing the losing UI

        setContent {
            MillionaireAppTheme {
                LoseScreen(
                    title = "You lost!",
                    message = "You missed Question $wrongOn of $total. Keep practicing!",
                    earned = earned
                ) {
                    // When user taps "Try Again", restart from Question 1
                    startActivity(Intent(this, Question1Activity::class.java))
                    finish()
                }
            }
        }
    }
}

@Composable
private fun LoseScreen(title: String, message: String, earned: Int, onRetry: () -> Unit) {
    val gradient = Brush.linearGradient(listOf(AppDeepBlue, AppRoyalBlue))
    // Format the earned amount into USD currency
    val currency = NumberFormat.getCurrencyInstance(Locale.US).format(earned)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Main lose title

        Text(title, style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))
        // Shows which question the player missed
        Text(message, style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(8.dp))
        // Display prize earned (usually $0 for early loss)
        Text("You leave with $currency", style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(20.dp))
        // Retry button to restart the game
        Button(
            onClick = onRetry,
            colors = ButtonDefaults.buttonColors(containerColor = AppButtonBg, contentColor = AppDarkText),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.fillMaxWidth()
        ) { Text("Try Again", style = MaterialTheme.typography.bodyLarge) }
    }
}
