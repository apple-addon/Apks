package com.apple.android.music.collection2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39775b;

    public /* synthetic */ i(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f39774a = r2
            r0.f39775b = r3
            r0.<init>()
            return
    }

    public /* synthetic */ i(com.apple.android.music.collection2.fragment.AlbumPageFragment r2) {
            r1 = this;
            r0 = 0
            r1.f39774a = r0
            r1.<init>()
            r1.f39775b = r2
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            r0 = 1
            java.lang.Object r1 = r2.f39775b
            int r2 = r2.f39774a
            switch(r2) {
                case 0: goto L2e;
                case 1: goto L1b;
                default: goto L8;
            }
        L8:
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            int r2 = com.apple.android.music.library3.librarypin.o.m(r0)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            p322pc.E.c(r1, r3, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L1b:
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            int r2 = com.apple.android.music.library3.librarypin.o.m(r0)
            la.k2 r1 = (p242la.k2) r1
            p242la.f2.e(r1, r3, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L2e:
            D7.n r3 = (D7.n) r3
            D7.g r4 = (D7.g) r4
            int r2 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            java.lang.String r2 = "identity"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "action"
            kotlin.jvm.internal.l.g(r4, r2)
            com.apple.android.music.collection2.fragment.AlbumPageFragment r1 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r1
            r1.getClass()
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r2 = r1.y1()
            java.lang.String r3 = r3.f2711a
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.getItemById(r3)
            if (r2 != 0) goto L50
            goto L7c
        L50:
            D7.g$b r3 = D7.g.b.f2690a
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L6d
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r3 = r1.y1()
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.getData()
            com.apple.android.music.mediaapi.models.Album r3 = (com.apple.android.music.mediaapi.models.Album) r3
            if (r3 != 0) goto L65
            goto L7c
        L65:
            o7.E r4 = r1.z1()
            r4.e0(r2, r3)
            goto L7c
        L6d:
            D7.g$a r3 = D7.g.a.f2689a
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L7f
            o7.E r3 = r1.z1()
            r3.X(r2)
        L7c:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L7f:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
    }
}
