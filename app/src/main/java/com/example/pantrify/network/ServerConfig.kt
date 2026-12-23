package com.example.pantrify.network

import android.content.Context
import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.util.concurrent.TimeUnit

/**
 * Alamat backend ditentukan otomatis: aplikasi menguji beberapa kandidat
 * (alamat tersimpan, alamat bawaan sesuai emulator/perangkat, dan loopback)
 * lalu memakai yang benar-benar menjawab. Tidak perlu diisi manual saat demo.
 */
object ServerConfig {
    private const val TAG = "ServerConfig"
    private const val PREFS = "pantrify_settings"
    private const val KEY_BASE_URL = "api_base_url"

    /** Emulator memetakan host laptop ke 10.0.2.2 (lewat antarmuka eth0). */
    private const val EMULATOR_BASE_URL = "http://10.0.2.2:8000/"

    /** Perangkat fisik memakai IP laptop pada Wi-Fi yang sama. */
    private const val DEVICE_BASE_URL = "http://192.168.1.15:8000/"

    /** Dipakai bila port 8000 diteruskan dengan: adb reverse tcp:8000 tcp:8000 */
    private const val LOOPBACK_BASE_URL = "http://127.0.0.1:8000/"

    private var preferences: android.content.SharedPreferences? = null

    @Volatile
    private var resolved: String? = null

    private val probeClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(2, TimeUnit.SECONDS)
            .readTimeout(2, TimeUnit.SECONDS)
            .build()
    }

    fun init(context: Context) {
        preferences = context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
    }

    private fun isEmulator(): Boolean {
        val fingerprint = android.os.Build.FINGERPRINT ?: ""
        val model = android.os.Build.MODEL ?: ""
        return fingerprint.startsWith("generic") || fingerprint.contains("emulator") ||
            model.contains("Emulator") || model.contains("sdk_gphone") ||
            model.contains("Android SDK built for")
    }

    val defaultBaseUrl: String
        get() = if (isEmulator()) EMULATOR_BASE_URL else DEVICE_BASE_URL

    val baseUrl: String
        get() = resolved ?: preferences?.getString(KEY_BASE_URL, null) ?: defaultBaseUrl

    fun setBaseUrl(raw: String) {
        val normalized = normalize(raw)
        preferences?.edit()?.putString(KEY_BASE_URL, normalized)?.apply()
        resolved = normalized
    }

    fun resetBaseUrl() {
        preferences?.edit()?.remove(KEY_BASE_URL)?.apply()
        resolved = null
    }

    fun normalize(raw: String): String {
        val trimmed = raw.trim()
        if (trimmed.isEmpty()) return defaultBaseUrl
        val withScheme =
            if (trimmed.startsWith("http://") || trimmed.startsWith("https://")) trimmed
            else "http://$trimmed"
        return if (withScheme.endsWith("/")) withScheme else "$withScheme/"
    }

    /** Menentukan alamat yang bisa dipakai; hasilnya di-cache sampai aplikasi ditutup. */
    suspend fun resolve(): String = withContext(Dispatchers.IO) {
        val cached = resolved
        if (cached != null) return@withContext cached

        val candidates = buildList {
            preferences?.getString(KEY_BASE_URL, null)?.let { add(it) }
            add(LOOPBACK_BASE_URL)
            add(defaultBaseUrl)
            add(DEVICE_BASE_URL)
            add(EMULATOR_BASE_URL)
        }.distinct()

        for (candidate in candidates) {
            if (reachable(candidate)) {
                resolved = candidate
                Log.i(TAG, "backend dipakai: $candidate")
                return@withContext candidate
            }
            Log.w(TAG, "backend tidak terjangkau: $candidate")
        }
        val fallback = defaultBaseUrl
        resolved = fallback
        Log.w(TAG, "semua kandidat gagal, memakai $fallback")
        fallback
    }

    private fun reachable(base: String): Boolean = runCatching {
        val request = Request.Builder().url(base + "api/health").get().build()
        probeClient.newCall(request).execute().use { it.isSuccessful }
    }.getOrDefault(false)
}
