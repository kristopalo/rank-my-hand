package com.bigstackbully.rankmyhand.model.enums

import com.bigstackbully.rankmyhand.model.enums.interfaces.KeyedEnum
import com.bigstackbully.rankmyhand.utils.EMPTY_STRING
import com.bigstackbully.rankmyhand.utils.UNDERSCORE

enum class Position : KeyedEnum {
    UNDER_THE_GUN,
    HIJACK,
    CUT_OFF,
    BUTTON,
    SMALL_BLIND,
    BIG_BLIND;

    override val key: String = name
        .split(UNDERSCORE)
        .joinToString(separator = EMPTY_STRING) { it.first().uppercase() }
}