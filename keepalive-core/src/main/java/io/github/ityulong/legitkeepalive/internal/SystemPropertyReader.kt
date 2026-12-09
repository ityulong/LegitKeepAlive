package io.github.ityulong.legitkeepalive.internal

import java.lang.reflect.Method

internal object SystemPropertyReader {

    private val getMethod: Method? by lazy {
        runCatching {
            Class.forName("android.os.SystemProperties")
                .getMethod("get", String::class.java, String::class.java)
        }.getOrNull()
    }

    fun get(key: String): String? = getWithMethod(key, getMethod)

    internal fun getWithMethod(key: String, method: Method?): String? {
        val propertyMethod = method ?: return null
        return runCatching {
            (propertyMethod.invoke(null, key, "") as? String)?.takeIf(String::isNotBlank)
        }.getOrNull()
    }
}
