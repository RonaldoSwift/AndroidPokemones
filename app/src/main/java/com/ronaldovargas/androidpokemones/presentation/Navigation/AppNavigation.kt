package com.ronaldovargas.androidpokemones.presentation.Navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.ronaldovargas.androidpokemones.presentation.PokemonListScreen
import com.ronaldovargas.androidpokemones.presentation.detallePokemon.DetallePokemonScreen


@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "pokemon_list"
    ) {

        composable("pokemon_list") {
            PokemonListScreen(
                navController = navController
            )
        }

        composable(
            route = "pokemon_detail/{pokemonName}",
            arguments = listOf(
                navArgument("pokemonName") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val name = backStackEntry.arguments?.getString("pokemonName") ?: ""
            DetallePokemonScreen(pokemonName = name)
        }
    }
}