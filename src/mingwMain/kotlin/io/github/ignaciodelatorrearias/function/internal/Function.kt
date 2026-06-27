package io.github.ignaciodelatorrearias.function.internal

import kotlinx.cinterop.*
import platform.windows.*

import kotlinx.io.files.Path

@OptIn(ExperimentalForeignApi::class)
inline fun <reified F : Function<*>> getFunctionFromDynamicLibrary(
    handler: CPointer<out CPointed>,
    name: String
): CPointer<CFunction<F>> {
    val symbol = GetProcAddress(handler.reinterpret(), name)
        ?: throw Error("Function $name NOT found")
    return symbol.reinterpret()
}

@OptIn(ExperimentalForeignApi::class)
val executablePath by lazy {
    memScoped {
        val buf = allocArray<UShortVar>(MAX_PATH)
        GetModuleFileNameW(null, buf, MAX_PATH.toUInt()).toInt()
        Path(buf.toKStringFromUtf16()).parent ?: throw Error("Unable to get the executable's Path")
    }
}

internal val libFunctionPath by lazy {
    Path(executablePath, "function.dll")
}

actual fun getExecutablePath(): Path = executablePath
internal actual fun getLibFunctionPath(): Path = libFunctionPath

@OptIn(ExperimentalForeignApi::class)
val libfunctionhandler by lazy {
    LoadLibraryW(Config.libFunction.toString())
        ?: throw Error("Error loading library function.dll\nDetails: ${GetLastError()}")
}

@OptIn(ExperimentalForeignApi::class)
val actualSum by lazy {
    getFunctionFromDynamicLibrary<(Int, Int) -> Int>(libfunctionhandler, "sum")
}

@OptIn(ExperimentalForeignApi::class)
internal actual fun sum(a: Int, b: Int): Int = actualSum.invoke(a, b)
