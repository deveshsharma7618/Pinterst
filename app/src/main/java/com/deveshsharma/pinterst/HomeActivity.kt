package com.deveshsharma.pinterst

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.deveshsharma.pinterst.ui.screens.home.HomeScreen
import com.deveshsharma.pinterst.ui.screens.home.navigation.NavBarNavigation
import com.deveshsharma.pinterst.ui.ui.theme.PinterstTheme

class HomeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PinterstTheme {
                NavBarNavigation()
            }
        }
    }
}
