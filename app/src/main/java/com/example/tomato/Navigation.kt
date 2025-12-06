package com.example.tomato

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tomato.view.screens.HomePage
import com.example.tomato.view.screens.SignInScreen
import com.example.tomato.view.screens.SignUpScreen
import com.example.tomato.view.screens.SplashScreen
import com.example.tomato.viewModel.AuthViewModel

sealed class Routes(val route: String) {
    object SplashScreen : Routes("SplashScreen")
    object SignInScreen : Routes("SignInScreen")
    object SignUpScreen : Routes("SignUpScreen")
    object HomeScreen : Routes("HomeScreen")
}

@Composable
fun TomatoNavigation(
    modifier: Modifier,
    viewModel: AuthViewModel,
    navController: NavHostController
) {
    val authState by viewModel.authState.collectAsState()

    LaunchedEffect(authState) {
        when (authState) {
            is AuthViewModel.AuthState.SignedIn -> navController.navigate(Routes.HomeScreen.route) {
                popUpTo(Routes.SplashScreen.route) { inclusive = true }
            }
            is AuthViewModel.AuthState.LoggedOut -> navController.navigate(Routes.SignInScreen.route) {
                popUpTo(Routes.HomeScreen.route) { inclusive = true }
            }
            is AuthViewModel.AuthState.Success -> navController.navigate(Routes.HomeScreen.route) {
                popUpTo(Routes.SignInScreen.route) { inclusive = true }
            }
            else -> Unit
        }
    }

    NavHost(navController = navController, startDestination = Routes.SplashScreen.route) {
        composable(Routes.SplashScreen.route) {
            SplashScreen(modifier = modifier, navController = navController, viewModel = viewModel)
        }

        composable(Routes.SignInScreen.route) {
            SignInScreen(
                modifier = Modifier,
                viewModel = viewModel,
                navController = navController
            )
        }

        composable(Routes.SignUpScreen.route) {
            SignUpScreen(
                modifier = Modifier,
                navController = navController
            )
        }

        composable(Routes.HomeScreen.route) {
            HomePage(Modifier, viewModel)
        }
    }
}
