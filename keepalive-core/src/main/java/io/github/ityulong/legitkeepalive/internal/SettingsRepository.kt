package io.github.ityulong.legitkeepalive.internal

import android.content.Context
import kotlinx.serialization.json.Json
import java.io.FileNotFoundException
import java.util.Locale

internal class SettingsRepository(
    private val context: Context,
    private val json: Json = Json {
        ignoreUnknownKeys = true
        isLenient = true
    }
) {

    fun load(manufacturer: String): ManufacturerConfig {
        val safeManufacturer = manufacturer
            .lowercase(Locale.ROOT)
            .replace(Regex("[^a-z0-9_-]"), "")
        val manufacturerConfig = safeManufacturer
            .takeIf(String::isNotBlank)
            ?.let { loadAsset("$ASSET_DIRECTORY/$it.json") }

        return manufacturerConfig
            ?: loadAsset("$ASSET_DIRECTORY/default.json")
            ?: error("LegitKeepAlive default configuration is missing.")
    }

    private fun loadAsset(path: String): ManufacturerConfig? {
        return try {
            val content = context.assets.open(path).bufferedReader().use { it.readText() }
            RuleResolver.validate(json.decodeFromString(ManufacturerConfig.serializer(), content))
        } catch (_: FileNotFoundException) {
            null
        }
    }

    private companion object {
        const val ASSET_DIRECTORY = "legitkeepalive"
    }
}
