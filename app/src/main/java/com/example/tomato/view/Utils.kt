package com.example.tomato.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Composable
@Preview(showSystemUi = true)
fun ShowUtils(){
    SearchCards(Icons.Filled.Notifications, "Search", Icons.Filled.ArrowDropDown)
}


@Composable
fun SampleFoodCard(id : Int, foodName : String){

    Column(
        modifier = Modifier
            .width(100.dp)
            .height(100.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(Colors.theme),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,

        ){
        Image(
            painter = painterResource(id = id),
            contentDescription = "Food Image",
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.8f),
            contentScale = ContentScale.Crop
        )
        Text(text = foodName, color = Color.White, modifier = Modifier.scale(1.2f)
        )
    }
}

@Composable
fun SearchCards(
    filterIcon : ImageVector?,
    filterName : String,
    dropDownIcon : ImageVector?
){

    Card(
        modifier = Modifier
            .height(30.dp)
            .wrapContentWidth()
            .padding(horizontal = 8.dp),
        shape = RoundedCornerShape(6.dp),
        colors = CardDefaults.cardColors(
            containerColor = Colors.theme
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 10.dp)
                .fillMaxHeight(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            if (filterIcon != null) {
                Icon(
                    imageVector = filterIcon,
                    contentDescription = "Filter Icon",
                    tint = Color.White
                )
            }

            Text(
                text = filterName,
                color = Color.White,
//                modifier = Modifier.weight(1f) // pushes dropdown icon to end
            )

            if (dropDownIcon != null) {
                Icon(
                    imageVector =  dropDownIcon,
                    contentDescription = "Dropdown Icon",
                    tint = Color.White
                )
            }
        }
    }
}

@Composable
fun RecommendedFoodItem(
    foodImage: Int,
    offer: String,
    rating: Double,
    restaurantName: String,
    deliveryTime: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
            .clip(RoundedCornerShape(12.dp)),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column {
            Image(
                painter = painterResource(id = foodImage),
                contentDescription = "Recommended Food Image",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp),
                contentScale = ContentScale.Crop
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(5.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = restaurantName)
                Text(text = rating.toString())
            }
            Text(text = offer, modifier = Modifier.padding(start = 5.dp))
            Text(text = deliveryTime, modifier = Modifier.padding(start = 5.dp))
        }
    }
}
