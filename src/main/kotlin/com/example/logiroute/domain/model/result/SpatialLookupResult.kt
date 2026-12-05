package com.example.logiroute.domain.model.result

import com.example.logiroute.domain.model.Warehouse
import com.example.logiroute.domain.model.SpatialDirection

data class SpatialLookupResult(
    val targetGeohash: String,
    val neighborGeohashes: Map<SpatialDirection, String>,
    val nearbyWarehouses: List<Warehouse>
)