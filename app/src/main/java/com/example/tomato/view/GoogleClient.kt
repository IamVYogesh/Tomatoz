package com.example.tomato.view

import android.content.Context
import com.example.tomato.R
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.firebase.auth.FirebaseAuth


const val CLIENT_ID = "507973266172-2i0asdo1k6jp8df38nsabnq6uclprpff.apps.googleusercontent.com"
object GoogleClient {
    fun getGoogleClient(context: Context): GoogleSignInClient {
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN) // optional
//            .requestIdToken(CLIENT_ID)
            .requestEmail()  // your OAuth2 client ID
            .build()

        return GoogleSignIn.getClient(context, gso)
    }

}