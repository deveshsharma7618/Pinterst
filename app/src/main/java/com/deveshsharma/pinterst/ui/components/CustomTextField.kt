package com.deveshsharma.pinterst.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.deveshsharma.pinterst.ui.theme.AppWhite
import com.deveshsharma.pinterst.ui.theme.AppLightGray
import com.deveshsharma.pinterst.ui.theme.LightDark

@Composable
fun CustomTextField(value : String, onValueChange : (String) -> Unit, label : String, leadingIcon : ImageVector, trailingIcon : ImageVector? = null){
    TextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = {
            Text(text = label)
        },
        modifier = Modifier
            .background(LightDark)
            .fillMaxWidth(0.8f),
        singleLine = true,
        leadingIcon = {
            Icon(leadingIcon, contentDescription = "Email")
        },
        trailingIcon = {
            if(trailingIcon != null){
                Icon(trailingIcon, contentDescription = "Password")
            }
        },
        colors = TextFieldDefaults.colors(
            focusedContainerColor = LightDark,
            unfocusedContainerColor = LightDark,
            disabledContainerColor = AppWhite,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            focusedTextColor = AppWhite,
            unfocusedTextColor = AppLightGray,
            focusedTrailingIconColor = AppWhite,
            unfocusedTrailingIconColor = AppLightGray,
            focusedLeadingIconColor = AppWhite,
            unfocusedLeadingIconColor = AppLightGray
        ),
        maxLines = 1
    )
}