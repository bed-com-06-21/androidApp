package com.example.app.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.app.ui.theme.Home.HomeScreen
import com.example.app.ui.theme.classlevel.ClassLevelScreen
import com.example.app.ui.theme.materials.BooksScreen
import com.example.app.ui.theme.materials.MaterialsScreen
import com.example.app.ui.theme.materials.PastPapersScreen
import com.example.app.ui.theme.materials.VideoPlayerScreen
import com.example.app.ui.theme.materials.VideosScreen
import com.example.app.ui.theme.quizz.QuizResultScreen
import com.example.app.ui.theme.quizz.QuizScreen
import com.example.app.ui.theme.quizz.QuizViewModel
import com.example.app.ui.theme.shared.SharedViewModel
import com.example.app.ui.theme.signin.SignInScreen
import com.example.app.ui.theme.signin.SignUpScreen
import com.example.app.ui.theme.subjects.SubjectSelectionScreen
import java.net.URLDecoder

/**
 * A sealed class to define all navigation routes in a type-safe way.
 */
sealed class ScreenRoute(val route: String) {
    object Home : ScreenRoute("home_screen")
    object SignIn : ScreenRoute("signin_screen")
    object SignUp : ScreenRoute("signup_screen")
    object ClassLevel : ScreenRoute("classlevel_screen")
    object SubjectSelection : ScreenRoute("subject_selection_screen")
    object Materials : ScreenRoute("materials_screen")
    object Books : ScreenRoute("books_screen")
    object PastPapers : ScreenRoute("past_papers_screen")
    object Videos : ScreenRoute("videos_screen")
    object Quiz : ScreenRoute("quiz_screen")
    object QuizResult : ScreenRoute("quiz_result/{result}") {
        fun createRoute(result: String) = "quiz_result/$result"
    }
}

/**
 * The main navigation component of the app. It defines the navigation graph
 * and instantiates shared ViewModels.
 */
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    // Instantiate ViewModels here to be shared across composables in the NavHost.
    val quizViewModel: QuizViewModel = viewModel()
    val sharedViewModel: SharedViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = ScreenRoute.Home.route
    ) {
        composable(route = ScreenRoute.Home.route) {
            HomeScreen(onNavigateToSignIn = { navController.navigate(ScreenRoute.SignIn.route) })
        }
        composable(route = ScreenRoute.SignIn.route) {
            SignInScreen(
                navController = navController,
                onSignInSuccess = { navController.navigate(ScreenRoute.ClassLevel.route) },
                onSignUpClicked = { navController.navigate(ScreenRoute.SignUp.route) }
            )
        }
        composable(route = ScreenRoute.SignUp.route) {
            SignUpScreen(
                navController = navController,
                onSignUpSuccess = { navController.navigate(ScreenRoute.ClassLevel.route) },
                onSignInClicked = { navController.popBackStack() }
            )
        }
        composable(route = ScreenRoute.ClassLevel.route) {
            ClassLevelScreen(
                navController = navController,
                onLevelSelected = { navController.navigate(ScreenRoute.SubjectSelection.route) }
            )
        }

        // --- FIX 1: Correctly call SubjectSelectionScreen with a lambda ---
        composable(route = ScreenRoute.SubjectSelection.route) {
            SubjectSelectionScreen(
                navController = navController,
                onSubjectSelected = { subjectName ->
                    // Set the chosen subject in the shared ViewModel
                    sharedViewModel.selectSubject(subjectName)
                    // Navigate to the materials screen
                    navController.navigate(ScreenRoute.Materials.route)
                }
            )
        }

        composable(route = ScreenRoute.Materials.route) {
            MaterialsScreen(
                navController = navController,
                quizViewModel = quizViewModel,
                sharedViewModel = sharedViewModel
            )
        }

        composable(route = ScreenRoute.PastPapers.route) {
            PastPapersScreen(
                navController = navController,
                sharedViewModel = sharedViewModel
            )
        }

        // --- FIX 3: Use named parameters for clarity and consistency ---
        composable(route = ScreenRoute.Books.route) {
            BooksScreen(navController = navController)
        }
        composable(route = ScreenRoute.Videos.route) {
            VideosScreen(navController = navController)
        }

        composable("video_player/{videoUrl}") { backStackEntry ->
            val url = backStackEntry.arguments?.getString("videoUrl") ?: ""
            VideoPlayerScreen(
                videoUrl = URLDecoder.decode(url, "UTF-8"),
                navController = navController
            )
        }

        composable(route = ScreenRoute.Quiz.route) {
            QuizScreen(
                navController = navController,
                quizViewModel = quizViewModel,
                sharedViewModel = sharedViewModel
            )
        }

        // --- FIX 2: Add the 'arguments' parameter to define the route argument ---
        composable(
            route = ScreenRoute.QuizResult.route,
            arguments = listOf(navArgument("result") { type = NavType.StringType })
        ) { backStackEntry ->
            val result = backStackEntry.arguments?.getString("result") ?: "0 / 0"
            QuizResultScreen(navController, result)
        }
    }
}
