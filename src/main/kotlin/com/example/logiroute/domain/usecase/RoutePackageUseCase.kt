package com.example.logiroute.domain.usecase

import com.example.logiroute.domain.model.Package
import com.example.logiroute.domain.model.Warehouse
import com.example.logiroute.domain.model.exceptions.LogisticsException
import com.example.logiroute.domain.repository.PackageRepository
import com.example.logiroute.domain.repository.WarehouseRepository

class RoutePackageUseCase(
    private val packageRepository: PackageRepository,
    private val warehouseRepository: WarehouseRepository
) {

    suspend operator fun invoke(
        packageId: String,
        newDestinationId: String
    ): Package {

        val packageItem = findPackageById(packageId)
        val newDestination = findWarehouseById(newDestinationId)

        validateRerouteEligibility(packageItem, newDestinationId)
        transferPackageToNewDestination(packageItem, newDestination)

        return createUpdatedPackage(packageItem, newDestination)
    }

    private suspend fun findPackageById(packageId: String): Package {
        return packageRepository.getAllPackages()
            .find { it.id == packageId }
            ?: throw IllegalArgumentException("Package not found: $packageId")
    }
    private suspend fun findWarehouseById(warehouseId: String): Warehouse {
        return warehouseRepository.getAllWarehouses()
            .find { it.id == warehouseId }
            ?: throw LogisticsException.WarehouseNotFoundException(warehouseId)
    }
    private fun validateRerouteEligibility(
        packageItem: Package,
        newDestinationId: String
    ) {
        require(packageItem.destination.id != newDestinationId) {
            "Package already destined to this warehouse"
        require (packageItem.destination.id != newDestinationId) {
                "Package already destined to this warehouse"
        }
    }
    private fun transferPackageToNewDestination(
        packageItem: Package,
        newDestination: Warehouse
    ) {
        val removed = packageItem.origin.removePackage(packageItem)

        check(removed) {
            "Failed to remove package from origin warehouse"
        check (!removed) {
                "Failed to remove package from origin warehouse"
        }

        val updatedPackage = createUpdatedPackage(
            packageItem,
            newDestination
        )

        newDestination.addPackage(updatedPackage)
    }

    private fun createUpdatedPackage(
        packageItem: Package,
        newDestination: Warehouse
    ): Package {
        return packageItem.copy(destination = newDestination)
    }
}