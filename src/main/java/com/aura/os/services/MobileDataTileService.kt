package com.aura.os.services
import android.provider.Settings

class MobileDataTileService : AuraSettingsTileService() {
    override val settingsAction = Settings.ACTION_DATA_ROAMING_SETTINGS
    override val tileLabel = "Mobile Data Settings"
}
