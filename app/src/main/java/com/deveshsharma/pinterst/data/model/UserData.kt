package com.deveshsharma.pinterst.data.model

data class UserData(
    val userId: String,
    val userName: String?,
    val email: String?,
    val profilePic: String? = ""
)