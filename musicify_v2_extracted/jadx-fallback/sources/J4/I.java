package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I implements J4.C1391e1.c, J4.BinderC1495z1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8131c;

    public /* synthetic */ I(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f8130b = r1
            r0.f8129a = r2
            r0.f8131c = r3
            r0.<init>()
            return
    }

    @Override // J4.C1391e1.c
    public void e(J4.r r8, int r9) {
            r7 = this;
            r0 = 1
            java.lang.Object r1 = r7.f8130b
            J4.e1 r1 = (J4.C1391e1) r1
            r1.getClass()
            z3.i r2 = new z3.i
            Uf.E$b r3 = Uf.E.f22670b
            Uf.E$a r3 = new Uf.E$a
            r3.<init>()
            r4 = 0
        L12:
            java.lang.Object r5 = r7.f8131c
            java.util.List r5 = (java.util.List) r5
            int r6 = r5.size()
            if (r4 >= r6) goto L2f
            java.lang.Object r5 = r5.get(r4)
            z3.w r5 = (p509z3.C7059w) r5
            int r6 = r1.x0()
            android.os.Bundle r5 = r5.d(r6, r0)
            r3.c(r5)
            int r4 = r4 + r0
            goto L12
        L2f:
            Uf.l0 r0 = r3.g()
            r2.<init>(r0)
            J4.z1 r0 = r1.f8499c
            int r7 = r7.f8129a
            r8.q1(r0, r9, r7, r2)
            return
    }

    @Override // J4.BinderC1495z1.a
    public void f(J4.C1391e1 r4) {
            r3 = this;
            J4.y r4 = (J4.C1488y) r4
            boolean r0 = r4.k()
            if (r0 != 0) goto L9
            goto L2b
        L9:
            F9.g r0 = new F9.g
            int r1 = r3.f8129a
            java.lang.Object r2 = r3.f8131c
            J4.A1$a r2 = (J4.A1.a) r2
            java.lang.Object r3 = r3.f8130b
            java.lang.String r3 = (java.lang.String) r3
            r0.<init>(r4, r3, r1, r2)
            J4.x r3 = r4.f9125J
            J4.B$a r4 = r3.f7997d
            J4.x$a r4 = (J4.C1483x.a) r4
            if (r4 == 0) goto L2b
            android.os.Handler r3 = r3.f7998e
            J4.v r1 = new J4.v
            r2 = 0
            r1.<init>(r0, r2, r4)
            C3.d0.S(r3, r1)
        L2b:
            return
    }
}
