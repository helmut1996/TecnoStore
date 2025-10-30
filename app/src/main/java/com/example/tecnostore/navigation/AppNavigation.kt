package com.example.tecnostore.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tecnostore.ui.theme.home.HomeScreen
import com.example.tecnostore.ui.theme.login.AuthScreen
import com.example.tecnostore.ui.theme.login.LoginScreen
import com.example.tecnostore.ui.theme.login.SignupScreen
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

@Composable
fun AppNavigation(modifier: Modifier = Modifier){
    val navController =  rememberNavController()
    val isLoggedIn = Firebase.auth.currentUser!=null
    val firtsPage = if(isLoggedIn) "home" else "auth"

    NavHost(navController = navController, startDestination = firtsPage) {
        composable("auth") {
            AuthScreen(modifier,navController)
        }

        composable("login") {
            LoginScreen(modifier,navController)
        }
        composable("signup") {
            SignupScreen(modifier,navController)
        }

        composable("home") {
            HomeScreen(modifier,navController)
        }
    }
}