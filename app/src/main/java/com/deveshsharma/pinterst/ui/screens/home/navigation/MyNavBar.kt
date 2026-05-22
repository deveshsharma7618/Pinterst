package com.deveshsharma.pinterst.ui.screens.home.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AddBox
import androidx.compose.material.icons.outlined.Bookmark
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import com.deveshsharma.pinterst.ui.screens.home.navigation.routes.MyNavRoutes
import com.deveshsharma.pinterst.ui.theme.AppBlack
import com.deveshsharma.pinterst.ui.theme.AppGray
import com.deveshsharma.pinterst.ui.theme.BrandPink

@Composable
fun MyNavBar(navController: NavHostController, key : String) {
    val navItems = listOf(
        NavItem("Home", Icons.Outlined.Home, MyNavRoutes.Home),
        NavItem("Explore", Icons.Outlined.Search, MyNavRoutes.Explore),
        NavItem("Create", Icons.Outlined.AddBox, MyNavRoutes.Create),
        NavItem("Activity", Icons.Outlined.Favorite, MyNavRoutes.Activity),
        NavItem("Saved", Icons.Outlined.Bookmark, MyNavRoutes.Saved),
    )

    NavigationBar(
        containerColor = AppBlack
    ) {
        navItems.forEach { item ->
            NavigationBarItem(
                selected = item.title == key,
                onClick = {
                    navController.navigate(item.route){
                        popUpTo(navController.graph.startDestinationId){
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = {
                    Icon(imageVector = item.icon, contentDescription = item.title)
                },
                label = {
                    Text(text = item.title)
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = BrandPink,
                    selectedTextColor = BrandPink,
                    indicatorColor = AppBlack,
                    unselectedIconColor = AppGray,
                    unselectedTextColor = AppGray
                )
            )

        }
    }
}

data class NavItem(
    val title : String,
    val icon : ImageVector,
    val route : MyNavRoutes
)
