package com.example.app.ui.theme.shared

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

/**
 * A shared ViewModel to hold state that needs to be accessed by multiple
 * composables, such as the currently selected subject.
 */
class SharedViewModel : ViewModel() {
    // Private mutable state for the selected subject
    private val _selectedSubject = mutableStateOf<String?>(null)
    // Public immutable state to be observed by composables
    val selectedSubject: State<String?> = _selectedSubject

    /**
     * Updates the selected subject.
     *
     * @param subject The new subject that was selected.
     */
    fun selectSubject(subject: String) {
        _selectedSubject.value = subject
    }
}
