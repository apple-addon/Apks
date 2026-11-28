package com.apple.android.music.common.layoutmanager;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import p603dc.C18088c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SpaceItemDecorationGridLayoutManager extends GridLayoutManager {
    public SpaceItemDecorationGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: T0 */
    public final boolean mo13342T0() {
        return false;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: t0 */
    public final void mo13357t0(RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        try {
            super.mo13357t0(c9420u, c9425z);
        } catch (IllegalArgumentException | IndexOutOfBoundsException e10) {
            C18088c.m24076c(e10);
        }
    }
}
