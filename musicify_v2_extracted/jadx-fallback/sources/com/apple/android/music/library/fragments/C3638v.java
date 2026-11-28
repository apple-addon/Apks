package com.apple.android.music.library.fragments;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3638v extends androidx.recyclerview.widget.GridLayoutManager.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f44038e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.fragments.LibraryDetailsPageFragment f44039f;

    public C3638v(com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1, int r2) {
            r0 = this;
            r0.f44039f = r1
            r0.f44038e = r2
            r0.<init>()
            return
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager.c
    public final int f(int r3) {
            r2 = this;
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r0 = r2.f44039f
            f8.a r1 = r0.f43804Y
            Z6.f r1 = r1.f57998b
            f9.b r1 = (p120f9.b) r1
            boolean r3 = r1.t(r3)
            if (r3 == 0) goto L2a
            android.content.Context r3 = r0.getContext()
            if (r3 == 0) goto L19
            android.content.Context r3 = r0.getContext()
            goto L1f
        L19:
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
        L1f:
            boolean r1 = r0.isTablet()
            int r2 = r2.f44038e
            int r2 = r0.G1(r2, r3, r1)
            return r2
        L2a:
            r2 = 1
            return r2
    }
}
