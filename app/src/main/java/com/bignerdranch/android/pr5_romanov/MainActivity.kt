package com.bignerdranch.android.pr5_romanov

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.bignerdranch.android.pr5_romanov.ui.navigation.AppNavHost
import com.bignerdranch.android.pr5_romanov.ui.screens.ListScreen
import com.bignerdranch.android.pr5_romanov.ui.theme.Pr5_RomanovTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Pr5_RomanovTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Greeting("Android")
                }
            }
        }


    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    AppNavHost(navController = navController)

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Pr5_RomanovTheme {
        Greeting("Android")
    }
}