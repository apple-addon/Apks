package com.apple.android.music.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends com.apple.android.music.common.F0 {
    public final /* synthetic */ int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.room.BaseRoomFragment f48623m;

    public d(com.apple.android.music.room.BaseRoomFragment r1, android.content.Context r2, int r3, int r4) {
            r0 = this;
            r0.f48623m = r1
            r0.l = r4
            r0.<init>(r2, r3)
            return
    }

    @Override // com.apple.android.music.common.F0, androidx.recyclerview.widget.RecyclerView.m
    public final void f(android.graphics.Rect r1, android.view.View r2, androidx.recyclerview.widget.RecyclerView r3, androidx.recyclerview.widget.RecyclerView.z r4) {
            r0 = this;
            super.f(r1, r2, r3, r4)
            com.apple.android.music.room.BaseRoomFragment r3 = r0.f48623m
            androidx.recyclerview.widget.RecyclerView r4 = r3.f48565b
            r4.getClass()
            int r4 = androidx.recyclerview.widget.RecyclerView.M(r2)
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            androidx.recyclerview.widget.GridLayoutManager$b r2 = (androidx.recyclerview.widget.GridLayoutManager.b) r2
            int r2 = r2.f33066f
            int r4 = r4 + r2
            int r0 = r0.l
            if (r4 > r0) goto L1f
            int r0 = r3.f48568e
            r1.top = r0
        L1f:
            return
    }
}
