package com.deveshsharma.pinterst.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.deveshsharma.pinterst.ui.theme.AppWhite
import com.deveshsharma.pinterst.ui.theme.LightDark

@Composable
fun OAuthButton(label : String, onClick : () -> Unit){
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = LightDark,
            contentColor = AppWhite
        ),
        modifier = Modifier.fillMaxWidth(0.8f)
    ){
        Text(label)
    }
}