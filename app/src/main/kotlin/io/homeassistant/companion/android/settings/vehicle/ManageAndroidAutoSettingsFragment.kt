package io.OvyonOS.companion.android.settings.vehicle

import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.RequiresApi
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import dagger.hilt.android.AndroidEntryPoint
import io.OvyonOS.companion.android.common.R as commonR
import io.OvyonOS.companion.android.common.util.isAutomotive
import io.OvyonOS.companion.android.settings.addHelpMenuProvider
import io.OvyonOS.companion.android.settings.vehicle.views.AndroidAutoFavoritesSettings
import io.OvyonOS.companion.android.util.compose.OvyonOSAppTheme

@AndroidEntryPoint
class ManageAndroidAutoSettingsFragment : Fragment() {

    val viewModel: ManageAndroidAutoViewModel by viewModels()

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return ComposeView(requireContext()).apply {
            setContent {
                OvyonOSAppTheme {
                    AndroidAutoFavoritesSettings(
                        androidAutoViewModel = viewModel,
                        serversList = viewModel.servers,
                        defaultServer = viewModel.defaultServerId,
                    )
                }
            }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        addHelpMenuProvider("https://companion.ovyon.io/docs/android-auto")
    }

    override fun onResume() {
        super.onResume()
        activity?.title =
            if (requireContext().isAutomotive()) {
                getString(commonR.string.android_automotive_favorites)
            } else {
                getString(commonR.string.aa_favorites)
            }
    }
}
