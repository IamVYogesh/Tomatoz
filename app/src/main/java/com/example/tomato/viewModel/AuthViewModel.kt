package com.example.tomato.viewModel

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.tomato.view.GoogleClient
import com.example.tomato.view.GoogleClient.getGoogleClient
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class AuthViewModel : ViewModel(){

    private val _authState = MutableStateFlow<AuthState>(AuthState.Initial)
    val authState: StateFlow<AuthState> = _authState

    fun onGoogleLogin(account: GoogleSignInAccount?) {
        _authState.value = AuthState.Loading

        if(account != null) {
            _authState.value = AuthState.Success
        } else {
            _authState.value = AuthState.Error("Google login failed")
        }
    }

    fun loggedIn(context: Context){
        val loggedAccount = GoogleSignIn.getLastSignedInAccount(context)
        if (loggedAccount != null) {
            _authState.value = AuthState.SignedIn
        }
    }

    fun logout(context: Context) {
        val googleClient = getGoogleClient(context)
        googleClient.signOut()

        _authState.value = AuthState.LoggedOut
    }


    sealed class AuthState {
        object Initial : AuthState()
        object SignedIn : AuthState()
        object Loading : AuthState()
        object Success : AuthState()
        data class Error(val message: String) : AuthState()
        object  LoggedOut : AuthState()

    }
}
