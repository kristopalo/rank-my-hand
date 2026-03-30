package com.bigstackbully.rankmyhand.model.strategy

import com.bigstackbully.rankmyhand.model.enums.Position
import com.bigstackbully.rankmyhand.model.enums.Position.*
import com.bigstackbully.rankmyhand.model.enums.Situation
import com.bigstackbully.rankmyhand.model.enums.Situation.*
import com.fasterxml.jackson.core.type.TypeReference
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import java.io.InputStream

val UTG_RFI_STRATEGY: Map<String, PreflopStrategy> by lazy { loadPreflopStrategyFromResource("preflop-strategies/utg_rfi_preflop_strategy.json") }
val HJ_RFI_STRATEGY: Map<String, PreflopStrategy> by lazy { loadPreflopStrategyFromResource("preflop-strategies/hj_rfi_preflop_strategy.json") }
val CO_RFI_STRATEGY: Map<String, PreflopStrategy> by lazy { loadPreflopStrategyFromResource("preflop-strategies/co_rfi_preflop_strategy.json") }
val BTN_RFI_STRATEGY: Map<String, PreflopStrategy> by lazy { loadPreflopStrategyFromResource("preflop-strategies/btn_rfi_preflop_strategy.json") }
val SB_RFI_STRATEGY: Map<String, PreflopStrategy> by lazy { loadPreflopStrategyFromResource("preflop-strategies/sb_rfi_preflop_strategy.json") }

val HJ_FAR_STRATEGY: Map<String, PreflopStrategy> by lazy { loadPreflopStrategyFromResource("preflop-strategies/hj_far_preflop_strategy.json") }
val CO_FAR_STRATEGY: Map<String, PreflopStrategy> by lazy { loadPreflopStrategyFromResource("preflop-strategies/co_far_preflop_strategy.json") }
val BTN_FAR_STRATEGY: Map<String, PreflopStrategy> by lazy { loadPreflopStrategyFromResource("preflop-strategies/btn_far_preflop_strategy.json") }
val SB_FAR_STRATEGY: Map<String, PreflopStrategy> by lazy { loadPreflopStrategyFromResource("preflop-strategies/sb_far_preflop_strategy.json") }
val BB_FAR_STRATEGY: Map<String, PreflopStrategy> by lazy { loadPreflopStrategyFromResource("preflop-strategies/bb_far_preflop_strategy.json") }

fun getPreflopStrategyMap(position: Position, situation: Situation): Map<String, PreflopStrategy>? {
    return when (situation) {
        RAISE_FIRST_IN -> when (position) {
            UNDER_THE_GUN -> UTG_RFI_STRATEGY
            HIJACK -> HJ_RFI_STRATEGY
            CUT_OFF -> CO_RFI_STRATEGY
            BUTTON -> BTN_RFI_STRATEGY
            SMALL_BLIND -> SB_RFI_STRATEGY
            BIG_BLIND -> null
        }
        FACING_A_RAISE -> when (position) {
            UNDER_THE_GUN -> null
            HIJACK -> HJ_FAR_STRATEGY
            CUT_OFF -> CO_FAR_STRATEGY
            BUTTON -> BTN_FAR_STRATEGY
            SMALL_BLIND -> SB_FAR_STRATEGY
            BIG_BLIND -> BB_FAR_STRATEGY
        }
    }
}

private fun loadPreflopStrategyFromResource(resourceName: String): Map<String, PreflopStrategy> {
    val mapper = jacksonObjectMapper()
    val stream: InputStream = object {}.javaClass.getResourceAsStream("/$resourceName")
        ?: error("Resource not found: $resourceName")
    val type = object : TypeReference<Map<String, PreflopStrategy>>() {}
    return mapper.readValue(stream, type)
}

