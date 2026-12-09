package io.github.ityulong.legitkeepalive.internal

import android.app.AppOpsManager
import android.content.Context
import android.net.ConnectivityManager
import android.os.PowerManager
import android.os.Process
import android.provider.Settings
import java.lang.reflect.Method

internal object StatusChecker {

    private const val OP_XIAOMI_BACKGROUND_POPUP = 10021
    private const val OP_XIAOMI_SHOW_WHEN_LOCKED = 10020

    private val checkOpNoThrowMethod: Method? by lazy {
        runCatching {
            AppOpsManager::class.java.getMethod(
                "checkOpNoThrow",
                Int::class.java,
                Int::class.java,
                String::class.java
            )
        }.getOrNull()
    }

    fun check(id: String, context: Context): Boolean? {
        return when (id) {
            "battery_optimization" -> isIgnoringBatteryOptimizations(context)
            "background_data" -> isBackgroundDataAllowed(context)
            "alert_window" -> Settings.canDrawOverlays(context)
            "xiaomi_background_popup" -> checkXiaomiOp(context, OP_XIAOMI_BACKGROUND_POPUP)
            "xiaomi_lock_popup" -> checkXiaomiOp(context, OP_XIAOMI_SHOW_WHEN_LOCKED)
            else -> null
        }
    }

    private fun isIgnoringBatteryOptimizations(context: Context): Boolean {
        val powerManager = context.getSystemService(PowerManager::class.java) ?: return false
        return powerManager.isIgnoringBatteryOptimizations(context.packageName)
    }

    private fun isBackgroundDataAllowed(context: Context): Boolean {
        val connectivityManager =
            context.getSystemService(ConnectivityManager::class.java) ?: return false
        return connectivityManager.restrictBackgroundStatus !=
            ConnectivityManager.RESTRICT_BACKGROUND_STATUS_ENABLED
    }

    private fun checkXiaomiOp(context: Context, operation: Int): Boolean {
        return checkXiaomiOpWithMethod(context, operation, checkOpNoThrowMethod)
    }

    internal fun checkXiaomiOpWithMethod(
        context: Context,
        operation: Int,
        method: Method?
    ): Boolean {
        val appOpsManager = context.getSystemService(AppOpsManager::class.java) ?: return false
        val checkOpMethod = method ?: return false
        return runCatching {
            checkOpMethod.invoke(appOpsManager, operation, Process.myUid(), context.packageName) ==
                AppOpsManager.MODE_ALLOWED
        }.getOrDefault(false)
    }
}
