package com.example.logiroute.domain.model.telemetry

import com.example.logiroute.domain.model.Vehicle
import kotlinx.coroutines.flow.Flow

interface TelemetryStreamingService {
    fun streamFleet(vehicles: List<Vehicle>): Flow<VehicleTelemetry>
}