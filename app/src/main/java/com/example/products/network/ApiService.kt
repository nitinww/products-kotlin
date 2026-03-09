package com.example.products.network

import com.example.products.model.Product
import retrofit2.http.GET

interface ApiService {
    @GET("products")
    suspend fun getProducts():List<Product>
}
