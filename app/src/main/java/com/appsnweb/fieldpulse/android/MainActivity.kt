package com.appsnweb.fieldpulse.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.appsnweb.fieldpulse.android.core.ui.theme.FieldPulseTheme
import com.appsnweb.fieldpulse.android.navigation.FieldPulseNavHost
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            FieldPulseTheme {
                FieldPulseNavHost()
            }
        }
    }
}