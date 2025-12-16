package com.ronaldovargas.androidpokemones.data

import com.ronaldovargas.androidpokemones.domain.PokemonN
import retrofit2.http.GET
import retrofit2.http.Query

interface PokemonApi {

    @GET("pokemon")
    suspend fun getPokemon(
        @Query("limit") limit: Int,
        @Query("offset") offset: Int
    ): PokemonN
}