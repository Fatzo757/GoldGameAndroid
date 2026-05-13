package com.example.retrogolf.model

import java.util.UUID

enum class Suit {
    HEARTS, DIAMONDS, CLUBS, SPADES
}

data class Card(
    val id: String = UUID.randomUUID().toString(),
    val suit: Suit,
    val value: String,
    val isFaceUp: Boolean = false
) {
    fun getPoints(): Int {
        return when (value) {
            "J" -> -2
            "K" -> 0
            "Q" -> 10
            "A" -> 1
            else -> value.toIntOrNull() ?: 10
        }
    }
}

data class GameState(
    val playerHand: List<Card> = emptyList(),
    val opponentHand: List<Card> = emptyList(),
    val discardPile: List<Card> = emptyList(),
    val deck: List<Card> = emptyList(),
    val currentTurnPlayerId: String = "",
    val status: GameStatus = GameStatus.WAITING,
    val playerTotalScore: Int = 0,
    val opponentTotalScore: Int = 0
)

enum class GameStatus {
    WAITING, INITIALIZING, PLAYING, LAST_TURNS, ROUND_END, FINISHED
}
