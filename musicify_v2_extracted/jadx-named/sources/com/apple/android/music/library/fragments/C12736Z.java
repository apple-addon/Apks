package com.apple.android.music.library.fragments;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import p603dc.C18088c;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12736Z extends GridLayoutManager {
    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: t0 */
    public final void mo13357t0(RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        try {
            super.mo13357t0(c9420u, c9425z);
        } catch (IllegalArgumentException | IndexOutOfBoundsException e10) {
            int i10 = C12735Y.f45191Z;
            C18088c.m24076c(e10);
        }
    }
}
