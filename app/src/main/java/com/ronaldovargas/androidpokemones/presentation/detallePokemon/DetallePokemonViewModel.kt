package com.ronaldovargas.androidpokemones.presentation.detallePokemon

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ronaldovargas.androidpokemones.data.PokemonApi
import com.ronaldovargas.androidpokemones.domain.DetallePokemon
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetallePokemonViewModel
@Inject constructor(
    private val api: PokemonApi
) : ViewModel() {

    var uiState by mutableStateOf<DetallePokemon?>(null)
        private set

    fun loadPokemon(name: String) {
        viewModelScope.launch {
            try {
                uiState = api.getPokemonDetail(name)
            } catch (e: Exception) {
                uiState = null
            }
        }
    }
}