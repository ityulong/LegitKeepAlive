package io.github.ityulong.legitkeepalive

import android.provider.Settings
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.shadows.ShadowBuild

@RunWith(RobolectricTestRunner::class)
class LegitKeepAliveTest {

    @Test
    fun recommendationsLoadDefaultRulesForUnknownManufacturer() {
        ShadowBuild.setManufacturer("unknown-vendor")
        val context = RuntimeEnvironment.getApplication()

        val recommendations = LegitKeepAlive.create(context).recommendations()

        assertEquals(3, recommendations.size)
        assertTrue(recommendations.any { it.id == "battery_optimization" })
        assertTrue(recommendations.any { it.id == "background_data" })
        assertTrue(recommendations.any { it.id == "alert_window" })
    }

    @Test
    fun allBundledManufacturerConfigurationsAreValid() {
        val context = RuntimeEnvironment.getApplication()

        listOf("xiaomi", "honor").forEach { manufacturer ->
            ShadowBuild.setManufacturer(manufacturer)
            assertTrue(
                "$manufacturer configuration should contain recommendations",
                LegitKeepAlive.create(context).recommendations().isNotEmpty()
            )
        }
    }

    @Test
    fun recommendationCreatesSettingsIntentThroughPublicApi() {
        ShadowBuild.setManufacturer("unknown-vendor")
        val context = RuntimeEnvironment.getApplication()
        val keepAlive = LegitKeepAlive.create(context)
        val recommendation = keepAlive.recommendations()
            .first { it.id == "battery_optimization" }

        val intent = keepAlive.createSettingsIntent(recommendation)

        assertEquals(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS, intent?.action)
        assertEquals("package:${context.packageName}", intent?.data.toString())
    }
}
