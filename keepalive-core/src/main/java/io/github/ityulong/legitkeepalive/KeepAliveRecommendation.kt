package io.github.ityulong.legitkeepalive

/**
 * A policy-compliant background reliability setting recommended for the
 * current device and OEM ROM.
 */
class KeepAliveRecommendation private constructor(
    val id: String,
    val title: String,
    val description: String,
    val isCheckable: Boolean
) {

    internal companion object {

        @JvmSynthetic
        fun create(
            id: String,
            title: String,
            description: String,
            isCheckable: Boolean
        ): KeepAliveRecommendation {
            return KeepAliveRecommendation(id, title, description, isCheckable)
        }
    }
}
