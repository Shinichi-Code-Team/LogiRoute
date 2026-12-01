package com.example.logiroute.domain.dispatch

import com.example.logiroute.domain.model.Package
import com.example.logiroute.domain.model.Vehicle

internal class StandardDispatchProcessor : DispatchProcessor() {

    override fun validateCargo(
        packageItem: Package,
        vehicle: Vehicle
    ) {
        require(packageItem.weight > 0.0) {
            "Package weight must be positive"
        }
    }

    override fun reserveVehicleCapacity(
        packageItem: Package,
        vehicle: Vehicle
    ) {
        check(packageItem.weight <= vehicle.maxCapacityKg) {
            "Vehicle capacity exceeded"
        }
    }
}