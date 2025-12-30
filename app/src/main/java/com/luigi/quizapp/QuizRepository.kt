package com.luigi.quizapp

object QuizRepository {
    fun getQuestions(): List<Question> {
        return listOf(
            Question(
                questionText = "What is the capital of France?",
                options = listOf("Berlin", "Madrid", "Paris", "Rome"),
                correctAnswerIndex = 2,
                category = "Geography"
            ),
            Question(
                questionText = "Which planet is known as the Red Planet?",
                options = listOf("Venus", "Mars", "Jupiter", "Saturn"),
                correctAnswerIndex = 1,
                category = "Science"
            ),
            Question(
                questionText = "What is the largest mammal in the world?",
                options = listOf("Elephant", "Blue Whale", "Giraffe", "Polar Bear"),
                correctAnswerIndex = 1,
                category = "Biology"
            ),
            Question(
                questionText = "Who painted the Mona Lisa?",
                options = listOf("Van Gogh", "Picasso", "Da Vinci", "Rembrandt"),
                correctAnswerIndex = 2,
                category = "Art"
            ),
            Question(
                questionText = "What is the chemical symbol for gold?",
                options = listOf("Go", "Gd", "Au", "Ag"),
                correctAnswerIndex = 2,
                category = "Chemistry"
            )
        )
    }

    fun calculateScore(questions: List<Question>, userAnswers: List<Int>): Pair<Int, Int> {
        var score = 0
        questions.forEachIndexed { index, question ->
            if (index < userAnswers.size && userAnswers[index] == question.correctAnswerIndex) {
                score++
            }
        }
        return Pair(score, questions.size)
    }
}