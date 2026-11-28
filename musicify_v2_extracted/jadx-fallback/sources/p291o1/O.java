package p291o1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O extends p252m1.y0 implements p252m1.Z, p291o1.InterfaceC5553b, p291o1.Z {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public O1.a f66577H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public long f66578L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public p308oi.l<? super V0.M, kotlin.Unit> f66579M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Y0.e f66580Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public o1.O.a f66581T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final p291o1.K f66582U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final B0.c<p291o1.O> f66583V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f66584W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f66585X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final o1.O.c f66586Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f66587Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public java.lang.Object f66588a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f66589b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final o1.O.e f66590c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final o1.O.d f66591d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f66592e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p291o1.J f66593f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f66594g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f66595h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f66596j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public o1.E.f f66597k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f66598x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f66599y;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<o1.O.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ o1.O.a[] $VALUES = null;
        public static final o1.O.a IsNotPlaced = null;
        public static final o1.O.a IsPlacedInApproach = null;
        public static final o1.O.a IsPlacedInLookahead = null;

        static {
                o1.O$a r0 = new o1.O$a
                java.lang.String r1 = "IsPlacedInLookahead"
                r2 = 0
                r0.<init>(r1, r2)
                o1.O.a.IsPlacedInLookahead = r0
                o1.O$a r1 = new o1.O$a
                java.lang.String r2 = "IsPlacedInApproach"
                r3 = 1
                r1.<init>(r2, r3)
                o1.O.a.IsPlacedInApproach = r1
                o1.O$a r2 = new o1.O$a
                java.lang.String r3 = "IsNotPlaced"
                r4 = 2
                r2.<init>(r3, r4)
                o1.O.a.IsNotPlaced = r2
                o1.O$a[] r0 = new o1.O.a[]{r0, r1, r2}
                o1.O.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                o1.O.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static o1.O.a valueOf(java.lang.String r1) {
                java.lang.Class<o1.O$a> r0 = o1.O.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                o1.O$a r1 = (o1.O.a) r1
                return r1
        }

        public static o1.O.a[] values() {
                o1.O$a[] r0 = o1.O.a.$VALUES
                java.lang.Object r0 = r0.clone()
                o1.O$a[] r0 = (o1.O.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f66600a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f66601b = null;

        static {
                o1.E$d[] r0 = o1.E.d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                o1.E$d r2 = o1.E.d.LookaheadMeasuring     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                o1.E$d r3 = o1.E.d.Measuring     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                o1.E$d r3 = o1.E.d.LayingOut     // Catch: java.lang.NoSuchFieldError -> L22
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r4 = 3
                r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                o1.E$d r3 = o1.E.d.LookaheadLayingOut     // Catch: java.lang.NoSuchFieldError -> L2b
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r4 = 4
                r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                o1.O.b.f66600a = r0
                o1.E$f[] r0 = o1.E.f.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                o1.E$f r3 = o1.E.f.InMeasureBlock     // Catch: java.lang.NoSuchFieldError -> L3c
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3c
                r0[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L3c
            L3c:
                o1.E$f r1 = o1.E.f.InLayoutBlock     // Catch: java.lang.NoSuchFieldError -> L44
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L44
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L44
            L44:
                o1.O.b.f66601b = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p291o1.O f66602a;

        public c(p291o1.O r1) {
                r0 = this;
                r0.f66602a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r8 = this;
                o1.O r8 = r8.f66602a
                o1.J r0 = r8.f66593f
                r1 = 0
                r0.f66536h = r1
                o1.E r0 = r0.f66529a
                B0.c r0 = r0.K()
                T[] r2 = r0.f755a
                int r0 = r0.f757c
                r3 = r1
            L12:
                r4 = 2147483647(0x7fffffff, float:NaN)
                if (r3 >= r0) goto L35
                r5 = r2[r3]
                o1.E r5 = (p291o1.E) r5
                o1.J r5 = r5.f66496j0
                o1.O r5 = r5.f66544q
                kotlin.jvm.internal.l.d(r5)
                int r6 = r5.f66596j
                r5.f66595h = r6
                r5.f66596j = r4
                o1.E$f r4 = r5.f66597k
                o1.E$f r6 = o1.E.f.InLayoutBlock
                if (r4 != r6) goto L32
                o1.E$f r4 = o1.E.f.NotUsed
                r5.f66597k = r4
            L32:
                int r3 = r3 + 1
                goto L12
            L35:
                o1.P r0 = p291o1.P.f66606a
                r8.n(r0)
                o1.v r0 = r8.s()
                o1.v$a r0 = r0.f66810A0
                o1.J r2 = r8.f66593f
                if (r0 == 0) goto L6b
                boolean r0 = r0.l
                o1.E r3 = r2.f66529a
                java.util.List r3 = r3.A()
                int r5 = r3.size()
                r6 = r1
            L51:
                if (r6 >= r5) goto L6b
                r7 = r3
                B0.c$a r7 = (B0.c.a) r7
                java.lang.Object r7 = r7.get(r6)
                o1.E r7 = (p291o1.E) r7
                o1.b0 r7 = r7.f66494i0
                o1.d0 r7 = r7.f66678d
                o1.N r7 = r7.l1()
                if (r7 == 0) goto L68
                r7.l = r0
            L68:
                int r6 = r6 + 1
                goto L51
            L6b:
                o1.v r0 = r8.s()
                o1.v$a r0 = r0.f66810A0
                kotlin.jvm.internal.l.d(r0)
                m1.b0 r0 = r0.w0()
                r0.n()
                o1.v r0 = r8.s()
                o1.v$a r0 = r0.f66810A0
                if (r0 == 0) goto La8
                o1.E r0 = r2.f66529a
                java.util.List r0 = r0.A()
                int r3 = r0.size()
                r5 = r1
            L8e:
                if (r5 >= r3) goto La8
                r6 = r0
                B0.c$a r6 = (B0.c.a) r6
                java.lang.Object r6 = r6.get(r5)
                o1.E r6 = (p291o1.E) r6
                o1.b0 r6 = r6.f66494i0
                o1.d0 r6 = r6.f66678d
                o1.N r6 = r6.l1()
                if (r6 == 0) goto La5
                r6.l = r1
            La5:
                int r5 = r5 + 1
                goto L8e
            La8:
                o1.E r0 = r2.f66529a
                B0.c r0 = r0.K()
                T[] r2 = r0.f755a
                int r0 = r0.f757c
            Lb2:
                if (r1 >= r0) goto Lce
                r3 = r2[r1]
                o1.E r3 = (p291o1.E) r3
                o1.J r3 = r3.f66496j0
                o1.O r3 = r3.f66544q
                kotlin.jvm.internal.l.d(r3)
                int r5 = r3.f66595h
                int r6 = r3.f66596j
                if (r5 == r6) goto Lcb
                if (r6 != r4) goto Lcb
                r5 = 1
                r3.e0(r5)
            Lcb:
                int r1 = r1 + 1
                goto Lb2
            Lce:
                o1.Q r0 = p291o1.Q.f66607a
                r8.n(r0)
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p291o1.O f66603a;

        public d(p291o1.O r1) {
                r0 = this;
                r0.f66603a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r5 = this;
                o1.O r5 = r5.f66603a
                o1.J r0 = r5.f66593f
                o1.E r0 = r0.f66529a
                boolean r0 = com.google.android.gms.internal.measurement.C4625j2.e(r0)
                o1.J r1 = r5.f66593f
                r2 = 0
                if (r0 != 0) goto L24
                boolean r0 = r1.f66531c
                if (r0 != 0) goto L24
                o1.d0 r0 = r1.a()
                o1.d0 r0 = r0.f66712V
                if (r0 == 0) goto L2e
                o1.N r0 = r0.l1()
                if (r0 == 0) goto L2e
                m1.X r2 = r0.f66554x
                goto L2e
            L24:
                o1.d0 r0 = r1.a()
                o1.d0 r0 = r0.f66712V
                if (r0 == 0) goto L2e
                m1.X r2 = r0.f66554x
            L2e:
                if (r2 != 0) goto L3a
                o1.E r0 = r1.f66529a
                o1.q0 r0 = p291o1.I.a(r0)
                m1.y0$a r2 = r0.getPlacementScope()
            L3a:
                o1.d0 r0 = r1.a()
                o1.N r0 = r0.l1()
                kotlin.jvm.internal.l.d(r0)
                long r3 = r5.f66578L
                m1.y0.a.j(r2, r0, r3)
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p291o1.O f66604a;

        public e(p291o1.O r1) {
                r0 = this;
                r0.f66604a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r3 = this;
                o1.O r3 = r3.f66604a
                o1.J r0 = r3.f66593f
                o1.d0 r0 = r0.a()
                o1.N r0 = r0.l1()
                kotlin.jvm.internal.l.d(r0)
                long r1 = r3.f66589b0
                r0.z(r1)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.l<p291o1.InterfaceC5553b, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o1.O.f f66605a = null;

        static {
                o1.O$f r0 = new o1.O$f
                r1 = 1
                r0.<init>(r1)
                o1.O.f.f66605a = r0
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(p291o1.InterfaceC5553b r1) {
                r0 = this;
                o1.b r1 = (p291o1.InterfaceC5553b) r1
                o1.a r0 = r1.j()
                r1 = 0
                r0.f66665c = r1
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public O(p291o1.J r4) {
            r3 = this;
            r3.<init>()
            r3.f66593f = r4
            r0 = 2147483647(0x7fffffff, float:NaN)
            r3.f66595h = r0
            r3.f66596j = r0
            o1.E$f r0 = o1.E.f.NotUsed
            r3.f66597k = r0
            r0 = 0
            r3.f66578L = r0
            o1.O$a r0 = o1.O.a.IsNotPlaced
            r3.f66581T = r0
            o1.K r0 = new o1.K
            r0.<init>(r3)
            r3.f66582U = r0
            B0.c r0 = new B0.c
            r1 = 16
            o1.O[] r1 = new p291o1.O[r1]
            r2 = 0
            r0.<init>(r2, r1)
            r3.f66583V = r0
            r0 = 1
            r3.f66584W = r0
            o1.O$c r1 = new o1.O$c
            r1.<init>(r3)
            r3.f66586Y = r1
            r3.f66587Z = r0
            o1.T r4 = r4.f66543p
            java.lang.Object r4 = r4.f66626U
            r3.f66588a0 = r4
            r4 = 15
            long r0 = O1.b.b(r2, r2, r4)
            r3.f66589b0 = r0
            o1.O$e r4 = new o1.O$e
            r4.<init>(r3)
            r3.f66590c0 = r4
            o1.O$d r4 = new o1.O$d
            r4.<init>(r3)
            r3.f66591d0 = r4
            return
    }

    public final boolean A0(long r13) {
            r12 = this;
            o1.J r0 = r12.f66593f
            o1.E r1 = r0.f66529a
            o1.E r2 = r0.f66529a
            boolean r3 = r1.f66507t0     // Catch: java.lang.Throwable -> L10
            if (r3 == 0) goto L13
            java.lang.String r3 = "measure is called on a deactivated node"
            p234l1.a.a(r3)     // Catch: java.lang.Throwable -> L10
            goto L13
        L10:
            r12 = move-exception
            goto La7
        L13:
            o1.E r3 = r2.H()     // Catch: java.lang.Throwable -> L10
            boolean r4 = r2.f66493h0     // Catch: java.lang.Throwable -> L10
            r5 = 1
            r6 = 0
            if (r4 != 0) goto L26
            if (r3 == 0) goto L24
            boolean r3 = r3.f66493h0     // Catch: java.lang.Throwable -> L10
            if (r3 == 0) goto L24
            goto L26
        L24:
            r3 = r6
            goto L27
        L26:
            r3 = r5
        L27:
            r2.f66493h0 = r3     // Catch: java.lang.Throwable -> L10
            o1.J r3 = r2.f66496j0     // Catch: java.lang.Throwable -> L10
            boolean r3 = r3.f66533e     // Catch: java.lang.Throwable -> L10
            if (r3 != 0) goto L49
            O1.a r3 = r12.f66577H     // Catch: java.lang.Throwable -> L10
            if (r3 != 0) goto L35
            r3 = r6
            goto L3b
        L35:
            long r3 = r3.f14391a     // Catch: java.lang.Throwable -> L10
            boolean r3 = O1.a.b(r3, r13)     // Catch: java.lang.Throwable -> L10
        L3b:
            if (r3 != 0) goto L3e
            goto L49
        L3e:
            androidx.compose.ui.platform.a r12 = r2.f66468L     // Catch: java.lang.Throwable -> L10
            if (r12 == 0) goto L45
            r12.o(r2, r5)     // Catch: java.lang.Throwable -> L10
        L45:
            r2.i0()     // Catch: java.lang.Throwable -> L10
            return r6
        L49:
            O1.a r2 = new O1.a     // Catch: java.lang.Throwable -> L10
            r2.<init>(r13)     // Catch: java.lang.Throwable -> L10
            r12.f66577H = r2     // Catch: java.lang.Throwable -> L10
            r12.Z(r13)     // Catch: java.lang.Throwable -> L10
            o1.K r2 = r12.f66582U     // Catch: java.lang.Throwable -> L10
            r2.f66668f = r6     // Catch: java.lang.Throwable -> L10
            o1.O$f r2 = o1.O.f.f66605a     // Catch: java.lang.Throwable -> L10
            r12.n(r2)     // Catch: java.lang.Throwable -> L10
            boolean r2 = r12.f66599y     // Catch: java.lang.Throwable -> L10
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r7 = 32
            if (r2 == 0) goto L6a
            long r8 = r12.f65021c     // Catch: java.lang.Throwable -> L10
            goto L71
        L6a:
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            long r8 = (long) r2     // Catch: java.lang.Throwable -> L10
            long r10 = r8 << r7
            long r8 = r8 & r3
            long r8 = r8 | r10
        L71:
            r12.f66599y = r5     // Catch: java.lang.Throwable -> L10
            o1.d0 r2 = r0.a()     // Catch: java.lang.Throwable -> L10
            o1.N r2 = r2.l1()     // Catch: java.lang.Throwable -> L10
            if (r2 == 0) goto L7f
            r10 = r5
            goto L80
        L7f:
            r10 = r6
        L80:
            if (r10 != 0) goto L87
            java.lang.String r10 = "Lookahead result from lookaheadRemeasure cannot be null"
            p234l1.a.b(r10)     // Catch: java.lang.Throwable -> L10
        L87:
            r0.c(r13)     // Catch: java.lang.Throwable -> L10
            int r13 = r2.f65019a     // Catch: java.lang.Throwable -> L10
            int r14 = r2.f65020b     // Catch: java.lang.Throwable -> L10
            long r10 = (long) r13     // Catch: java.lang.Throwable -> L10
            long r10 = r10 << r7
            long r13 = (long) r14     // Catch: java.lang.Throwable -> L10
            long r13 = r13 & r3
            long r13 = r13 | r10
            r12.Y(r13)     // Catch: java.lang.Throwable -> L10
            long r12 = r8 >> r7
            int r12 = (int) r12     // Catch: java.lang.Throwable -> L10
            int r13 = r2.f65019a     // Catch: java.lang.Throwable -> L10
            if (r12 != r13) goto La6
            long r12 = r8 & r3
            int r12 = (int) r12     // Catch: java.lang.Throwable -> L10
            int r13 = r2.f65020b     // Catch: java.lang.Throwable -> L10
            if (r12 == r13) goto La5
            goto La6
        La5:
            return r6
        La6:
            return r5
        La7:
            r1.j0(r12)
            r12 = 0
            throw r12
    }

    @Override // p291o1.InterfaceC5553b
    public final void O() {
            r2 = this;
            o1.J r2 = r2.f66593f
            o1.E r2 = r2.f66529a
            r0 = 7
            r1 = 0
            p291o1.E.e0(r2, r1, r0)
            return
    }

    @Override // p252m1.y0
    public final int Q() {
            r0 = this;
            o1.J r0 = r0.f66593f
            o1.d0 r0 = r0.a()
            o1.N r0 = r0.l1()
            kotlin.jvm.internal.l.d(r0)
            int r0 = r0.Q()
            return r0
    }

    @Override // p252m1.y0
    public final int T() {
            r0 = this;
            o1.J r0 = r0.f66593f
            o1.d0 r0 = r0.a()
            o1.N r0 = r0.l1()
            kotlin.jvm.internal.l.d(r0)
            int r0 = r0.T()
            return r0
    }

    @Override // p252m1.y0
    public final void W(long r1, float r3, Y0.e r4) {
            r0 = this;
            r3 = 0
            r0.w0(r1, r4, r3)
            return
    }

    @Override // p252m1.y0
    public final void X(long r1, float r3, p308oi.l<? super V0.M, kotlin.Unit> r4) {
            r0 = this;
            r3 = 0
            r0.w0(r1, r3, r4)
            return
    }

    public final boolean c0() {
            r1 = this;
            o1.J r1 = r1.f66593f
            o1.E r0 = r1.f66529a
            boolean r0 = com.google.android.gms.internal.measurement.C4625j2.e(r0)
            if (r0 != 0) goto L11
            boolean r1 = r1.f66531c
            if (r1 == 0) goto Lf
            goto L11
        Lf:
            r1 = 0
            return r1
        L11:
            r1 = 1
            return r1
    }

    @Override // p252m1.InterfaceC5442e0, p252m1.InterfaceC5472u
    public final java.lang.Object d() {
            r0 = this;
            java.lang.Object r0 = r0.f66588a0
            return r0
    }

    public final void e0(boolean r4) {
            r3 = this;
            if (r4 == 0) goto L8
            boolean r0 = r3.c0()
            if (r0 != 0) goto L36
        L8:
            if (r4 != 0) goto L11
            boolean r4 = r3.c0()
            if (r4 != 0) goto L11
            goto L36
        L11:
            o1.O$a r4 = o1.O.a.IsNotPlaced
            r3.f66581T = r4
            o1.J r3 = r3.f66593f
            o1.E r3 = r3.f66529a
            B0.c r3 = r3.K()
            T[] r4 = r3.f755a
            int r3 = r3.f757c
            r0 = 0
        L22:
            if (r0 >= r3) goto L36
            r1 = r4[r0]
            o1.E r1 = (p291o1.E) r1
            o1.J r1 = r1.f66496j0
            o1.O r1 = r1.f66544q
            kotlin.jvm.internal.l.d(r1)
            r2 = 1
            r1.e0(r2)
            int r0 = r0 + 1
            goto L22
        L36:
            return
    }

    @Override // p252m1.InterfaceC5472u
    public final int f(int r1) {
            r0 = this;
            r0.p0()
            o1.J r0 = r0.f66593f
            o1.d0 r0 = r0.a()
            o1.N r0 = r0.l1()
            kotlin.jvm.internal.l.d(r0)
            int r0 = r0.f(r1)
            return r0
    }

    @Override // p291o1.InterfaceC5553b
    public final p291o1.InterfaceC5553b g() {
            r0 = this;
            o1.J r0 = r0.f66593f
            o1.E r0 = r0.f66529a
            o1.E r0 = r0.H()
            if (r0 == 0) goto L11
            o1.J r0 = r0.f66496j0
            if (r0 == 0) goto L11
            o1.O r0 = r0.f66544q
            return r0
        L11:
            r0 = 0
            return r0
    }

    @Override // p252m1.InterfaceC5442e0
    public final int h(p252m1.AbstractC5433a r7) {
            r6 = this;
            o1.J r0 = r6.f66593f
            o1.E r1 = r0.f66529a
            o1.E r1 = r1.H()
            r2 = 0
            if (r1 == 0) goto L10
            o1.J r1 = r1.f66496j0
            o1.E$d r1 = r1.f66532d
            goto L11
        L10:
            r1 = r2
        L11:
            o1.E$d r3 = o1.E.d.LookaheadMeasuring
            o1.K r4 = r6.f66582U
            r5 = 1
            if (r1 != r3) goto L1b
            r4.f66665c = r5
            goto L2d
        L1b:
            o1.E r1 = r0.f66529a
            o1.E r1 = r1.H()
            if (r1 == 0) goto L27
            o1.J r1 = r1.f66496j0
            o1.E$d r2 = r1.f66532d
        L27:
            o1.E$d r1 = o1.E.d.LookaheadLayingOut
            if (r2 != r1) goto L2d
            r4.f66666d = r5
        L2d:
            r6.l = r5
            o1.d0 r0 = r0.a()
            o1.N r0 = r0.l1()
            kotlin.jvm.internal.l.d(r0)
            int r7 = r0.h(r7)
            r0 = 0
            r6.l = r0
            return r7
    }

    @Override // p291o1.InterfaceC5553b
    public final p291o1.AbstractC5551a j() {
            r0 = this;
            o1.K r0 = r0.f66582U
            return r0
    }

    @Override // p291o1.Z
    public final void k(boolean r3) {
            r2 = this;
            o1.J r2 = r2.f66593f
            o1.d0 r0 = r2.a()
            o1.N r0 = r0.l1()
            if (r0 == 0) goto L13
            boolean r0 = r0.f66552j
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L14
        L13:
            r0 = 0
        L14:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r3)
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L2a
            o1.d0 r2 = r2.a()
            o1.N r2 = r2.l1()
            if (r2 == 0) goto L2a
            r2.f66552j = r3
        L2a:
            return
    }

    @Override // p291o1.InterfaceC5553b
    public final void l() {
            r12 = this;
            r0 = 1
            r12.f66585X = r0
            o1.K r1 = r12.f66582U
            r1.i()
            o1.J r2 = r12.f66593f
            boolean r3 = r2.f66534f
            r4 = 0
            o1.E r5 = r2.f66529a
            if (r3 == 0) goto L4f
            B0.c r3 = r5.K()
            T[] r6 = r3.f755a
            int r3 = r3.f757c
            r7 = r4
        L1a:
            if (r7 >= r3) goto L4f
            r8 = r6[r7]
            o1.E r8 = (p291o1.E) r8
            o1.J r9 = r8.f66496j0
            boolean r9 = r9.f66533e
            if (r9 == 0) goto L4c
            o1.E$f r9 = r8.F()
            o1.E$f r10 = o1.E.f.InMeasureBlock
            if (r9 != r10) goto L4c
            o1.J r8 = r8.f66496j0
            o1.O r9 = r8.f66544q
            kotlin.jvm.internal.l.d(r9)
            o1.O r8 = r8.f66544q
            if (r8 == 0) goto L3c
            O1.a r8 = r8.f66577H
            goto L3d
        L3c:
            r8 = 0
        L3d:
            kotlin.jvm.internal.l.d(r8)
            long r10 = r8.f14391a
            boolean r8 = r9.A0(r10)
            if (r8 == 0) goto L4c
            r8 = 7
            p291o1.E.e0(r5, r4, r8)
        L4c:
            int r7 = r7 + 1
            goto L1a
        L4f:
            o1.v r3 = r12.s()
            o1.v$a r3 = r3.f66810A0
            kotlin.jvm.internal.l.d(r3)
            boolean r6 = r2.f66535g
            if (r6 != 0) goto L68
            boolean r6 = r12.l
            if (r6 != 0) goto L93
            boolean r6 = r3.l
            if (r6 != 0) goto L93
            boolean r6 = r2.f66534f
            if (r6 == 0) goto L93
        L68:
            r2.f66534f = r4
            o1.E$d r6 = r2.f66532d
            o1.E$d r7 = o1.E.d.LookaheadLayingOut
            r2.f66532d = r7
            r2.i(r4)
            o1.q0 r7 = p291o1.I.a(r5)
            o1.A0 r7 = r7.getSnapshotObserver()
            o1.w0 r8 = r7.f66451h
            M0.t r7 = r7.f66444a
            o1.O$c r9 = r12.f66586Y
            r7.c(r5, r8, r9)
            r2.f66532d = r6
            boolean r5 = r2.f66540m
            if (r5 == 0) goto L91
            boolean r3 = r3.l
            if (r3 == 0) goto L91
            r12.requestLayout()
        L91:
            r2.f66535g = r4
        L93:
            boolean r2 = r1.f66666d
            if (r2 == 0) goto L99
            r1.f66667e = r0
        L99:
            boolean r0 = r1.f66664b
            if (r0 == 0) goto La6
            boolean r0 = r1.f()
            if (r0 == 0) goto La6
            r1.h()
        La6:
            r12.f66585X = r4
            return
    }

    public final void l0() {
            r6 = this;
            o1.O$a r0 = r6.f66581T
            o1.J r1 = r6.f66593f
            boolean r2 = r1.f66531c
            if (r2 == 0) goto Ld
            o1.O$a r2 = o1.O.a.IsPlacedInApproach
            r6.f66581T = r2
            goto L11
        Ld:
            o1.O$a r2 = o1.O.a.IsPlacedInLookahead
            r6.f66581T = r2
        L11:
            o1.O$a r6 = o1.O.a.IsPlacedInLookahead
            o1.E r2 = r1.f66529a
            if (r0 == r6) goto L20
            boolean r6 = r1.f66533e
            if (r6 == 0) goto L20
            r6 = 6
            r0 = 1
            p291o1.E.e0(r2, r0, r6)
        L20:
            B0.c r6 = r2.K()
            T[] r0 = r6.f755a
            int r6 = r6.f757c
            r1 = 0
        L29:
            if (r1 >= r6) goto L4d
            r2 = r0[r1]
            o1.E r2 = (p291o1.E) r2
            o1.J r3 = r2.f66496j0
            o1.O r3 = r3.f66544q
            if (r3 == 0) goto L45
            int r4 = r3.f66596j
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r5) goto L42
            r3.l0()
            p291o1.E.h0(r2)
        L42:
            int r1 = r1 + 1
            goto L29
        L45:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope."
            r6.<init>(r0)
            throw r6
        L4d:
            return
    }

    @Override // p291o1.InterfaceC5553b
    public final void n(p308oi.l<? super p291o1.InterfaceC5553b, kotlin.Unit> r4) {
            r3 = this;
            o1.J r3 = r3.f66593f
            o1.E r3 = r3.f66529a
            B0.c r3 = r3.K()
            T[] r0 = r3.f755a
            int r3 = r3.f757c
            r1 = 0
        Ld:
            if (r1 >= r3) goto L20
            r2 = r0[r1]
            o1.E r2 = (p291o1.E) r2
            o1.J r2 = r2.f66496j0
            o1.O r2 = r2.f66544q
            kotlin.jvm.internal.l.d(r2)
            r4.invoke(r2)
            int r1 = r1 + 1
            goto Ld
        L20:
            return
    }

    public final void n0() {
            r6 = this;
            o1.J r6 = r6.f66593f
            int r0 = r6.f66542o
            if (r0 <= 0) goto L33
            o1.E r6 = r6.f66529a
            B0.c r6 = r6.K()
            T[] r0 = r6.f755a
            int r6 = r6.f757c
            r1 = 0
            r2 = r1
        L12:
            if (r2 >= r6) goto L33
            r3 = r0[r2]
            o1.E r3 = (p291o1.E) r3
            o1.J r4 = r3.f66496j0
            boolean r5 = r4.f66540m
            if (r5 != 0) goto L22
            boolean r5 = r4.f66541n
            if (r5 == 0) goto L29
        L22:
            boolean r5 = r4.f66534f
            if (r5 != 0) goto L29
            r3.d0(r1)
        L29:
            o1.O r3 = r4.f66544q
            if (r3 == 0) goto L30
            r3.n0()
        L30:
            int r2 = r2 + 1
            goto L12
        L33:
            return
    }

    @Override // p252m1.InterfaceC5472u
    public final int o(int r1) {
            r0 = this;
            r0.p0()
            o1.J r0 = r0.f66593f
            o1.d0 r0 = r0.a()
            o1.N r0 = r0.l1()
            kotlin.jvm.internal.l.d(r0)
            int r0 = r0.o(r1)
            return r0
    }

    public final void p0() {
            r3 = this;
            o1.J r3 = r3.f66593f
            o1.E r0 = r3.f66529a
            r1 = 7
            r2 = 0
            p291o1.E.e0(r0, r2, r1)
            o1.E r3 = r3.f66529a
            o1.E r0 = r3.H()
            if (r0 == 0) goto L33
            o1.E$f r1 = r3.f66489f0
            o1.E$f r2 = o1.E.f.NotUsed
            if (r1 != r2) goto L33
            o1.J r1 = r0.f66496j0
            o1.E$d r1 = r1.f66532d
            int[] r2 = o1.O.b.f66600a
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 2
            if (r1 == r2) goto L2f
            r2 = 3
            if (r1 == r2) goto L2c
            o1.E$f r0 = r0.f66489f0
            goto L31
        L2c:
            o1.E$f r0 = o1.E.f.InLayoutBlock
            goto L31
        L2f:
            o1.E$f r0 = o1.E.f.InMeasureBlock
        L31:
            r3.f66489f0 = r0
        L33:
            return
    }

    @Override // p291o1.InterfaceC5553b
    public final void requestLayout() {
            r1 = this;
            o1.J r1 = r1.f66593f
            o1.E r1 = r1.f66529a
            o1.E$c r0 = p291o1.E.f66463u0
            r0 = 0
            r1.d0(r0)
            return
    }

    @Override // p291o1.InterfaceC5553b
    public final p291o1.C5586v s() {
            r0 = this;
            o1.J r0 = r0.f66593f
            o1.E r0 = r0.f66529a
            o1.b0 r0 = r0.f66494i0
            o1.v r0 = r0.f66677c
            return r0
    }

    public final void u0() {
            r6 = this;
            r0 = 1
            r6.f66592e0 = r0
            o1.J r1 = r6.f66593f
            o1.E r2 = r1.f66529a
            o1.E r2 = r2.H()
            o1.O$a r3 = r6.f66581T
            o1.O$a r4 = o1.O.a.IsPlacedInLookahead
            r5 = 0
            if (r3 == r4) goto L16
            boolean r4 = r1.f66531c
            if (r4 == 0) goto L1e
        L16:
            o1.O$a r4 = o1.O.a.IsPlacedInApproach
            if (r3 == r4) goto L2a
            boolean r1 = r1.f66531c
            if (r1 == 0) goto L2a
        L1e:
            r6.l0()
            boolean r1 = r6.f66594g
            if (r1 == 0) goto L2a
            if (r2 == 0) goto L2a
            r2.d0(r5)
        L2a:
            if (r2 == 0) goto L51
            boolean r1 = r6.f66594g
            if (r1 != 0) goto L53
            o1.J r1 = r2.f66496j0
            o1.E$d r2 = r1.f66532d
            o1.E$d r3 = o1.E.d.LayingOut
            if (r2 == r3) goto L3c
            o1.E$d r3 = o1.E.d.LookaheadLayingOut
            if (r2 != r3) goto L53
        L3c:
            int r2 = r6.f66596j
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r2 != r3) goto L44
            goto L49
        L44:
            java.lang.String r2 = "Place was called on a node which was placed already"
            p234l1.a.b(r2)
        L49:
            int r2 = r1.f66536h
            r6.f66596j = r2
            int r2 = r2 + r0
            r1.f66536h = r2
            goto L53
        L51:
            r6.f66596j = r5
        L53:
            r6.l()
            return
    }

    @Override // p252m1.InterfaceC5472u
    public final int v(int r1) {
            r0 = this;
            r0.p0()
            o1.J r0 = r0.f66593f
            o1.d0 r0 = r0.a()
            o1.N r0 = r0.l1()
            kotlin.jvm.internal.l.d(r0)
            int r0 = r0.v(r1)
            return r0
    }

    @Override // p291o1.InterfaceC5553b
    public final int w() {
            r0 = this;
            int r0 = r0.f66596j
            return r0
    }

    public final void w0(long r10, Y0.e r12, p308oi.l r13) {
            r9 = this;
            o1.J r0 = r9.f66593f
            o1.E r1 = r0.f66529a
            o1.E r2 = r0.f66529a
            r3 = 0
            o1.E r4 = r1.H()     // Catch: java.lang.Throwable -> L24
            if (r4 == 0) goto L12
            o1.J r4 = r4.f66496j0     // Catch: java.lang.Throwable -> L24
            o1.E$d r4 = r4.f66532d     // Catch: java.lang.Throwable -> L24
            goto L13
        L12:
            r4 = r3
        L13:
            o1.E$d r5 = o1.E.d.LookaheadLayingOut     // Catch: java.lang.Throwable -> L24
            r6 = 0
            if (r4 != r5) goto L1a
            r0.f66531c = r6     // Catch: java.lang.Throwable -> L24
        L1a:
            boolean r4 = r2.f66507t0     // Catch: java.lang.Throwable -> L24
            if (r4 == 0) goto L26
            java.lang.String r4 = "place is called on a deactivated node"
            p234l1.a.a(r4)     // Catch: java.lang.Throwable -> L24
            goto L26
        L24:
            r9 = move-exception
            goto L8d
        L26:
            r0.f66532d = r5     // Catch: java.lang.Throwable -> L24
            r4 = 1
            r9.f66598x = r4     // Catch: java.lang.Throwable -> L24
            r9.f66592e0 = r6     // Catch: java.lang.Throwable -> L24
            long r7 = r9.f66578L     // Catch: java.lang.Throwable -> L24
            boolean r5 = O1.j.b(r10, r7)     // Catch: java.lang.Throwable -> L24
            if (r5 != 0) goto L42
            boolean r5 = r0.f66541n     // Catch: java.lang.Throwable -> L24
            if (r5 != 0) goto L3d
            boolean r5 = r0.f66540m     // Catch: java.lang.Throwable -> L24
            if (r5 == 0) goto L3f
        L3d:
            r0.f66534f = r4     // Catch: java.lang.Throwable -> L24
        L3f:
            r9.n0()     // Catch: java.lang.Throwable -> L24
        L42:
            o1.q0 r5 = p291o1.I.a(r2)     // Catch: java.lang.Throwable -> L24
            r9.f66578L = r10     // Catch: java.lang.Throwable -> L24
            boolean r7 = r0.f66534f     // Catch: java.lang.Throwable -> L24
            if (r7 != 0) goto L6e
            o1.O$a r7 = r9.f66581T     // Catch: java.lang.Throwable -> L24
            o1.O$a r8 = o1.O.a.IsNotPlaced     // Catch: java.lang.Throwable -> L24
            if (r7 == r8) goto L53
            goto L54
        L53:
            r4 = r6
        L54:
            if (r4 == 0) goto L6e
            o1.d0 r2 = r0.a()     // Catch: java.lang.Throwable -> L24
            o1.N r2 = r2.l1()     // Catch: java.lang.Throwable -> L24
            kotlin.jvm.internal.l.d(r2)     // Catch: java.lang.Throwable -> L24
            long r4 = r2.f65023e     // Catch: java.lang.Throwable -> L24
            long r10 = O1.j.d(r10, r4)     // Catch: java.lang.Throwable -> L24
            r2.X0(r10)     // Catch: java.lang.Throwable -> L24
            r9.u0()     // Catch: java.lang.Throwable -> L24
            goto L82
        L6e:
            r0.h(r6)     // Catch: java.lang.Throwable -> L24
            o1.K r10 = r9.f66582U     // Catch: java.lang.Throwable -> L24
            r10.f66669g = r6     // Catch: java.lang.Throwable -> L24
            o1.A0 r10 = r5.getSnapshotObserver()     // Catch: java.lang.Throwable -> L24
            o1.O$d r11 = r9.f66591d0     // Catch: java.lang.Throwable -> L24
            o1.v0 r4 = r10.f66450g     // Catch: java.lang.Throwable -> L24
            M0.t r10 = r10.f66444a     // Catch: java.lang.Throwable -> L24
            r10.c(r2, r4, r11)     // Catch: java.lang.Throwable -> L24
        L82:
            r9.f66579M = r13     // Catch: java.lang.Throwable -> L24
            r9.f66580Q = r12     // Catch: java.lang.Throwable -> L24
            o1.E$d r9 = o1.E.d.Idle     // Catch: java.lang.Throwable -> L24
            r0.f66532d = r9     // Catch: java.lang.Throwable -> L24
            kotlin.Unit r9 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L24
            return
        L8d:
            r1.j0(r9)
            throw r3
    }

    @Override // p252m1.InterfaceC5472u
    public final int x(int r1) {
            r0 = this;
            r0.p0()
            o1.J r0 = r0.f66593f
            o1.d0 r0 = r0.a()
            o1.N r0 = r0.l1()
            kotlin.jvm.internal.l.d(r0)
            int r0 = r0.x(r1)
            return r0
    }

    @Override // p252m1.Z
    public final p252m1.y0 z(long r6) {
            r5 = this;
            o1.J r0 = r5.f66593f
            o1.E r1 = r0.f66529a
            o1.E r1 = r1.H()
            r2 = 0
            if (r1 == 0) goto L10
            o1.J r1 = r1.f66496j0
            o1.E$d r1 = r1.f66532d
            goto L11
        L10:
            r1 = r2
        L11:
            o1.E$d r3 = o1.E.d.LookaheadMeasuring
            if (r1 == r3) goto L25
            o1.E r1 = r0.f66529a
            o1.E r1 = r1.H()
            if (r1 == 0) goto L21
            o1.J r1 = r1.f66496j0
            o1.E$d r2 = r1.f66532d
        L21:
            o1.E$d r1 = o1.E.d.LookaheadLayingOut
            if (r2 != r1) goto L28
        L25:
            r1 = 0
            r0.f66530b = r1
        L28:
            o1.E r1 = r0.f66529a
            o1.E r2 = r1.H()
            if (r2 == 0) goto L77
            o1.E$f r3 = r5.f66597k
            o1.E$f r4 = o1.E.f.NotUsed
            if (r3 == r4) goto L40
            boolean r1 = r1.f66493h0
            if (r1 == 0) goto L3b
            goto L40
        L3b:
            java.lang.String r1 = "measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()"
            p234l1.a.b(r1)
        L40:
            o1.J r1 = r2.f66496j0
            o1.E$d r2 = r1.f66532d
            int[] r3 = o1.O.b.f66600a
            int r2 = r2.ordinal()
            r2 = r3[r2]
            r3 = 1
            if (r2 == r3) goto L72
            r3 = 2
            if (r2 == r3) goto L72
            r3 = 3
            if (r2 == r3) goto L6f
            r3 = 4
            if (r2 != r3) goto L59
            goto L6f
        L59:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Measurable could be only measured from the parent's measure or layout block. Parents state is "
            r6.<init>(r7)
            o1.E$d r7 = r1.f66532d
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L6f:
            o1.E$f r1 = o1.E.f.InLayoutBlock
            goto L74
        L72:
            o1.E$f r1 = o1.E.f.InMeasureBlock
        L74:
            r5.f66597k = r1
            goto L7b
        L77:
            o1.E$f r1 = o1.E.f.NotUsed
            r5.f66597k = r1
        L7b:
            o1.E r0 = r0.f66529a
            o1.E$f r1 = r0.f66489f0
            o1.E$f r2 = o1.E.f.NotUsed
            if (r1 != r2) goto L86
            r0.o()
        L86:
            r5.A0(r6)
            return r5
    }
}
