package org.schabi.newpipe.ui.playlist

import android.widget.ImageView
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import org.schabi.newpipe.R
import org.schabi.newpipe.ui.theme.PipePipeTheme
import org.schabi.newpipe.util.PicassoHelper

class PlaylistHeaderState {
    var title by mutableStateOf("")
    var uploader by mutableStateOf("")
    var streamCount by mutableStateOf("")
    var avatarUrl by mutableStateOf<String?>(null)
    var isMix by mutableStateOf(false)
    var onUploaderClick by mutableStateOf<Runnable?>(null)
}

object PlaylistHeader {
    @JvmStatic
    fun attach(view: ComposeView, state: PlaylistHeaderState, picassoTag: Any) {
        view.setContent {
            PipePipeTheme {
                Column(
                    Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        state.title,
                        Modifier.semantics { heading() },
                        color = MaterialTheme.colorScheme.onSurface,
                        style = MaterialTheme.typography.headlineSmall
                    )
                    val click = state.onUploaderClick
                    Row(
                        Modifier.fillMaxWidth()
                            .clickable(enabled = click != null) { click?.run() }
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val avatar = Modifier.size(40.dp)
                        if (state.isMix) {
                            Icon(
                                painterResource(R.drawable.ic_radio),
                                null,
                                avatar,
                                MaterialTheme.colorScheme.onSurface
                            )
                        } else {
                            val url = state.avatarUrl
                            AndroidView(
                                factory = { ImageView(it) },
                                update = {
                                    PicassoHelper.loadAvatar(url).tag(picassoTag).into(it)
                                },
                                modifier = avatar.clip(CircleShape)
                            )
                        }
                        Column {
                            Text(
                                state.uploader,
                                color = MaterialTheme.colorScheme.onSurface,
                                style = MaterialTheme.typography.titleSmall
                            )
                            Text(
                                state.streamCount,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }
        }
    }
}
