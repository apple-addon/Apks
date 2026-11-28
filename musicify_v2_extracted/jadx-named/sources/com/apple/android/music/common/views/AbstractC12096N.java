package com.apple.android.music.common.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.apple.android.music.R;

/* JADX INFO: renamed from: com.apple.android.music.common.views.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12096N extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final DancingProgressBar f43606a;

    /* JADX INFO: renamed from: b */
    public String f43607b;

    public AbstractC12096N(Context context) {
        this(context, null, 0);
    }

    public abstract int getLayoutResource();

    public String getPlaybackId() {
        return this.f43607b;
    }

    public void setPlaying(boolean z10) {
        DancingProgressBar dancingProgressBar = this.f43606a;
        if (z10) {
            mo16115b();
            dancingProgressBar.m16121b();
        } else {
            dancingProgressBar.m16120a();
            mo16114a();
        }
    }

    public AbstractC12096N(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AbstractC12096N(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater.from(context).inflate(getLayoutResource(), (ViewGroup) this, true);
        this.f43606a = (DancingProgressBar) findViewById(R.id.dancing_progress_bar);
    }

    /* JADX INFO: renamed from: a */
    public void mo16114a() {
    }

    /* JADX INFO: renamed from: b */
    public void mo16115b() {
    }

    public void setPosition(int i10) {
    }
}
