package com.bigstackbully.rankmyhand.model

import com.bigstackbully.rankmyhand.model.characteristic.HasCards
import com.bigstackbully.rankmyhand.model.enums.Card
import com.bigstackbully.rankmyhand.model.enums.Position

data class EvaluationContext(
    val holeCards: List<Card>,
    val boardCards: List<Card>,
    val position: Position? = null
) : HasCards {
    override val cards: List<Card> = holeCards + boardCards
}
