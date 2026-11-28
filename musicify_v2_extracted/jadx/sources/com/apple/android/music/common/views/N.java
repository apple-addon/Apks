package com.apple.android.music.common.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class N extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DancingProgressBar f42406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f42407b;

    public N(Context context) {
        this(context, null, 0);
    }

    public abstract int getLayoutResource();

    public String getPlaybackId() {
        return this.f42407b;
    }

    public void setPlaying(boolean z10) {
        DancingProgressBar dancingProgressBar = this.f42406a;
        if (z10) {
            b();
            dancingProgressBar.b();
        } else {
            dancingProgressBar.a();
            a();
        }
    }

    public N(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public N(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater.from(context).inflate(getLayoutResource(), (ViewGroup) this, true);
        this.f42406a = (DancingProgressBar) findViewById(R.id.dancing_progress_bar);
    }

    public void a() {
    }

    public void b() {
    }

    public void setPosition(int i10) {
    }
}
