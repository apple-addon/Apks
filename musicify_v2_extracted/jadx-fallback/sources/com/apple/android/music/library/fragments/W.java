package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W extends androidx.recyclerview.widget.RecyclerView.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager f43963a;

    public W(com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment r1, com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager r2) {
            r0 = this;
            r0.f43963a = r2
            r0.<init>()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void d(int r1, int r2) {
            r0 = this;
            if (r1 != 0) goto L18
            com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager r0 = r0.f43963a
            int r1 = com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment.f43917b0
            int r1 = r0.e1()
            if (r1 != 0) goto L18
            r1 = 0
            android.view.View r2 = r0.I(r1)
            int r2 = r2.getTop()
            r0.u1(r1, r2)
        L18:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void e(int r1, int r2) {
            r0 = this;
            if (r2 != 0) goto L18
            com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager r0 = r0.f43963a
            int r1 = com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment.f43917b0
            int r1 = r0.e1()
            if (r1 != 0) goto L18
            r1 = 0
            android.view.View r2 = r0.I(r1)
            int r2 = r2.getTop()
            r0.u1(r1, r2)
        L18:
            return
    }
}
