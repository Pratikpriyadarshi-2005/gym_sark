package com.example.gymsark

import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class AuthViewModel : ViewModel() {

    private val firebaseAuth: FirebaseAuth = FirebaseAuth.getInstance()
    private val db = Firebase.firestore

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState

    init {
        firebaseAuth.currentUser?.let {
            _uiState.value = _uiState.value.copy(
                userEmail = it.email,
                displayName = it.displayName?.substringBefore(" "),
                currentScreen = AuthScreen.HOME
            )
            fetchUserProfile(it.uid)
        }
    }

    // Input Changes
    fun onEmailChange(email: String) { _uiState.value = _uiState.value.copy(email = email) }
    fun onPasswordChange(password: String) { _uiState.value = _uiState.value.copy(password = password) }
    fun onFirstNameChange(name: String) { _uiState.value = _uiState.value.copy(firstName = name) }
    fun onLastNameChange(name: String) { _uiState.value = _uiState.value.copy(lastName = name) }
    fun onProfileFullNameChange(name: String) { _uiState.value = _uiState.value.copy(profileFullName = name) }
    fun onProfileAgeChange(age: String) { _uiState.value = _uiState.value.copy(profileAge = age) }
    fun onProfileGenderChange(gender: String) { _uiState.value = _uiState.value.copy(profileGender = gender) }

    // Navigation
    fun switchToLogin() { _uiState.value = AuthUiState(currentScreen = AuthScreen.LOGIN) }
    fun switchToSignup() { _uiState.value = AuthUiState(currentScreen = AuthScreen.SIGNUP) }
    fun navigateToSettings() { _uiState.value = _uiState.value.copy(currentScreen = AuthScreen.SETTINGS) }
    fun navigateBackFromSettings() { _uiState.value = _uiState.value.copy(currentScreen = AuthScreen.HOME) }
    fun navigateToProfile() { _uiState.value = _uiState.value.copy(currentScreen = AuthScreen.PROFILE) }
    fun navigateBackFromProfile() { _uiState.value = _uiState.value.copy(currentScreen = AuthScreen.HOME) }

    // Settings
    fun onDarkModeChange(isDark: Boolean) { _uiState.value = _uiState.value.copy(isDarkMode = isDark) }
    fun onOnlineModeChange(isOnline: Boolean) { _uiState.value = _uiState.value.copy(isOnlineMode = isOnline) }

    // Profile Actions
    fun saveProfile() {
        val user = firebaseAuth.currentUser ?: return
        val profileData = hashMapOf(
            "fullName" to _uiState.value.profileFullName,
            "age" to _uiState.value.profileAge,
            "gender" to _uiState.value.profileGender
        )

        db.collection("users").document(user.uid).set(profileData)
            .addOnSuccessListener {
                _uiState.value = _uiState.value.copy(profileSavedMessage = "Profile Saved!")
            }
            .addOnFailureListener { e ->
                _uiState.value = _uiState.value.copy(errorMessage = "Failed to save profile: ${e.message}")
            }
    }

    private fun fetchUserProfile(userId: String) {
        db.collection("users").document(userId).get()
            .addOnSuccessListener { document ->
                if (document != null && document.exists()) {
                    _uiState.value = _uiState.value.copy(
                        profileFullName = document.getString("fullName") ?: "",
                        profileAge = document.getString("age") ?: "",
                        profileGender = document.getString("gender") ?: ""
                    )
                }
            }
    }

    fun clearProfileSavedMessage() {
        _uiState.value = _uiState.value.copy(profileSavedMessage = null)
    }

    // Auth Actions
    fun login() {
        firebaseAuth.signInWithEmailAndPassword(_uiState.value.email.trim(), _uiState.value.password.trim())
            .addOnCompleteListener { task ->
                _uiState.value = _uiState.value.copy(isLoading = false)
                if (task.isSuccessful) {
                    val user = firebaseAuth.currentUser!!
                    _uiState.value = _uiState.value.copy(
                        userEmail = user.email,
                        displayName = user.displayName?.substringBefore(" "),
                        currentScreen = AuthScreen.HOME
                    )
                    fetchUserProfile(user.uid)
                } else {
                    _uiState.value = _uiState.value.copy(errorMessage = task.exception?.localizedMessage)
                }
            }
    }

    fun signup() {
        val email = _uiState.value.email.trim()
        val password = _uiState.value.password.trim()
        val firstName = _uiState.value.firstName.trim()
        val lastName = _uiState.value.lastName.trim()
        if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty() || password.isEmpty()) {
            _uiState.value = _uiState.value.copy(errorMessage = "All fields are required.")
            return
        }
        _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
        firebaseAuth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val user = firebaseAuth.currentUser
                    val profileUpdate = UserProfileChangeRequest.Builder().setDisplayName("$firstName $lastName").build()
                    user?.updateProfile(profileUpdate)?.addOnCompleteListener { profileTask ->
                        _uiState.value = _uiState.value.copy(isLoading = false)
                        if (profileTask.isSuccessful) {
                            _uiState.value = _uiState.value.copy(
                                userEmail = user.email,
                                displayName = firstName,
                                currentScreen = AuthScreen.HOME
                            )
                        }
                    }
                } else {
                    _uiState.value = _uiState.value.copy(isLoading = false, errorMessage = task.exception?.localizedMessage)
                }
            }
    }

    fun logout() {
        firebaseAuth.signOut()
        _uiState.value = AuthUiState(currentScreen = AuthScreen.LOGIN)
    }

    fun clearErrorMessage() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}
