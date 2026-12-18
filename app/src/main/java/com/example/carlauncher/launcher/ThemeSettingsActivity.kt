package com.example.carlauncher.launcher

import android.app.Activity
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import com.example.carlauncher.R

/** Small native settings surface for selecting the launcher's color theme. */
class ThemeSettingsActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = getString(R.string.theme_settings_title)
        val padding = (24 * resources.displayMetrics.density).toInt()
        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(padding, padding, padding, padding)
        }
        container.addView(TextView(this).apply { text = getString(R.string.theme_settings_description) })
        val choices = RadioGroup(this).apply { orientation = RadioGroup.VERTICAL }
        val themeOptions = listOf(
            LauncherTheme.SYSTEM to R.string.theme_system,
            LauncherTheme.DARK to R.string.theme_dark,
            LauncherTheme.LIGHT to R.string.theme_light,
        )
        themeOptions.forEach { (theme, label) ->
            val option = RadioButton(this).apply {
                id = ViewId.forTheme(theme)
                text = getString(label)
                isChecked = ThemePreference(this@ThemeSettingsActivity).get() == theme
            }
            choices.addView(option)
        }
        choices.setOnCheckedChangeListener { group, checkedId ->
            themeOptions.firstOrNull { ViewId.forTheme(it.first) == checkedId }?.let { (theme, _) ->
                ThemePreference(this).set(theme)
                group.findViewById<RadioButton>(checkedId)?.let { it.isChecked = true }
            }
        }
        container.addView(choices)
        container.addView(TextView(this).apply { text = getString(R.string.theme_reopen_hint) })
        setContentView(container)
    }

    private object ViewId {
        fun forTheme(theme: LauncherTheme): Int = when (theme) {
            LauncherTheme.SYSTEM -> 1
            LauncherTheme.DARK -> 2
            LauncherTheme.LIGHT -> 3
        }
    }
}
