package com.bigstackbully.rankmyhand.model.enums

import com.bigstackbully.rankmyhand.model.enums.interfaces.KeyedEnum

enum class Position(override val key: String) : KeyedEnum {
    UNDER_THE_GUN("UTG"),
    HIJACK("HJ"),
    CUT_OFF("CO"),
    BUTTON("BTN"),
    SMALL_BLIND("SB"),
    BIG_BLIND("BB");
}