
package com.malix.emulator

import android.app.Activity
import android.os.Bundle
import android.os.Build
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val features = packageManager.systemAvailableFeatures

        val vulkan = features.firstOrNull {
            it.name == "android.hardware.vulkan.version"
        }

        val gles = packageManager.systemAvailableFeatures
            .firstOrNull { it.name == null }
            ?.reqGlEsVersion ?: 0

        val info = """
            MaliX Emulator

            Device: ${Build.MODEL}
            Manufacturer: ${Build.MANUFACTURER}
            Android: ${Build.VERSION.RELEASE}
            Chipset: ${Build.HARDWARE}

            GPU: Mali-G610 MC6 (expected)

            OpenGL ES:
            ${gles.toString(16)}

            Vulkan:
            ${if (vulkan != null) "Supported" else "Not detected"}

            Project: MaliX
            Status: Prototype
        """.trimIndent()

        val view = TextView(this).apply {
            text = info
            textSize = 18f
            setPadding(32, 48, 32, 32)
        }

        setContentView(view)
    }
}
