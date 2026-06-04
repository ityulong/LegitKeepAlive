package io.github.ityulong.legitkeepalive

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.os.Build
import io.github.ityulong.legitkeepalive.internal.RuleResolver
import io.github.ityulong.legitkeepalive.internal.SettingsIntentFactory
import io.github.ityulong.legitkeepalive.internal.SettingsRepository
import io.github.ityulong.legitkeepalive.internal.StatusChecker
import io.github.ityulong.legitkeepalive.internal.SystemPropertyReader
import java.util.Locale

/**
 * Public entry point for OEM-specific background reliability guidance.
 */
class LegitKeepAlive private constructor(context: Context) {

    private val appContext = context.applicationContext
    private val repository = SettingsRepository(appContext)
    private val rules by lazy {
        val manufacturer = Build.MANUFACTURER.lowercase(Locale.ROOT)
        val config = repository.load(manufacturer)
        val romVersion = config.osVersionProperty?.let(SystemPropertyReader::get)
        RuleResolver.resolve(config, romVersion)
    }

    /**
     * Returns the settings recommendations that best match the current OEM ROM.
     */
    fun recommendations(): List<KeepAliveRecommendation> {
        return rules.map { rule ->
            KeepAliveRecommendation.create(
                id = rule.id,
                title = rule.title,
                description = rule.description,
                isCheckable = rule.isCheckable
            )
        }
    }

    /**
     * Returns true or false when the recommendation can be checked, otherwise
     * null when Android or the OEM does not expose a reliable status API.
     */
    fun isEnabled(recommendation: KeepAliveRecommendation): Boolean? {
        if (!recommendation.isCheckable) return null
        return StatusChecker.check(recommendation.id, appContext)
    }

    /**
     * Creates the Android settings intent without starting it.
     */
    fun createSettingsIntent(recommendation: KeepAliveRecommendation): Intent? {
        val intentSpec = rules.firstOrNull { it.id == recommendation.id }?.intent ?: return null
        return SettingsIntentFactory.create(appContext.packageName, intentSpec)
            ?.apply {
                putExtra("package_label", appLabel())
            }
    }

    /**
     * Opens the recommendation's settings page and returns a non-throwing
     * result that consumers can present to users.
     */
    fun openSettings(
        context: Context,
        recommendation: KeepAliveRecommendation
    ): OpenSettingsResult {
        val intent = createSettingsIntent(recommendation) ?: return OpenSettingsResult.UNSUPPORTED
        if (context !is Activity) {
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }

        return try {
            context.startActivity(intent)
            OpenSettingsResult.OPENED
        } catch (_: ActivityNotFoundException) {
            OpenSettingsResult.UNSUPPORTED
        } catch (_: SecurityException) {
            OpenSettingsResult.FAILED
        } catch (_: RuntimeException) {
            OpenSettingsResult.FAILED
        }
    }

    private fun appLabel(): String {
        return runCatching {
            appContext.applicationInfo.loadLabel(appContext.packageManager).toString()
        }.getOrDefault(appContext.packageName)
    }

    companion object {
        @JvmStatic
        fun create(context: Context): LegitKeepAlive = LegitKeepAlive(context)
    }
}
