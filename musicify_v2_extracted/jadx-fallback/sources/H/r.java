package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r<S> implements H.InterfaceC1183q<S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I.C0<S> f5854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public O0.c f5855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public O1.n f5856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.C0 f5857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F.K<S, p506z0.D1<O1.l>> f5858e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public I.C0.a.C0066a f5859f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p252m1.InterfaceC5475v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p506z0.C0 f5860a;

        public a(boolean r1) {
                r0 = this;
                r0.<init>()
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                z0.C0 r1 = C4.f.h(r1)
                r0.f5860a = r1
                return
        }

        @Override // p252m1.InterfaceC5475v0
        public final java.lang.Object q(O1.c r1, java.lang.Object r2) {
                r0 = this;
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00030\u0002¨\u0006\u0004"}, d2 = {"LH/r$b;", "S", "Lo1/Y;", "LH/r$c;", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b<S> extends p291o1.Y<H.r.c<S>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final I.C0<S>.a<O1.l, I.C1257p> f5861a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p506z0.InterfaceC7000t0 f5862b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final H.r<S> f5863c;

        public b(I.C0.a r1, p506z0.InterfaceC7000t0 r2, H.r r3) {
                r0 = this;
                r0.<init>()
                r0.f5861a = r1
                r0.f5862b = r2
                r0.f5863c = r3
                return
        }

        @Override // p291o1.Y
        public final O0.i.c a() {
                r3 = this;
                H.r$c r0 = new H.r$c
                r0.<init>()
                I.C0<S>$a<O1.l, I.p> r1 = r3.f5861a
                r0.f5864L = r1
                z0.t0 r1 = r3.f5862b
                r0.f5865M = r1
                H.r<S> r3 = r3.f5863c
                r0.f5866Q = r3
                long r1 = H.C1155c.f5744a
                r0.f5867T = r1
                return r0
        }

        @Override // p291o1.Y
        public final void c(O0.i.c r2) {
                r1 = this;
                H.r$c r2 = (H.r.c) r2
                I.C0<S>$a<O1.l, I.p> r0 = r1.f5861a
                r2.f5864L = r0
                z0.t0 r0 = r1.f5862b
                r2.f5865M = r0
                H.r<S> r1 = r1.f5863c
                r2.f5866Q = r1
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof H.r.b
                if (r0 == 0) goto L1c
                H.r$b r3 = (H.r.b) r3
                I.C0<S>$a<O1.l, I.p> r0 = r3.f5861a
                I.C0<S>$a<O1.l, I.p> r1 = r2.f5861a
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 == 0) goto L1c
                z0.t0 r3 = r3.f5862b
                z0.t0 r2 = r2.f5862b
                boolean r2 = kotlin.jvm.internal.l.c(r3, r2)
                if (r2 == 0) goto L1c
                r2 = 1
                return r2
            L1c:
                r2 = 0
                return r2
        }

        public final int hashCode() {
                r2 = this;
                H.r<S> r0 = r2.f5863c
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                I.C0<S>$a<O1.l, I.p> r1 = r2.f5861a
                if (r1 == 0) goto L11
                int r1 = r1.hashCode()
                goto L12
            L11:
                r1 = 0
            L12:
                int r0 = r0 + r1
                int r0 = r0 * 31
                z0.t0 r2 = r2.f5862b
                int r2 = r2.hashCode()
                int r2 = r2 + r0
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<S> extends H.U0 {

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public I.C0<S>.a<O1.l, I.C1257p> f5864L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public p506z0.InterfaceC7000t0 f5865M;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public H.r<S> f5866Q;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public long f5867T;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, kotlin.Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ H.r.c<S> f5868a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p252m1.y0 f5869b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ long f5870c;

            public a(H.r.c<S> r1, p252m1.y0 r2, long r3) {
                    r0 = this;
                    r0.f5868a = r1
                    r0.f5869b = r2
                    r0.f5870c = r3
                    r1 = 1
                    r0.<init>(r1)
                    return
            }

            @Override // p308oi.l
            public final kotlin.Unit invoke(m1.y0.a r9) {
                    r8 = this;
                    m1.y0$a r9 = (m1.y0.a) r9
                    H.r$c<S> r0 = r8.f5868a
                    H.r<S> r0 = r0.f5866Q
                    O0.c r1 = r0.f5855b
                    m1.y0 r0 = r8.f5869b
                    int r2 = r0.f65019a
                    int r3 = r0.f65020b
                    long r4 = (long) r2
                    r2 = 32
                    long r4 = r4 << r2
                    long r2 = (long) r3
                    r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
                    long r2 = r2 & r6
                    long r2 = r2 | r4
                    long r4 = r8.f5870c
                    O1.n r6 = O1.n.Ltr
                    long r1 = r1.a(r2, r4, r6)
                    m1.y0.a.j(r9, r0, r1)
                    kotlin.Unit r8 = kotlin.Unit.f62964a
                    return r8
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends kotlin.jvm.internal.n implements p308oi.l<I.C0.b<S>, I.E<O1.l>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ H.r.c<S> f5871a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ long f5872b;

            public b(H.r.c<S> r1, long r2) {
                    r0 = this;
                    r0.f5871a = r1
                    r0.f5872b = r2
                    r1 = 1
                    r0.<init>(r1)
                    return
            }

            @Override // p308oi.l
            public final I.E<O1.l> invoke(java.lang.Object r9) {
                    r8 = this;
                    I.C0$b r9 = (I.C0.b) r9
                    java.lang.Object r0 = r9.e()
                    H.r$c<S> r1 = r8.f5871a
                    H.r<S> r2 = r1.f5866Q
                    java.lang.Object r2 = r2.e()
                    boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
                    r2 = 0
                    if (r0 == 0) goto L26
                    long r4 = r1.f5867T
                    long r6 = H.C1155c.f5744a
                    boolean r0 = O1.l.b(r4, r6)
                    if (r0 == 0) goto L23
                    long r4 = r8.f5872b
                    goto L40
                L23:
                    long r4 = r1.f5867T
                    goto L40
                L26:
                    H.r<S> r8 = r1.f5866Q
                    F.K<S, z0.D1<O1.l>> r8 = r8.f5858e
                    java.lang.Object r0 = r9.e()
                    java.lang.Object r8 = r8.d(r0)
                    z0.D1 r8 = (p506z0.D1) r8
                    if (r8 == 0) goto L3f
                    java.lang.Object r8 = r8.getValue()
                    O1.l r8 = (O1.l) r8
                    long r4 = r8.f14406a
                    goto L40
                L3f:
                    r4 = r2
                L40:
                    H.r<S> r8 = r1.f5866Q
                    F.K<S, z0.D1<O1.l>> r8 = r8.f5858e
                    java.lang.Object r9 = r9.b()
                    java.lang.Object r8 = r8.d(r9)
                    z0.D1 r8 = (p506z0.D1) r8
                    if (r8 == 0) goto L58
                    java.lang.Object r8 = r8.getValue()
                    O1.l r8 = (O1.l) r8
                    long r2 = r8.f14406a
                L58:
                    z0.t0 r8 = r1.f5865M
                    java.lang.Object r8 = r8.getValue()
                    H.a1 r8 = (H.a1) r8
                    if (r8 == 0) goto L6a
                    I.E r8 = r8.b(r4, r2)
                    if (r8 != 0) goto L69
                    goto L6a
                L69:
                    return r8
                L6a:
                    r8 = 1137180672(0x43c80000, float:400.0)
                    r9 = 5
                    r0 = 0
                    r1 = 0
                    I.l0 r8 = I.C1251m.e(r0, r8, r1, r9)
                    return r8
            }
        }

        /* JADX INFO: renamed from: H.r$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0061c extends kotlin.jvm.internal.n implements p308oi.l<S, O1.l> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ H.r.c<S> f5873a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ long f5874b;

            public C0061c(H.r.c<S> r1, long r2) {
                    r0 = this;
                    r0.f5873a = r1
                    r0.f5874b = r2
                    r1 = 1
                    r0.<init>(r1)
                    return
            }

            @Override // p308oi.l
            public final O1.l invoke(java.lang.Object r6) {
                    r5 = this;
                    H.r$c<S> r0 = r5.f5873a
                    H.r<S> r1 = r0.f5866Q
                    java.lang.Object r1 = r1.e()
                    boolean r1 = kotlin.jvm.internal.l.c(r6, r1)
                    if (r1 == 0) goto L1e
                    long r1 = r0.f5867T
                    long r3 = H.C1155c.f5744a
                    boolean r6 = O1.l.b(r1, r3)
                    if (r6 == 0) goto L1b
                    long r5 = r5.f5874b
                    goto L35
                L1b:
                    long r5 = r0.f5867T
                    goto L35
                L1e:
                    H.r<S> r5 = r0.f5866Q
                    F.K<S, z0.D1<O1.l>> r5 = r5.f5858e
                    java.lang.Object r5 = r5.d(r6)
                    z0.D1 r5 = (p506z0.D1) r5
                    if (r5 == 0) goto L33
                    java.lang.Object r5 = r5.getValue()
                    O1.l r5 = (O1.l) r5
                    long r5 = r5.f14406a
                    goto L35
                L33:
                    r5 = 0
                L35:
                    O1.l r0 = new O1.l
                    r0.<init>(r5)
                    return r0
            }
        }

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // O0.i.c
        public final void l2() {
                r2 = this;
                long r0 = H.C1155c.f5744a
                r2.f5867T = r0
                return
        }

        @Override // p291o1.B
        public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r8, p252m1.Z r9, long r10) {
                r7 = this;
                m1.y0 r9 = r9.z(r10)
                boolean r10 = r8.k0()
                r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
                r11 = 32
                if (r10 == 0) goto L1c
                int r10 = r9.f65019a
                int r2 = r9.f65020b
                long r3 = (long) r10
                long r3 = r3 << r11
                long r5 = (long) r2
                long r5 = r5 & r0
                long r2 = r3 | r5
                goto L5a
            L1c:
                I.C0<S>$a<O1.l, I.p> r10 = r7.f5864L
                if (r10 != 0) goto L2d
                int r10 = r9.f65019a
                int r2 = r9.f65020b
                long r3 = (long) r10
                long r3 = r3 << r11
                long r5 = (long) r2
                long r5 = r5 & r0
                long r2 = r3 | r5
                r7.f5867T = r2
                goto L5a
            L2d:
                int r2 = r9.f65019a
                int r3 = r9.f65020b
                long r4 = (long) r2
                long r4 = r4 << r11
                long r2 = (long) r3
                long r2 = r2 & r0
                long r2 = r2 | r4
                H.r$c$b r4 = new H.r$c$b
                r4.<init>(r7, r2)
                H.r$c$c r5 = new H.r$c$c
                r5.<init>(r7, r2)
                I.C0$a$a r10 = r10.a(r4, r5)
                H.r<S> r2 = r7.f5866Q
                r2.f5859f = r10
                java.lang.Object r2 = r10.getValue()
                O1.l r2 = (O1.l) r2
                long r2 = r2.f14406a
                java.lang.Object r10 = r10.getValue()
                O1.l r10 = (O1.l) r10
                long r4 = r10.f14406a
                r7.f5867T = r4
            L5a:
                long r10 = r2 >> r11
                int r10 = (int) r10
                long r0 = r0 & r2
                int r11 = (int) r0
                H.r$c$a r0 = new H.r$c$a
                r0.<init>(r7, r9, r2)
                bi.y r7 = p042bi.y.f36259a
                m1.b0 r7 = r8.G0(r10, r11, r7, r0)
                return r7
        }
    }

    public r(I.C0<S> r1, O0.c r2, O1.n r3) {
            r0 = this;
            r0.<init>()
            r0.f5854a = r1
            r0.f5855b = r2
            r0.f5856c = r3
            O1.l r1 = new O1.l
            r2 = 0
            r1.<init>(r2)
            z0.C0 r1 = C4.f.h(r1)
            r0.f5857d = r1
            F.K r1 = F.W.b()
            r0.f5858e = r1
            return
    }

    public static final long g(H.r r6, long r7, long r9) {
            O0.c r0 = r6.f5855b
            O1.n r5 = O1.n.Ltr
            r1 = r7
            r3 = r9
            long r6 = r0.a(r1, r3, r5)
            return r6
    }

    public static final long h(H.r r2) {
            I.C0$a$a r0 = r2.f5859f
            if (r0 == 0) goto Ld
            java.lang.Object r2 = r0.getValue()
            O1.l r2 = (O1.l) r2
            long r0 = r2.f14406a
            return r0
        Ld:
            z0.C0 r2 = r2.f5857d
            java.lang.Object r2 = r2.getValue()
            O1.l r2 = (O1.l) r2
            long r0 = r2.f14406a
            return r0
    }

    @Override // H.InterfaceC1183q
    public final H.P0 a(int r8, I.C1250l0 r9, p308oi.l r10) {
            r7 = this;
            if (r8 != 0) goto L3
            goto L15
        L3:
            r0 = 4
            if (r8 != r0) goto Lc
            O1.n r1 = r7.f5856c
            O1.n r2 = O1.n.Ltr
            if (r1 == r2) goto L15
        Lc:
            r1 = 5
            if (r8 != r1) goto L37
            O1.n r2 = r7.f5856c
            O1.n r3 = O1.n.Rtl
            if (r2 != r3) goto L37
        L15:
            H.w r8 = new H.w
            r8.<init>(r7, r10)
            I.T0 r7 = H.C1182p0.f5846a
            H.I0 r7 = new H.I0
            r7.<init>(r8)
            H.P0 r8 = new H.P0
            H.f1 r0 = new H.f1
            H.c1 r2 = new H.c1
            r2.<init>(r7, r9)
            r4 = 0
            r5 = 0
            r1 = 0
            r3 = 0
            r6 = 125(0x7d, float:1.75E-43)
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r8.<init>(r0)
            return r8
        L37:
            r2 = 1
            if (r8 != r2) goto L3b
            goto L4b
        L3b:
            if (r8 != r0) goto L43
            O1.n r0 = r7.f5856c
            O1.n r2 = O1.n.Rtl
            if (r0 == r2) goto L4b
        L43:
            if (r8 != r1) goto L6e
            O1.n r0 = r7.f5856c
            O1.n r1 = O1.n.Ltr
            if (r0 != r1) goto L6e
        L4b:
            H.x r8 = new H.x
            r0 = 0
            r8.<init>(r7, r0, r10)
            I.T0 r7 = H.C1182p0.f5846a
            H.I0 r7 = new H.I0
            r7.<init>(r8)
            H.P0 r8 = new H.P0
            H.f1 r0 = new H.f1
            H.c1 r2 = new H.c1
            r2.<init>(r7, r9)
            r4 = 0
            r5 = 0
            r1 = 0
            r3 = 0
            r6 = 125(0x7d, float:1.75E-43)
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r8.<init>(r0)
            return r8
        L6e:
            r0 = 2
            if (r8 != r0) goto L93
            H.y r8 = new H.y
            r8.<init>(r7, r10)
            I.T0 r7 = H.C1182p0.f5846a
            H.K0 r7 = new H.K0
            r7.<init>(r8)
            H.P0 r8 = new H.P0
            H.f1 r0 = new H.f1
            H.c1 r2 = new H.c1
            r2.<init>(r7, r9)
            r4 = 0
            r5 = 0
            r1 = 0
            r3 = 0
            r6 = 125(0x7d, float:1.75E-43)
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r8.<init>(r0)
            return r8
        L93:
            r0 = 3
            if (r8 != r0) goto Lb8
            H.z r8 = new H.z
            r8.<init>(r7, r10)
            I.T0 r7 = H.C1182p0.f5846a
            H.K0 r7 = new H.K0
            r7.<init>(r8)
            H.P0 r8 = new H.P0
            H.f1 r0 = new H.f1
            H.c1 r2 = new H.c1
            r2.<init>(r7, r9)
            r4 = 0
            r5 = 0
            r1 = 0
            r3 = 0
            r6 = 125(0x7d, float:1.75E-43)
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r8.<init>(r0)
            return r8
        Lb8:
            H.P0 r7 = H.O0.f5679a
            return r7
    }

    @Override // I.C0.b
    public final S b() {
            r0 = this;
            I.C0<S> r0 = r0.f5854a
            I.C0$b r0 = r0.e()
            java.lang.Object r0 = r0.b()
            return r0
    }

    @Override // H.InterfaceC1183q
    public final H.N0 c(int r8, I.C1250l0 r9, p308oi.l r10) {
            r7 = this;
            if (r8 != 0) goto L3
            goto L15
        L3:
            r0 = 4
            if (r8 != r0) goto Lc
            O1.n r1 = r7.f5856c
            O1.n r2 = O1.n.Ltr
            if (r1 == r2) goto L15
        Lc:
            r1 = 5
            if (r8 != r1) goto L37
            O1.n r2 = r7.f5856c
            O1.n r3 = O1.n.Rtl
            if (r2 != r3) goto L37
        L15:
            H.s r8 = new H.s
            r8.<init>(r7, r10)
            I.T0 r7 = H.C1182p0.f5846a
            H.F0 r7 = new H.F0
            r7.<init>(r8)
            H.N0 r8 = new H.N0
            H.f1 r0 = new H.f1
            H.c1 r2 = new H.c1
            r2.<init>(r7, r9)
            r4 = 0
            r5 = 0
            r1 = 0
            r3 = 0
            r6 = 125(0x7d, float:1.75E-43)
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r8.<init>(r0)
            return r8
        L37:
            r2 = 1
            if (r8 != r2) goto L3b
            goto L4b
        L3b:
            if (r8 != r0) goto L43
            O1.n r0 = r7.f5856c
            O1.n r2 = O1.n.Rtl
            if (r0 == r2) goto L4b
        L43:
            if (r8 != r1) goto L6d
            O1.n r0 = r7.f5856c
            O1.n r1 = O1.n.Ltr
            if (r0 != r1) goto L6d
        L4b:
            H.t r8 = new H.t
            r8.<init>(r7, r10)
            I.T0 r7 = H.C1182p0.f5846a
            H.F0 r7 = new H.F0
            r7.<init>(r8)
            H.N0 r8 = new H.N0
            H.f1 r0 = new H.f1
            H.c1 r2 = new H.c1
            r2.<init>(r7, r9)
            r4 = 0
            r5 = 0
            r1 = 0
            r3 = 0
            r6 = 125(0x7d, float:1.75E-43)
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r8.<init>(r0)
            return r8
        L6d:
            r0 = 2
            if (r8 != r0) goto L92
            H.u r8 = new H.u
            r8.<init>(r7, r10)
            I.T0 r7 = H.C1182p0.f5846a
            H.H0 r7 = new H.H0
            r7.<init>(r8)
            H.N0 r8 = new H.N0
            H.f1 r0 = new H.f1
            H.c1 r2 = new H.c1
            r2.<init>(r7, r9)
            r4 = 0
            r5 = 0
            r1 = 0
            r3 = 0
            r6 = 125(0x7d, float:1.75E-43)
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r8.<init>(r0)
            return r8
        L92:
            r0 = 3
            if (r8 != r0) goto Lb7
            H.v r8 = new H.v
            r8.<init>(r7, r10)
            I.T0 r7 = H.C1182p0.f5846a
            H.H0 r7 = new H.H0
            r7.<init>(r8)
            H.N0 r8 = new H.N0
            H.f1 r0 = new H.f1
            H.c1 r2 = new H.c1
            r2.<init>(r7, r9)
            r4 = 0
            r5 = 0
            r1 = 0
            r3 = 0
            r6 = 125(0x7d, float:1.75E-43)
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r8.<init>(r0)
            return r8
        Lb7:
            H.N0 r7 = H.M0.f5674a
            return r7
    }

    @Override // I.C0.b
    public final S e() {
            r0 = this;
            I.C0<S> r0 = r0.f5854a
            I.C0$b r0 = r0.e()
            java.lang.Object r0 = r0.e()
            return r0
    }

    @Override // H.InterfaceC1183q
    public final H.C1154b0 f(H.C1154b0 r1, H.b1 r2) {
            r0 = this;
            r1.f5741d = r2
            return r1
    }
}
