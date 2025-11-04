package com.example.app.ui.theme.quizz

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class QuizViewModel : ViewModel() {

    private lateinit var questionsForSubject: List<QuizQuestion>
    private var currentQuestionIndex = 0

    val score = mutableStateOf(0)
    val currentQuestion = mutableStateOf<QuizQuestion?>(null)
    val currentAnswers = mutableStateOf<List<Answer>>(emptyList())
    val isQuizFinished = mutableStateOf(false)
    val totalQuestionCount = mutableStateOf(0)

    /**
     * Starts the quiz for a specific subject.
     * This MUST be called before the quiz screen is shown.
     */
    fun startQuizFor(subject: String) {
        // Filter questions for the selected subject and take up to 10 random ones
        questionsForSubject = QuizRepository.allQuestions
            .filter { it.subject.equals(subject, ignoreCase = true) }
            .shuffled() // Randomize the filtered questions
            .take(10)   // Limit the quiz to a maximum of 10 questions

        totalQuestionCount.value = questionsForSubject.size
        currentQuestionIndex = 0
        score.value = 0
        isQuizFinished.value = false
        loadNextQuestion()
    }

    private fun loadNextQuestion() {
        if (currentQuestionIndex < questionsForSubject.size) {
            val question = questionsForSubject[currentQuestionIndex]
            currentQuestion.value = question
            currentAnswers.value = question.answers.shuffled() // Randomize answer order
        } else {
            isQuizFinished.value = true
        }
    }

    fun onAnswerSelected(answer: Answer) {
        if (answer.isCorrect) {
            score.value++
        }
        currentQuestionIndex++
        loadNextQuestion()
    }

    fun getQuizResult(): String {
        return "${score.value} / ${totalQuestionCount.value}"
    }
}
