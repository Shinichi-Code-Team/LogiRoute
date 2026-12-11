package com.example.logiroute.domain.usecase

import com.example.logiroute.domain.model.Package
import com.example.logiroute.domain.model.Vehicle


class AssignPackagesToVehiclesUseCase {
    internal companion object {
        const val VEHICLE_RING_SIZE =
            VehicleAssignmentRingConfig.SIZE

        val VEHICLE_RING_POSITIONS =
            VehicleAssignmentRingConfig.POSITIONS
    }
    operator fun invoke(
        packages: List<Package>,
        vehicles: List<Vehicle>
    ): Map<Vehicle, List<Package>> {
        require(packages.isEmpty() || vehicles.isNotEmpty()) {
            "At least one vehicle is required when packages are provided."
        }

        require(vehicles.size <= VehicleAssignmentRingConfig.POSITIONS.size) {
            "The vehicle ring supports at most ${VehicleAssignmentRingConfig.POSITIONS.size} vehicles."
        }

        val vehicleSlots = VehicleAssignmentRingConfig.POSITIONS.zip(vehicles)

        val assignments = packages.groupBy { packageItem ->
            val packageSlot = Math.floorMod(
                packageItem.id.hashCode(),
                VehicleAssignmentRingConfig.SIZE
            )

            vehicleSlots.firstOrNull { packageSlot <= it.first }?.second
                ?: vehicleSlots.first().second
        }

        return vehicles.associateWith { vehicle ->
            assignments[vehicle].orEmpty()
        }
    }
}
internal object VehicleAssignmentRingConfig {

    const val SIZE = 100

    private const val FIRST_VEHICLE_SLOT = 15
    private const val SECOND_VEHICLE_SLOT = 40
    private const val THIRD_VEHICLE_SLOT = 65
    private const val FOURTH_VEHICLE_SLOT = 90

    val POSITIONS = listOf(
        FIRST_VEHICLE_SLOT,
        SECOND_VEHICLE_SLOT,
        THIRD_VEHICLE_SLOT,
        FOURTH_VEHICLE_SLOT
    )
}