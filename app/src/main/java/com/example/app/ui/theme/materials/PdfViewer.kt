package com.example.app.ui.theme.materials

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.core.content.FileProvider
import java.io.File
import java.io.FileOutputStream
import java.io.IOException

fun openPdfFromAssets(context: Context, fileName: String) {
    // 1. Create a temporary file in the app's cache directory
    val tempFile = File(context.cacheDir, fileName)

    try {
        // 2. Copy the PDF from the 'assets' folder to the temporary file
        context.assets.open("pdfs/$fileName").use { inputStream ->
            FileOutputStream(tempFile).use { outputStream ->
                inputStream.copyTo(outputStream)
            }
        }

        // 3. Get a content URI for the temporary file using FileProvider
        val contentUri: Uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.provider", // Your application's authority
            tempFile
        )

        // 4. Create an Intent to view the PDF
        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(contentUri, "application/pdf")
            // Grant read permission to the receiving app
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }

        // 5. Verify that an app can handle the intent and start it
        val viewerIntent = Intent.createChooser(intent, "Open PDF with")
        if (viewerIntent.resolveActivity(context.packageManager) != null) {
            context.startActivity(viewerIntent)
        } else {
            Toast.makeText(context, "No app found to open PDF", Toast.LENGTH_LONG).show()
        }

    } catch (e: IOException) {
        // Handle exceptions, e.g., if the file doesn't exist in assets
        Toast.makeText(context, "Error opening PDF: ${e.message}", Toast.LENGTH_LONG).show()
        e.printStackTrace()
    }
}
