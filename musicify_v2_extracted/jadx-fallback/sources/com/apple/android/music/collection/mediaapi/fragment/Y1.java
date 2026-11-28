package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y1 extends androidx.recyclerview.widget.RecyclerView.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment f39071a;

    public Y1(com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1) {
            r0 = this;
            r0.f39071a = r1
            r0.<init>()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public final boolean a(int r4, int r5) {
            r3 = this;
            r4 = 1
            r0 = 0
            if (r5 >= 0) goto L6
            r5 = r4
            goto L7
        L6:
            r5 = r0
        L7:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r3 = r3.f39071a
            q8.tb r1 = r3.f38934d
            if (r1 == 0) goto L22
            com.google.android.material.appbar.AppBarLayout r1 = r1.f73566b0
            java.lang.String r2 = "collapsingSearchAppBar"
            kotlin.jvm.internal.l.f(r1, r2)
            if (r5 != 0) goto L1d
            boolean r3 = r3.F1()
            if (r3 != 0) goto L1d
            goto L1e
        L1d:
            r4 = r0
        L1e:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.N1(r1, r4)
            return r0
        L22:
            java.lang.String r3 = "mBinding"
            kotlin.jvm.internal.l.m(r3)
            r3 = 0
            throw r3
    }
}
