package com.zulfiqar.updatekit.utils

import android.content.Context
import com.zulfiqar.updatekit.model.UpdateStatus

object VersionUtils {

    fun getAppVersion(context: Context): String {
        return context.packageManager
            .getPackageInfo(context.packageName, 0)
            .versionName
            ?: "1.0.0"
    }

    fun compareVersions(
        current: String,
        latest: String,
        minimum: String
    ): UpdateStatus {

        fun toInt(v: String) =
            v.split(".").joinToString("") { it.padStart(2, '0') }.toInt()

        val currentV = toInt(current)
        val latestV = toInt(latest)
        val minV = toInt(minimum)

        return when {
            currentV >= latestV -> UpdateStatus.UP_TO_DATE
            currentV < minV -> UpdateStatus.FORCE_UPDATE
            else -> UpdateStatus.OPTIONAL_UPDATE
        }
    }
}