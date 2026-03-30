package com.bigstackbully.rankmyhand.model

import com.bigstackbully.rankmyhand.model.enums.Ranking
import com.bigstackbully.rankmyhand.model.strategy.PreflopStrategy

data class EvaluationResult(
    val hand: String,
    val ranking: Ranking,
    val serializedValue: String,
    val shortNotation: String,
    val handStrength: HandStrength,
    val preflopStrategy: PreflopStrategy? = null
)