package com.ronaldovargas.androidpokemones.presentation.detallePokemon

import android.R
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetallePokemonScreen(
    pokemonName: String,
    detallePokemonViewModel: DetallePokemonViewModel = viewModel()
) {
    LaunchedEffect(Unit) {
        detallePokemonViewModel.loadPokemon(pokemonName)
    }

    val pokemon = detallePokemonViewModel.uiState

    if (pokemon == null) {
        Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    } else {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AsyncImage(
                model = pokemon.sprites.front_default,
                contentDescription = pokemon.name,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = pokemon.name.replaceFirstChar { it.uppercase() },
                style = MaterialTheme.typography.headlineMedium
            )

            Text("Altura: ${pokemon.height}")
            Text("Peso: ${pokemon.weight}")
        }
    }
}