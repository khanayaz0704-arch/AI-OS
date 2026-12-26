package com.aios.launcher

import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {
    private val bg = Color.rgb(7, 13, 25)
    private val ice = Color.rgb(166, 222, 255)
    private lateinit var root: LinearLayout
    private lateinit var appGrid: GridLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        window.decorView.systemUiVisibility = 0
        showHome()
    }

    private fun glass(radius: Float = 28f): GradientDrawable =
        GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            intArrayOf(Color.argb(43, 205, 237, 255), Color.argb(15, 105, 160, 210))
        ).apply {
            cornerRadius = radius
            setStroke(dp(1), Color.argb(75, 220, 242, 255))
        }

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    private fun text(value: String, size: Float, color: Int = Color.WHITE, bold: Boolean = false): TextView =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(typeface, Typeface.BOLD)
            gravity = Gravity.CENTER_VERTICAL
        }

    private fun showHome() {
        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(28), dp(20), dp(16))
            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(Color.rgb(10, 20, 37), Color.rgb(5, 9, 18), Color.rgb(15, 34, 54))
            )
        }
        setContentView(root)

        val top = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        top.addView(text("AI OS", 17f, ice, true), LinearLayout.LayoutParams(0, dp(40), 1f))
        val settings = TextView(this).apply {
            text = "⚙"
            textSize = 25f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            background = glass(50f)
            setOnClickListener { startActivity(Intent(this@MainActivity, SettingsActivity::class.java)) }
        }
        top.addView(settings, LinearLayout.LayoutParams(dp(46), dp(46)))
        root.addView(top)

        val clock = android.widget.TextClock(this).apply {
            format24Hour = "HH:mm"
            format12Hour = "h:mm"
            textSize = 54f
            setTextColor(Color.WHITE)
            setTypeface(typeface, android.graphics.Typeface.BOLD)
            gravity = Gravity.CENTER
            setPadding(0, dp(40), 0, 0)
        }
        root.addView(clock, LinearLayout.LayoutParams(-1, dp(78)))
        root.addView(text("SATURDAY  •  REALME 5 EDITION", 10f, ice, true).apply {
            gravity = Gravity.CENTER
            letterSpacing = 0.16f
        }, LinearLayout.LayoutParams(-1, dp(25)))

        val search = TextView(this).apply {
            text = "⌕     Search apps"
            textSize = 15f
            setTextColor(Color.rgb(213, 231, 246))
            setPadding(dp(18), 0, dp(18), 0)
            background = glass(40f)
        }
        val searchParams = LinearLayout.LayoutParams(-1, dp(52))
        searchParams.setMargins(0, dp(26), 0, dp(18))
        root.addView(search, searchParams)
        search.setOnClickListener { showAppDrawer() }

        root.addView(text("YOUR SPACE", 11f, ice, true).apply { letterSpacing = 0.15f })
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(16), dp(18), dp(16))
            background = glass(24f)
        }
        card.addView(text("A calmer kind of technology", 19f, Color.WHITE, true))
        card.addView(text("Liquid glass. Midnight depth. Made for your device.", 12f, Color.rgb(180, 203, 224)))
        val cp = LinearLayout.LayoutParams(-1, dp(100))
        cp.setMargins(0, dp(10), 0, dp(22))
        root.addView(card, cp)

        root.addView(text("FAVOURITES", 11f, ice, true))
        appGrid = GridLayout(this).apply { columnCount = 4 }
        root.addView(appGrid, LinearLayout.LayoutParams(-1, 0, 1f))
        addFavouriteApps()

        val drawerButton = TextView(this).apply {
            text = "  ◉     OPEN APP LIBRARY     ◉  "
            textSize = 12f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            background = glass(40f)
            setOnClickListener { showAppDrawer() }
        }
        root.addView(drawerButton, LinearLayout.LayoutParams(-1, dp(52)))
    }

    private fun addFavouriteApps() {
        val apps = getLaunchableApps().take(8)
        appGrid.removeAllViews()
        apps.forEach { info ->
            val item = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                setPadding(dp(3), dp(8), dp(3), dp(8))
                setOnClickListener {
                    packageManager.getLaunchIntentForPackage(info.activityInfo.packageName)?.let { startActivity(it) }
                }
            }
            val icon = ImageView(this).apply {
                setImageDrawable(info.loadIcon(packageManager))
                scaleType = ImageView.ScaleType.FIT_CENTER
            }
            item.addView(icon, LinearLayout.LayoutParams(dp(42), dp(42)))
            item.addView(text(info.loadLabel(packageManager).toString(), 10f, Color.WHITE).apply {
                gravity = Gravity.CENTER
                maxLines = 1
                ellipsize = android.text.TextUtils.TruncateAt.END
            }, LinearLayout.LayoutParams(-1, dp(28)))
            appGrid.addView(item, GridLayout.LayoutParams().apply {
                width = 0
                height = dp(82)
                columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
            })
        }
    }

    private fun getLaunchableApps() = packageManager.queryIntentActivities(
        Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER), PackageManager.MATCH_DEFAULT_ONLY
    ).sortedBy { it.loadLabel(packageManager).toString().lowercase() }

    private fun showAppDrawer() {
        val apps = getLaunchableApps()
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(26), dp(20), dp(16))
            background = GradientDrawable(GradientDrawable.Orientation.TL_BR,
                intArrayOf(Color.rgb(10, 20, 37), Color.rgb(5, 9, 18)))
        }
        setContentView(page)
        val header = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL }
        val back = TextView(this).apply {
            text = "‹"
            textSize = 34f
            setTextColor(Color.WHITE)
            setOnClickListener { showHome() }
        }
        header.addView(back, LinearLayout.LayoutParams(dp(44), dp(48)))
        header.addView(text("App Library", 23f, Color.WHITE, true))
        page.addView(header)

        val input = EditText(this).apply {
            hint = "Search installed apps"
            setHintTextColor(Color.LTGRAY)
            setTextColor(Color.WHITE)
            textSize = 15f
            setSingleLine(true)
            background = glass(35f)
            setPadding(dp(16), 0, dp(16), 0)
        }
        val ip = LinearLayout.LayoutParams(-1, dp(50))
        ip.setMargins(0, dp(18), 0, dp(12))
        page.addView(input, ip)

        val scroll = ScrollView(this)
        val list = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        scroll.addView(list)
        page.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        fun populate(query: String) {
            list.removeAllViews()
            apps.filter { it.loadLabel(packageManager).toString().contains(query, true) }.forEach { info ->
                val row = LinearLayout(this).apply {
                    orientation = LinearLayout.HORIZONTAL
                    gravity = Gravity.CENTER_VERTICAL
                    setPadding(dp(8), dp(8), dp(8), dp(8))
                    background = glass(18f)
                    val icon = ImageView(this@MainActivity).apply { setImageDrawable(info.loadIcon(packageManager)) }
                    addView(icon, LinearLayout.LayoutParams(dp(38), dp(38)))
                    addView(text(info.loadLabel(packageManager).toString(), 15f).apply {
                        setPadding(dp(14), 0, 0, 0)
                    }, LinearLayout.LayoutParams(0, dp(44), 1f))
                    setOnClickListener {
                        packageManager.getLaunchIntentForPackage(info.activityInfo.packageName)?.let { startActivity(it) }
                    }
                }
                val p = LinearLayout.LayoutParams(-1, dp(60))
                p.setMargins(0, dp(4), 0, dp(4))
                list.addView(row, p)
            }
        }
        populate("")
        input.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) { populate(s?.toString() ?: "") }
            override fun afterTextChanged(s: android.text.Editable?) {}
        })
    }
}
