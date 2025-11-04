package com.example.app.ui.theme.subjects

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import com.example.app.navigation.ScreenRoute
import com.example.app.notifications.UserProfileManager
import com.example.app.ui.theme.shared.SharedViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubjectSelectionScreen(
    navController: NavController,
    sharedViewModel: SharedViewModel
) {
    val subjects = listOf("Mathematics", "Physics", "Chemistry", "Biology", "History", "English", "Agriculture", "Computer")
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Select a Subject") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            LazyColumn {
                items(subjects) { subject ->
                    ListItem(
                        headlineContent = { Text(subject) },
                        modifier = Modifier.clickable {
                            // Save the subject for the UI
                            sharedViewModel.selectSubject(subject)
                            // --- FIX: Save the subject for the background worker ---
                            UserProfileManager.saveSubscribedSubject(context, subject)
                            // Navigate to the next screen
                            navController.navigate(ScreenRoute.Materials.route)
                        }
                    )
                    HorizontalDivider()
                }
            }
        }
    }
}
