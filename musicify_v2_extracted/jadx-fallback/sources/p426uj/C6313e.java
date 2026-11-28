package p426uj;

/* JADX INFO: renamed from: uj.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6313e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p426uj.C6313e f77044a = null;

    /* JADX INFO: renamed from: uj.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77045a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f77046b = null;

        static {
                xj.q[] r0 = p484xj.q.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                xj.q r2 = p484xj.q.INV     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                xj.q r3 = p484xj.q.OUT     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                r3 = 3
                xj.q r4 = p484xj.q.IN     // Catch: java.lang.NoSuchFieldError -> L22
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r0[r4] = r3     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                p426uj.C6313e.a.f77045a = r0
                uj.X$a[] r0 = uj.X.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                uj.X$a r4 = uj.X.a.CHECK_ONLY_LOWER     // Catch: java.lang.NoSuchFieldError -> L33
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r0[r4] = r1     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                uj.X$a r1 = uj.X.a.CHECK_SUBTYPE_AND_LOWER     // Catch: java.lang.NoSuchFieldError -> L3b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3b
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3b
            L3b:
                uj.X$a r1 = uj.X.a.SKIP_LOWER     // Catch: java.lang.NoSuchFieldError -> L43
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L43
                r0[r1] = r3     // Catch: java.lang.NoSuchFieldError -> L43
            L43:
                p426uj.C6313e.a.f77046b = r0
                return
        }
    }

    static {
            uj.e r0 = new uj.e
            r0.<init>()
            p426uj.C6313e.f77044a = r0
            return
    }

    public static final boolean a(vj.b r2, p484xj.g r3) {
            boolean r0 = r2.k(r3)
            r1 = 1
            if (r0 != 0) goto L29
            boolean r0 = r3 instanceof p484xj.c
            if (r0 != 0) goto Lc
            goto L27
        Lc:
            xj.c r3 = (p484xj.c) r3
            vj.m r3 = r2.i0(r3)
            uj.d0 r3 = r2.t(r3)
            uj.o0 r3 = r2.G(r3)
            if (r3 == 0) goto L27
            uj.H r3 = r2.U(r3)
            boolean r2 = r2.k(r3)
            if (r2 != r1) goto L27
            goto L29
        L27:
            r2 = 0
            return r2
        L29:
            return r1
    }

    public static final boolean b(vj.b r3, p426uj.X r4, p484xj.g r5, p484xj.g r6, boolean r7) {
            java.util.Collection r5 = r3.i(r5)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            boolean r0 = r5 instanceof java.util.Collection
            if (r0 == 0) goto L14
            r0 = r5
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L14
            goto L3e
        L14:
            java.util.Iterator r5 = r5.iterator()
        L18:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L3e
            java.lang.Object r0 = r5.next()
            xj.f r0 = (p484xj.f) r0
            uj.Y r1 = r3.p0(r0)
            uj.Y r2 = r3.z(r6)
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L3c
            if (r7 == 0) goto L18
            uj.e r1 = p426uj.C6313e.f77044a
            boolean r0 = i(r1, r4, r6, r0)
            if (r0 == 0) goto L18
        L3c:
            r3 = 1
            return r3
        L3e:
            r3 = 0
            return r3
    }

    public static java.util.List c(p426uj.X r6, p484xj.g r7, p484xj.k r8) {
            vj.b r0 = r6.f77023c
            r0.C(r7, r8)
            boolean r1 = r0.I(r8)
            bi.x r2 = p042bi.x.f36258a
            if (r1 != 0) goto L14
            boolean r1 = r0.M(r7)
            if (r1 == 0) goto L14
            goto L33
        L14:
            boolean r1 = r0.e(r8)
            if (r1 == 0) goto L34
            uj.Y r6 = r0.z(r7)
            boolean r6 = r0.Z(r6, r8)
            if (r6 == 0) goto L33
            xj.b r6 = p484xj.b.FOR_SUBTYPING
            uj.H r6 = r0.O(r7, r6)
            if (r6 != 0) goto L2d
            goto L2e
        L2d:
            r7 = r6
        L2e:
            java.util.List r6 = Bd.c.l(r7)
            return r6
        L33:
            return r2
        L34:
            Dj.d r1 = new Dj.d
            r1.<init>()
            r6.b()
            java.util.ArrayDeque<xj.g> r2 = r6.f77027g
            kotlin.jvm.internal.l.d(r2)
            Dj.e r3 = r6.f77028h
            kotlin.jvm.internal.l.d(r3)
            r2.push(r7)
        L49:
            boolean r7 = r2.isEmpty()
            if (r7 != 0) goto Lb1
            java.lang.Object r7 = r2.pop()
            xj.g r7 = (p484xj.g) r7
            kotlin.jvm.internal.l.d(r7)
            boolean r4 = r3.add(r7)
            if (r4 == 0) goto L49
            xj.b r4 = p484xj.b.FOR_SUBTYPING
            uj.H r4 = r0.O(r7, r4)
            if (r4 != 0) goto L67
            r4 = r7
        L67:
            uj.Y r5 = r0.z(r4)
            boolean r5 = r0.Z(r5, r8)
            if (r5 == 0) goto L77
            r1.add(r4)
            uj.X$b$c r4 = uj.X.b.c.f77030a
            goto L84
        L77:
            int r5 = r0.B(r4)
            if (r5 != 0) goto L80
            uj.X$b$b r4 = uj.X.b.C0841b.f77029a
            goto L84
        L80:
            vj.c r4 = r0.g(r4)
        L84:
            uj.X$b$c r5 = uj.X.b.c.f77030a
            boolean r5 = kotlin.jvm.internal.l.c(r4, r5)
            if (r5 != 0) goto L8d
            goto L8e
        L8d:
            r4 = 0
        L8e:
            if (r4 != 0) goto L91
            goto L49
        L91:
            uj.Y r7 = r0.z(r7)
            java.util.Collection r7 = r0.n(r7)
            java.util.Iterator r7 = r7.iterator()
        L9d:
            boolean r5 = r7.hasNext()
            if (r5 == 0) goto L49
            java.lang.Object r5 = r7.next()
            xj.f r5 = (p484xj.f) r5
            xj.g r5 = r4.a(r6, r5)
            r2.add(r5)
            goto L9d
        Lb1:
            r6.a()
            return r1
    }

    public static java.util.List d(p426uj.X r7, p484xj.g r8, p484xj.k r9) {
            java.util.List r8 = c(r7, r8, r9)
            int r9 = r8.size()
            r0 = 2
            if (r9 >= r0) goto Lc
            goto L52
        Lc:
            r9 = r8
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r9 = r9.iterator()
        L18:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto L4b
            java.lang.Object r1 = r9.next()
            r2 = r1
            xj.g r2 = (p484xj.g) r2
            vj.b r3 = r7.f77023c
            xj.i r2 = r3.J(r2)
            int r4 = r3.d(r2)
            r5 = 0
        L30:
            if (r5 >= r4) goto L47
            xj.j r6 = r3.q(r2, r5)
            uj.o0 r6 = r3.G(r6)
            if (r6 == 0) goto L41
            uj.t r6 = r3.n0(r6)
            goto L42
        L41:
            r6 = 0
        L42:
            if (r6 != 0) goto L18
            int r5 = r5 + 1
            goto L30
        L47:
            r0.add(r1)
            goto L18
        L4b:
            boolean r7 = r0.isEmpty()
            if (r7 != 0) goto L52
            return r0
        L52:
            return r8
    }

    public static boolean e(p426uj.X r7, p484xj.f r8, p484xj.f r9) {
            java.lang.String r0 = "a"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "b"
            kotlin.jvm.internal.l.g(r9, r0)
            if (r8 != r9) goto Ld
            goto L70
        Ld:
            uj.e r0 = p426uj.C6313e.f77044a
            vj.b r1 = r7.f77023c
            boolean r2 = g(r1, r8)
            if (r2 == 0) goto L64
            boolean r2 = g(r1, r9)
            if (r2 == 0) goto L64
            vj.g r2 = r7.f77025e
            uj.z r3 = r2.c(r8)
            xj.f r3 = r7.c(r3)
            uj.z r2 = r2.c(r9)
            xj.f r2 = r7.c(r2)
            uj.H r4 = r1.s(r3)
            uj.Y r5 = r1.p0(r3)
            uj.Y r6 = r1.p0(r2)
            boolean r5 = r1.Z(r5, r6)
            if (r5 != 0) goto L42
            goto L72
        L42:
            int r5 = r1.B(r4)
            if (r5 != 0) goto L64
            boolean r7 = r1.H(r3)
            if (r7 != 0) goto L70
            boolean r7 = r1.H(r2)
            if (r7 == 0) goto L55
            goto L70
        L55:
            boolean r7 = r1.g0(r4)
            uj.H r8 = r1.s(r2)
            boolean r8 = r1.g0(r8)
            if (r7 != r8) goto L72
            goto L70
        L64:
            boolean r1 = i(r0, r7, r8, r9)
            if (r1 == 0) goto L72
            boolean r7 = i(r0, r7, r9, r8)
            if (r7 == 0) goto L72
        L70:
            r7 = 1
            return r7
        L72:
            r7 = 0
            return r7
    }

    public static p484xj.l f(vj.b r6, p484xj.f r7, p484xj.g r8) {
            int r0 = r6.B(r7)
            r1 = 0
            r2 = r1
        L6:
            r3 = 0
            if (r2 >= r0) goto L5e
            xj.j r4 = r6.R(r7, r2)
            boolean r5 = r6.p(r4)
            if (r5 != 0) goto L14
            r3 = r4
        L14:
            if (r3 == 0) goto L5b
            uj.o0 r3 = r6.G(r3)
            if (r3 != 0) goto L1d
            goto L5b
        L1d:
            uj.H r4 = r6.s(r3)
            boolean r4 = r6.e0(r4)
            if (r4 == 0) goto L33
            uj.H r4 = r6.s(r8)
            boolean r4 = r6.e0(r4)
            if (r4 == 0) goto L33
            r4 = 1
            goto L34
        L33:
            r4 = r1
        L34:
            boolean r5 = r3.equals(r8)
            if (r5 != 0) goto L52
            if (r4 == 0) goto L4b
            uj.Y r4 = r6.p0(r3)
            uj.Y r5 = r6.p0(r8)
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 == 0) goto L4b
            goto L52
        L4b:
            xj.l r3 = f(r6, r3, r8)
            if (r3 == 0) goto L5b
            return r3
        L52:
            uj.Y r7 = r6.p0(r7)
            xj.l r6 = r6.d0(r7, r2)
            return r6
        L5b:
            int r2 = r2 + 1
            goto L6
        L5e:
            return r3
    }

    public static boolean g(vj.b r1, p484xj.f r2) {
            uj.Y r0 = r1.p0(r2)
            boolean r0 = r1.h(r0)
            if (r0 == 0) goto L24
            boolean r0 = r1.S(r2)
            if (r0 != 0) goto L24
            boolean r0 = r1.Q(r2)
            if (r0 != 0) goto L24
            boolean r0 = r1.r(r2)
            if (r0 != 0) goto L24
            boolean r1 = r1.a(r2)
            if (r1 != 0) goto L24
            r1 = 1
            return r1
        L24:
            r1 = 0
            return r1
    }

    public static boolean h(p426uj.X r12, p484xj.i r13, p484xj.g r14) {
            java.lang.String r0 = "capturedSubArguments"
            kotlin.jvm.internal.l.g(r13, r0)
            vj.b r0 = r12.f77023c
            uj.Y r1 = r0.z(r14)
            int r2 = r0.d(r13)
            int r3 = r0.h0(r1)
            r4 = 0
            if (r2 != r3) goto Lc9
            int r5 = r0.B(r14)
            if (r2 == r5) goto L1e
            goto Lc9
        L1e:
            r2 = r4
        L1f:
            r5 = 1
            if (r2 >= r3) goto Lc8
            xj.j r6 = r0.R(r14, r2)
            uj.o0 r7 = r0.G(r6)
            if (r7 != 0) goto L2e
            goto Lac
        L2e:
            xj.j r8 = r0.q(r13, r2)
            r0.D(r8)
            xj.q r9 = p484xj.q.INV
            uj.o0 r8 = r0.G(r8)
            kotlin.jvm.internal.l.d(r8)
            xj.l r10 = r0.d0(r1, r2)
            xj.q r10 = r0.l0(r10)
            xj.q r6 = r0.D(r6)
            java.lang.String r11 = "declared"
            kotlin.jvm.internal.l.g(r10, r11)
            java.lang.String r11 = "useSite"
            kotlin.jvm.internal.l.g(r6, r11)
            if (r10 != r9) goto L58
            r10 = r6
            goto L5f
        L58:
            if (r6 != r9) goto L5b
            goto L5f
        L5b:
            if (r10 != r6) goto L5e
            goto L5f
        L5e:
            r10 = 0
        L5f:
            if (r10 != 0) goto L64
            boolean r12 = r12.f77021a
            return r12
        L64:
            uj.e r6 = p426uj.C6313e.f77044a
            if (r10 != r9) goto L75
            boolean r9 = j(r0, r8, r7, r1)
            if (r9 != 0) goto Lac
            boolean r9 = j(r0, r7, r8, r1)
            if (r9 == 0) goto L75
            goto Lac
        L75:
            int r9 = r12.f77026f
            r11 = 100
            if (r9 > r11) goto Lb0
            int r9 = r9 + 1
            r12.f77026f = r9
            int[] r9 = p426uj.C6313e.a.f77045a
            int r10 = r10.ordinal()
            r9 = r9[r10]
            if (r9 == r5) goto L9f
            r5 = 2
            if (r9 == r5) goto L9a
            r5 = 3
            if (r9 != r5) goto L94
            boolean r5 = i(r6, r12, r7, r8)
            goto La3
        L94:
            ai.n r12 = new ai.n
            r12.<init>()
            throw r12
        L9a:
            boolean r5 = i(r6, r12, r8, r7)
            goto La3
        L9f:
            boolean r5 = e(r12, r8, r7)
        La3:
            int r6 = r12.f77026f
            int r6 = r6 + (-1)
            r12.f77026f = r6
            if (r5 != 0) goto Lac
            goto Lc9
        Lac:
            int r2 = r2 + 1
            goto L1f
        Lb0:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "Arguments depth is too high. Some related argument: "
            r13.<init>(r14)
            r13.append(r8)
            java.lang.String r13 = r13.toString()
            java.lang.String r13 = r13.toString()
            r12.<init>(r13)
            throw r12
        Lc8:
            return r5
        Lc9:
            return r4
    }

    public static boolean i(p426uj.C6313e r18, p426uj.X r19, p484xj.f r20, p484xj.f r21) {
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = 1
            r18.getClass()
            java.lang.String r4 = "subType"
            kotlin.jvm.internal.l.g(r1, r4)
            java.lang.String r4 = "superType"
            kotlin.jvm.internal.l.g(r2, r4)
            if (r1 != r2) goto L1a
        L16:
            r17 = r3
            goto L501
        L1a:
            r0.getClass()
            r4 = 0
            vj.g r5 = r0.f77025e
            uj.z r1 = r5.c(r1)
            xj.f r1 = r0.c(r1)
            uj.z r2 = r5.c(r2)
            xj.f r2 = r0.c(r2)
            vj.b r5 = r0.f77023c
            uj.H r6 = r5.s(r1)
            uj.H r7 = r5.U(r2)
            boolean r8 = r5.j0(r6)
            uj.e r9 = p426uj.C6313e.f77044a
            if (r8 != 0) goto L178
            boolean r8 = r5.j0(r7)
            if (r8 == 0) goto L4a
            goto L178
        L4a:
            boolean r8 = r5.P(r6)
            boolean r11 = r0.f77022b
            if (r8 == 0) goto L88
            boolean r8 = r5.P(r7)
            if (r8 == 0) goto L88
            uj.Y r8 = r5.z(r6)
            uj.Y r9 = r5.z(r7)
            if (r8 == r9) goto L63
            goto L7c
        L63:
            boolean r8 = r5.a0(r6)
            if (r8 != 0) goto L70
            boolean r8 = r5.a0(r7)
            if (r8 == 0) goto L70
            goto L7c
        L70:
            boolean r6 = r5.g0(r6)
            if (r6 == 0) goto L81
            boolean r6 = r5.g0(r7)
            if (r6 != 0) goto L81
        L7c:
            if (r11 == 0) goto L7f
            goto L81
        L7f:
            r6 = r4
            goto L82
        L81:
            r6 = r3
        L82:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            goto L1a8
        L88:
            boolean r8 = r5.c0(r6)
            if (r8 != 0) goto L173
            boolean r8 = r5.c0(r7)
            if (r8 == 0) goto L96
            goto L173
        L96:
            xj.c r8 = r5.f(r7)
            if (r8 == 0) goto La1
            uj.o0 r11 = r5.Y(r8)
            goto La2
        La1:
            r11 = 0
        La2:
            if (r8 == 0) goto Le8
            if (r11 == 0) goto Le8
            boolean r8 = r5.g0(r7)
            if (r8 == 0) goto Lb1
            xj.f r11 = r5.y(r11)
            goto Lbb
        Lb1:
            boolean r8 = r5.a0(r7)
            if (r8 == 0) goto Lbb
            uj.o0 r11 = r5.k0(r11)
        Lbb:
            uj.X$a r8 = uj.X.a.CHECK_SUBTYPE_AND_LOWER
            int[] r12 = p426uj.C6313e.a.f77046b
            int r8 = r8.ordinal()
            r8 = r12[r8]
            if (r8 == r3) goto Lde
            r12 = 2
            if (r8 == r12) goto Ld4
            r11 = 3
            if (r8 != r11) goto Lce
            goto Le8
        Lce:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        Ld4:
            boolean r8 = i(r9, r0, r6, r11)
            if (r8 == 0) goto Le8
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            goto L1a8
        Lde:
            boolean r6 = i(r9, r0, r6, r11)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            goto L1a8
        Le8:
            uj.Y r8 = r5.z(r7)
            boolean r11 = r5.N(r8)
            if (r11 == 0) goto L127
            r5.g0(r7)
            java.util.Collection r7 = r5.n(r8)
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            boolean r8 = r7 instanceof java.util.Collection
            if (r8 == 0) goto L10a
            r8 = r7
            java.util.Collection r8 = (java.util.Collection) r8
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L10a
        L108:
            r6 = r3
            goto L121
        L10a:
            java.util.Iterator r7 = r7.iterator()
        L10e:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L108
            java.lang.Object r8 = r7.next()
            xj.f r8 = (p484xj.f) r8
            boolean r8 = i(r9, r0, r6, r8)
            if (r8 != 0) goto L10e
            r6 = r4
        L121:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            goto L1a8
        L127:
            uj.Y r8 = r5.z(r6)
            boolean r9 = r6 instanceof p484xj.c
            if (r9 != 0) goto L15e
            boolean r9 = r5.N(r8)
            if (r9 == 0) goto L171
            java.util.Collection r8 = r5.n(r8)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            boolean r9 = r8 instanceof java.util.Collection
            if (r9 == 0) goto L149
            r9 = r8
            java.util.Collection r9 = (java.util.Collection) r9
            boolean r9 = r9.isEmpty()
            if (r9 == 0) goto L149
            goto L15e
        L149:
            java.util.Iterator r8 = r8.iterator()
        L14d:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L15e
            java.lang.Object r9 = r8.next()
            xj.f r9 = (p484xj.f) r9
            boolean r9 = r9 instanceof p484xj.c
            if (r9 != 0) goto L14d
            goto L171
        L15e:
            xj.l r6 = f(r5, r7, r6)
            if (r6 == 0) goto L171
            uj.Y r7 = r5.z(r7)
            boolean r6 = r5.m0(r6, r7)
            if (r6 == 0) goto L171
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            goto L1a8
        L171:
            r6 = 0
            goto L1a8
        L173:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r11)
            goto L1a8
        L178:
            boolean r8 = r0.f77021a
            if (r8 == 0) goto L17f
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            goto L1a8
        L17f:
            boolean r8 = r5.g0(r6)
            if (r8 == 0) goto L18e
            boolean r8 = r5.g0(r7)
            if (r8 != 0) goto L18e
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            goto L1a8
        L18e:
            uj.H r6 = r5.m(r6)
            uj.H r7 = r5.m(r7)
            java.lang.String r8 = "a"
            kotlin.jvm.internal.l.g(r6, r8)
            java.lang.String r8 = "b"
            kotlin.jvm.internal.l.g(r7, r8)
            boolean r6 = D1.v.m(r5, r6, r7)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
        L1a8:
            if (r6 == 0) goto L1af
            boolean r0 = r6.booleanValue()
            return r0
        L1af:
            uj.H r1 = r5.s(r1)
            uj.H r2 = r5.U(r2)
            boolean r6 = r5.g0(r2)
            if (r6 == 0) goto L1bf
            goto L278
        L1bf:
            boolean r6 = r5.a0(r1)
            if (r6 != 0) goto L278
            boolean r6 = r5.r(r1)
            if (r6 == 0) goto L1cd
            goto L278
        L1cd:
            boolean r6 = r1 instanceof p484xj.c
            if (r6 == 0) goto L1dc
            r6 = r1
            xj.c r6 = (p484xj.c) r6
            boolean r6 = r5.w(r6)
            if (r6 == 0) goto L1dc
            goto L278
        L1dc:
            uj.X$b$b r6 = uj.X.b.C0841b.f77029a
            boolean r6 = p426uj.C6311c.a(r0, r1, r6)
            if (r6 == 0) goto L1e6
            goto L278
        L1e6:
            boolean r6 = r5.a0(r2)
            if (r6 == 0) goto L1ed
            goto L1fc
        L1ed:
            uj.X$b$d r6 = uj.X.b.d.f77031a
            boolean r6 = p426uj.C6311c.a(r0, r2, r6)
            if (r6 == 0) goto L1f6
            goto L1fc
        L1f6:
            boolean r6 = r5.M(r1)
            if (r6 == 0) goto L1fd
        L1fc:
            return r4
        L1fd:
            uj.Y r6 = r5.z(r2)
            java.lang.String r7 = "end"
            kotlin.jvm.internal.l.g(r6, r7)
            boolean r7 = p426uj.C6311c.b(r0, r1, r6)
            if (r7 == 0) goto L20d
            goto L278
        L20d:
            r0.b()
            java.util.ArrayDeque<xj.g> r7 = r0.f77027g
            kotlin.jvm.internal.l.d(r7)
            Dj.e r8 = r0.f77028h
            kotlin.jvm.internal.l.d(r8)
            r7.push(r1)
        L21d:
            boolean r9 = r7.isEmpty()
            if (r9 != 0) goto L274
            java.lang.Object r9 = r7.pop()
            xj.g r9 = (p484xj.g) r9
            kotlin.jvm.internal.l.d(r9)
            boolean r11 = r8.add(r9)
            if (r11 == 0) goto L21d
            boolean r11 = r5.g0(r9)
            if (r11 == 0) goto L23b
            uj.X$b$c r11 = uj.X.b.c.f77030a
            goto L23d
        L23b:
            uj.X$b$b r11 = uj.X.b.C0841b.f77029a
        L23d:
            uj.X$b$c r12 = uj.X.b.c.f77030a
            boolean r12 = kotlin.jvm.internal.l.c(r11, r12)
            if (r12 != 0) goto L246
            goto L247
        L246:
            r11 = 0
        L247:
            if (r11 != 0) goto L24a
            goto L21d
        L24a:
            uj.Y r9 = r5.z(r9)
            java.util.Collection r9 = r5.n(r9)
            java.util.Iterator r9 = r9.iterator()
        L256:
            boolean r12 = r9.hasNext()
            if (r12 == 0) goto L21d
            java.lang.Object r12 = r9.next()
            xj.f r12 = (p484xj.f) r12
            xj.g r12 = r11.a(r0, r12)
            boolean r13 = p426uj.C6311c.b(r0, r12, r6)
            if (r13 == 0) goto L270
            r0.a()
            goto L278
        L270:
            r7.add(r12)
            goto L256
        L274:
            r0.a()
            return r4
        L278:
            boolean r6 = r5.k(r1)
            if (r6 != 0) goto L286
            boolean r6 = r5.k(r2)
            if (r6 != 0) goto L286
        L284:
            r6 = 0
            goto L2eb
        L286:
            boolean r6 = a(r5, r1)
            if (r6 == 0) goto L295
            boolean r6 = a(r5, r2)
            if (r6 == 0) goto L295
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            goto L2eb
        L295:
            boolean r6 = r5.k(r1)
            if (r6 == 0) goto L2a4
            boolean r6 = b(r5, r0, r1, r2, r4)
            if (r6 == 0) goto L284
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            goto L2eb
        L2a4:
            boolean r6 = r5.k(r2)
            if (r6 == 0) goto L284
            uj.Y r6 = r5.z(r1)
            boolean r7 = r6 instanceof p484xj.e
            if (r7 == 0) goto L2e3
            java.util.Collection r6 = r5.n(r6)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            boolean r7 = r6 instanceof java.util.Collection
            if (r7 == 0) goto L2c6
            r7 = r6
            java.util.Collection r7 = (java.util.Collection) r7
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L2c6
            goto L2e3
        L2c6:
            java.util.Iterator r6 = r6.iterator()
        L2ca:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L2e3
            java.lang.Object r7 = r6.next()
            xj.f r7 = (p484xj.f) r7
            uj.H r7 = r5.E(r7)
            if (r7 == 0) goto L2ca
            boolean r7 = r5.k(r7)
            if (r7 != r3) goto L2ca
            goto L2e9
        L2e3:
            boolean r6 = b(r5, r0, r2, r1, r3)
            if (r6 == 0) goto L284
        L2e9:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
        L2eb:
            if (r6 == 0) goto L2f2
            boolean r0 = r6.booleanValue()
            return r0
        L2f2:
            uj.Y r6 = r5.z(r2)
            uj.Y r7 = r5.z(r1)
            boolean r7 = r5.Z(r7, r6)
            if (r7 == 0) goto L308
            int r7 = r5.h0(r6)
            if (r7 != 0) goto L308
            goto L16
        L308:
            uj.Y r7 = r5.z(r2)
            boolean r7 = r5.F(r7)
            if (r7 == 0) goto L314
            goto L16
        L314:
            java.lang.String r7 = "superConstructor"
            kotlin.jvm.internal.l.g(r6, r7)
            boolean r7 = r5.M(r1)
            if (r7 == 0) goto L325
            java.util.List r7 = d(r0, r1, r6)
            goto L3c2
        L325:
            boolean r7 = r5.I(r6)
            if (r7 != 0) goto L337
            boolean r7 = r5.A(r6)
            if (r7 != 0) goto L337
            java.util.List r7 = c(r0, r1, r6)
            goto L3c2
        L337:
            Dj.d r7 = new Dj.d
            r7.<init>()
            r0.b()
            java.util.ArrayDeque<xj.g> r8 = r0.f77027g
            kotlin.jvm.internal.l.d(r8)
            Dj.e r9 = r0.f77028h
            kotlin.jvm.internal.l.d(r9)
            r8.push(r1)
        L34c:
            boolean r11 = r8.isEmpty()
            if (r11 != 0) goto L39c
            java.lang.Object r11 = r8.pop()
            xj.g r11 = (p484xj.g) r11
            kotlin.jvm.internal.l.d(r11)
            boolean r12 = r9.add(r11)
            if (r12 == 0) goto L34c
            boolean r12 = r5.M(r11)
            if (r12 == 0) goto L36d
            r7.add(r11)
            uj.X$b$c r12 = uj.X.b.c.f77030a
            goto L36f
        L36d:
            uj.X$b$b r12 = uj.X.b.C0841b.f77029a
        L36f:
            uj.X$b$c r13 = uj.X.b.c.f77030a
            boolean r13 = kotlin.jvm.internal.l.c(r12, r13)
            if (r13 != 0) goto L378
            goto L379
        L378:
            r12 = 0
        L379:
            if (r12 != 0) goto L37c
            goto L34c
        L37c:
            uj.Y r11 = r5.z(r11)
            java.util.Collection r11 = r5.n(r11)
            java.util.Iterator r11 = r11.iterator()
        L388:
            boolean r13 = r11.hasNext()
            if (r13 == 0) goto L34c
            java.lang.Object r13 = r11.next()
            xj.f r13 = (p484xj.f) r13
            xj.g r13 = r12.a(r0, r13)
            r8.add(r13)
            goto L388
        L39c:
            r0.a()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r7 = r7.iterator()
        L3a8:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L3c1
            java.lang.Object r9 = r7.next()
            xj.g r9 = (p484xj.g) r9
            kotlin.jvm.internal.l.d(r9)
            java.util.List r9 = d(r0, r9, r6)
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            p042bi.s.D(r9, r8)
            goto L3a8
        L3c1:
            r7 = r8
        L3c2:
            r7.size()
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r8 = new java.util.ArrayList
            r9 = 10
            int r11 = p042bi.p.A(r7, r9)
            r8.<init>(r11)
            java.util.Iterator r7 = r7.iterator()
        L3d6:
            boolean r11 = r7.hasNext()
            if (r11 == 0) goto L3f2
            java.lang.Object r11 = r7.next()
            xj.g r11 = (p484xj.g) r11
            xj.f r12 = r0.c(r11)
            uj.H r12 = r5.E(r12)
            if (r12 != 0) goto L3ed
            goto L3ee
        L3ed:
            r11 = r12
        L3ee:
            r8.add(r11)
            goto L3d6
        L3f2:
            int r7 = r8.size()
            if (r7 == 0) goto L4e4
            if (r7 == r3) goto L4d5
            xj.a r7 = new xj.a
            int r11 = r5.h0(r6)
            r7.<init>(r11)
            int r11 = r5.h0(r6)
            r12 = r4
            r13 = r12
        L409:
            if (r12 >= r11) goto L4a6
            if (r13 != 0) goto L41c
            xj.l r13 = r5.d0(r6, r12)
            xj.q r13 = r5.l0(r13)
            xj.q r14 = p484xj.q.OUT
            if (r13 == r14) goto L41a
            goto L41c
        L41a:
            r13 = r4
            goto L41d
        L41c:
            r13 = r3
        L41d:
            if (r13 != 0) goto L498
            java.util.ArrayList r14 = new java.util.ArrayList
            int r15 = p042bi.p.A(r8, r9)
            r14.<init>(r15)
            java.util.Iterator r15 = r8.iterator()
        L42c:
            boolean r16 = r15.hasNext()
            if (r16 == 0) goto L488
            java.lang.Object r16 = r15.next()
            r17 = r3
            r3 = r16
            xj.g r3 = (p484xj.g) r3
            r18 = r4
            xj.j r4 = r5.b0(r3, r12)
            if (r4 == 0) goto L460
            xj.q r9 = r5.D(r4)
            xj.q r10 = p484xj.q.INV
            if (r9 != r10) goto L44d
            goto L44e
        L44d:
            r4 = 0
        L44e:
            if (r4 == 0) goto L460
            uj.o0 r4 = r5.G(r4)
            if (r4 == 0) goto L460
            r14.add(r4)
            r9 = 10
            r4 = r18
            r3 = r17
            goto L42c
        L460:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Incorrect type: "
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r3 = ", subType: "
            r4.append(r3)
            r4.append(r1)
            java.lang.String r1 = ", superType: "
            r4.append(r1)
            r4.append(r2)
            java.lang.String r1 = r4.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L488:
            r17 = r3
            r18 = r4
            uj.o0 r3 = r5.v(r14)
            uj.f0 r3 = r5.o(r3)
            r7.add(r3)
            goto L49c
        L498:
            r17 = r3
            r18 = r4
        L49c:
            int r12 = r12 + 1
            r9 = 10
            r4 = r18
            r3 = r17
            goto L409
        L4a6:
            r17 = r3
            r18 = r4
            if (r13 != 0) goto L4b3
            boolean r1 = h(r0, r7, r2)
            if (r1 == 0) goto L4b3
            goto L501
        L4b3:
            java.util.Iterator r1 = r8.iterator()
            r4 = r18
        L4b9:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L4d2
            java.lang.Object r3 = r1.next()
            xj.g r3 = (p484xj.g) r3
            if (r4 == 0) goto L4c8
            goto L4b9
        L4c8:
            xj.i r3 = r5.J(r3)
            boolean r3 = h(r0, r3, r2)
            r4 = r3
            goto L4b9
        L4d2:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r4
        L4d5:
            java.lang.Object r1 = p042bi.v.a0(r8)
            xj.g r1 = (p484xj.g) r1
            xj.i r1 = r5.J(r1)
            boolean r0 = h(r0, r1, r2)
            return r0
        L4e4:
            r17 = r3
            r18 = r4
            uj.Y r2 = r5.z(r1)
            boolean r3 = r5.I(r2)
            if (r3 == 0) goto L4f7
            boolean r0 = r5.j(r2)
            return r0
        L4f7:
            uj.Y r2 = r5.z(r1)
            boolean r2 = r5.j(r2)
            if (r2 == 0) goto L502
        L501:
            return r17
        L502:
            r0.b()
            java.util.ArrayDeque<xj.g> r2 = r0.f77027g
            kotlin.jvm.internal.l.d(r2)
            Dj.e r3 = r0.f77028h
            kotlin.jvm.internal.l.d(r3)
            r2.push(r1)
        L512:
            boolean r1 = r2.isEmpty()
            if (r1 != 0) goto L56d
            java.lang.Object r1 = r2.pop()
            xj.g r1 = (p484xj.g) r1
            kotlin.jvm.internal.l.d(r1)
            boolean r4 = r3.add(r1)
            if (r4 == 0) goto L512
            boolean r4 = r5.M(r1)
            if (r4 == 0) goto L530
            uj.X$b$c r4 = uj.X.b.c.f77030a
            goto L532
        L530:
            uj.X$b$b r4 = uj.X.b.C0841b.f77029a
        L532:
            uj.X$b$c r6 = uj.X.b.c.f77030a
            boolean r6 = kotlin.jvm.internal.l.c(r4, r6)
            if (r6 != 0) goto L53b
            goto L53c
        L53b:
            r4 = 0
        L53c:
            if (r4 != 0) goto L53f
            goto L512
        L53f:
            uj.Y r1 = r5.z(r1)
            java.util.Collection r1 = r5.n(r1)
            java.util.Iterator r1 = r1.iterator()
        L54b:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L512
            java.lang.Object r6 = r1.next()
            xj.f r6 = (p484xj.f) r6
            xj.g r6 = r4.a(r0, r6)
            uj.Y r7 = r5.z(r6)
            boolean r7 = r5.j(r7)
            if (r7 == 0) goto L569
            r0.a()
            return r17
        L569:
            r2.add(r6)
            goto L54b
        L56d:
            r0.a()
            return r18
    }

    public static boolean j(vj.b r1, p484xj.f r2, p484xj.f r3, p484xj.k r4) {
            uj.H r2 = r1.E(r2)
            boolean r0 = r2 instanceof p484xj.c
            if (r0 == 0) goto L45
            xj.c r2 = (p484xj.c) r2
            boolean r0 = r1.f0(r2)
            if (r0 != 0) goto L45
            vj.m r0 = r1.i0(r2)
            uj.d0 r0 = r1.t(r0)
            boolean r0 = r1.p(r0)
            if (r0 != 0) goto L1f
            goto L45
        L1f:
            xj.b r2 = r1.V(r2)
            xj.b r0 = p484xj.b.FOR_SUBTYPING
            if (r2 == r0) goto L28
            goto L45
        L28:
            uj.Y r2 = r1.p0(r3)
            boolean r3 = r2 instanceof p484xj.p
            if (r3 == 0) goto L33
            xj.p r2 = (p484xj.p) r2
            goto L34
        L33:
            r2 = 0
        L34:
            if (r2 != 0) goto L37
            goto L45
        L37:
            Ei.g0 r2 = r1.W(r2)
            if (r2 == 0) goto L45
            boolean r1 = r1.m0(r2, r4)
            r2 = 1
            if (r1 != r2) goto L45
            return r2
        L45:
            r1 = 0
            return r1
    }
}
