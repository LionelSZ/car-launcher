package com.example.carlauncher.launcher

import android.content.Context

/** Minimal persisted theme choice; visual tokens are applied by the launcher presentation layer. */
enum class LauncherTheme { SYSTEM, DARK, LIGHT }

class ThemePreference(context: Context) {
    private val preferences = context.getSharedPreferences("launcher_preferences", Context.MODE_PRIVATE)

    fun get(): LauncherTheme = runCatching {
        LauncherTheme.valueOf(preferences.getString(KEY_THEME, LauncherTheme.SYSTEM.name)!!)
    }.getOrDefault(LauncherTheme.SYSTEM)

    fun set(theme: LauncherTheme) {
        preferences.edit().putString(KEY_THEME, theme.name).apply()
    }

    private companion object {
        const val KEY_THEME = "theme"
    }
}
