package Z2;

/* JADX INFO: renamed from: Z2.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2748d implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f27741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f27742c;

    public /* synthetic */ C2748d(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f27740a = r2
            r0.f27741b = r3
            r0.f27742c = r4
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f27740a
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            switch(r0) {
                case 0: goto L1f;
                default: goto Lc;
            }
        Lc:
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r0 = r1.f27742c
            w0.q4 r0 = (p446w0.C6482q4) r0
            java.lang.Object r1 = r1.f27741b
            w0.u1 r1 = (p446w0.C6506u1) r1
            r1.a(r0, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L1f:
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r0 = r1.f27741b
            android.widget.RemoteViews r0 = (android.widget.RemoteViews) r0
            java.lang.Object r1 = r1.f27742c
            X2.s r1 = (X2.s) r1
            Z2.C2752f.a(r0, r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
