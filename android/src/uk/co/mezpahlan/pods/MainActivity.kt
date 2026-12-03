package uk.co.mezpahlan.pods

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import uk.co.mezpahlan.pods.core.PodsAndPodsAndPodsAndPodsApp
import uk.co.mezpahlan.pods.core.ui.theme.PodsAndPodsAndPodsAndPodsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PodsAndPodsAndPodsAndPodsTheme {
                PodsAndPodsAndPodsAndPodsApp()
            }
        }
    }
}