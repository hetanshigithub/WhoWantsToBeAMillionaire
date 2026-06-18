package com.hetanshis.whowantstobeamillionaire

// Question8Activity.kt

class Question8Activity : BaseQuestionActivity() {
    override val questionNumber = 8
    override val totalQuestions = 10
    override val prizeLabel = "$8,000"
    override val questionText = "Which component shows short messages to users?"
    override val options = listOf("Snackbar", "Toast", "Dialog", "Notification")
    override val correctIndex = 1
    override val nextActivity = Question9Activity::class.java
}

