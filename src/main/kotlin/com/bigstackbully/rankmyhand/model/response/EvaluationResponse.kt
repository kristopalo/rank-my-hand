package com.bigstackbully.rankmyhand.model.response

import com.bigstackbully.rankmyhand.model.enums.Ranking
import com.bigstackbully.rankmyhand.model.strategy.PreflopStrategy

data class EvaluationResponse(
    val hand: String,
    val ranking: Ranking,
    val shortNotation: String,
    val serializedValue: String,
    val absoluteStrength: Double,
    val relativeStrength: Double,
    val preflopStrategy: PreflopStrategy? = null
)