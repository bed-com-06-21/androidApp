package com.example.app.ui.theme.materials

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.app.navigation.ScreenRoute
import com.example.app.ui.theme.AppTheme
import com.example.app.ui.theme.quizz.QuizViewModel
import com.example.app.ui.theme.shared.SharedViewModel

/**
 * A data class to hold information about a material category,
 * including a relevant icon.
 */
data class MaterialCategory(val name: String, val icon: ImageVector)

/**
 * A screen that displays a list of available study material categories.
 *
 * @param navController The controller to handle navigation.
 * @param quizViewModel ViewModel for quiz logic.
 * @param sharedViewModel ViewModel for sharing the selected subject.
 * @param modifier The modifier to be applied to the layout.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MaterialsScreen(
    navController: NavController,
    quizViewModel: QuizViewModel,
    sharedViewModel: SharedViewModel,
    modifier: Modifier = Modifier
) {
    val categories = listOf(
        MaterialCategory("Videos", Icons.Default.Videocam),
        MaterialCategory("Books", Icons.Default.MenuBook),
        MaterialCategory("Quizzes", Icons.Default.Quiz),
        MaterialCategory("Past Papers", Icons.Default.FileCopy),
        MaterialCategory("Articles", Icons.Default.Description)
    )

    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Study Materials") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                ),
                navigationIcon = {
                    if (navController.previousBackStackEntry != null) {
                        IconButton(onClick = { navController.navigateUp() }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back"
                            )
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding) // Apply padding from the Scaffold
                .background(MaterialTheme.colorScheme.surface)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // --- Header Text ---
            Text(
                text = "Select a Study Material",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(vertical = 24.dp)
            )

            // --- Categories List ---
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(categories) { category ->
                    MaterialCard(
                        category = category,
                        onClick = {
                            // --- UPDATE THE NAVIGATION LOGIC HERE ---
                            when (category.name) {
                                "Quizzes" -> {
                                    val subject = sharedViewModel.selectedSubject.value
                                    if (subject != null) {
                                        quizViewModel.startQuizFor(subject)
                                        navController.navigate(ScreenRoute.Quiz.route)
                                    } else {
                                        Toast.makeText(context, "Please select a subject first.", Toast.LENGTH_SHORT).show()
                                        navController.popBackStack() // Go back to subject selection
                                    }
                                }
                                "Books" -> {
                                    navController.navigate(ScreenRoute.Books.route)
                                }
                                "Videos" -> {
                                    navController.navigate(ScreenRoute.Videos.route)
                                }
                                "Past Papers" -> {
                                    // --- FIX: Navigate to the Past Papers screen ---
                                    navController.navigate(ScreenRoute.PastPapers.route)
                                }
                                else -> {
                                    Toast.makeText(context, "${category.name} not implemented yet", Toast.LENGTH_SHORT).show()
                                }
                            }
                        }
                    )
                }
            }
        }
    }
}


/**
 * A reusable, styled, and clickable card representing a single material category.
 *
 * @param category The material category data (name and icon).
 * @param onClick The action to perform when the card is clicked.
 */
@Composable
fun MaterialCard(category: MaterialCategory, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Icon and Text
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = category.icon,
                    contentDescription = "${category.name} icon",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(28.dp)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = category.name,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            // Forward arrow icon
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
                contentDescription = "Select ${category.name}",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

/**
 * A preview for displaying the MaterialsScreen in Android Studio.
 */
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MaterialsScreenPreview() {
    AppTheme {
        // Use rememberNavController and dummy ViewModels for the preview to work
        MaterialsScreen(
            navController = rememberNavController(),
            quizViewModel = viewModel(),
            sharedViewModel = viewModel()
        )
    }
}
