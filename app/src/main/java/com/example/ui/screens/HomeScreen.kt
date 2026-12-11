package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.CareerState
import com.example.model.Screen
import com.example.ui.theme.*

@Composable
fun HomeScreen(
    career: CareerState,
    onNavigate: (Screen) -> Unit,
    onStartMatch: () -> Unit
) {
    val nextOpponent = career.leagueTable.firstOrNull { it.teamName != career.teamName }?.teamName ?: "Galaxy FC"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkNavy)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Top Header - Manager & Currency Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(DarkSurface)
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(text = career.teamName, color = TextWhite, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text(text = "Manager: ${career.managerName} | Week ${career.matchWeek}", color = TextGray, fontSize = 12.sp)
            }
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.MonetizationOn, contentDescription = "Coins", tint = SoccerGold, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "${career.coins}", color = SoccerGold, fontWeight = FontWeight.Bold)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Diamond, contentDescription = "Gems", tint = PitchNeon, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "${career.gems}", color = PitchNeon, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Hero Match Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = DarkCard)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.linearGradient(
                            listOf(PitchGreen, DarkCard)
                        )
                    )
                    .padding(24.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    Text(text = "MATCHDAY ${career.matchWeek}", color = SoccerGold, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "${career.teamName} vs $nextOpponent", color = TextWhite, fontSize = 22.sp, fontWeight = FontWeight.Black)
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = onStartMatch,
                        colors = ButtonDefaults.buttonColors(containerColor = PitchNeon, contentColor = DarkNavy),
                        modifier = Modifier.fillMaxWidth(0.8f)
                    ) {
                        Icon(Icons.Default.SportsSoccer, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "PLAY MATCH (DLS 2027)", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // AI Match Report preview
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = DarkSurface)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Psychology, contentDescription = null, tint = PitchNeon)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "DLS 2027 AI Coach & Scout", color = TextWhite, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = career.lastMatchReport, color = TextGray, fontSize = 13.sp)
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Navigation Grid
        Column(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                MenuButton(title = "Dream Squad", icon = Icons.Default.Groups, modifier = Modifier.weight(1f)) {
                    onNavigate(Screen.Squad)
                }
                MenuButton(title = "Transfer Market", icon = Icons.Default.Storefront, modifier = Modifier.weight(1f)) {
                    onNavigate(Screen.Transfer)
                }
            }
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                MenuButton(title = "Stadium & Facilities", icon = Icons.Default.Stadium, modifier = Modifier.weight(1f)) {
                    onNavigate(Screen.Stadium)
                }
                MenuButton(title = "League Standings", icon = Icons.Default.Leaderboard, modifier = Modifier.weight(1f)) {
                    onNavigate(Screen.League)
                }
            }
        }
    }
}

@Composable
fun MenuButton(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = modifier.height(70.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = DarkSurface)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(icon, contentDescription = title, tint = PitchNeon, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = title, color = TextWhite, fontSize = 12.sp, fontWeight = FontWeight.Medium)
        }
    }
}
