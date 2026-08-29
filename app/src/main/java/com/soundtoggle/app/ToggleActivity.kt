package com.soundtoggle.app

import android.app.Activity
import android.app.NotificationManager
import android.content.Intent
import android.media.AudioManager
import android.os.Bundle
import android.provider.Settings
import android.widget.Toast

class ToggleActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val notificationManager =
            getSystemService(NOTIFICATION_SERVICE) as NotificationManager

        if (!notificationManager.isNotificationPolicyAccessGranted) {
            Toast.makeText(
                this,
                "One-time setup: turn on 'Do Not Disturb access' for Sound Toggle, then tap the icon again.",
                Toast.LENGTH_LONG
            ).show()
            val intent = Intent(Settings.ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS)
            startActivity(intent)
            finish()
            return
        }

        val audioManager = getSystemService(AUDIO_SERVICE) as AudioManager

        val newMode: Int
        val label: String

        when (audioManager.ringerMode) {
            AudioManager.RINGER_MODE_NORMAL -> {
                newMode = AudioManager.RINGER_MODE_VIBRATE
                label = "Vibrate"
            }
            AudioManager.RINGER_MODE_VIBRATE -> {
                newMode = AudioManager.RINGER_MODE_SILENT
                label = "Silent"
            }
            else -> {
                newMode = AudioManager.RINGER_MODE_NORMAL
                label = "Ring"
            }
        }

        try {
            audioManager.ringerMode = newMode
            Toast.makeText(this, "Sound profile: $label", Toast.LENGTH_SHORT).show()
        } catch (e: SecurityException) {
            Toast.makeText(
                this,
                "Couldn't change sound mode. Please re-grant Do Not Disturb access.",
                Toast.LENGTH_LONG
            ).show()
        }

        finish()
    }
}
