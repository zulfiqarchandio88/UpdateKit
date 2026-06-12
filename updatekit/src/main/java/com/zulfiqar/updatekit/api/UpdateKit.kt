package com.zulfiqar.updatekit.api

import android.app.Activity
import com.zulfiqar.updatekit.core.UpdateController

object UpdateKit {

    fun check(activity: Activity) {
        UpdateController(activity).checkUpdate()
    }

    fun builder(activity: Activity): UpdateBuilder {
        return UpdateBuilder(activity)
    }
}