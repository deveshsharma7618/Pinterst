package com.deveshsharma.pinterst

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.deveshsharma.pinterst.ui.screens.auth.SignInScreen
import com.deveshsharma.pinterst.ui.theme.PinterstTheme

class SigninActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PinterstTheme {
                SignInScreen()
            }
        }
    }
}
