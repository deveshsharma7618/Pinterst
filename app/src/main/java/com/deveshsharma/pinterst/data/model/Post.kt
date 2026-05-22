package com.deveshsharma.pinterst.data.model

data class Post(
    val imageUrl: String,
    val email: String?,
    val liked: Boolean = false,
    val userImage : String?
)