package com.apple.android.music.common.views;

import android.content.Context;
import android.util.AttributeSet;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ViewPagerSlidingTab extends C12154q0 {
    public ViewPagerSlidingTab(Context context) {
        this(context, null);
    }

    public ViewPagerSlidingTab(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ViewPagerSlidingTab(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f43844d = R.layout.tab_header_item;
        this.f43845e = R.id.tab_name;
        setCustomTabColorizer(new C12160t0(this));
        setBackgroundColor(getContext().getColor(R.color.background_color));
    }
}
