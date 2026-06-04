package io.github.ityulong.legitkeepalive.internal

import android.Manifest
import android.content.ComponentName
import android.content.Intent
import android.net.Uri
import android.provider.Settings

internal object SettingsIntentFactory {

    fun create(packageName: String, spec: IntentSpec): Intent? {
        if (spec.isEmpty) return null

        val packageUri = Uri.fromParts("package", packageName, null)
        val permissionIntent = when (spec.permission) {
            Manifest.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS ->
                Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS, packageUri)

            Manifest.permission.SYSTEM_ALERT_WINDOW ->
                Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, packageUri)

            null -> null
            else -> Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, packageUri)
        }

        val intent = permissionIntent ?: configuredIntent(spec, packageUri) ?: return null

        intent.putExtra("package_name", packageName)
        intent.putExtra("extra_pkgname", packageName)
        return intent
    }

    private fun configuredIntent(spec: IntentSpec, packageUri: Uri): Intent? {
        val intent = Intent()
        var hasInstruction = false

        spec.action?.takeIf(String::isNotBlank)?.let {
            intent.action = it
            hasInstruction = true
        }

        spec.component?.takeIf(String::isNotBlank)?.let { flattenedName ->
            val component = ComponentName.unflattenFromString(flattenedName)
                ?: return if (hasInstruction) intent.apply { data = packageUri } else null
            intent.component = component
            hasInstruction = true
        }

        return intent.takeIf { hasInstruction }?.apply { data = packageUri }
    }
}
