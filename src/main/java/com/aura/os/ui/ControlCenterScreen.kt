package com.aura.os.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aura.os.R
import com.aura.os.ui.theme.AURAColorScheme

private data class AuraTile(
    val id: String,
    val title: String,
    val icon: Int,
    val accent: Color
)

@Composable
fun ControlCenterScreen() {
    val tiles = remember {
        listOf(
            AuraTile("wifi", "Wi-Fi", R.drawable.ic_wifi_neon, AURAColorScheme.electricBlue),
            AuraTile("bluetooth", "Bluetooth", R.drawable.ic_bluetooth_neon, AURAColorScheme.neonCyan),
            AuraTile("mobile", "Mobile Data", R.drawable.ic_mobile_data_neon, AURAColorScheme.neonGreen),
            AuraTile("flashlight", "Flashlight", R.drawable.ic_flashlight_neon, AURAColorScheme.goldenYellow),
            AuraTile("location", "Location", R.drawable.ic_location_neon, AURAColorScheme.coralRed),
            AuraTile("airplane", "Airplane", R.drawable.ic_airplane_neon, AURAColorScheme.skyBlue),
            AuraTile("music", "Music", R.drawable.ic_music_neon, AURAColorScheme.purple),
            AuraTile("battery", "Battery", R.drawable.ic_battery_neon, AURAColorScheme.neonGreen),
            AuraTile("hotspot", "Hotspot", R.drawable.ic_hotspot_neon, AURAColorScheme.violet),
            AuraTile("record", "Screen Record", R.drawable.ic_screen_record_neon, AURAColorScheme.neonRed),
            AuraTile("dnd", "Do Not Disturb", R.drawable.ic_dnd_neon, AURAColorScheme.amber),
            AuraTile("dark", "Dark Mode", R.drawable.ic_dark_mode_neon, AURAColorScheme.skyBlue),
            AuraTile("nfc", "NFC", R.drawable.ic_nfc_neon, AURAColorScheme.coralRed),
            AuraTile("nearby", "Nearby Share", R.drawable.ic_nearby_share_neon, AURAColorScheme.neonGreen),
            AuraTile("player", "Music Player", R.drawable.ic_music_player_neon, AURAColorScheme.purple),
            AuraTile("rotate", "Auto Rotate", R.drawable.ic_auto_rotate_neon, AURAColorScheme.electricBlue)
        )
    }

    val enabled = remember {
        mutableStateMapOf<String, Boolean>().apply {
            tiles.forEach { put(it.id, it.id == "rotate") }
        }
    }

    var brightness by remember { mutableFloatStateOf(0.72f) }
    var volume by remember { mutableFloatStateOf(0.55f) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF101A2A),
                        Color(0xFF080B14),
                        Color(0xFF030409)
                    )
                )
            )
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 18.dp, vertical = 22.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = "AURA OS",
                    style = MaterialTheme.typography.displayLarge,
                    color = AURAColorScheme.electricBlue
                )
                Text(
                    text = "CONTROL CENTER",
                    color = Color(0xFF8996AA),
                    fontSize = 10.sp,
                    letterSpacing = 3.sp
                )
            }

            Surface(
                shape = CircleShape,
                color = AURAColorScheme.electricBlue.copy(alpha = 0.12f),
                modifier = Modifier
                    .size(48.dp)
                    .border(
                        1.dp,
                        AURAColorScheme.electricBlue.copy(alpha = 0.45f),
                        CircleShape
                    )
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text("A", color = AURAColorScheme.electricBlue, fontSize = 24.sp)
                }
            }
        }

        Spacer(Modifier.height(26.dp))

        Text(
            text = "Quick Controls",
            color = Color.White,
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(Modifier.height(14.dp))

        tiles.chunked(3).forEach { rowTiles ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(11.dp)
            ) {
                rowTiles.forEach { tile ->
                    AuraTileCard(
                        tile = tile,
                        active = enabled[tile.id] == true,
                        onClick = {
                            enabled[tile.id] = !(enabled[tile.id] ?: false)
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
                repeat(3 - rowTiles.size) {
                    Spacer(Modifier.weight(1f))
                }
            }
            Spacer(Modifier.height(11.dp))
        }

        Spacer(Modifier.height(16.dp))

        Text(
            text = "Device Controls",
            color = Color.White,
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(Modifier.height(12.dp))

        ControlSlider(
            title = "Brightness",
            value = brightness,
            accent = AURAColorScheme.goldenYellow,
            onValueChange = { brightness = it }
        )

        Spacer(Modifier.height(12.dp))

        ControlSlider(
            title = "Volume",
            value = volume,
            accent = AURAColorScheme.electricBlue,
            onValueChange = { volume = it }
        )

        Spacer(Modifier.height(28.dp))

        Text(
            text = "AURA OS  •  Designed to glow",
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFF66748A),
            textAlign = TextAlign.Center,
            fontSize = 11.sp,
            letterSpacing = 1.sp
        )
        Spacer(Modifier.height(12.dp))
    }
}

@Composable
private fun AuraTileCard(
    tile: AuraTile,
    active: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val background by animateColorAsState(
        targetValue = if (active) {
            tile.accent.copy(alpha = 0.20f)
        } else {
            Color(0xFF111724)
        },
        label = "tileBackground"
    )

    val scale by animateFloatAsState(
        targetValue = if (active) 1.025f else 1f,
        label = "tileScale"
    )

    Column(
        modifier = modifier
            .height(112.dp)
            .scale(scale)
            .shadow(
                elevation = if (active) 12.dp else 3.dp,
                shape = RoundedCornerShape(20.dp),
                ambientColor = tile.accent.copy(alpha = 0.25f),
                spotColor = tile.accent.copy(alpha = 0.25f)
            )
            .background(background, RoundedCornerShape(20.dp))
            .border(
                width = 1.dp,
                color = tile.accent.copy(alpha = if (active) 0.75f else 0.18f),
                shape = RoundedCornerShape(20.dp)
            )
            .clickable(onClick = onClick)
            .padding(9.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = tile.icon),
            contentDescription = tile.title,
            modifier = Modifier.size(31.dp)
        )

        Spacer(Modifier.height(10.dp))

        Text(
            text = tile.title,
            color = if (active) tile.accent else Color(0xFFD5DCE8),
            fontSize = 10.sp,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.Center,
            maxLines = 2
        )

        Spacer(Modifier.height(5.dp))

        Box(
            modifier = Modifier
                .width(18.dp)
                .height(3.dp)
                .background(
                    if (active) tile.accent else Color(0xFF3B4658),
                    CircleShape
                )
        )
    }
}

@Composable
private fun ControlSlider(
    title: String,
    value: Float,
    accent: Color,
    onValueChange: (Float) -> Unit
) {
    Surface(
        color = Color(0xFF111724),
        shape = RoundedCornerShape(18.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, accent.copy(alpha = 0.20f), RoundedCornerShape(18.dp))
    ) {
        Column(Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(title, color = Color.White, fontSize = 13.sp)
                Text(
                    "${(value * 100).toInt()}%",
                    color = accent,
                    fontSize = 12.sp
                )
            }

            Slider(
                value = value,
                onValueChange = onValueChange,
                colors = androidx.compose.material3.SliderDefaults.colors(
                    thumbColor = accent,
                    activeTrackColor = accent,
                    inactiveTrackColor = accent.copy(alpha = 0.18f)
                )
            )
        }
    }
}
