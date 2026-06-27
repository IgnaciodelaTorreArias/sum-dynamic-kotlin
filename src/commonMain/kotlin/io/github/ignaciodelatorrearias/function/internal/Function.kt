package io.github.ignaciodelatorrearias.function.internal

import kotlinx.io.files.Path

object Config{
    private var _libFunction: Path? = null
    var libFunction: Path
        get() = _libFunction ?: getLibFunctionPath().also { _libFunction = it }
        set(value) { _libFunction = value }
}

expect fun getExecutablePath(): Path
internal expect fun getLibFunctionPath(): Path
internal expect fun sum(a: Int, b: Int): Int
