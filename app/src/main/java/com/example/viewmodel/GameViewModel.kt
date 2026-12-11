package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.model.*
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.GenerativeModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class GameViewModel : ViewModel() {

    private val _careerState = MutableStateFlow(CareerState())
    val careerState: StateFlow<CareerState> = _careerState.asStateFlow()

    private val _currentScreen = MutableStateFlow<Screen>(Screen.Home)
    val currentScreen: StateFlow<Screen> = _currentScreen.asStateFlow()

    fun navigateTo(screen: Screen) {
        _currentScreen.value = screen
    }

    fun buyPlayer(player: Player) {
        val current = _careerState.value
        if (current.coins >= player.price && !current.squad.any { it.id == player.id }) {
            val updatedSquad = current.squad + player.copy(isOwned = true)
            val updatedMarket = current.transferMarket.filter { it.id != player.id }
            _careerState.update {
                it.copy(
                    coins = it.coins - player.price,
                    squad = updatedSquad,
                    transferMarket = updatedMarket
                )
            }
        }
    }

    fun upgradeStadium() {
        val current = _careerState.value
        val cost = current.stadiumLevel * 800
        if (current.coins >= cost) {
            _careerState.update {
                it.copy(
                    coins = it.coins - cost,
                    stadiumLevel = it.stadiumLevel + 1
                )
            }
        }
    }

    fun upgradeTraining() {
        val current = _careerState.value
        val cost = current.trainingLevel * 1000
        if (current.coins >= cost) {
            // Boost squad ratings slightly
            val boostedSquad = current.squad.map { p ->
                p.copy(rating = p.rating + 1, speed = p.speed + 1, shooting = p.shooting + 1)
            }
            _careerState.update {
                it.copy(
                    coins = it.coins - cost,
                    trainingLevel = it.trainingLevel + 1,
                    squad = boostedSquad
                )
            }
        }
    }

    fun finishMatch(playerScore: Int, opponentScore: Int, opponentName: String) {
        val current = _careerState.value
        val won = playerScore > opponentScore
        val drawn = playerScore == opponentScore
        val reward = (playerScore * 150) + (if (won) 500 else if (drawn) 250 else 100) + (current.stadiumLevel * 50)

        // Update league table
        val updatedTable = current.leagueTable.map { standing ->
            if (standing.teamName == current.teamName) {
                standing.played += 1
                if (won) {
                    standing.won += 1
                    standing.pts += 3
                } else if (drawn) {
                    standing.drawn += 1
                    standing.pts += 1
                } else {
                    standing.lost += 1
                }
                standing.gf += playerScore
                standing.ga += opponentScore
                standing
            } else if (standing.teamName == opponentName) {
                standing.played += 1
                if (!won && !drawn) {
                    standing.won += 1
                    standing.pts += 3
                } else if (drawn) {
                    standing.drawn += 1
                    standing.pts += 1
                } else {
                    standing.lost += 1
                }
                standing.gf += opponentScore
                standing.ga += playerScore
                standing
            } else {
                // Simulate other teams
                standing.played += 1
                val simOurGoals = (0..3).random()
                val simOppGoals = (0..3).random()
                standing.gf += simOurGoals
                standing.ga += simOppGoals
                if (simOurGoals > simOppGoals) {
                    standing.won += 1
                    standing.pts += 3
                } else if (simOurGoals == simOppGoals) {
                    standing.drawn += 1
                    standing.pts += 1
                } else {
                    standing.lost += 1
                }
                standing
            }
        }.sortedByDescending { it.pts * 100 + it.gd }

        val newRecord = MatchRecord(current.matchWeek, opponentName, playerScore, opponentScore, won)

        _careerState.update {
            it.copy(
                coins = it.coins + reward,
                matchWeek = it.matchWeek + 1,
                leagueTable = updatedTable,
                matchHistory = it.matchHistory + newRecord,
                lastMatchReport = "Match vs $opponentName ended $playerScore-$opponentScore. ${if (won) "Glorious Victory!" else if (drawn) "Hard-fought Draw!" else "Tough defeat, gaffer!"}"
            )
        }

        // Call Gemini AI via Firebase AI Logic for post-match tactical analysis report!
        generateAiMatchReport(opponentName, playerScore, opponentScore, won)

        navigateTo(Screen.PostMatch)
    }

    private fun generateAiMatchReport(opponent: String, pScore: Int, oScore: Int, won: Boolean) {
        viewModelScope.launch {
            try {
                val generativeModel = Firebase.ai.generativeModel("gemini-2.5-flash")
                val prompt = "Write a short, exciting 2-sentence sports journalist match report for DLS 2027 where ${_careerState.value.teamName} played against $opponent and the score was $pScore-$oScore (${if(won) "Win" else "Loss/Draw"})."
                val response = generativeModel.generateContent(prompt)
                response.text?.let { reportText ->
                    _careerState.update { it.copy(lastMatchReport = reportText.trim()) }
                }
            } catch (e: Exception) {
                // Fallback handled by default text
            }
        }
    }

    fun getNextOpponent(): String {
        val current = _careerState.value
        val others = current.leagueTable.map { it.teamName }.filter { it != current.teamName }
        return others.getOrElse((current.matchWeek - 1) % others.size) { "Galaxy FC" }
    }
}
