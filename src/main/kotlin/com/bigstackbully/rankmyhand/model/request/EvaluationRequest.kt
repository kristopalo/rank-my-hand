package com.bigstackbully.rankmyhand.model.request

data class EvaluationRequest(
    val cards: String,
    val position: String? = null,
    val situation: String? = null
)