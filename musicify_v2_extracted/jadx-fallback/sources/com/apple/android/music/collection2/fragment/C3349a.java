package com.apple.android.music.collection2.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3349a implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.fragment.C3464a f39742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39744d;

    public /* synthetic */ C3349a(com.apple.android.music.common.fragment.C3464a r1, java.lang.Object r2, java.lang.Object r3, int r4, int r5) {
            r0 = this;
            r0.f39741a = r5
            r0.f39742b = r1
            r0.f39743c = r2
            r0.f39744d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            com.apple.android.music.common.fragment.a r0 = r3.f39742b
            java.lang.Object r1 = r3.f39744d
            java.lang.Object r2 = r3.f39743c
            int r3 = r3.f39741a
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.getClass()
            switch(r3) {
                case 0: goto L23;
                default: goto L12;
            }
        L12:
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            O4.H r2 = (O4.H) r2
            F7.p r1 = (F7.p) r1
            com.apple.android.music.common.fragment.MusicContentFragment r0 = (com.apple.android.music.common.fragment.MusicContentFragment) r0
            r0.h1(r2, r1, r4, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L23:
            int r3 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            r3 = 7
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            mh.w r2 = (p268mh.C5525w) r2
            Rb.d r1 = (Rb.C1875d) r1
            com.apple.android.music.collection2.fragment.AlbumPageFragment r0 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r0
            r0.x1(r2, r1, r4, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
