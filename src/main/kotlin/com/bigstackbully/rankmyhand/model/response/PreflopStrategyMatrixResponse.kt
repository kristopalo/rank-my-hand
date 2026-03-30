package com.bigstackbully.rankmyhand.model.response

import com.bigstackbully.rankmyhand.model.strategy.PreflopStrategy

data class PreflopStrategyMatrixResponse(
    val position: String,
    val situation: String,
    val ranks: List<String>,
    val matrix: List<List<PreflopStrategy>>
)

