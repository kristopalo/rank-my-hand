package com.bigstackbully.rankmyhand.model.combination

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import java.io.InputStream

val ROYAL_FLUSH_HANDS: Map<String, HandCombination> by lazy { loadHandCombinationsFromResource("hand-combinations/royal_flush_hands.json") }
val STRAIGHT_FLUSH_HANDS: Map<String, HandCombination> by lazy { loadHandCombinationsFromResource("hand-combinations/straight_flush_hands.json") }
val FOUR_OF_A_KIND_HANDS: Map<String, HandCombination> by lazy { loadHandCombinationsFromResource("hand-combinations/four_of_a_kind_hands.json") }
val FULL_HOUSE_HANDS: Map<String, HandCombination> by lazy { loadHandCombinationsFromResource("hand-combinations/full_house_hands.json") }
val FLUSH_HANDS: Map<String, HandCombination> by lazy { loadHandCombinationsFromResource("hand-combinations/flush_hands.json") }
val STRAIGHT_HANDS: Map<String, HandCombination> by lazy { loadHandCombinationsFromResource("hand-combinations/straight_hands.json") }
val THREE_OF_A_KIND_HANDS: Map<String, HandCombination> by lazy { loadHandCombinationsFromResource("hand-combinations/three_of_a_kind_hands.json") }
val TWO_PAIR_HANDS: Map<String, HandCombination> by lazy { loadHandCombinationsFromResource("hand-combinations/two_pair_hands.json") }
val ONE_PAIR_HANDS: Map<String, HandCombination> by lazy { loadHandCombinationsFromResource("hand-combinations/one_pair_hands.json") }
val HIGH_CARD_HANDS: Map<String, HandCombination> by lazy { loadHandCombinationsFromResource("hand-combinations/high_card_hands.json") }

fun loadHandCombinationsFromResource(resourceName: String): Map<String, HandCombination> {
    val mapper = jacksonObjectMapper()
    val stream: InputStream = object {}.javaClass.getResourceAsStream("/$resourceName")
        ?: error("Resource not found: $resourceName")
    val type = object : com.fasterxml.jackson.core.type.TypeReference<Map<String, HandCombination>>() {}
    return mapper.readValue(stream, type)
}