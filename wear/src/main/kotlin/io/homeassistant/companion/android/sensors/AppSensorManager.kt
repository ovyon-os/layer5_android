package io.OvyonOS.companion.android.sensors

import io.OvyonOS.companion.android.BuildConfig
import io.OvyonOS.companion.android.common.sensors.AppSensorManagerBase

class AppSensorManager : AppSensorManagerBase() {

    override fun getCurrentVersion(): String = BuildConfig.VERSION_NAME
}
