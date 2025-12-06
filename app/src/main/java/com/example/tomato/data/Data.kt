package com.example.tomato.data

import androidx.compose.ui.graphics.vector.ImageVector

data class User(
    val nickName: String = "",
    val email: String = "",
    val password: String = ""
)

data class SampleFoodItems(
    val foodImage : Int,
    val foodName : String,
)

data class SearchCard(
    val filterIcon : ImageVector? = null,
    val filterName : String,
    val dropDownIcon : ImageVector? = null
)

data class RecommendedFoodItems(
    val foodImage : Int,
    val offer : String,
    val rating : Double,
    val restaurantName : String,
    val deliveryTime : String
)

