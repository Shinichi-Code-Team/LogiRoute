package com.example.logiroute.domain.util

internal data class Selection(
    val score: Int,
    val previous: Selection?,
    val index: Int?
)