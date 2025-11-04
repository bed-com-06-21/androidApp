package com.example.app.notifications

import android.content.Context
import android.content.SharedPreferences

/**
 * Simulates a remote "server" database of all available study materials.
 * In a real app, this data would be fetched from an online API.
 */
object RemoteMaterialSource {
    // Imagine this is your online database.
    // To test, you can add new items to this list and re-run the app.
    private val allRemoteMaterials = listOf(
        // --- Existing Materials ---
        "math_2023_final.pdf",
        "phy_2023_mock1.pdf",
        "eng_2022_paper2.pdf",
        "agric_2023_practical.pdf",
        "comp_2022_network_test.pdf",

        // --- NEW MATERIAL ADDED "ONLINE" ---
        "math_2024_quarterly_exam.pdf" // <-- Our worker will detect this new item
    )

    // This function simulates fetching the latest list of materials from a server.
    fun getLatestMaterials(): List<String> {
        return allRemoteMaterials
    }
}

/**
 * Manages the list of materials the user has already seen.
 * This uses SharedPreferences to persist data even if the app is closed.
 */
class SeenMaterialsManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("seen_materials_prefs", Context.MODE_PRIVATE)
    private val seenKey = "seen_materials_set"

    // Gets the set of file names the user has already been notified about.
    fun getSeenMaterialIds(): Set<String> {
        return prefs.getStringSet(seenKey, emptySet()) ?: emptySet()
    }

    // Adds a new file name to the set of seen materials.
    fun addSeenMaterial(materialId: String) {
        val currentSeen = getSeenMaterialIds().toMutableSet()
        currentSeen.add(materialId)
        prefs.edit().putStringSet(seenKey, currentSeen).apply()
    }
}

/**
 * Manages storing and retrieving the user's subscribed subject.
 * This is used by the background worker to check for relevant materials.
 */
object UserProfileManager {
    private const val PREFS_NAME = "user_profile_prefs"
    private const val SUBJECT_KEY = "subscribed_subject"

    // Saves the subject the user is subscribed to.
    // This should be called when the user selects a subject in the UI.
    fun saveSubscribedSubject(context: Context, subject: String) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(SUBJECT_KEY, subject).apply()
    }

    // Retrieves the subject the user is subscribed to.
    fun getSubscribedSubject(context: Context): String? {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getString(SUBJECT_KEY, null)
    }

    // A helper function to guess the subject from a file name.
    fun getSubjectFromFileName(fileName: String): String {
        return when {
            fileName.startsWith("math") -> "Mathematics"
            fileName.startsWith("phy") -> "Physics"
            fileName.startsWith("eng") -> "English"
            fileName.startsWith("agric") -> "Agriculture"
            fileName.startsWith("comp") -> "Computer"
            else -> "Unknown"
        }
    }
}
