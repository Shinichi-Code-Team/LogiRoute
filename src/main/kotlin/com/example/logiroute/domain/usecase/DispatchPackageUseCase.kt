package com.example.logiroute.domain.usecase

import com.example.logiroute.domain.dispatch.ExpressDispatchProcessor
import com.example.logiroute.domain.dispatch.StandardDispatchProcessor
import com.example.logiroute.domain.model.Package
import com.example.logiroute.domain.model.Priority
import com.example.logiroute.domain.model.Vehicle

class DispatchPackageUseCase {

    private val standardProcessor = StandardDispatchProcessor()
    private val expressProcessor = ExpressDispatchProcessor()

    operator fun invoke(
        packageItem: Package,
        vehicle: Vehicle
    ): Result<Package> = runCatching {
        val processor = when (packageItem.priority) {
            Priority.URGENT -> expressProcessor
            Priority.LOW,
            Priority.STANDARD -> standardProcessor
        }

        processor.dispatch(packageItem, vehicle)
        packageItem.startTransit()
        packageItem.deliver()

        packageItem
    }
}