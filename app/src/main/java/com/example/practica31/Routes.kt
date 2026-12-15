package com.example.practica31


sealed class Routes(val route: String) {
    object ScreenA : Routes("screen_a")
    object ScreenB : Routes("screen_b/{name}")
}