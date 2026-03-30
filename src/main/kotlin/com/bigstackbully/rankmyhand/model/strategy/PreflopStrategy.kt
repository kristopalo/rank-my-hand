package com.bigstackbully.rankmyhand.model.strategy

data class PreflopStrategy(
    val hand: String,
    val raise: Double,
    val call: Double,
    val fold: Double
)

