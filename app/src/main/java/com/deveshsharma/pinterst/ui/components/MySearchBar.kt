package com.deveshsharma.pinterst.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FilterList
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.deveshsharma.pinterst.ui.theme.AppBlack
import com.deveshsharma.pinterst.ui.theme.AppLightGray
import com.deveshsharma.pinterst.ui.theme.AppWhite

@Composable
fun MySearchBar(){
    var searchText by rememberSaveable {
        mutableStateOf("")
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ){
        TextField(
            value = searchText,
            onValueChange = {
                searchText = it
            },
            placeholder = {
                Text(text = "Search")
            },
            modifier = Modifier
                .background(AppBlack)
                .fillMaxWidth(0.9f),
            singleLine = true,
            leadingIcon = {
                Icon(Icons.Outlined.Search, contentDescription = "Search")
            },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = AppBlack,
                unfocusedContainerColor = AppBlack,
                disabledContainerColor = AppBlack,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                focusedTextColor = AppWhite,
                unfocusedTextColor = AppLightGray,
                focusedLeadingIconColor = AppWhite,
                unfocusedLeadingIconColor = AppLightGray
            ),
            maxLines = 1,
            trailingIcon = {
                Icon(Icons.Outlined.FilterList, contentDescription = "Filter")
            },
            shape = RoundedCornerShape(10.dp),



            )
    }

}