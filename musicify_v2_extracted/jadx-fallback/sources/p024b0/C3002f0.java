package p024b0;

/* JADX INFO: renamed from: b0.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3002f0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f34500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f34501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34502d;

    public /* synthetic */ C3002f0(java.lang.Object r1, H0.h r2, int r3, int r4) {
            r0 = this;
            r0.f34499a = r4
            r0.f34502d = r1
            r0.f34500b = r2
            r0.f34501c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f34499a
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            switch(r0) {
                case 0: goto L20;
                default: goto Lc;
            }
        Lc:
            int r3 = r1.f34501c
            r3 = r3 | 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            H0.h r0 = r1.f34500b
            java.lang.Object r1 = r1.f34502d
            O0.i r1 = (O0.i) r1
            p132g0.o.d(r1, r0, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L20:
            int r3 = r1.f34501c
            r3 = r3 | 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r0 = r1.f34502d
            p0.p0 r0 = (p311p0.p0) r0
            H0.h r1 = r1.f34500b
            Bh.b.c(r0, r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
