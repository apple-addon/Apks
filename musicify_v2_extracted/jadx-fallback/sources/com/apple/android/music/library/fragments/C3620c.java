package com.apple.android.music.library.fragments;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3620c implements Dh.g<java.lang.Boolean, java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.fragments.LibraryActivityFragment f43990a;

    public C3620c(com.apple.android.music.library.fragments.LibraryActivityFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f43990a = r1
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public final java.lang.Boolean mo3apply(java.lang.Boolean r2) throws java.lang.Throwable {
            r1 = this;
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L29
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            Xh.c r2 = r2.f37787q
            zh.l r0 = p502yh.a.a()
            Kh.p r2 = r2.i(r0)
            int r0 = com.apple.android.music.library.fragments.LibraryActivityFragment.f43778j
            com.apple.android.music.library.fragments.LibraryActivityFragment r1 = r1.f43990a
            com.apple.android.music.library.fragments.d r0 = new com.apple.android.music.library.fragments.d
            r0.<init>(r1)
            r1.f43785g = r0
            r2.d(r0)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            return r1
        L29:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            return r1
    }
}
