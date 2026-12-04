package org.example.project

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

@Composable
fun ProfileCard(
    uiState: ProfileUiState,
    onToggleShowMore: () -> Unit,
    onToggleDarkMode: () -> Unit,
    onToggleEditMode: () -> Unit,
    onUpdateProfile: (String, String, String, String, String) -> Unit
) {
    Card(
        modifier = Modifier
            .padding(16.dp)
            .width(340.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(vertical = 28.dp, horizontal = 12.dp)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ProfileHeader(
                name = uiState.name,
                major = uiState.major
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text("Email: ${uiState.email}")
            Text("Phone: ${uiState.phone}")
            Text("Location: ${uiState.location}")

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = onToggleShowMore) {
                Text(if (uiState.showMore) "Hide Info" else "Show More")
            }

            AnimatedVisibility(visible = uiState.showMore) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("NIM: ${uiState.nim}")
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(onClick = onToggleEditMode) {
                Text(if (uiState.isEditing) "Cancel Edit" else "Edit Profile")
            }

            Button(onClick = onToggleDarkMode) {
                Text(if (uiState.isDarkMode) "Light Mode" else "Dark Mode")
            }

            if (uiState.isEditing) {
                EditProfileForm(
                    uiState = uiState,
                    onSave = onUpdateProfile
                )
            }
        }
    }
}
