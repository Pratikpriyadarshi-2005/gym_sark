package com.example.gymsark

// Defines the state of the UI at any given time
data class AuthUiState(
    val email: String = "",
    val password: String = "",
    val firstName: String = "",
    val lastName: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val userEmail: String? = null,
    val displayName: String? = null,
    val currentScreen: AuthScreen = AuthScreen.LOGIN,
    val isDarkMode: Boolean = false,
    val isOnlineMode: Boolean = true,

    // Profile fields
    val profileFullName: String = "",
    val profileAge: String = "",
    val profileGender: String = "",
    val profilePictureUri: String? = null,
    val profileSavedMessage: String? = null // To show the save confirmation
)
