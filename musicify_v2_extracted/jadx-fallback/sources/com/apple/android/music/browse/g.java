package com.apple.android.music.browse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends androidx.recyclerview.widget.RecyclerView.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.browse.TopChartRoomFragment f38370a;

    public g(com.apple.android.music.browse.TopChartRoomFragment r1) {
            r0 = this;
            r0.f38370a = r1
            r0.<init>()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void f(android.graphics.Rect r2, android.view.View r3, androidx.recyclerview.widget.RecyclerView r4, androidx.recyclerview.widget.RecyclerView.z r5) {
            r1 = this;
            int r3 = com.apple.android.music.browse.TopChartRoomFragment.f38342x
            com.apple.android.music.browse.TopChartRoomFragment r1 = r1.f38370a
            android.content.res.Resources r3 = r1.getResources()
            r4 = 2131165498(0x7f07013a, float:1.7945215E38)
            int r3 = r3.getDimensionPixelSize(r4)
            android.content.res.Resources r5 = r1.getResources()
            r0 = 2131165588(0x7f070194, float:1.7945397E38)
            int r5 = r5.getDimensionPixelSize(r0)
            int r3 = r3 - r5
            r2.left = r3
            android.content.res.Resources r1 = r1.getResources()
            int r1 = r1.getDimensionPixelSize(r4)
            r2.right = r1
            return
    }
}
