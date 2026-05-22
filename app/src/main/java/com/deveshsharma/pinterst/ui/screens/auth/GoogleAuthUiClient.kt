// ui/screens/auth/GoogleAuthUiClient.kt
package com.deveshsharma.pinterst.ui.screens.auth

import android.content.Context
import androidx.credentials.ClearCredentialStateRequest
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import com.deveshsharma.pinterst.R
import com.deveshsharma.pinterst.data.model.UserData
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.tasks.await

class GoogleAuthUiClient(
    private val context: Context,
    private val firebaseAuth: FirebaseAuth = FirebaseAuth.getInstance()
) {
    private val credentialManager = CredentialManager.create(context)

    suspend fun signIn(): Result<UserData> {
        return try {
            val auth = FirebaseAuth.getInstance()
            // 1. Configure Google ID Option
            val googleIdOption = GetGoogleIdOption.Builder()
                .setFilterByAuthorizedAccounts(false) // Set to false to allow new signups
                .setServerClientId(context.getString(R.string.server_client_id))
                .build()

            // 2. Request Credential
            val request = GetCredentialRequest.Builder()
                .addCredentialOption(googleIdOption)
                .build()

            val result = credentialManager.getCredential(context, request)
            // Use the helper to extract details directly from the credential data
            val googleIdTokenCredential =
                GoogleIdTokenCredential.createFrom(result.credential.data)

            val googleIdToken = googleIdTokenCredential.idToken
            val credential = GoogleAuthProvider.getCredential(googleIdToken, null)

            // Sign into Firebase
            val authResult = auth.signInWithCredential(credential).await()
            val firebaseUser = authResult.user

            // Return the details
            Result.success(
                UserData(
                    userId = firebaseUser?.uid ?: "",
                    userName = googleIdTokenCredential.displayName,
                    email = googleIdTokenCredential.id, // The ID in this object is actually the email
                    profilePic = googleIdTokenCredential.profilePictureUri?.toString()
                )
            )

        } catch (e: Exception) {
            Result.failure(e)
        }

    }

    suspend fun signOut() {
        credentialManager.clearCredentialState(ClearCredentialStateRequest())
        firebaseAuth.signOut()
    }
}