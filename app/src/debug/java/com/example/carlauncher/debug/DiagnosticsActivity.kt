package com.example.carlauncher.debug

import android.app.Activity
import android.os.Bundle
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import com.example.carlauncher.R
import com.example.carlauncher.data.DefaultLaunchableAppsRepository
import com.example.carlauncher.launcher.LauncherTheme
import com.example.carlauncher.launcher.ThemePreference
import com.example.carlauncher.system.PackageManagerLaunchableAppsDataSource

/** Debug-only command console. Commands are explicitly allow-listed and never executed as shell. */
class DiagnosticsActivity : Activity() {
    private lateinit var output: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = getString(R.string.diagnostics_title)
        val padding = (20 * resources.displayMetrics.density).toInt()
        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(padding, padding, padding, padding)
        }
        val input = EditText(this).apply {
            hint = getString(R.string.command_hint)
            singleLine = true
        }
        val runButton = Button(this).apply { text = getString(R.string.run_command) }
        output = TextView(this).apply { text = getString(R.string.command_help) }
        runButton.setOnClickListener { output.text = execute(input.text.toString()) }
        input.setOnEditorActionListener { _, _, _ ->
            output.text = execute(input.text.toString())
            true
        }
        container.addView(input, ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
        container.addView(runButton)
        container.addView(
            ScrollView(this).apply { addView(output) },
            LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f),
        )
        setContentView(container)
    }

    private fun execute(rawCommand: String): String = when (rawCommand.trim().lowercase()) {
        "help" -> getString(R.string.command_help)
        "vehicle.status" -> getString(R.string.vehicle_not_connected)
        "apps.list" -> runCatching {
            val repository = DefaultLaunchableAppsRepository(
                PackageManagerLaunchableAppsDataSource(packageManager),
            )
            repository.getLaunchableApps().joinToString("\n") { it.label }
                .ifBlank { getString(R.string.no_apps_found) }
        }.getOrElse { getString(R.string.system_call_failed, it.message ?: it.javaClass.simpleName) }
        "demo.assets" -> runCatching {
            val iconCount = assets.list("icons")?.count { icon ->
                assets.open("icons/$icon").use { it.read() >= 0 }
            } ?: 0
            getString(R.string.demo_assets_result, iconCount)
        }.getOrElse { getString(R.string.system_call_failed, it.message ?: it.javaClass.simpleName) }
        "theme.dark" -> setTheme(LauncherTheme.DARK)
        "theme.light" -> setTheme(LauncherTheme.LIGHT)
        "theme.system" -> setTheme(LauncherTheme.SYSTEM)
        else -> getString(R.string.unknown_command)
    }

    private fun setTheme(theme: LauncherTheme): String {
        ThemePreference(this).set(theme)
        return getString(R.string.theme_saved, theme.name.lowercase())
    }
}
