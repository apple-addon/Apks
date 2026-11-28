package com.apple.android.music.library.fragments;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3640x extends androidx.recyclerview.widget.RecyclerView.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.fragments.LibraryDetailsPageFragment f44042a;

    public C3640x(com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1) {
            r0 = this;
            r0.f44042a = r1
            r0.<init>()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void f(android.graphics.Rect r1, android.view.View r2, androidx.recyclerview.widget.RecyclerView r3, androidx.recyclerview.widget.RecyclerView.z r4) {
            r0 = this;
            super.f(r1, r2, r3, r4)
            int r3 = r2.getId()
            r4 = 2131363374(0x7f0a062e, float:1.8346555E38)
            if (r3 == r4) goto L2f
            int r3 = r2.getId()
            r4 = 2131363529(0x7f0a06c9, float:1.834687E38)
            if (r3 == r4) goto L2f
            int r2 = r2.getId()
            r3 = 2131363548(0x7f0a06dc, float:1.8346908E38)
            if (r2 == r3) goto L2f
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r0 = r0.f44042a
            android.content.res.Resources r0 = r0.getResources()
            r2 = 2131166195(0x7f0703f3, float:1.7946628E38)
            float r0 = r0.getDimension(r2)
            int r0 = (int) r0
            r1.top = r0
            return
        L2f:
            r0 = 0
            r1.top = r0
            return
    }
}
