package com.example.tomato.viewModel

import android.content.Context
import android.widget.Toast
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tomato.data.dataClasses.User
import com.example.tomato.view.GoogleClient
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.firebase.Firebase
import com.google.firebase.crashlytics.buildtools.reloc.org.apache.http.auth.AuthState
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await


class AuthViewModel : ViewModel() {

    sealed class AuthState {
        object Loading : AuthState()
        object Authenticated : AuthState()
        object Unauthenticated : AuthState()
        data class Error(val message: String) : AuthState()
    }

    private val _authState = MutableStateFlow<AuthState>(AuthState.Loading)
    val authState: StateFlow<AuthState> = _authState.asStateFlow()

    private val _user = MutableStateFlow<User?>(null)
    val user = _user.asStateFlow()

    fun onGoogleLogin(account: GoogleSignInAccount?) {
        if (account == null) {
            _authState.value = AuthState.Error("Account is null")
            return
        }

        viewModelScope.launch {
            try {
                _authState.value = AuthState.Loading

                val db = Firebase.firestore
                val users = db.collection("users")

                val email = account.email ?: ""
                val name = account.displayName ?: ""

                val snapshot = users.whereEqualTo("email", email).get().await()

                val documentId = if (snapshot.isEmpty) {
                    users.add(
                        mapOf(
                            "nickName" to name,
                            "email" to email,
                            "mobileNumber" to "",
                            "dob" to "",
                            "anniversary" to "",
                            "gender" to ""
                        )
                    ).await().id
                } else {
                    snapshot.documents.first().id
                }

                _user.value = User(
                    documentId = documentId,
                    nickName = name,
                    email = email
                )

                _authState.value = AuthState.Authenticated

            } catch (e: Exception) {
                _authState.value = AuthState.Error(e.message ?: "Login failed")
            }
        }
    }

    fun checkLoggedIn(account: GoogleSignInAccount?) {
        _authState.value =
            if (account != null) AuthState.Authenticated
            else AuthState.Unauthenticated
    }

    fun logout(signOut: suspend () -> Unit) {
        viewModelScope.launch {
            try {
                _authState.value = AuthState.Loading
                signOut()
                _authState.value = AuthState.Unauthenticated
            } catch (e: Exception) {
                _authState.value = AuthState.Error("Logout failed")
            }
        }
    }

    fun updateUser(
        name: String,
        mobile: String,
        email: String,
        dob: String,
        anniversary: String,
        gender: String,
        context: Context
    ) {
        val user = _user.value ?: return

        viewModelScope.launch {
            Firebase.firestore
                .collection("users")
                .document(user.documentId!!)
                .update(
                    mapOf(
                        "nickName" to name,
                        "mobileNumber" to mobile,
                        "email" to email,
                        "dob" to dob,
                        "anniversary" to anniversary,
                        "gender" to gender
                    )
                ).await()

            _user.value = user.copy(
                nickName = name,
                email = email
            )
        }
    }
}
