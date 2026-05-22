package com.deveshsharma.pinterst.ui.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.deveshsharma.pinterst.R
import com.deveshsharma.pinterst.ui.screens.home.navigation.MyNavBar
import com.deveshsharma.pinterst.ui.theme.AppBlack
import com.deveshsharma.pinterst.ui.theme.AppWhite

// 1. Data model for the updates
data class Recommendation(
    val id: Int,
    val title: String,
    val message: String,
    val time: String,
    val iconRes: Int,
    val isUnread: Boolean = false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActivityScreen(navController: NavHostController) {
    // Mock data for recommendations
    val updates = listOf(
        Recommendation(1, "Pinora Team", "Welcome to the community! Start exploring ideas.", "2h", R.drawable.brand_logo, true),
        Recommendation(2, "Trending", "Nature photography is popular today. Take a look!", "5h", R.drawable.pinterst_image),
        Recommendation(3, "System", "Your post 'Kyoto Nights' reached 100 views!", "1d", R.drawable.brand_logo),
        Recommendation(4, "Discovery", "Based on your likes: 'Minimalist Architecture' pins.", "2d", R.drawable.brand_logo),
        Recommendation(5, "Safety", "Someone logged into your account from a new device.", "3d", R.drawable.pinterst_image)
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Updates", fontWeight = FontWeight.Bold, fontSize = 20.sp) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = AppBlack,
                    scrolledContainerColor = Color.Unspecified,
                    navigationIconContentColor = Color.Unspecified,
                    titleContentColor = AppWhite,
                    actionIconContentColor = Color.Unspecified
                )
            )
        },
        bottomBar = {
            MyNavBar(navController, "Activity")
        },
        containerColor = AppBlack
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(AppBlack)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(updates) { item ->
                    ActivityItem(item)
                }
            }
        }
    }
}

@Composable
fun ActivityItem(update: Recommendation) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* Handle click */ }
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Logo / Icon Section
        Box(
            modifier = Modifier
                .size(50.dp)
                .clip(CircleShape)
                .background(Color.DarkGray.copy(alpha = 0.3f)),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = update.iconRes),
                contentDescription = null,
                modifier = Modifier.size(30.dp),
                contentScale = ContentScale.Fit
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        // Message Content Section
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = buildAnnotatedString {
                    withStyle(style = SpanStyle(fontWeight = FontWeight.Bold, color = AppWhite)) {
                        append(update.title + " ")
                    }
                    withStyle(style = SpanStyle(color = Color.LightGray)) {
                        append(update.message)
                    }
                },
                fontSize = 14.sp,
                lineHeight = 18.sp
            )

            Text(
                text = update.time,
                color = Color.Gray,
                fontSize = 12.sp,
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        // Unread Indicator (Small pink dot)
        if (update.isUnread) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFFF007A)) // Matching Pinora Pink
            )
        }
    }
}