package com.serhii.nbadata.app

import android.os.Bundle
import android.view.Surface
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Surface
import com.serhii.nbadata.app.navigation.MainNavHost
import com.serhii.nbadata.app.ui.DefaultScaffold
import com.serhii.nbadata.app.ui.theme.NbaDataTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NbaDataTheme {
                Surface {
                    MainNavHost()
                }
            }
        }
    }
}