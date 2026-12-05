package com.example.logiroute.domain.util

internal data class EncodingState(
    val latitudeBounds: Pair<Double, Double>,
    val longitudeBounds: Pair<Double, Double>,
    val isLongitudeBit: Boolean,
    val bitCount: Int,
    val bitAccumulator: Int
)