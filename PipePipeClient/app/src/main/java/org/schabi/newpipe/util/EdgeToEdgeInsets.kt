package org.schabi.newpipe.util

import android.app.Activity
import android.app.Application
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.ColorFilter
import android.graphics.Paint
import android.graphics.PixelFormat
import android.graphics.drawable.Drawable
import android.os.Build
import android.os.Bundle
import android.util.TypedValue
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.view.WindowManager
import androidx.core.graphics.ColorUtils
import androidx.core.graphics.Insets
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import org.schabi.newpipe.R
import org.schabi.newpipe.RouterActivity

/**
 * Central insets handling for Android 15+, where edge-to-edge is enforced.
 * Older versions are left untouched.
 */
object EdgeToEdgeInsets {
    @JvmStatic
    fun register(app: Application) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.VANILLA_ICE_CREAM) {
            app.registerActivityLifecycleCallbacks(Callbacks)
        }
    }

    /** Call after changing the system UI visibility (player fullscreen). */
    @JvmStatic
    fun refresh(window: Window) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.VANILLA_ICE_CREAM) {
            return
        }
        updateBarIcons(window)
        window.decorView.requestApplyInsets()
    }

    @Suppress("DEPRECATION")
    private fun isImmersive(window: Window): Boolean =
        (window.decorView.systemUiVisibility and View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN) != 0

    private fun barColor(window: Window): Int {
        val value = TypedValue()
        return if (window.context.theme.resolveAttribute(R.attr.ppToolbarColor, value, true)) {
            value.data
        } else {
            Color.TRANSPARENT
        }
    }

    private fun updateBarIcons(window: Window) {
        val color = barColor(window)
        if (color == Color.TRANSPARENT) {
            return
        }
        val light = !isImmersive(window) && ColorUtils.calculateLuminance(color) > 0.5
        WindowCompat.getInsetsController(window, window.decorView).apply {
            isAppearanceLightStatusBars = light
            isAppearanceLightNavigationBars = light
        }
    }

    private fun attach(activity: Activity) {
        // These are transparent or handle insets themselves
        if (activity is RouterActivity || activity is ImageViewerActivity || activity.isFinishing) {
            return
        }
        val value = TypedValue()
        if (activity.theme.resolveAttribute(android.R.attr.windowIsFloating, value, true) &&
            value.data != 0
        ) {
            return
        }

        val window = activity.window
        val content = activity.findViewById<ViewGroup>(android.R.id.content) ?: return
        val strip = TopStripDrawable(barColor(window))
        content.background = strip

        @Suppress("DEPRECATION")
        window.setSoftInputMode(
            (window.attributes.softInputMode
                and WindowManager.LayoutParams.SOFT_INPUT_MASK_ADJUST.inv())
                or WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE
        )

        ViewCompat.setOnApplyWindowInsetsListener(content) { view, insets ->
            if (isImmersive(window)) {
                // Fullscreen player: draw everywhere, the player pads its own controls
                view.setPadding(0, 0, 0, 0)
                strip.stripHeight = 0
                insets
            } else {
                val bars = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars()
                        or WindowInsetsCompat.Type.displayCutout()
                )
                val ime = insets.getInsets(WindowInsetsCompat.Type.ime())
                view.setPadding(bars.left, bars.top, bars.right, maxOf(bars.bottom, ime.bottom))
                strip.stripHeight = bars.top
                // Zero instead of CONSUMED, so that children reset their old padding
                WindowInsetsCompat.Builder(insets)
                    .setInsets(WindowInsetsCompat.Type.systemBars(), Insets.NONE)
                    .setInsets(WindowInsetsCompat.Type.displayCutout(), Insets.NONE)
                    .setInsets(WindowInsetsCompat.Type.ime(), Insets.NONE)
                    .build()
            }
        }
        updateBarIcons(window)
    }

    /** Paints the area behind the status bar in the toolbar color. */
    private class TopStripDrawable(stripColor: Int) : Drawable() {
        private val paint = Paint().apply { color = stripColor }

        var stripHeight = 0
            set(value) {
                if (field != value) {
                    field = value
                    invalidateSelf()
                }
            }

        override fun draw(canvas: Canvas) {
            canvas.drawRect(0f, 0f, bounds.width().toFloat(), stripHeight.toFloat(), paint)
        }

        override fun setAlpha(alpha: Int) {
            paint.alpha = alpha
        }

        override fun setColorFilter(colorFilter: ColorFilter?) {
            paint.colorFilter = colorFilter
        }

        @Deprecated("Deprecated in Java")
        override fun getOpacity(): Int = PixelFormat.TRANSLUCENT
    }

    private object Callbacks : Application.ActivityLifecycleCallbacks {
        override fun onActivityPostCreated(activity: Activity, savedInstanceState: Bundle?) {
            attach(activity)
        }

        override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) = Unit
        override fun onActivityStarted(activity: Activity) = Unit
        override fun onActivityResumed(activity: Activity) = Unit
        override fun onActivityPaused(activity: Activity) = Unit
        override fun onActivityStopped(activity: Activity) = Unit
        override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) = Unit
        override fun onActivityDestroyed(activity: Activity) = Unit
    }
}
