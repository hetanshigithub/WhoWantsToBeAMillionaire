package com.hetanshis.whowantstobeamillionaire

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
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

// Base screen for all question activities.
// Each question activity just fills in the data (text, options, prize)
abstract class BaseQuestionActivity : ComponentActivity() {

    // Values each question screen must provide
    abstract val questionNumber: Int         // current question index
    abstract val totalQuestions: Int         // total number of questions in the game
    abstract val prizeLabel: String          // displayed prize text for this question
    abstract val questionText: String
    abstract val options: List<String>       // four answer choices
    abstract val correctIndex: Int           // index of the correct answer
    abstract val nextActivity: Class<out ComponentActivity>?   // next question activity

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Build the UI for the question using Compose
        setContent {
            MillionaireAppTheme {
                QuestionScreen(
                    questionNumber = questionNumber,
                    totalQuestions = totalQuestions,
                    prizeLabel = prizeLabel,
                    questionText = questionText,
                    options = options,
                    onOptionClick = { selected -> handleSelection(selected) }
                )
            }
        }
    }

    // Handles what happens when the player selects an answer
    private fun handleSelection(selectedIndex: Int) {

        // Show which option they locked in (A, B, C, or D)
        val letter = ('A' + selectedIndex)
        Toast.makeText(this, "You locked in $letter!", Toast.LENGTH_SHORT).show()

        if (selectedIndex == correctIndex) {
            // Correct answer
            Toast.makeText(this, "✅ Correct!", Toast.LENGTH_SHORT).show()

            // If nextActivity is null, this was the final question
            if (nextActivity == null) {
                startActivity(Intent(this, WinActivity::class.java))
            } else {
                startActivity(Intent(this, nextActivity))
            }
            finish()

        } else {
            // Wrong answer path
            val correctLetter = ('A' + correctIndex)
            Toast.makeText(
                this,
                "❌ Incorrect! Correct answer: $correctLetter",
                Toast.LENGTH_LONG
            ).show()

            // Save index of the last correctly answered question (used to compute prize)
            // If they miss Q1, this becomes -1 → they earn $0.
            val lastCorrectIndex = (questionNumber - 2).coerceAtLeast(-1)

            // Calculate earnings based on the last correct question
            val earned = PrizeLadder.earnedByLastCorrect(lastCorrectIndex, guaranteedOnly = false)

            // Use different losing screens depending on progress
            val loseClass =
                if (questionNumber < totalQuestions) LoseEarlyActivity::class.java
                else LoseFinalActivity::class.java

            // Send info to the losing screen
            startActivity(
                Intent(this, loseClass).apply {
                    putExtra("wrong_on", questionNumber)
                    putExtra("total", totalQuestions)
                    putExtra("earned", earned)
                }
            )
            finish()
        }
    }
}

@Composable
private fun QuestionScreen(
    questionNumber: Int,
    totalQuestions: Int,
    prizeLabel: String,
    questionText: String,
    options: List<String>,
    onOptionClick: (Int) -> Unit
) {
    // Background gradient for the question screens

    val gradient = Brush.linearGradient(listOf(AppDeepBlue, AppRoyalBlue))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
            .padding(20.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start
    ) {
        // Show current prize value

        Text("Prize: $prizeLabel", style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(6.dp))
        Text("Question $questionNumber/$totalQuestions", style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(12.dp))
        // The actual question text

        Text(questionText, style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(16.dp))

        // List the four answer buttons (A, B, C, D)
        options.forEachIndexed { index, opt ->
            Button(
                onClick = { onOptionClick(index) },
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppButtonBg,
                    contentColor = AppDarkText
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("${'A' + index}) $opt", style = MaterialTheme.typography.bodyMedium)
            }
            Spacer(Modifier.height(10.dp))
        }
    }
}
