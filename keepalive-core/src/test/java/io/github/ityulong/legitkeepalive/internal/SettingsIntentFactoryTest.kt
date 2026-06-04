package io.github.ityulong.legitkeepalive.internal

import android.Manifest
import android.content.ComponentName
import android.provider.Settings
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class SettingsIntentFactoryTest {

    @Test
    fun createBuildsBatteryOptimizationRequestForConsumerPackage() {
        val intent = SettingsIntentFactory.create(
            packageName = "example.consumer",
            spec = IntentSpec(permission = Manifest.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS)
        )

        assertEquals(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS, intent?.action)
        assertEquals("package:example.consumer", intent?.data.toString())
    }

    @Test
    fun createBuildsConfiguredComponentAndPackageExtras() {
        val intent = SettingsIntentFactory.create(
            packageName = "example.consumer",
            spec = IntentSpec(component = "com.vendor.settings/.BackgroundActivity")
        )

        assertEquals(
            ComponentName("com.vendor.settings", "com.vendor.settings.BackgroundActivity"),
            intent?.component
        )
        assertEquals("example.consumer", intent?.getStringExtra("package_name"))
        assertEquals("example.consumer", intent?.getStringExtra("extra_pkgname"))
    }

    @Test
    fun createReturnsNullWhenNoNavigationInstructionExists() {
        assertNull(SettingsIntentFactory.create("example.consumer", IntentSpec()))
    }

    @Test
    fun createReturnsNullWhenComponentNameIsInvalid() {
        assertNull(
            SettingsIntentFactory.create(
                packageName = "example.consumer",
                spec = IntentSpec(component = "not-a-component")
            )
        )
    }
}
