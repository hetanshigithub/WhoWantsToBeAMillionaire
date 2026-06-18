package com.hetanshis.whowantstobeamillionaire

// Question6Activity.kt

class Question6Activity : BaseQuestionActivity() {
    override val questionNumber = 6
    override val totalQuestions = 10
    override val prizeLabel = "$2,000"
    override val questionText = "Which keyword declares a read-only variable in Kotlin?"
    override val options = listOf("var", "val", "let", "const val only")
    override val correctIndex = 1
    override val nextActivity = Question7Activity::class.java
}
