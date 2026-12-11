package com.example.logiroute.domain.pricingPackage.basepricing

import com.example.logiroute.domain.model.Priority

class EcoStrategy : DispatchStrategy {

    override fun calculateTransitCost(
        weight: Double,
        distanceKm: Double
    ): Double {
        return (weight * WEIGHT_RATE) +
                (distanceKm * DISTANCE_RATE)
    }

    override fun getPriorityMultiplier(
        priority: Priority
    ): Double {
        return when (priority) {
            Priority.URGENT -> URGENT_MULTIPLIER
            Priority.STANDARD -> STANDARD_MULTIPLIER
            Priority.LOW -> LOW_MULTIPLIER
        }
    }

    private companion object {
        const val WEIGHT_RATE = 0.8
        const val DISTANCE_RATE = 0.5

        const val URGENT_MULTIPLIER = 1.5
        const val STANDARD_MULTIPLIER = 1.0
        const val LOW_MULTIPLIER = 0.8
    }
}