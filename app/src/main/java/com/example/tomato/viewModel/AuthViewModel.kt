package com.example.tomato.viewModel

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import com.example.tomato.view.GoogleClient
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class AuthViewModel : ViewModel() {

    private val _authState = MutableStateFlow<AuthState>(AuthState.Initial)
    val authState: StateFlow<AuthState> = _authState

    fun onGoogleLogin(account: GoogleSignInAccount?) {
        _authState.value = AuthState.Loading
        if (account != null) {
            _authState.value = AuthState.Success
        } else {
            _authState.value = AuthState.Error("Google login failed")
        }
    }


    fun loggedIn(context: Context) {
        val loggedAccount = GoogleSignIn.getLastSignedInAccount(context)
        if (loggedAccount != null) {
            _authState.value = AuthState.SignedIn
        } else {
            _authState.value = AuthState.LoggedOut
        }
    }

    fun logout(context: Context) {
        _authState.value = AuthState.Loading
        val googleClient = GoogleClient.getGoogleClient(context)
        googleClient.signOut().addOnCompleteListener {
            if (it.isSuccessful) {
                _authState.value = AuthState.LoggedOut
            } else {
                _authState.value = AuthState.Error("Logout failed")
            }
        }
    }

    sealed class AuthState {
        object Initial : AuthState()
        object Success : AuthState()
        object SignedIn : AuthState()
        object Loading : AuthState()
        data class Error(val message: String) : AuthState()
        object LoggedOut : AuthState()
    }
}
