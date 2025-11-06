package com.example.cuartitosapp.Details.navManager

import androidx.compose.runtime.Composable

import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.cuartitosapp.details.view.DetalisView
import com.example.cuartitosapp.Details.view.Homeview
import com.example.cuartitosapp.Details.view.ListaEstudiantes



@Composable
fun Navmanager(){
    val students = ListaEstudiantes()
    val navController = rememberNavController()


    NavHost(
        navController,
        startDestination = "Home"
    ){
        composable ("Home"){
            Homeview(navController)
        }
        composable ("Detalis/{id}", arguments =  listOf(

            navArgument(name= "id"){
                type = NavType.IntType
            }
        )) { it ->
            val id = it.arguments?.getInt("id")?:0
            DetalisView(navController,id, students)
        }


    }
}