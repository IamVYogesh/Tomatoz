package com.example.tomato.view.screens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Circle
import androidx.compose.material.icons.filled.OpenInFull
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.tomato.R
import com.example.tomato.data.dataClasses.BeverageItem
import com.example.tomato.data.dataClasses.ExtraItem


@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview(showBackground = true)
fun ShowAddToCart() {
    val sheetState : SheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    AddToCart(
        onCancel = {  },
        sheetState = sheetState
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddToCart(onCancel : () -> Unit, sheetState : SheetState){

    val screenHeight = LocalConfiguration.current.screenHeightDp.dp

    ModalBottomSheet(
        onDismissRequest = onCancel,
        sheetState = sheetState,

    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.75f)   // 👈 75% of screen
        ) {

            BottomAppBar {
                AddItemBottomBar()
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)         // 👈 scrollable
            ) {
                item { FoodItemCard() }
                item { Spacer(Modifier.height(5.dp)) }
                item { ExtrasSection() }
                item { Spacer(Modifier.height(5.dp)) }
                item { BeverageOptionsSection() }
            }
        }
    }

}

@Composable
@Preview(showBackground = true)
fun ShowFoodItemCard() {
    FoodItemCard()
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun FoodItemCard(
    modifier: Modifier = Modifier
) {

    Card(
        shape = RoundedCornerShape(20.dp),
        modifier = modifier
            .padding(12.dp)
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {

        Column {

            Box {
                AsyncImage(
                    model = painterResource(R.drawable.tomato),
                    contentDescription = null,
                )

                IconButton(
                    onClick = {},
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp)
                        .size(34.dp)
                        .background(Color.White.copy(alpha = 0.9f), CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Default.OpenInFull,
                        contentDescription = null,
                    )
                }

            }

            Spacer(Modifier.height(10.dp))

            Column(Modifier.padding(horizontal = 12.dp)) {

                Text(
                    text = "Bombay Masala Special Sandwich",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2
                )

                Spacer(Modifier.height(4.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {

                    Icon(
                        imageVector = Icons.Default.Circle,
                        contentDescription = null,
                        tint = Color(0xFF00B46F),
                        modifier = Modifier.size(12.dp)
                    )

                    Spacer(Modifier.width(6.dp))

                    Text(
                        text = "Highly reordered",
                        fontSize = 14.sp,
                        color = Color(0xFF00B46F),
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Spacer(Modifier.height(6.dp))

                Text(
                    text = "A masala potato stuffing sandwich with onion, capsicum & mayo",
                    fontSize = 14.sp,
                    color = Color.Gray,
                    maxLines = 2
                )

                Spacer(Modifier.height(10.dp))
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.End
            ) {

                IconButton(onClick = {}) {
                    Icon(Icons.Default.BookmarkBorder, contentDescription = null)
                }

                IconButton(onClick = {}) {
                    Icon(Icons.Default.Share, contentDescription = null)
                }
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
fun ShowExtrasSection() {
    ExtrasSection()
}


@Composable
fun ExtrasSection(
    modifier: Modifier = Modifier
) {
    val extras = listOf(
        ExtraItem("Green Chutney", 29, isMostOrdered = true),
        ExtraItem("Cheese Dip", 29),
        ExtraItem("Red Chutney", 29),
        ExtraItem("Mayo Dip", 29)
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(12.dp)
            .background(Color(0xFFF5F5FF), shape = RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {

        Text(
            text = "Extras",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Select up to 4 options",
            fontSize = 14.sp,
            color = Color.Gray,
            modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
        )

        extras.forEachIndexed { index, item ->
            ExtraRow(
                extraItem = item,
                showDivider = index != extras.lastIndex
            )
        }
    }
}


@Composable
fun ExtraRow(
    extraItem: ExtraItem,
    showDivider: Boolean
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                if (extraItem.isMostOrdered)
                    Color(0xFFFFF1EC)   // Light peach background
                else Color.Transparent
            )
            .padding(vertical = 10.dp)
    ) {

        if (extraItem.isMostOrdered) {
            Box(
                modifier = Modifier
                    .padding(bottom = 4.dp)
                    .background(Color(0xFFE84C4C), RoundedCornerShape(6.dp))
            ) {
                Text(
                    "Most Ordered",
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                    fontSize = 12.sp,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Circle,
                    contentDescription = null,
                    tint = Color(0xFF00B46F),
                    modifier = Modifier.size(18.dp)
                )

                Spacer(Modifier.width(10.dp))

                Text(
                    text = extraItem.name,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "₹${extraItem.price}",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(Modifier.width(12.dp))

                Box(
                    modifier = Modifier
                        .size(22.dp)
                        .border(
                            width = 2.dp,
                            color = Color(0xFFE84C4C),
                            shape = RoundedCornerShape(4.dp)
                        )
                )
            }
        }
    }

    if (showDivider) {
        Divider(
            thickness = 1.dp,
            color = Color(0xFFE7E7E7),
            modifier = Modifier.padding(horizontal = 4.dp)
        )
    }
}

@Composable
@Preview(showBackground = true)
fun ShowBeverageOptionsSection() {
    BeverageOptionsSection()
}

@Composable
fun BeverageOptionsSection(
    modifier: Modifier = Modifier
) {
    var selected by remember { mutableStateOf(setOf<String>()) }

    val beverages = listOf(
        BeverageItem("Cold Coffee", 119, R.drawable.cakes4, isMostOrdered = true),
        BeverageItem("Thick Cold Coffee with Crush", 149, R.drawable.cakes4),
        BeverageItem("Thick Cold Coffee", 139, R.drawable.cakes4),
        BeverageItem("KitKat Chocolate Shake", 179, R.drawable.cakes4)
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(12.dp)
            .background(Color.White, RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Choose Your Beverages",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Clear",
                color = Color(0xFFE84C4C),
                fontSize = 14.sp,
                modifier = Modifier.clickable { selected = emptySet() }
            )
        }

        Spacer(Modifier.height(12.dp))

        beverages.forEachIndexed { index, item ->
            BeverageRow(
                item = item,
                isSelected = selected.contains(item.name),
                showDivider = index != beverages.lastIndex,
                onToggle = {
                    selected = if (selected.contains(item.name))
                        selected - item.name
                    else selected + item.name
                }
            )
        }

        Spacer(Modifier.height(6.dp))

        Text(
            text = "+10 more \u25BC",
            color = Color(0xFFE84C4C),
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
            modifier = Modifier.padding(start = 6.dp)
        )
    }
}




@Composable
fun BeverageRow(
    item: BeverageItem,
    isSelected: Boolean,
    showDivider: Boolean,
    onToggle: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                if (item.isMostOrdered) Color(0xFFFFF1EC)
                else Color.Transparent
            )
            .padding(vertical = 10.dp)
    ) {

        if (item.isMostOrdered) {
            Box(
                modifier = Modifier
                    .padding(bottom = 4.dp)
                    .background(Color(0xFFE84C4C), RoundedCornerShape(6.dp))
            ) {
                Text(
                    "Most Ordered",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                )
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Row(verticalAlignment = Alignment.CenterVertically) {

                AsyncImage(
                    model = painterResource(id = item.imageRes),
                    contentDescription = null,
                    modifier = Modifier
                        .size(50.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Crop
                )

                Spacer(Modifier.width(10.dp))

                Text(
                    text = item.name,
                    fontSize = 16.sp,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                )
            }

            Row(verticalAlignment = Alignment.CenterVertically) {

                Text(
                    text = "₹${item.price}",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp
                )

                Spacer(Modifier.width(10.dp))

                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .border(
                            2.dp,
                            Color(0xFFE84C4C),
                            RoundedCornerShape(6.dp)
                        )
                        .background(
                            if (isSelected) Color(0xFFE84C4C) else Color.Transparent,
                            RoundedCornerShape(6.dp)
                        )
                        .clickable { onToggle() },
                    contentAlignment = Alignment.Center
                ) {
                    if (isSelected) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }

    if (showDivider) {
        Divider(
            color = Color(0xFFE7E7E7),
            thickness = 1.dp,
            modifier = Modifier.padding(horizontal = 6.dp)
        )
    }
}

@Composable
fun AddItemBottomBar(
    price: Int = 199,
    modifier: Modifier = Modifier
) {
    var count by remember { mutableStateOf(1) }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {

        Row(
            modifier = Modifier
                .border(
                    width = 1.5.dp,
                    color = Color(0xFFFF4D61),  // Pink border
                    shape = RoundedCornerShape(12.dp)
                )
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Minus Button
            Text(
                text = "−",
                fontSize = 22.sp,
                color = Color(0xFFE84C4C),
                modifier = Modifier
                    .clickable { if (count > 1) count-- }
                    .padding(horizontal = 8.dp)
            )

            Text(
                text = "$count",
                fontSize = 18.sp,
                modifier = Modifier.padding(horizontal = 12.dp)
            )

            Text(
                text = "+",
                fontSize = 22.sp,
                color = Color(0xFFE84C4C),
                modifier = Modifier
                    .clickable { count++ }
                    .padding(horizontal = 8.dp)
            )
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .padding(start = 12.dp)
                .background(
                    color = Color(0xFFFF4D61),
                    shape = RoundedCornerShape(12.dp)
                )
                .clickable { }
                .padding(vertical = 14.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Add item ₹$price",
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}


