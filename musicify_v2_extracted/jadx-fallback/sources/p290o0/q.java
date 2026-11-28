package p290o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q extends O0.i.c implements p291o1.B, p291o1.r, p291o1.G0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public java.lang.String f66428L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public p507z1.X f66429M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public D1.f.a f66430Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f66431T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f66432U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f66433V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f66434W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public V0.C f66435X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public java.util.HashMap f66436Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public p290o0.f f66437Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public D1.g f66438a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public o0.q.a f66439b0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f66440a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f66441b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f66442c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p290o0.f f66443d;

        public a(java.lang.String r1, java.lang.String r2) {
                r0 = this;
                r0.<init>()
                r0.f66440a = r1
                r0.f66441b = r2
                r1 = 0
                r0.f66442c = r1
                r1 = 0
                r0.f66443d = r1
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof o0.q.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                o0.q$a r5 = (o0.q.a) r5
                java.lang.String r1 = r5.f66440a
                java.lang.String r3 = r4.f66440a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.f66441b
                java.lang.String r3 = r5.f66441b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                boolean r1 = r4.f66442c
                boolean r3 = r5.f66442c
                if (r1 == r3) goto L29
                return r2
            L29:
                o0.f r4 = r4.f66443d
                o0.f r5 = r5.f66443d
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L34
                return r2
            L34:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                java.lang.String r0 = r3.f66440a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                java.lang.String r2 = r3.f66441b
                int r0 = J3.C.a(r0, r1, r2)
                boolean r2 = r3.f66442c
                int r0 = F9.j.b(r0, r1, r2)
                o0.f r3 = r3.f66443d
                if (r3 != 0) goto L1b
                r3 = 0
                goto L1f
            L1b:
                int r3 = r3.hashCode()
            L1f:
                int r0 = r0 + r3
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "TextSubstitution(layoutCache="
                r0.<init>(r1)
                o0.f r1 = r2.f66443d
                r0.append(r1)
                java.lang.String r1 = ", isShowingSubstitution="
                r0.append(r1)
                boolean r2 = r2.f66442c
                r1 = 41
                java.lang.String r2 = I8.a.a(r0, r2, r1)
                return r2
        }
    }

    @Override // p291o1.G0
    public final void I0(p447w1.L r8) {
            r7 = this;
            r0 = 7
            D1.g r1 = r7.f66438a0
            if (r1 != 0) goto Lc
            D1.g r1 = new D1.g
            r1.<init>(r7, r0)
            r7.f66438a0 = r1
        Lc:
            z1.c r2 = new z1.c
            java.lang.String r3 = r7.f66428L
            r2.<init>(r3)
            vi.l<java.lang.Object>[] r3 = p447w1.H.f80111a
            w1.K<java.util.List<z1.c>> r3 = p447w1.D.f80051B
            java.util.List r2 = Bd.c.l(r2)
            r8.d(r3, r2)
            o0.q$a r2 = r7.f66439b0
            if (r2 == 0) goto L43
            boolean r3 = r2.f66442c
            w1.K<java.lang.Boolean> r4 = p447w1.D.f80053D
            vi.l<java.lang.Object>[] r5 = p447w1.H.f80111a
            r6 = 17
            r6 = r5[r6]
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r8.d(r4, r3)
            z1.c r3 = new z1.c
            java.lang.String r2 = r2.f66441b
            r3.<init>(r2)
            w1.K<z1.c> r2 = p447w1.D.f80052C
            r4 = 16
            r4 = r5[r4]
            r8.d(r2, r3)
        L43:
            S.g0 r2 = new S.g0
            r2.<init>(r7, r0)
            w1.K<w1.a<oi.l<z1.c, java.lang.Boolean>>> r0 = p447w1.C6561p.l
            w1.a r3 = new w1.a
            r4 = 0
            r3.<init>(r4, r2)
            r8.d(r0, r3)
            U5.G r0 = new U5.G
            r2 = 11
            r0.<init>(r7, r2)
            w1.K<w1.a<oi.l<java.lang.Boolean, java.lang.Boolean>>> r2 = p447w1.C6561p.f80164m
            w1.a r3 = new w1.a
            r3.<init>(r4, r0)
            r8.d(r2, r3)
            F7.m r0 = new F7.m
            r2 = 13
            r0.<init>(r7, r2)
            w1.K<w1.a<oi.a<java.lang.Boolean>>> r7 = p447w1.C6561p.f80165n
            w1.a r2 = new w1.a
            r2.<init>(r4, r0)
            r8.d(r7, r2)
            p447w1.H.b(r8, r1)
            return
    }

    @Override // O0.i.c
    public final boolean g2() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p291o1.B
    public final int h(p291o1.L r1, p252m1.InterfaceC5472u r2, int r3) {
            r0 = this;
            o0.q$a r2 = r0.f66439b0
            if (r2 == 0) goto L10
            boolean r3 = r2.f66442c
            if (r3 == 0) goto L9
            goto La
        L9:
            r2 = 0
        La:
            if (r2 == 0) goto L10
            o0.f r2 = r2.f66443d
            if (r2 != 0) goto L14
        L10:
            o0.f r2 = r0.r2()
        L14:
            r2.d(r1)
            O1.n r0 = r1.getLayoutDirection()
            z1.w r0 = r2.e(r0)
            float r0 = r0.c()
            int r0 = p024b0.C3021l1.a(r0)
            return r0
    }

    @Override // p291o1.r
    public final void i(p291o1.H r11) {
            r10 = this;
            boolean r0 = r10.f14366H
            if (r0 != 0) goto L6
            goto La3
        L6:
            o0.q$a r0 = r10.f66439b0
            if (r0 == 0) goto L16
            boolean r1 = r0.f66442c
            if (r1 == 0) goto Lf
            goto L10
        Lf:
            r0 = 0
        L10:
            if (r0 == 0) goto L16
            o0.f r0 = r0.f66443d
            if (r0 != 0) goto L1a
        L16:
            o0.f r0 = r10.r2()
        L1a:
            z1.b r1 = r0.f66348j
            if (r1 == 0) goto Laa
            X0.a r11 = r11.f66522a
            X0.a$b r11 = r11.f25367b
            V0.x r2 = r11.a()
            boolean r11 = r0.f66349k
            if (r11 == 0) goto L43
            long r3 = r0.l
            r0 = 32
            long r5 = r3 >> r0
            int r0 = (int) r5
            float r5 = (float) r0
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r6
            int r0 = (int) r3
            float r6 = (float) r0
            r2.save()
            r7 = 1
            r3 = 0
            r4 = 0
            r2.f(r3, r4, r5, r6, r7)
        L43:
            z1.X r0 = r10.f66429M     // Catch: java.lang.Throwable -> L5d
            z1.L r0 = r0.f86331a     // Catch: java.lang.Throwable -> L5d
            K1.i r3 = r0.f86292m     // Catch: java.lang.Throwable -> L5d
            if (r3 != 0) goto L4d
            K1.i r3 = K1.i.f9875b     // Catch: java.lang.Throwable -> L5d
        L4d:
            r6 = r3
            V0.e0 r3 = r0.f86293n     // Catch: java.lang.Throwable -> L5d
            if (r3 != 0) goto L54
            V0.e0 r3 = V0.e0.f23245d     // Catch: java.lang.Throwable -> L5d
        L54:
            r5 = r3
            X0.f r3 = r0.f86295p     // Catch: java.lang.Throwable -> L5d
            if (r3 != 0) goto L5b
            X0.i r3 = X0.i.f25382a     // Catch: java.lang.Throwable -> L5d
        L5b:
            r7 = r3
            goto L60
        L5d:
            r0 = move-exception
            r10 = r0
            goto La4
        L60:
            K1.k r0 = r0.f86281a     // Catch: java.lang.Throwable -> L5d
            V0.v r3 = r0.d()     // Catch: java.lang.Throwable -> L5d
            if (r3 == 0) goto L76
            z1.X r10 = r10.f66429M     // Catch: java.lang.Throwable -> L5d
            z1.L r10 = r10.f86331a     // Catch: java.lang.Throwable -> L5d
            K1.k r10 = r10.f86281a     // Catch: java.lang.Throwable -> L5d
            float r4 = r10.getAlpha()     // Catch: java.lang.Throwable -> L5d
            r1.l(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L5d
            goto L9e
        L76:
            V0.C r0 = r10.f66435X     // Catch: java.lang.Throwable -> L5d
            if (r0 == 0) goto L7f
            long r3 = r0.a()     // Catch: java.lang.Throwable -> L5d
            goto L81
        L7f:
            long r3 = V0.C2558y.f23311i     // Catch: java.lang.Throwable -> L5d
        L81:
            r8 = 16
            int r0 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r0 == 0) goto L88
            goto L9b
        L88:
            z1.X r0 = r10.f66429M     // Catch: java.lang.Throwable -> L5d
            long r3 = r0.b()     // Catch: java.lang.Throwable -> L5d
            int r0 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r0 == 0) goto L99
            z1.X r10 = r10.f66429M     // Catch: java.lang.Throwable -> L5d
            long r3 = r10.b()     // Catch: java.lang.Throwable -> L5d
            goto L9b
        L99:
            long r3 = V0.C2558y.f23304b     // Catch: java.lang.Throwable -> L5d
        L9b:
            r1.k(r2, r3, r5, r6, r7)     // Catch: java.lang.Throwable -> L5d
        L9e:
            if (r11 == 0) goto La3
            r2.g()
        La3:
            return
        La4:
            if (r11 == 0) goto La9
            r2.g()
        La9:
            throw r10
        Laa:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r0 = "Internal Error: ParagraphLayoutCache could not provide a Paragraph during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: (layoutCache="
            r11.<init>(r0)
            o0.f r0 = r10.f66437Z
            r11.append(r0)
            java.lang.String r0 = ", textSubstitution="
            r11.append(r0)
            o0.q$a r10 = r10.f66439b0
            r11.append(r10)
            r10 = 41
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            R.d.b(r10)
            ai.h r10 = new ai.h
            r10.<init>()
            throw r10
    }

    @Override // p291o1.B
    public final int k(p291o1.L r2, p252m1.InterfaceC5472u r3, int r4) {
            r1 = this;
            o0.q$a r3 = r1.f66439b0
            if (r3 == 0) goto L10
            boolean r0 = r3.f66442c
            if (r0 == 0) goto L9
            goto La
        L9:
            r3 = 0
        La:
            if (r3 == 0) goto L10
            o0.f r3 = r3.f66443d
            if (r3 != 0) goto L14
        L10:
            o0.f r3 = r1.r2()
        L14:
            r3.d(r2)
            O1.n r1 = r2.getLayoutDirection()
            int r1 = r3.a(r4, r1)
            return r1
    }

    @Override // p291o1.B
    public final int n(p291o1.L r2, p252m1.InterfaceC5472u r3, int r4) {
            r1 = this;
            o0.q$a r3 = r1.f66439b0
            if (r3 == 0) goto L10
            boolean r0 = r3.f66442c
            if (r0 == 0) goto L9
            goto La
        L9:
            r3 = 0
        La:
            if (r3 == 0) goto L10
            o0.f r3 = r3.f66443d
            if (r3 != 0) goto L14
        L10:
            o0.f r3 = r1.r2()
        L14:
            r3.d(r2)
            O1.n r1 = r2.getLayoutDirection()
            int r1 = r3.a(r4, r1)
            return r1
    }

    @Override // p291o1.B
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r5, p252m1.Z r6, long r7) {
            r4 = this;
            java.lang.String r0 = "TextStringSimpleNode::measure"
            android.os.Trace.beginSection(r0)
            o0.q$a r0 = r4.f66439b0     // Catch: java.lang.Throwable -> L92
            if (r0 == 0) goto L15
            boolean r1 = r0.f66442c     // Catch: java.lang.Throwable -> L92
            if (r1 == 0) goto Le
            goto Lf
        Le:
            r0 = 0
        Lf:
            if (r0 == 0) goto L15
            o0.f r0 = r0.f66443d     // Catch: java.lang.Throwable -> L92
            if (r0 != 0) goto L19
        L15:
            o0.f r0 = r4.r2()     // Catch: java.lang.Throwable -> L92
        L19:
            r0.d(r5)     // Catch: java.lang.Throwable -> L92
            O1.n r1 = r5.getLayoutDirection()     // Catch: java.lang.Throwable -> L92
            boolean r7 = r0.b(r7, r1)     // Catch: java.lang.Throwable -> L92
            z1.w r8 = r0.f66351n     // Catch: java.lang.Throwable -> L92
            if (r8 == 0) goto L2b
            r8.a()     // Catch: java.lang.Throwable -> L92
        L2b:
            kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L92
            z1.b r8 = r0.f66348j     // Catch: java.lang.Throwable -> L92
            kotlin.jvm.internal.l.d(r8)     // Catch: java.lang.Throwable -> L92
            long r0 = r0.l     // Catch: java.lang.Throwable -> L92
            if (r7 == 0) goto L6b
            r7 = 2
            o1.d0 r2 = p291o1.C5571k.e(r4, r7)     // Catch: java.lang.Throwable -> L92
            r2.C1()     // Catch: java.lang.Throwable -> L92
            java.util.HashMap r2 = r4.f66436Y     // Catch: java.lang.Throwable -> L92
            if (r2 != 0) goto L49
            java.util.HashMap r2 = new java.util.HashMap     // Catch: java.lang.Throwable -> L92
            r2.<init>(r7)     // Catch: java.lang.Throwable -> L92
            r4.f66436Y = r2     // Catch: java.lang.Throwable -> L92
        L49:
            m1.o r7 = p252m1.C5435b.f64951a     // Catch: java.lang.Throwable -> L92
            float r3 = r8.c()     // Catch: java.lang.Throwable -> L92
            int r3 = java.lang.Math.round(r3)     // Catch: java.lang.Throwable -> L92
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L92
            r2.put(r7, r3)     // Catch: java.lang.Throwable -> L92
            m1.o r7 = p252m1.C5435b.f64952b     // Catch: java.lang.Throwable -> L92
            float r8 = r8.f()     // Catch: java.lang.Throwable -> L92
            int r8 = java.lang.Math.round(r8)     // Catch: java.lang.Throwable -> L92
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L92
            r2.put(r7, r8)     // Catch: java.lang.Throwable -> L92
        L6b:
            r7 = 32
            long r7 = r0 >> r7
            int r7 = (int) r7     // Catch: java.lang.Throwable -> L92
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r8 = (int) r0     // Catch: java.lang.Throwable -> L92
            long r0 = O1.a.C0145a.b(r7, r7, r8, r8)     // Catch: java.lang.Throwable -> L92
            m1.y0 r6 = r6.z(r0)     // Catch: java.lang.Throwable -> L92
            java.util.HashMap r4 = r4.f66436Y     // Catch: java.lang.Throwable -> L92
            kotlin.jvm.internal.l.d(r4)     // Catch: java.lang.Throwable -> L92
            S.s0 r0 = new S.s0     // Catch: java.lang.Throwable -> L92
            r1 = 1
            r0.<init>(r1, r6)     // Catch: java.lang.Throwable -> L92
            m1.b0 r4 = r5.G0(r7, r8, r4, r0)     // Catch: java.lang.Throwable -> L92
            android.os.Trace.endSection()
            return r4
        L92:
            r4 = move-exception
            android.os.Trace.endSection()
            throw r4
    }

    public final p290o0.f r2() {
            r9 = this;
            o0.f r0 = r9.f66437Z
            if (r0 != 0) goto L19
            o0.f r1 = new o0.f
            java.lang.String r2 = r9.f66428L
            z1.X r3 = r9.f66429M
            D1.f$a r4 = r9.f66430Q
            int r5 = r9.f66431T
            boolean r6 = r9.f66432U
            int r7 = r9.f66433V
            int r8 = r9.f66434W
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r9.f66437Z = r1
        L19:
            o0.f r9 = r9.f66437Z
            kotlin.jvm.internal.l.d(r9)
            return r9
    }

    @Override // p291o1.B
    public final int s(p291o1.L r1, p252m1.InterfaceC5472u r2, int r3) {
            r0 = this;
            o0.q$a r2 = r0.f66439b0
            if (r2 == 0) goto L10
            boolean r3 = r2.f66442c
            if (r3 == 0) goto L9
            goto La
        L9:
            r2 = 0
        La:
            if (r2 == 0) goto L10
            o0.f r2 = r2.f66443d
            if (r2 != 0) goto L14
        L10:
            o0.f r2 = r0.r2()
        L14:
            r2.d(r1)
            O1.n r0 = r1.getLayoutDirection()
            z1.w r0 = r2.e(r0)
            float r0 = r0.b()
            int r0 = p024b0.C3021l1.a(r0)
            return r0
    }
}
