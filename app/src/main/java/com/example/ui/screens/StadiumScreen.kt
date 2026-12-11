package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Stadium
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.CareerState
import com.example.model.Screen
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StadiumScreen(
    career: CareerState,
    onNavigate: (Screen) -> Unit,
    onUpgradeStadium: () -> Unit,
    onUpgradeTraining: () -> Unit
) {
    val stadiumCost = career.stadiumLevel * 800
    val trainingCost = career.trainingLevel * 1000

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Stadium & Facilities", color = TextWhite) },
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
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Coins Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(DarkSurface, RoundedCornerShape(12.dp))
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "Club Treasury", color = TextWhite, fontWeight = FontWeight.Bold)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.MonetizationOn, contentDescription = null, tint = SoccerGold)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "${career.coins}", color = SoccerGold, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                }
            }

            // Stadium Upgrade Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = DarkCard)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Stadium, contentDescription = null, tint = PitchNeon, modifier = Modifier.size(32.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(text = "Dream Arena Stadium (Lvl ${career.stadiumLevel})", color = TextWhite, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Text(text = "Capacity: ${career.stadiumLevel * 25000} fans. Increases match coin bonuses!", color = TextGray, fontSize = 12.sp)
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = onUpgradeStadium,
                        enabled = career.coins >= stadiumCost,
                        colors = ButtonDefaults.buttonColors(containerColor = PitchNeon, contentColor = DarkNavy),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(text = "UPGRADE STADIUM ($stadiumCost Coins)", fontWeight = FontWeight.Bold)
                    }
                }
            }

            // Training Center Upgrade Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = DarkCard)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.FitnessCenter, contentDescription = null, tint = SoccerGold, modifier = Modifier.size(32.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(text = "Elite Training Center (Lvl ${career.trainingLevel})", color = TextWhite, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Text(text = "Boosts all player attributes and match performance.", color = TextGray, fontSize = 12.sp)
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = onUpgradeTraining,
                        enabled = career.coins >= trainingCost,
                        colors = ButtonDefaults.buttonColors(containerColor = SoccerGold, contentColor = DarkNavy),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(text = "UPGRADE TRAINING ($trainingCost Coins)", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
