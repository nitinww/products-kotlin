package com.example.products.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.products.model.Product
import com.example.products.repository.ProductRepository
import kotlinx.coroutines.launch

class ProductViewModel:ViewModel(){

    private val repository = ProductRepository()

    var productList = mutableStateListOf<Product>()

    fun fetchProducts(){

        viewModelScope.launch {

            try{

                val result = repository.getProducts()
                productList.clear()
                productList.addAll(result)

            }catch (e:Exception){
                e.printStackTrace()
            }

        }
    }

    fun addProduct(product:Product){
        productList.add(product)
    }
}
