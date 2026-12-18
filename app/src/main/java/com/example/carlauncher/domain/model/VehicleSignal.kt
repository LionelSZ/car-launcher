package com.example.carlauncher.domain.model

/** A signal value plus its availability, so unavailable data is never confused with zero. */
data class VehicleSignal<T>(
    val value: T?,
    val availability: Availability,
    val timestampMillis: Long? = null,
    val detail: String? = null,
) {
    enum class Availability { AVAILABLE, UNAVAILABLE, UNSUPPORTED, ERROR }
}

data class VehicleSnapshot(
    val speedKph: VehicleSignal<Float>,
    val tirePressureKpa: Map<TirePosition, VehicleSignal<Float>>,
    val climate: VehicleSignal<ClimateState>,
    val bluetoothConnected: VehicleSignal<Boolean>,
    val wifiEnabled: VehicleSignal<Boolean>,
)

enum class TirePosition { FRONT_LEFT, FRONT_RIGHT, REAR_LEFT, REAR_RIGHT }

data class ClimateState(
    val driverTemperatureCelsius: Float?,
    val passengerTemperatureCelsius: Float?,
    val acEnabled: Boolean?,
)
