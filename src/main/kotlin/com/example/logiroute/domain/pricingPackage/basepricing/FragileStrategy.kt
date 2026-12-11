package com.example.logiroute.domain.pricingPackage.basepricing

import com.example.logiroute.domain.model.Priority

class FragileStrategy : DispatchStrategy {

    override fun calculateTransitCost(
        weight: Double,
        distanceKm: Double
    ): Double {
        return (weight * WEIGHT_RATE) +
                (distanceKm * DISTANCE_RATE) +
                SAFETY_FEE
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
        const val WEIGHT_RATE = 1.0
        const val DISTANCE_RATE = 1.3
        const val SAFETY_FEE = 8.0

        const val URGENT_MULTIPLIER = 1.5
        const val STANDARD_MULTIPLIER = 1.0
        const val LOW_MULTIPLIER = 0.8
    }
}