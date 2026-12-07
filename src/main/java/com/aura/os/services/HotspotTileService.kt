package com.aura.os.services
import android.provider.Settings

class HotspotTileService : AuraSettingsTileService() {
    override val settingsAction = Settings.ACTION_WIRELESS_SETTINGS
    override val tileLabel = "Hotspot Settings"
}
