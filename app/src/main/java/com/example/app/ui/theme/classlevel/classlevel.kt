package com.example.app.ui.theme.classlevel

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.app.ui.theme.AppTheme

/**
 * A screen where students can select their class level from a list of styled cards.
 *
 * @param navController The controller to handle navigation.
 * @param onLevelSelected The action to perform when a class level is chosen.
 * @param modifier The modifier to be applied to the layout.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClassLevelScreen(
    navController: NavController,
    onLevelSelected: () -> Unit,
    modifier: Modifier = Modifier
) {
    val classLevels = listOf("Form One", "Form Two", "Form Three", "Form Four")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Select Class Level") },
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
            // --- Class Level Selection Cards ---
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp), // Add some space from the top bar
                verticalArrangement = Arrangement.spacedBy(16.dp) // Adds consistent space between each card
            ) {
                classLevels.forEach { level ->
                    ClassLevelCard(
                        level = level,
                        onClick = {
                            onLevelSelected()
                        }
                    )
                }
            }
        }
    }
}


/**
 * A reusable, styled, and clickable card representing a single class level.
 *
 * @param level The name of the class level (e.g., "Form One").
 * @param onClick The action to perform when the card is clicked.
 */
@Composable
fun ClassLevelCard(level: String, onClick: () -> Unit) {
    val context = LocalContext.current
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable {
                Toast
                    .makeText(context, "$level selected", Toast.LENGTH_SHORT)
                    .show()
                onClick()
            },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer // A subtle color distinct from the background
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp) // Adds a slight shadow for depth
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // The text for the class level
            Text(
                text = level,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            // The forward arrow icon
            Icon(
                imageVector = Icons.Default.ArrowForwardIos,
                contentDescription = "Select $level",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

/**
 * A preview for displaying the ClassLevelScreen in Android Studio.
 */
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ClassLevelScreenPreview() {
    AppTheme {
        // Use a rememberNavController for the preview to work
        ClassLevelScreen(navController = rememberNavController(), onLevelSelected = {})
    }
}
