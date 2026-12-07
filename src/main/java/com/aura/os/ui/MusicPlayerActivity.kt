package com.aura.os.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aura.os.ui.theme.AURAColorScheme
import com.aura.os.ui.theme.AURATheme

class MusicPlayerActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AURATheme {
                MusicPlayerScreen()
            }
        }
    }
}

@Composable
fun MusicPlayerScreen() {
    var isPlaying by remember { mutableStateOf(false) }
    var progress by remember { mutableFloatStateOf(0.35f) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF17152D), Color(0xFF070911), Color.Black)
                )
            )
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "AURA PLAYER",
            color = AURAColorScheme.electricBlue,
            fontSize = 25.sp
        )

        Spacer(Modifier.height(36.dp))

        Box(
            modifier = Modifier
                .size(250.dp)
                .background(
                    Brush.linearGradient(
                        listOf(
                            AURAColorScheme.purple,
                            AURAColorScheme.electricBlue,
                            Color(0xFF111827)
                        )
                    ),
                    RoundedCornerShape(35.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text("♫", color = Color.White, fontSize = 100.sp)
        }

        Spacer(Modifier.height(32.dp))

        Text("Your Music", color = Color.White, fontSize = 23.sp)
        Text("Choose music from your device", color = Color.LightGray, fontSize = 13.sp)

        Spacer(Modifier.height(20.dp))

        Slider(
            value = progress,
            onValueChange = { progress = it },
            colors = SliderDefaults.colors(
                thumbColor = AURAColorScheme.electricBlue,
                activeTrackColor = AURAColorScheme.electricBlue
            )
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = { }) {
                Text("Previous", color = Color.White)
            }

            FilledIconButton(
                onClick = { isPlaying = !isPlaying },
                modifier = Modifier.size(72.dp),
                shape = CircleShape,
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = AURAColorScheme.electricBlue
                )
            ) {
                Text(
                    if (isPlaying) "Ⅱ" else "▶",
                    color = Color.Black,
                    fontSize = 25.sp
                )
            }

            TextButton(onClick = { }) {
                Text("Next", color = Color.White)
            }
        }

        Spacer(Modifier.height(24.dp))

        Text(
            "Local music playback integration pending",
            color = Color.Gray,
            fontSize = 11.sp
        )
    }
}
