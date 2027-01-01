package org.schabi.newpipe.ui.main

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import org.schabi.newpipe.ui.theme.PipePipeTheme

data class MainNavigationItem(val iconRes: Int, val label: String)

class MainNavigationState {
    var items by mutableStateOf(emptyList<MainNavigationItem>())
    var selected by mutableIntStateOf(0)
    var bottom by mutableStateOf(false)
    var rail by mutableStateOf(false)
}

fun interface MainNavigationListener {
    fun onSelect(position: Int)
}

object MainNavigation {
    @JvmStatic
    fun attach(view: ComposeView, state: MainNavigationState, listener: MainNavigationListener) {
        view.setViewCompositionStrategy(
            ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed
        )
        view.setContent { PipePipeTheme { Navigation(state, listener) } }
    }
}

@Composable
private fun ItemIcon(item: MainNavigationItem, description: String?) {
    Icon(painterResource(item.iconRes), contentDescription = description)
}

@Composable
private fun ItemLabel(item: MainNavigationItem) {
    Text(item.label, maxLines = 1, overflow = TextOverflow.Ellipsis)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun Navigation(state: MainNavigationState, listener: MainNavigationListener) {
    val items = state.items
    if (items.isEmpty()) return
    val selected = state.selected.coerceIn(0, items.lastIndex)
    val noInsets = WindowInsets(0, 0, 0, 0)
    val tabs: @Composable () -> Unit = {
        items.forEachIndexed { index, item ->
            Tab(
                selected = index == selected,
                onClick = { listener.onSelect(index) },
                icon = { ItemIcon(item, item.label) }
            )
        }
    }
    when {
        state.rail -> NavigationRail(
            Modifier.fillMaxHeight().width(88.dp),
            windowInsets = noInsets
        ) {
            Column(
                Modifier.verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                items.forEachIndexed { index, item ->
                    NavigationRailItem(
                        selected = index == selected,
                        onClick = { listener.onSelect(index) },
                        icon = { ItemIcon(item, null) },
                        label = { ItemLabel(item) }
                    )
                }
            }
        }
        state.bottom && items.size <= 5 -> NavigationBar(windowInsets = noInsets) {
            items.forEachIndexed { index, item ->
                NavigationBarItem(
                    selected = index == selected,
                    onClick = { listener.onSelect(index) },
                    icon = { ItemIcon(item, null) },
                    label = { ItemLabel(item) }
                )
            }
        }
        items.size <= 5 -> PrimaryTabRow(selectedTabIndex = selected) { tabs() }
        else -> PrimaryScrollableTabRow(selectedTabIndex = selected, edgePadding = 0.dp) {
            tabs()
        }
    }
}
