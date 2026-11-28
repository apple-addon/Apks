package com.apple.android.music.library.fragments;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3633p implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f44031b;

    public /* synthetic */ RunnableC3633p(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f44030a = r2
            r0.f44031b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            java.lang.Object r0 = r3.f44031b
            int r3 = r3.f44030a
            switch(r3) {
                case 0: goto Ld;
                default: goto L7;
            }
        L7:
            oi.a r0 = (p308oi.a) r0
            r0.invoke()
            return
        Ld:
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r0 = (com.apple.android.music.library.fragments.LibraryDetailsPageFragment) r0
            q8.s8 r3 = r0.f43820o0
            if (r3 == 0) goto L29
            int r1 = com.apple.android.music.utils.f1.f51264a
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131166150(0x7f0703c6, float:1.7946537E38)
            float r1 = r1.getDimension(r2)
            r3.s0(r1)
        L29:
            com.google.android.material.appbar.AppBarLayout r3 = r0.f43813h0
            if (r3 == 0) goto L32
            r0 = 0
            r1 = 1
            r3.f(r0, r1, r1)
        L32:
            return
    }
}
