package com.example.recipeapp512

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.recipeapp512.ui.RecipeApp512Theme
import com.example.recipeapp512.ui.screens.HomeScreenRoute
import com.example.recipeapp512.ui.screens.LogInScreenRoute
import com.example.recipeapp512.ui.screens.RegisteScreenRoute
import com.example.recipeapp512.ui.screens.auth.LogInScreen
import com.example.recipeapp512.ui.screens.auth.RegisterScreen
import com.example.recipeapp512.ui.screens.homeScreen.HomeScreen

@Composable
@Preview
fun App() {
    RecipeApp512Theme {
        val nav = rememberNavController()
        NavHost(
            navController = nav,
            startDestination = HomeScreenRoute
        ) {
            composable<RegisteScreenRoute> {
                RegisterScreen(nav)
            }

            composable<LogInScreenRoute> {
                LogInScreen(nav)
            }

            composable<HomeScreenRoute> {
                HomeScreen(nav)
            }
        }
    }
}