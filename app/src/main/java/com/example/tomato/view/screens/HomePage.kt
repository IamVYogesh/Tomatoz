package com.example.tomato.view.screens

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.tomato.R
import com.example.tomato.Routes
import com.example.tomato.data.RecommendedFoodItems
import com.example.tomato.data.SampleFoodItems
import com.example.tomato.data.SearchCard
import com.example.tomato.view.Colors
import com.example.tomato.view.GoogleClient.getGoogleClient
import com.example.tomato.view.RecommendedFoodItem
import com.example.tomato.view.SampleFoodCard
import com.example.tomato.view.SearchCards
import com.example.tomato.viewModel.AuthViewModel

@Composable
@Preview(showSystemUi = true)
fun ShowHomePage(){
    val navController = rememberNavController()
    val viewModel : AuthViewModel = viewModel()
    HomePage(modifier = Modifier, navController, viewModel )
}

@Composable
fun HomePage(modifier: Modifier, navController: NavController, viewModel: AuthViewModel) {

    val context = LocalContext.current

    val sampleFoodList = listOf(
        SampleFoodItems(R.drawable.biriyani, "Biriyani"),
        SampleFoodItems(R.drawable.cakes4, "Cakes"),
        SampleFoodItems(R.drawable.rolls, "Rolls"),
        SampleFoodItems(R.drawable.biriyani, "Biriyani"),
        SampleFoodItems(R.drawable.cakes4, "Cakes"),
        SampleFoodItems(R.drawable.rolls, "Rolls"),
        SampleFoodItems(R.drawable.biriyani, "Biriyani"),
        SampleFoodItems(R.drawable.cakes4, "Cakes"),

        )

    val filterList = listOf(
        SearchCard(Icons.Filled.Notifications, "Search", Icons.Filled.ArrowDropDown),
        SearchCard(filterName = "Under 30 Mins"),
        SearchCard(filterName = "Near to you"),
        SearchCard(filterName = "Great offers"),
        SearchCard(filterName = "Under $5"),
        SearchCard(filterName = "Pure veg"),
        SearchCard(filterName = "Rating 4.0+"),
        SearchCard(filterName = "Previously ordered")
    )

    val recommendedFoodList = listOf(
        RecommendedFoodItems(R.drawable.biriyani, "Flat 100% off", 4.0, "Restaurant name", "25-30 mins"),
        RecommendedFoodItems(R.drawable.rolls, "Flat 50% off", 4.5, "Restaurant name", "25-30 mins"),
        RecommendedFoodItems(R.drawable.cakes4, "Flat 100% off", 2.6, "Restaurant name", "25-30 mins"),
        RecommendedFoodItems(R.drawable.rolls, "Flat 15% off", 4.5, "Restaurant name", "25-30 mins"),
        RecommendedFoodItems(R.drawable.biriyani, "Flat 52% off", 4.9, "Restaurant name", "25-30 mins"),
        RecommendedFoodItems(R.drawable.cakes4, "Flat 100% off", 4.5, "Restaurant name", "25-30 mins"),
        RecommendedFoodItems(R.drawable.biriyani, "Flat 100% off", 3.0, "Restaurant name", "25-30 mins"),
        RecommendedFoodItems(R.drawable.rolls, "Flat 100% off", 5.3, "Restaurant name", "25-30 mins"),
        RecommendedFoodItems(R.drawable.biriyani, "Flat 100% off", 5.0, "Restaurant name", "25-30 mins"),
        RecommendedFoodItems(R.drawable.biriyani, "Flat 100% off", 4.2, "Restaurant name", "25-30 mins"),
        RecommendedFoodItems(R.drawable.cakes4, "Flat 100% off", 4.5, "Restaurant name", "25-30 mins"),
        RecommendedFoodItems(R.drawable.biriyani, "Flat 100% off", 1.5, "Restaurant name", "25-30 mins"),
        RecommendedFoodItems(R.drawable.rolls, "Flat 100% off", 4.6, "Restaurant name", "25-30 mins"),
        RecommendedFoodItems(R.drawable.biriyani, "Flat 100% off", 4.0, "Restaurant name", "25-30 mins"),

        )

    Box(
        modifier = Modifier.fillMaxSize()
    ){
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Colors.background)
        ) {
            item{
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                        .background(Colors.theme)
                )
            }
            item{
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(110.dp)
                        .padding(5.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    items(sampleFoodList) { food ->
                        SampleFoodCard(food.foodImage, food.foodName)
                        Spacer(modifier = Modifier.width(5.dp))
                    }

                }
            }

            item{
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(40.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    items(filterList) { searchCard ->
                        SearchCards(
                            searchCard.filterIcon,
                            searchCard.filterName,
                            searchCard.dropDownIcon
                        )
                        Spacer(modifier = Modifier.width(5.dp))
                    }

                }
            }

            item{ Text(
                modifier = Modifier.padding(start = 10.dp, top = 15.dp),
                text = "RECOMMENDED FOR YOU", color = Colors.theme,
                fontSize = 16.sp
            ) }

            item {
                LazyHorizontalGrid(
                    rows = GridCells.Fixed(2),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(710.dp) // Height for 2 rows of 150dp cards + 8dp spacing
                        .padding(5.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(recommendedFoodList) { food ->
                        RecommendedFoodItem(
                            food.foodImage,
                            food.offer,
                            food.rating,
                            food.restaurantName,
                            food.deliveryTime
                        )
                    }
                }
            }
        }

        Button(
            onClick = {
                viewModel.logout(context)
                navController.navigate(Routes.SignInScreen.route) {
                    popUpTo(Routes.SignUpScreen.route) { inclusive = true }
                }
            }
        ) {
            Text(text = "Sign Out")
        }
    }
}