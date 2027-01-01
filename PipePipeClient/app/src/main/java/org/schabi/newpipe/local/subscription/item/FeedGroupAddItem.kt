package org.schabi.newpipe.local.subscription.item

import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.res.stringResource
import com.xwray.groupie.GroupieViewHolder
import com.xwray.groupie.Item
import org.schabi.newpipe.R
import org.schabi.newpipe.ui.subscriptions.GroupCard
import org.schabi.newpipe.ui.theme.PipePipeTheme

class FeedGroupAddItem : Item<GroupieViewHolder>() {
    override fun getLayout(): Int = R.layout.compose_feed_group_card

    override fun bind(viewHolder: GroupieViewHolder, position: Int) {
        val view = viewHolder.itemView as ComposeView
        view.setContent {
            PipePipeTheme {
                // the adapter's click listeners are set on the root view
                GroupCard(
                    R.drawable.ic_add,
                    stringResource(R.string.feed_create_new_group_button_title),
                    onClick = { view.performClick() },
                    onLongClick = { view.performLongClick() }
                )
            }
        }
    }
}
