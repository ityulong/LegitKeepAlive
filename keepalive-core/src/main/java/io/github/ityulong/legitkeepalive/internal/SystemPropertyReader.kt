package io.github.ityulong.legitkeepalive.internal

internal object SystemPropertyReader {

    fun get(key: String): String? {
        return runCatching {
            val systemProperties = Class.forName("android.os.SystemProperties")
            val get = systemProperties.getMethod("get", String::class.java, String::class.java)
            (get.invoke(null, key, "") as? String)?.takeIf(String::isNotBlank)
        }.getOrNull()
    }
}
