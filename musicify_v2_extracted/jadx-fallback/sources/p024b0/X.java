package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class X implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f34429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p020ai.InterfaceC2826f f34431d;

    public /* synthetic */ X(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1, p308oi.l r2, int r3, int r4) {
            r0 = this;
            r4 = 1
            r0.f34428a = r4
            r0.<init>()
            r0.f34430c = r1
            r0.f34431d = r2
            r0.f34429b = r3
            return
    }

    public /* synthetic */ X(p311p0.p0 r2, H0.h r3, int r4) {
            r1 = this;
            r0 = 0
            r1.f34428a = r0
            r1.<init>()
            r1.f34430c = r2
            r1.f34431d = r3
            r1.f34429b = r4
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6) {
            r4 = this;
            java.lang.Object r0 = r4.f34430c
            int r1 = r4.f34429b
            ai.f r2 = r4.f34431d
            r3 = 1
            int r4 = r4.f34428a
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            switch(r4) {
                case 0: goto L23;
                default: goto L13;
            }
        L13:
            java.util.HashMap<java.lang.String, java.lang.String> r4 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            int r4 = com.apple.android.music.library3.librarypin.o.m(r3)
            oi.l r2 = (p308oi.l) r2
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r0 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r0
            r0.v1(r2, r1, r5, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L23:
            r4 = r1 | 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            p0.p0 r0 = (p311p0.p0) r0
            H0.h r2 = (H0.h) r2
            p024b0.Z.b(r0, r2, r5, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
