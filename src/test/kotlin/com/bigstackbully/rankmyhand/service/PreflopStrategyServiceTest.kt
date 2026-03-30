package com.bigstackbully.rankmyhand.service

import com.bigstackbully.rankmyhand.model.enums.Card.*
import com.bigstackbully.rankmyhand.model.enums.Position.*
import com.bigstackbully.rankmyhand.model.enums.Situation.*
import io.kotest.matchers.nulls.shouldBeNull
import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test

class PreflopStrategyServiceTest {

    private val service = PreflopStrategyService()

    @Nested
    inner class DeriveHandKeyTests {

        @Test
        fun `should derive pocket pair key for two aces`() {
            val key = PreflopStrategyService.deriveHandKey(ACE_OF_SPADES, ACE_OF_HEARTS)
            key shouldBe "AA"
        }

        @Test
        fun `should derive pocket pair key for two kings`() {
            val key = PreflopStrategyService.deriveHandKey(KING_OF_DIAMONDS, KING_OF_CLUBS)
            key shouldBe "KK"
        }

        @Test
        fun `should derive suited key when both cards share a suit`() {
            val key = PreflopStrategyService.deriveHandKey(ACE_OF_SPADES, KING_OF_SPADES)
            key shouldBe "AKs"
        }

        @Test
        fun `should derive offsuit key when cards have different suits`() {
            val key = PreflopStrategyService.deriveHandKey(ACE_OF_SPADES, KING_OF_HEARTS)
            key shouldBe "AKo"
        }

        @Test
        fun `should put higher rank first regardless of input order`() {
            val key = PreflopStrategyService.deriveHandKey(TWO_OF_SPADES, ACE_OF_SPADES)
            key shouldBe "A2s"
        }

        @Test
        fun `should derive key for mid-range suited connectors`() {
            val key = PreflopStrategyService.deriveHandKey(EIGHT_OF_HEARTS, SEVEN_OF_HEARTS)
            key shouldBe "87s"
        }

        @Test
        fun `should derive key for mid-range offsuit connectors`() {
            val key = PreflopStrategyService.deriveHandKey(TEN_OF_DIAMONDS, NINE_OF_CLUBS)
            key shouldBe "T9o"
        }

        @Test
        fun `should derive pocket twos`() {
            val key = PreflopStrategyService.deriveHandKey(TWO_OF_HEARTS, TWO_OF_DIAMONDS)
            key shouldBe "22"
        }
    }

    @Nested
    inner class GetPreflopStrategyTests {

        @Test
        fun `should return strategy for UTG RFI with pocket aces`() {
            val result = service.getPreflopStrategy(
                position = UNDER_THE_GUN,
                situation = RAISE_FIRST_IN,
                holeCards = listOf(ACE_OF_SPADES, ACE_OF_HEARTS)
            )

            result.shouldNotBeNull()
            result.hand shouldBe "AA"
            result.raise shouldBe 100.0
            result.call shouldBe 0.0
            result.fold shouldBe 0.0
        }

        @Test
        fun `should return strategy for BTN FAR with suited connectors`() {
            val result = service.getPreflopStrategy(
                position = BUTTON,
                situation = FACING_A_RAISE,
                holeCards = listOf(EIGHT_OF_HEARTS, SEVEN_OF_HEARTS)
            )

            result.shouldNotBeNull()
            result.hand shouldBe "87s"
            result.raise shouldBe 49.0
            result.call shouldBe 51.0
            result.fold shouldBe 0.0
        }

        @Test
        fun `should return strategy for BB FAR`() {
            val result = service.getPreflopStrategy(
                position = BIG_BLIND,
                situation = FACING_A_RAISE,
                holeCards = listOf(ACE_OF_SPADES, KING_OF_HEARTS)
            )

            result.shouldNotBeNull()
            result.hand shouldBe "AKo"
        }

        @Test
        fun `should return strategy for SB RFI`() {
            val result = service.getPreflopStrategy(
                position = SMALL_BLIND,
                situation = RAISE_FIRST_IN,
                holeCards = listOf(QUEEN_OF_DIAMONDS, QUEEN_OF_CLUBS)
            )

            result.shouldNotBeNull()
            result.hand shouldBe "QQ"
        }

        @Test
        fun `should return null for UTG FAR - no strategy file exists`() {
            val result = service.getPreflopStrategy(
                position = UNDER_THE_GUN,
                situation = FACING_A_RAISE,
                holeCards = listOf(ACE_OF_SPADES, ACE_OF_HEARTS)
            )

            result.shouldBeNull()
        }

        @Test
        fun `should return null for BB RFI - no strategy file exists`() {
            val result = service.getPreflopStrategy(
                position = BIG_BLIND,
                situation = RAISE_FIRST_IN,
                holeCards = listOf(ACE_OF_SPADES, ACE_OF_HEARTS)
            )

            result.shouldBeNull()
        }

        @Test
        fun `should return null when fewer than 2 hole cards are provided`() {
            val result = service.getPreflopStrategy(
                position = UNDER_THE_GUN,
                situation = RAISE_FIRST_IN,
                holeCards = listOf(ACE_OF_SPADES)
            )

            result.shouldBeNull()
        }

        @Test
        fun `should return null when hole cards list is empty`() {
            val result = service.getPreflopStrategy(
                position = UNDER_THE_GUN,
                situation = RAISE_FIRST_IN,
                holeCards = emptyList()
            )

            result.shouldBeNull()
        }

        @Test
        fun `should return strategy for HJ RFI`() {
            val result = service.getPreflopStrategy(
                position = HIJACK,
                situation = RAISE_FIRST_IN,
                holeCards = listOf(ACE_OF_SPADES, KING_OF_SPADES)
            )

            result.shouldNotBeNull()
            result.hand shouldBe "AKs"
        }

        @Test
        fun `should return strategy for CO FAR`() {
            val result = service.getPreflopStrategy(
                position = CUT_OFF,
                situation = FACING_A_RAISE,
                holeCards = listOf(JACK_OF_DIAMONDS, TEN_OF_DIAMONDS)
            )

            result.shouldNotBeNull()
            result.hand shouldBe "JTs"
        }

        @Test
        fun `should return strategy for HJ FAR`() {
            val result = service.getPreflopStrategy(
                position = HIJACK,
                situation = FACING_A_RAISE,
                holeCards = listOf(KING_OF_CLUBS, QUEEN_OF_HEARTS)
            )

            result.shouldNotBeNull()
            result.hand shouldBe "KQo"
        }

        @Test
        fun `should return strategy for SB FAR`() {
            val result = service.getPreflopStrategy(
                position = SMALL_BLIND,
                situation = FACING_A_RAISE,
                holeCards = listOf(NINE_OF_SPADES, NINE_OF_HEARTS)
            )

            result.shouldNotBeNull()
            result.hand shouldBe "99"
        }
    }
}

