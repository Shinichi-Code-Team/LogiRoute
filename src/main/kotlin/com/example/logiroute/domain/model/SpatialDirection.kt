package com.example.logiroute.domain.model

enum class SpatialDirection(
    val latitudeOffset: Int,
    val longitudeOffset: Int
) {
    NORTH(1, 0),
    SOUTH(-1, 0),
    EAST(0, 1),
    WEST(0, -1),
    NORTH_EAST(1, 1),
    NORTH_WEST(1, -1),
    SOUTH_EAST(-1, 1),
    SOUTH_WEST(-1, -1)
}