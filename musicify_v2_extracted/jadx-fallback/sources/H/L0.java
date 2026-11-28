package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L0 extends H.U0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public I.C0<H.EnumC1176m0> f5639L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public I.C0<H.EnumC1176m0>.a<O1.l, I.C1257p> f5640M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public I.C0<H.EnumC1176m0>.a<O1.j, I.C1257p> f5641Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public I.C0<H.EnumC1176m0>.a<O1.j, I.C1257p> f5642T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public H.M0 f5643U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public H.O0 f5644V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public p308oi.a<java.lang.Boolean> f5645W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public H.T0 f5646X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f5647Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public O0.c f5648Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final H.L0.i f5649a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final H.L0.j f5650b0;

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5651a = null;

        static {
                H.m0[] r0 = H.EnumC1176m0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                H.m0 r1 = H.EnumC1176m0.Visible     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                H.m0 r1 = H.EnumC1176m0.PreEnter     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                H.m0 r1 = H.EnumC1176m0.PostExit     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                H.L0.a.f5651a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p252m1.y0 f5652a;

        public b(p252m1.y0 r1) {
                r0 = this;
                r0.f5652a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(m1.y0.a r2) {
                r1 = this;
                m1.y0$a r2 = (m1.y0.a) r2
                m1.y0 r1 = r1.f5652a
                r0 = 0
                m1.y0.a.i(r2, r1, r0, r0)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p252m1.y0 f5653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f5654b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f5655c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<V0.M, kotlin.Unit> f5656d;

        public c(p252m1.y0 r1, long r2, long r4, p308oi.l<? super V0.M, kotlin.Unit> r6) {
                r0 = this;
                r0.f5653a = r1
                r0.f5654b = r2
                r0.f5655c = r4
                r0.f5656d = r6
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(m1.y0.a r9) {
                r8 = this;
                r0 = r9
                m1.y0$a r0 = (m1.y0.a) r0
                long r1 = r8.f5654b
                r9 = 32
                long r3 = r1 >> r9
                int r3 = (int) r3
                long r4 = r8.f5655c
                long r6 = r4 >> r9
                int r9 = (int) r6
                int r3 = r3 + r9
                r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r1 = r1 & r6
                int r9 = (int) r1
                long r1 = r4 & r6
                int r1 = (int) r1
                int r9 = r9 + r1
                oi.l<V0.M, kotlin.Unit> r5 = r8.f5656d
                m1.y0 r1 = r8.f5653a
                r4 = 0
                r2 = r3
                r3 = r9
                r0.o(r1, r2, r3, r4, r5)
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p252m1.y0 f5657a;

        public d(p252m1.y0 r1) {
                r0 = this;
                r0.f5657a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(m1.y0.a r2) {
                r1 = this;
                m1.y0$a r2 = (m1.y0.a) r2
                m1.y0 r1 = r1.f5657a
                r0 = 0
                m1.y0.a.i(r2, r1, r0, r0)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.l<H.EnumC1176m0, O1.l> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ H.L0 f5658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f5659b;

        public e(H.L0 r1, long r2) {
                r0 = this;
                r0.f5658a = r1
                r0.f5659b = r2
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final O1.l invoke(H.EnumC1176m0 r5) {
                r4 = this;
                H.m0 r5 = (H.EnumC1176m0) r5
                H.L0 r0 = r4.f5658a
                r0.getClass()
                int[] r1 = H.L0.a.f5651a
                int r5 = r5.ordinal()
                r5 = r1[r5]
                r1 = 1
                long r2 = r4.f5659b
                if (r5 == r1) goto L57
                r4 = 2
                if (r5 == r4) goto L3c
                r4 = 3
                if (r5 != r4) goto L36
                H.O0 r4 = r0.f5644V
                H.f1 r4 = r4.a()
                H.X r4 = r4.f5794c
                if (r4 == 0) goto L57
                oi.l<O1.l, O1.l> r4 = r4.f5708b
                if (r4 == 0) goto L57
                O1.l r5 = new O1.l
                r5.<init>(r2)
                java.lang.Object r4 = r4.invoke(r5)
                O1.l r4 = (O1.l) r4
                long r2 = r4.f14406a
                goto L57
            L36:
                ai.n r4 = new ai.n
                r4.<init>()
                throw r4
            L3c:
                H.M0 r4 = r0.f5643U
                H.f1 r4 = r4.a()
                H.X r4 = r4.f5794c
                if (r4 == 0) goto L57
                oi.l<O1.l, O1.l> r4 = r4.f5708b
                if (r4 == 0) goto L57
                O1.l r5 = new O1.l
                r5.<init>(r2)
                java.lang.Object r4 = r4.invoke(r5)
                O1.l r4 = (O1.l) r4
                long r2 = r4.f14406a
            L57:
                O1.l r4 = new O1.l
                r4.<init>(r2)
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.l<I.C0.b<H.EnumC1176m0>, I.E<O1.j>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final H.L0.f f5660a = null;

        static {
                H.L0$f r0 = new H.L0$f
                r1 = 1
                r0.<init>(r1)
                H.L0.f.f5660a = r0
                return
        }

        @Override // p308oi.l
        public final I.E<O1.j> invoke(I.C0.b<H.EnumC1176m0> r1) {
                r0 = this;
                I.C0$b r1 = (I.C0.b) r1
                I.l0<O1.j> r0 = H.C1182p0.f5848c
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.l<H.EnumC1176m0, O1.j> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ H.L0 f5661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f5662b;

        public g(H.L0 r1, long r2) {
                r0 = this;
                r0.f5661a = r1
                r0.f5662b = r2
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final O1.j invoke(H.EnumC1176m0 r9) {
                r8 = this;
                H.m0 r9 = (H.EnumC1176m0) r9
                H.L0 r0 = r8.f5661a
                O0.c r1 = r0.f5648Z
                if (r1 != 0) goto L9
                goto L6a
            L9:
                O0.c r1 = r0.r2()
                if (r1 != 0) goto L10
                goto L6a
            L10:
                O0.c r1 = r0.f5648Z
                O0.c r2 = r0.r2()
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 == 0) goto L1d
                goto L6a
            L1d:
                int[] r1 = H.L0.a.f5651a
                int r9 = r9.ordinal()
                r9 = r1[r9]
                r1 = 1
                if (r9 == r1) goto L6a
                r1 = 2
                if (r9 == r1) goto L6a
                r1 = 3
                if (r9 != r1) goto L64
                H.O0 r9 = r0.f5644V
                H.f1 r9 = r9.a()
                H.X r9 = r9.f5794c
                if (r9 == 0) goto L6a
                O1.l r1 = new O1.l
                long r3 = r8.f5662b
                r1.<init>(r3)
                oi.l<O1.l, O1.l> r8 = r9.f5708b
                java.lang.Object r8 = r8.invoke(r1)
                O1.l r8 = (O1.l) r8
                long r5 = r8.f14406a
                O0.c r2 = r0.r2()
                kotlin.jvm.internal.l.d(r2)
                O1.n r7 = O1.n.Ltr
                long r8 = r2.a(r3, r5, r7)
                O0.c r2 = r0.f5648Z
                kotlin.jvm.internal.l.d(r2)
                long r0 = r2.a(r3, r5, r7)
                long r8 = O1.j.c(r8, r0)
                goto L6c
            L64:
                ai.n r8 = new ai.n
                r8.<init>()
                throw r8
            L6a:
                r8 = 0
            L6c:
                O1.j r0 = new O1.j
                r0.<init>(r8)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.l<H.EnumC1176m0, O1.j> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ H.L0 f5663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f5664b;

        public h(H.L0 r1, long r2) {
                r0 = this;
                r0.f5663a = r1
                r0.f5664b = r2
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final O1.j invoke(H.EnumC1176m0 r9) {
                r8 = this;
                H.m0 r9 = (H.EnumC1176m0) r9
                H.L0 r0 = r8.f5663a
                H.M0 r1 = r0.f5643U
                H.f1 r1 = r1.a()
                H.c1 r1 = r1.f5793b
                long r2 = r8.f5664b
                r4 = 0
                if (r1 == 0) goto L22
                kotlin.jvm.internal.n r8 = r1.f5779a
                O1.l r1 = new O1.l
                r1.<init>(r2)
                java.lang.Object r8 = r8.invoke(r1)
                O1.j r8 = (O1.j) r8
                long r6 = r8.f14400a
                goto L23
            L22:
                r6 = r4
            L23:
                H.O0 r8 = r0.f5644V
                H.f1 r8 = r8.a()
                H.c1 r8 = r8.f5793b
                if (r8 == 0) goto L3d
                kotlin.jvm.internal.n r8 = r8.f5779a
                O1.l r0 = new O1.l
                r0.<init>(r2)
                java.lang.Object r8 = r8.invoke(r0)
                O1.j r8 = (O1.j) r8
                long r0 = r8.f14400a
                goto L3e
            L3d:
                r0 = r4
            L3e:
                int[] r8 = H.L0.a.f5651a
                int r9 = r9.ordinal()
                r8 = r8[r9]
                r9 = 1
                if (r8 == r9) goto L58
                r9 = 2
                if (r8 == r9) goto L57
                r9 = 3
                if (r8 != r9) goto L51
                r4 = r0
                goto L58
            L51:
                ai.n r8 = new ai.n
                r8.<init>()
                throw r8
            L57:
                r4 = r6
            L58:
                O1.j r8 = new O1.j
                r8.<init>(r4)
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.l<I.C0.b<H.EnumC1176m0>, I.E<O1.l>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ H.L0 f5665a;

        public i(H.L0 r1) {
                r0 = this;
                r0.f5665a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final I.E<O1.l> invoke(I.C0.b<H.EnumC1176m0> r4) {
                r3 = this;
                I.C0$b r4 = (I.C0.b) r4
                H.m0 r0 = H.EnumC1176m0.PreEnter
                H.m0 r1 = H.EnumC1176m0.Visible
                boolean r0 = r4.d(r0, r1)
                r2 = 0
                H.L0 r3 = r3.f5665a
                if (r0 == 0) goto L1c
                H.M0 r3 = r3.f5643U
                H.f1 r3 = r3.a()
                H.X r3 = r3.f5794c
                if (r3 == 0) goto L33
                I.E<O1.l> r2 = r3.f5709c
                goto L33
            L1c:
                H.m0 r0 = H.EnumC1176m0.PostExit
                boolean r4 = r4.d(r1, r0)
                if (r4 == 0) goto L31
                H.O0 r3 = r3.f5644V
                H.f1 r3 = r3.a()
                H.X r3 = r3.f5794c
                if (r3 == 0) goto L33
                I.E<O1.l> r2 = r3.f5709c
                goto L33
            L31:
                I.l0<O1.l> r2 = H.C1182p0.f5849d
            L33:
                if (r2 != 0) goto L38
                I.l0<O1.l> r3 = H.C1182p0.f5849d
                return r3
            L38:
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.l<I.C0.b<H.EnumC1176m0>, I.E<O1.j>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ H.L0 f5666a;

        public j(H.L0 r1) {
                r0 = this;
                r0.f5666a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final I.E<O1.j> invoke(I.C0.b<H.EnumC1176m0> r3) {
                r2 = this;
                I.C0$b r3 = (I.C0.b) r3
                H.m0 r0 = H.EnumC1176m0.PreEnter
                H.m0 r1 = H.EnumC1176m0.Visible
                boolean r0 = r3.d(r0, r1)
                H.L0 r2 = r2.f5666a
                if (r0 == 0) goto L1e
                H.M0 r2 = r2.f5643U
                H.f1 r2 = r2.a()
                H.c1 r2 = r2.f5793b
                if (r2 == 0) goto L1b
                I.E<O1.j> r2 = r2.f5780b
                return r2
            L1b:
                I.l0<O1.j> r2 = H.C1182p0.f5848c
                return r2
            L1e:
                H.m0 r0 = H.EnumC1176m0.PostExit
                boolean r3 = r3.d(r1, r0)
                if (r3 == 0) goto L36
                H.O0 r2 = r2.f5644V
                H.f1 r2 = r2.a()
                H.c1 r2 = r2.f5793b
                if (r2 == 0) goto L33
                I.E<O1.j> r2 = r2.f5780b
                return r2
            L33:
                I.l0<O1.j> r2 = H.C1182p0.f5848c
                return r2
            L36:
                I.l0<O1.j> r2 = H.C1182p0.f5848c
                return r2
        }
    }

    public L0(I.C0<H.EnumC1176m0> r1, I.C0<H.EnumC1176m0>.a<O1.l, I.C1257p> r2, I.C0<H.EnumC1176m0>.a<O1.j, I.C1257p> r3, I.C0<H.EnumC1176m0>.a<O1.j, I.C1257p> r4, H.M0 r5, H.O0 r6, p308oi.a<java.lang.Boolean> r7, H.T0 r8) {
            r0 = this;
            r0.<init>()
            r0.f5639L = r1
            r0.f5640M = r2
            r0.f5641Q = r3
            r0.f5642T = r4
            r0.f5643U = r5
            r0.f5644V = r6
            r0.f5645W = r7
            r0.f5646X = r8
            long r1 = H.W.f5706a
            r0.f5647Y = r1
            r1 = 15
            r2 = 0
            O1.b.b(r2, r2, r1)
            H.L0$i r1 = new H.L0$i
            r1.<init>(r0)
            r0.f5649a0 = r1
            H.L0$j r1 = new H.L0$j
            r1.<init>(r0)
            r0.f5650b0 = r1
            return
    }

    @Override // O0.i.c
    public final void j2() {
            r2 = this;
            long r0 = H.W.f5706a
            r2.f5647Y = r0
            return
    }

    @Override // p291o1.B
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r24, p252m1.Z r25, long r26) {
            r23 = this;
            r0 = r23
            r1 = r24
            I.C0<H.m0> r2 = r0.f5639L
            I.b0 r2 = r2.f6558a
            z0.C0 r2 = r2.f6712b
            java.lang.Object r2 = r2.getValue()
            I.C0<H.m0> r3 = r0.f5639L
            z0.C0 r3 = r3.f6561d
            java.lang.Object r3 = r3.getValue()
            r4 = 0
            if (r2 != r3) goto L1c
            r0.f5648Z = r4
            goto L2a
        L1c:
            O0.c r2 = r0.f5648Z
            if (r2 != 0) goto L2a
            O0.c r2 = r0.r2()
            if (r2 != 0) goto L28
            O0.e r2 = O0.c.a.f14339a
        L28:
            r0.f5648Z = r2
        L2a:
            boolean r2 = r1.k0()
            bi.y r3 = p042bi.y.f36259a
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r7 = 32
            if (r2 == 0) goto L59
            m1.y0 r2 = r25.z(r26)
            int r4 = r2.f65019a
            int r8 = r2.f65020b
            long r9 = (long) r4
            long r9 = r9 << r7
            long r11 = (long) r8
            long r11 = r11 & r5
            long r8 = r9 | r11
            r0.f5647Y = r8
            long r10 = r8 >> r7
            int r0 = (int) r10
            long r4 = r8 & r5
            int r4 = (int) r4
            H.L0$b r5 = new H.L0$b
            r5.<init>(r2)
            m1.b0 r0 = r1.G0(r0, r4, r3, r5)
            return r0
        L59:
            oi.a<java.lang.Boolean> r2 = r0.f5645W
            java.lang.Object r2 = r2.invoke()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L102
            H.T0 r2 = r0.f5646X
            H.s0 r14 = r2.a()
            m1.y0 r9 = r25.z(r26)
            int r2 = r9.f65019a
            int r8 = r9.f65020b
            long r10 = (long) r2
            long r10 = r10 << r7
            long r12 = (long) r8
            long r12 = r12 & r5
            long r10 = r10 | r12
            long r12 = r0.f5647Y
            r15 = r5
            long r4 = H.W.f5706a
            boolean r4 = O1.l.b(r12, r4)
            if (r4 != 0) goto L88
            long r4 = r0.f5647Y
            goto L89
        L88:
            r4 = r10
        L89:
            I.C0<H.m0>$a<O1.l, I.p> r6 = r0.f5640M
            if (r6 == 0) goto L99
            H.L0$e r2 = new H.L0$e
            r2.<init>(r0, r4)
            H.L0$i r8 = r0.f5649a0
            I.C0$a$a r2 = r6.a(r8, r2)
            goto L9a
        L99:
            r2 = 0
        L9a:
            if (r2 == 0) goto La4
            java.lang.Object r2 = r2.getValue()
            O1.l r2 = (O1.l) r2
            long r10 = r2.f14406a
        La4:
            r12 = r26
            long r20 = O1.b.d(r12, r10)
            I.C0<H.m0>$a<O1.j, I.p> r2 = r0.f5641Q
            r10 = 0
            if (r2 == 0) goto Lc4
            H.L0$g r6 = new H.L0$g
            r6.<init>(r0, r4)
            H.L0$f r8 = H.L0.f.f5660a
            I.C0$a$a r2 = r2.a(r8, r6)
            java.lang.Object r2 = r2.getValue()
            O1.j r2 = (O1.j) r2
            long r12 = r2.f14400a
            goto Lc5
        Lc4:
            r12 = r10
        Lc5:
            I.C0<H.m0>$a<O1.j, I.p> r2 = r0.f5642T
            if (r2 == 0) goto Lde
            H.L0$h r6 = new H.L0$h
            r6.<init>(r0, r4)
            H.L0$j r8 = r0.f5650b0
            I.C0$a$a r2 = r2.a(r8, r6)
            java.lang.Object r2 = r2.getValue()
            O1.j r2 = (O1.j) r2
            r6 = r7
            long r7 = r2.f14400a
            goto Le0
        Lde:
            r6 = r7
            r7 = r10
        Le0:
            O0.c r0 = r0.f5648Z
            if (r0 == 0) goto Lee
            O1.n r22 = O1.n.Ltr
            r17 = r0
            r18 = r4
            long r10 = r17.a(r18, r20, r22)
        Lee:
            long r10 = O1.j.d(r10, r7)
            long r4 = r20 >> r6
            int r0 = (int) r4
            long r4 = r20 & r15
            int r2 = (int) r4
            H.L0$c r8 = new H.L0$c
            r8.<init>(r9, r10, r12, r14)
            m1.b0 r0 = r1.G0(r0, r2, r3, r8)
            return r0
        L102:
            r12 = r26
            m1.y0 r0 = r25.z(r26)
            int r2 = r0.f65019a
            int r4 = r0.f65020b
            H.L0$d r5 = new H.L0$d
            r5.<init>(r0)
            m1.b0 r0 = r1.G0(r2, r4, r3, r5)
            return r0
    }

    public final O0.c r2() {
            r3 = this;
            I.C0<H.m0> r0 = r3.f5639L
            I.C0$b r0 = r0.e()
            H.m0 r1 = H.EnumC1176m0.PreEnter
            H.m0 r2 = H.EnumC1176m0.Visible
            boolean r0 = r0.d(r1, r2)
            if (r0 == 0) goto L2d
            H.M0 r0 = r3.f5643U
            H.f1 r0 = r0.a()
            H.X r0 = r0.f5794c
            if (r0 == 0) goto L20
            O0.c r0 = r0.f5707a
            if (r0 != 0) goto L1f
            goto L20
        L1f:
            return r0
        L20:
            H.O0 r3 = r3.f5644V
            H.f1 r3 = r3.a()
            H.X r3 = r3.f5794c
            if (r3 == 0) goto L4a
            O0.c r3 = r3.f5707a
            return r3
        L2d:
            H.O0 r0 = r3.f5644V
            H.f1 r0 = r0.a()
            H.X r0 = r0.f5794c
            if (r0 == 0) goto L3d
            O0.c r0 = r0.f5707a
            if (r0 != 0) goto L3c
            goto L3d
        L3c:
            return r0
        L3d:
            H.M0 r3 = r3.f5643U
            H.f1 r3 = r3.a()
            H.X r3 = r3.f5794c
            if (r3 == 0) goto L4a
            O0.c r3 = r3.f5707a
            return r3
        L4a:
            r3 = 0
            return r3
    }
}
