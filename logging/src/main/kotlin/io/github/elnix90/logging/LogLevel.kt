package io.github.elnix90.logging

import android.util.Log
import androidx.compose.ui.graphics.Color

public val Int.logLevelName: String
    get() = when (this.coerceIn(2..8)) {
        Log.VERBOSE -> "Verbose"
        Log.DEBUG -> "Debug"
        Log.INFO -> "Info"
        Log.WARN -> "Warning"
        Log.ERROR -> "Error"
        7 -> "WTF"
        else -> "No Logging"
    }

public val allLetters: List<String> = listOf("V", "D", "I", "W", "E", "️️⚠\uFE0F", "?")

public val Int.logLevelChar: String
    get() = when (this.coerceIn(2..8)) {
        Log.VERBOSE -> "V"
        Log.DEBUG -> "D"
        Log.INFO -> "I"
        Log.WARN -> "W"
        Log.ERROR -> "E"
        7 -> "️️⚠\uFE0F" // THis is a warning emoji
        else -> "?"
    }

public val String.logLevel: Int?
    get() = when (this.uppercase()) {
        "V" -> Log.VERBOSE
        "D" -> Log.DEBUG
        "I" -> Log.INFO
        "W" -> Log.WARN
        "E" -> Log.ERROR
        "️️⚠\uFE0F" -> 7
        else -> null
    }

public val Int.logLevelColor: Color?
    get() = when (this.coerceIn(2..8)) {
        Log.VERBOSE -> Color.LightGray
        Log.DEBUG -> Color.Cyan
        Log.INFO -> Color.Green
        Log.WARN -> Color.Yellow
        Log.ERROR -> Color.Red
        7 -> Color(0xffff5010)
        else -> null
    }
