package com.apple.android.music.library.fragments;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3635s implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f44035b;

    public /* synthetic */ C3635s(com.apple.android.music.common.BaseActivityFragment r1, int r2) {
            r0 = this;
            r0.f44034a = r2
            r0.f44035b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r3) {
            r2 = this;
            com.apple.android.music.common.BaseActivityFragment r0 = r2.f44035b
            int r2 = r2.f44034a
            switch(r2) {
                case 0: goto Lf;
                default: goto L7;
            }
        L7:
            com.apple.android.music.listennow.ListenNowFragment r0 = (com.apple.android.music.listennow.ListenNowFragment) r0
            com.apple.android.music.common.T0 r3 = (com.apple.android.music.common.T0) r3
            com.apple.android.music.listennow.ListenNowFragment.x1(r0, r3)
            return
        Lf:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            int r2 = com.apple.android.music.library.fragments.LibraryDetailsPageFragment.f43795w0
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r0 = (com.apple.android.music.library.fragments.LibraryDetailsPageFragment) r0
            r0.getClass()
            boolean r2 = r3.booleanValue()
            if (r2 == 0) goto L25
            com.apple.android.music.common.views.Loader r2 = r0.f43809d0
            r1 = 1
            r2.e(r1)
            goto L2a
        L25:
            com.apple.android.music.common.views.Loader r2 = r0.f43809d0
            r2.b()
        L2a:
            com.apple.android.music.common.views.Loader r2 = r0.f43809d0
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L34
            r3 = 0
            goto L36
        L34:
            r3 = 8
        L36:
            r2.setVisibility(r3)
            return
    }
}
