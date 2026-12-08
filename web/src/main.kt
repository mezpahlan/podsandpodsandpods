import androidx.compose.ui.window.ComposeViewport
import kotlinx.browser.document
import uk.co.mezpahlan.pods.core.PodsAndPodsAndPodsAndPodsApp
import uk.co.mezpahlan.pods.core.ui.theme.PodsAndPodsAndPodsAndPodsTheme

fun main() {
    ComposeViewport(document.body!!) {
        PodsAndPodsAndPodsAndPodsTheme {
            PodsAndPodsAndPodsAndPodsApp()
        }
    }
}