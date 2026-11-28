package X2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25539c;

    public /* synthetic */ u(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f25537a = r2
            r0.f25539c = r3
            r0.f25538b = r4
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f25537a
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
            java.lang.Object r0 = r1.f25539c
            O0.i$a r0 = (O0.i.a) r0
            java.lang.Object r1 = r1.f25538b
            java.lang.String r1 = (java.lang.String) r1
            p456wa.y0.a(r3, r0, r1, r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L1f:
            r3 = 7
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r0 = r1.f25538b
            H0.h r0 = (H0.h) r0
            java.lang.Object r1 = r1.f25539c
            w0.A5 r1 = (p446w0.A5) r1
            r1.a(r0, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L32:
            r3 = 49
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r0 = r1.f25538b
            H0.h r0 = (H0.h) r0
            java.lang.Object r1 = r1.f25539c
            f3.a r1 = (p114f3.a) r1
            H1.n.d(r1, r0, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
