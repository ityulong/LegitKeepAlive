package io.github.ityulong.legitkeepalive.internal

internal object RuleResolver {

    fun resolve(config: ManufacturerConfig, romVersion: String?): List<SettingRule> {
        val selected = config.versionSpecifics
            .firstOrNull { version ->
                !romVersion.isNullOrBlank() && Regex(version.versionMatchesRegex).matches(romVersion)
            }
            ?.settings
            ?: config.defaultSettings

        return validate(selected)
    }

    fun validate(config: ManufacturerConfig): ManufacturerConfig {
        validate(config.defaultSettings)
        config.versionSpecifics.forEach { version ->
            require(version.versionMatchesRegex.isNotBlank()) {
                "ROM version match expression must not be blank."
            }
            runCatching { Regex(version.versionMatchesRegex) }
                .getOrElse { cause ->
                    throw IllegalArgumentException(
                        "Invalid ROM version match expression: ${version.versionMatchesRegex}",
                        cause
                    )
                }
            validate(version.settings)
        }
        return config
    }

    fun validate(settings: List<SettingRule>): List<SettingRule> {
        require(settings.isNotEmpty()) { "At least one keep-alive setting is required." }

        val duplicateIds = settings.groupingBy(SettingRule::id)
            .eachCount()
            .filterValues { count -> count > 1 }
            .keys
        require(duplicateIds.isEmpty()) {
            "Duplicate keep-alive setting IDs: ${duplicateIds.joinToString()}"
        }

        settings.forEach { setting ->
            require(setting.id.isNotBlank()) { "Keep-alive setting ID must not be blank." }
            require(setting.title.isNotBlank()) { "Keep-alive setting title must not be blank." }
            require(!setting.intent.isEmpty) {
                "Keep-alive setting '${setting.id}' must define a navigation instruction."
            }
        }

        return settings
    }
}
