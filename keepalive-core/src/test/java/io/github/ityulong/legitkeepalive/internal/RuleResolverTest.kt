package io.github.ityulong.legitkeepalive.internal

import org.junit.Assert.assertEquals
import org.junit.Assert.fail
import org.junit.Test

class RuleResolverTest {

    @Test
    fun resolveUsesVersionSpecificSettingsWhenRomVersionMatches() {
        val fallback = setting("fallback")
        val matched = setting("matched")
        val config = ManufacturerConfig(
            comment = "test",
            defaultSettings = listOf(fallback),
            versionSpecifics = listOf(
                VersionSpecific(
                    versionMatchesRegex = "^V12.*",
                    comment = "MIUI 12",
                    settings = listOf(matched)
                )
            )
        )

        assertEquals(listOf(matched), RuleResolver.resolve(config, "V12.5"))
    }

    @Test
    fun resolveUsesDefaultSettingsWhenRomVersionDoesNotMatch() {
        val fallback = setting("fallback")
        val config = ManufacturerConfig(
            comment = "test",
            defaultSettings = listOf(fallback),
            versionSpecifics = listOf(
                VersionSpecific(
                    versionMatchesRegex = "^V12.*",
                    comment = "MIUI 12",
                    settings = listOf(setting("matched"))
                )
            )
        )

        assertEquals(listOf(fallback), RuleResolver.resolve(config, "V14.0"))
    }

    @Test
    fun validateRejectsDuplicateSettingIds() {
        val duplicate = setting("duplicate")

        expectIllegalArgument {
            RuleResolver.validate(listOf(duplicate, duplicate.copy(title = "second")))
        }
    }

    @Test
    fun validateRejectsSettingsWithoutNavigationInstruction() {
        val invalid = setting("invalid").copy(intent = IntentSpec())

        expectIllegalArgument {
            RuleResolver.validate(listOf(invalid))
        }
    }

    @Test
    fun validateRejectsInvalidRomVersionRegex() {
        val config = ManufacturerConfig(
            comment = "test",
            defaultSettings = listOf(setting("fallback")),
            versionSpecifics = listOf(
                VersionSpecific(
                    versionMatchesRegex = "[",
                    comment = "invalid",
                    settings = listOf(setting("matched"))
                )
            )
        )

        expectIllegalArgument {
            RuleResolver.validate(config)
        }
    }

    private fun setting(id: String) = SettingRule(
        id = id,
        title = id,
        description = "$id description",
        isCheckable = false,
        intent = IntentSpec(action = "android.settings.APPLICATION_DETAILS_SETTINGS")
    )

    private fun expectIllegalArgument(block: () -> Unit) {
        try {
            block()
            fail("Expected IllegalArgumentException")
        } catch (_: IllegalArgumentException) {
            // Expected.
        }
    }
}
