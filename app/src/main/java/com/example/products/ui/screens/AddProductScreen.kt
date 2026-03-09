package com.example.products.ui.screens

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.products.model.Product
import com.example.products.viewmodel.ProductViewModel

@Composable
fun AddProductScreen(navController:NavController,viewModel:ProductViewModel){

    var title by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    Column(modifier=Modifier.padding(16.dp)){

        TextField(value=title,onValueChange={title=it},label={Text("Title")})

        TextField(value=price,onValueChange={price=it},label={Text("Price")})

        TextField(value=description,onValueChange={description=it},label={Text("Description")})

        Spacer(modifier=Modifier.height(16.dp))

        Button(onClick={

            if(title.isNotEmpty() && price.isNotEmpty()){

                viewModel.addProduct(
                    Product(
                        id=viewModel.productList.size+1,
                        title=title,
                        price=price.toDouble(),
                        description=description,
                        image=""
                    )
                )

                navController.popBackStack()

            }

        }){

            Text("Save")

        }

    }

}
