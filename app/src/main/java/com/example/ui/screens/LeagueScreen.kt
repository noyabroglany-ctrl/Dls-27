package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.CareerState
import com.example.model.LeagueStanding
import com.example.model.Screen
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LeagueScreen(
    career: CareerState,
    onNavigate: (Screen) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Global League Standings 2027", color = TextWhite) },
                navigationIcon = {
                    IconButton(onClick = { onNavigate(Screen.Home) }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = TextWhite)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DarkSurface)
            )
        },
        containerColor = DarkNavy
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            // Table Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(DarkSurface, RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "Pos & Club", color = SoccerGold, fontWeight = FontWeight.Bold, fontSize = 12.sp, modifier = Modifier.weight(3f))
                Text(text = "PL", color = TextGray, fontWeight = FontWeight.Bold, fontSize = 12.sp, modifier = Modifier.weight(1f))
                Text(text = "GD", color = TextGray, fontWeight = FontWeight.Bold, fontSize = 12.sp, modifier = Modifier.weight(1f))
                Text(text = "PTS", color = TextWhite, fontWeight = FontWeight.Bold, fontSize = 12.sp, modifier = Modifier.weight(1f))
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(DarkCard, RoundedCornerShape(bottomStart = 12.dp, bottomEnd = 12.dp)),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                itemsIndexed(career.leagueTable) { index, standing ->
                    val isOurTeam = standing.teamName == career.teamName
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(if (isOurTeam) PitchGreen.copy(alpha = 0.3f) else Color.Transparent)
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(modifier = Modifier.weight(3f), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text(text = "${index + 1}", color = if (index == 0) SoccerGold else TextWhite, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            Text(
                                text = standing.teamName,
                                color = if (isOurTeam) PitchNeon else TextWhite,
                                fontWeight = if (isOurTeam) FontWeight.Black else FontWeight.Normal,
                                fontSize = 13.sp
                            )
                        }
                        Text(text = "${standing.played}", color = TextGray, fontSize = 13.sp, modifier = Modifier.weight(1f))
                        Text(text = "${standing.gd}", color = TextGray, fontSize = 13.sp, modifier = Modifier.weight(1f))
                        Text(text = "${standing.pts}", color = SoccerGold, fontWeight = FontWeight.Bold, fontSize = 13.sp, modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}
