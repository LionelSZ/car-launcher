package com.example.carlauncher.domain.repository

import com.example.carlauncher.domain.model.LaunchableApp

interface LaunchableAppsRepository {
    fun getLaunchableApps(): List<LaunchableApp>
}
