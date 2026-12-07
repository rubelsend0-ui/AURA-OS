package com.aura.os.preferences

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.auraDataStore by preferencesDataStore(
    name = "aura_preferences"
)

object PreferencesKeys {
    val neonAccentColor = stringPreferencesKey("neon_accent_color")
    val tileOrder = stringPreferencesKey("tile_order")
    val tileSize = intPreferencesKey("tile_size")
    val backgroundOpacity = floatPreferencesKey("background_opacity")
    val blurIntensity = floatPreferencesKey("blur_intensity")
    val glowIntensity = floatPreferencesKey("glow_intensity")
    val fontSize = intPreferencesKey("font_size")
    val animationSpeed = stringPreferencesKey("animation_speed")
    val gridLayout = stringPreferencesKey("grid_layout")
    val showFloating = booleanPreferencesKey("show_floating")
}

fun accentColorFlow(context: Context): Flow<String> =
    context.auraDataStore.data.map {
        it[PreferencesKeys.neonAccentColor] ?: "electric_blue"
    }

fun tileSizeFlow(context: Context): Flow<Int> =
    context.auraDataStore.data.map {
        it[PreferencesKeys.tileSize] ?: 56
    }

fun glowIntensityFlow(context: Context): Flow<Float> =
    context.auraDataStore.data.map {
        it[PreferencesKeys.glowIntensity] ?: 1.0f
    }

suspend fun saveNeonAccentColor(context: Context, color: String) {
    context.auraDataStore.edit {
        it[PreferencesKeys.neonAccentColor] = color
    }
}

suspend fun saveTileSize(context: Context, size: Int) {
    context.auraDataStore.edit {
        it[PreferencesKeys.tileSize] = size
    }
}

suspend fun saveGlowIntensity(context: Context, intensity: Float) {
    context.auraDataStore.edit {
        it[PreferencesKeys.glowIntensity] = intensity
    }
}
