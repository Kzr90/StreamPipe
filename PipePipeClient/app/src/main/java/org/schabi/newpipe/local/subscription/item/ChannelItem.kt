package org.schabi.newpipe.local.subscription.item

import androidx.compose.ui.platform.ComposeView
import org.schabi.newpipe.ui.subscriptions.ChannelCell
import org.schabi.newpipe.ui.theme.PipePipeTheme
import android.content.Context
import com.xwray.groupie.GroupieViewHolder
import com.xwray.groupie.Item
import org.schabi.newpipe.R
import org.schabi.newpipe.extractor.channel.ChannelInfoItem
import org.schabi.newpipe.util.Localization
import org.schabi.newpipe.util.OnClickGesture

class ChannelItem(
    val infoItem: ChannelInfoItem,
    private val subscriptionId: Long = -1L,
    var itemVersion: ItemVersion = ItemVersion.NORMAL,
    var gesturesListener: OnClickGesture<ChannelInfoItem>? = null
) : Item<GroupieViewHolder>() {
    override fun getId(): Long = if (subscriptionId == -1L) super.getId() else subscriptionId

    enum class ItemVersion { NORMAL, MINI, GRID }

    override fun getLayout(): Int = R.layout.compose_channel_item

    override fun bind(viewHolder: GroupieViewHolder, position: Int) {
        val view = viewHolder.itemView as ComposeView
        val details = getDetailLine(view.context)
        val description = if (itemVersion == ItemVersion.NORMAL) infoItem.description else null
        val grid = itemVersion == ItemVersion.GRID
        view.setContent {
            PipePipeTheme {
                ChannelCell(
                    infoItem.name.orEmpty(),
                    details,
                    description,
                    infoItem.thumbnailUrl,
                    grid,
                    onClick = { gesturesListener?.selected(infoItem) },
                    onLongClick = { gesturesListener?.held(infoItem) }
                )
            }
        }
    }

    private fun getDetailLine(context: Context): String {
        var details = if (infoItem.subscriberCount >= 0) {
            Localization.shortSubscriberCount(context, infoItem.subscriberCount)
        } else {
            context.getString(R.string.subscribers_count_not_available)
        }

        if (itemVersion == ItemVersion.NORMAL && infoItem.streamCount >= 0) {
            val formattedVideoAmount = Localization.localizeStreamCount(context, infoItem.streamCount)
            details = Localization.concatenateStrings(details, formattedVideoAmount)
        }
        return details
    }

    override fun getSpanSize(spanCount: Int, position: Int): Int {
        return if (itemVersion == ItemVersion.GRID) 1 else spanCount
    }
}
