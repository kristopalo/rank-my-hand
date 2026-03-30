package com.bigstackbully.rankmyhand.service

import com.bigstackbully.rankmyhand.model.enums.Card
import com.bigstackbully.rankmyhand.model.enums.Position
import com.bigstackbully.rankmyhand.model.enums.Situation
import com.bigstackbully.rankmyhand.model.response.PreflopStrategyMatrixResponse
import com.bigstackbully.rankmyhand.model.strategy.PreflopStrategy
import com.bigstackbully.rankmyhand.model.strategy.getPreflopStrategyMap
import com.bigstackbully.rankmyhand.utils.OFF_SUIT
import com.bigstackbully.rankmyhand.utils.SUITED
import org.springframework.stereotype.Service

@Service
class PreflopStrategyService {

    fun getPreflopStrategy(
        position: Position,
        situation: Situation,
        holeCards: List<Card>
    ): PreflopStrategy? {
        if (holeCards.size < 2) return null

        val strategyMap = getPreflopStrategyMap(position, situation) ?: return null
        val handKey = deriveHandKey(holeCards[0], holeCards[1])

        return strategyMap[handKey]
    }

    fun getStrategyMatrix(
        position: Position,
        situation: Situation
    ): PreflopStrategyMatrixResponse? {
        val strategyMap = getPreflopStrategyMap(position, situation) ?: return null

        val matrix = RANK_KEYS.mapIndexed { row, rowRank ->
            RANK_KEYS.mapIndexed { col, colRank ->
                val handKey = when {
                    row == col -> "$rowRank$colRank"
                    row < col -> "$rowRank$colRank$SUITED"
                    else -> "$colRank$rowRank$OFF_SUIT"
                }
                strategyMap[handKey] ?: PreflopStrategy(hand = handKey, raise = 0.0, call = 0.0, fold = 100.0)
            }
        }

        return PreflopStrategyMatrixResponse(
            position = position.key,
            situation = situation.key,
            ranks = RANK_KEYS,
            matrix = matrix
        )
    }

    companion object {
        val RANK_KEYS = listOf("A", "K", "Q", "J", "T", "9", "8", "7", "6", "5", "4", "3", "2")

        fun deriveHandKey(card1: Card, card2: Card): String {
            val highCard = if (card1.rank.value >= card2.rank.value) card1 else card2
            val lowCard = if (card1.rank.value >= card2.rank.value) card2 else card1

            val rankPart = "${highCard.rank.key}${lowCard.rank.key}"

            return when {
                highCard.rank == lowCard.rank -> rankPart
                highCard.suit == lowCard.suit -> "$rankPart$SUITED"
                else -> "$rankPart$OFF_SUIT"
            }
        }
    }
}

