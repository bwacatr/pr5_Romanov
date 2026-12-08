package com.bignerdranch.android.pr5_romanov.ui.screens

import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.bignerdranch.android.pr5_romanov.data.Product
import com.bignerdranch.android.pr5_romanov.data.ProductRepository

@Preview(showBackground = true)
@Composable
fun ListScreenPreview() {
    val navController = rememberNavController()
    ListScreen(navController = navController)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(navController: NavHostController) {

    var isDark by remember {mutableStateOf(false)}


    MaterialTheme(
        colorScheme = if (isDark) darkColorScheme() else lightColorScheme()

    ) {
        Box(modifier = Modifier.safeDrawingPadding()){
        Scaffold (
            topBar = {
                TopAppBar(
                    title = {Text("Продукты")},
                    actions = {
                        IconButton(onClick = {isDark = !isDark}) {
                            Icon(
                                imageVector = Icons.Rounded.Settings,
                                contentDescription = "Сменить тему"
                            )
                        }
                    }
                )
            }
        ) { paddingValues ->
            LazyColumn(
               modifier = Modifier.padding(paddingValues)
            ) {
                items(ProductRepository.products) { product ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)
                            .clickable {
                                navController.navigate("detail/${product.id}")
                            },
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = product.name, style = MaterialTheme.typography.bodyMedium)
                            Text(text = "Количество: ${ProductRepository.formatAmount(product.amount)}", style = MaterialTheme.typography.bodyMedium)
                        }
                    }

                }
            }
        }
        }


    }
}