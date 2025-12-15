package com.example.tomato.view.screens

import android.util.Log
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.times
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.example.tomato.R
import com.example.tomato.Routes
import com.example.tomato.view.Colors
import com.example.tomato.view.GoogleClient
import com.example.tomato.viewModel.AuthViewModel
import com.google.android.gms.auth.api.signin.GoogleSignIn
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import okhttp3.Dispatcher
import kotlin.math.hypot
import kotlin.math.sqrt


//@Composable
//@Preview(showSystemUi = true)
//fun ShoWSplashScreen() {
//
//
//    val viewModel: AuthViewModel = viewModel()
//    val hiltViewModel: HomeViewModel = hiltViewModel()
//    SplashScreen(modifier = Modifier, viewModel, hiltViewModel)
//}

@Composable
fun SplashScreen(
    modifier: Modifier = Modifier,
    viewModel: AuthViewModel,
    navController : NavController
) {
    val authState by viewModel.authState.collectAsState()
    val context = LocalContext.current

    val density = LocalDensity.current
    val configuration = LocalConfiguration.current
    val widthPx = with(density) { configuration.screenWidthDp.dp.toPx() }
    val heightPx = with(density) { configuration.screenHeightDp.dp.toPx() }
    val maxRadius = sqrt(widthPx*widthPx + heightPx*heightPx)
    val radius = remember { Animatable(30f) }

    LaunchedEffect(authState) {
        when (authState) {
            AuthViewModel.AuthState.Loading -> {
            }

            AuthViewModel.AuthState.Authenticated -> {
                navController.navigate(Routes.HomeScreen.route) {
                    popUpTo(Routes.SplashScreen.route) { inclusive = true }
                    launchSingleTop = true
                }
            }

            AuthViewModel.AuthState.Unauthenticated -> {
                navController.navigate(Routes.SignInScreen.route) {
                    popUpTo(Routes.SplashScreen.route) { inclusive = true }
                    launchSingleTop = true
                }
            }

            is AuthViewModel.AuthState.Error -> {
                navController.navigate(Routes.SignInScreen.route) {
                    popUpTo(Routes.SplashScreen.route) { inclusive = true }
                    launchSingleTop = true
                }
            }
        }
    }

    LaunchedEffect(Unit) {
        delay(500)

        radius.animateTo(
            targetValue = maxRadius,
            animationSpec = tween(500, easing = LinearEasing)
        )
        val account = GoogleSignIn.getLastSignedInAccount(context)
        viewModel.checkLoggedIn( account)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Colors.background),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(with(density) { (radius.value * 2).toDp() }) // radius → diameter
                .background(Color(0xFF223DD6)) // Your desired color
        )
        AsyncImage(
            modifier = Modifier.size(150.dp),
            model = painterResource(id = R.drawable.tomato),
            contentDescription = "tomato",
            colorFilter = ColorFilter.tint(Color.White)
        )
    }
}
