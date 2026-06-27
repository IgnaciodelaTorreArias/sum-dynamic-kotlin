package io.github.ignaciodelatorrearias.function.internal

import kotlinx.cinterop.*
import platform.posix.*

import kotlinx.io.files.Path

@OptIn(ExperimentalForeignApi::class)
inline fun <reified F : Function<*>> getFunctionFromDynamicLibrary(
    handler: CPointer<out CPointed>,
    name: String
): CPointer<CFunction<F>> {
    val symbol = dlsym(handler, name)
        ?: throw Error("Function $name NOT found")
    return symbol.reinterpret()
}

@OptIn(ExperimentalForeignApi::class)
val executablePath by lazy {
    memScoped {
        val buf = allocArray<ByteVar>(PATH_MAX)
        readlink("/proc/self/exe", buf, PATH_MAX.toULong())
        Path(buf.toKString()).parent ?: throw Error("Unable to get the executable's Path")
    }
}

internal val libFunctionPath by lazy {
    Path(executablePath, "libfunction.so")
}

actual fun getExecutablePath(): Path = executablePath
internal actual fun getLibFunctionPath(): Path = libFunctionPath


@OptIn(ExperimentalForeignApi::class)
val libfunctionhandler by lazy {
    dlopen(Config.libFunction.toString(), RTLD_LAZY)
        ?: throw Error("Error loading library libfunction.so\nDetails: ${dlerror()?.toKString()}")
}

@OptIn(ExperimentalForeignApi::class)
val actualSum by lazy {
    getFunctionFromDynamicLibrary<(Int, Int) -> Int>(libfunctionhandler, "sum")
}

@OptIn(ExperimentalForeignApi::class)
internal actual fun sum(a: Int, b: Int): Int = actualSum.invoke(a, b)
