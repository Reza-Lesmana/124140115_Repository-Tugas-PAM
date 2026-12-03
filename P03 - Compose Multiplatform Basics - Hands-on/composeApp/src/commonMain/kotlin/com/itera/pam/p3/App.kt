package com.itera.pam.p3

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.itera.pam.p3.latihan.Handson1Screen
import com.itera.pam.p3.latihan.Handson2Screen
import com.itera.pam.p3.latihan.Handson3Screen
import com.itera.pam.p3.tugas.MyProfileApp
import com.itera.pam.p3.tugas.ProfileViewModel

private enum class Screen(val label: String) {
    Menu("Menu"),
    Latihan1("Latihan 1 - ProfileCard"),
    Latihan2("Latihan 2 - Login Form"),
    Latihan3("Latihan 3 - Product List"),
    Tugas("Tugas Praktikum - My Profile App")
}

@Composable
fun App() {
    val profileViewModel: ProfileViewModel = viewModel()
    val uiState by profileViewModel.uiState.collectAsState()

    MaterialTheme(
        colorScheme = if (uiState.isDarkMode) darkColorScheme() else lightColorScheme()
    ) {
        var screen by remember { mutableStateOf(Screen.Menu) }

        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                if (screen != Screen.Menu) {
                    Button(onClick = { screen = Screen.Menu }) {
                        Text("< Kembali ke Menu")
                    }
                }

                when (screen) {
                    Screen.Menu -> {
                        Text("Hands-on Pertemuan 3")
                        Text("Compose Multiplatform Basics")

                        Screen.entries
                            .filter { it != Screen.Menu }
                            .forEach { selectedScreen ->
                                Button(onClick = { screen = selectedScreen }) {
                                    Text(selectedScreen.label)
                                }
                            }
                    }

                    Screen.Latihan1 -> Handson1Screen()
                    Screen.Latihan2 -> Handson2Screen()
                    Screen.Latihan3 -> Handson3Screen()
                    Screen.Tugas -> MyProfileApp(viewModel = profileViewModel)
                }
            }
        }
    }
}
