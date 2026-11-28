package com.apple.android.music.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends androidx.recyclerview.widget.RecyclerView.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.room.BaseRoomFragment f48621a;

    public b(com.apple.android.music.room.BaseRoomFragment r1) {
            r0 = this;
            r0.f48621a = r1
            r0.<init>()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void f(android.graphics.Rect r1, android.view.View r2, androidx.recyclerview.widget.RecyclerView r3, androidx.recyclerview.widget.RecyclerView.z r4) {
            r0 = this;
            r3.getClass()
            int r2 = androidx.recyclerview.widget.RecyclerView.M(r2)
            com.apple.android.music.room.BaseRoomFragment r0 = r0.f48621a
            androidx.recyclerview.widget.LinearLayoutManager r3 = r0.f48564a
            androidx.recyclerview.widget.GridLayoutManager r3 = (androidx.recyclerview.widget.GridLayoutManager) r3
            androidx.recyclerview.widget.GridLayoutManager$c r3 = r3.f33063n0
            int r3 = r3.f(r2)
            int r4 = r0.t1()
            if (r3 == r4) goto L2c
            int r3 = r0.t1()
            if (r2 < r3) goto L2c
            android.content.res.Resources r0 = r0.getResources()
            r2 = 2131166195(0x7f0703f3, float:1.7946628E38)
            int r0 = r0.getDimensionPixelSize(r2)
            r1.top = r0
        L2c:
            return
    }
}
