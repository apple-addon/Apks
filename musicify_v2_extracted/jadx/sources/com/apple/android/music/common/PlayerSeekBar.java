package com.apple.android.music.common;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityEvent;
import com.apple.android.music.R;
import p330q.C5741u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerSeekBar extends C5741u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f40613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f40614c;

    public PlayerSeekBar(Context context) {
        this(context, null, 0);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4 || accessibilityEvent.getEventType() == 2048) {
            accessibilityEvent.setSource(null);
            accessibilityEvent.setPackageName(null);
            accessibilityEvent.setEnabled(false);
            accessibilityEvent.setClassName(null);
            accessibilityEvent.setContentDescription(null);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        if (isEnabled() != z10) {
            super.setEnabled(z10);
            Drawable thumb = getThumb();
            boolean z11 = thumb instanceof L8.b;
            int i10 = this.f40614c;
            int i11 = this.f40613b;
            if (!z11) {
                Resources resources = getResources();
                if (z10) {
                    i10 = i11;
                }
                setThumb(new L8.b(resources, i10));
                return;
            }
            L8.b bVar = (L8.b) thumb;
            if (z10) {
                i10 = i11;
            }
            bVar.f11642a.setColor(i10);
            bVar.invalidateSelf();
        }
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z10) {
        super.setIndeterminate(z10);
        if (getThumb() != null) {
            getThumb().setVisible(!z10, false);
        }
    }

    public PlayerSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PlayerSeekBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Resources resources = getResources();
        setFocusable(true);
        int color = resources.getColor(R.color.player_seekbar_color);
        this.f40614c = color;
        int resourceId = R.drawable.seekbar_progress;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.apple.android.music.P0.f38149n);
            color = typedArrayObtainStyledAttributes.getColor(1, resources.getColor(R.color.player_seekbar_color));
            this.f40613b = color;
            resourceId = typedArrayObtainStyledAttributes.getResourceId(0, R.drawable.seekbar_progress);
        }
        setThumb(new L8.b(resources, color));
        setProgressDrawable(context.getDrawable(resourceId));
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().setColorFilter(context.getColor(R.color.player_seekbar_color), PorterDuff.Mode.SRC_IN);
        }
        if (isIndeterminate()) {
            getThumb().setVisible(false, false);
        }
    }
}
