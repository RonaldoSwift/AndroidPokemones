package com.ronaldovargas.androidpokemones.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.ronaldovargas.androidpokemones.presentation.Navigation.AppNavigation
import com.ronaldovargas.androidpokemones.presentation.ui.theme.AndroidPokemonesTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AndroidPokemonesTheme {
                AppNavigation()
            }
        }
    }
}