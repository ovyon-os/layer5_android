package io.OvyonOS.companion.android.onboarding.locationsharing

import androidx.compose.runtime.Composable
import com.android.tools.screenshot.PreviewTest
import io.OvyonOS.companion.android.common.compose.theme.HAThemeForPreview
import io.OvyonOS.companion.android.util.compose.HAPreviews

class LocationSharingScreenshotTest {

    @PreviewTest
    @HAPreviews
    @Composable
    fun `LocationSharing empty`() {
        HAThemeForPreview {
            LocationSharingScreen(
                onHelpClick = {},
                onGoToNextScreen = {},
                onLocationSharingResponse = {},
            )
        }
    }
}
