package com.example.logiroute.domain.usecase

import com.example.logiroute.domain.model.Vehicle
import com.example.logiroute.domain.model.exceptions.LogisticsException
import com.example.logiroute.domain.model.request.FindStationedVehiclesRequest
import com.example.logiroute.domain.repository.VehicleRepository

class FindStationedVehiclesByCapacityUseCase(
    private val vehicleRepository: VehicleRepository
) {

    suspend operator fun invoke(request: FindStationedVehiclesRequest): List<Vehicle> {
        if (request.minCapacity <= 0.0) {
            throw LogisticsException.InvalidCapacityException(request.minCapacity)
        }
        return vehicleRepository.getAllVehicles()
            .filter { vehicle ->
                vehicle.currentHub.id == request.warehouseId &&
                        vehicle.maxCapacityKg >= request.minCapacity
            }
    }
}