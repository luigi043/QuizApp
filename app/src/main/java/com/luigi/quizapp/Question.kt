package com.luigi.quizapp

data class Question(
    val questionText: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val category: String = "General"
)