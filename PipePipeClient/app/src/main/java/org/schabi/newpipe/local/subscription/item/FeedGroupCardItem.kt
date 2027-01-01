package org.schabi.newpipe.local.subscription.item

import androidx.compose.ui.platform.ComposeView
import com.xwray.groupie.GroupieViewHolder
import com.xwray.groupie.Item
import org.schabi.newpipe.ui.subscriptions.GroupCard
import org.schabi.newpipe.ui.theme.PipePipeTheme
import org.schabi.newpipe.R
import org.schabi.newpipe.database.feed.model.FeedGroupEntity
import org.schabi.newpipe.local.subscription.FeedGroupIcon

data class FeedGroupCardItem(
    val groupId: Long = FeedGroupEntity.GROUP_ALL_ID,
    val name: String,
    val icon: FeedGroupIcon
) : Item<GroupieViewHolder>() {
    constructor (feedGroupEntity: FeedGroupEntity) : this(feedGroupEntity.uid, feedGroupEntity.name, feedGroupEntity.icon)

    override fun getId(): Long {
        return when (groupId) {
            FeedGroupEntity.GROUP_ALL_ID -> super.getId()
            else -> groupId
        }
    }

    override fun getLayout(): Int = R.layout.compose_feed_group_card

    override fun bind(viewHolder: GroupieViewHolder, position: Int) {
        val view = viewHolder.itemView as ComposeView
        view.setContent {
            PipePipeTheme {
                GroupCard(
                    icon.getDrawableRes(),
                    name,
                    onClick = { view.performClick() },
                    onLongClick = { view.performLongClick() }
                )
            }
        }
    }
}
