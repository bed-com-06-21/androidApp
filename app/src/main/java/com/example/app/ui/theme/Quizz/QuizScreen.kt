package com.example.app.ui.theme.quizz

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.app.navigation.ScreenRoute
import com.example.app.ui.theme.AppTheme
import com.example.app.ui.theme.shared.SharedViewModel

/**
 * The main screen for taking a quiz. It displays questions and answers for a given subject.
 *
 * @param navController The controller to handle navigation.
 * @param quizViewModel The ViewModel that manages the quiz state (questions, score, etc.).
 * @param sharedViewModel The ViewModel that holds the shared state, like the selected subject.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    navController: NavController,
    quizViewModel: QuizViewModel,
    sharedViewModel: SharedViewModel // <-- FIX: Get subject from here
) {
    // --- FIX: Get the subject from the SharedViewModel. Provide a fallback. ---
    val subject = sharedViewModel.selectedSubject.value ?: "Quiz"

    // Observe state from the QuizViewModel
    val currentQuestion by quizViewModel.currentQuestion
    val answers by quizViewModel.currentAnswers
    val isFinished by quizViewModel.isQuizFinished
    val score by quizViewModel.score
    val totalQuestions = quizViewModel.totalQuestionCount.value

    // When the quiz is finished, navigate to the result screen.
    // LaunchedEffect is used because navigation is a side-effect.
    if (isFinished) {
        val result = quizViewModel.getQuizResult()
        LaunchedEffect(Unit) {
            navController.navigate(ScreenRoute.QuizResult.createRoute(result)) {
                // Clear the back stack to prevent the user from navigating back to the completed quiz.
                // Pop up to the materials screen, so they can choose another material.
                popUpTo(ScreenRoute.Materials.route) { inclusive = false }
            }
        }
        return // Stop rendering the quiz content while navigating away
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("$subject Quiz") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                ),
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            color = MaterialTheme.colorScheme.background
        ) {
            // Display loading or a message if questions are not ready yet
            if (currentQuestion == null) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    if (totalQuestions > 0) {
                        CircularProgressIndicator() // Show a loading spinner
                    } else {
                        // This shows if no questions were found for the subject
                        Text(
                            text = "No questions available for '$subject'.",
                            style = MaterialTheme.typography.bodyLarge,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            } else {
                // Main quiz content
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Top
                ) {
                    // Score and Progress Tracker
                    Text(
                        text = "Score: $score / $totalQuestions",
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    // Question Text
                    currentQuestion?.let { question ->
                        Text(
                            text = question.questionText,
                            style = MaterialTheme.typography.headlineSmall,
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .padding(vertical = 24.dp)
                                .fillMaxWidth()
                        )

                        // Answer Buttons
                        answers.forEach { answer ->
                            Button(
                                onClick = { quizViewModel.onAnswerSelected(answer) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(56.dp)
                                    .padding(vertical = 4.dp),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text(text = answer.answerText, fontSize = 18.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * A preview for displaying the QuizScreen in Android Studio.
 */
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun QuizScreenPreview() {
    // Create dummy ViewModels for the preview
    val previewQuizViewModel: QuizViewModel = viewModel()
    val previewSharedViewModel: SharedViewModel = viewModel()

    // Manually set state for a realistic preview
    previewSharedViewModel.selectSubject("Mathematics")
    previewQuizViewModel.startQuizFor("Mathematics") // Use a subject with questions

    AppTheme {
        QuizScreen(
            navController = rememberNavController(),
            quizViewModel = previewQuizViewModel,
            sharedViewModel = previewSharedViewModel
        )
    }
}
