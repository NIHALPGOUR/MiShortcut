
package com.nihal.mipictureshortcut

import android.app.Activity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.content.Intent
import android.content.ComponentName
import android.graphics.PixelFormat
import android.provider.Settings
import android.net.Uri
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable

class MainActivity : Activity() {

    private var windowManager: WindowManager? = null
    private var menuView: View? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (!Settings.canDrawOverlays(this)) {
            startActivity(
                Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")
                )
            )
            finish()
            return
        }

        val prefs = getSharedPreferences("MiShortcutPrefs", MODE_PRIVATE)
        val firstLaunch = prefs.getBoolean("welcome_shown", false)

        if (!firstLaunch) {
            showWelcomeScreen()
        } else {
            showSideMenu()
        }
    }

    // FIRST-LAUNCH WELCOME SCREEN
    private fun showWelcomeScreen() {

        window.decorView.systemUiVisibility = (
                View.SYSTEM_UI_FLAG_FULLSCREEN or
                        View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
                        View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                )

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.rgb(15, 20, 35))
        }

        val icon = ImageView(this).apply {
            setImageResource(R.drawable.mishortcut_sunset_settings1s_icon)
            scaleType = ImageView.ScaleType.FIT_CENTER
        }

        layout.addView(icon, LinearLayout.LayoutParams(150, 150))

        val appName = TextView(this).apply {
            text = "MiShortcut"
            textSize = 32f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
            setPadding(0, 20, 0, 12)
        }
        layout.addView(appName)

        val thanks = TextView(this).apply {
            text = "Thanks for installing!"
            textSize = 21f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }
        layout.addView(thanks)

        val developer = TextView(this).apply {
            text = "Developed by Nihal Gour"
            textSize = 18f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 28, 0, 8)
        }
        layout.addView(developer)

        val version = TextView(this).apply {
            text = "Version v1.0"
            textSize = 16f
            setTextColor(Color.rgb(100, 180, 255))
            gravity = Gravity.CENTER
        }
        layout.addView(version)

        setContentView(layout)

        Handler(Looper.getMainLooper()).postDelayed({

            getSharedPreferences("MiShortcutPrefs", MODE_PRIVATE)
                .edit()
                .putBoolean("welcome_shown", true)
                .apply()

            window.decorView.systemUiVisibility = 0
            showSideMenu()

        }, 2500)
    }

    // EXISTING QUICK SETTINGS MENU
    private fun showSideMenu() {
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager

        val panel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 28, 24, 28)
            gravity = Gravity.CENTER
            background = GradientDrawable().apply {
                setColor(Color.rgb(28, 32, 42))
                cornerRadius = 24f
                setStroke(2, Color.rgb(90, 100, 120))
            }
        }

        val heading = TextView(this).apply {
            text = "QUICK SETTINGS"
            textSize = 19f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
            setPadding(8, 8, 8, 24)
        }
        panel.addView(heading)

        addMenuButton(panel, "Display") {
            openSetting("com.xiaomi.mitv.settings.picture.PictureActivity")
        }

        addMenuButton(panel, "Sound") {
            openSetting("com.xiaomi.mitv.settings.sound.SoundActivity")
        }

        addMenuButton(panel, "Wi-Fi") {
            openSetting("com.android.tv.settings.connectivity.NetworkActivity")
        }

        val params = WindowManager.LayoutParams(
            (resources.displayMetrics.widthPixels * 0.32f).toInt(),
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            0,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.RIGHT or Gravity.CENTER_VERTICAL
            x = 20
            y = 0
        }

        menuView = panel
        windowManager?.addView(panel, params)
        panel.getChildAt(1)?.requestFocus()
    }

    private fun addMenuButton(
        panel: LinearLayout,
        label: String,
        action: () -> Unit
    ) {
        val button = Button(this).apply {
            text = label
            textSize = 18f
            isFocusable = true
            isFocusableInTouchMode = true
            setOnClickListener {
                removeMenu()
                action()
            }
        }

        panel.addView(
            button,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                64
            ).apply {
                bottomMargin = 12
            }
        )
    }

    private fun openSetting(className: String) {
        val intent = Intent().apply {
            component = ComponentName(
                "com.android.tv.settings",
                className
            )
            addFlags(0x10808000)
        }

        try {
            startActivity(intent)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun removeMenu() {
        menuView?.let {
            windowManager?.removeView(it)
        }
        menuView = null
        finish()
    }

    override fun onBackPressed() {
        removeMenu()
    }

    override fun onDestroy() {
        removeMenuSafely()
        super.onDestroy()
    }

    private fun removeMenuSafely() {
        menuView?.let {
            try {
                windowManager?.removeView(it)
            } catch (_: Exception) {
            }
        }
        menuView = null
    }
}
