package com.hetanshis.whowantstobeamillionaire

// Question2Activity.kt

class Question2Activity : BaseQuestionActivity() {
    override val questionNumber = 2
    override val totalQuestions = 10
    override val prizeLabel = "$200"
    override val questionText = "Which company develops Android?"
    override val options = listOf("Apple", "Microsoft", "Google", "Amazon")
    override val correctIndex = 2
    override val nextActivity = Question3Activity::class.java
}
