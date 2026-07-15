package org.example.qiraapp

class DesktopPlatform : Platform {
    override val name: String = "${System.getProperty("os.name")} ${System.getProperty("os.version")}"
}

actual fun getPlatform(): Platform = DesktopPlatform()

actual fun platformName(): String {
    return "${System.getProperty("os.name")} ${System.getProperty("os.version")}"
}