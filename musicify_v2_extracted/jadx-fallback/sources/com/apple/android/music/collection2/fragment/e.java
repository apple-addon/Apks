package com.apple.android.music.collection2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39763d;

    public /* synthetic */ e(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4, int r5) {
            r0 = this;
            r0.f39760a = r5
            r0.f39761b = r1
            r0.f39762c = r2
            r0.f39763d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6) {
            r4 = this;
            java.lang.Object r0 = r4.f39761b
            java.lang.Object r1 = r4.f39763d
            java.lang.Object r2 = r4.f39762c
            r3 = 1
            int r4 = r4.f39760a
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            switch(r4) {
                case 0: goto L33;
                case 1: goto L23;
                default: goto L13;
            }
        L13:
            int r4 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.String r2 = (java.lang.String) r2
            oi.a r1 = (p308oi.a) r1
            O0.i$a r0 = (O0.i.a) r0
            p221k8.f2.a(r0, r2, r1, r5, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L23:
            int r4 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.String r0 = (java.lang.String) r0
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$a r2 = (com.apple.android.music.concerts.ConcertHubLocationPickerFragment.a) r2
            oi.l r1 = (p308oi.l) r1
            p221k8.W0.b(r0, r2, r1, r5, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L33:
            int r4 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            int r4 = com.apple.android.music.library3.librarypin.o.m(r3)
            N8.d r2 = (N8.d) r2
            com.apple.android.music.mediaapi.models.Album r1 = (com.apple.android.music.mediaapi.models.Album) r1
            com.apple.android.music.collection2.fragment.AlbumPageFragment r0 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r0
            r0.t1(r2, r1, r5, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
