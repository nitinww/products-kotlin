package com.example.products.repository

import com.example.products.network.RetrofitInstance

class ProductRepository {

    suspend fun getProducts() =
        RetrofitInstance.api.getProducts()
}
