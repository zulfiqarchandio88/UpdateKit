package com.zulfiqar.updatekit.ui

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.zulfiqar.updatekit.databinding.DialogUpdateBinding
import com.zulfiqar.updatekit.model.UpdateInfo

object UpdateDialog {

    fun show(
        activity: Activity,
        info: UpdateInfo,
        force: Boolean
    ) {

        val dialog = BottomSheetDialog(activity)
        val binding = DialogUpdateBinding.inflate(LayoutInflater.from(activity))

        dialog.setContentView(binding.root)

        // UI
        binding.tvVersion.text = "Version ${info.latestVersion}"

        binding.tvChangelog.text =
            info.releaseNotes.joinToString("\n") { "• $it" }

        // Update click
        binding.btnUpdate.setOnClickListener {
            openPlayStore(activity, info.playStoreUrl)
            dialog.dismiss()
        }

        // Later button
        if (force) {
            binding.btnLater.text = "Required Update"
            binding.btnLater.isEnabled = false
        } else {
            binding.btnLater.setOnClickListener {
                dialog.dismiss()
            }
        }

        dialog.setCancelable(!force)
        dialog.show()
    }

    private fun openPlayStore(activity: Activity, url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        activity.startActivity(intent)
    }
}