package com.deveshsharma.pinterst.ui.screens.home.navigation.routes

import kotlinx.serialization.Serializable

@Serializable
sealed class MyNavRoutes{
    @Serializable
    object Home : MyNavRoutes()

    @Serializable
    object Create : MyNavRoutes()

    @Serializable
    object Explore : MyNavRoutes()

    @Serializable
    object Saved : MyNavRoutes ()

    @Serializable
    object Activity : MyNavRoutes()
}
