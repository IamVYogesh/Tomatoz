package com.example.tomato.data.dataClasses

import android.os.Parcelable
import androidx.compose.ui.graphics.vector.ImageVector
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize



data class SampleFoodItems(
    val foodImage : Int,
    val foodName : String,
)

data class SearchCard(
    val filterIcon : ImageVector? = null,
    val filterName : String,
    val dropDownIcon : ImageVector? = null
)



data class Restaurant(
    val id : String,
    val name : String,
    val rating : Double,
    val offer : String,
    val deliveryTime : String,
    val distance : Int,
    val menu : List<Menu>,
)

data class Menu(
    @SerializedName("name")
    val foodName : String,
    val price : Int,
    val description : String? = null,
    val image : Int
)

data class RecommendedFoodItems(
    val foodImage : Int,
    val offer : String,
    val rating : Double,
    val restaurantName : String,
    val deliveryTime : String
)
