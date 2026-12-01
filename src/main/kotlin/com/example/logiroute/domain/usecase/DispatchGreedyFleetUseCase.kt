package com.example.logiroute.domain.usecase

import com.example.logiroute.domain.model.dispatch.DispatchResult
import com.example.logiroute.domain.model.dispatch.VehicleCoverage
import com.example.logiroute.domain.util.GreedyFleetDispatcher

class DispatchGreedyFleetUseCase {

    private val dispatcher = GreedyFleetDispatcher()

    operator fun invoke(
        targetZones: Set<String>,
        vehicles: List<VehicleCoverage>
    ): DispatchResult {
        return dispatcher.dispatch(targetZones, vehicles)
    }
}