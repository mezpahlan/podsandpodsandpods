package uk.co.mezpahlan.pods.core

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigationevent.NavigationEventInfo
import androidx.navigationevent.compose.NavigationBackHandler
import androidx.navigationevent.compose.rememberNavigationEventState
import org.jetbrains.compose.reload.DevelopmentEntryPoint
import uk.co.mezpahlan.pods.core.AppDestinations.FAVOURITES
import uk.co.mezpahlan.pods.core.AppDestinations.HOME
import uk.co.mezpahlan.pods.core.AppDestinations.PROFILE

@Composable
@DevelopmentEntryPoint
fun PodsAndPodsAndPodsAndPodsApp() {
    val navEventState = rememberNavigationEventState(currentInfo = NavigationEventInfo.None)

    var currentDestination by rememberSaveable { mutableStateOf(HOME) }
    var selectedItem by rememberSaveable { mutableStateOf<Int?>(null) }

    NavigationBackHandler(
        state = navEventState,
        isBackEnabled = selectedItem != null,
        onBackCompleted = { selectedItem = null }
    )

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach {
                item(
                    icon = { Icon(it.icon, contentDescription = it.label) },
                    label = { Text(it.label) },
                    selected = it == currentDestination,
                    onClick = { currentDestination = it }
                )
            }
        },
        modifier = Modifier.safeContentPadding()
    ) {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            if (selectedItem != null) {
                SubscriptionDetail(
                    podcastId = selectedItem,
                    modifier = Modifier.padding(innerPadding),
                    onBack = { selectedItem = null })
            } else {
                when (currentDestination) {
                    HOME -> HomeDestination(onItemClicked = { selectedItem = it })
                    FAVOURITES -> FavouritesDestination(Modifier.padding(innerPadding))
                    PROFILE -> ProfileDestination(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

enum class AppDestinations(
    val label: String,
    val icon: ImageVector,
) {
    HOME("Home", Icons.Default.Home),
    FAVOURITES("Favourites", Icons.Default.Favorite),
    PROFILE("Profile", Icons.Default.AccountBox),
}