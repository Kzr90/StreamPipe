package org.schabi.newpipe.ui.feed

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import org.schabi.newpipe.R
import org.schabi.newpipe.ui.theme.PipePipeTheme

class FeedHeaderState {
    var title by mutableStateOf("")
    var warning by mutableStateOf<String?>(null)
}

@OptIn(ExperimentalFoundationApi::class)
fun ComposeView.showFeedHeader(
    state: FeedHeaderState,
    onRefresh: () -> Unit,
    onShowNotLoaded: () -> Unit
) {
    setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
    setContent {
        PipePipeTheme {
            Row(
                Modifier.fillMaxWidth()
                    .padding(horizontal = 12.dp)
                    .background(
                        MaterialTheme.colorScheme.surfaceContainer,
                        RoundedCornerShape(16.dp)
                    )
                    .padding(start = 16.dp, top = 8.dp, end = 8.dp, bottom = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text(
                        state.title,
                        color = MaterialTheme.colorScheme.onSurface,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    state.warning?.let {
                        Text(
                            it,
                            Modifier.combinedClickable(
                                onClick = onRefresh,
                                onLongClick = onShowNotLoaded
                            ).padding(vertical = 4.dp),
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                }
                FilledTonalIconButton(onClick = onRefresh) {
                    Icon(
                        painterResource(R.drawable.ic_refresh),
                        stringResource(R.string.feed_refresh_description)
                    )
                }
            }
        }
    }
}
