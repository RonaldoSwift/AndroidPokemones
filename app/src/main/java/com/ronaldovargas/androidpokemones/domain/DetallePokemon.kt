package com.ronaldovargas.androidpokemones.domain

data class DetallePokemon(
    val id: Int,
    val name: String,
    val height: Int,
    val weight: Int,
    val base_experience: Int,
    val abilities: List<AbilitySlot>,
    val moves: List<MoveSlot>,
    val sprites: Sprites,
    val types: List<TypeSlot>
)

data class AbilitySlot(
    val ability: Ability,
    val is_hidden: Boolean,
    val slot: Int
)

data class Ability(
    val name: String,
    val url: String
)
data class MoveSlot(
    val move: Move
)

data class Move(
    val name: String,
    val url: String
)

data class Sprites(
    val front_default: String
)

data class TypeSlot(
    val slot: Int,
    val type: Type
)

data class Type(
    val name: String
)