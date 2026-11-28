package com.apple.android.music.common.layoutmanager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SpaceItemDecorationGridLayoutManager extends androidx.recyclerview.widget.GridLayoutManager {
    public SpaceItemDecorationGridLayoutManager(android.content.Context r1, android.util.AttributeSet r2, int r3, int r4) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final boolean T0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final void t0(androidx.recyclerview.widget.RecyclerView.u r1, androidx.recyclerview.widget.RecyclerView.z r2) {
            r0 = this;
            super.t0(r1, r2)     // Catch: java.lang.Throwable -> L4
            return
        L4:
            r0 = move-exception
            p080dc.c.c(r0)
            return
    }
}
