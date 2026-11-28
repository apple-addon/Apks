package com.apple.android.music.collection2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f39768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39770d;

    public /* synthetic */ g(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f39767a = r2
            r0.f39769c = r3
            r0.f39770d = r4
            r0.f39768b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            java.lang.Object r0 = r3.f39770d
            java.lang.Object r1 = r3.f39769c
            int r2 = r3.f39768b
            int r3 = r3.f39767a
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            switch(r3) {
                case 0: goto L22;
                default: goto Lf;
            }
        Lf:
            r5.getClass()
            r3 = r2 | 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            O0.i$a r1 = (O0.i.a) r1
            java.lang.String r0 = (java.lang.String) r0
            p221k8.Z0.a(r3, r1, r0, r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L22:
            r5.intValue()
            int r3 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            r3 = r2 | 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            com.apple.android.music.collection2.fragment.AlbumPageFragment r1 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r1
            t7.e r0 = (p397t7.e) r0
            r1.u1(r0, r4, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
