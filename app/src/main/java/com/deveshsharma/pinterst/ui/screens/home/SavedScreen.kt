@file:Suppress("DEPRECATION")

package com.deveshsharma.pinterst.ui.screens.home

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.deveshsharma.pinterst.MainActivity
import com.deveshsharma.pinterst.ui.screens.home.navigation.MyNavBar
import com.deveshsharma.pinterst.ui.theme.AppBlack
import com.deveshsharma.pinterst.ui.theme.AppWhite
import com.deveshsharma.pinterst.ui.theme.LightDark
import com.deveshsharma.pinterst.ui.theme.TextLightGray
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

@Composable
fun SavedScreen(navController: NavHostController) {
    val context = LocalContext.current
    val user = remember { Firebase.auth.currentUser }
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    val tabs = listOf("Uploaded posts", "Saved posts")

    // Placeholder data for the posts
    val uploadedPosts = remember {
        listOf(
            "https://picsum.photos/seed/up1/400/600",
            "https://picsum.photos/seed/up2/400/300",
            "https://picsum.photos/seed/up3/400/500",
            "https://picsum.photos/seed/up4/400/700"
        )
    }

    val savedPosts = remember {
        listOf(
            "https://picsum.photos/seed/sv1/400/500",
            "https://picsum.photos/seed/sv2/400/700",
            "https://picsum.photos/seed/sv3/400/400",
            "https://picsum.photos/seed/sv4/400/600",
            "https://picsum.photos/seed/sv5/400/300"
        )
    }

    Scaffold(
        bottomBar = {
            MyNavBar(navController, "Saved")
        },
        containerColor = AppBlack
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(AppBlack)
        ) {

            // Staggered Grid Content
            val currentPosts = if (selectedTabIndex == 0) uploadedPosts else savedPosts
            
            LazyVerticalStaggeredGrid(
                columns = StaggeredGridCells.Fixed(2),
                contentPadding = PaddingValues(12.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalItemSpacing = 10.dp,
                modifier = Modifier.fillMaxSize()
            ) {
                // 3. Move the Profile Header & Tabs into a "FullLine" item
                item(span = StaggeredGridItemSpan.FullLine) {
                    ProfileHeaderSection(user, context, selectedTabIndex, tabs) { newIndex ->
                        selectedTabIndex = newIndex
                    }
                }

                // 4. The Grid Items
                items(currentPosts) { imageUrl ->
                    PostCard(imageUrl = imageUrl)
                }
            }
        }
    }
}

@Composable
fun PostCard(imageUrl: String) {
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

// 5. Create a separate function for the Header to keep code clean
@Composable
fun ProfileHeaderSection(
    user: com.google.firebase.auth.FirebaseUser?,
    context: android.content.Context,
    selectedTabIndex: Int,
    tabs: List<String>,
    onTabSelected: (Int) -> Unit
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        // Top Action Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { /* Settings */ }) {
                Icon(Icons.Default.Settings, contentDescription = "Settings", tint = AppWhite)
            }
            IconButton(onClick = {
                Firebase.auth.signOut()
                val intent = Intent(context, MainActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                context.startActivity(intent)
            }) {
                Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = "Logout", tint = AppWhite)
            }
        }

        // User Profile Info
        AsyncImage(
            model = user?.photoUrl ?: "https://api.dicebear.com/7.x/avataaars/png?seed=${user?.email}",
            contentDescription = "Profile Picture",
            modifier = Modifier.size(100.dp).clip(CircleShape).background(LightDark),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = user?.displayName ?: "User Name", color = AppWhite, fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Text(text = user?.email ?: "@username", color = TextLightGray, fontSize = 14.sp)

        Spacer(modifier = Modifier.height(20.dp))

        // Stats Row
        Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "128", color = AppWhite, fontWeight = FontWeight.Bold)
                Text(text = "followers", color = TextLightGray, fontSize = 13.sp)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "254", color = AppWhite, fontWeight = FontWeight.Bold)
                Text(text = "following", color = TextLightGray, fontSize = 13.sp)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Tabs
        TabRow(
            selectedTabIndex = selectedTabIndex,
            containerColor = AppBlack,
            contentColor = AppWhite,
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex]),
                    color = AppWhite
                )
            },
            divider = {}
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTabIndex == index,
                    onClick = { onTabSelected(index) },
                    text = { Text(text = title, fontSize = 15.sp) }
                )
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
    }
}
