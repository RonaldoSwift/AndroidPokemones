package com.ronaldovargas.androidpokemones.domain

import com.ronaldovargas.androidpokemones.data.PokemonApi

class PokemonRepository(private val apiService: PokemonApi) {

    suspend fun getPokemon(limit: Int = 100, offset: Int = 0): PokemonN {
        return apiService.getPokemon(limit, offset)
    }
}