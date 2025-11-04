package com.example.app.ui.theme.materials

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import androidx.navigation.NavController
import com.example.app.ui.theme.shared.SharedViewModel
import java.io.File
import java.io.IOException

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PastPapersScreen(
    navController: NavController,
    sharedViewModel: SharedViewModel
) {
    val context = LocalContext.current
    // Get the selected subject from the shared ViewModel
    val subject by sharedViewModel.selectedSubject
    val subjectName = subject ?: "Past Papers"

    // Filter the past papers for the selected subject
    val papersForSubject = PastPaperRepository.allPastPapers.filter {
        it.subject.equals(subjectName, ignoreCase = true)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("$subjectName Papers") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                ),
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        if (papersForSubject.isEmpty()) {
            // Display a message if no papers are found for this subject
            Box(
                modifier = Modifier.fillMaxSize().padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No past papers available for '$subjectName' yet.",
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(16.dp)
                )
            }
        } else {
            // Display the list of past papers
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                items(papersForSubject) { paper ->
                    ListItem(
                        headlineContent = { Text(paper.title) },
                        leadingContent = {
                            Icon(
                                Icons.Default.PictureAsPdf,
                                contentDescription = "PDF Icon"
                            )
                        },
                        modifier = Modifier.clickable {
                            // Reuse the same PDF opening logic
                            openPdfFromAssets(context, paper.fileName, "pastpapers")
                        }
                    )
                    Divider()
                }
            }
        }
    }
}

/**
 * Opens a PDF file from a specific subfolder within the assets directory.
 * @param context The application context.
 * @param fileName The name of the PDF file.
 * @param subfolder The subfolder within 'assets' where the file is located (e.g., "pdfs", "pastpapers").
 */
private fun openPdfFromAssets(context: Context, fileName: String, subfolder: String) {
    try {
        // Create a temporary file in the cache directory
        val file = File(context.cacheDir, fileName)

        // Copy the PDF from the 'assets/{subfolder}' to the temporary file
        context.assets.open("$subfolder/$fileName").use { inputStream ->
            file.outputStream().use { outputStream ->
                inputStream.copyTo(outputStream)
            }
        }

        // Get a content URI using FileProvider
        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.provider", // Authority must match AndroidManifest
            file
        )

        // Create an Intent to view the PDF
        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, "application/pdf")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(intent)

    } catch (e: IOException) {
        e.printStackTrace()
        Toast.makeText(context, "Error: Could not open '$fileName'. Ensure it exists in 'assets/$subfolder/'.", Toast.LENGTH_LONG).show()
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, "No application found to view PDFs.", Toast.LENGTH_LONG).show()
    } catch (e: IllegalArgumentException) {
        e.printStackTrace()
        Toast.makeText(context, "Configuration error. Check FileProvider authority.", Toast.LENGTH_LONG).show()
    }
}
