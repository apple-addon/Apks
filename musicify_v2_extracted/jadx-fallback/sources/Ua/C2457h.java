package Ua;

/* JADX INFO: renamed from: Ua.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2457h implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f22434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f22435c;

    public /* synthetic */ C2457h(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f22433a = r2
            r0.f22434b = r3
            r0.f22435c = r4
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f22433a
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            switch(r0) {
                case 0: goto L32;
                case 1: goto L1f;
                default: goto Lc;
            }
        Lc:
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r0 = r1.f22434b
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r1 = r1.f22435c
            w0.p1 r1 = (p446w0.C6472p1) r1
            p221k8.C5180d0.b(r0, r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L1f:
            r3 = 7
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r0 = r1.f22435c
            H0.h r0 = (H0.h) r0
            java.lang.Object r1 = r1.f22434b
            b0.J$a r1 = (b0.J.a) r1
            r1.a(r0, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L32:
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r0 = r1.f22434b
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r1 = r1.f22435c
            Ta.q r1 = (Ta.C2392q) r1
            Ua.B.d(r0, r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
