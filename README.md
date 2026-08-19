# Dragon Logging

A lightweight Android logging library built on top of Timber, providing consistent log tags, file-based logging with rotation, and structured log levels.

## Features

- **LogTag** - Inline value class to enforce consistent tag usage across the codebase
- **Log levels with colors** - Extensions for log level names, characters, and Compose-compatible colors
- **File logging** - Writes logs to files with automatic rotation (1MB limit, keeps last 5 sessions)
- **Inline logging functions** - `logV`, `logD`, `logI`, `logW`, `logE` with lazy message evaluation
- **High priority callback** - Get notified (e.g. show a snackbar) when logs reach a configurable threshold
- **Tag filtering** - Filter which logs get written to file based on tag or message content
- **Async flush** - Logs are batched and flushed to disk asynchronously using coroutines

## Setup

Add the dependency to your `libs.versions.toml`:

![Maven Central Version](https://img.shields.io/maven-central/v/io.github.elnix90.logging/logging)

```toml
[versions]
dragon-logging = "1.0.3"

[libraries]
dragon-logging = { group = "io.github.elnix90.logging", name = "logging", version.ref = "dragon-logging" }
```

Then in your module's `build.gradle.kts`:

```kotlin
dependencies {
    implementation(libs.dragon.logging)
}
```

## How to use

### Initialize the FileLoggingTree

```kotlin
class App : Application() {
    override fun onCreate() {
        super.onCreate()

        val fileLoggingTree = FileLoggingTree(this) { level, message ->
            // Called when a log reaches snackBarLogLevel
            // Show a Snackbar, toast, or any UI feedback here
        }

        fileLoggingTree.filesLogsLevel = Log.DEBUG
        fileLoggingTree.snackBarLogLevel = Log.ERROR

        Timber.plant(fileLoggingTree)
    }
}
```

### Log with consistent tags

Define your tags as a top-level constant:

```kotlin
val TAG = LogTag("MyFeature")
```

Then use the inline logging functions:

```kotlin
logD(TAG) { "User clicked button" }
logI(TAG) { "Loading data from API" }
logW(TAG) { "Cache miss, fetching from network" }
logE(exception, TAG) { "Request failed" }
```

### Filter logs by tag

```kotlin
fileLoggingTree.filterTag = "MyFeature"
```

### Retrieve and clear log files

```kotlin
val files: List<File> = fileLoggingTree.getAllLogFiles()
fileLoggingTree.clearAllLogs()
```

### Log level colors

Each log level maps to a Compose `Color` for use in custom UI, such as in app logs:

<img src="https://raw.githubusercontent.com/Elnix90/Dragon-Logging/main/assets/in_app_logs_colors.jpg" width="22%" alt="Example in-app colors"/>


```kotlin
val color = logLevel.logLevelColor
```

## License

**MIT**
