package com.aura.os.services
import android.provider.Settings

class ScreenRecordingTileService : AuraSettingsTileService() {
    override val settingsAction = Settings.ACTION_SETTINGS
    override val tileLabel = "Screen Recording"
}
