package com.example.tomato.view.screens

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.tomato.R
import com.example.tomato.Routes
import com.example.tomato.view.Colors
import com.example.tomato.viewModel.AuthViewModel
import kotlinx.coroutines.delay


@Composable
@Preview(showSystemUi = true)
fun ShoWSplashScreen(){

    val navController = rememberNavController()
    val viewModel : AuthViewModel = viewModel()
    SplashScreen(modifier = Modifier, navController, viewModel)
}

@Composable
fun SplashScreen(modifier: Modifier = Modifier, navController: NavController, viewModel: AuthViewModel){

    val context = LocalContext.current
    val authState by viewModel.authState.collectAsState()

    LaunchedEffect(true){
        delay(3000L)
        Log.d("Google", "Timed")
        viewModel.loggedIn(context)
//        navController.navigate(Routes.SignInScreen.route)
    }

    LaunchedEffect(authState) {
        when (authState) {
            is AuthViewModel.AuthState.SignedIn -> {
                navController.navigate(Routes.HomeScreen.route) {
                    popUpTo(Routes.SplashScreen.route) { inclusive = true }
                }
            }
            is AuthViewModel.AuthState.Initial,
            is AuthViewModel.AuthState.LoggedOut,
            is AuthViewModel.AuthState.Error -> {
                navController.navigate(Routes.SignInScreen.route) {
                    popUpTo(Routes.SplashScreen.route) { inclusive = true }
                }
            }
            else -> {} // Loading, etc.
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Colors.background),
        contentAlignment = Alignment.Center,
        
    ){
        Image(
            modifier = Modifier.size(150.dp),
            painter = painterResource(id = R.drawable.tomato),
            contentDescription = "tomato",
            colorFilter = ColorFilter.tint(Color(0xFF223DD6)),

        )
    }
}