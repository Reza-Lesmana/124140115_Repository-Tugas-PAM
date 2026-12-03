package com.itera.pam.p3.tugas

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun EditProfileForm(
    uiState: ProfileUiState,
    onSave: (
        name: String,
        job: String,
        bio: String,
        email: String,
        phone: String,
        location: String
    ) -> Unit
) {

    var name by remember {
        mutableStateOf(uiState.name)
    }

    var job by remember {
        mutableStateOf(uiState.job)
    }

    var bio by remember {
        mutableStateOf(uiState.bio)
    }

    var email by remember {
        mutableStateOf(uiState.email)
    }

    var phone by remember {
        mutableStateOf(uiState.phone)
    }

    var location by remember {
        mutableStateOf(uiState.location)
    }


    Column(
        modifier = Modifier
            .padding(24.dp)
    ) {

        Text(
            text = "Edit Profile"
        )


        Spacer(
            modifier = Modifier.padding(8.dp)
        )


        OutlinedTextField(
            value = name,
            onValueChange = {
                name = it
            },
            label = {
                Text("Nama")
            },
            modifier = Modifier.fillMaxWidth()
        )


        OutlinedTextField(
            value = job,
            onValueChange = {
                job = it
            },
            label = {
                Text("Pekerjaan")
            },
            modifier = Modifier.fillMaxWidth()
        )


        OutlinedTextField(
            value = bio,
            onValueChange = {
                bio = it
            },
            label = {
                Text("Bio")
            },
            modifier = Modifier.fillMaxWidth()
        )


        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
            },
            label = {
                Text("Email")
            },
            modifier = Modifier.fillMaxWidth()
        )


        OutlinedTextField(
            value = phone,
            onValueChange = {
                phone = it
            },
            label = {
                Text("Phone")
            },
            modifier = Modifier.fillMaxWidth()
        )


        OutlinedTextField(
            value = location,
            onValueChange = {
                location = it
            },
            label = {
                Text("Location")
            },
            modifier = Modifier.fillMaxWidth()
        )


        Button(
            onClick = {
                onSave(
                    name,
                    job,
                    bio,
                    email,
                    phone,
                    location
                )
            }
        ) {
            Text("Save")
        }
    }
}