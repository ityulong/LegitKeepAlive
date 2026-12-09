package io.github.ityulong.legitkeepalive.internal

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.shadows.ShadowSystemProperties

@RunWith(RobolectricTestRunner::class)
class SystemPropertyReaderTest {

    @Test
    fun getReturnsPropertyValueWhenPresent() {
        ShadowSystemProperties.override("ro.miui.ui.version.name", "V125")

        assertEquals("V125", SystemPropertyReader.get("ro.miui.ui.version.name"))
    }

    @Test
    fun getReturnsNullWhenPropertyIsBlank() {
        ShadowSystemProperties.override("ro.legitkeepalive.blank", "   ")

        assertNull(SystemPropertyReader.get("ro.legitkeepalive.blank"))
    }

    @Test
    fun getReturnsNullWhenPropertyIsMissing() {
        assertNull(SystemPropertyReader.get("ro.legitkeepalive.missing"))
    }

    @Test
    fun getReturnsNullWhenReflectionMethodIsUnavailable() {
        ShadowSystemProperties.override("ro.miui.ui.version.name", "V125")

        assertNull(SystemPropertyReader.getWithMethod("ro.miui.ui.version.name", null))
    }

    @Test
    fun getReturnsNullWhenReflectionInvocationThrows() {
        val incompatibleMethod = String::class.java.getMethod("length")

        assertNull(
            SystemPropertyReader.getWithMethod("ro.miui.ui.version.name", incompatibleMethod)
        )
    }
}
