package com.zulfiqar.updatekit.api

import android.app.Activity
import com.zulfiqar.updatekit.core.UpdateController

class UpdateBuilder(
    private val activity: Activity
) {

    private var apiUrl: String = ""
    private var forceUpdate: Boolean = false

    fun apiUrl(url: String) = apply {
        this.apiUrl = url
    }

    fun forceUpdate(force: Boolean) = apply {
        this.forceUpdate = force
    }

    fun check() {
        UpdateController(activity, apiUrl, forceUpdate).checkUpdate()
    }
}