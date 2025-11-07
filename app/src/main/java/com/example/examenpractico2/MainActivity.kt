     package com.example.examenpractico2


     import android.os.Bundle
     import androidx.activity.ComponentActivity
     import androidx.activity.compose.setContent
     import androidx.activity.enableEdgeToEdge
     import androidx.compose.foundation.isSystemInDarkTheme
     import androidx.compose.runtime.Composable
     import androidx.compose.runtime.collectAsState
     import androidx.compose.runtime.getValue
     import androidx.lifecycle.viewmodel.compose.viewModel
     import androidx.navigation.compose.NavHost
     import androidx.navigation.compose.composable
     import androidx.navigation.compose.rememberNavController
     import com.example.examenpractico2.ui.screens.DashboardScreen
     import com.example.examenpractico2.ui.screens.ThemeSettingsScreen
     import com.example.examenpractico2.ui.screens.UserProfileScreen
     import com.example.examenpractico2.ui.theme.EXAMENPRACTICO2Theme
     import com.example.examenpractico2.ui.viewmodel.ThemeViewModel

     class MainActivity : ComponentActivity() {
         override fun onCreate(savedInstanceState: Bundle?) {
             super.onCreate(savedInstanceState)
             enableEdgeToEdge()
             setContent {
                 val themeViewModel: ThemeViewModel = viewModel()
                 val isDarkMode by themeViewModel.isDarkMode.collectAsState()

                 EXAMENPRACTICO2Theme(darkTheme = isDarkMode) {
                     AppNavigation()
                 }
             }
         }
     }

     @Composable
     fun AppNavigation() {
         val navController = rememberNavController()

         NavHost(navController = navController, startDestination = "dashboard") {
             composable("dashboard") {
                 DashboardScreen(navController)
             }
             composable("theme_settings") {
                 ThemeSettingsScreen(navController)
             }
             composable("user_profile") {
                 UserProfileScreen()
             }
         }
     }
