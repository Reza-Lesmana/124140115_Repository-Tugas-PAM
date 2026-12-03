package com.itera.pam.p3.tugas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun MyProfileApp(
    viewModel: ProfileViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var isEditing by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (isEditing) {
            EditProfileForm(
                uiState = uiState,
                onSave = { name, job, bio, email, phone, location ->
                    viewModel.updateProfile(
                        name = name,
                        job = job,
                        bio = bio,
                        email = email,
                        phone = phone,
                        location = location
                    )
                    isEditing = false
                }
            )

            Button(onClick = { isEditing = false }) {
                Text("Batal")
            }
        } else {
            ProfileHeader(
                name = uiState.name,
                job = uiState.job
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Tentang Saya",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = uiState.bio,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(20.dp))

            ProfileCard(
                email = uiState.email,
                phone = uiState.phone,
                location = uiState.location
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(onClick = { isEditing = true }) {
                Text("Edit Profile")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = { viewModel.toggleDarkMode() }) {
            Text(
                if (uiState.isDarkMode) "Light Mode" else "Dark Mode"
            )
        }
    }
}

@Composable
fun ProfileHeader(
    name: String,
    job: String
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "Foto profil",
                tint = Color.White,
                modifier = Modifier.size(70.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = name,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = job,
            color = Color.Gray
        )
    }
}

@Composable
fun ProfileCard(
    email: String,
    phone: String,
    location: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            InfoItem(Icons.Default.Email, "Email", email)
            InfoItem(Icons.Default.Phone, "Phone", phone)
            InfoItem(Icons.Default.LocationOn, "Location", location)
        }
    }
}

@Composable
fun InfoItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    value: String
) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Icon(
            imageVector = icon,
            contentDescription = title
        )

        Text(
            text = title,
            color = Color.Gray,
            fontSize = 14.sp
        )

        Text(
            text = value,
            fontWeight = FontWeight.Medium
        )
    }
}
