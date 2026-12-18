package com.example.carlauncher.domain.repository

import com.example.carlauncher.domain.model.VehicleSnapshot

/** Domain boundary for future vehicle integrations. No platform or vendor API leaks through it. */
interface VehicleDataRepository {
    fun readSnapshot(): Result<VehicleSnapshot>
}
