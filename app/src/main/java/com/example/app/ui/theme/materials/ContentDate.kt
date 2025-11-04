package com.example.app.ui.theme.materials

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.VideoLibrary

// A data class to represent a single piece of content (PDF or Video)
data class ContentItem(
    val title: String,
    val description: String,
    val url: String, // The URL to the content
    val type: ContentType
)

// An enum to differentiate between content types
enum class ContentType {
    PDF, VIDEO
}

// Sample data for our screens
object SampleContent {
    val videos = listOf(
        ContentItem(
            "Introduction to Algebra",
            "A 10-minute video covering the basics.",
            "http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4",
            ContentType.VIDEO
        ),
        ContentItem(
            "The Solar System",
            "Explore the planets in our solar system.",
            "http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4",
            ContentType.VIDEO
        )
    )

    val pdfs = listOf(
        ContentItem(
            "Algebra Practice Questions",
            "A worksheet with 20 practice questions.",
            "https://www.math-drills.com/algebra/worksheets/algebra_missing_numbers_all_operations_0100.pdf",
            ContentType.PDF
        ),
        ContentItem(
            "Physics Formula Sheet",
            "A quick reference for common physics formulas.",
            "https://www.rdpschool.edu.in/wp-content/uploads/2022/01/PHYSICS-FORMULA-BOOKLET.pdf",
            ContentType.PDF
        )
    )
}
