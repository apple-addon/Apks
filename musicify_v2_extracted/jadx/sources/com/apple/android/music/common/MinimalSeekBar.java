package com.apple.android.music.common;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityEvent;
import com.apple.android.music.R;
import kotlin.Metadata;
import p330q.C5741u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/apple/android/music/common/MinimalSeekBar;", "Lq/u;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MinimalSeekBar extends C5741u {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MinimalSeekBar(Context context) {
        this(context, null);
        kotlin.jvm.internal.l.g(context, "context");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
        super.onInitializeAccessibilityEvent(event);
        if (event.getEventType() == 4 || event.getEventType() == 2048) {
            event.setSource(null);
            event.setPackageName(null);
            event.setEnabled(false);
            event.setClassName(null);
            event.setContentDescription(null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MinimalSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.l.g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MinimalSeekBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        kotlin.jvm.internal.l.g(context, "context");
        setFocusable(true);
        setThumb(context.getDrawable(R.drawable.seek_bar_invisible_thumb));
        setProgressDrawable(context.getDrawable(R.drawable.minimal_seekbar_progress));
        setIndeterminateDrawable(context.getDrawable(R.drawable.minimal_seekbar_indeterminate));
        setIndeterminateTintList(ColorStateList.valueOf(context.getColor(R.color.player_seekbar_color)));
        setIndeterminateTintMode(PorterDuff.Mode.SRC_IN);
        getThumb().setVisible(false, false);
    }
}
