package org.example.project

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    val profileViewModel = viewModel { ProfileViewModel() }
    val uiState by profileViewModel.uiState

    MaterialTheme(
        colorScheme = if (uiState.isDarkMode) {
            darkColorScheme()
        } else {
            lightColorScheme()
        }
    ) {
        Column(
            modifier = Modifier
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            ProfileCard(
                uiState = uiState,
                onToggleShowMore = {
                    profileViewModel.toggleShowMore()
                },
                onToggleDarkMode = {
                    profileViewModel.toggleDarkMode()
                },
                onToggleEditMode = {
                    profileViewModel.toggleEditMode()
                },
                onUpdateProfile = { name, major, email, phone, location ->
                    profileViewModel.updateProfile(
                        name, major, email, phone, location
                    )
                }
            )
        }
    }
}
