package com.example.logiroute.domain.util

import com.example.logiroute.domain.model.Warehouse

internal data class SearchState(
    val queue: ArrayDeque<Warehouse>,
    val distances: MutableMap<Warehouse, Int>,
    val parents: MutableMap<Warehouse, Warehouse>
)