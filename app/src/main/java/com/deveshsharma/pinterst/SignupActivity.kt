package com.deveshsharma.pinterst

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.deveshsharma.pinterst.ui.screens.auth.SignUpScreen
import com.deveshsharma.pinterst.ui.ui.theme.PinterstTheme

class SignupActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PinterstTheme {
                SignUpScreen()
            }
        }
    }
}

