package com.hetanshis.whowantstobeamillionaire

// Question1Activity.kt

class Question1Activity : BaseQuestionActivity() {
    override val questionNumber = 1
    override val totalQuestions = 10
    override val prizeLabel = "$100"
    override val questionText = "Which language is primarily used for Android app development today?"
    override val options = listOf("Kotlin", "Swift", "Ruby", "Go")
    override val correctIndex = 0
    override val nextActivity = Question2Activity::class.java
}
