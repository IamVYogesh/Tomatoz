package com.example.tomato.apiServices

import com.example.tomato.data.dataClasses.Restaurant
import retrofit2.http.GET


interface RestaurantService {

    @GET("b/693ce4df43b1c97be9eaab1e")
    suspend fun getRestaurants(): List<Restaurant>
}