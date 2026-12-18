package com.example.carlauncher.data

import com.example.carlauncher.domain.model.LaunchableApp
import com.example.carlauncher.domain.repository.LaunchableAppsRepository

class DefaultLaunchableAppsRepository(
    private val dataSource: LaunchableAppsDataSource,
) : LaunchableAppsRepository {
    override fun getLaunchableApps(): List<LaunchableApp> = dataSource.getLaunchableApps()
}
