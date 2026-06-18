package com.hetanshis.whowantstobeamillionaire

// Question3Activity.kt

class Question3Activity : BaseQuestionActivity() {
    override val questionNumber = 3
    override val totalQuestions = 10
    override val prizeLabel = "$300"
    override val questionText = "What is the official UI toolkit recommended for modern Android?"
    override val options = listOf("Jetpack Compose", "UIKit", "Flutter", "WPF")
    override val correctIndex = 0
    override val nextActivity = Question4Activity::class.java
}
