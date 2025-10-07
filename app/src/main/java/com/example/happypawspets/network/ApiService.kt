package com.example.happypawspets.network

import com.example.happypawspets.data.model.Product
import retrofit2.Response
import retrofit2.http.GET

// Data class for Laravel API response format
data class LaravelApiResponse(
    val success: Boolean,
    val data: List<Product>
)

interface ApiService {
    @GET("products")
    suspend fun getProducts(): Response<LaravelApiResponse>
}
