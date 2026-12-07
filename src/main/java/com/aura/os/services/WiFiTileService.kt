package com.aura.os.services
import android.provider.Settings

class WiFiTileService : AuraSettingsTileService() {
    override val settingsAction = Settings.ACTION_WIFI_SETTINGS
    override val tileLabel = "Wi-Fi Settings"
}
