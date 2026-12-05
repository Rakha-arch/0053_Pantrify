package com.example.pantrify.network

import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import java.util.concurrent.TimeUnit
import retrofit2.converter.gson.GsonConverterFactory

object SessionStore { var accessToken: String? = null; var refreshToken: String? = null }

object RetrofitClient {
    private val authInterceptor = Interceptor { chain ->
        val request = chain.request().newBuilder().apply {
            SessionStore.accessToken?.let { header("Authorization", "Bearer $it") }
        }.build()
        chain.proceed(request)
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(authInterceptor)
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(20, TimeUnit.SECONDS)
        .writeTimeout(20, TimeUnit.SECONDS)
        .build()

    private var cachedUrl: String? = null
    private var cachedService: ApiService? = null

    /** Dibangun ulang otomatis saat alamat server diubah dari layar login. */
    val apiService: ApiService
        get() {
            val base = ServerConfig.baseUrl
            synchronized(this) {
                val current = cachedService
                if (current != null && cachedUrl == base) return current
                val service = Retrofit.Builder()
                    .baseUrl(base)
                    .client(client)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build()
                    .create(ApiService::class.java)
                cachedUrl = base
                cachedService = service
                return service
            }
        }
}
