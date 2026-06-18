package com.hetanshis.whowantstobeamillionaire

// Question5Activity.kt

class Question5Activity : BaseQuestionActivity() {
    override val questionNumber = 5
    override val totalQuestions = 10
    override val prizeLabel = "$1,000"
    override val questionText = "Which layout system are we using to avoid XML layouts?"
    override val options = listOf("RelativeLayout", "Jetpack Compose", "ConstraintLayout", "FrameLayout")
    override val correctIndex = 1
    override val nextActivity = Question6Activity::class.java
}
