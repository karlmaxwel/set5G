package com.example.set5g

import android.app.Activity
import android.content.ComponentName
import android.content.Intent
import android.os.Bundle
import android.widget.Toast

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val mainIntent = Intent().apply {
            component = ComponentName("com.android.settings", "com.android.settings.RadioInfo")
            addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION)
        }

        try {
            startActivity(mainIntent)
        } catch (_: Exception) {
            val fallbackIntent = Intent().apply {
                component = ComponentName("com.android.phone", "com.android.phone.settings.RadioInfo")
                addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION)
            }
            try {
                startActivity(fallbackIntent)
            } catch (_: Exception) {
                // Using hardcoded string to avoid resource dependency if possible, 
                // but we have strings.xml, so let's use it for better practice unless user wants total removal.
                Toast.makeText(this, "Not supported", Toast.LENGTH_SHORT).show()
            }
        }

        finish()
        if (android.os.Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(OVERRIDE_TRANSITION_CLOSE, 0, 0)
        } else {
            @Suppress("DEPRECATION")
            overridePendingTransition(0, 0)
        }
    }
}