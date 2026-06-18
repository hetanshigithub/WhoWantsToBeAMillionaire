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

// Entry point of the app — this shows the first main menu screen
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Build the UI for the main menu using Jetpack Compose
        setContent {
            MillionaireAppTheme {

                // When the user taps "Start Game", go to the splash screen
                MainScreen {
                    startActivity(Intent(this, SplashActivity::class.java))
                    finish()
                }
            }
        }
    }
}

@Composable
private fun MainScreen(onStartGame: () -> Unit) {

    // Background gradient used for consistency with other screens
    val gradient = Brush.linearGradient(listOf(AppDeepBlue, AppRoyalBlue))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Main title displayed at the top
        Text(
            "Who Wants To Be A Millionaire",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(Modifier.height(24.dp))

        // Button that takes the player to the splash screen
        Button(
            onClick = onStartGame,
            colors = ButtonDefaults.buttonColors(
                containerColor = AppButtonBg,
                contentColor = AppDarkText
            ),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Start Game", style = MaterialTheme.typography.bodyLarge)
        }
    }
}
