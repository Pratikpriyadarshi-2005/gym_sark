package com.example.gymsark

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(val route: String, val icon: ImageVector, val title: String) {
    object Home : BottomNavItem("home", Icons.Default.Home, "Home")
    object WorkoutPlan : BottomNavItem("workout_plan", Icons.Default.List, "Workout")
    object DietPlan : BottomNavItem("diet_plan", Icons.Default.Restaurant, "Diet")
    object Shop : BottomNavItem("shop", Icons.Default.ShoppingCart, "Shop")
}
