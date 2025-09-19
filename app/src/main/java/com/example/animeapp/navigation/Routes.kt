package com.example.animeapp.navigation

sealed class Routes(val route: String) {
    object Home : Routes("home")
    object Video: Routes("video")
}