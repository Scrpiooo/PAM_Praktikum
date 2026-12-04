package org.example.project

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf

class ProfileViewModel : ViewModel() {

    private val _uiState = mutableStateOf(ProfileUiState())
    val uiState: State<ProfileUiState> = _uiState

    fun toggleShowMore() {
        _uiState.value = _uiState.value.copy(
            showMore = !_uiState.value.showMore
        )
    }

    fun toggleDarkMode() {
        _uiState.value = _uiState.value.copy(
            isDarkMode = !_uiState.value.isDarkMode
        )
    }

    fun toggleEditMode() {
        _uiState.value = _uiState.value.copy(
            isEditing = !_uiState.value.isEditing
        )
    }

    fun updateProfile(
        name: String,
        major: String,
        email: String,
        phone: String,
        location: String
    ) {
        _uiState.value = _uiState.value.copy(
            name = name,
            major = major,
            email = email,
            phone = phone,
            location = location,
            isEditing = false
        )
    }
}
