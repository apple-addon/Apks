package S;

/* JADX INFO: renamed from: S.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2054d implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18728a;

    public /* synthetic */ C2054d(int r1) {
            r0 = this;
            r1 = 3
            r0.f18728a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ C2054d(int r1, byte r2) {
            r0 = this;
            r0.f18728a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r2 = r2.f18728a
            switch(r2) {
                case 0: goto L5a;
                case 1: goto L51;
                case 2: goto L42;
                case 3: goto L30;
                default: goto L5;
            }
        L5:
            L0.w r3 = (L0.w) r3
            O1.r r4 = (O1.r) r4
            long r2 = r4.f14412a
            r0 = 8589934592(0x200000000, double:4.243991582E-314)
            boolean r4 = O1.r.a(r2, r0)
            if (r4 == 0) goto L1c
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L2f
        L1c:
            r0 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r2 = O1.r.a(r2, r0)
            if (r2 == 0) goto L2d
            r2 = 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L2f
        L2d:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
        L2f:
            return r2
        L30:
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            r2 = 1
            int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
            p453w7.g0.b(r3, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L42:
            L0.w r3 = (L0.w) r3
            q0.M r4 = (p331q0.M) r4
            q0.j<q0.N> r2 = r4.f68984a
            z0.C0 r2 = r2.f69205e
            java.lang.Object r2 = r2.getValue()
            q0.N r2 = (p331q0.N) r2
            return r2
        L51:
            Z2.S r3 = (Z2.S) r3
            Z2.k1 r4 = (Z2.k1) r4
            r3.f27681e = r4
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L5a:
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r2 = r3.intValue()
            O1.n r4 = (O1.n) r4
            int r2 = r2 + 0
            float r2 = (float) r2
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            r3 = 1
            float r3 = (float) r3
            r4 = 0
            float r3 = r3 + r4
            float r3 = r3 * r2
            int r2 = java.lang.Math.round(r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
    }
}
