package com.aura.os.services
import android.provider.Settings

class DarkModeTileService : AuraSettingsTileService() {
    override val settingsAction = Settings.ACTION_DISPLAY_SETTINGS
    override val tileLabel = "Display Settings"
}
