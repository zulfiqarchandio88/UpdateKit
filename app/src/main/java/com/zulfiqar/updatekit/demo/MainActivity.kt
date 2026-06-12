package com.zulfiqar.updatekit.demo

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.zulfiqar.updatekit.api.UpdateKit

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        UpdateKit.builder(this)
            .apiUrl("https://example.com/version")
            .forceUpdate(false)
            .check()
    }
}