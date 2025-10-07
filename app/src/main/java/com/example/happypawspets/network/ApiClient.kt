package com.example.happypawspets.network

import com.google.gson.GsonBuilder
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object ApiClient {
    // Your real ngrok URL - now working and connected to port 8000!
    private const val BASE_URL = "https://gangliest-sonless-annita.ngrok-free.dev/api/v1/"

    // For Android Emulator (backup for local testing)
    // private const val BASE_URL = "http://10.0.2.2:8000/api/v1/"

    // Backup endpoints (you can add alternative tunnel services)
    private val BACKUP_URLS = listOf(
        "https://your-app.localhost.run/",
        "https://your-app.serveo.net/"
    )

    private val gson = GsonBuilder()
        .setLenient()
        .create()

    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .addInterceptor { chain ->
            val request = chain.request().newBuilder()
                .addHeader("ngrok-skip-browser-warning", "true")
                .addHeader("User-Agent", "HappyPawsApp/1.0")
                .build()
            chain.proceed(request)
        }
        .build()

    val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
            .create(ApiService::class.java)
    }
}
