package com.hetanshis.whowantstobeamillionaire

// Question7Activity.kt

class Question7Activity : BaseQuestionActivity() {
    override val questionNumber = 7
    override val totalQuestions = 10
    override val prizeLabel = "$4,000"
    override val questionText = "Which Android component are we using to host each screen?"
    override val options = listOf("Service", "BroadcastReceiver", "Activity", "ContentProvider")
    override val correctIndex = 2
    override val nextActivity = Question8Activity::class.java
}
