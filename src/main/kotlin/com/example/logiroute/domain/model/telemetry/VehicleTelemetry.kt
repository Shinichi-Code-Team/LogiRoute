package com.example.logiroute.domain.model.telemetry

data class VehicleTelemetry(
    val vehicleId: String,
    val latitude: Double,
    val longitude: Double,
    val speedKph: Double,
    val fuelPercent: Double,
    val sequence: Long
) {
    init {
        require(
            latitude.isFinite() &&
                    latitude in MIN_LATITUDE..MAX_LATITUDE
        )

        require(
            longitude.isFinite() &&
                    longitude in MIN_LONGITUDE..MAX_LONGITUDE
        )

        require(speedKph.isFinite() && speedKph >= 0.0)

        require(
            fuelPercent.isFinite() &&
                    fuelPercent in 0.0..MAX_FUEL_PERCENT
        )

        require(sequence >= 0L)
    }

    private companion object {
        const val MIN_LATITUDE = -90.0
        const val MAX_LATITUDE = 90.0
        const val MIN_LONGITUDE = -180.0
        const val MAX_LONGITUDE = 180.0
        const val MAX_FUEL_PERCENT = 100.0
    }
}