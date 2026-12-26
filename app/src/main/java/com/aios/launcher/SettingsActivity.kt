package com.aios.launcher

import android.app.Activity
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.widget.*

class SettingsActivity : Activity() {
    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()
    private fun glass() = GradientDrawable(GradientDrawable.Orientation.TL_BR,
        intArrayOf(Color.argb(48, 190, 229, 255), Color.argb(17, 90, 140, 190))).apply {
        cornerRadius = dp(22).toFloat()
        setStroke(dp(1), Color.argb(75, 220, 242, 255))
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(7, 13, 25)
        window.navigationBarColor = Color.rgb(7, 13, 25)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(28), dp(20), dp(20))
            background = GradientDrawable(GradientDrawable.Orientation.TL_BR,
                intArrayOf(Color.rgb(10, 20, 37), Color.rgb(5, 9, 18)))
        }
        setContentView(root)
        val title = TextView(this).apply {
            text = "‹     AI OS Settings"
            textSize = 24f
            setTextColor(Color.WHITE)
            setOnClickListener { finish() }
        }
        root.addView(title, LinearLayout.LayoutParams(-1, dp(58)))
        root.addView(TextView(this).apply {
            text = "Personalise your experience"
            textSize = 13f
            setTextColor(Color.rgb(166, 222, 255))
        })
        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        scroll.addView(content)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        val groups = listOf(
            "APPEARANCE" to listOf("Liquid Glass", "Wallpaper", "Icon style", "Animation intensity"),
            "HOME SCREEN" to listOf("App drawer", "Search", "Home screen layout"),
            "DEVICE SHORTCUTS" to listOf("Open Android Wi-Fi settings", "Open Android display settings", "Open Android battery settings"),
            "ABOUT" to listOf("AI OS 0.1.0", "Built for Realme 5 · Android 10")
        )
        groups.forEach { (heading, items) ->
            val h = TextView(this).apply {
                text = heading
                textSize = 11f
                letterSpacing = .13f
                setTextColor(Color.rgb(166, 222, 255))
                setPadding(2, dp(22), 0, dp(8))
            }
            content.addView(h)
            items.forEach { label ->
                val row = TextView(this).apply {
                    text = "$label     ›"
                    textSize = 15f
                    setTextColor(Color.WHITE)
                    gravity = Gravity.CENTER_VERTICAL
                    setPadding(dp(16), 0, dp(16), 0)
                    background = glass()
                    setOnClickListener {
                        val action = when (label) {
                            "Open Android Wi-Fi settings" -> android.provider.Settings.ACTION_WIFI_SETTINGS
                            "Open Android display settings" -> android.provider.Settings.ACTION_DISPLAY_SETTINGS
                            "Open Android battery settings" -> android.provider.Settings.ACTION_BATTERY_SAVER_SETTINGS
                            else -> null
                        }
                        if (action != null) startActivity(android.content.Intent(action))
                        else Toast.makeText(this@SettingsActivity, "$label customization is coming in a future update.", Toast.LENGTH_SHORT).show()
                    }
                }
                val p = LinearLayout.LayoutParams(-1, dp(58))
                p.setMargins(0, dp(4), 0, dp(4))
                content.addView(row, p)
            }
        }
    }
}
