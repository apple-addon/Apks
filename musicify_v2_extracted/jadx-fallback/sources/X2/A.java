package X2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25494a;

    public /* synthetic */ A(int r1) {
            r0 = this;
            r0.f25494a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r2 = r2.f25494a
            switch(r2) {
                case 0: goto L39;
                default: goto L5;
            }
        L5:
            L0.w r3 = (L0.w) r3
            K1.f r4 = (K1.f) r4
            float r2 = r4.f9865a
            K1.f$a r0 = new K1.f$a
            r0.<init>(r2)
            z1.I r2 = p507z1.H.f86244D
            java.lang.Object r2 = p507z1.H.a(r0, r2, r3)
            K1.f$c r0 = new K1.f$c
            int r1 = r4.f9866b
            r0.<init>(r1)
            z1.I r1 = p507z1.H.f86245E
            java.lang.Object r0 = p507z1.H.a(r0, r1, r3)
            K1.f$b r1 = new K1.f$b
            int r4 = r4.f9867c
            r1.<init>(r4)
            z1.I r4 = p507z1.H.f86246F
            java.lang.Object r3 = p507z1.H.a(r1, r4, r3)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r0, r3}
            java.util.ArrayList r2 = p042bi.o.p(r2)
            return r2
        L39:
            X2.n r3 = (X2.n) r3
            java.lang.Float r4 = (java.lang.Float) r4
            r3.f25526d = r4
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
