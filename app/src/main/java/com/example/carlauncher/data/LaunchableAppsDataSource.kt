package com.example.carlauncher.data

import com.example.carlauncher.domain.model.LaunchableApp

interface LaunchableAppsDataSource {
    fun getLaunchableApps(): List<LaunchableApp>
}
