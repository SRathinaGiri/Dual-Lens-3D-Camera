package com.example.duallens3dcamera.settings

import android.view.Surface
import org.junit.Assert.assertEquals
import org.junit.Test

class ShootingOrientationTest {
    @Test
    fun autoAndUnknownKeepTheDeviceDefault() {
        for (assumed in listOf(Surface.ROTATION_0, Surface.ROTATION_90)) {
            for (v in listOf(null, "auto", "nonsense")) {
                assertEquals(assumed, AppSettings.resolveShootingRotation(v, assumed))
            }
        }
    }

    @Test
    fun explicitChoiceOverridesTheDeviceDefault() {
        for (assumed in listOf(Surface.ROTATION_0, Surface.ROTATION_90)) {
            assertEquals(Surface.ROTATION_0, AppSettings.resolveShootingRotation("portrait", assumed))
            assertEquals(Surface.ROTATION_90, AppSettings.resolveShootingRotation("landscape", assumed))
        }
    }
}
