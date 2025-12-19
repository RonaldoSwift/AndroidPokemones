package com.ronaldovargas.androidpokemones.presentation.listaPokemon

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ronaldovargas.androidpokemones.domain.PokemonRepository
import com.ronaldovargas.androidpokemones.presentation.ui.PokemonUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PokemonListViewModel
@Inject constructor(
    private val pokemonRepository: PokemonRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<PokemonUiState>(PokemonUiState.Loading)
    val uiState: StateFlow<PokemonUiState> = _uiState

    init {
        fetchPokemons()
    }

    fun fetchPokemons(limit: Int = 100, offset: Int = 0) {
        _uiState.value = PokemonUiState.Loading
        viewModelScope.launch {
            try {
                val pokemons = pokemonRepository.getPokemon(limit, offset)
                _uiState.value = PokemonUiState.Success(pokemons.results)
            } catch (e: Exception) {
                _uiState.value =
                    PokemonUiState.Error(e.message ?: "Error desconocido")
            }
        }
    }
}