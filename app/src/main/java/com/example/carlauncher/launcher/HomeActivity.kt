package com.example.carlauncher.launcher

import android.app.Activity
import android.os.Bundle
import android.view.View
import android.webkit.WebView
import android.webkit.WebViewClient

/** Full-screen HOME surface backed by a local, offline UI document. */
class HomeActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.decorView.systemUiVisibility = (
            View.SYSTEM_UI_FLAG_FULLSCREEN or
                View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY or
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE or
                View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or
                View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
            )

        setContentView(WebView(this).apply {
            settings.javaScriptEnabled = false
            settings.allowFileAccess = true
            webViewClient = WebViewClient()
            val page = assets.open("launcher.html").bufferedReader().use { it.readText() }
            val requestedTheme = ThemePreference(this@HomeActivity).get()
            val isSystemDark = (resources.configuration.uiMode and android.content.res.Configuration.UI_MODE_NIGHT_MASK) !=
                android.content.res.Configuration.UI_MODE_NIGHT_NO
            val useLightTheme = requestedTheme == LauncherTheme.LIGHT ||
                (requestedTheme == LauncherTheme.SYSTEM && !isSystemDark)
            val themeCss = when {
                useLightTheme -> """
                    <style>
                      body { background: #e8eef5 !important; color: #17212c !important; }
                      .card { background: rgba(255,255,255,.82) !important; border-color: rgba(20,40,60,.15) !important; }
                      .dock { background: rgba(240,245,250,.94) !important; border-color: rgba(20,40,60,.15) !important; }
                      .secondary, .muted, .cararea, .ac { color: #526273 !important; }
                      .right img, .dock img { filter: brightness(.25) !important; }
                    </style>
                """.trimIndent()
                else -> ""
            }
            loadDataWithBaseURL(
                "file:///android_asset/",
                page.replace("</head>", "$themeCss</head>"),
                "text/html",
                "UTF-8",
                null,
            )
        })
    }
}

