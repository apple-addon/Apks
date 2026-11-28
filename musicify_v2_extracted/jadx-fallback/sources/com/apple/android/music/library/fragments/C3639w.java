package com.apple.android.music.library.fragments;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3639w extends androidx.recyclerview.widget.GridLayoutManager.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f44040e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.fragments.LibraryDetailsPageFragment f44041f;

    public C3639w(com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1, int r2) {
            r0 = this;
            r0.f44041f = r1
            r0.f44040e = r2
            r0.<init>()
            return
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager.c
    public final int f(int r3) {
            r2 = this;
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r0 = r2.f44041f
            com.apple.android.music.library.LibraryDetailsViewModel r1 = r0.f43810e0
            boolean r3 = r1.isSubHeaderPosition(r3)
            int r2 = r2.f44040e
            if (r3 == 0) goto L26
            android.content.Context r3 = r0.getContext()
            if (r3 == 0) goto L17
            android.content.Context r3 = r0.getContext()
            goto L1d
        L17:
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
        L1d:
            boolean r1 = r0.isTablet()
            int r2 = r0.G1(r2, r3, r1)
            return r2
        L26:
            r3 = 2
            if (r2 != r3) goto L30
            boolean r2 = r0.isTablet()
            if (r2 == 0) goto L30
            return r3
        L30:
            r2 = 1
            return r2
    }
}
