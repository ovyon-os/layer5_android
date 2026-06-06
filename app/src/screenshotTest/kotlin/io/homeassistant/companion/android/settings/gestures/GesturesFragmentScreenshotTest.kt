package io.OvyonOS.companion.android.settings.gestures

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.android.tools.screenshot.PreviewTest
import io.OvyonOS.companion.android.common.util.GestureAction
import io.OvyonOS.companion.android.common.util.HAGesture
import io.OvyonOS.companion.android.settings.gestures.views.GestureActionsView
import io.OvyonOS.companion.android.settings.gestures.views.GesturesListView
import io.OvyonOS.companion.android.util.compose.OvyonOSAppTheme

class GesturesFragmentScreenshotTest {

    @PreviewTest
    @Preview
    @Composable
    fun `Gestures list with no action for each gesture`() {
        OvyonOSAppTheme {
            GesturesListView(
                gestureActions = HAGesture.entries.associateWith { GestureAction.NONE },
                onGestureClicked = { _ -> },
            )
        }
    }

    @PreviewTest
    @Preview
    @Composable
    fun `Gesture actions with search entities selected`() {
        OvyonOSAppTheme {
            GestureActionsView(
                selectedAction = GestureAction.QUICKBAR_DEFAULT,
                onActionClicked = {},
            )
        }
    }
}
