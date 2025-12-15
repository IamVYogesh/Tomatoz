package com.example.tomato.data.repository

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Notifications
import com.example.tomato.R
import com.example.tomato.apiServices.RestaurantService
import com.example.tomato.data.dataClasses.Restaurant
import com.example.tomato.data.dataClasses.SampleFoodItems
import com.example.tomato.data.dataClasses.SearchCard
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch
import javax.inject.Inject


class HomePageRepository @Inject constructor(val restaurantService: RestaurantService) {

    fun getRestaurants(): Flow<List<Restaurant>> = flow {
        val response = restaurantService.getRestaurants()
        emit(response)
    }.flowOn(Dispatchers.IO)
}