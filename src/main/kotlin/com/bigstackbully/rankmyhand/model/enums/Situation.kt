package com.bigstackbully.rankmyhand.model.enums

import com.bigstackbully.rankmyhand.model.enums.interfaces.KeyedEnum

enum class Situation : KeyedEnum {
    RAISE_FIRST_IN,
    FACING_A_RAISE;

    override val key: String = when (name) {
        "RAISE_FIRST_IN" -> "RFI"
        "FACING_A_RAISE" -> "FAR"
        else -> throw IllegalStateException("Unknown situation: $name")
    }
}

