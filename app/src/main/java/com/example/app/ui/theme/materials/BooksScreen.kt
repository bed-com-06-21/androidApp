package com.example.app.ui.theme.materials

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Book
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.FileProvider
import androidx.navigation.NavController
import java.io.File
import java.io.IOException

// A simple data class for offline books
data class OfflineBook(val title: String, val fileName: String)

// List of your offline books. Match the fileName with the file in your assets/pdfs folder.
val offlineBookList = listOf(
    OfflineBook("Basic Algebra", "algebra_book.pdf"),
    OfflineBook("Fundamental Physics", "physics_book.pdf"),
    // Add more books here
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BooksScreen(navController: NavController) {
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Books") },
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
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            items(offlineBookList) { book ->
                ListItem(
                    headlineContent = { Text(book.title) },
                    leadingContent = { Icon(Icons.Default.Book, contentDescription = "Book Icon") },
                    modifier = Modifier.clickable {
                        launchPdfViewer(context, book.fileName)
                    }
                )
                HorizontalDivider()
            }
        }
    }
}

private fun launchPdfViewer(context: Context, fileName: String) {
    // Construct the authority string. Must be IDENTICAL to what's in AndroidManifest.xml
    val authority = "${context.packageName}.provider"

    try {
        // 1. Get the temporary file path in the app's cache directory
        val file = File(context.cacheDir, fileName)

        // 2. Copy the PDF from the 'assets/pdfs' folder to the temporary file
        context.assets.open("pdfs/$fileName").use { inputStream ->
            file.outputStream().use { outputStream ->
                inputStream.copyTo(outputStream)
            }
        }

        // 3. Get a content URI for the temporary file using FileProvider
        val uri: Uri = FileProvider.getUriForFile(context, authority, file)

        // 4. Create an Intent to view the PDF
        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, "application/pdf")
            // Grant read permission to the receiving app
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }

        // 5. Start the activity, catching the exception if no PDF viewer is installed
        context.startActivity(intent)

    } catch (e: IOException) {
        // This usually means the file was not found in the assets folder
        e.printStackTrace()
        Toast.makeText(context, "Error: Could not open PDF. Make sure '$fileName' exists in 'assets/pdfs/'.", Toast.LENGTH_LONG).show()
    } catch (e: ActivityNotFoundException) {
        // This means the user does not have an app that can open PDFs
        Toast.makeText(context, "No application found to view PDFs.", Toast.LENGTH_LONG).show()
    } catch (e: IllegalArgumentException) {
        // This is often a FileProvider authority mismatch
        e.printStackTrace()
        Toast.makeText(context, "Configuration error. Check FileProvider authority.", Toast.LENGTH_LONG).show()
    }
}
