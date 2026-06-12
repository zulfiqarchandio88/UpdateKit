package com.zulfiqar.updatekit.core

import android.app.Activity
import com.zulfiqar.updatekit.model.UpdateInfo
import com.zulfiqar.updatekit.model.UpdateStatus
import com.zulfiqar.updatekit.utils.VersionUtils
import com.zulfiqar.updatekit.ui.UpdateDialog

class UpdateController(
    private val activity: Activity,
    private val apiUrl: String = "",
    private val forceUpdate: Boolean = false
) {

    fun checkUpdate() {

        // 🔥 v1: Fake server response (no backend yet)
        val serverResponse = UpdateInfo(
            latestVersion = "2.0.0",
            minimumVersion = "1.5.0",
            forceUpdate = forceUpdate,
            playStoreUrl = "https://play.google.com/store/apps/details?id=${activity.packageName}",
            releaseNotes = listOf(
                "Bug fixes",
                "Performance improvements"
            )
        )

        val currentVersion = VersionUtils.getAppVersion(activity)

        val status = VersionUtils.compareVersions(
            currentVersion,
            serverResponse.latestVersion,
            serverResponse.minimumVersion
        )

        when (status) {
            UpdateStatus.UP_TO_DATE -> {
                // do nothing
            }

            UpdateStatus.OPTIONAL_UPDATE -> {
                UpdateDialog.show(activity, serverResponse, false)
            }

            UpdateStatus.FORCE_UPDATE -> {
                UpdateDialog.show(activity, serverResponse, true)
            }
        }
    }
}