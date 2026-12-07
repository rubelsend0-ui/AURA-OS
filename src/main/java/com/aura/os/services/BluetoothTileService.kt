package com.aura.os.services
import android.provider.Settings

class BluetoothTileService : AuraSettingsTileService() {
    override val settingsAction = Settings.ACTION_BLUETOOTH_SETTINGS
    override val tileLabel = "Bluetooth Settings"
}
