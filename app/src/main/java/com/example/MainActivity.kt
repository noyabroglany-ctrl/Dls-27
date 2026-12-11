package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.model.Screen
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.GameViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: GameViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val career by viewModel.careerState.collectAsState()
                val currentScreen by viewModel.currentScreen.collectAsState()

                BackHandler(enabled = currentScreen !is Screen.Home) {
                    viewModel.navigateTo(Screen.Home)
                }

                when (currentScreen) {
                    is Screen.Home -> HomeScreen(
                        career = career,
                        onNavigate = { viewModel.navigateTo(it) },
                        onStartMatch = { viewModel.navigateTo(Screen.Match) }
                    )
                    is Screen.Squad -> SquadScreen(
                        career = career,
                        onNavigate = { viewModel.navigateTo(it) }
                    )
                    is Screen.Transfer -> TransferScreen(
                        career = career,
                        onNavigate = { viewModel.navigateTo(it) },
                        onBuyPlayer = { viewModel.buyPlayer(it) }
                    )
                    is Screen.Stadium -> StadiumScreen(
                        career = career,
                        onNavigate = { viewModel.navigateTo(it) },
                        onUpgradeStadium = { viewModel.upgradeStadium() },
                        onUpgradeTraining = { viewModel.upgradeTraining() }
                    )
                    is Screen.League -> LeagueScreen(
                        career = career,
                        onNavigate = { viewModel.navigateTo(it) }
                    )
                    is Screen.Match -> MatchScreen(
                        career = career,
                        opponentName = viewModel.getNextOpponent(),
                        onMatchFinished = { pScore, oScore, opp ->
                            viewModel.finishMatch(pScore, oScore, opp)
                        }
                    )
                    is Screen.PostMatch -> PostMatchScreen(
                        career = career,
                        onNavigate = { viewModel.navigateTo(it) }
                    )
                }
            }
        }
    }
}
