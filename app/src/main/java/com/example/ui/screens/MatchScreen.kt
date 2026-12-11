package com.example.ui.screens

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.CareerState
import com.example.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun MatchScreen(
    career: CareerState,
    opponentName: String,
    onMatchFinished: (Int, Int, String) -> Unit
) {
    val context = LocalContext.current
    var matchMinute by remember { mutableStateOf(0) }
    var playerScore by remember { mutableStateOf(0) }
    var opponentScore by remember { mutableStateOf(0) }
    var matchCommentary by remember { mutableStateOf("Kick-off! The match is underway.") }

    // Timer & Simulation loop
    LaunchedEffect(Unit) {
        while (matchMinute < 90) {
            delay(800) // 800ms per match minute
            matchMinute += 3

            // AI Simulation events
            val eventChance = (0..10).random()
            if (eventChance > 7) {
                playerScore += 1
                matchCommentary = "GOAL! Magnificent strike by ${career.teamName} superstar!"
                vibratePhone(context)
            } else if (eventChance < 2 && matchMinute > 15) {
                opponentScore += 1
                matchCommentary = "Goal for $opponentName. Defensive lapse!"
            } else if (eventChance == 4) {
                matchCommentary = "Brilliant save by the goalkeeper!"
            } else {
                matchCommentary = "Midfield battle in progress at minute $matchMinute'."
            }
        }
        delay(1000)
        onMatchFinished(playerScore, opponentScore, opponentName)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkNavy)
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Scoreboard Header
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = DarkSurface)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(horizontalAlignment = Alignment.Start) {
                        Text(text = career.teamName, color = PitchNeon, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text(text = "$playerScore", color = TextWhite, fontWeight = FontWeight.Black, fontSize = 28.sp)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "$matchMinute'", color = SoccerGold, fontWeight = FontWeight.Black, fontSize = 20.sp)
                        Text(text = "LIVE MATCH", color = TextGray, fontSize = 10.sp)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(text = opponentName, color = Color.Red, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text(text = "$opponentScore", color = TextWhite, fontWeight = FontWeight.Black, fontSize = 28.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Commentary Banner
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = DarkCard)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.SportsSoccer, contentDescription = null, tint = PitchNeon)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = matchCommentary, color = TextWhite, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 2D Soccer Pitch Canvas
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFF2E7D32))
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = size.width
                    val h = size.height

                    // Pitch outer border
                    drawRect(color = Color.White, style = Stroke(width = 4f))

                    // Center line
                    drawLine(color = Color.White, start = Offset(0f, h / 2), end = Offset(w, h / 2), strokeWidth = 3f)

                    // Center circle
                    drawCircle(color = Color.White, radius = 70f, center = Offset(w / 2, h / 2), style = Stroke(width = 3f))

                    // Penalty boxes
                    drawRect(color = Color.White, topLeft = Offset(w * 0.25f, 0f), size = androidx.compose.ui.geometry.Size(w * 0.5f, h * 0.15f), style = Stroke(width = 3f))
                    drawRect(color = Color.White, topLeft = Offset(w * 0.25f, h * 0.85f), size = androidx.compose.ui.geometry.Size(w * 0.5f, h * 0.15f), style = Stroke(width = 3f))

                    // Player positions (Team = Cyan, Opponent = Red)
                    val ourPlayers = listOf(
                        Offset(w * 0.5f, h * 0.8f),
                        Offset(w * 0.2f, h * 0.6f), Offset(w * 0.4f, h * 0.6f), Offset(w * 0.6f, h * 0.6f), Offset(w * 0.8f, h * 0.6f),
                        Offset(w * 0.3f, h * 0.4f), Offset(w * 0.5f, h * 0.4f), Offset(w * 0.7f, h * 0.4f),
                        Offset(w * 0.35f, h * 0.2f), Offset(w * 0.65f, h * 0.2f)
                    )
                    ourPlayers.forEach { pos ->
                        drawCircle(color = PitchNeon, radius = 16f, center = pos)
                    }

                    val oppPlayers = listOf(
                        Offset(w * 0.5f, h * 0.2f),
                        Offset(w * 0.3f, h * 0.35f), Offset(w * 0.7f, h * 0.35f),
                        Offset(w * 0.4f, h * 0.55f), Offset(w * 0.6f, h * 0.55f),
                        Offset(w * 0.5f, h * 0.7f)
                    )
                    oppPlayers.forEach { pos ->
                        drawCircle(color = Color.Red, radius = 16f, center = pos)
                    }

                    val animatedBallPos = Offset(w / 2 + (Math.sin(matchMinute.toDouble()) * 120).toFloat(), h / 2 + (Math.cos(matchMinute.toDouble()) * 180).toFloat())
                    drawCircle(color = Color.White, radius = 10f, center = animatedBallPos)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Action Controls (Pass, Shoot, Sprint)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = { matchCommentary = "Slick short pass executed!" },
                    colors = ButtonDefaults.buttonColors(containerColor = DarkCard, contentColor = PitchNeon)
                ) {
                    Text(text = "PASS", fontWeight = FontWeight.Bold)
                }
                Button(
                    onClick = {
                        playerScore += 1
                        matchCommentary = "THUNDERBOLT STRIKE INTO THE TOP CORNER! GOAL!"
                        vibratePhone(context)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = PitchNeon, contentColor = DarkNavy)
                ) {
                    Text(text = "SHOOT!", fontWeight = FontWeight.Black)
                }
                Button(
                    onClick = { matchCommentary = "Explosive sprint down the wing!" },
                    colors = ButtonDefaults.buttonColors(containerColor = DarkCard, contentColor = SoccerGold)
                ) {
                    Text(text = "SPRINT", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

fun vibratePhone(context: Context) {
    try {
        @Suppress("DEPRECATION")
        val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(VibrationEffect.createOneShot(200, VibrationEffect.DEFAULT_AMPLITUDE))
        } else {
            vibrator.vibrate(200)
        }
    } catch (e: Exception) {
        // Ignored
    }
}
