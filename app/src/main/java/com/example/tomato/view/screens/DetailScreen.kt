import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowOutward
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Traffic
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.tomato.R
import com.example.tomato.data.dataClasses.Menu
import com.example.tomato.view.screens.AddToCart
import com.example.tomato.view.screens.LoadingOverlay
import com.example.tomato.viewModel.SharedRestaurantViewModel

//@Composable
//@Preview(showBackground = true)
//fun ShowDetailScreen(){
//    val navController = rememberNavController()
////    val menu = listOf(Menu("Chicken tikka biriyani", 399, null, R.drawable.biriyani))
//    DetailScreen(modifier = Modifier, navController, "restaurantId")
//}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(modifier: Modifier, navController: NavController, viewModel: SharedRestaurantViewModel ) {

    val restaurant by viewModel.selectedRestaurant.collectAsState()

    Scaffold(topBar = { SearchTopBar() }) { paddingValues ->

        restaurant?.let { selected ->

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                items(
                    items = selected.menu,
                    key = { it.foodName }
                ) { menu ->
                    MenuItemCard(
                        modifier = Modifier.padding(horizontal = 12.dp),
                        menu = menu,
                        navController = navController
                    )
                }
            }
        }
    }
}

@Composable
fun SearchTopBar(
    query: String = "\"thali\"",
    onBack: () -> Unit = {},
    onMenuClick: () -> Unit = {}
) {
    Surface(
        tonalElevation = 2.dp,
        shadowElevation = 2.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            // Back Button
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back"
                )
            }

            // Search Bar
            Surface(
                shape = RoundedCornerShape(50),
                color = Color(0xFFF3F3F3),
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 8.dp)
                    .height(40.dp)
            ) {
                Row(
                    modifier = Modifier
                        .padding(horizontal = 14.dp)
                        .fillMaxHeight(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search Icon",
                        tint = Color(0xFFCF0033)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "Search $query",
                        color = Color.Gray,
                        fontSize = 14.sp
                    )
                }
            }

            // Menu Button
            IconButton(onClick = onMenuClick) {
                Icon(
                    Icons.Default.MoreVert,
                    contentDescription = "Menu"
                )
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuItemCard(
    modifier: Modifier = Modifier,
    menu: Menu,
    navController: NavController
) {

    val sheetState = rememberModalBottomSheetState( true)
    var showBottomSheet by remember { mutableStateOf(false) }


    if(showBottomSheet){
        AddToCart(
            onCancel = { showBottomSheet = false },
            sheetState = sheetState
        )
    }

    Surface(
        shape = RoundedCornerShape(12.dp),
        tonalElevation = 2.dp,
        modifier = modifier
            .fillMaxWidth()
            .padding(12.dp)
    ) {

        Row(
            modifier = Modifier
                .padding(12.dp)
        ) {

            Column(
                modifier = Modifier
                    .weight(1f)
            ) {

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.Traffic,
                        contentDescription = null,
                        modifier = Modifier.size(14.dp),
                        tint = Color(0xFFB35438)
                    )
                    Spacer(Modifier.width(4.dp))
//                    Icon(
//                        painterResource(id = R.drawable.ic_chili),
//                        contentDescription = null,
//                        modifier = Modifier.size(14.dp),
//                        tint = Color.Red
//                    )
                }

                Spacer(Modifier.height(4.dp))

                Text(
                    menu.foodName,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A1A1A)
                )

                Spacer(Modifier.height(4.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        menu.price.toString(),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        "₹480",
                        fontSize = 14.sp,
                        color = Color.Gray,
                        textDecoration = TextDecoration.LineThrough
                    )
                }

                Spacer(Modifier.height(4.dp))

                Text(
                    "50% OFF",
                    color = Color(0xFF007AFF),
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )

                Spacer(Modifier.height(6.dp))

                // Description
                menu.description?.let {
                    Text(
                        it,
                        fontSize = 13.sp,
                        color = Color.Gray,
                        maxLines = 2
                    )
                }

                Spacer(Modifier.height(6.dp))

                Text(
                    "NOT ELIGIBLE FOR COUPONS",
                    fontSize = 12.sp,
                    color = Color.Gray
                )

                Spacer(Modifier.height(10.dp))

                // Bookmark + Share icons
                Row {
                    IconButton(onClick = {}) {
                        Icon(
                            Icons.Default.FavoriteBorder,
                            contentDescription = null,
                            tint = Color(0xFF5A5A5A)
                        )
                    }
                    IconButton(onClick = {}) {
                        Icon(
                            Icons.Default.ArrowOutward,
                            contentDescription = null,
                            tint = Color(0xFF5A5A5A)
                        )
                    }
                }
            }

            Spacer(Modifier.width(12.dp))

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Surface(
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .size(130.dp)
                ) {
                    Image(
                        painter = painterResource(id = menu.image),
                        contentDescription = null,
                        contentScale = ContentScale.Crop
                    )
                }

                Spacer(Modifier.height(10.dp))

                val sheetState = rememberModalBottomSheetState()


                Surface(
                    modifier = Modifier.clickable{
                        showBottomSheet = true
                    },
                    shape = RoundedCornerShape(10.dp),
                    color = Color(0xFFFFEFEF),
                    border = BorderStroke(1.dp, Color(0xFFFF6A6A))
                ) {
                    Row(
                        modifier = Modifier
                            .padding(horizontal = 18.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "ADD",
                            color = Color(0xFFDB3B3B),
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            "+",
                            color = Color(0xFFDB3B3B),
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(Modifier.height(6.dp))

                Text(
                    "customisable",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }
    }
}
