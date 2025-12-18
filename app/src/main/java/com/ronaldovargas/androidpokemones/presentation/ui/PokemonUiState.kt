package com.ronaldovargas.androidpokemones.presentation.ui

import com.ronaldovargas.androidpokemones.domain.Result

sealed class PokemonUiState {
    object Loading : PokemonUiState()
    data class Success(val pokemons: List<Result>) : PokemonUiState()
    data class Error(val message: String) : PokemonUiState()
}