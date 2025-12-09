package com.example.tomato.viewModel

import android.R.attr.name
import android.content.Context
import android.util.Log
import android.util.Log.e
import android.widget.Toast
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tomato.data.User
import com.example.tomato.view.GoogleClient
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlin.contracts.contract


class AuthViewModel : ViewModel() {

    private val _authState = MutableStateFlow<AuthState>(AuthState.Initial)
    val authState: StateFlow<AuthState> = _authState


    private val _user = MutableStateFlow(User(email = "Email", nickName = "Name"))
    val user: StateFlow<User> = _user

     fun onGoogleLogin(account: GoogleSignInAccount?) {
        _authState.value = AuthState.Loading

        viewModelScope.launch {
            try {
                if (account != null) {
                    val name = account.displayName
                    val email = account.email

                    val db = Firebase.firestore
                    val usersCollection = db.collection("users")
                    val snapshot = usersCollection.whereEqualTo("email", email).get().await()

                    if (snapshot.isEmpty) {
                        val userData = hashMapOf(
                            "nickName" to name,
                            "email" to email,
                            // Initialize other fields as well
                            "mobileNumber" to "",
                            "dob" to "",
                            "anniversary" to "",
                            "gender" to ""
                        )
                        val docRef = usersCollection.add(userData).await()
//                        fetchUser()
                    }
                    _authState.value = AuthState.Success
                    _user.value = User(nickName = name, email = email?:"")
                }
                else {
                    _authState.value = AuthState.Error("Account is null")
                }
            }catch (e : Exception){
                _authState.value = AuthState.Error(e.message?:"")
            }

        }
    }

//    fun fetchUser() {
//        viewModelScope.launch {
//            try {
//                val loggedAccount = GoogleSignIn.getLastSignedInAccount(GoogleClient.appContext)
//                if (loggedAccount?.email == null) {
//                    // Cannot fetch user if email is not available
//                    return@launch
//                }
//
//                val db = Firebase.firestore
//                val snapshot = db.collection("users")
//                    .whereEqualTo("email", loggedAccount.email)
//                    .get()
//                    .await()
//
//                if (!snapshot.isEmpty) {
//                    val document = snapshot.documents.first() // Get the first (and only) document
//                    val userFromDb = document.toObject(User::class.java)
//
//                    // *** CRITICAL FIX: Set the user state with data AND documentId ***
//                    if (userFromDb != null) {
//                        _user.value = userFromDb.copy(documentId = document.id)
//                    }
//                    _authState.value = AuthState.SignedIn
//                } else {
//                    _authState.value = AuthState.LoggedOut
//                }
//
//            } catch (e: Exception) {
//                _authState.value = AuthState.Error(e.message ?: "Failed to fetch user")
//            }
//        }
//    }




    fun loggedIn(context: Context) {
        val loggedAccount = GoogleSignIn.getLastSignedInAccount(context)
        val email = loggedAccount?.email
        val name = loggedAccount?.displayName

        _user.value = User(nickName = name, email = email?:"")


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

    // In your AuthViewModel.kt file

    fun updateUser(
        name: String,
        mobile: String,
        email: String,
        dob: String,
        anniversary: String,
        gender: String,
        context: Context
    ) {
        val currentUser = _user.value
        currentUser.documentId?.let { documentId ->
            val db = Firebase.firestore
            val userRef = db.collection ("users").document(documentId)

            val updates = mapOf(
                "nickName" to name,
                "mobileNumber" to mobile,
                "email" to email,
                "dob" to dob,
                "anniversary" to anniversary,
                "gender" to gender
            )

            userRef.update(updates)
                .addOnSuccessListener {
                    Toast.makeText(context, "Profile updated successfully", Toast.LENGTH_SHORT)
                }
                .addOnFailureListener { e ->
                    Toast.makeText(context, "Profile not updated", Toast.LENGTH_SHORT)
                }
        }
    }

}
