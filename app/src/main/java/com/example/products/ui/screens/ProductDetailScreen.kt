package com.example.products.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ProductDetailScreen(title:String,price:String,description:String){

    Column(modifier=Modifier.padding(16.dp)){

        Text("Title: $title")

        Spacer(modifier=Modifier.height(8.dp))

        Text("Price: ₹$price")

        Spacer(modifier=Modifier.height(8.dp))

        Text("Description: $description")

    }

}
