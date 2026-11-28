package p290o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o extends O0.i.c implements p291o1.B, p291o1.r, p291o1.G0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public p507z1.C7015c f66399L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public p507z1.X f66400M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public D1.f.a f66401Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public p308oi.l<? super p507z1.Q, kotlin.Unit> f66402T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f66403U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f66404V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f66405W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public int f66406X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public java.util.List<p507z1.C7015c.d<p507z1.A>> f66407Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public p308oi.l<? super java.util.List<U0.d>, kotlin.Unit> f66408Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public p290o0.i f66409a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public V0.C f66410b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public p308oi.l<? super o0.o.a, kotlin.Unit> f66411c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public java.util.Map<p252m1.AbstractC5433a, java.lang.Integer> f66412d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public p290o0.e f66413e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public I.E0 f66414f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public o0.o.a f66415g0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p507z1.C7015c f66416a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p507z1.C7015c f66417b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f66418c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p290o0.e f66419d;

        public a(p507z1.C7015c r1, p507z1.C7015c r2) {
                r0 = this;
                r0.<init>()
                r0.f66416a = r1
                r0.f66417b = r2
                r1 = 0
                r0.f66418c = r1
                r1 = 0
                r0.f66419d = r1
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof o0.o.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                o0.o$a r5 = (o0.o.a) r5
                z1.c r1 = r5.f66416a
                z1.c r3 = r4.f66416a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                z1.c r1 = r4.f66417b
                z1.c r3 = r5.f66417b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                boolean r1 = r4.f66418c
                boolean r3 = r5.f66418c
                if (r1 == r3) goto L29
                return r2
            L29:
                o0.e r4 = r4.f66419d
                o0.e r5 = r5.f66419d
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L34
                return r2
            L34:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                z1.c r0 = r3.f66416a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                z1.c r2 = r3.f66417b
                int r2 = r2.hashCode()
                int r2 = r2 + r0
                int r2 = r2 * r1
                boolean r0 = r3.f66418c
                int r0 = F9.j.b(r2, r1, r0)
                o0.e r3 = r3.f66419d
                if (r3 != 0) goto L1d
                r3 = 0
                goto L21
            L1d:
                int r3 = r3.hashCode()
            L21:
                int r0 = r0 + r3
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "TextSubstitutionValue(original="
                r0.<init>(r1)
                z1.c r1 = r2.f66416a
                r0.append(r1)
                java.lang.String r1 = ", substitution="
                r0.append(r1)
                z1.c r1 = r2.f66417b
                r0.append(r1)
                java.lang.String r1 = ", isShowingSubstitution="
                r0.append(r1)
                boolean r1 = r2.f66418c
                r0.append(r1)
                java.lang.String r1 = ", layoutCache="
                r0.append(r1)
                o0.e r2 = r2.f66419d
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    public o() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public o(p507z1.C7015c r1, p507z1.X r2, D1.f.a r3, p308oi.l r4, int r5, boolean r6, int r7, int r8, java.util.List r9, p308oi.l r10, p290o0.i r11, V0.C r12, p308oi.l r13) {
            r0 = this;
            r0.<init>()
            r0.f66399L = r1
            r0.f66400M = r2
            r0.f66401Q = r3
            r0.f66402T = r4
            r0.f66403U = r5
            r0.f66404V = r6
            r0.f66405W = r7
            r0.f66406X = r8
            r0.f66407Y = r9
            r0.f66408Z = r10
            r0.f66409a0 = r11
            r0.f66410b0 = r12
            r0.f66411c0 = r13
            return
    }

    @Override // p291o1.G0
    public final void I0(p447w1.L r8) {
            r7 = this;
            r0 = 9
            I.E0 r1 = r7.f66414f0
            if (r1 != 0) goto Ld
            I.E0 r1 = new I.E0
            r1.<init>(r7, r0)
            r7.f66414f0 = r1
        Ld:
            z1.c r2 = r7.f66399L
            vi.l<java.lang.Object>[] r3 = p447w1.H.f80111a
            w1.K<java.util.List<z1.c>> r3 = p447w1.D.f80051B
            java.util.List r2 = Bd.c.l(r2)
            r8.d(r3, r2)
            o0.o$a r2 = r7.f66415g0
            if (r2 == 0) goto L3a
            z1.c r3 = r2.f66417b
            w1.K<z1.c> r4 = p447w1.D.f80052C
            vi.l<java.lang.Object>[] r5 = p447w1.H.f80111a
            r6 = 16
            r6 = r5[r6]
            r8.d(r4, r3)
            boolean r2 = r2.f66418c
            w1.K<java.lang.Boolean> r3 = p447w1.D.f80053D
            r4 = 17
            r4 = r5[r4]
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r8.d(r3, r2)
        L3a:
            C9.k r2 = new C9.k
            r3 = 13
            r2.<init>(r7, r3)
            w1.K<w1.a<oi.l<z1.c, java.lang.Boolean>>> r3 = p447w1.C6561p.l
            w1.a r4 = new w1.a
            r5 = 0
            r4.<init>(r5, r2)
            r8.d(r3, r4)
            Sb.K1 r2 = new Sb.K1
            r3 = 11
            r2.<init>(r7, r3)
            w1.K<w1.a<oi.l<java.lang.Boolean, java.lang.Boolean>>> r3 = p447w1.C6561p.f80164m
            w1.a r4 = new w1.a
            r4.<init>(r5, r2)
            r8.d(r3, r4)
            K.L0 r2 = new K.L0
            r2.<init>(r7, r0)
            w1.K<w1.a<oi.a<java.lang.Boolean>>> r7 = p447w1.C6561p.f80165n
            w1.a r0 = new w1.a
            r0.<init>(r5, r2)
            r8.d(r7, r0)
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
            o0.e r0 = r0.t2(r1)
            O1.n r1 = r1.getLayoutDirection()
            z1.t r0 = r0.e(r1)
            float r0 = r0.c()
            int r0 = p024b0.C3021l1.a(r0)
            return r0
    }

    @Override // p291o1.r
    public final void i(p291o1.H r24) {
            r23 = this;
            r0 = r23
            boolean r1 = r0.f14366H
            if (r1 != 0) goto L8
            goto L18e
        L8:
            o0.i r1 = r0.f66409a0
            r2 = r24
            X0.a r9 = r2.f66522a
            r10 = 3
            r11 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r13 = 32
            r14 = 0
            if (r1 == 0) goto Lc6
            p0.Z r3 = r1.f66371b
            F.q r3 = r3.d()
            long r4 = r1.f66370a
            java.lang.Object r3 = r3.b(r4)
            p0.D r3 = (p311p0.D) r3
            if (r3 != 0) goto L2a
            goto L55
        L2a:
            p0.D$a r4 = r3.f67498b
            p0.D$a r5 = r3.f67497a
            boolean r3 = r3.f67499c
            if (r3 != 0) goto L35
            int r6 = r5.f67501b
            goto L37
        L35:
            int r6 = r4.f67501b
        L37:
            if (r3 != 0) goto L3c
            int r3 = r4.f67501b
            goto L3e
        L3c:
            int r3 = r5.f67501b
        L3e:
            if (r6 != r3) goto L41
            goto L55
        L41:
            if (r6 <= 0) goto L44
            r6 = r14
        L44:
            if (r3 <= 0) goto L47
            r3 = r14
        L47:
            o0.m r4 = r1.f66373d
            z1.Q r4 = r4.f66387b
            if (r4 == 0) goto L52
            V0.k r3 = r4.j(r6, r3)
            goto L53
        L52:
            r3 = 0
        L53:
            if (r3 != 0) goto L57
        L55:
            goto Lc6
        L57:
            o0.m r4 = r1.f66373d
            z1.Q r4 = r4.f66387b
            if (r4 == 0) goto Lb9
            z1.P r5 = r4.f86313a
            int r5 = r5.f86308f
            if (r5 != r10) goto L64
            goto Lb9
        L64:
            boolean r4 = r4.d()
            if (r4 == 0) goto Lb9
            long r4 = r9.c()
            long r4 = r4 >> r13
            int r4 = (int) r4
            float r18 = java.lang.Float.intBitsToFloat(r4)
            long r4 = r9.c()
            long r4 = r4 & r11
            int r4 = (int) r4
            float r19 = java.lang.Float.intBitsToFloat(r4)
            X0.a$b r4 = r9.f25367b
            long r5 = r4.d()
            V0.x r7 = r4.a()
            r7.save()
            X0.b r15 = r4.f25374a     // Catch: java.lang.Throwable -> Lb2
            r20 = 1
            r16 = 0
            r17 = 0
            r15.g(r16, r17, r18, r19, r20)     // Catch: java.lang.Throwable -> Lb2
            r7 = r5
            r6 = r4
            long r4 = r1.f66372c     // Catch: java.lang.Throwable -> Lae
            r1 = r6
            r6 = 0
            r15 = r7
            r7 = 0
            r8 = 60
            r21 = r15
            r15 = r11
            r11 = r21
            X0.e.g0(r2, r3, r4, r6, r7, r8)     // Catch: java.lang.Throwable -> Lac
            H.C1151a.i(r1, r11)
            goto Lc7
        Lac:
            r0 = move-exception
            goto Lb5
        Lae:
            r0 = move-exception
            r1 = r6
            r11 = r7
            goto Lb5
        Lb2:
            r0 = move-exception
            r1 = r4
            r11 = r5
        Lb5:
            H.C1151a.i(r1, r11)
            throw r0
        Lb9:
            r15 = r11
            r7 = 0
            r8 = 60
            long r4 = r1.f66372c
            r6 = 0
            r2 = r24
            X0.e.g0(r2, r3, r4, r6, r7, r8)
            goto Lc7
        Lc6:
            r15 = r11
        Lc7:
            X0.a$b r1 = r9.f25367b
            V0.x r3 = r1.a()
            o0.e r1 = r23.t2(r24)
            z1.Q r2 = r1.f66335n
            if (r2 == 0) goto L199
            boolean r1 = r2.d()
            r9 = 1
            if (r1 == 0) goto Le3
            int r1 = r0.f66403U
            if (r1 != r10) goto Le1
            goto Le3
        Le1:
            r1 = r9
            goto Le4
        Le3:
            r1 = r14
        Le4:
            if (r1 == 0) goto L10a
            long r4 = r2.f86315c
            long r6 = r4 >> r13
            int r6 = (int) r6
            float r6 = (float) r6
            long r4 = r4 & r15
            int r4 = (int) r4
            float r4 = (float) r4
            int r5 = java.lang.Float.floatToRawIntBits(r6)
            long r5 = (long) r5
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r7 = (long) r4
            long r4 = r5 << r13
            long r6 = r7 & r15
            long r4 = r4 | r6
            r6 = 0
            U0.d r4 = L0.a.e(r6, r4)
            r3.save()
            r3.r(r4)
        L10a:
            z1.X r4 = r0.f66400M     // Catch: java.lang.Throwable -> L124
            z1.L r4 = r4.f86331a     // Catch: java.lang.Throwable -> L124
            K1.i r5 = r4.f86292m     // Catch: java.lang.Throwable -> L124
            if (r5 != 0) goto L114
            K1.i r5 = K1.i.f9875b     // Catch: java.lang.Throwable -> L124
        L114:
            r7 = r5
            V0.e0 r5 = r4.f86293n     // Catch: java.lang.Throwable -> L124
            if (r5 != 0) goto L11b
            V0.e0 r5 = V0.e0.f23245d     // Catch: java.lang.Throwable -> L124
        L11b:
            r6 = r5
            X0.f r5 = r4.f86295p     // Catch: java.lang.Throwable -> L124
            if (r5 != 0) goto L122
            X0.i r5 = X0.i.f25382a     // Catch: java.lang.Throwable -> L124
        L122:
            r8 = r5
            goto L127
        L124:
            r0 = move-exception
            goto L193
        L127:
            K1.k r4 = r4.f86281a     // Catch: java.lang.Throwable -> L124
            V0.v r4 = r4.d()     // Catch: java.lang.Throwable -> L124
            z1.s r2 = r2.f86314b
            if (r4 == 0) goto L13f
            z1.X r5 = r0.f66400M     // Catch: java.lang.Throwable -> L124
            z1.L r5 = r5.f86331a     // Catch: java.lang.Throwable -> L124
            K1.k r5 = r5.f86281a     // Catch: java.lang.Throwable -> L124
            float r5 = r5.getAlpha()     // Catch: java.lang.Throwable -> L124
            p507z1.C7030s.j(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L124
            goto L167
        L13f:
            V0.C r4 = r0.f66410b0     // Catch: java.lang.Throwable -> L124
            if (r4 == 0) goto L148
            long r4 = r4.a()     // Catch: java.lang.Throwable -> L124
            goto L14a
        L148:
            long r4 = V0.C2558y.f23311i     // Catch: java.lang.Throwable -> L124
        L14a:
            r10 = 16
            int r12 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r12 == 0) goto L151
            goto L164
        L151:
            z1.X r4 = r0.f66400M     // Catch: java.lang.Throwable -> L124
            long r4 = r4.b()     // Catch: java.lang.Throwable -> L124
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 == 0) goto L162
            z1.X r4 = r0.f66400M     // Catch: java.lang.Throwable -> L124
            long r4 = r4.b()     // Catch: java.lang.Throwable -> L124
            goto L164
        L162:
            long r4 = V0.C2558y.f23304b     // Catch: java.lang.Throwable -> L124
        L164:
            p507z1.C7030s.i(r2, r3, r4, r6, r7, r8)     // Catch: java.lang.Throwable -> L124
        L167:
            if (r1 == 0) goto L16c
            r3.g()
        L16c:
            o0.o$a r1 = r0.f66415g0
            if (r1 == 0) goto L176
            boolean r1 = r1.f66418c
            if (r1 != r9) goto L176
            r1 = r14
            goto L17c
        L176:
            z1.c r1 = r0.f66399L
            boolean r1 = D1.c.o(r1)
        L17c:
            if (r1 != 0) goto L18f
            java.util.List<z1.c$d<z1.A>> r0 = r0.f66407Y
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L18a
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L18b
        L18a:
            r14 = r9
        L18b:
            if (r14 != 0) goto L18e
            goto L18f
        L18e:
            return
        L18f:
            r24.Z1()
            return
        L193:
            if (r1 == 0) goto L198
            r3.g()
        L198:
            throw r0
        L199:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
    }

    @Override // p291o1.B
    public final int k(p291o1.L r1, p252m1.InterfaceC5472u r2, int r3) {
            r0 = this;
            o0.e r0 = r0.t2(r1)
            O1.n r1 = r1.getLayoutDirection()
            int r0 = r0.a(r3, r1)
            return r0
    }

    @Override // p291o1.B
    public final int n(p291o1.L r1, p252m1.InterfaceC5472u r2, int r3) {
            r0 = this;
            o0.e r0 = r0.t2(r1)
            O1.n r1 = r1.getLayoutDirection()
            int r0 = r0.a(r3, r1)
            return r0
    }

    @Override // p291o1.B
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r5, p252m1.Z r6, long r7) {
            r4 = this;
            java.lang.String r0 = "TextAnnotatedStringNode:measure"
            android.os.Trace.beginSection(r0)
            o0.e r0 = r4.t2(r5)     // Catch: java.lang.Throwable -> Lc3
            O1.n r1 = r5.getLayoutDirection()     // Catch: java.lang.Throwable -> Lc3
            boolean r7 = r0.c(r7, r1)     // Catch: java.lang.Throwable -> Lc3
            z1.Q r8 = r0.f66335n     // Catch: java.lang.Throwable -> Lc3
            if (r8 == 0) goto Laf
            z1.s r0 = r8.f86314b     // Catch: java.lang.Throwable -> Lc3
            z1.t r0 = r0.f86397a     // Catch: java.lang.Throwable -> Lc3
            r0.a()     // Catch: java.lang.Throwable -> Lc3
            if (r7 == 0) goto L7d
            r7 = 2
            o1.d0 r0 = p291o1.C5571k.e(r4, r7)     // Catch: java.lang.Throwable -> Lc3
            r0.C1()     // Catch: java.lang.Throwable -> Lc3
            oi.l<? super z1.Q, kotlin.Unit> r0 = r4.f66402T     // Catch: java.lang.Throwable -> Lc3
            if (r0 == 0) goto L2d
            r0.invoke(r8)     // Catch: java.lang.Throwable -> Lc3
        L2d:
            o0.i r0 = r4.f66409a0     // Catch: java.lang.Throwable -> Lc3
            if (r0 == 0) goto L54
            o0.m r1 = r0.f66373d     // Catch: java.lang.Throwable -> Lc3
            z1.Q r1 = r1.f66387b     // Catch: java.lang.Throwable -> Lc3
            if (r1 == 0) goto L4a
            z1.P r1 = r1.f86313a     // Catch: java.lang.Throwable -> Lc3
            z1.c r1 = r1.f86303a     // Catch: java.lang.Throwable -> Lc3
            z1.P r2 = r8.f86313a     // Catch: java.lang.Throwable -> Lc3
            z1.c r2 = r2.f86303a     // Catch: java.lang.Throwable -> Lc3
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)     // Catch: java.lang.Throwable -> Lc3
            if (r1 != 0) goto L4a
            p0.Z r1 = r0.f66371b     // Catch: java.lang.Throwable -> Lc3
            r1.c()     // Catch: java.lang.Throwable -> Lc3
        L4a:
            o0.m r1 = r0.f66373d     // Catch: java.lang.Throwable -> Lc3
            r2 = 1
            r3 = 0
            o0.m r1 = p290o0.m.a(r1, r3, r8, r2)     // Catch: java.lang.Throwable -> Lc3
            r0.f66373d = r1     // Catch: java.lang.Throwable -> Lc3
        L54:
            java.util.Map<m1.a, java.lang.Integer> r0 = r4.f66412d0     // Catch: java.lang.Throwable -> Lc3
            if (r0 != 0) goto L5d
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> Lc3
            r0.<init>(r7)     // Catch: java.lang.Throwable -> Lc3
        L5d:
            m1.o r7 = p252m1.C5435b.f64951a     // Catch: java.lang.Throwable -> Lc3
            float r1 = r8.f86316d     // Catch: java.lang.Throwable -> Lc3
            int r1 = java.lang.Math.round(r1)     // Catch: java.lang.Throwable -> Lc3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> Lc3
            r0.put(r7, r1)     // Catch: java.lang.Throwable -> Lc3
            m1.o r7 = p252m1.C5435b.f64952b     // Catch: java.lang.Throwable -> Lc3
            float r1 = r8.f86317e     // Catch: java.lang.Throwable -> Lc3
            int r1 = java.lang.Math.round(r1)     // Catch: java.lang.Throwable -> Lc3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> Lc3
            r0.put(r7, r1)     // Catch: java.lang.Throwable -> Lc3
            r4.f66412d0 = r0     // Catch: java.lang.Throwable -> Lc3
        L7d:
            oi.l<? super java.util.List<U0.d>, kotlin.Unit> r7 = r4.f66408Z     // Catch: java.lang.Throwable -> Lc3
            if (r7 == 0) goto L86
            java.util.ArrayList r0 = r8.f86318f     // Catch: java.lang.Throwable -> Lc3
            r7.invoke(r0)     // Catch: java.lang.Throwable -> Lc3
        L86:
            r7 = 32
            long r0 = r8.f86315c
            long r7 = r0 >> r7
            int r7 = (int) r7
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r8 = (int) r0
            long r0 = O1.a.C0145a.b(r7, r7, r8, r8)     // Catch: java.lang.Throwable -> Lc3
            m1.y0 r6 = r6.z(r0)     // Catch: java.lang.Throwable -> Lc3
            java.util.Map<m1.a, java.lang.Integer> r4 = r4.f66412d0     // Catch: java.lang.Throwable -> Lc3
            kotlin.jvm.internal.l.d(r4)     // Catch: java.lang.Throwable -> Lc3
            Sb.w r0 = new Sb.w     // Catch: java.lang.Throwable -> Lc3
            r1 = 5
            r0.<init>(r6, r1)     // Catch: java.lang.Throwable -> Lc3
            m1.b0 r4 = r5.G0(r7, r8, r4, r0)     // Catch: java.lang.Throwable -> Lc3
            android.os.Trace.endSection()
            return r4
        Laf:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lc3
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r6 = "Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: "
            r5.<init>(r6)     // Catch: java.lang.Throwable -> Lc3
            r5.append(r0)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> Lc3
            r4.<init>(r5)     // Catch: java.lang.Throwable -> Lc3
            throw r4     // Catch: java.lang.Throwable -> Lc3
        Lc3:
            r4 = move-exception
            android.os.Trace.endSection()
            throw r4
    }

    public final void r2(boolean r14, boolean r15, boolean r16, boolean r17) {
            r13 = this;
            if (r15 != 0) goto L6
            if (r16 != 0) goto L6
            if (r17 == 0) goto L52
        L6:
            o0.e r0 = r13.s2()
            z1.c r1 = r13.f66399L
            z1.X r2 = r13.f66400M
            D1.f$a r3 = r13.f66401Q
            int r4 = r13.f66403U
            boolean r5 = r13.f66404V
            int r6 = r13.f66405W
            int r7 = r13.f66406X
            java.util.List<z1.c$d<z1.A>> r8 = r13.f66407Y
            r0.f66323a = r1
            z1.X r1 = r0.f66333k
            boolean r1 = r2.c(r1)
            r0.f66333k = r2
            r2 = -1
            r9 = 0
            r10 = 2
            if (r1 != 0) goto L36
            long r11 = r0.f66338q
            long r11 = r11 << r10
            r0.f66338q = r11
            r0.l = r9
            r0.f66335n = r9
            r0.f66337p = r2
            r0.f66336o = r2
        L36:
            r0.f66324b = r3
            r0.f66325c = r4
            r0.f66326d = r5
            r0.f66327e = r6
            r0.f66328f = r7
            r0.f66329g = r8
            long r3 = r0.f66338q
            long r3 = r3 << r10
            r5 = 2
            long r3 = r3 | r5
            r0.f66338q = r3
            r0.l = r9
            r0.f66335n = r9
            r0.f66337p = r2
            r0.f66336o = r2
        L52:
            boolean r0 = r13.f14366H
            if (r0 != 0) goto L57
            goto L7b
        L57:
            if (r15 != 0) goto L5f
            if (r14 == 0) goto L66
            I.E0 r0 = r13.f66414f0
            if (r0 == 0) goto L66
        L5f:
            o1.E r0 = p291o1.C5571k.g(r13)
            r0.Q()
        L66:
            if (r15 != 0) goto L6c
            if (r16 != 0) goto L6c
            if (r17 == 0) goto L76
        L6c:
            o1.E r15 = p291o1.C5571k.g(r13)
            r15.P()
            p291o1.C5583s.a(r13)
        L76:
            if (r14 == 0) goto L7b
            p291o1.C5583s.a(r13)
        L7b:
            return
    }

    @Override // p291o1.B
    public final int s(p291o1.L r1, p252m1.InterfaceC5472u r2, int r3) {
            r0 = this;
            o0.e r0 = r0.t2(r1)
            O1.n r1 = r1.getLayoutDirection()
            z1.t r0 = r0.e(r1)
            float r0 = r0.b()
            int r0 = p024b0.C3021l1.a(r0)
            return r0
    }

    public final p290o0.e s2() {
            r10 = this;
            o0.e r0 = r10.f66413e0
            if (r0 != 0) goto L1b
            o0.e r1 = new o0.e
            z1.c r2 = r10.f66399L
            z1.X r3 = r10.f66400M
            D1.f$a r4 = r10.f66401Q
            int r5 = r10.f66403U
            boolean r6 = r10.f66404V
            int r7 = r10.f66405W
            int r8 = r10.f66406X
            java.util.List<z1.c$d<z1.A>> r9 = r10.f66407Y
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r10.f66413e0 = r1
        L1b:
            o0.e r10 = r10.f66413e0
            kotlin.jvm.internal.l.d(r10)
            return r10
    }

    public final p290o0.e t2(O1.c r3) {
            r2 = this;
            o0.o$a r0 = r2.f66415g0
            if (r0 == 0) goto L10
            boolean r1 = r0.f66418c
            if (r1 == 0) goto L10
            o0.e r0 = r0.f66419d
            if (r0 == 0) goto L10
            r0.d(r3)
            return r0
        L10:
            o0.e r2 = r2.s2()
            r2.d(r3)
            return r2
    }

    public final boolean u2(p308oi.l<? super p507z1.Q, kotlin.Unit> r3, p308oi.l<? super java.util.List<U0.d>, kotlin.Unit> r4, p290o0.i r5, p308oi.l<? super o0.o.a, kotlin.Unit> r6) {
            r2 = this;
            oi.l<? super z1.Q, kotlin.Unit> r0 = r2.f66402T
            r1 = 1
            if (r0 == r3) goto L9
            r2.f66402T = r3
            r3 = r1
            goto La
        L9:
            r3 = 0
        La:
            oi.l<? super java.util.List<U0.d>, kotlin.Unit> r0 = r2.f66408Z
            if (r0 == r4) goto L11
            r2.f66408Z = r4
            r3 = r1
        L11:
            o0.i r4 = r2.f66409a0
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L1c
            r2.f66409a0 = r5
            r3 = r1
        L1c:
            oi.l<? super o0.o$a, kotlin.Unit> r4 = r2.f66411c0
            if (r4 == r6) goto L23
            r2.f66411c0 = r6
            return r1
        L23:
            return r3
    }

    public final boolean v2(p507z1.X r3, java.util.List r4, int r5, int r6, boolean r7, D1.f.a r8, int r9) {
            r2 = this;
            z1.X r0 = r2.f66400M
            boolean r0 = r0.c(r3)
            r1 = 1
            r0 = r0 ^ r1
            r2.f66400M = r3
            java.util.List<z1.c$d<z1.A>> r3 = r2.f66407Y
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L15
            r2.f66407Y = r4
            r0 = r1
        L15:
            int r3 = r2.f66406X
            if (r3 == r5) goto L1c
            r2.f66406X = r5
            r0 = r1
        L1c:
            int r3 = r2.f66405W
            if (r3 == r6) goto L23
            r2.f66405W = r6
            r0 = r1
        L23:
            boolean r3 = r2.f66404V
            if (r3 == r7) goto L2a
            r2.f66404V = r7
            r0 = r1
        L2a:
            D1.f$a r3 = r2.f66401Q
            boolean r3 = kotlin.jvm.internal.l.c(r3, r8)
            if (r3 != 0) goto L35
            r2.f66401Q = r8
            r0 = r1
        L35:
            int r3 = r2.f66403U
            if (r3 != r9) goto L3b
            r1 = r0
            goto L3d
        L3b:
            r2.f66403U = r9
        L3d:
            return r1
    }

    public final boolean w2(p507z1.C7015c r4) {
            r3 = this;
            z1.c r0 = r3.f66399L
            java.lang.String r0 = r0.f86347b
            java.lang.String r1 = r4.f86347b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            z1.c r1 = r3.f66399L
            java.util.List<z1.c$d<? extends z1.c$a>> r1 = r1.f86346a
            java.util.List<z1.c$d<? extends z1.c$a>> r2 = r4.f86346a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r0 == 0) goto L1b
            if (r1 != 0) goto L19
            goto L1b
        L19:
            r1 = 0
            goto L1c
        L1b:
            r1 = 1
        L1c:
            if (r1 == 0) goto L20
            r3.f66399L = r4
        L20:
            if (r0 != 0) goto L25
            r4 = 0
            r3.f66415g0 = r4
        L25:
            return r1
    }
}
