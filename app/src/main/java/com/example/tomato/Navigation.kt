package com.example.tomato

import DetailScreen
import android.util.Log
import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.tomato.data.dataClasses.Menu
import com.example.tomato.view.screens.AboutScreen
import com.example.tomato.view.screens.HomePage
import com.example.tomato.view.screens.LoadingScreen
import com.example.tomato.view.screens.ProfileScreen
import com.example.tomato.view.screens.SignInScreen
import com.example.tomato.view.screens.SignUpScreen
import com.example.tomato.view.screens.SplashScreen
import com.example.tomato.view.screens.HomePage
import com.example.tomato.viewModel.AuthViewModel
import com.example.tomato.viewModel.SharedRestaurantViewModel
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.collectLatest

sealed class Routes(val route: String) {
    object SplashScreen : Routes("SplashScreen")
    object SignInScreen : Routes("SignInScreen")
    object SignUpScreen : Routes("SignUpScreen")
    object HomeScreen : Routes("HomeScreen")
    object AboutScreen : Routes("AboutScreen")
    object ProfileScreen : Routes("ProfileScreen")
    object DetailScreen : Routes("DetailScreen")
    object LoadingScreen : Routes("LoadingScreen")
    
}

@Composable
fun TomatoNavigation(
    modifier: Modifier
) {

//    val viewModel : AuthViewModel = viewModel()
//    val context = LocalContext.current
    val navController : NavHostController = rememberNavController()
//
//    LaunchedEffect(Unit) {
//        viewModel.authState.collectLatest { authState ->
//            when (authState) {
//                is AuthViewModel.AuthState.Loading -> navController.navigate(Routes.LoadingScreen.route) {
//                    popUpTo(Routes.SplashScreen.route) { inclusive = true }
//                }
//
//                is AuthViewModel.AuthState.SignedIn -> navController.navigate(Routes.HomeScreen.route) {
//                    popUpTo(Routes.SplashScreen.route) { inclusive = true }
//                }
//
//                is AuthViewModel.AuthState.Error -> {
//                    Toast.makeText(
//                        context,
//                        authState.message,
//                        Toast.LENGTH_SHORT
//                    ).show()
//                }
//
//                is AuthViewModel.AuthState.LoggedOut -> navController.navigate(Routes.SignInScreen.route) {
//                    popUpTo(Routes.SplashScreen.route) { inclusive = true }
//                }
//
//                is AuthViewModel.AuthState.Success -> navController.navigate(Routes.HomeScreen.route) {
//                    popUpTo(Routes.SignInScreen.route) { inclusive = true }
//                }
//            }
//        }
//    }

    NavHost(navController = navController, startDestination = Routes.SplashScreen.route) {
        composable(Routes.SplashScreen.route) {
            val authViewModel: AuthViewModel = viewModel()
            SplashScreen(modifier = modifier, viewModel = authViewModel, navController = navController)
        }

        composable(Routes.SignInScreen.route) {
            val authViewModel: AuthViewModel = viewModel()
            SignInScreen(
                modifier = Modifier,
                viewModel = authViewModel,
                navController = navController
            )
        }

        composable(Routes.SignUpScreen.route) {
            SignUpScreen(
                modifier = Modifier,
                navController = navController
            )
        }

        navigation(
            route = "home_graph",
            startDestination = Routes.HomeScreen.route
        ) {

            composable(Routes.HomeScreen.route) { backStackEntry ->
                val parentEntry = remember(backStackEntry) {
                    navController.getBackStackEntry("home_graph")
                }

                val sharedVM: SharedRestaurantViewModel =
                hiltViewModel(parentEntry)
                    HomePage(
                    modifier = Modifier,
                    navController = navController,
                    viewModel = sharedVM
                )
            }

            composable(route = "${Routes.DetailScreen.route}/{restaurantId}",
                arguments = listOf(navArgument("restaurantId") { type = NavType.StringType })
            ) { backStackEntry ->
                val restaurantId = backStackEntry.arguments?.getString("restaurantId")?:return@composable

                val parentEntry = remember(backStackEntry) {
                    navController.getBackStackEntry("home_graph")
                }

                val sharedVM: SharedRestaurantViewModel =
                    hiltViewModel(parentEntry)

                LaunchedEffect(restaurantId) {
                    sharedVM.selectRestaurant(restaurantId)
                }

                DetailScreen(
                    modifier = Modifier,
                    navController = navController,
                    viewModel = sharedVM
                )

            }

        }


        composable(Routes.AboutScreen.route) {
            val authViewModel: AuthViewModel = viewModel()
            AboutScreen(modifier = Modifier, navController = navController, authViewModel)
        }

        composable(Routes.ProfileScreen.route) {
            val authViewModel: AuthViewModel = viewModel()
            ProfileScreen (modifier = Modifier, authViewModel)
        }

        composable(Routes.LoadingScreen.route) {
            LoadingScreen()
        }

    }
}
