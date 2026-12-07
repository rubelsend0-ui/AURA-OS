package com.aura.os.services

import android.content.Intent
import com.aura.os.ui.MusicPlayerActivity

class MusicTileService : AuraSettingsTileService() {
    override val tileLabel = "AURA Music Player"

    override fun launchTarget() {
        val intent = Intent(this, MusicPlayerActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        startActivityAndCollapse(intent)
    }
}
