package com.hetanshis.whowantstobeamillionaire

// Question9Activity.kt

class Question9Activity : BaseQuestionActivity() {
    override val questionNumber = 9
    override val totalQuestions = 10
    override val prizeLabel = "$16,000"
    override val questionText = "Which is a Compose Material library we use here?"
    override val options = listOf("material3", "material4", "material-legacy", "appcompat")
    override val correctIndex = 0
    override val nextActivity = Question10Activity::class.java
}
