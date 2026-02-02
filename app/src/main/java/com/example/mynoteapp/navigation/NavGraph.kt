package com.example.mynoteapp.navigation


import NotesViewModel
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.mynoteapp.ui.screens.Add_Edit_Screen
import com.example.mynoteapp.ui.screens.HomeScreen
import com.example.mynoteapp.ui.screens.SplashScreen


@Composable
fun NavGraph(navController: NavHostController,viewModel: NotesViewModel) {
    NavHost(navController, startDestination = "Splash")
    {
        composable ("splash" )
        {
            SplashScreen(navController)
        }
        composable("home"){
            HomeScreen(viewModel,navController)
        }
        composable("addedit/{id}",
            arguments = listOf(navArgument("id"){
                type= NavType.IntType
            }))
        {
            val id=it.arguments?.getInt("id")?:-1
            Add_Edit_Screen(id,viewModel,navController)
        }

    }
}
