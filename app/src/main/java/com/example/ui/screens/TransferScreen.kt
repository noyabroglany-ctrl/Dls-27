package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.CareerState
import com.example.model.Player
import com.example.model.Screen
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransferScreen(
    career: CareerState,
    onNavigate: (Screen) -> Unit,
    onBuyPlayer: (Player) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Transfer Market 2027", color = TextWhite) },
                navigationIcon = {
                    IconButton(onClick = { onNavigate(Screen.Home) }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = TextWhite)
                    }
                },
                actions = {
                    Row(
                        modifier = Modifier.padding(end = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.MonetizationOn, contentDescription = null, tint = SoccerGold)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(text = "${career.coins}", color = SoccerGold, fontWeight = FontWeight.Bold)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DarkSurface)
            )
        },
        containerColor = DarkNavy
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(text = "Available World Superstars", color = SoccerGold, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = "Sign top tier talent to strengthen your Dream League squad!", color = TextGray, fontSize = 12.sp)
                Spacer(modifier = Modifier.height(8.dp))
            }
            if (career.transferMarket.isEmpty()) {
                item {
                    Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                        Text(text = "Transfer market is currently sold out! Check back next season.", color = TextGray)
                    }
                }
            } else {
                items(career.transferMarket) { player ->
                    TransferPlayerCard(player = player, canAfford = career.coins >= player.price) {
                        onBuyPlayer(player)
                    }
                }
            }
        }
    }
}

@Composable
fun TransferPlayerCard(player: Player, canAfford: Boolean, onBuy: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = DarkCard)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = PitchGreen,
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(text = "${player.rating}", color = SoccerGold, fontWeight = FontWeight.Black, fontSize = 16.sp)
                    }
                }
                Column {
                    Text(text = player.name, color = TextWhite, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text(text = "Pos: ${player.position} | SPD:${player.speed} SHT:${player.shooting}", color = TextGray, fontSize = 11.sp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.MonetizationOn, contentDescription = null, tint = SoccerGold, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(2.dp))
                        Text(text = "${player.price}", color = SoccerGold, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }
                }
            }
            Button(
                onClick = onBuy,
                enabled = canAfford,
                colors = ButtonDefaults.buttonColors(
                    containerColor = PitchNeon,
                    contentColor = DarkNavy,
                    disabledContainerColor = DarkSurface,
                    disabledContentColor = TextGray
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(text = "SIGN", fontWeight = FontWeight.Bold)
            }
        }
    }
}
