package com.deveshsharma.pinterst.ui.screens.auth

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.OAuthProvider
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {
    val db = Firebase.firestore
    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    fun onGoogleSignUp(googleAuthUiClient: GoogleAuthUiClient, onSuccess: () -> Unit) {
        viewModelScope.launch {
            isLoading = true
            val result = googleAuthUiClient.signIn()
            isLoading = false

            result.onSuccess { userData ->

                val userMap = hashMapOf(
                    "uid" to userData.userId,
                    "name" to (userData.userName ?: "Anonymous"),
                    "email" to (userData.email ?: ""),
                    "profile_pic" to (userData.profilePic ?: ""),
                    "createdAt" to System.currentTimeMillis()
                )

                db.collection("users")
                    .add(userMap)
                    .addOnSuccessListener {
                        Log.d("USER", "User profile saved for: ${userData.userId}")
                        onSuccess()
                    }
                    .addOnFailureListener { e ->
                        Log.w("USER", "Error saving profile", e)
                        errorMessage = "Account created but profile failed to save."
                    }
                onSuccess()
            }.onFailure {
                errorMessage = it.message ?: "Google Sign-In failed"
            }
        }
    }

    fun onFormSignUp(email : String, password : String, username : String, onSuccess: () -> Unit){
        viewModelScope.launch {
            isLoading = true
            val firebaseAuth = FirebaseAuth.getInstance()
            val user = firebaseAuth.createUserWithEmailAndPassword(
                email,
                password
            ).addOnSuccessListener {
                Log.d("USER", "User created successfully with id ${it.user?.uid}")
                val userMap = mapOf(
                    "username" to username,
                    "email" to email,
                    "createdAt" to System.currentTimeMillis(),
                    "profile_pic" to "",
                    "uid" to it.user?.uid
                )
                db.collection("users").add(userMap)
                isLoading = false
                errorMessage = null
                onSuccess()
            }.addOnFailureListener {
                isLoading = false
                errorMessage = it.message ?: "Sign Up failed"
            }
        }
    }

    fun onSignIn(email : String, password : String, onSuccess: () -> Unit){
        viewModelScope.launch {
            isLoading = true
            val firebaseAuth = FirebaseAuth.getInstance()
            val user = firebaseAuth.signInWithEmailAndPassword(
                email,
                password
            ).addOnSuccessListener {
                Log.d("USER", "User signed in successfully with id ${it.user?.uid}")
                isLoading = false
                errorMessage = null
                onSuccess()
            }.addOnFailureListener {
                isLoading = false
                errorMessage = it.message ?: "Sign In failed"
            }

        }
    }

    fun onGithubSignUp(context : Context, onSuccess: () -> Unit){

        val activity = context.findActivity() ?: return
        val firebaseAuth = FirebaseAuth.getInstance()

        val provider = OAuthProvider.newBuilder("github.com")


        // Optional: Request specific scopes if needed
        provider.scopes = listOf("user:email")

        // 2. Check if there's a pending result (useful if the app was killed)
        val pendingResultTask = firebaseAuth.pendingAuthResult
        if (pendingResultTask != null) {
            pendingResultTask.addOnSuccessListener { authResult ->
                saveGithubUserToFirestore(authResult, onSuccess)
                onSuccess()
            }.addOnFailureListener {
                // Handle error
            }
        } else {
            // 3. Start the flow
            firebaseAuth.startActivityForSignInWithProvider(activity, provider.build())
                .addOnSuccessListener { authResult ->
                    saveGithubUserToFirestore(authResult, onSuccess)
                    onSuccess()
                }
                .addOnFailureListener { e ->
                    // Handle error (e.g., user canceled)
                    e.printStackTrace()
                }
        }
    }


    fun Context.findActivity(): Activity? = when (this) {
        is Activity -> this
        is ContextWrapper -> baseContext.findActivity()
        else -> null
    }

    private fun saveGithubUserToFirestore(authResult: com.google.firebase.auth.AuthResult, onSuccess: () -> Unit) {
        val user = authResult.user
        val profile = authResult.additionalUserInfo?.profile

        // GitHub returns specific keys in the profile map
        val userMap = hashMapOf(
            "uid" to (user?.uid ?: ""),
            "username" to (profile?.get("name") ?: profile?.get("login") ?: "Github User"),
            "email" to (user?.email ?: ""),
            "profile_pic" to (profile?.get("avatar_url") ?: ""),
            "createdAt" to System.currentTimeMillis()
        )

        db.collection("users")
            .document(user?.uid ?: "") // Use .document(uid).set() to avoid duplicates
            .set(userMap)
            .addOnSuccessListener {
                Log.d("USER", "Github profile saved")
                onSuccess()
            }
            .addOnFailureListener { e ->
                errorMessage = "Failed to save profile: ${e.message}"
            }
    }

}