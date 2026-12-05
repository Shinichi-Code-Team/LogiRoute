package com.example.logiroute.domain.util

import com.example.logiroute.domain.model.Warehouse

internal data class DijkstraState(
    val distances: MutableMap<Warehouse, Double>,
    val visited: MutableSet<Warehouse>,
    val parents: MutableMap<Warehouse, Warehouse>
)