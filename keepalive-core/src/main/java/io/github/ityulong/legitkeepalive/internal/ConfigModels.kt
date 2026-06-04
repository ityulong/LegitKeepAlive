package io.github.ityulong.legitkeepalive.internal

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class ManufacturerConfig(
    val comment: String,
    @SerialName("os_version_property")
    val osVersionProperty: String? = null,
    @SerialName("default_settings")
    val defaultSettings: List<SettingRule>,
    @SerialName("version_specifics")
    val versionSpecifics: List<VersionSpecific> = emptyList()
)

@Serializable
internal data class VersionSpecific(
    @SerialName("version_matches_regex")
    val versionMatchesRegex: String,
    val comment: String,
    val settings: List<SettingRule>
)

@Serializable
internal data class SettingRule(
    val id: String,
    val title: String,
    val description: String,
    @SerialName("is_checkable")
    val isCheckable: Boolean = false,
    val intent: IntentSpec
)

@Serializable
internal data class IntentSpec(
    val action: String? = null,
    val permission: String? = null,
    val component: String? = null
) {
    val isEmpty: Boolean
        get() = action.isNullOrBlank() && permission.isNullOrBlank() && component.isNullOrBlank()
}
