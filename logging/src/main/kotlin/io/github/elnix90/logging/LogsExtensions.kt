/**
 * Extension for optimized logging with Timber.
 * Uses inline and lambda for performance when logging complex strings.
 */

package io.github.elnix90.logging

import timber.log.Timber

public inline fun logV(tag: LogTag, throwable: Throwable? = null, message: () -> String) {
    Timber.tag(tag.tag).v(throwable, message())
}

public inline fun logD(tag: LogTag, throwable: Throwable? = null, message: () -> String) {
    Timber.tag(tag.tag).d(throwable, message())
}

public inline fun logI(tag: LogTag, throwable: Throwable? = null, message: () -> String) {
    Timber.tag(tag.tag).i(throwable, message())
}

public inline fun logW(tag: LogTag, throwable: Throwable? = null, message: () -> String) {
    Timber.tag(tag.tag).w(throwable,message())
}

public inline fun logE(tag: LogTag, throwable: Throwable, message: () -> String) {
    Timber.tag(tag.tag).e(throwable, message())
}

@Deprecated("This function shouldn't be kept in the app for release")
public inline fun logWtf(tag: LogTag, throwable: Throwable? = null, message: () -> String) {
    Timber.tag(tag.tag).wtf(throwable, message())
}

@Deprecated("This function shouldn't be kept in the app for release")
public inline fun logWtf(throwable: Throwable? = null, message: () -> String) {
    Timber.tag(WTF_TAG.tag).wtf(throwable, message())
}