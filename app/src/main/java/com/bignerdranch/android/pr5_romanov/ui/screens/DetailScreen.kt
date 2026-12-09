package com.bignerdranch.android.pr5_romanov.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Call
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.bignerdranch.android.pr5_romanov.data.Product
import com.bignerdranch.android.pr5_romanov.data.ProductRepository
import com.bignerdranch.android.pr5_romanov.ui.navigation.AppNavHost

@Preview(showBackground = true)
@Composable
fun DetailScreenPreview() {
    val navController = rememberNavController()
    AppNavHost(navController = navController)
    DetailScreen(0, navController)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(productId: Int, navHostController: NavHostController) {
    var product = ProductRepository.getById(productId)


    if (product == null)
    {
        product = Product(
            id = -1,
            name = "Ошибка",
            amount = -1,
            price = 0.0,
            category = ""
        )
    }

    val currentContext = LocalContext.current

    Box(modifier = Modifier.safeDrawingPadding()) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Детали продукта") },
                navigationIcon = {
                    IconButton(onClick = { navHostController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Назад"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(15.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = product.name,
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = "Кол-во: ${product.amount}",
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = ProductRepository.formatPrice(product.price),
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = "Категория: ${product.category}",
                style = MaterialTheme.typography.bodyLarge
            )
            Button(onClick = {
                val intent = Intent(Intent.ACTION_DIAL).apply {
                    data = Uri.parse("tel:+712341515")
                }
                currentContext.startActivity(intent)
            }, modifier = Modifier.fillMaxWidth()) {
                Icon(Icons.Default.Call, contentDescription = "Звонок магазину")
                Text(text = "Звонок магазину")
            }
        }
    }

    }
}