package org.schabi.newpipe.settings;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceGroupAdapter;
import androidx.recyclerview.widget.RecyclerView;

import org.schabi.newpipe.R;
import org.schabi.newpipe.util.ThemeHelper;

/**
 * Draws the preference rows between two category headers as one grouped Material 3 card.
 * It only draws and adds spacing, so preference behaviour is unchanged.
 */
public class PreferenceCardDecoration extends RecyclerView.ItemDecoration {
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Path path = new Path();
    private final RectF bounds = new RectF();
    private final int color;
    private final float outerRadius;
    private final float innerRadius;
    private final int sideMargin;
    private final int gap;

    public PreferenceCardDecoration(@NonNull final Context context) {
        final float density = context.getResources().getDisplayMetrics().density;
        color = ThemeHelper.resolveColorFromAttr(context, R.attr.card_item_background_color);
        outerRadius = 20 * density;
        innerRadius = 4 * density;
        sideMargin = Math.round(12 * density);
        gap = Math.round(2 * density);
    }

    @Override
    public void getItemOffsets(@NonNull final Rect outRect, @NonNull final View view,
                               @NonNull final RecyclerView parent,
                               @NonNull final RecyclerView.State state) {
        if (isRow(parent, parent.getChildAdapterPosition(view))) {
            outRect.set(sideMargin, 0, sideMargin, gap);
        }
    }

    @Override
    public void onDraw(@NonNull final Canvas canvas, @NonNull final RecyclerView parent,
                       @NonNull final RecyclerView.State state) {
        for (int i = 0; i < parent.getChildCount(); i++) {
            final View child = parent.getChildAt(i);
            final int position = parent.getChildAdapterPosition(child);
            if (!isRow(parent, position)) {
                continue;
            }
            final float top = isRow(parent, position - 1) ? innerRadius : outerRadius;
            final float bottom = isRow(parent, position + 1) ? innerRadius : outerRadius;
            bounds.set(child.getLeft(), child.getTop() + child.getTranslationY(),
                    child.getRight(), child.getBottom() + child.getTranslationY());
            path.reset();
            path.addRoundRect(bounds,
                    new float[]{top, top, top, top, bottom, bottom, bottom, bottom},
                    Path.Direction.CW);
            paint.setColor(color);
            paint.setAlpha(Math.round(paint.getAlpha() * child.getAlpha()));
            canvas.drawPath(path, paint);
        }
    }

    @SuppressLint("RestrictedApi")
    private static boolean isRow(@NonNull final RecyclerView parent, final int position) {
        final RecyclerView.Adapter<?> adapter = parent.getAdapter();
        if (!(adapter instanceof PreferenceGroupAdapter)
                || position < 0 || position >= adapter.getItemCount()) {
            return false;
        }
        final Preference preference = ((PreferenceGroupAdapter) adapter).getItem(position);
        return preference != null && !(preference instanceof PreferenceCategory);
    }
}
