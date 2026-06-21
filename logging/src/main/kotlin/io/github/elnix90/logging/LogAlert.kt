package io.github.elnix90.logging

public data class LogAlert(
    val level: Int,
    val message: String,
    val timestamp: Long = System.currentTimeMillis()
)