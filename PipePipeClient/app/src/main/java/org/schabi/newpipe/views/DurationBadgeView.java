package org.schabi.newpipe.views;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;

import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import org.schabi.newpipe.R;

/**
 * Duration label on a thumbnail. The list holders change its color with
 * {@link #setBackgroundColor(int)} (e.g. for live streams), so the rounded shape is applied there.
 */
public class DurationBadgeView extends NewPipeTextView {

    public DurationBadgeView(@NonNull final Context context) {
        this(context, null);
    }

    public DurationBadgeView(@NonNull final Context context, @Nullable final AttributeSet attrs) {
        super(context, attrs);
        setBackgroundColor(ContextCompat.getColor(context, R.color.duration_background_color));
    }

    @Override
    public void setBackgroundColor(@ColorInt final int color) {
        final GradientDrawable shape = new GradientDrawable();
        shape.setColor(color);
        shape.setCornerRadius(6 * getResources().getDisplayMetrics().density);
        setBackground(shape);
    }
}
