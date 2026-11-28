package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L1 implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p507z1.X f34306a;

    public /* synthetic */ L1(p507z1.X r1) {
            r0 = this;
            r0.<init>()
            r0.f34306a = r1
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9, java.lang.Object r10) {
            r7 = this;
            O0.i r8 = (O0.i) r8
            z0.n r9 = (p506z0.InterfaceC6988n) r9
            java.lang.Integer r10 = (java.lang.Integer) r10
            r10.getClass()
            r8 = 1582736677(0x5e56a525, float:3.8667023E18)
            r9.P(r8)
            z0.E1 r8 = p312p1.C5675o0.f67966h
            java.lang.Object r8 = r9.y(r8)
            O1.c r8 = (O1.c) r8
            z0.E1 r10 = p312p1.C5675o0.f67969k
            java.lang.Object r10 = r9.y(r10)
            D1.f$a r10 = (D1.f.a) r10
            z0.E1 r0 = p312p1.C5675o0.f67971n
            java.lang.Object r0 = r9.y(r0)
            O1.n r0 = (O1.n) r0
            z1.X r7 = r7.f34306a
            boolean r1 = r9.O(r7)
            int r2 = r0.ordinal()
            boolean r2 = r9.e(r2)
            r1 = r1 | r2
            java.lang.Object r2 = r9.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != 0) goto L40
            if (r2 != r3) goto L47
        L40:
            z1.X r2 = p507z1.Y.a(r7, r0)
            r9.t(r2)
        L47:
            z1.X r2 = (p507z1.X) r2
            boolean r1 = r9.O(r10)
            boolean r4 = r9.O(r2)
            r1 = r1 | r4
            java.lang.Object r4 = r9.A()
            if (r1 != 0) goto L5a
            if (r4 != r3) goto L7d
        L5a:
            z1.L r1 = r2.f86331a
            D1.f r4 = r1.f86286f
            D1.p r5 = r1.f86283c
            if (r5 != 0) goto L64
            D1.p r5 = D1.p.f2517d
        L64:
            D1.n r6 = r1.f86284d
            if (r6 == 0) goto L6b
            int r6 = r6.f2513a
            goto L6c
        L6b:
            r6 = 0
        L6c:
            D1.o r1 = r1.f86285e
            if (r1 == 0) goto L73
            int r1 = r1.f2514a
            goto L76
        L73:
            r1 = 65535(0xffff, float:9.1834E-41)
        L76:
            D1.A r4 = r10.a(r4, r5, r6, r1)
            r9.t(r4)
        L7d:
            z0.D1 r4 = (p506z0.D1) r4
            java.lang.Object r1 = r9.A()
            if (r1 != r3) goto La1
            b0.K1 r1 = new b0.K1
            java.lang.Object r5 = r4.getValue()
            r1.<init>()
            r1.f34284a = r0
            r1.f34285b = r8
            r1.f34286c = r10
            r1.f34287d = r7
            r1.f34288e = r5
            long r5 = p024b0.C3047u1.b(r7, r8, r10)
            r1.f34289f = r5
            r9.t(r1)
        La1:
            b0.K1 r1 = (p024b0.K1) r1
            java.lang.Object r7 = r4.getValue()
            O1.n r4 = r1.f34284a
            if (r0 != r4) goto Lcb
            O1.c r4 = r1.f34285b
            boolean r4 = kotlin.jvm.internal.l.c(r8, r4)
            if (r4 == 0) goto Lcb
            D1.f$a r4 = r1.f34286c
            boolean r4 = kotlin.jvm.internal.l.c(r10, r4)
            if (r4 == 0) goto Lcb
            z1.X r4 = r1.f34287d
            boolean r4 = kotlin.jvm.internal.l.c(r2, r4)
            if (r4 == 0) goto Lcb
            java.lang.Object r4 = r1.f34288e
            boolean r4 = kotlin.jvm.internal.l.c(r7, r4)
            if (r4 != 0) goto Ldb
        Lcb:
            r1.f34284a = r0
            r1.f34285b = r8
            r1.f34286c = r10
            r1.f34287d = r2
            r1.f34288e = r7
            long r7 = p024b0.C3047u1.b(r2, r8, r10)
            r1.f34289f = r7
        Ldb:
            O0.i$a r7 = O0.i.a.f14365a
            boolean r8 = r9.C(r1)
            java.lang.Object r10 = r9.A()
            if (r8 != 0) goto Le9
            if (r10 != r3) goto Lf1
        Le9:
            b0.M1 r10 = new b0.M1
            r10.<init>(r1)
            r9.t(r10)
        Lf1:
            oi.q r10 = (p308oi.q) r10
            O0.i r7 = p252m1.O.a(r7, r10)
            r9.J()
            return r7
    }
}
