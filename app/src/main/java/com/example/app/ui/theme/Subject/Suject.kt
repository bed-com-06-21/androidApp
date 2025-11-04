package com.example.app.ui.theme.subjects

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.app.ui.theme.AppTheme

/**
 * A data class to hold subject information, including a relevant icon.
 */
data class Subject(val name: String, val icon: ImageVector)

/**
 * A screen where students can select a subject from a list.
 *
 * @param navController The controller to handle navigation.
 * @param onSubjectSelected The action to perform when a subject is chosen, passing the subject's name.
 * @param modifier The modifier to be applied to the layout.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubjectSelectionScreen(
    navController: NavController,
    // --- FIX 1: Change the lambda to accept a String ---
    onSubjectSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    // List of subjects with corresponding icons
    val subjects = listOf(
        Subject("English", Icons.Default.MenuBook),
        Subject("Mathematics", Icons.Default.Calculate),
        Subject("Agriculture", Icons.Default.Agriculture),
        Subject("Computer", Icons.Default.Computer),
        Subject("Physics", Icons.Default.Science)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Select Subject") },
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
                text = "Select a subject to start a quiz",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(vertical = 24.dp)
            )

            // --- Subjects List ---
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp) // Adds space between each card
            ) {
                items(subjects) { subject ->
                    SubjectCard(
                        subject = subject,
                        onClick = {
                            // --- FIX 2: Pass the subject's name to the callback ---
                            onSubjectSelected(subject.name)
                        }
                    )
                }
            }
        }
    }
}

/**
 * A reusable, styled, and clickable card representing a single subject.
 *
 * @param subject The subject data (name and icon).
 * @param onClick The action to perform when the card is clicked.
 */
@Composable
fun SubjectCard(subject: Subject, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() }, // The Toast was removed to simplify the click action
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
                    imageVector = subject.icon,
                    contentDescription = "${subject.name} icon",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(28.dp) // Slightly larger icon for better visibility
                )
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = subject.name,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            // Forward arrow icon
            Icon(
                imageVector = Icons.Default.ArrowForwardIos,
                contentDescription = "Select ${subject.name}",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

/**
 * A preview for displaying the SubjectSelectionScreen in Android Studio.
 */
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SubjectSelectionScreenPreview() {
    AppTheme {
        SubjectSelectionScreen(
            navController = rememberNavController(),
            // --- FIX 3: Update preview to match new signature ---
            onSubjectSelected = { subjectName ->
                // In a preview, this action does nothing.
                // This just makes the preview build correctly.
                println("Subject selected in preview: $subjectName")
            }
        )
    }
}
