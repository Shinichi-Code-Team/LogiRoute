package com.example.logiroute.domain.model

data class LastMileWaypoint(
    val id: String,
    val latitude: Double,
    val longitude: Double
) {
    init {
        require(id.isNotBlank()) {
            "Waypoint ID must not be blank."
        }

        require(
            latitude.isFinite() &&
                    latitude in MIN_LATITUDE..MAX_LATITUDE
        ) {
            "Latitude must be finite and between -90 and 90."
        }

        require(
            longitude.isFinite() &&
                    longitude in MIN_LONGITUDE..MAX_LONGITUDE
        ) {
            "Longitude must be finite and between -180 and 180."
        }
    }

    private companion object {
        const val MIN_LATITUDE = -90.0
        const val MAX_LATITUDE = 90.0
        const val MIN_LONGITUDE = -180.0
        const val MAX_LONGITUDE = 180.0
    }
}