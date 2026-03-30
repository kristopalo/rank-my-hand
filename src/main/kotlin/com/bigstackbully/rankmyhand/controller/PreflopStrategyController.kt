package com.bigstackbully.rankmyhand.controller

import com.bigstackbully.rankmyhand.model.enums.Position
import com.bigstackbully.rankmyhand.model.enums.Situation
import com.bigstackbully.rankmyhand.model.response.PreflopStrategyMatrixResponse
import com.bigstackbully.rankmyhand.service.PreflopStrategyService
import com.bigstackbully.rankmyhand.utils.ITEM_SEPARATOR
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/preflop-strategies")
@Tag(name = "Preflop Strategies", description = "GTO preflop strategy matrix API")
class PreflopStrategyController(
    private val preflopStrategyService: PreflopStrategyService
) {

    @GetMapping("/{position}/{situation}")
    @Operation(
        summary = "Get preflop strategy matrix",
        description = "Returns a 13x13 preflop strategy matrix for the given position and situation. " +
                "Rows and columns represent ranks (A, K, Q, J, T, 9, 8, 7, 6, 5, 4, 3, 2). " +
                "Above the diagonal = suited hands, below = offsuit hands, diagonal = pocket pairs."
    )
    @ApiResponses(
        value = [
            ApiResponse(
                responseCode = "200",
                description = "Successfully retrieved the preflop strategy matrix",
                content = [Content(schema = Schema(implementation = PreflopStrategyMatrixResponse::class))]
            ),
            ApiResponse(responseCode = "400", description = "Invalid position or situation"),
            ApiResponse(responseCode = "404", description = "No strategy available for this position/situation combination")
        ]
    )
    fun getStrategyMatrix(
        @PathVariable @Parameter(description = "Player position (UTG, HJ, CO, BTN, SB, BB)") position: String,
        @PathVariable @Parameter(description = "Situation (RFI, FAR)") situation: String
    ): PreflopStrategyMatrixResponse {
        val resolvedPosition = Position.entries.find { it.key.equals(position, ignoreCase = true) }
            ?: throw IllegalArgumentException(
                "Invalid position '$position'. Valid positions are: ${Position.entries.joinToString(ITEM_SEPARATOR) { it.key }}."
            )

        val resolvedSituation = Situation.entries.find { it.key.equals(situation, ignoreCase = true) }
            ?: throw IllegalArgumentException(
                "Invalid situation '$situation'. Valid situations are: ${Situation.entries.joinToString(ITEM_SEPARATOR) { it.key }}."
            )

        return preflopStrategyService.getStrategyMatrix(resolvedPosition, resolvedSituation)
            ?: throw IllegalArgumentException(
                "No preflop strategy available for position '${resolvedPosition.key}' with situation '${resolvedSituation.key}'."
            )
    }
}

