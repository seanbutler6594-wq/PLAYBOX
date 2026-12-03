package com.playbox.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PlayboxApp() }
    }
}

@Composable
fun PlayboxApp() {
    var page by remember { mutableStateOf("HOME") }

    val games = listOf(
        "ANDROID GAMES",
        "STEAM LINK",
        "XBOX",
        "PLAYSTATION",
        "RETRO GAMES",
        "CONTROLLER"
    )

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF090B16))
                .padding(20.dp)
        ) {
            Text(
                "PLAYBOX",
                color = Color(0xFF42E8FF),
                fontSize = 34.sp,
                fontWeight = FontWeight.Black
            )

            Text(
                "YOUR GAMING HUB",
                color = Color.LightGray,
                fontSize = 12.sp
            )

            Spacer(Modifier.height(25.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("HOME", "LIBRARY", "SETTINGS").forEach {
                    Button(onClick = { page = it }) {
                        Text(it)
                    }
                }
            }

            Spacer(Modifier.height(25.dp))

            Text(
                page,
                color = Color.White,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(15.dp))

            if (page == "HOME" || page == "LIBRARY") {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(games) { game ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(125.dp)
                                .clickable { page = game },
                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFF191F35)
                            ),
                            shape = RoundedCornerShape(18.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(12.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    game,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            } else {
                Text(
                    "$page\n\nComing soon to PLAYBOX!",
                    color = Color.White,
                    fontSize = 18.sp
                )
            }
        }
    }
}
