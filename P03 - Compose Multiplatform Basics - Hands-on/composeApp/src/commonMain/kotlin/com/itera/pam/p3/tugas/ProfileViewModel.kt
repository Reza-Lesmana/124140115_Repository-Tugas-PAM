package com.itera.pam.p3.tugas


import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow


class ProfileViewModel : ViewModel() {


    private val _uiState =
        MutableStateFlow(ProfileUiState())


    val uiState: StateFlow<ProfileUiState> =
        _uiState.asStateFlow()



    fun updateProfile(
        name: String,
        job: String,
        bio: String,
        email: String,
        phone: String,
        location: String
    ) {

        _uiState.value = _uiState.value.copy(
            name = name,
            job = job,
            bio = bio,
            email = email,
            phone = phone,
            location = location
        )

    }



    fun toggleDarkMode() {

        _uiState.value = _uiState.value.copy(
            isDarkMode = !_uiState.value.isDarkMode
        )

    }

}