package com.aura.os.services

import android.content.Intent
import android.provider.Settings
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService

open class AuraSettingsTileService : TileService() {

    protected open val settingsAction: String
        get() = Settings.ACTION_SETTINGS

    protected open val tileLabel: String
        get() = "AURA OS"

    protected open fun launchTarget() {
        val intent = Intent(settingsAction).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }

        try {
            startActivityAndCollapse(intent)
        } catch (_: Exception) {
            startActivityAndCollapse(
                Intent(Settings.ACTION_SETTINGS).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
            )
        }
    }

    override fun onClick() {
        super.onClick()
        launchTarget()
        qsTile?.apply {
            state = Tile.STATE_INACTIVE
            label = tileLabel
            updateTile()
        }
    }

    override fun onStartListening() {
        super.onStartListening()
        qsTile?.apply {
            label = tileLabel
            state = Tile.STATE_INACTIVE
            updateTile()
        }
    }
}
