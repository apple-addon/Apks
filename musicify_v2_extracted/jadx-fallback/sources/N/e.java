package N;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f12601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f12602c;

    public /* synthetic */ e(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f12600a = r2
            r0.f12601b = r3
            r0.f12602c = r4
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f12600a
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            switch(r0) {
                case 0: goto L32;
                case 1: goto L1f;
                default: goto Lc;
            }
        Lc:
            r3 = 7
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r0 = r1.f12602c
            Sb.B3 r0 = (Sb.B3) r0
            java.lang.Object r1 = r1.f12601b
            oi.l r1 = (p308oi.l) r1
            p221k8.C5231u1.a(r1, r0, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L1f:
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r0 = r1.f12601b
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r1.f12602c
            java.lang.String r1 = (java.lang.String) r1
            p057cb.Y0.c(r0, r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L32:
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r0 = r1.f12601b
            N.g r0 = (N.g) r0
            java.lang.Object r1 = r1.f12602c
            N.d r1 = (N.d) r1
            r0.a(r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
