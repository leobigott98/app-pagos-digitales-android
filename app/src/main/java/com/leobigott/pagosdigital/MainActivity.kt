package com.leobigott.pagosdigital

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.leobigott.pagosdigital.core.ui.theme.PagosDigitalTheme
import com.leobigott.pagosdigital.navigation.AppRoot
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PagosDigitalTheme {
                AppRoot()
            }
        }
    }
}
