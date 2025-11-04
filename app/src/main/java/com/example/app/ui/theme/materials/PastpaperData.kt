package com.example.app.ui.theme.materials

/**
 * Data class for a single Past Paper.
 * It includes a fileName that must match a file in your assets/pastpapers/ folder.
 */
data class PastPaper(
    val title: String,       // e.g., "2023 Final Exam"
    val subject: String,     // e.g., "Mathematics"
    val fileName: String     // e.g., "math_2023_final.pdf"
)

/**
 * A central repository for all past papers.
 */
object PastPaperRepository {
    val allPastPapers = listOf(
        // --- Mathematics Papers ---
        PastPaper("2023 Final Exam", "Mathematics", "math_2023_final.pdf"),
        PastPaper("2022 Mid-Term Test", "Mathematics", "math_2022_midterm.pdf"),

        // --- Physics Papers ---
        PastPaper("2023 Mock Paper 1", "Physics", "phy_2023_mock1.pdf"),
        PastPaper("2021 Final Exam", "Physics", "phy_2021_final.pdf"),

        // --- English Papers ---
        PastPaper("2022 Paper II - Literature", "English", "eng_2022_paper2.pdf"),

        // --- Agriculture Papers ---
        PastPaper("2023 Practical Guide", "Agriculture", "agric_2023_practical.pdf"),

        // --- Computer Papers ---
        PastPaper("2022 Networking Test", "Computer", "comp_2022_network_test.pdf")
    )
}
