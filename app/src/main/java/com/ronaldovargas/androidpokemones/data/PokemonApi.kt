package com.ronaldovargas.androidpokemones.data

import com.ronaldovargas.androidpokemones.domain.DetallePokemon
import com.ronaldovargas.androidpokemones.domain.Pokemon
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PokemonApi {

    @GET("pokemon")
    suspend fun getPokemon(
        @Query("limit") limit: Int,
        @Query("offset") offset: Int
    ): Pokemon

    @GET("pokemon/{name}")
    suspend fun getPokemonDetail(
        @Path("name") name: String
    ): DetallePokemon
}