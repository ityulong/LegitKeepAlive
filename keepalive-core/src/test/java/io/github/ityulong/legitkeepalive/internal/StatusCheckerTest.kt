package io.github.ityulong.legitkeepalive.internal

import android.app.AppOpsManager
import android.content.Context
import android.content.ContextWrapper
import android.os.Process
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.Shadows

@RunWith(RobolectricTestRunner::class)
class StatusCheckerTest {

    @Test
    fun checkReturnsTrueWhenXiaomiBackgroundPopupOpIsAllowed() {
        val context = RuntimeEnvironment.getApplication()
        val appOpsManager = context.getSystemService(AppOpsManager::class.java)
        Shadows.shadowOf(appOpsManager).setMode(
            10021,
            Process.myUid(),
            context.packageName,
            AppOpsManager.MODE_ALLOWED
        )

        assertEquals(true, StatusChecker.check("xiaomi_background_popup", context))
    }

    @Test
    fun checkReturnsFalseWhenXiaomiBackgroundPopupOpIsDenied() {
        val context = RuntimeEnvironment.getApplication()
        val appOpsManager = context.getSystemService(AppOpsManager::class.java)
        Shadows.shadowOf(appOpsManager).setMode(
            10021,
            Process.myUid(),
            context.packageName,
            AppOpsManager.MODE_IGNORED
        )

        assertEquals(false, StatusChecker.check("xiaomi_background_popup", context))
    }

    @Test
    fun checkReturnsTrueWhenXiaomiLockPopupOpIsAllowed() {
        val context = RuntimeEnvironment.getApplication()
        val appOpsManager = context.getSystemService(AppOpsManager::class.java)
        Shadows.shadowOf(appOpsManager).setMode(
            10020,
            Process.myUid(),
            context.packageName,
            AppOpsManager.MODE_ALLOWED
        )

        assertEquals(true, StatusChecker.check("xiaomi_lock_popup", context))
    }

    @Test
    fun checkReturnsFalseWhenXiaomiLockPopupOpIsDenied() {
        val context = RuntimeEnvironment.getApplication()
        val appOpsManager = context.getSystemService(AppOpsManager::class.java)
        Shadows.shadowOf(appOpsManager).setMode(
            10020,
            Process.myUid(),
            context.packageName,
            AppOpsManager.MODE_ERRORED
        )

        assertEquals(false, StatusChecker.check("xiaomi_lock_popup", context))
    }

    @Test
    fun checkReturnsFalseWhenAppOpsServiceIsMissing() {
        val baseContext = RuntimeEnvironment.getApplication()
        val missingServiceContext = object : ContextWrapper(baseContext) {
            override fun getSystemService(name: String): Any? {
                return if (name == Context.APP_OPS_SERVICE) null else super.getSystemService(name)
            }
        }

        assertEquals(false, StatusChecker.check("xiaomi_background_popup", missingServiceContext))
    }

    @Test
    fun checkXiaomiOpReturnsFalseWhenReflectionMethodIsUnavailable() {
        val context = RuntimeEnvironment.getApplication()

        assertFalse(StatusChecker.checkXiaomiOpWithMethod(context, 10021, null))
    }

    @Test
    fun checkXiaomiOpReturnsFalseWhenReflectionInvocationThrows() {
        val context = RuntimeEnvironment.getApplication()
        val incompatibleMethod = String::class.java.getMethod("length")

        assertFalse(StatusChecker.checkXiaomiOpWithMethod(context, 10021, incompatibleMethod))
    }

    @Test
    fun checkReturnsNullForUnknownRecommendationId() {
        val context = RuntimeEnvironment.getApplication()

        assertNull(StatusChecker.check("unknown_check_id", context))
    }
}
