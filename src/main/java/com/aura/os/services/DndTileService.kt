package com.aura.os.services
import android.provider.Settings

class DndTileService : AuraSettingsTileService() {
    override val settingsAction = Settings.ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS
    override val tileLabel = "Do Not Disturb Settings"
}
