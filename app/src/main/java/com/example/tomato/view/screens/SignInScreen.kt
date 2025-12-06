package com.example.tomato.view.screens

import android.R.attr.onClick
import android.util.Log
import android.util.Log.v
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.tomato.R
import com.example.tomato.Routes
import com.example.tomato.view.Colors
import com.example.tomato.view.GoogleClient
import com.example.tomato.viewModel.AuthViewModel
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.common.api.ApiException

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignInScreen(
    modifier: Modifier = Modifier,
    viewModel: AuthViewModel,
    navController: NavController
) {

    var eMail by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    val context = LocalContext.current
    val authState by viewModel.authState.collectAsState()

    val googleSignInClient = remember { GoogleClient.getGoogleClient(context) }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
        try {
            val account = task.getResult(ApiException::class.java)
            Log.d("GOOGLE", "Signed in: ${account.email}")
            viewModel.onGoogleLogin(account)
        } catch (e: Exception) {
            Log.e("GOOGLE", "Failed: ${e.localizedMessage}")
        }
    }

//    LaunchedEffect(authState) {
//        when (authState) {
//            is AuthViewModel.AuthState.SignedIn -> {
//                navController.navigate(Routes.HomeScreen.route) {
//                    popUpTo(Routes.SignInScreen.route) { inclusive = true }
//                }
//            }
//
//            is AuthViewModel.AuthState.Success -> {
//                navController.navigate(Routes.HomeScreen.route) {
//                    popUpTo(Routes.SignInScreen.route) { inclusive = true }
//                }
//            }
//            is AuthViewModel.AuthState.Error -> {
//                val msg = (authState as AuthViewModel.AuthState.Error).message
//                Log.d("GOOGLE", "Error: $msg")
//                Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
//            }
//
//            is AuthViewModel.AuthState.LoggedOut -> {
//                navController.navigate(Routes.SignInScreen.route) {
//                    popUpTo(Routes.SignUpScreen.route) { inclusive = true }
//                }
//            }
//            else -> Unit
//        }
//    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Colors.background),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
//        CustomTextField(eMail, { eMail = it }, "Enter Email")
//
//        Spacer(Modifier.height(10.dp))
//
//        CustomTextField(password, { password = it }, "Enter Password")

        Spacer(Modifier.height(5.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = 18.dp),
            horizontalArrangement = Arrangement.End
        ) {
            Text(text = "Forgot Password?", color = Colors.theme)
            Text(text = "/", color = Colors.theme)
            Text(
                text = "Sign Up",
                color = Colors.theme,
                modifier = Modifier.clickable { navController.navigate(Routes.SignUpScreen.route) })
        }

        Spacer(Modifier.height(10.dp))

//        when (authState) {
//            is AuthViewModel.AuthState.Loading -> {
//                CircularProgressIndicator()
//            }
//            else -> {
//                Button(
//                    onClick = {
////                        viewModel.signIn(eMail, password)
//                              },
//                    shape = RoundedCornerShape(5.dp),
//                    colors = ButtonDefaults.buttonColors(
//                        containerColor = Colors.theme
//                    ),
//                    border = BorderStroke(1.dp, Color.Gray),
//                    modifier = Modifier
//                        .width(150.dp)
//                        .height(50.dp),
//                ) {
//                    Text(text = "Sign In", color = Color.White)
//                }
//            }
//        }

        Spacer(Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            HorizontalDivider(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 15.dp),
                thickness = 1.dp,
                color = Colors.theme
            )
            Text("  OR  ")
            HorizontalDivider(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 15.dp),
                thickness = 1.dp,
                color = Colors.theme
            )
        }

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = { launcher.launch(googleSignInClient.signInIntent) },
            modifier = Modifier
                .width(230.dp)
                .height(50.dp),
            shape = RoundedCornerShape(5.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White
            ),
            border = BorderStroke(1.dp, Color.Gray)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.google),
                contentDescription = "Google Icon",
                modifier = Modifier.size(25.dp),
                tint = Color.Unspecified
            )
            Spacer(Modifier.width(10.dp))
            Text(text = "Continue with Google", color = Color.Black)
        }
    }
}

