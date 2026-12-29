
package com.arrowgo.aiplayer

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.provider.Settings
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private lateinit var statusText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
        }

        val title = TextView(this).apply {
            text = "ARROW GO AI PLAYER"
            textSize = 26f
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "AI Puzzle Assistant"
            textSize = 16f
            gravity = Gravity.CENTER
        }

        statusText = TextView(this).apply {
            text = "Status: Ready"
            textSize = 17f
            gravity = Gravity.CENTER
        }

        val manualButton = Button(this).apply {
            text = "MANUAL SOLVER"
            setOnClickListener {
                statusText.text =
                    "Manual mode selected. Solver integration is pending."
            }
        }

        val autoButton = Button(this).apply {
            text = "AUTO PLAY"
            setOnClickListener {
                statusText.text =
                    "Auto mode selected. Screen recognition is pending."
            }
        }

        val accessibilityButton = Button(this).apply {
            text = "ENABLE ACCESSIBILITY"
            setOnClickListener {
                startActivity(
                    Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
                )
            }
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(statusText)
        layout.addView(manualButton)
        layout.addView(autoButton)
        layout.addView(accessibilityButton)

        setContentView(layout)
    }
}
