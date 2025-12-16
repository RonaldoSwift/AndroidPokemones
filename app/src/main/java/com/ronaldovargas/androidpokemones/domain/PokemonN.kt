package com.ronaldovargas.androidpokemones.domain

data class PokemonN (
    val count: Int,
    val next: String,
    val previous: String,
    val results: List<Result>
)

data class Result(
    val name: String,
    val url: String
)