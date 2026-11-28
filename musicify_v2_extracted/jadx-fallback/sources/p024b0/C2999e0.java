package p024b0;

/* JADX INFO: renamed from: b0.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2999e0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f34494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f34495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34497e;

    public /* synthetic */ C2999e0(p251m0.q r2, boolean r3, H0.h r4, int r5) {
            r1 = this;
            r0 = 0
            r1.f34493a = r0
            r1.<init>()
            r1.f34496d = r2
            r1.f34494b = r3
            r1.f34497e = r4
            r1.f34495c = r5
            return
    }

    public /* synthetic */ C2999e0(boolean r2, K1.g r3, p311p0.p0 r4, int r5) {
            r1 = this;
            r0 = 1
            r1.f34493a = r0
            r1.<init>()
            r1.f34494b = r2
            r1.f34496d = r3
            r1.f34497e = r4
            r1.f34495c = r5
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r0 = r2.f34493a
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            switch(r0) {
                case 0: goto L24;
                default: goto Lc;
            }
        Lc:
            int r4 = r2.f34495c
            r4 = r4 | 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            java.lang.Object r0 = r2.f34497e
            p0.p0 r0 = (p311p0.p0) r0
            boolean r1 = r2.f34494b
            java.lang.Object r2 = r2.f34496d
            K1.g r2 = (K1.g) r2
            p311p0.s0.a(r1, r2, r0, r3, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L24:
            int r4 = r2.f34495c
            r4 = r4 | 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            java.lang.Object r0 = r2.f34497e
            H0.h r0 = (H0.h) r0
            java.lang.Object r1 = r2.f34496d
            m0.q r1 = (p251m0.q) r1
            boolean r2 = r2.f34494b
            Bh.b.b(r1, r2, r0, r3, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
