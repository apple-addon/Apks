package p135g3;

/* JADX INFO: renamed from: g3.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4988b implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58556a;

    public /* synthetic */ C4988b(int r1) {
            r0 = this;
            r0.f58556a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r1 = r1.f58556a
            switch(r1) {
                case 0: goto L1c;
                default: goto L5;
            }
        L5:
            L0.w r2 = (L0.w) r2
            z1.o$b r3 = (p507z1.AbstractC7027o.b) r3
            java.lang.String r1 = r3.f86387a
            L0.u r0 = p507z1.H.f86256j
            z1.S r3 = r3.f86388b
            java.lang.Object r2 = p507z1.H.a(r3, r0, r2)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            java.util.ArrayList r1 = p042bi.o.p(r1)
            return r1
        L1c:
            g3.n r2 = (p135g3.n) r2
            X2.s r3 = (X2.s) r3
            r2.f58572d = r3
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
