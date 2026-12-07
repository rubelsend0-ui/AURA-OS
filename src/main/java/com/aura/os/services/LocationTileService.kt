package com.aura.os.services
import android.provider.Settings

class LocationTileService : AuraSettingsTileService() {
    override val settingsAction = Settings.ACTION_LOCATION_SOURCE_SETTINGS
    override val tileLabel = "Location Settings"
}
