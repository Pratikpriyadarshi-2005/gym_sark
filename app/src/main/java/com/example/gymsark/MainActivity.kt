package com.example.gymsark

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.gymsark.ui.theme.GymSarkTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val authViewModel: AuthViewModel = viewModel()
            val uiState by authViewModel.uiState.collectAsState()

            GymSarkTheme(darkTheme = uiState.isDarkMode) {
                val snackbarHostState = remember { SnackbarHostState() }

                // For general error messages and profile saved messages
                LaunchedEffect(uiState.errorMessage, uiState.profileSavedMessage) {
                    uiState.errorMessage?.let {
                        snackbarHostState.showSnackbar(it)
                        authViewModel.clearErrorMessage()
                    }
                    uiState.profileSavedMessage?.let {
                        snackbarHostState.showSnackbar(it)
                        authViewModel.clearProfileSavedMessage()
                    }
                }

                Scaffold(snackbarHost = { SnackbarHost(snackbarHostState) }) { paddingValues ->
                    Box(
                        modifier = Modifier.fillMaxSize().padding(paddingValues),
                        contentAlignment = Alignment.Center
                    ) {
                        // Main navigation logic
                        when (uiState.currentScreen) {
                            AuthScreen.LOGIN -> LoginScreen(
                                email = uiState.email,
                                password = uiState.password,
                                onEmailChange = authViewModel::onEmailChange,
                                onPasswordChange = authViewModel::onPasswordChange,
                                onLoginClick = authViewModel::login,
                                onSwitchToSignup = authViewModel::switchToSignup
                            )
                            AuthScreen.SIGNUP -> SignupScreen(
                                firstName = uiState.firstName,
                                lastName = uiState.lastName,
                                email = uiState.email,
                                password = uiState.password,
                                onFirstNameChange = authViewModel::onFirstNameChange,
                                onLastNameChange = authViewModel::onLastNameChange,
                                onEmailChange = authViewModel::onEmailChange,
                                onPasswordChange = authViewModel::onPasswordChange,
                                onSignupClick = authViewModel::signup,
                                onSwitchToLogin = authViewModel::switchToLogin
                            )
                            AuthScreen.HOME -> MainAppScreen(authViewModel = authViewModel)

                            AuthScreen.SETTINGS -> SettingsScreen(
                                isDarkMode = uiState.isDarkMode,
                                onDarkModeChange = authViewModel::onDarkModeChange,
                                isOnlineMode = uiState.isOnlineMode,
                                onOnlineModeChange = authViewModel::onOnlineModeChange,
                                onNavigateBack = authViewModel::navigateBackFromSettings
                            )

                            AuthScreen.PROFILE -> ProfileScreen(
                                fullName = uiState.profileFullName,
                                age = uiState.profileAge,
                                gender = uiState.profileGender,
                                onFullNameChange = authViewModel::onProfileFullNameChange,
                                onAgeChange = authViewModel::onProfileAgeChange,
                                onGenderChange = authViewModel::onProfileGenderChange,
                                onNavigateBack = authViewModel::navigateBackFromProfile,
                                onSaveProfile = authViewModel::saveProfile
                            )
                        }

                        if (uiState.isLoading) {
                            CircularProgressIndicator()
                        }
                    }
                }
            }
        }
    }
}
