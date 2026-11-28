package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H0 implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f34250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p507z1.X f34251c;

    public /* synthetic */ H0(int r1, int r2, p507z1.X r3) {
            r0 = this;
            r0.<init>()
            r0.f34249a = r1
            r0.f34250b = r2
            r0.f34251c = r3
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(java.lang.Object r20, java.lang.Object r21, java.lang.Object r22) {
            r19 = this;
            r0 = r19
            r1 = r20
            O0.i r1 = (O0.i) r1
            r1 = r21
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r2 = r22
            java.lang.Integer r2 = (java.lang.Integer) r2
            r2.getClass()
            r2 = 408240218(0x1855405a, float:2.7562094E-24)
            r1.P(r2)
            int r2 = r0.f34249a
            int r3 = r0.f34250b
            p024b0.I0.a(r2, r3)
            O0.i$a r4 = O0.i.a.f14365a
            r5 = 2147483647(0x7fffffff, float:NaN)
            r6 = 1
            if (r2 != r6) goto L2c
            if (r3 != r5) goto L2c
            r1.J()
            return r4
        L2c:
            z0.E1 r7 = p312p1.C5675o0.f67966h
            java.lang.Object r7 = r1.y(r7)
            O1.c r7 = (O1.c) r7
            z0.E1 r8 = p312p1.C5675o0.f67969k
            java.lang.Object r8 = r1.y(r8)
            D1.f$a r8 = (D1.f.a) r8
            z0.E1 r9 = p312p1.C5675o0.f67971n
            java.lang.Object r9 = r1.y(r9)
            O1.n r9 = (O1.n) r9
            z1.X r0 = r0.f34251c
            boolean r10 = r1.O(r0)
            int r11 = r9.ordinal()
            boolean r11 = r1.e(r11)
            r10 = r10 | r11
            java.lang.Object r11 = r1.A()
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            if (r10 != 0) goto L5d
            if (r11 != r12) goto L64
        L5d:
            z1.X r11 = p507z1.Y.a(r0, r9)
            r1.t(r11)
        L64:
            z1.X r11 = (p507z1.X) r11
            boolean r10 = r1.O(r8)
            boolean r13 = r1.O(r11)
            r10 = r10 | r13
            java.lang.Object r13 = r1.A()
            if (r10 != 0) goto L77
            if (r13 != r12) goto L9a
        L77:
            z1.L r10 = r11.f86331a
            D1.f r13 = r10.f86286f
            D1.p r14 = r10.f86283c
            if (r14 != 0) goto L81
            D1.p r14 = D1.p.f2517d
        L81:
            D1.n r15 = r10.f86284d
            if (r15 == 0) goto L88
            int r15 = r15.f2513a
            goto L89
        L88:
            r15 = 0
        L89:
            D1.o r10 = r10.f86285e
            if (r10 == 0) goto L90
            int r10 = r10.f2514a
            goto L93
        L90:
            r10 = 65535(0xffff, float:9.1834E-41)
        L93:
            D1.A r13 = r8.a(r13, r14, r15, r10)
            r1.t(r13)
        L9a:
            z0.D1 r13 = (p506z0.D1) r13
            java.lang.Object r10 = r13.getValue()
            boolean r14 = r1.O(r7)
            boolean r15 = r1.O(r8)
            r14 = r14 | r15
            boolean r15 = r1.O(r0)
            r14 = r14 | r15
            int r15 = r9.ordinal()
            boolean r15 = r1.e(r15)
            r14 = r14 | r15
            boolean r10 = r1.O(r10)
            r10 = r10 | r14
            java.lang.Object r14 = r1.A()
            r15 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r10 != 0) goto Lc9
            if (r14 != r12) goto Ld9
        Lc9:
            java.lang.String r10 = p024b0.C3047u1.f34695a
            long r17 = p024b0.C3047u1.a(r11, r7, r8, r10, r6)
            long r5 = r17 & r15
            int r5 = (int) r5
            java.lang.Integer r14 = java.lang.Integer.valueOf(r5)
            r1.t(r14)
        Ld9:
            java.lang.Number r14 = (java.lang.Number) r14
            int r5 = r14.intValue()
            java.lang.Object r6 = r13.getValue()
            boolean r10 = r1.O(r7)
            boolean r13 = r1.O(r8)
            r10 = r10 | r13
            boolean r0 = r1.O(r0)
            r0 = r0 | r10
            int r9 = r9.ordinal()
            boolean r9 = r1.e(r9)
            r0 = r0 | r9
            boolean r6 = r1.O(r6)
            r0 = r0 | r6
            java.lang.Object r6 = r1.A()
            if (r0 != 0) goto L107
            if (r6 != r12) goto L12b
        L107:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r6 = p024b0.C3047u1.f34695a
            r0.append(r6)
            r9 = 10
            r0.append(r9)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            r6 = 2
            long r8 = p024b0.C3047u1.a(r11, r7, r8, r0, r6)
            long r8 = r8 & r15
            int r0 = (int) r8
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            r1.t(r6)
        L12b:
            java.lang.Number r6 = (java.lang.Number) r6
            int r0 = r6.intValue()
            int r0 = r0 - r5
            r6 = 0
            r8 = 1
            if (r2 != r8) goto L13b
            r2 = r6
        L137:
            r9 = 2147483647(0x7fffffff, float:NaN)
            goto L143
        L13b:
            int r2 = r2 - r8
            int r2 = r2 * r0
            int r2 = r2 + r5
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L137
        L143:
            if (r3 != r9) goto L146
            goto L14d
        L146:
            int r3 = r3 - r8
            int r3 = r3 * r0
            int r3 = r3 + r5
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
        L14d:
            r0 = 2143289344(0x7fc00000, float:NaN)
            if (r2 == 0) goto L15a
            int r2 = r2.intValue()
            float r2 = r7.q1(r2)
            goto L15b
        L15a:
            r2 = r0
        L15b:
            if (r6 == 0) goto L165
            int r0 = r6.intValue()
            float r0 = r7.q1(r0)
        L165:
            O0.i r0 = S.C2062f1.g(r4, r2, r0)
            r1.J()
            return r0
    }
}
