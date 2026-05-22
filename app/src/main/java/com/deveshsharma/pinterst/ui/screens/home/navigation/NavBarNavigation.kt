package com.deveshsharma.pinterst.ui.screens.home.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.deveshsharma.pinterst.ui.screens.home.ActivityScreen
import com.deveshsharma.pinterst.ui.screens.home.CreateScreen
import com.deveshsharma.pinterst.ui.screens.home.ExploreScreen
import com.deveshsharma.pinterst.ui.screens.home.HomeScreen
import com.deveshsharma.pinterst.ui.screens.home.SavedScreen
import com.deveshsharma.pinterst.ui.screens.home.navigation.routes.MyNavRoutes


@Composable
fun NavBarNavigation(){
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = MyNavRoutes.Home){

        composable<MyNavRoutes.Home> {
            HomeScreen(navController)
        }

        composable<MyNavRoutes.Create> {
            CreateScreen(navController)
        }

        composable<MyNavRoutes.Explore> {
            ExploreScreen(navController)
        }

        composable<MyNavRoutes.Saved> {
            SavedScreen(navController)
        }

        composable<MyNavRoutes.Activity> {
            ActivityScreen(navController)
        }


    }
}