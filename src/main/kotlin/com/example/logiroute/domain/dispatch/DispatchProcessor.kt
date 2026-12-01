package com.example.logiroute.domain.dispatch

import com.example.logiroute.domain.model.Package
import com.example.logiroute.domain.model.Vehicle

internal abstract class DispatchProcessor {

    fun dispatch(
        packageItem: Package,
        vehicle: Vehicle
    ) {
        validateCargo(packageItem, vehicle)
        reserveVehicleCapacity(packageItem, vehicle)
        packageItem.assignToVehicle()
    }

    protected abstract fun validateCargo(
        packageItem: Package,
        vehicle: Vehicle
    )

    protected abstract fun reserveVehicleCapacity(
        packageItem: Package,
        vehicle: Vehicle
    )
}