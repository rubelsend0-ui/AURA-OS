package com.aura.os.services
import android.provider.Settings

class BatterySaverTileService : AuraSettingsTileService() {
    override val settingsAction = Settings.ACTION_BATTERY_SAVER_SETTINGS
    override val tileLabel = "Battery Saver Settings"
}
