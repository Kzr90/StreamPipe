package org.schabi.newpipe.ui.subscriptions

import android.graphics.Outline
import android.view.View
import android.view.ViewOutlineProvider
import android.widget.ImageView
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import org.schabi.newpipe.util.PicassoHelper

private val CircleOutline = object : ViewOutlineProvider() {
    override fun getOutline(view: View, outline: Outline) {
        outline.setOval(0, 0, view.width, view.height)
    }
}

@Composable
private fun Avatar(url: String?, size: Int) {
    AndroidView(
        factory = { context ->
            ImageView(context).apply {
                scaleType = ImageView.ScaleType.CENTER_CROP
                outlineProvider = CircleOutline
                clipToOutline = true
            }
        },
        update = { PicassoHelper.loadScaledDownThumbnail(it.context, url).into(it) },
        modifier = Modifier.size(size.dp)
    )
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ChannelCell(
    name: String,
    details: String,
    description: String?,
    avatarUrl: String?,
    grid: Boolean,
    onClick: () -> Unit,
    onLongClick: () -> Unit
) {
    val modifier = Modifier.fillMaxWidth()
        .combinedClickable(onClick = onClick, onLongClick = onLongClick)
    if (grid) {
        Column(modifier.padding(8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Avatar(avatarUrl, 72)
            Text(
                name,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.titleSmall
            )
            Text(
                details,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodySmall
            )
        }
    } else {
        ListItem(
            modifier = modifier,
            leadingContent = { Avatar(avatarUrl, 48) },
            headlineContent = { Text(name, maxLines = 1, overflow = TextOverflow.Ellipsis) },
            supportingContent = {
                Column {
                    Text(details)
                    if (!description.isNullOrEmpty()) {
                        Text(description, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    }
                }
            },
            colors = ListItemDefaults.colors(containerColor = Color.Transparent)
        )
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun GroupCard(iconRes: Int, name: String, onClick: () -> Unit, onLongClick: () -> Unit) {
    Column(
        Modifier.padding(4.dp)
            .size(width = 104.dp, height = 96.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.secondaryContainer)
            .combinedClickable(onClick = onClick, onLongClick = onLongClick)
            .padding(8.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(painterResource(iconRes), null, tint = MaterialTheme.colorScheme.onSecondaryContainer)
        Text(
            name,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSecondaryContainer,
            style = MaterialTheme.typography.labelMedium
        )
    }
}
