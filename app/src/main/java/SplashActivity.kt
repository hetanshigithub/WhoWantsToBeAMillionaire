package com.hetanshis.whowantstobeamillionaire

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.hetanshis.whowantstobeamillionaire.ui.theme.AppButtonBg
import com.hetanshis.whowantstobeamillionaire.ui.theme.AppDarkText
import com.hetanshis.whowantstobeamillionaire.ui.theme.AppDeepBlue
import com.hetanshis.whowantstobeamillionaire.ui.theme.AppRoyalBlue
import com.hetanshis.whowantstobeamillionaire.ui.theme.MillionaireAppTheme

// First screen shown when the app launches
class SplashActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        setContent {
            MillionaireAppTheme {
                SplashScreen {
                    // When the player starts, go to Question 1
                    startActivity(Intent(this, Question1Activity::class.java))
                    finish()
                }
            }
        }
    }
}

@Composable
private fun SplashScreen(onStartGame: () -> Unit) {

    // Gradient background
    val gradient = Brush.linearGradient(listOf(AppDeepBlue, AppRoyalBlue))

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            // Big logo image in the center 
            Image(
                painter = painterResource(id = R.drawable.millionairelogo),
                contentDescription = "Millionaire logo",
                modifier = Modifier
                    .fillMaxWidth(0.7f)
                    .aspectRatio(1f),
                contentScale = ContentScale.Fit
            )

            Spacer(Modifier.height(24.dp))

            Text(
                text = "Who Wants To Be A Millionaire",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(Modifier.height(24.dp))

            // Button to start the game
            Button(
                onClick = onStartGame,
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppButtonBg,
                    contentColor = AppDarkText
                ),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.fillMaxWidth(0.6f)
            ) {
                Text("Start Game", style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}
