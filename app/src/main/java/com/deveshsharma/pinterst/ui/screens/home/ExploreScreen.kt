package com.deveshsharma.pinterst.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.deveshsharma.pinterst.ui.screens.home.navigation.MyNavBar
import com.deveshsharma.pinterst.ui.theme.AppBlack
import com.deveshsharma.pinterst.ui.theme.AppWhite
import com.deveshsharma.pinterst.ui.theme.LightDark
import com.deveshsharma.pinterst.ui.theme.TextLightGray

@Composable
fun ExploreScreen(navController: NavHostController) {
    var searchQuery by remember { mutableStateOf("") }
    val categories = remember {
        listOf("All", "Photography", "Design", "Nature", "Architecture", "Travel", "Art", "Tech", "Food", "Fashion")
    }
    var selectedCategory by remember { mutableStateOf("All") }

    // Sample images for the explore feed
    val exploreItems = remember {
        listOf(
            "https://picsum.photos/seed/p1/400/600",
            "https://picsum.photos/seed/p2/400/300",
            "https://picsum.photos/seed/p3/400/500",
            "https://picsum.photos/seed/p4/400/700",
            "https://picsum.photos/seed/p5/400/400",
            "https://picsum.photos/seed/p6/400/600",
            "https://picsum.photos/seed/p7/400/300",
            "https://picsum.photos/seed/p8/400/500",
            "https://picsum.photos/seed/p9/400/700",
            "https://picsum.photos/seed/p10/400/400",
            "https://picsum.photos/seed/p11/400/600",
            "https://picsum.photos/seed/p12/400/300"
        )
    }

    Scaffold(
        bottomBar = {
            MyNavBar(navController, "Explore")
        },
        containerColor = AppBlack
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(AppBlack)
        ) {
            // Custom Search Bar Area
            Box(
                modifier = Modifier
                    .padding(horizontal = 16.dp, vertical = 12.dp)
                    .fillMaxWidth()
                    .height(52.dp)
                    .clip(RoundedCornerShape(26.dp))
                    .background(LightDark)
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        tint = TextLightGray,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    BasicTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        modifier = Modifier.fillMaxWidth(),
                        textStyle = LocalTextStyle.current.copy(color = AppWhite, fontSize = 16.sp),
                        cursorBrush = SolidColor(AppWhite),
                        decorationBox = { innerTextField ->
                            if (searchQuery.isEmpty()) {
                                Text(
                                    text = "Search for ideas",
                                    color = TextLightGray,
                                    fontSize = 16.sp
                                )
                            }
                            innerTextField()
                        }
                    )
                }
            }

            // Categories Row
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(bottom = 12.dp)
            ) {
                items(categories) { category ->
                    val isSelected = selectedCategory == category
                    Surface(
                        onClick = { selectedCategory = category },
                        shape = RoundedCornerShape(20.dp),
                        color = if (isSelected) AppWhite else LightDark,
                        contentColor = if (isSelected) AppBlack else AppWhite
                    ) {
                        Text(
                            text = category,
                            modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            // Staggered Grid Feed
            LazyVerticalStaggeredGrid(
                columns = StaggeredGridCells.Fixed(2),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalItemSpacing = 10.dp,
                modifier = Modifier.fillMaxSize()
            ) {
                items(exploreItems) { imageUrl ->
                    ExploreItem(imageUrl = imageUrl)
                }
            }
        }
    }
}

@Composable
fun ExploreItem(imageUrl: String) {
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = LightDark)
    ) {
        AsyncImage(
            model = imageUrl,
            contentDescription = null,
            contentScale = ContentScale.FillWidth,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
