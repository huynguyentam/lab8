package com.example.authen


sealed class Screen(val rout: String) {
    object Signin : Screen("signin_screen")
    object Signup : Screen("signup_screen")
    object Home : Screen("home_screen")
}
