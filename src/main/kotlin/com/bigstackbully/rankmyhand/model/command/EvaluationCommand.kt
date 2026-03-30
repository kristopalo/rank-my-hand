package com.bigstackbully.rankmyhand.model.command

import com.bigstackbully.rankmyhand.model.EvaluationContext
import com.bigstackbully.rankmyhand.model.enums.Card
import com.bigstackbully.rankmyhand.model.enums.Position
import com.bigstackbully.rankmyhand.model.enums.Situation

data class EvaluationCommand(
    val evaluationContext: EvaluationContext,
    val position: Position? = null,
    val situation: Situation? = null
) {
    companion object {
        fun of(
            holeCards: List<Card>,
            boardCards: List<Card>,
            position: Position? = null,
            situation: Situation? = null
        ) = EvaluationCommand(
            evaluationContext = EvaluationContext(
                holeCards = holeCards,
                boardCards = boardCards
            ),
            position = position,
            situation = situation
        )
    }
}