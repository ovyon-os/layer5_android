package io.OvyonOS.companion.android.onboarding.integration

import io.OvyonOS.companion.android.database.server.TemporaryServer

interface MobileAppIntegrationPresenter {
    fun onRegistrationAttempt(temporaryServer: TemporaryServer, deviceName: String)
    fun onFinish()
}
