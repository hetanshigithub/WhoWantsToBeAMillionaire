package com.hetanshis.whowantstobeamillionaire

// Question10Activity.kt

import androidx.activity.ComponentActivity

class Question10Activity : BaseQuestionActivity() {
    override val questionNumber = 10
    override val totalQuestions = 10
    override val prizeLabel = "$1,000,000"
    override val questionText = "What architecture is commonly used for Android UI + lifecycle?"
    override val options = listOf("MVC", "MVVM", "Singleton", "Adapter")
    override val correctIndex = 1
    override val nextActivity: Class<out ComponentActivity>? = null // Correct -> WinActivity
}
