package com.example.app.ui.theme.Home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.app.ui.theme.AppTheme

/**
 * The main home page of the application.
 *
 * This screen displays a welcome message and a "Get Started" button to guide the user.
 * @param modifier The modifier to be applied to the layout.
 * @param onNavigateToSignIn A callback to navigate to the sign-in screen.
 */
@Composable
fun HomeScreen(modifier: Modifier = Modifier, onNavigateToSignIn: () -> Unit) {
    // Box is used to layer and center its children within the available space.
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface) // Use theme's surface color
    ) {
        // Column to arrange the content vertically.
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp) // Add horizontal padding for content
        ) {
            // --- FIX: Replaced the non-visible Image with a Material Icon ---
            Icon(
                imageVector = Icons.Default.School, // A built-in icon that will always render.
                contentDescription = "App Logo", // Descriptive text for accessibility
                modifier = Modifier.size(180.dp), // Set a large, fixed size for the icon.
                tint = MaterialTheme.colorScheme.primary // Use the primary theme color for the icon.
            )

            // Spacer to create vertical distance between the icon and the text
            Spacer(modifier = Modifier.height(48.dp))

            // --- Welcome Text ---
            Text(
                text = "Welcome to Students Resource App",
                style = MaterialTheme.typography.displaySmall, // Modern, large typography
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            // Spacer to create vertical distance between the text and button
            Spacer(modifier = Modifier.height(80.dp))

            // --- Get Started Button ---
            Button(
                onClick = onNavigateToSignIn,
                modifier = Modifier
                    .fillMaxWidth(0.8f) // Button width is 80% of the screen width
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp), // Nicely rounded corners
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 8.dp, // Add a subtle shadow
                    pressedElevation = 2.dp
                )
            ) {
                Text(
                    text = "Get Started",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
        }
    }
}

/**
 * A preview composable to display the HomeScreen in Android Studio.
 */
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    AppTheme {
        HomeScreen(onNavigateToSignIn = {})
    }
}
