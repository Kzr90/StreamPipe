package org.schabi.newpipe.ui.search

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import org.schabi.newpipe.R
import org.schabi.newpipe.ui.theme.PipePipeTheme

object SuggestionRow {
    @OptIn(ExperimentalFoundationApi::class)
    @JvmStatic
    fun bind(
        view: ComposeView,
        query: String,
        fromHistory: Boolean,
        onClick: Runnable,
        onLongClick: Runnable,
        onInsert: Runnable
    ) {
        view.setContent {
            PipePipeTheme {
                ListItem(
                    headlineContent = {
                        Text(query, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    },
                    modifier = Modifier.combinedClickable(
                        onClick = { onClick.run() },
                        onLongClick = { onLongClick.run() }
                    ),
                    leadingContent = {
                        val icon = if (fromHistory) R.drawable.ic_history else R.drawable.ic_search
                        Icon(painterResource(icon), null)
                    },
                    trailingContent = {
                        IconButton(onClick = { onInsert.run() }) {
                            Icon(
                                painterResource(R.drawable.ic_search_add),
                                stringResource(R.string.search_suggestion_insert)
                            )
                        }
                    },
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent)
                )
            }
        }
    }
}
