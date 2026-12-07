package com.aura.os.services
import android.provider.Settings

class AirplaneModeTileService : AuraSettingsTileService() {
    override val settingsAction = Settings.ACTION_AIRPLANE_MODE_SETTINGS
    override val tileLabel = "Airplane Mode Settings"
}
