package com.example.carlauncher.system

import android.content.Intent
import android.content.pm.PackageManager
import com.example.carlauncher.data.LaunchableAppsDataSource
import com.example.carlauncher.domain.model.LaunchableApp

class PackageManagerLaunchableAppsDataSource(
    private val packageManager: PackageManager,
) : LaunchableAppsDataSource {
    override fun getLaunchableApps(): List<LaunchableApp> {
        val launcherIntent = Intent(Intent.ACTION_MAIN)
            .addCategory(Intent.CATEGORY_LAUNCHER)

        return packageManager
            .queryIntentActivities(launcherIntent, 0)
            .mapNotNull { resolveInfo ->
                val activityInfo = resolveInfo.activityInfo ?: return@mapNotNull null
                val label = resolveInfo.loadLabel(packageManager)?.toString()
                    ?: activityInfo.name

                LaunchableApp(
                    packageName = activityInfo.packageName,
                    activityName = activityInfo.name,
                    label = label,
                )
            }
    }
}
