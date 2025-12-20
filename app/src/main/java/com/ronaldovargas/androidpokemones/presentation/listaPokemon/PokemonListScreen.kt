package com.ronaldovargas.androidpokemones.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.ronaldovargas.androidpokemones.domain.Result
import com.ronaldovargas.androidpokemones.presentation.listaPokemon.PokemonListViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.ronaldovargas.androidpokemones.presentation.ui.PokemonUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PokemonListScreen(
    navController: NavController,
    viewModel: PokemonListViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var searchText by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Lista de Pokémon") }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                label = { Text("Buscar Pokémon") },
                singleLine = true
            )

            Box(
                modifier = Modifier.fillMaxSize()
            ) {
                when (uiState) {

                    is PokemonUiState.Loading -> {
                        CircularProgressIndicator(
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }

                    is PokemonUiState.Success -> {
                        val pokemons =
                            (uiState as PokemonUiState.Success).pokemons

                        val filteredPokemons = pokemons.filter {
                            it.name.contains(searchText, ignoreCase = true)
                        }

                        PokemonList(
                            pokemons = filteredPokemons,
                            navController = navController
                        )
                    }

                    is PokemonUiState.Error -> {
                        Text(
                            text = "Error al cargar Pokémon",
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PokemonList(
    pokemons: List<Result>,
    navController: NavController
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(8.dp)
    ) {
        items(pokemons) { pokemon ->
            PokemonItem(
                pokemon = pokemon,
                onClick = {
                    navController.navigate("pokemon_detail/${pokemon.name}")
                }
            )
        }
    }
}

@Composable
fun PokemonItem(
    pokemon: Result,
    onClick: () -> Unit
) {
    val id = pokemon.url.trimEnd('/').split("/").last()
    val imageUrl =
        "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/$id.png"

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = imageUrl,
                contentDescription = pokemon.name,
                modifier = Modifier.size(72.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = pokemon.name.replaceFirstChar { it.uppercase() },
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}