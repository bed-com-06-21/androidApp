package com.example.app.ui.theme.quizz

// Data class for a single answer option
data class Answer(val answerText: String, val isCorrect: Boolean)// Data class for a single quiz question, now including a subject
data class QuizQuestion(
    val questionText: String,
    val answers: List<Answer>,
    val subject: String // e.g., "Mathematics", "English"
)

// A central repository for all quiz questions
object QuizRepository {
    val allQuestions = listOf(
        // --- English Questions ---
        QuizQuestion(
            "Which of these is a synonym for 'happy'?",
            listOf(Answer("Joyful", true), Answer("Sad", false), Answer("Angry", false), Answer("Tired", false)),
            "English"
        ),
        QuizQuestion(
            "Complete the sentence: 'She ___ to the store yesterday.'",
            listOf(Answer("went", true), Answer("goes", false), Answer("gone", false), Answer("go", false)),
            "English"
        ),

        // --- Mathematics Questions ---
        QuizQuestion(
            "What is 7 multiplied by 8?",
            listOf(Answer("56", true), Answer("54", false), Answer("64", false), Answer("49", false)),
            "Mathematics"
        ),
        QuizQuestion(
            "What is the value of Pi (π) to two decimal places?",
            listOf(Answer("3.14", true), Answer("3.12", false), Answer("3.16", false), Answer("3.18", false)),
            "Mathematics"
        ),

        // --- Physics Questions ---
        QuizQuestion(
            "What is the unit of force?",
            listOf(Answer("Newton", true), Answer("Watt", false), Answer("Joule", false), Answer("Pascal", false)),
            "Physics"
        ),
        QuizQuestion(
            "Which law states that for every action, there is an equal and opposite reaction?",
            listOf(Answer("Newton's Third Law", true), Answer("Ohm's Law", false), Answer("Boyle's Law", false), Answer("Law of Gravitation", false)),
            "Physics"
        ),

        // --- Agriculture Questions ---
        QuizQuestion(
            "Which of the following is considered a cash crop?",
            listOf(Answer("Cotton", true), Answer("Wheat", false), Answer("Rice", false), Answer("Corn", false)),
            "Agriculture"
        ),
        QuizQuestion(
            "What is the process of loosening the soil called?",
            listOf(Answer("Tilling", true), Answer("Sowing", false), Answer("Weeding", false), Answer("Harvesting", false)),
            "Agriculture"
        ),

        // --- Computer Questions ---
        QuizQuestion(
            "What does 'CPU' stand for?",
            listOf(Answer("Central Processing Unit", true), Answer("Central Power Unit", false), Answer("Computer Personal Unit", false), Answer("Central Processor Unit", false)),
            "Computer"
        ),
        QuizQuestion(
            "Which of these is a programming language?",
            listOf(Answer("Python", true), Answer("HTML", false), Answer("CSS", false), Answer("JPEG", false)),
            "Computer"
        )
    )
}
