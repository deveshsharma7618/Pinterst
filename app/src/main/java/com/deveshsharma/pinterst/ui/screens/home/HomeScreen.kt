package com.deveshsharma.pinterst.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.deveshsharma.pinterst.ui.components.MyTopBar
import com.deveshsharma.pinterst.ui.components.PostFragment
import com.deveshsharma.pinterst.ui.screens.home.navigation.MyNavBar
import com.deveshsharma.pinterst.ui.theme.AppBlack
import com.deveshsharma.pinterst.ui.theme.AppWhite

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavHostController) {

    Scaffold(
        bottomBar = {
            MyNavBar(navController, "Home")
        },
        topBar = {
            MyTopBar()
        }
    ) { innerPadding ->

        CompositionLocalProvider(
            LocalContentColor provides AppWhite
        ){
            Column(
                modifier = Modifier
                    .background(AppBlack)
                    .fillMaxSize()
                    .padding(innerPadding),
                ) {

                Spacer(
                    modifier = Modifier.height(5.dp)
                )
                Spacer(
                    modifier = Modifier.height(10.dp)
                )

                PostFragment()


            }
        }
    }
}

