package uk.co.mezpahlan.pods

import androidx.compose.ui.window.singleWindowApplication
import uk.co.mezpahlan.pods.core.PodsAndPodsAndPodsAndPodsApp
import uk.co.mezpahlan.pods.core.ui.theme.PodsAndPodsAndPodsAndPodsTheme

fun main() = singleWindowApplication(title = "Pods And Pods And Pods And Pods") {
    PodsAndPodsAndPodsAndPodsTheme {
        PodsAndPodsAndPodsAndPodsApp()
    }
}