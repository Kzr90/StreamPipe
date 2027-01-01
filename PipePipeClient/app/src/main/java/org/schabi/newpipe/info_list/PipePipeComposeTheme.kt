package org.schabi.newpipe.info_list

import android.content.Context
import androidx.compose.runtime.Composable
import org.schabi.newpipe.ui.theme.PipePipeTheme

@Composable
fun PipePipeComposeTheme(
    context: Context,
    content: @Composable () -> Unit
) {
    PipePipeTheme(context, content)
}
