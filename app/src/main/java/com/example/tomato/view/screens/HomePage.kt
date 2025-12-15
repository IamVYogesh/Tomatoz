package com.example.tomato.view.screens

import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tomato.R
import com.example.tomato.data.dataClasses.Menu
import com.example.tomato.data.dataClasses.SampleFoodItems
import com.example.tomato.data.dataClasses.SearchCard
import com.example.tomato.view.Colors
import com.example.tomato.view.SampleFoodCard
import com.example.tomato.view.SearchCards
import com.example.tomato.viewModel.AuthViewModel
import com.google.accompanist.pager.ExperimentalPagerApi
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.PagerState
import com.google.accompanist.pager.rememberPagerState
import kotlin.collections.map
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.example.tomato.Routes
import com.example.tomato.apiServices.RestaurantService
import com.example.tomato.data.dataClasses.Restaurant
import com.example.tomato.data.repository.HomePageRepository
import com.example.tomato.viewModel.ApiState
import com.example.tomato.viewModel.SharedRestaurantViewModel
import com.google.gson.Gson



//@Composable
//@Preview(showSystemUi = true)
//fun ShowHomePage() {
//    val viewModel: AuthViewModel = viewModel()
//    val navController = rememberNavController()
//    HomePage(
//        modifier = Modifier, viewModel, navController,
//
//    )
//}


@Composable
fun HomePage(modifier: Modifier, viewModel: SharedRestaurantViewModel, navController: NavController){

    val apiState by viewModel.apiState.collectAsState()
    val restaurants = (apiState as? ApiState.Success)?.data.orEmpty()
    val isLoading = apiState is ApiState.Loading
    val isError = apiState is ApiState.Error

    Box(modifier = Modifier.fillMaxSize()) {

        HomeContent(
            modifier = modifier,
            listOfRestaurants = restaurants,
            navController = navController
        )

        if (isLoading) {
            LoadingOverlay()
        }

        if (isError) {
            ErrorOverlay((apiState as ApiState.Error).message)
        }
    }
}

@Composable
fun HomeContent(
    modifier: Modifier,
    listOfRestaurants: List<Restaurant>,
    navController: NavController
) {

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
        SearchCard(Icons.Filled.Notifications, "Filter", Icons.Filled.ArrowDropDown),
        SearchCard(filterName = "Under 30 Mins"),
        SearchCard(filterName = "Near to you"),
        SearchCard(filterName = "Great offers"),
        SearchCard(filterName = "Under $5"),
        SearchCard(filterName = "Pure veg"),
        SearchCard(filterName = "Rating 4.0+"),
        SearchCard(filterName = "Previously ordered")
    )
    val context = LocalContext.current
    val listState = rememberLazyListState()

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Colors.background),
            state = listState
        ) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                        .background(Colors.theme)
                )
            }
            item {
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

            item {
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

            item { Text(
                modifier = Modifier.padding(start = 10.dp, top = 15.dp),
                text = "RECOMMENDED FOR YOU", color = Colors.theme,
                fontSize = 16.sp
            ) }


            items(items = listOfRestaurants, key = { it.id }) { restaurant ->
                RestaurantCard(
                    id = restaurant.id,
                    listOfMenu = restaurant.menu,
                    restaurantName = restaurant.name,
                    rating = restaurant.rating,
                    offer = restaurant.offer,
                    deliveryTime = restaurant.deliveryTime,
                    distance = restaurant.distance,
                    navController = navController
                )
            }
        }


        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {

                Column(
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier
                        .padding(start = 6.dp)
                        .fillMaxWidth(0.4f)

                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = null,
                            tint = Color(0xFFE63946),
                            modifier = Modifier.size(20.dp)
                        )

                        Text(
                            text = "Ab New Luxur...",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = Color(0xFF1A1A1A),
                            modifier = Modifier.padding(start = 4.dp)
                        )

                        Icon(
                            imageVector = Icons.Default.KeyboardArrowDown,
                            contentDescription = null,
                            tint = Color.Black
                        )
                    }

                    Text(
                        text = "Grewal Housing Society, S...",
                        fontSize = 14.sp,
                        color = Color(0xFFFFFFFF)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    GoldBadge()

                    Spacer(Modifier.width(5.dp))

                    CircleIcon(Icons.Default.AddCircle)
                    Spacer(Modifier.width(5.dp))
                    CircleText("Y", navController = navController) // profile
                }
            }

            Spacer(Modifier.height(14.dp))


            Spacer(Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(0.7f)
                ){
                    SearchBarField()
                }

//                ToggleIconButton(icon = Icons.Default.Add, label = "OFF")
                ToggleIconButton(icon = Icons.Default.FavoriteBorder, label = "OFF")
            }
        }

    }
}


@Composable
@Preview
fun SearchHeaderUIPreview() {
}

@Composable
fun GoldBadge() {
    Box(
        modifier = Modifier
            .background(
                color = Color(0xFFFFF1C4),
                shape = RoundedCornerShape(20.dp)
            )
            .padding(horizontal = 6.dp, vertical = 6.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("GOLD", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color(0xFF805400))
            Spacer(Modifier.width(4.dp))
            Text("₹1", color = Color(0xFF805400))
        }
    }
}

@Composable
fun CircleIcon(icon: ImageVector) {
    Box(
        modifier = Modifier
            .size(36.dp)
            .background(Color(0xFFF5F5F5), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color.Black
        )
    }
}

@Composable
fun CircleText(letter: String, navController: NavController) {
    Box(
        modifier = Modifier
            .size(36.dp)
            .background(Color(0xFFD0E3FF), CircleShape)
            .clickable { navController.navigate(Routes.AboutScreen.route) },
        contentAlignment = Alignment.Center
    ) {
        Text(letter, fontWeight = FontWeight.Bold, color = Color(0xFF1A73E8))
    }
}

@Composable
fun SearchBarField() {
    var item by rememberSaveable() { mutableStateOf("") }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(8.dp))
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            imageVector = Icons.Default.Search,
            contentDescription = null,
            tint = Color(0xFFE63946)
        )

        TextField(
            value = item,
            onValueChange = { item = it },
            textStyle = TextStyle(fontSize = 16.sp),

            modifier = Modifier
                .padding(start = 10.dp)
                .height(50.dp)
                .weight(1f),

            singleLine = true,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                cursorColor = Color(0xFF223DD6)
            )
        )


        Divider(
            modifier = Modifier
                .height(20.dp)
                .width(1.dp)
                .background(Color(0xFFDDDDDD))
        )

        Spacer(Modifier.width(10.dp))

        Icon(
            imageVector = Icons.Default.Call,
            contentDescription = null,
            tint = Color(0xFFE63946)
        )
    }
}

@Composable
fun ToggleIconButton(icon: ImageVector, label: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(50.dp)
                .background(Color(0xFFEDEEEE), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = Color(0xFF009176))
        }

        Spacer(Modifier.height(4.dp))

        Text(
            text = label,
            fontSize = 12.sp,
            color = Color.White
        )
    }
}


@OptIn(ExperimentalPagerApi::class)
@Composable
fun RestaurantCard(
    id : String,
    listOfMenu: List<Menu>,
    restaurantName: String,
    rating: Double,
    offer: String,
    deliveryTime: String,
    distance: Int,
    navController: NavController
) {

    val imageList = listOfMenu.map { it.image }
    val foodList = listOfMenu.map { it.foodName }

    val pagerState: PagerState = rememberPagerState()

    val gson = Gson()
    val listOfMenuJson = Uri.encode(gson.toJson(listOfMenu))


    Surface(
        modifier = Modifier
            .padding(12.dp)
            .fillMaxWidth()
            .clickable { navController.navigate("${Routes.DetailScreen.route}/${id}") },
        shape = RoundedCornerShape(20.dp),
        tonalElevation = 6.dp,
        shadowElevation = 10.dp
    ) {

        Column {

            Box(modifier = Modifier.height(220.dp)) {

                HorizontalPager(
                    count = imageList.size,
                    state = pagerState,
                    modifier = Modifier.fillMaxSize()
                ) { page ->

                    AsyncImage(
                        model = painterResource(imageList[page]),
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }

                Box(
                    modifier = Modifier
                        .padding(12.dp)
                        .background(
                            color = Color.Black.copy(alpha = 0.55f),
                            shape = RoundedCornerShape(8.dp)
                        )
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                        .align(Alignment.TopStart)
                ) {
                    Text(
                        text = "${foodList[pagerState.currentPage]} • ${listOfMenu[pagerState.currentPage].price}",
                        color = Color.White,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                IconButton(
                    modifier = Modifier
                        .padding(10.dp)
                        .size(36.dp)
                        .background(
                            Color.Black.copy(alpha = 0.35f),
                            shape = CircleShape
                        )
                        .align(Alignment.TopEnd),
                    onClick = { }
                ) {
                    Icon(
                        imageVector = Icons.Default.Build,
                        contentDescription = "",
                        tint = Color.White
                    )
                }

                Row(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 10.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    repeat(imageList.size) { index ->
                        val active = pagerState.currentPage == index
                        Box(
                            modifier = Modifier
                                .padding(3.dp)
                                .size(if (active) 9.dp else 8.dp)
                                .background(
                                    if (active) Color.White else Color.White.copy(alpha = 0.4f),
                                    shape = CircleShape
                                )
                        )
                    }
                }
            }

            Column(modifier = Modifier.padding(16.dp)) {

                Text(
                    text = restaurantName,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Spacer(Modifier.height(8.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {

                    Icon(Icons.Default.Settings, contentDescription = "", tint = Color.Gray, modifier = Modifier.size(16.dp))
                    Text(" $deliveryTime  ·  $distance km", color = Color.Gray, fontSize = 14.sp)
                }

                Spacer(Modifier.height(10.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {

                    Surface(
                        color = Color(0xFF0ABB55),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = "",
                                tint = Color.White,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(" $rating", color = Color.White, fontSize = 13.sp)
                        }
                    }

                    Spacer(Modifier.width(6.dp))
                    Text("By 45K+", color = Color.Gray, fontSize = 14.sp)
                }

                Spacer(Modifier.height(12.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.AttachMoney,
                        contentDescription = "",
                        tint = Color(0xFF2266FF),
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = offer,
                        fontSize = 15.sp,
                        color = Color(0xFF2266FF),
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}
