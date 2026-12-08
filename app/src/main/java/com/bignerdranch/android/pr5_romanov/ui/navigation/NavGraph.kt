package com.bignerdranch.android.pr5_romanov.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import com.bignerdranch.android.pr5_romanov.ui.screens.DetailScreen
import com.bignerdranch.android.pr5_romanov.ui.screens.ListScreen



    @Composable
    fun AppNavHost(navController: NavHostController)
    {
        NavHost(navController = navController,startDestination = "list") {
            composable("list") {
                ListScreen(navController)
            }
            composable("detail/{id}") { backStackEntry ->
                val id = backStackEntry.arguments?.getString("id")?.toInt() ?: 0
                DetailScreen(id, navController)
            }
        }
    }
