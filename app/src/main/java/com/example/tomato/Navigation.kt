package com.example.tomato

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tomato.view.screens.HomePage
import com.example.tomato.view.screens.SignInScreen
import com.example.tomato.view.screens.SignUpScreen
import com.example.tomato.view.screens.SplashScreen
import com.example.tomato.viewModel.AuthViewModel

sealed class Routes(val route: String) {
    object SignInScreen : Routes("SignInScreen")
    object SignUpScreen : Routes("SignUpScreen")
    object HomeScreen : Routes("HomeScreen")

    object SplashScreen : Routes("SplashScreen")
}

@Composable
fun TomatoNavigation(modifier: Modifier){

    val navController = rememberNavController()
    val viewModel : AuthViewModel = viewModel()

    NavHost(navController = navController, startDestination = Routes.SplashScreen.route){

        composable(Routes.SplashScreen.route){
            SplashScreen(Modifier, navController, viewModel)
        }

        composable(Routes.SignInScreen.route){
            SignInScreen(
                modifier = Modifier,
                viewModel = viewModel,
                navController = navController
            )
        }

        composable(Routes.SignUpScreen.route){
            SignUpScreen(
                modifier = Modifier,
//                viewModel = viewModel,
                navController = navController
            )
        }

        composable(Routes.HomeScreen.route){
            HomePage(Modifier, navController, viewModel)
        }
    }
}
