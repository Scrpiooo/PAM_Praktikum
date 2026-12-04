package org.example.project

data class ProfileUiState(
    val name: String = "Fadilla Andia Putri",
    val major: String = "Mahasiswa Teknik Informatika",
    val email: String = "andiafadilla@gmail.com",
    val phone: String = "085809114771",
    val location: String = "Bandar Lampung",
    val nim: String = "124140136",
    val showMore: Boolean = false,
    val isDarkMode: Boolean = false,
    val isEditing: Boolean = false
)
