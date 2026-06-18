package com.hetanshis.whowantstobeamillionaire

// Question4Activity.kt

class Question4Activity : BaseQuestionActivity() {
    override val questionNumber = 4
    override val totalQuestions = 10
    override val prizeLabel = "$500"
    override val questionText = "Which file holds app permissions and activities?"
    override val options = listOf("build.gradle", "AndroidManifest.xml", "MainActivity.kt", "settings.gradle")
    override val correctIndex = 1
    override val nextActivity = Question5Activity::class.java
}

