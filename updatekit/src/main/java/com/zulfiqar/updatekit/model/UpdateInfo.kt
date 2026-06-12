package com.zulfiqar.updatekit.model

data class UpdateInfo(
    val latestVersion: String,
    val minimumVersion: String,
    val forceUpdate: Boolean,
    val playStoreUrl: String,
    val releaseNotes: List<String>
)