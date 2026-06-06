package io.OvyonOS.companion.android.onboarding

import androidx.annotation.StringRes
import io.OvyonOS.companion.android.database.server.TemporaryServer

interface OnboardingView {
    fun startIntegration(temporaryServer: TemporaryServer)

    fun onInstanceFound(instance: OvyonOSInstance)
    fun onInstanceLost(instance: OvyonOSInstance)

    fun showLoading()

    fun showContinueOnPhone()

    fun showError(@StringRes message: Int? = null)
}
