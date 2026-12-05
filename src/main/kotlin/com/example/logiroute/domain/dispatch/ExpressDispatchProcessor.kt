package com.example.logiroute.domain.dispatch

import com.example.logiroute.domain.model.Package
import com.example.logiroute.domain.model.Priority
import com.example.logiroute.domain.model.Vehicle

internal class ExpressDispatchProcessor : DispatchProcessor() {

    override fun validateCargo(
        packageItem: Package,
        vehicle: Vehicle
    ) {
        require(packageItem.priority == Priority.URGENT) {
            "Express processor requires URGENT priority package"
        }

        require(packageItem.weight > 0.0) {
            "Package weight must be positive"
        }
    }

    override fun reserveVehicleCapacity(
        packageItem: Package,
        vehicle: Vehicle
    ) {
        check(packageItem.weight <= vehicle.maxCapacityKg) {
            "Vehicle capacity exceeded for express dispatch"
        }
    }
}