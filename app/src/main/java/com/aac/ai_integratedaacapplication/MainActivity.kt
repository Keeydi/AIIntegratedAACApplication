package com.aac.ai_integratedaacapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.aac.ai_integratedaacapplication.navigation.AACNavGraph
import com.aac.ai_integratedaacapplication.ui.theme.AIIntegratedAACApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AIIntegratedAACApplicationTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    AACNavGraph(onQuit = { finish() })
                }
            }
        }
    }
}
