package com.apple.android.music.commerce.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class A implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f40046b;

    public /* synthetic */ A(androidx.fragment.app.ComponentCallbacksC2867o r1, int r2) {
            r0 = this;
            r0.f40045a = r2
            r0.f40046b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r2) {
            r1 = this;
            androidx.fragment.app.o r0 = r1.f40046b
            int r1 = r1.f40045a
            switch(r1) {
                case 0: goto L19;
                default: goto L7;
            }
        L7:
            androidx.paging.T r2 = (androidx.paging.T) r2
            int r1 = com.apple.android.music.room.PaginatedPathRoomFragment.f48601j
            com.apple.android.music.room.PaginatedPathRoomFragment r0 = (com.apple.android.music.room.PaginatedPathRoomFragment) r0
            U extends com.airbnb.epoxy.r r1 = r0.f48555c
            com.airbnb.epoxy.paging.PagedListEpoxyController r1 = (com.airbnb.epoxy.paging.PagedListEpoxyController) r1
            if (r1 == 0) goto L16
            r1.submitList(r2)
        L16:
            r0.f48602g = r2
            return
        L19:
            java.lang.Integer r2 = (java.lang.Integer) r2
            com.apple.android.music.commerce.fragments.PriceChangeFragment r0 = (com.apple.android.music.commerce.fragments.PriceChangeFragment) r0
            r1 = 0
            r0.j1(r1, r1)
            return
    }
}
