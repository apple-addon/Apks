package com.apple.android.music.collection2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39750c;

    public /* synthetic */ c(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f39748a = r2
            r0.f39749b = r1
            r0.f39750c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            r0 = 0
            java.lang.Object r1 = r4.f39749b
            java.lang.Object r2 = r4.f39750c
            int r4 = r4.f39748a
            switch(r4) {
                case 0: goto L2d;
                case 1: goto L14;
                default: goto La;
            }
        La:
            Sa.e0 r2 = (Sa.e0) r2
            F7.e r1 = (F7.C1126e) r1
            r1.invoke(r2)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L14:
            com.apple.android.music.library.fragments.h$a r4 = new com.apple.android.music.library.fragments.h$a
            w0.n4 r2 = (p446w0.C6461n4) r2
            r4.<init>(r2, r0)
            r3 = 3
            Nj.G r1 = (Nj.G) r1
            Nj.J0 r4 = Nj.C1699g.c(r1, r0, r0, r4, r3)
            com.apple.android.music.browse.l r0 = new com.apple.android.music.browse.l
            r1 = 1
            r0.<init>(r2, r1)
            Nj.a0 r4 = r4.G(r0)
            return r4
        L2d:
            int r4 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            com.apple.android.music.collection2.fragment.AlbumPageFragment r1 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r1
            androidx.fragment.app.t r4 = r1.getActivity()
            if (r4 != 0) goto L3a
            kotlin.Unit r4 = kotlin.Unit.f62964a
            goto L61
        L3a:
            o7.E r4 = r1.z1()
            B7.e r2 = (B7.e) r2
            z0.C0 r1 = r2.f940a
            java.lang.Object r2 = r1.getValue()
            B7.d r2 = (B7.d) r2
            if (r2 == 0) goto L4f
            java.lang.String r2 = r2.getTitle()
            goto L50
        L4f:
            r2 = r0
        L50:
            java.lang.Object r1 = r1.getValue()
            B7.d r1 = (B7.d) r1
            if (r1 == 0) goto L5c
            java.lang.String r0 = r1.a()
        L5c:
            r4.N0(r2, r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
        L61:
            return r4
    }
}
