package p291o1;

/* JADX INFO: renamed from: o1.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5558d0 extends p291o1.L implements p252m1.Z, p252m1.A, p291o1.r0 {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final p291o1.AbstractC5558d0.d f66701s0 = null;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final p291o1.AbstractC5558d0.c f66702t0 = null;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final V0.c0 f66703u0 = null;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final p291o1.C5590z f66704v0 = null;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final float[] f66705w0 = null;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final p291o1.AbstractC5558d0.a f66706x0 = null;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final p291o1.AbstractC5558d0.b f66707y0 = null;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final p291o1.E f66708M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f66709Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f66710T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public p291o1.AbstractC5558d0 f66711U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public p291o1.AbstractC5558d0 f66712V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f66713W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f66714X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public p308oi.l<? super V0.M, kotlin.Unit> f66715Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public O1.c f66716Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public O1.n f66717a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f66718b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public p252m1.InterfaceC5436b0 f66719c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public F.G<p252m1.AbstractC5433a> f66720d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f66721e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f66722f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public U0.b f66723g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public p291o1.C5590z f66724h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public V0.f0 f66725i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f66726j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f66727k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public Y0.e f66728l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public V0.InterfaceC2557x f66729m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public p291o1.C5560e0 f66730n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final p291o1.AbstractC5558d0.f f66731o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f66732p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public p291o1.p0 f66733q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public Y0.e f66734r0;

    /* JADX INFO: renamed from: o1.d0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p291o1.AbstractC5558d0.e {
        @Override // p291o1.AbstractC5558d0.e
        public final int a() {
                r0 = this;
                r0 = 16
                return r0
        }

        @Override // p291o1.AbstractC5558d0.e
        public final boolean b(O0.i.c r8) {
                r7 = this;
                r7 = 0
                r0 = r7
            L2:
                r1 = 0
                if (r8 == 0) goto L4b
                boolean r2 = r8 instanceof p291o1.D0
                if (r2 == 0) goto Lf
                o1.D0 r8 = (p291o1.D0) r8
                r8.X()
                goto L46
            Lf:
                int r2 = r8.f14369c
                r3 = 16
                r2 = r2 & r3
                if (r2 == 0) goto L46
                boolean r2 = r8 instanceof p291o1.AbstractC5575m
                if (r2 == 0) goto L46
                r2 = r8
                o1.m r2 = (p291o1.AbstractC5575m) r2
                O0.i$c r2 = r2.f66782M
                r4 = r1
            L20:
                r5 = 1
                if (r2 == 0) goto L43
                int r6 = r2.f14369c
                r6 = r6 & r3
                if (r6 == 0) goto L40
                int r4 = r4 + 1
                if (r4 != r5) goto L2e
                r8 = r2
                goto L40
            L2e:
                if (r0 != 0) goto L37
                B0.c r0 = new B0.c
                O0.i$c[] r5 = new O0.i.c[r3]
                r0.<init>(r1, r5)
            L37:
                if (r8 == 0) goto L3d
                r0.e(r8)
                r8 = r7
            L3d:
                r0.e(r2)
            L40:
                O0.i$c r2 = r2.f14372f
                goto L20
            L43:
                if (r4 != r5) goto L46
                goto L2
            L46:
                O0.i$c r8 = p291o1.C5571k.b(r0)
                goto L2
            L4b:
                return r1
        }

        @Override // p291o1.AbstractC5558d0.e
        public final void c(p291o1.E r1, long r2, p291o1.C5585u r4, int r5, boolean r6) {
                r0 = this;
                r1.L(r2, r4, r5, r6)
                return
        }

        @Override // p291o1.AbstractC5558d0.e
        public final boolean d(p291o1.E r1) {
                r0 = this;
                r0 = 1
                return r0
        }
    }

    /* JADX INFO: renamed from: o1.d0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p291o1.AbstractC5558d0.e {
        @Override // p291o1.AbstractC5558d0.e
        public final int a() {
                r0 = this;
                r0 = 8
                return r0
        }

        @Override // p291o1.AbstractC5558d0.e
        public final boolean b(O0.i.c r1) {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // p291o1.AbstractC5558d0.e
        public final void c(p291o1.E r8, long r9, p291o1.C5585u r11, int r12, boolean r13) {
                r7 = this;
                o1.b0 r7 = r8.f66494i0
                o1.d0 r8 = r7.f66678d
                o1.d0$d r12 = p291o1.AbstractC5558d0.f66701s0
                long r2 = r8.j1(r9)
                o1.d0 r0 = r7.f66678d
                o1.d0$b r1 = p291o1.AbstractC5558d0.f66707y0
                r5 = 1
                r4 = r11
                r6 = r13
                r0.x1(r1, r2, r4, r5, r6)
                return
        }

        @Override // p291o1.AbstractC5558d0.e
        public final boolean d(p291o1.E r2) {
                r1 = this;
                w1.q r1 = r2.u()
                r2 = 0
                r0 = 1
                if (r1 == 0) goto Ld
                boolean r1 = r1.f80181d
                if (r1 != r0) goto Ld
                r2 = r0
            Ld:
                r1 = r2 ^ 1
                return r1
        }
    }

    /* JADX INFO: renamed from: o1.d0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.l<p291o1.AbstractC5558d0, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p291o1.AbstractC5558d0.c f66735a = null;

        static {
                o1.d0$c r0 = new o1.d0$c
                r1 = 1
                r0.<init>(r1)
                p291o1.AbstractC5558d0.c.f66735a = r0
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(p291o1.AbstractC5558d0 r1) {
                r0 = this;
                o1.d0 r1 = (p291o1.AbstractC5558d0) r1
                o1.p0 r0 = r1.f66733q0
                if (r0 == 0) goto L9
                r0.invalidate()
            L9:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: o1.d0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.l<p291o1.AbstractC5558d0, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p291o1.AbstractC5558d0.d f66736a = null;

        static {
                o1.d0$d r0 = new o1.d0$d
                r1 = 1
                r0.<init>(r1)
                p291o1.AbstractC5558d0.d.f66736a = r0
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(p291o1.AbstractC5558d0 r2) {
                r1 = this;
                o1.d0 r2 = (p291o1.AbstractC5558d0) r2
                o1.E r1 = r2.f66708M
                boolean r0 = r2.Z0()     // Catch: java.lang.Throwable -> L11
                if (r0 == 0) goto Le
                r0 = 1
                r2.h2(r0)     // Catch: java.lang.Throwable -> L11
            Le:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
            L11:
                r2 = move-exception
                r1.j0(r2)
                r1 = 0
                throw r1
        }
    }

    /* JADX INFO: renamed from: o1.d0$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        int a();

        boolean b(O0.i.c r1);

        void c(p291o1.E r1, long r2, p291o1.C5585u r4, int r5, boolean r6);

        boolean d(p291o1.E r1);
    }

    /* JADX INFO: renamed from: o1.d0$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p291o1.AbstractC5558d0 f66737a;

        public f(p291o1.AbstractC5558d0 r1) {
                r0 = this;
                r0.f66737a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r0 = this;
                o1.d0 r0 = r0.f66737a
                o1.d0 r0 = r0.f66712V
                if (r0 == 0) goto L9
                r0.C1()
            L9:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: o1.d0$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p291o1.AbstractC5558d0 f66738a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ O0.i.c f66739b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p291o1.AbstractC5558d0.e f66740c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f66741d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p291o1.C5585u f66742e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f66743f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ boolean f66744g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ float f66745h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ boolean f66746j;

        public g(p291o1.AbstractC5558d0 r1, O0.i.c r2, p291o1.AbstractC5558d0.e r3, long r4, p291o1.C5585u r6, int r7, boolean r8, float r9, boolean r10) {
                r0 = this;
                r0.f66738a = r1
                r0.f66739b = r2
                r0.f66740c = r3
                r0.f66741d = r4
                r0.f66742e = r6
                r0.f66743f = r7
                r0.f66744g = r8
                r0.f66745h = r9
                r0.f66746j = r10
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r12 = this;
                o1.d0$e r0 = r12.f66740c
                int r0 = r0.a()
                O0.i$c r1 = r12.f66739b
                O0.i$c r3 = p291o1.C5564g0.a(r1, r0)
                o1.d0 r2 = r12.f66738a
                int r8 = r12.f66743f
                boolean r9 = r12.f66744g
                o1.d0$e r4 = r12.f66740c
                long r5 = r12.f66741d
                o1.u r7 = r12.f66742e
                float r10 = r12.f66745h
                boolean r11 = r12.f66746j
                r2.P1(r3, r4, r5, r7, r8, r9, r10, r11)
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    /* JADX INFO: renamed from: o1.d0$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<V0.M, kotlin.Unit> f66747a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p291o1.AbstractC5558d0 f66748b;

        public h(p308oi.l<? super V0.M, kotlin.Unit> r1, p291o1.AbstractC5558d0 r2) {
                r0 = this;
                r0.f66747a = r1
                r0.f66748b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r7 = this;
                V0.c0 r0 = p291o1.AbstractC5558d0.f66703u0
                oi.l<V0.M, kotlin.Unit> r1 = r7.f66747a
                r1.invoke(r0)
                o1.d0 r7 = r7.f66748b
                V0.f0 r1 = r7.f66725i0
                V0.f0 r2 = r0.f23220L
                r3 = 0
                r4 = 1
                if (r1 == r2) goto L13
                r1 = r4
                goto L14
            L13:
                r1 = r3
            L14:
                boolean r5 = r7.f66726j0
                boolean r6 = r0.f23221M
                if (r5 == r6) goto L1b
                r3 = r4
            L1b:
                if (r1 != 0) goto L1f
                if (r3 == 0) goto L32
            L1f:
                r7.f66725i0 = r2
                r7.f66726j0 = r6
                boolean r2 = r7.f66727k0
                if (r2 == 0) goto L32
                if (r3 != 0) goto L2d
                if (r6 == 0) goto L32
                if (r1 == 0) goto L32
            L2d:
                o1.E r1 = r7.f66708M
                r1.Q()
            L32:
                r7.f66727k0 = r4
                V0.f0 r7 = r0.f23220L
                long r1 = r0.f23223T
                O1.n r3 = r0.f23225V
                O1.c r4 = r0.f23224U
                V0.U r7 = r7.a(r1, r3, r4)
                r0.f23228Y = r7
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    static {
            o1.d0$d r0 = p291o1.AbstractC5558d0.d.f66736a
            p291o1.AbstractC5558d0.f66701s0 = r0
            o1.d0$c r0 = p291o1.AbstractC5558d0.c.f66735a
            p291o1.AbstractC5558d0.f66702t0 = r0
            V0.c0 r0 = new V0.c0
            r0.<init>()
            p291o1.AbstractC5558d0.f66703u0 = r0
            o1.z r0 = new o1.z
            r0.<init>()
            p291o1.AbstractC5558d0.f66704v0 = r0
            float[] r0 = V0.T.a()
            p291o1.AbstractC5558d0.f66705w0 = r0
            o1.d0$a r0 = new o1.d0$a
            r0.<init>()
            p291o1.AbstractC5558d0.f66706x0 = r0
            o1.d0$b r0 = new o1.d0$b
            r0.<init>()
            p291o1.AbstractC5558d0.f66707y0 = r0
            return
    }

    public AbstractC5558d0(p291o1.E r3) {
            r2 = this;
            r2.<init>()
            r2.f66708M = r3
            O1.c r0 = r3.f66481b0
            r2.f66716Z = r0
            O1.n r3 = r3.f66483c0
            r2.f66717a0 = r3
            r3 = 1061997773(0x3f4ccccd, float:0.8)
            r2.f66718b0 = r3
            r0 = 0
            r2.f66721e0 = r0
            V0.a0$a r3 = V0.a0.f23213a
            r2.f66725i0 = r3
            o1.d0$f r3 = new o1.d0$f
            r3.<init>(r2)
            r2.f66731o0 = r3
            return
    }

    public static p291o1.AbstractC5558d0 Y1(p252m1.A r1) {
            boolean r0 = r1 instanceof p252m1.Y
            if (r0 == 0) goto L8
            r0 = r1
            m1.Y r0 = (p252m1.Y) r0
            goto L9
        L8:
            r0 = 0
        L9:
            if (r0 == 0) goto L13
            o1.N r0 = r0.f64949a
            o1.d0 r0 = r0.f66571M
            if (r0 != 0) goto L12
            goto L13
        L12:
            return r0
        L13:
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator"
            kotlin.jvm.internal.l.e(r1, r0)
            o1.d0 r1 = (p291o1.AbstractC5558d0) r1
            return r1
    }

    @Override // p291o1.L
    public final p291o1.L A0() {
            r0 = this;
            o1.d0 r0 = r0.f66712V
            return r0
    }

    @Override // p291o1.L
    public final long B0() {
            r2 = this;
            long r0 = r2.f66721e0
            return r0
    }

    public final void C1() {
            r1 = this;
            o1.p0 r0 = r1.f66733q0
            if (r0 == 0) goto L8
            r0.invalidate()
            return
        L8:
            o1.d0 r1 = r1.f66712V
            if (r1 == 0) goto Lf
            r1.C1()
        Lf:
            return
    }

    public final boolean D1() {
            r2 = this;
            o1.p0 r0 = r2.f66733q0
            if (r0 == 0) goto Ld
            float r0 = r2.f66718b0
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto Ld
            r2 = 1
            return r2
        Ld:
            o1.d0 r2 = r2.f66712V
            if (r2 == 0) goto L16
            boolean r2 = r2.D1()
            return r2
        L16:
            r2 = 0
            return r2
    }

    @Override // p252m1.A
    public final p252m1.A E() {
            r4 = this;
            O0.i$c r0 = r4.n1()
            boolean r0 = r0.f14366H
            o1.E r1 = r4.f66708M
            if (r0 != 0) goto L4a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "LayoutCoordinate operations are only valid when isAttached is true"
            r0.<init>(r2)
            r2 = r1
        L12:
            if (r2 == 0) goto L43
            java.lang.String r3 = "\n|"
            r0.append(r3)
            r0.append(r2)
            java.lang.String r3 = " isAttached="
            r0.append(r3)
            boolean r3 = r2.b()
            r0.append(r3)
            java.lang.String r3 = " modifier="
            r0.append(r3)
            O0.i r3 = r2.f66501n0
            r0.append(r3)
            java.lang.String r3 = " tail="
            r0.append(r3)
            O0.i$c r3 = r4.n1()
            r0.append(r3)
            o1.E r2 = r2.H()
            goto L12
        L43:
            java.lang.String r0 = r0.toString()
            p234l1.a.b(r0)
        L4a:
            r4.F1()
            o1.b0 r4 = r1.f66494i0
            o1.d0 r4 = r4.f66678d
            o1.d0 r4 = r4.f66712V
            return r4
    }

    public final void F1() {
            r0 = this;
            o1.E r0 = r0.f66708M
            o1.J r0 = r0.f66496j0
            r0.b()
            return
    }

    @Override // p252m1.A
    public final void G(p252m1.A r2, float[] r3) {
            r1 = this;
            o1.d0 r2 = Y1(r2)
            r2.F1()
            o1.d0 r0 = r1.i1(r2)
            V0.T.d(r3)
            r2.f2(r0, r3)
            r1.d2(r0, r3)
            return
    }

    public final void G1() {
            r14 = this;
            r0 = 1
            r1 = 128(0x80, float:1.8E-43)
            boolean r2 = p291o1.C5566h0.g(r1)
            O0.i$c r2 = r14.p1(r2)
            if (r2 == 0) goto La7
            O0.i$c r2 = r2.f14367a
            int r2 = r2.f14370d
            r2 = r2 & r1
            if (r2 == 0) goto La7
            M0.g r2 = M0.g.a.a()
            r3 = 0
            if (r2 == 0) goto L20
            oi.l r4 = r2.e()
            goto L21
        L20:
            r4 = r3
        L21:
            M0.g r5 = M0.g.a.b(r2)
            boolean r6 = p291o1.C5566h0.g(r1)     // Catch: java.lang.Throwable -> L30
            if (r6 == 0) goto L33
            O0.i$c r7 = r14.n1()     // Catch: java.lang.Throwable -> L30
            goto L3d
        L30:
            r14 = move-exception
            goto La3
        L33:
            O0.i$c r7 = r14.n1()     // Catch: java.lang.Throwable -> L30
            O0.i$c r7 = r7.f14371e     // Catch: java.lang.Throwable -> L30
            if (r7 != 0) goto L3d
            goto L9d
        L3d:
            O0.i$c r6 = r14.p1(r6)     // Catch: java.lang.Throwable -> L30
        L41:
            if (r6 == 0) goto L9d
            int r8 = r6.f14370d     // Catch: java.lang.Throwable -> L30
            r8 = r8 & r1
            if (r8 == 0) goto L9d
            int r8 = r6.f14369c     // Catch: java.lang.Throwable -> L30
            r8 = r8 & r1
            if (r8 == 0) goto L98
            r9 = r3
            r8 = r6
        L4f:
            if (r8 == 0) goto L98
            boolean r10 = r8 instanceof p291o1.A     // Catch: java.lang.Throwable -> L30
            if (r10 == 0) goto L5d
            o1.A r8 = (p291o1.A) r8     // Catch: java.lang.Throwable -> L30
            long r10 = r14.f65021c     // Catch: java.lang.Throwable -> L30
            r8.f(r10)     // Catch: java.lang.Throwable -> L30
            goto L93
        L5d:
            int r10 = r8.f14369c     // Catch: java.lang.Throwable -> L30
            r10 = r10 & r1
            if (r10 == 0) goto L93
            boolean r10 = r8 instanceof p291o1.AbstractC5575m     // Catch: java.lang.Throwable -> L30
            if (r10 == 0) goto L93
            r10 = r8
            o1.m r10 = (p291o1.AbstractC5575m) r10     // Catch: java.lang.Throwable -> L30
            O0.i$c r10 = r10.f66782M     // Catch: java.lang.Throwable -> L30
            r11 = 0
            r12 = r11
        L6d:
            if (r10 == 0) goto L90
            int r13 = r10.f14369c     // Catch: java.lang.Throwable -> L30
            r13 = r13 & r1
            if (r13 == 0) goto L8d
            int r12 = r12 + r0
            if (r12 != r0) goto L79
            r8 = r10
            goto L8d
        L79:
            if (r9 != 0) goto L84
            B0.c r9 = new B0.c     // Catch: java.lang.Throwable -> L30
            r13 = 16
            O0.i$c[] r13 = new O0.i.c[r13]     // Catch: java.lang.Throwable -> L30
            r9.<init>(r11, r13)     // Catch: java.lang.Throwable -> L30
        L84:
            if (r8 == 0) goto L8a
            r9.e(r8)     // Catch: java.lang.Throwable -> L30
            r8 = r3
        L8a:
            r9.e(r10)     // Catch: java.lang.Throwable -> L30
        L8d:
            O0.i$c r10 = r10.f14372f     // Catch: java.lang.Throwable -> L30
            goto L6d
        L90:
            if (r12 != r0) goto L93
            goto L4f
        L93:
            O0.i$c r8 = p291o1.C5571k.b(r9)     // Catch: java.lang.Throwable -> L30
            goto L4f
        L98:
            if (r6 == r7) goto L9d
            O0.i$c r6 = r6.f14372f     // Catch: java.lang.Throwable -> L30
            goto L41
        L9d:
            kotlin.Unit r14 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L30
            M0.g.a.d(r2, r5, r4)
            return
        La3:
            M0.g.a.d(r2, r5, r4)
            throw r14
        La7:
            return
    }

    @Override // p252m1.A
    public final long H(p252m1.A r4, long r5) {
            r3 = this;
            boolean r0 = r4 instanceof p252m1.Y
            if (r0 == 0) goto L19
            m1.Y r4 = (p252m1.Y) r4
            o1.N r0 = r4.f64949a
            o1.d0 r0 = r0.f66571M
            r0.F1()
            r0 = -9223372034707292160(0x8000000080000000, double:-1.0609978955E-314)
            long r5 = r5 ^ r0
            long r3 = r4.H(r3, r5)
            long r3 = r3 ^ r0
            return r3
        L19:
            o1.d0 r4 = Y1(r4)
            r4.F1()
            o1.d0 r0 = r3.i1(r4)
        L24:
            if (r4 == r0) goto L3b
            o1.p0 r1 = r4.f66733q0
            if (r1 == 0) goto L2f
            r2 = 0
            long r5 = r1.c(r5, r2)
        L2f:
            long r1 = r4.f66721e0
            long r5 = E1.M.o(r5, r1)
            o1.d0 r4 = r4.f66712V
            kotlin.jvm.internal.l.d(r4)
            goto L24
        L3b:
            long r3 = r3.V0(r0, r5)
            return r3
    }

    @Override // p252m1.A
    public final long I(long r5) {
            r4 = this;
            O0.i$c r0 = r4.n1()
            boolean r0 = r0.f14366H
            if (r0 != 0) goto Ld
            java.lang.String r0 = "LayoutCoordinate operations are only valid when isAttached is true"
            p234l1.a.b(r0)
        Ld:
            r4.F1()
        L10:
            if (r4 == 0) goto L4c
            o1.E r0 = r4.f66708M
            o1.b0 r1 = r0.f66494i0
            o1.d0 r1 = r1.f66678d
            if (r4 != r1) goto L3a
            boolean r1 = r0.f66482c
            if (r1 != 0) goto L3a
            o1.q0 r1 = p291o1.I.a(r0)
            x1.d r1 = r1.getRectManager()
            long r0 = r1.b(r0)
            r2 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            boolean r2 = O1.j.b(r0, r2)
            if (r2 != 0) goto L3a
            long r4 = E1.M.o(r5, r0)
            return r4
        L3a:
            o1.p0 r0 = r4.f66733q0
            if (r0 == 0) goto L43
            r1 = 0
            long r5 = r0.c(r5, r1)
        L43:
            long r0 = r4.f66721e0
            long r5 = E1.M.o(r5, r0)
            o1.d0 r4 = r4.f66712V
            goto L10
        L4c:
            return r5
    }

    public final void I1() {
            r11 = this;
            r0 = 4194304(0x400000, float:5.877472E-39)
            boolean r1 = p291o1.C5566h0.g(r0)
            O0.i$c r2 = r11.n1()
            if (r1 == 0) goto Ld
            goto L13
        Ld:
            O0.i$c r2 = r2.f14371e
            if (r2 != 0) goto L13
            goto L74
        L13:
            O0.i$c r1 = r11.p1(r1)
        L17:
            if (r1 == 0) goto L74
            int r3 = r1.f14370d
            r3 = r3 & r0
            if (r3 == 0) goto L74
            int r3 = r1.f14369c
            r3 = r3 & r0
            if (r3 == 0) goto L6f
            r3 = 0
            r4 = r1
            r5 = r3
        L26:
            if (r4 == 0) goto L6f
            boolean r6 = r4 instanceof p291o1.A
            if (r6 == 0) goto L32
            o1.A r4 = (p291o1.A) r4
            r4.j(r11)
            goto L6a
        L32:
            int r6 = r4.f14369c
            r6 = r6 & r0
            if (r6 == 0) goto L6a
            boolean r6 = r4 instanceof p291o1.AbstractC5575m
            if (r6 == 0) goto L6a
            r6 = r4
            o1.m r6 = (p291o1.AbstractC5575m) r6
            O0.i$c r6 = r6.f66782M
            r7 = 0
            r8 = r7
        L42:
            r9 = 1
            if (r6 == 0) goto L67
            int r10 = r6.f14369c
            r10 = r10 & r0
            if (r10 == 0) goto L64
            int r8 = r8 + 1
            if (r8 != r9) goto L50
            r4 = r6
            goto L64
        L50:
            if (r5 != 0) goto L5b
            B0.c r5 = new B0.c
            r9 = 16
            O0.i$c[] r9 = new O0.i.c[r9]
            r5.<init>(r7, r9)
        L5b:
            if (r4 == 0) goto L61
            r5.e(r4)
            r4 = r3
        L61:
            r5.e(r6)
        L64:
            O0.i$c r6 = r6.f14372f
            goto L42
        L67:
            if (r8 != r9) goto L6a
            goto L26
        L6a:
            O0.i$c r4 = p291o1.C5571k.b(r5)
            goto L26
        L6f:
            if (r1 == r2) goto L74
            O0.i$c r1 = r1.f14372f
            goto L17
        L74:
            return
    }

    public final void K1() {
            r4 = this;
            r0 = 1
            r4.f66713W = r0
            o1.d0$f r0 = r4.f66731o0
            r0.invoke()
            r4.W1()
            long r0 = r4.f66721e0
            r2 = 0
            boolean r0 = O1.j.b(r0, r2)
            if (r0 != 0) goto L1a
            o1.E r4 = r4.f66708M
            r4.W()
        L1a:
            return
    }

    @Override // p252m1.A
    public final U0.d N(p252m1.A r8, boolean r9) {
            r7 = this;
            O0.i$c r0 = r7.n1()
            boolean r0 = r0.f14366H
            if (r0 != 0) goto Ld
            java.lang.String r0 = "LayoutCoordinate operations are only valid when isAttached is true"
            p234l1.a.b(r0)
        Ld:
            boolean r0 = r8.b()
            if (r0 != 0) goto L29
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LayoutCoordinates "
            r0.<init>(r1)
            r0.append(r8)
            java.lang.String r1 = " is not attached!"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            p234l1.a.b(r0)
        L29:
            o1.d0 r0 = Y1(r8)
            r0.F1()
            o1.d0 r1 = r7.i1(r0)
            U0.b r2 = r7.f66723g0
            if (r2 != 0) goto L3f
            U0.b r2 = new U0.b
            r2.<init>()
            r7.f66723g0 = r2
        L3f:
            r3 = 0
            r2.f21739a = r3
            r2.f21740b = r3
            long r3 = r8.a()
            r5 = 32
            long r3 = r3 >> r5
            int r3 = (int) r3
            float r3 = (float) r3
            r2.f21741c = r3
            long r3 = r8.a()
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            int r8 = (int) r3
            float r8 = (float) r8
            r2.f21742d = r8
        L5d:
            if (r0 == r1) goto L72
            r8 = 0
            r0.S1(r2, r9, r8)
            boolean r8 = r2.b()
            if (r8 == 0) goto L6c
            U0.d r7 = U0.d.f21744e
            return r7
        L6c:
            o1.d0 r0 = r0.f66712V
            kotlin.jvm.internal.l.d(r0)
            goto L5d
        L72:
            r7.S0(r1, r2, r9)
            U0.d r7 = new U0.d
            float r8 = r2.f21739a
            float r9 = r2.f21740b
            float r0 = r2.f21741c
            float r1 = r2.f21742d
            r7.<init>(r8, r9, r0, r1)
            return r7
    }

    public final void N1() {
            r10 = this;
            r0 = 1048576(0x100000, float:1.469368E-39)
            boolean r1 = p291o1.C5566h0.g(r0)
            O0.i$c r1 = r10.p1(r1)
            if (r1 == 0) goto L85
            O0.i$c r1 = r1.f14367a
            int r1 = r1.f14370d
            r1 = r1 & r0
            if (r1 == 0) goto L85
            boolean r1 = p291o1.C5566h0.g(r0)
            O0.i$c r2 = r10.n1()
            if (r1 == 0) goto L1e
            goto L24
        L1e:
            O0.i$c r2 = r2.f14371e
            if (r2 != 0) goto L24
            goto L85
        L24:
            O0.i$c r10 = r10.p1(r1)
        L28:
            if (r10 == 0) goto L85
            int r1 = r10.f14370d
            r1 = r1 & r0
            if (r1 == 0) goto L85
            int r1 = r10.f14369c
            r1 = r1 & r0
            if (r1 == 0) goto L80
            r1 = 0
            r3 = r10
            r4 = r1
        L37:
            if (r3 == 0) goto L80
            boolean r5 = r3 instanceof p291o1.N0
            if (r5 == 0) goto L43
            o1.N0 r3 = (p291o1.N0) r3
            r3.d2()
            goto L7b
        L43:
            int r5 = r3.f14369c
            r5 = r5 & r0
            if (r5 == 0) goto L7b
            boolean r5 = r3 instanceof p291o1.AbstractC5575m
            if (r5 == 0) goto L7b
            r5 = r3
            o1.m r5 = (p291o1.AbstractC5575m) r5
            O0.i$c r5 = r5.f66782M
            r6 = 0
            r7 = r6
        L53:
            r8 = 1
            if (r5 == 0) goto L78
            int r9 = r5.f14369c
            r9 = r9 & r0
            if (r9 == 0) goto L75
            int r7 = r7 + 1
            if (r7 != r8) goto L61
            r3 = r5
            goto L75
        L61:
            if (r4 != 0) goto L6c
            B0.c r4 = new B0.c
            r8 = 16
            O0.i$c[] r8 = new O0.i.c[r8]
            r4.<init>(r6, r8)
        L6c:
            if (r3 == 0) goto L72
            r4.e(r3)
            r3 = r1
        L72:
            r4.e(r5)
        L75:
            O0.i$c r5 = r5.f14372f
            goto L53
        L78:
            if (r7 != r8) goto L7b
            goto L37
        L7b:
            O0.i$c r3 = p291o1.C5571k.b(r4)
            goto L37
        L80:
            if (r10 == r2) goto L85
            O0.i$c r10 = r10.f14372f
            goto L28
        L85:
            return
    }

    @Override // p291o1.L
    public final void O0() {
            r4 = this;
            Y0.e r0 = r4.f66734r0
            if (r0 == 0) goto Lc
            long r1 = r4.f66721e0
            float r3 = r4.f66722f0
            r4.W(r1, r3, r0)
            return
        Lc:
            long r0 = r4.f66721e0
            float r2 = r4.f66722f0
            oi.l<? super V0.M, kotlin.Unit> r3 = r4.f66715Y
            r4.X(r0, r2, r3)
            return
    }

    public final void P1(O0.i.c r19, p291o1.AbstractC5558d0.e r20, long r21, p291o1.C5585u r23, int r24, boolean r25, float r26, boolean r27) {
            r18 = this;
            r11 = 1
            if (r19 != 0) goto L13
            r0 = r18
            r1 = r20
            r2 = r21
            r4 = r23
            r5 = r24
            r6 = r25
            r0.z1(r1, r2, r4, r5, r6)
            return
        L13:
            r7 = r24
            r10 = 0
            r12 = 2
            r13 = 0
            r0 = 3
            if (r7 != r0) goto L1c
            goto L1f
        L1c:
            r1 = 4
            if (r7 != r1) goto L191
        L1f:
            r1 = r19
            r2 = r10
        L22:
            if (r1 == 0) goto L191
            boolean r3 = r1 instanceof p291o1.D0
            if (r3 == 0) goto L14e
            o1.D0 r1 = (p291o1.D0) r1
            long r1 = r1.S0()
            r3 = 32
            long r3 = r21 >> r3
            int r3 = (int) r3
            float r4 = java.lang.Float.intBitsToFloat(r3)
            r5 = r18
            o1.E r6 = r5.f66708M
            O1.n r8 = r6.f66483c0
            int r9 = p291o1.J0.f66546b
            r14 = -9223372036854775808
            long r14 = r14 & r1
            r16 = 0
            int r9 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r9 == 0) goto L52
            O1.n r14 = O1.n.Ltr
            if (r8 != r14) goto L4d
            goto L52
        L4d:
            int r8 = o1.J0.a.a(r12, r1)
            goto L56
        L52:
            int r8 = o1.J0.a.a(r13, r1)
        L56:
            int r8 = -r8
            float r8 = (float) r8
            int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r4 < 0) goto L191
            float r3 = java.lang.Float.intBitsToFloat(r3)
            int r4 = r5.T()
            O1.n r6 = r6.f66483c0
            if (r9 == 0) goto L72
            O1.n r8 = O1.n.Ltr
            if (r6 != r8) goto L6d
            goto L72
        L6d:
            int r6 = o1.J0.a.a(r13, r1)
            goto L76
        L72:
            int r6 = o1.J0.a.a(r12, r1)
        L76:
            int r4 = r4 + r6
            float r4 = (float) r4
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto L191
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r21 & r3
            int r3 = (int) r3
            float r4 = java.lang.Float.intBitsToFloat(r3)
            int r6 = o1.J0.a.a(r11, r1)
            int r6 = -r6
            float r6 = (float) r6
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 < 0) goto L191
            float r3 = java.lang.Float.intBitsToFloat(r3)
            int r4 = r5.Q()
            int r0 = o1.J0.a.a(r0, r1)
            int r0 = r0 + r4
            float r0 = (float) r0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto L191
            o1.d0$g r0 = new o1.d0$g
            r2 = r19
            r3 = r20
            r6 = r23
            r8 = r25
            r9 = r26
            r10 = r27
            r1 = r5
            r4 = r21
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9, r10)
            r3 = r2
            int r1 = r6.f66800c
            int r2 = p042bi.o.s(r6)
            F.D r4 = r6.f66799b
            F.H<java.lang.Object> r5 = r6.f66798a
            r7 = 0
            if (r1 != r2) goto Le4
            int r1 = r6.f66800c
            int r2 = r1 + 1
            int r9 = r5.f3527b
            r6.e(r2, r9)
            int r2 = r6.f66800c
            int r2 = r2 + r11
            r6.f66800c = r2
            r5.g(r3)
            long r2 = Ij.b.b(r7, r8, r11)
            r4.a(r2)
            r0.invoke()
            r6.f66800c = r1
            return
        Le4:
            long r1 = r6.d()
            int r9 = r6.f66800c
            boolean r10 = p291o1.C5581p.c(r1)
            if (r10 == 0) goto L128
            int r1 = p042bi.o.s(r6)
            r6.f66800c = r1
            int r2 = r1 + 1
            int r10 = r5.f3527b
            r6.e(r2, r10)
            int r2 = r6.f66800c
            int r2 = r2 + r11
            r6.f66800c = r2
            r5.g(r3)
            long r2 = Ij.b.b(r7, r8, r11)
            r4.a(r2)
            r0.invoke()
            r6.f66800c = r1
            long r0 = r6.d()
            float r0 = p291o1.C5581p.b(r0)
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 >= 0) goto L125
            int r0 = r9 + 1
            int r1 = r6.f66800c
            int r1 = r1 + r11
            r6.e(r0, r1)
        L125:
            r6.f66800c = r9
            return
        L128:
            float r1 = p291o1.C5581p.b(r1)
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 <= 0) goto L1ee
            int r1 = r6.f66800c
            int r2 = r1 + 1
            int r9 = r5.f3527b
            r6.e(r2, r9)
            int r2 = r6.f66800c
            int r2 = r2 + r11
            r6.f66800c = r2
            r5.g(r3)
            long r2 = Ij.b.b(r7, r8, r11)
            r4.a(r2)
            r0.invoke()
            r6.f66800c = r1
            return
        L14e:
            r3 = r19
            r6 = r23
            r8 = r25
            int r4 = r1.f14369c
            r5 = 16
            r4 = r4 & r5
            if (r4 == 0) goto L18c
            boolean r4 = r1 instanceof p291o1.AbstractC5575m
            if (r4 == 0) goto L18c
            r4 = r1
            o1.m r4 = (p291o1.AbstractC5575m) r4
            O0.i$c r4 = r4.f66782M
            r7 = r13
        L165:
            if (r4 == 0) goto L186
            int r9 = r4.f14369c
            r9 = r9 & r5
            if (r9 == 0) goto L183
            int r7 = r7 + r11
            if (r7 != r11) goto L171
            r1 = r4
            goto L183
        L171:
            if (r2 != 0) goto L17a
            B0.c r2 = new B0.c
            O0.i$c[] r9 = new O0.i.c[r5]
            r2.<init>(r13, r9)
        L17a:
            if (r1 == 0) goto L180
            r2.e(r1)
            r1 = r10
        L180:
            r2.e(r4)
        L183:
            O0.i$c r4 = r4.f14372f
            goto L165
        L186:
            if (r7 != r11) goto L18c
        L188:
            r7 = r24
            goto L22
        L18c:
            O0.i$c r1 = p291o1.C5571k.b(r2)
            goto L188
        L191:
            r3 = r19
            r6 = r23
            r8 = r25
            if (r27 == 0) goto L19d
            r18.t1(r19, r20, r21, r23, r24, r25, r26)
            return
        L19d:
            r1 = r20
            boolean r0 = r1.b(r3)
            if (r0 == 0) goto L26d
            o1.f0 r0 = new o1.f0
            r4 = r21
            r7 = r24
            r9 = r26
            r2 = r3
            r3 = r1
            r1 = r18
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9)
            int r1 = r6.f66800c
            int r3 = p042bi.o.s(r6)
            F.D r4 = r6.f66799b
            F.H<java.lang.Object> r5 = r6.f66798a
            if (r1 != r3) goto L215
            int r1 = r6.f66800c
            int r3 = r1 + 1
            int r7 = r5.f3527b
            r6.e(r3, r7)
            int r7 = r6.f66800c
            int r7 = r7 + r11
            r6.f66800c = r7
            r5.g(r2)
            long r7 = Ij.b.b(r9, r8, r13)
            r4.a(r7)
            r0.invoke()
            r6.f66800c = r1
            int r0 = p042bi.o.s(r6)
            if (r3 == r0) goto L1ef
            long r0 = r6.d()
            boolean r0 = p291o1.C5581p.c(r0)
            if (r0 == 0) goto L1ee
            goto L1ef
        L1ee:
            return
        L1ef:
            int r0 = r6.f66800c
            int r1 = r0 + 1
            r5.l(r1)
            if (r1 < 0) goto L20f
            int r2 = r4.f3662b
            if (r1 >= r2) goto L20f
            long[] r3 = r4.f3661a
            r5 = r3[r1]
            int r5 = r2 + (-1)
            if (r1 == r5) goto L208
            int r0 = r0 + r12
            p242la.C5335f0.j(r3, r3, r1, r0, r2)
        L208:
            int r0 = r4.f3662b
            int r0 = r0 + (-1)
            r4.f3662b = r0
            return
        L20f:
            java.lang.String r0 = "Index must be between 0 and size"
            E.a.m(r0)
            throw r10
        L215:
            long r14 = r6.d()
            int r1 = r6.f66800c
            int r3 = p042bi.o.s(r6)
            r6.f66800c = r3
            int r7 = r3 + 1
            int r10 = r5.f3527b
            r6.e(r7, r10)
            int r7 = r6.f66800c
            int r7 = r7 + r11
            r6.f66800c = r7
            r5.g(r2)
            long r7 = Ij.b.b(r9, r8, r13)
            r4.a(r7)
            r0.invoke()
            r6.f66800c = r3
            long r2 = r6.d()
            int r0 = r6.f66800c
            int r0 = r0 + r11
            int r4 = p042bi.o.s(r6)
            if (r0 >= r4) goto L262
            int r0 = p291o1.C5581p.a(r14, r2)
            if (r0 <= 0) goto L262
            int r0 = r1 + 1
            boolean r2 = p291o1.C5581p.c(r2)
            if (r2 == 0) goto L25b
            int r2 = r6.f66800c
            int r2 = r2 + r12
            goto L25e
        L25b:
            int r2 = r6.f66800c
            int r2 = r2 + r11
        L25e:
            r6.e(r0, r2)
            goto L26a
        L262:
            int r0 = r6.f66800c
            int r0 = r0 + r11
            int r2 = r5.f3527b
            r6.e(r0, r2)
        L26a:
            r6.f66800c = r1
            return
        L26d:
            r9 = r26
            r2 = r3
            int r0 = r20.a()
            O0.i$c r1 = p291o1.C5564g0.a(r2, r0)
            r9 = 0
            r0 = r18
            r2 = r20
            r3 = r21
            r5 = r6
            r7 = r8
            r6 = r24
            r8 = r26
            r0.P1(r1, r2, r3, r5, r6, r7, r8, r9)
            return
    }

    public void Q1(V0.InterfaceC2557x r1, Y0.e r2) {
            r0 = this;
            o1.d0 r0 = r0.f66711U
            if (r0 == 0) goto L7
            r0.Y0(r1, r2)
        L7:
            return
    }

    public final void R1(long r7, float r9, p308oi.l<? super V0.M, kotlin.Unit> r10, Y0.e r11) {
            r6 = this;
            r0 = 0
            o1.E r1 = r6.f66708M
            r2 = 0
            if (r11 == 0) goto L4c
            if (r10 != 0) goto L9
            goto Le
        L9:
            java.lang.String r10 = "both ways to create layers shouldn't be used together"
            p234l1.a.a(r10)
        Le:
            Y0.e r10 = r6.f66734r0
            if (r10 == r11) goto L19
            r6.f66734r0 = r2
            r6.g2(r2, r0)
            r6.f66734r0 = r11
        L19:
            o1.p0 r10 = r6.f66733q0
            if (r10 != 0) goto L58
            o1.q0 r10 = p291o1.I.a(r1)
            o1.e0 r2 = r6.f66730n0
            if (r2 != 0) goto L33
            com.apple.android.music.common.o0 r2 = new com.apple.android.music.common.o0
            r3 = 2
            r2.<init>(r6, r3)
            o1.e0 r3 = new o1.e0
            r3.<init>(r6, r2)
            r6.f66730n0 = r3
            r2 = r3
        L33:
            androidx.compose.ui.platform.a r10 = (androidx.compose.ui.platform.a) r10
            o1.d0$f r3 = r6.f66731o0
            o1.p0 r10 = r10.n(r2, r3, r11)
            long r4 = r6.f65021c
            r10.d(r4)
            r10.j(r7)
            r6.f66733q0 = r10
            r10 = 1
            r1.f66500m0 = r10
            r3.invoke()
            goto L58
        L4c:
            Y0.e r11 = r6.f66734r0
            if (r11 == 0) goto L55
            r6.f66734r0 = r2
            r6.g2(r2, r0)
        L55:
            r6.g2(r10, r0)
        L58:
            long r10 = r6.f66721e0
            boolean r10 = O1.j.b(r10, r7)
            if (r10 != 0) goto L90
            o1.q0 r10 = p291o1.I.a(r1)
            r11 = -1065353216(0xffffffffc0800000, float:-4.0)
            androidx.compose.ui.platform.a r10 = (androidx.compose.ui.platform.a) r10
            r10.R(r11)
            r6.f66721e0 = r7
            o1.J r10 = r1.f66496j0
            o1.T r10 = r10.f66543p
            r10.n0()
            o1.p0 r10 = r6.f66733q0
            if (r10 == 0) goto L7c
            r10.j(r7)
            goto L83
        L7c:
            o1.d0 r7 = r6.f66712V
            if (r7 == 0) goto L83
            r7.C1()
        L83:
            r1.W()
            p291o1.L.J0(r6)
            androidx.compose.ui.platform.a r7 = r1.f66468L
            if (r7 == 0) goto L90
            r7.C(r1)
        L90:
            r6.f66722f0 = r9
            o1.b0 r7 = r1.f66494i0
            o1.d0 r7 = r7.f66678d
            if (r6 != r7) goto La3
            o1.q0 r7 = p291o1.I.a(r1)
            x1.d r7 = r7.getRectManager()
            r7.e(r1, r0)
        La3:
            boolean r7 = r6.l
            if (r7 != 0) goto Lae
            m1.b0 r7 = r6.w0()
            r6.n0(r7)
        Lae:
            return
    }

    public final void S0(p291o1.AbstractC5558d0 r5, U0.b r6, boolean r7) {
            r4 = this;
            if (r5 != r4) goto L3
            goto L49
        L3:
            o1.d0 r0 = r4.f66712V
            if (r0 == 0) goto La
            r0.S0(r5, r6, r7)
        La:
            long r0 = r4.f66721e0
            r5 = 32
            long r2 = r0 >> r5
            int r2 = (int) r2
            float r3 = r6.f21739a
            float r2 = (float) r2
            float r3 = r3 - r2
            r6.f21739a = r3
            float r3 = r6.f21741c
            float r3 = r3 - r2
            r6.f21741c = r3
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r0 = (int) r0
            float r1 = r6.f21740b
            float r0 = (float) r0
            float r1 = r1 - r0
            r6.f21740b = r1
            float r1 = r6.f21742d
            float r1 = r1 - r0
            r6.f21742d = r1
            o1.p0 r0 = r4.f66733q0
            if (r0 == 0) goto L49
            r1 = 1
            r0.b(r6, r1)
            boolean r0 = r4.f66714X
            if (r0 == 0) goto L49
            if (r7 == 0) goto L49
            long r0 = r4.f65021c
            long r4 = r0 >> r5
            int r4 = (int) r4
            float r4 = (float) r4
            long r0 = r0 & r2
            int r5 = (int) r0
            float r5 = (float) r5
            r7 = 0
            r6.a(r7, r7, r4, r5)
        L49:
            return
    }

    public final void S1(U0.b r11, boolean r12, boolean r13) {
            r10 = this;
            o1.p0 r0 = r10.f66733q0
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r3 = 32
            if (r0 == 0) goto L51
            boolean r4 = r10.f66714X
            if (r4 == 0) goto L4d
            if (r13 == 0) goto L37
            long r12 = r10.m1()
            long r4 = r12 >> r3
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            r5 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r5
            long r12 = r12 & r1
            int r12 = (int) r12
            float r12 = java.lang.Float.intBitsToFloat(r12)
            float r12 = r12 / r5
            float r13 = -r4
            float r5 = -r12
            long r6 = r10.f65021c
            long r8 = r6 >> r3
            int r8 = (int) r8
            float r8 = (float) r8
            float r8 = r8 + r4
            long r6 = r6 & r1
            int r4 = (int) r6
            float r4 = (float) r4
            float r4 = r4 + r12
            r11.a(r13, r5, r8, r4)
            goto L46
        L37:
            if (r12 == 0) goto L46
            long r12 = r10.f65021c
            long r4 = r12 >> r3
            int r4 = (int) r4
            float r4 = (float) r4
            long r12 = r12 & r1
            int r12 = (int) r12
            float r12 = (float) r12
            r13 = 0
            r11.a(r13, r13, r4, r12)
        L46:
            boolean r12 = r11.b()
            if (r12 == 0) goto L4d
            return
        L4d:
            r12 = 0
            r0.b(r11, r12)
        L51:
            long r12 = r10.f66721e0
            long r3 = r12 >> r3
            int r10 = (int) r3
            float r0 = r11.f21739a
            float r10 = (float) r10
            float r0 = r0 + r10
            r11.f21739a = r0
            float r0 = r11.f21741c
            float r0 = r0 + r10
            r11.f21741c = r0
            long r12 = r12 & r1
            int r10 = (int) r12
            float r12 = r11.f21740b
            float r10 = (float) r10
            float r12 = r12 + r10
            r11.f21740b = r12
            float r12 = r11.f21742d
            float r12 = r12 + r10
            r11.f21742d = r12
            return
    }

    @Override // p291o1.L, p291o1.W
    public final p291o1.E T1() {
            r0 = this;
            o1.E r0 = r0.f66708M
            return r0
    }

    public final long V0(p291o1.AbstractC5558d0 r3, long r4) {
            r2 = this;
            if (r3 != r2) goto L3
            return r4
        L3:
            o1.d0 r0 = r2.f66712V
            if (r0 == 0) goto L17
            boolean r1 = kotlin.jvm.internal.l.c(r3, r0)
            if (r1 == 0) goto Le
            goto L17
        Le:
            long r3 = r0.V0(r3, r4)
            long r2 = r2.j1(r3)
            return r2
        L17:
            long r2 = r2.j1(r4)
            return r2
    }

    @Override // p252m1.y0
    public void W(long r12, float r14, Y0.e r15) {
            r11 = this;
            boolean r0 = r11.f66709Q
            if (r0 == 0) goto L15
            o1.N r12 = r11.l1()
            kotlin.jvm.internal.l.d(r12)
            long r1 = r12.f66572Q
            r4 = 0
            r0 = r11
            r3 = r14
            r5 = r15
            r0.R1(r1, r3, r4, r5)
            return
        L15:
            r0 = r11
            r3 = r14
            r5 = r15
            r9 = 0
            r6 = r12
            r8 = r3
            r10 = r5
            r5 = r0
            r5.R1(r6, r8, r9, r10)
            return
    }

    public final long W0(long r7) {
            r6 = this;
            r0 = 32
            long r1 = r7 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            int r2 = r6.T()
            float r2 = (float) r2
            float r1 = r1 - r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r2
            int r7 = (int) r7
            float r7 = java.lang.Float.intBitsToFloat(r7)
            int r6 = r6.Q()
            float r6 = (float) r6
            float r7 = r7 - r6
            r6 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r6
            r8 = 0
            float r1 = java.lang.Math.max(r8, r1)
            float r7 = r7 / r6
            float r6 = java.lang.Math.max(r8, r7)
            int r7 = java.lang.Float.floatToRawIntBits(r1)
            long r7 = (long) r7
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r4 = (long) r6
            long r6 = r7 << r0
            long r0 = r4 & r2
            long r6 = r6 | r0
            return r6
    }

    public final void W1() {
            r2 = this;
            o1.p0 r0 = r2.f66733q0
            if (r0 == 0) goto L14
            Y0.e r0 = r2.f66734r0
            r1 = 0
            if (r0 == 0) goto Lb
            r2.f66734r0 = r1
        Lb:
            r0 = 0
            r2.g2(r1, r0)
            o1.E r2 = r2.f66708M
            r2.f0(r0)
        L14:
            return
    }

    @Override // p252m1.y0
    public void X(long r7, float r9, p308oi.l<? super V0.M, kotlin.Unit> r10) {
            r6 = this;
            boolean r1 = r6.f66709Q
            if (r1 == 0) goto L15
            o1.N r1 = r6.l1()
            kotlin.jvm.internal.l.d(r1)
            long r1 = r1.f66572Q
            r5 = 0
            r0 = r6
            r3 = r9
            r4 = r10
            r0.R1(r1, r3, r4, r5)
            return
        L15:
            r5 = 0
            r0 = r6
            r1 = r7
            r3 = r9
            r4 = r10
            r0.R1(r1, r3, r4, r5)
            return
    }

    public final float X0(long r8, long r10) {
            r7 = this;
            int r0 = r7.T()
            float r0 = (float) r0
            r1 = 32
            long r2 = r10 >> r1
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r0 < 0) goto L28
            int r0 = r7.Q()
            float r0 = (float) r0
            long r4 = r10 & r2
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 < 0) goto L28
            goto L99
        L28:
            long r10 = r7.W0(r10)
            long r4 = r10 >> r1
            int r0 = (int) r4
            float r0 = java.lang.Float.intBitsToFloat(r0)
            long r10 = r10 & r2
            int r10 = (int) r10
            float r10 = java.lang.Float.intBitsToFloat(r10)
            long r4 = r8 >> r1
            int r11 = (int) r4
            float r11 = java.lang.Float.intBitsToFloat(r11)
            r4 = 0
            int r5 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r5 >= 0) goto L47
            float r11 = -r11
            goto L4d
        L47:
            int r5 = r7.T()
            float r5 = (float) r5
            float r11 = r11 - r5
        L4d:
            float r11 = java.lang.Math.max(r4, r11)
            long r8 = r8 & r2
            int r8 = (int) r8
            float r8 = java.lang.Float.intBitsToFloat(r8)
            int r9 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r9 >= 0) goto L5d
            float r7 = -r8
            goto L64
        L5d:
            int r7 = r7.Q()
            float r7 = (float) r7
            float r7 = r8 - r7
        L64:
            float r7 = java.lang.Math.max(r4, r7)
            int r8 = java.lang.Float.floatToRawIntBits(r11)
            long r8 = (long) r8
            int r7 = java.lang.Float.floatToRawIntBits(r7)
            long r5 = (long) r7
            long r7 = r8 << r1
            long r5 = r5 & r2
            long r7 = r7 | r5
            int r9 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r9 > 0) goto L7e
            int r9 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r9 <= 0) goto L99
        L7e:
            long r4 = r7 >> r1
            int r9 = (int) r4
            float r9 = java.lang.Float.intBitsToFloat(r9)
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r9 > 0) goto L99
            long r0 = r7 & r2
            int r9 = (int) r0
            float r9 = java.lang.Float.intBitsToFloat(r9)
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 > 0) goto L99
            float r7 = U0.c.d(r7)
            return r7
        L99:
            r7 = 2139095040(0x7f800000, float:Infinity)
            return r7
    }

    public final void X1(p252m1.InterfaceC5436b0 r20) {
            r19 = this;
            r0 = r19
            r1 = r20
            m1.b0 r2 = r0.f66719c0
            if (r1 == r2) goto L193
            r0.f66719c0 = r1
            o1.E r3 = r0.f66708M
            r4 = 0
            if (r2 == 0) goto L23
            int r5 = r1.g()
            int r6 = r2.g()
            if (r5 != r6) goto L23
            int r5 = r1.e()
            int r2 = r2.e()
            if (r5 == r2) goto Ld5
        L23:
            int r2 = r1.g()
            int r5 = r1.e()
            o1.p0 r6 = r0.f66733q0
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r9 = 32
            if (r6 == 0) goto L3f
            long r10 = (long) r2
            long r10 = r10 << r9
            long r12 = (long) r5
            long r12 = r12 & r7
            long r10 = r10 | r12
            r6.d(r10)
            goto L4c
        L3f:
            boolean r6 = r3.h()
            if (r6 == 0) goto L4c
            o1.d0 r6 = r0.f66712V
            if (r6 == 0) goto L4c
            r6.C1()
        L4c:
            long r10 = (long) r2
            long r9 = r10 << r9
            long r5 = (long) r5
            long r5 = r5 & r7
            long r5 = r5 | r9
            r0.Y(r5)
            oi.l<? super V0.M, kotlin.Unit> r2 = r0.f66715Y
            if (r2 == 0) goto L5c
            r0.h2(r4)
        L5c:
            r2 = 4
            boolean r5 = p291o1.C5566h0.g(r2)
            O0.i$c r6 = r0.n1()
            if (r5 == 0) goto L68
            goto L6e
        L68:
            O0.i$c r6 = r6.f14371e
            if (r6 != 0) goto L6e
            goto Lce
        L6e:
            O0.i$c r5 = r0.p1(r5)
        L72:
            if (r5 == 0) goto Lce
            int r7 = r5.f14370d
            r7 = r7 & r2
            if (r7 == 0) goto Lce
            int r7 = r5.f14369c
            r7 = r7 & r2
            if (r7 == 0) goto Lc9
            r7 = 0
            r8 = r5
            r9 = r7
        L81:
            if (r8 == 0) goto Lc9
            boolean r10 = r8 instanceof p291o1.r
            if (r10 == 0) goto L8d
            o1.r r8 = (p291o1.r) r8
            r8.o1()
            goto Lc4
        L8d:
            int r10 = r8.f14369c
            r10 = r10 & r2
            if (r10 == 0) goto Lc4
            boolean r10 = r8 instanceof p291o1.AbstractC5575m
            if (r10 == 0) goto Lc4
            r10 = r8
            o1.m r10 = (p291o1.AbstractC5575m) r10
            O0.i$c r10 = r10.f66782M
            r11 = r4
        L9c:
            r12 = 1
            if (r10 == 0) goto Lc1
            int r13 = r10.f14369c
            r13 = r13 & r2
            if (r13 == 0) goto Lbe
            int r11 = r11 + 1
            if (r11 != r12) goto Laa
            r8 = r10
            goto Lbe
        Laa:
            if (r9 != 0) goto Lb5
            B0.c r9 = new B0.c
            r12 = 16
            O0.i$c[] r12 = new O0.i.c[r12]
            r9.<init>(r4, r12)
        Lb5:
            if (r8 == 0) goto Lbb
            r9.e(r8)
            r8 = r7
        Lbb:
            r9.e(r10)
        Lbe:
            O0.i$c r10 = r10.f14372f
            goto L9c
        Lc1:
            if (r11 != r12) goto Lc4
            goto L81
        Lc4:
            O0.i$c r8 = p291o1.C5571k.b(r9)
            goto L81
        Lc9:
            if (r5 == r6) goto Lce
            O0.i$c r5 = r5.f14372f
            goto L72
        Lce:
            androidx.compose.ui.platform.a r2 = r3.f66468L
            if (r2 == 0) goto Ld5
            r2.C(r3)
        Ld5:
            F.G<m1.a> r2 = r0.f66720d0
            if (r2 == 0) goto Lde
            int r2 = r2.f3524e
            if (r2 == 0) goto Lde
            goto Le8
        Lde:
            java.util.Map r2 = r1.j()
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L193
        Le8:
            F.G<m1.a> r2 = r0.f66720d0
            java.util.Map r5 = r1.j()
            if (r2 != 0) goto Lf1
            goto L145
        Lf1:
            int r6 = r2.f3524e
            int r7 = r5.size()
            if (r6 == r7) goto Lfa
            goto L145
        Lfa:
            java.lang.Object[] r6 = r2.f3521b
            int[] r7 = r2.f3522c
            long[] r2 = r2.f3520a
            int r8 = r2.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto L193
            r9 = r4
        L106:
            r10 = r2[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L18c
            int r12 = r9 - r8
            int r12 = ~r12
            int r12 = r12 >>> 31
            r13 = 8
            int r12 = 8 - r12
            r14 = r4
        L120:
            if (r14 >= r12) goto L18a
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r10
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L185
            int r15 = r9 << 3
            int r15 = r15 + r14
            r16 = r6[r15]
            r15 = r7[r15]
            r4 = r16
            m1.a r4 = (p252m1.AbstractC5433a) r4
            java.lang.Object r4 = r5.get(r4)
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 != 0) goto L13f
            goto L145
        L13f:
            int r4 = r4.intValue()
            if (r4 == r15) goto L185
        L145:
            o1.J r2 = r3.f66496j0
            o1.T r2 = r2.f66543p
            o1.G r2 = r2.f66632a0
            r2.g()
            F.G<m1.a> r2 = r0.f66720d0
            if (r2 != 0) goto L158
            F.G r2 = F.O.a()
            r0.f66720d0 = r2
        L158:
            r2.c()
            java.util.Map r0 = r1.j()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L167:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L193
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r3 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r2.h(r1, r3)
            goto L167
        L185:
            long r10 = r10 >> r13
            int r14 = r14 + 1
            r4 = 0
            goto L120
        L18a:
            if (r12 != r13) goto L193
        L18c:
            if (r9 == r8) goto L193
            int r9 = r9 + 1
            r4 = 0
            goto L106
        L193:
            return
    }

    public final void Y0(V0.InterfaceC2557x r6, Y0.e r7) {
            r5 = this;
            o1.p0 r0 = r5.f66733q0
            if (r0 == 0) goto L8
            r0.f(r6, r7)
            return
        L8:
            long r0 = r5.f66721e0
            r2 = 32
            long r2 = r0 >> r2
            int r2 = (int) r2
            float r2 = (float) r2
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r3
            int r0 = (int) r0
            float r0 = (float) r0
            r6.a(r2, r0)
            r5.d1(r6, r7)
            float r5 = -r2
            float r7 = -r0
            r6.a(r5, r7)
            return
    }

    @Override // p291o1.r0
    public final boolean Z0() {
            r1 = this;
            o1.p0 r0 = r1.f66733q0
            if (r0 == 0) goto L12
            boolean r0 = r1.f66713W
            if (r0 != 0) goto L12
            o1.E r1 = r1.f66708M
            boolean r1 = r1.b()
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    @Override // p252m1.A
    public final long a() {
            r2 = this;
            long r0 = r2.f65021c
            return r0
    }

    public final U0.d a2() {
            r8 = this;
            O0.i$c r0 = r8.n1()
            boolean r0 = r0.f14366H
            U0.d r1 = U0.d.f21744e
            if (r0 != 0) goto Lb
            goto L61
        Lb:
            m1.A r0 = Gj.C1149a.m(r8)
            U0.b r2 = r8.f66723g0
            if (r2 != 0) goto L1a
            U0.b r2 = new U0.b
            r2.<init>()
            r8.f66723g0 = r2
        L1a:
            long r3 = r8.m1()
            long r3 = r8.W0(r3)
            r5 = 32
            long r5 = r3 >> r5
            int r5 = (int) r5
            float r6 = java.lang.Float.intBitsToFloat(r5)
            float r6 = -r6
            r2.f21739a = r6
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r6
            int r3 = (int) r3
            float r4 = java.lang.Float.intBitsToFloat(r3)
            float r4 = -r4
            r2.f21740b = r4
            int r4 = r8.T()
            float r4 = (float) r4
            float r5 = java.lang.Float.intBitsToFloat(r5)
            float r5 = r5 + r4
            r2.f21741c = r5
            int r4 = r8.Q()
            float r4 = (float) r4
            float r3 = java.lang.Float.intBitsToFloat(r3)
            float r3 = r3 + r4
            r2.f21742d = r3
        L54:
            if (r8 == r0) goto L68
            r3 = 0
            r4 = 1
            r8.S1(r2, r3, r4)
            boolean r3 = r2.b()
            if (r3 == 0) goto L62
        L61:
            return r1
        L62:
            o1.d0 r8 = r8.f66712V
            kotlin.jvm.internal.l.d(r8)
            goto L54
        L68:
            U0.d r8 = new U0.d
            float r0 = r2.f21739a
            float r1 = r2.f21740b
            float r3 = r2.f21741c
            float r2 = r2.f21742d
            r8.<init>(r0, r1, r3, r2)
            return r8
    }

    @Override // p252m1.A
    public final boolean b() {
            r0 = this;
            O0.i$c r0 = r0.n1()
            boolean r0 = r0.f14366H
            return r0
    }

    @Override // p252m1.InterfaceC5442e0, p252m1.InterfaceC5472u
    public final java.lang.Object d() {
            r11 = this;
            o1.E r0 = r11.f66708M
            o1.b0 r1 = r0.f66494i0
            r2 = 64
            boolean r1 = r1.d(r2)
            r3 = 0
            if (r1 == 0) goto L78
            r11.n1()
            kotlin.jvm.internal.F r11 = new kotlin.jvm.internal.F
            r11.<init>()
            o1.b0 r1 = r0.f66494i0
            o1.I0 r1 = r1.f66679e
        L19:
            if (r1 == 0) goto L75
            int r4 = r1.f14369c
            r4 = r4 & r2
            if (r4 == 0) goto L72
            r4 = r1
            r5 = r3
        L22:
            if (r4 == 0) goto L72
            boolean r6 = r4 instanceof p291o1.B0
            if (r6 == 0) goto L35
            o1.B0 r4 = (p291o1.B0) r4
            O1.c r6 = r0.f66481b0
            T r7 = r11.f62969a
            java.lang.Object r4 = r4.q(r6, r7)
            r11.f62969a = r4
            goto L6d
        L35:
            int r6 = r4.f14369c
            r6 = r6 & r2
            if (r6 == 0) goto L6d
            boolean r6 = r4 instanceof p291o1.AbstractC5575m
            if (r6 == 0) goto L6d
            r6 = r4
            o1.m r6 = (p291o1.AbstractC5575m) r6
            O0.i$c r6 = r6.f66782M
            r7 = 0
            r8 = r7
        L45:
            r9 = 1
            if (r6 == 0) goto L6a
            int r10 = r6.f14369c
            r10 = r10 & r2
            if (r10 == 0) goto L67
            int r8 = r8 + 1
            if (r8 != r9) goto L53
            r4 = r6
            goto L67
        L53:
            if (r5 != 0) goto L5e
            B0.c r5 = new B0.c
            r9 = 16
            O0.i$c[] r9 = new O0.i.c[r9]
            r5.<init>(r7, r9)
        L5e:
            if (r4 == 0) goto L64
            r5.e(r4)
            r4 = r3
        L64:
            r5.e(r6)
        L67:
            O0.i$c r6 = r6.f14372f
            goto L45
        L6a:
            if (r8 != r9) goto L6d
            goto L22
        L6d:
            O0.i$c r4 = p291o1.C5571k.b(r5)
            goto L22
        L72:
            O0.i$c r1 = r1.f14371e
            goto L19
        L75:
            T r11 = r11.f62969a
            return r11
        L78:
            return r3
    }

    public final void d1(V0.InterfaceC2557x r13, Y0.e r14) {
            r12 = this;
            r0 = 4
            O0.i$c r1 = r12.o1(r0)
            if (r1 != 0) goto Lb
            r12.Q1(r13, r14)
            return
        Lb:
            o1.E r2 = r12.f66708M
            r2.getClass()
            o1.q0 r2 = p291o1.I.a(r2)
            o1.H r3 = r2.getSharedDrawScope()
            long r4 = r12.f65021c
            long r5 = O1.m.c(r4)
            r3.getClass()
            r2 = 0
            r10 = r2
        L23:
            if (r1 == 0) goto L76
            boolean r4 = r1 instanceof p291o1.r
            if (r4 == 0) goto L33
            r8 = r1
            o1.r r8 = (p291o1.r) r8
            r7 = r12
            r4 = r13
            r9 = r14
            r3.b(r4, r5, r7, r8, r9)
            goto L71
        L33:
            r7 = r12
            r4 = r13
            r9 = r14
            int r12 = r1.f14369c
            r12 = r12 & r0
            if (r12 == 0) goto L71
            boolean r12 = r1 instanceof p291o1.AbstractC5575m
            if (r12 == 0) goto L71
            r12 = r1
            o1.m r12 = (p291o1.AbstractC5575m) r12
            O0.i$c r12 = r12.f66782M
            r13 = 0
            r14 = r13
        L46:
            r8 = 1
            if (r12 == 0) goto L6b
            int r11 = r12.f14369c
            r11 = r11 & r0
            if (r11 == 0) goto L68
            int r14 = r14 + 1
            if (r14 != r8) goto L54
            r1 = r12
            goto L68
        L54:
            if (r10 != 0) goto L5f
            B0.c r10 = new B0.c
            r8 = 16
            O0.i$c[] r8 = new O0.i.c[r8]
            r10.<init>(r13, r8)
        L5f:
            if (r1 == 0) goto L65
            r10.e(r1)
            r1 = r2
        L65:
            r10.e(r12)
        L68:
            O0.i$c r12 = r12.f14372f
            goto L46
        L6b:
            if (r14 != r8) goto L71
        L6d:
            r13 = r4
            r12 = r7
            r14 = r9
            goto L23
        L71:
            O0.i$c r1 = p291o1.C5571k.b(r10)
            goto L6d
        L76:
            return
    }

    public final void d2(p291o1.AbstractC5558d0 r6, float[] r7) {
            r5 = this;
            boolean r0 = kotlin.jvm.internal.l.c(r6, r5)
            if (r0 != 0) goto L3c
            o1.d0 r0 = r5.f66712V
            kotlin.jvm.internal.l.d(r0)
            r0.d2(r6, r7)
            long r0 = r5.f66721e0
            r2 = 0
            boolean r6 = O1.j.b(r0, r2)
            if (r6 != 0) goto L35
            float[] r6 = p291o1.AbstractC5558d0.f66705w0
            V0.T.d(r6)
            long r0 = r5.f66721e0
            r2 = 32
            long r2 = r0 >> r2
            int r2 = (int) r2
            float r2 = (float) r2
            float r2 = -r2
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r3
            int r0 = (int) r0
            float r0 = (float) r0
            float r0 = -r0
            V0.T.f(r6, r2, r0)
            V0.T.e(r7, r6)
        L35:
            o1.p0 r5 = r5.f66733q0
            if (r5 == 0) goto L3c
            r5.i(r7)
        L3c:
            return
    }

    @Override // p291o1.L
    public final p252m1.A e1() {
            r0 = this;
            return r0
    }

    public final void f2(p291o1.AbstractC5558d0 r7, float[] r8) {
            r6 = this;
        L0:
            boolean r0 = r6.equals(r7)
            if (r0 != 0) goto L36
            o1.p0 r0 = r6.f66733q0
            if (r0 == 0) goto Ld
            r0.a(r8)
        Ld:
            long r0 = r6.f66721e0
            r2 = 0
            boolean r2 = O1.j.b(r0, r2)
            if (r2 != 0) goto L30
            float[] r2 = p291o1.AbstractC5558d0.f66705w0
            V0.T.d(r2)
            r3 = 32
            long r3 = r0 >> r3
            int r3 = (int) r3
            float r3 = (float) r3
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            int r0 = (int) r0
            float r0 = (float) r0
            V0.T.f(r2, r3, r0)
            V0.T.e(r8, r2)
        L30:
            o1.d0 r6 = r6.f66712V
            kotlin.jvm.internal.l.d(r6)
            goto L0
        L36:
            return
    }

    public abstract void g1();

    public final void g2(p308oi.l<? super V0.M, kotlin.Unit> r8, boolean r9) {
            r7 = this;
            if (r8 == 0) goto Lc
            Y0.e r0 = r7.f66734r0
            if (r0 != 0) goto L7
            goto Lc
        L7:
            java.lang.String r0 = "layerBlock can't be provided when explicitLayer is provided"
            p234l1.a.a(r0)
        Lc:
            r0 = 0
            r1 = 1
            o1.E r2 = r7.f66708M
            if (r9 != 0) goto L29
            oi.l<? super V0.M, kotlin.Unit> r9 = r7.f66715Y
            if (r9 != r8) goto L29
            O1.c r9 = r7.f66716Z
            O1.c r3 = r2.f66481b0
            boolean r9 = kotlin.jvm.internal.l.c(r9, r3)
            if (r9 == 0) goto L29
            O1.n r9 = r7.f66717a0
            O1.n r3 = r2.f66483c0
            if (r9 == r3) goto L27
            goto L29
        L27:
            r9 = r0
            goto L2a
        L29:
            r9 = r1
        L2a:
            O1.c r3 = r2.f66481b0
            r7.f66716Z = r3
            O1.n r3 = r2.f66483c0
            r7.f66717a0 = r3
            boolean r3 = r2.b()
            o1.d0$f r4 = r7.f66731o0
            r5 = 0
            if (r3 == 0) goto L7a
            if (r8 == 0) goto L7a
            r7.f66715Y = r8
            o1.p0 r8 = r7.f66733q0
            if (r8 != 0) goto L74
            o1.q0 r8 = p291o1.I.a(r2)
            o1.e0 r9 = r7.f66730n0
            if (r9 != 0) goto L59
            com.apple.android.music.common.o0 r9 = new com.apple.android.music.common.o0
            r0 = 2
            r9.<init>(r7, r0)
            o1.e0 r0 = new o1.e0
            r0.<init>(r7, r9)
            r7.f66730n0 = r0
            r9 = r0
        L59:
            androidx.compose.ui.platform.a r8 = (androidx.compose.ui.platform.a) r8
            o1.p0 r8 = r8.n(r9, r4, r5)
            long r5 = r7.f65021c
            r8.d(r5)
            long r5 = r7.f66721e0
            r8.j(r5)
            r7.f66733q0 = r8
            r7.h2(r1)
            r2.f66500m0 = r1
            r4.invoke()
            return
        L74:
            if (r9 == 0) goto L79
            r7.h2(r1)
        L79:
            return
        L7a:
            r7.f66715Y = r5
            o1.p0 r8 = r7.f66733q0
            if (r8 == 0) goto Laa
            float[] r9 = r8.mo570getUnderlyingMatrixsQKQjiQ()
            boolean r9 = com.apple.android.music.library3.librarypin.p.k(r9)
            if (r9 != 0) goto L8d
            r2.W()
        L8d:
            r8.destroy()
            r2.f66500m0 = r1
            r4.invoke()
            O0.i$c r8 = r7.n1()
            boolean r8 = r8.f14366H
            if (r8 == 0) goto Laa
            boolean r8 = r2.h()
            if (r8 == 0) goto Laa
            androidx.compose.ui.platform.a r8 = r2.f66468L
            if (r8 == 0) goto Laa
            r8.C(r2)
        Laa:
            r7.f66733q0 = r5
            r7.f66732p0 = r0
            return
    }

    @Override // O1.c
    public final float getDensity() {
            r0 = this;
            o1.E r0 = r0.f66708M
            O1.c r0 = r0.f66481b0
            float r0 = r0.getDensity()
            return r0
    }

    @Override // p252m1.InterfaceC5474v
    public final O1.n getLayoutDirection() {
            r0 = this;
            o1.E r0 = r0.f66708M
            O1.n r0 = r0.f66483c0
            return r0
    }

    public final void h2(boolean r9) {
            r8 = this;
            Y0.e r0 = r8.f66734r0
            if (r0 == 0) goto L6
            goto L176
        L6:
            o1.p0 r0 = r8.f66733q0
            if (r0 == 0) goto L172
            oi.l<? super V0.M, kotlin.Unit> r1 = r8.f66715Y
            if (r1 == 0) goto L16b
            V0.c0 r2 = p291o1.AbstractC5558d0.f66703u0
            r2.b()
            o1.E r3 = r8.f66708M
            O1.c r4 = r3.f66481b0
            r2.f23224U = r4
            O1.n r4 = r3.f66483c0
            r2.f23225V = r4
            long r4 = r8.f65021c
            long r4 = O1.m.c(r4)
            r2.f23223T = r4
            o1.q0 r4 = p291o1.I.a(r3)
            o1.A0 r4 = r4.getSnapshotObserver()
            o1.d0$h r5 = new o1.d0$h
            r5.<init>(r1, r8)
            M0.t r1 = r4.f66444a
            o1.d0$d r4 = p291o1.AbstractC5558d0.f66701s0
            r1.c(r8, r4, r5)
            o1.z r1 = r8.f66724h0
            if (r1 != 0) goto L44
            o1.z r1 = new o1.z
            r1.<init>()
            r8.f66724h0 = r1
        L44:
            o1.z r4 = p291o1.AbstractC5558d0.f66704v0
            r4.getClass()
            float r5 = r1.f66820a
            r4.f66820a = r5
            float r5 = r1.f66821b
            r4.f66821b = r5
            float r5 = r1.f66822c
            r4.f66822c = r5
            float r5 = r1.f66823d
            r4.f66823d = r5
            float r5 = r1.f66824e
            r4.f66824e = r5
            float r5 = r1.f66825f
            r4.f66825f = r5
            float r5 = r1.f66826g
            r4.f66826g = r5
            float r5 = r1.f66827h
            r4.f66827h = r5
            long r5 = r1.f66828i
            r4.f66828i = r5
            float r5 = r2.f23230b
            r1.f66820a = r5
            float r5 = r2.f23231c
            r1.f66821b = r5
            float r5 = r2.f23233e
            r1.f66822c = r5
            float r5 = r2.f23234f
            r1.f66823d = r5
            float r5 = r2.f23238k
            r1.f66824e = r5
            float r5 = r2.l
            r1.f66825f = r5
            float r5 = r2.f23239x
            r1.f66826g = r5
            float r5 = r2.f23240y
            r1.f66827h = r5
            long r5 = r2.f23219H
            r1.f66828i = r5
            r0.e(r2)
            boolean r0 = r8.f66714X
            boolean r5 = r2.f23221M
            r8.f66714X = r5
            float r2 = r2.f23232d
            r8.f66718b0 = r2
            float r2 = r4.f66820a
            float r5 = r1.f66820a
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            r5 = 0
            if (r2 != 0) goto Leb
            float r2 = r4.f66821b
            float r6 = r1.f66821b
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 != 0) goto Leb
            float r2 = r4.f66822c
            float r6 = r1.f66822c
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 != 0) goto Leb
            float r2 = r4.f66823d
            float r6 = r1.f66823d
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 != 0) goto Leb
            float r2 = r4.f66824e
            float r6 = r1.f66824e
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 != 0) goto Leb
            float r2 = r4.f66825f
            float r6 = r1.f66825f
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 != 0) goto Leb
            float r2 = r4.f66826g
            float r6 = r1.f66826g
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 != 0) goto Leb
            float r2 = r4.f66827h
            float r6 = r1.f66827h
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 != 0) goto Leb
            long r6 = r4.f66828i
            long r1 = r1.f66828i
            boolean r1 = V0.l0.a(r6, r1)
            if (r1 == 0) goto Leb
            r1 = 1
            goto Lec
        Leb:
            r1 = r5
        Lec:
            if (r9 == 0) goto Lfb
            if (r1 == 0) goto Lf4
            boolean r9 = r8.f66714X
            if (r0 == r9) goto Lfb
        Lf4:
            androidx.compose.ui.platform.a r9 = r3.f66468L
            if (r9 == 0) goto Lfb
            r9.C(r3)
        Lfb:
            if (r1 != 0) goto L176
            o1.J r9 = r3.f66496j0
            int r0 = r9.l
            if (r0 <= 0) goto L113
            boolean r0 = r9.f66539k
            if (r0 != 0) goto L10b
            boolean r0 = r9.f66538j
            if (r0 == 0) goto L10e
        L10b:
            r3.f0(r5)
        L10e:
            o1.T r9 = r9.f66543p
            r9.n0()
        L113:
            r3.W()
            o1.q0 r9 = p291o1.I.a(r3)
            x1.d r0 = r9.getRectManager()
            o1.b0 r1 = r3.f66494i0
            o1.d0 r1 = r1.f66678d
            if (r8 != r1) goto L128
            r0.e(r3, r5)
            goto L161
        L128:
            r0.getClass()
            boolean r8 = r3.h()
            if (r8 != 0) goto L132
            goto L161
        L132:
            long r1 = p467x1.d.f(r3)
            r6 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            boolean r8 = O1.j.b(r1, r6)
            if (r8 != 0) goto L15e
            r3.f66488f = r1
            r3.f66490g = r5
            B0.c r8 = r3.K()
            T[] r1 = r8.f755a
            int r8 = r8.f757c
            r2 = r5
        L14e:
            if (r2 >= r8) goto L15a
            r4 = r1[r2]
            o1.E r4 = (p291o1.E) r4
            r0.e(r4, r5)
            int r2 = r2 + 1
            goto L14e
        L15a:
            r0.d(r3)
            goto L161
        L15e:
            r0.c(r3)
        L161:
            int r8 = r3.f66506s0
            if (r8 <= 0) goto L176
            androidx.compose.ui.platform.a r9 = (androidx.compose.ui.platform.a) r9
            r9.J(r3)
            return
        L16b:
            java.lang.String r8 = "updateLayerParameters requires a non-null layerBlock"
            ai.h r8 = J3.C1336f.a(r8)
            throw r8
        L172:
            oi.l<? super V0.M, kotlin.Unit> r8 = r8.f66715Y
            if (r8 != 0) goto L177
        L176:
            return
        L177:
            java.lang.String r8 = "null layer with a non-null layerBlock"
            p234l1.a.b(r8)
            return
    }

    @Override // p252m1.A
    public final long i(long r4) {
            r3 = this;
            O0.i$c r0 = r3.n1()
            boolean r0 = r0.f14366H
            if (r0 != 0) goto Ld
            java.lang.String r0 = "LayoutCoordinate operations are only valid when isAttached is true"
            p234l1.a.b(r0)
        Ld:
            m1.A r0 = Gj.C1149a.m(r3)
            o1.E r1 = r3.f66708M
            o1.q0 r1 = p291o1.I.a(r1)
            androidx.compose.ui.platform.a r1 = (androidx.compose.ui.platform.a) r1
            r1.G()
            float[] r1 = r1.f30004D0
            long r4 = V0.T.b(r4, r1)
            r1 = 0
            long r1 = r0.I(r1)
            long r4 = U0.c.e(r4, r1)
            long r3 = r3.H(r0, r4)
            return r3
    }

    public final p291o1.AbstractC5558d0 i1(p291o1.AbstractC5558d0 r6) {
            r5 = this;
            o1.E r0 = r6.f66708M
            o1.E r1 = r5.f66708M
            if (r0 != r1) goto L2b
            O0.i$c r0 = r6.n1()
            O0.i$c r1 = r5.n1()
            O0.i$c r2 = r1.f14367a
            boolean r2 = r2.f14366H
            if (r2 != 0) goto L19
            java.lang.String r2 = "visitLocalAncestors called on an unattached node"
            p234l1.a.b(r2)
        L19:
            O0.i$c r1 = r1.f14367a
            O0.i$c r1 = r1.f14371e
        L1d:
            if (r1 == 0) goto L61
            int r2 = r1.f14369c
            r2 = r2 & 2
            if (r2 == 0) goto L28
            if (r1 != r0) goto L28
            goto L66
        L28:
            O0.i$c r1 = r1.f14371e
            goto L1d
        L2b:
            int r2 = r0.f66470Q
            int r3 = r1.f66470Q
            if (r2 <= r3) goto L39
            o1.E r0 = r0.H()
            kotlin.jvm.internal.l.d(r0)
            goto L2b
        L39:
            r2 = r1
        L3a:
            int r3 = r2.f66470Q
            int r4 = r0.f66470Q
            if (r3 <= r4) goto L48
            o1.E r2 = r2.H()
            kotlin.jvm.internal.l.d(r2)
            goto L3a
        L48:
            if (r0 == r2) goto L5f
            o1.E r0 = r0.H()
            o1.E r2 = r2.H()
            if (r0 == 0) goto L57
            if (r2 == 0) goto L57
            goto L48
        L57:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "layouts are not part of the same hierarchy"
            r5.<init>(r6)
            throw r5
        L5f:
            if (r2 != r1) goto L62
        L61:
            return r5
        L62:
            o1.E r5 = r6.f66708M
            if (r0 != r5) goto L67
        L66:
            return r6
        L67:
            o1.b0 r5 = r0.f66494i0
            o1.v r5 = r5.f66677c
            return r5
    }

    public final boolean i2(long r5) {
            r4 = this;
            r0 = 9187343241974906880(0x7f8000007f800000, double:1.404448428688076E306)
            long r2 = r5 & r0
            long r0 = r0 ^ r2
            r2 = 4294967297(0x100000001, double:2.1219957915E-314)
            long r0 = r0 - r2
            r2 = -9223372034707292160(0x8000000080000000, double:-1.0609978955E-314)
            long r0 = r0 & r2
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L2a
            o1.p0 r0 = r4.f66733q0
            if (r0 == 0) goto L28
            boolean r4 = r4.f66714X
            if (r4 == 0) goto L28
            boolean r4 = r0.g(r5)
            if (r4 == 0) goto L2a
        L28:
            r4 = 1
            return r4
        L2a:
            r4 = 0
            return r4
    }

    public final long j1(long r7) {
            r6 = this;
            long r0 = r6.f66721e0
            r2 = 32
            long r3 = r7 >> r2
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            long r4 = r0 >> r2
            int r4 = (int) r4
            float r4 = (float) r4
            float r3 = r3 - r4
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r4
            int r7 = (int) r7
            float r7 = java.lang.Float.intBitsToFloat(r7)
            long r0 = r0 & r4
            int r8 = (int) r0
            float r8 = (float) r8
            float r7 = r7 - r8
            int r8 = java.lang.Float.floatToRawIntBits(r3)
            long r0 = (long) r8
            int r7 = java.lang.Float.floatToRawIntBits(r7)
            long r7 = (long) r7
            long r0 = r0 << r2
            long r7 = r7 & r4
            long r7 = r7 | r0
            o1.p0 r6 = r6.f66733q0
            if (r6 == 0) goto L36
            r0 = 1
            long r6 = r6.c(r7, r0)
            return r6
        L36:
            return r7
    }

    public abstract p291o1.N l1();

    @Override // p252m1.A
    public final long m(long r2) {
            r1 = this;
            O0.i$c r0 = r1.n1()
            boolean r0 = r0.f14366H
            if (r0 != 0) goto Ld
            java.lang.String r0 = "LayoutCoordinate operations are only valid when isAttached is true"
            p234l1.a.b(r0)
        Ld:
            o1.E r0 = r1.f66708M
            o1.q0 r0 = p291o1.I.a(r0)
            androidx.compose.ui.platform.a r0 = (androidx.compose.ui.platform.a) r0
            long r2 = r0.M(r2)
            m1.A r0 = Gj.C1149a.m(r1)
            long r1 = r1.H(r0, r2)
            return r1
    }

    public final long m1() {
            r3 = this;
            O1.c r0 = r3.f66716Z
            o1.E r3 = r3.f66708M
            p1.p1 r3 = r3.f66485d0
            long r1 = r3.e()
            long r0 = r0.U1(r1)
            return r0
    }

    public abstract O0.i.c n1();

    public final O0.i.c o1(int r3) {
            r2 = this;
            boolean r0 = p291o1.C5566h0.g(r3)
            O0.i$c r1 = r2.n1()
            if (r0 == 0) goto Lb
            goto L10
        Lb:
            O0.i$c r1 = r1.f14371e
            if (r1 != 0) goto L10
            goto L26
        L10:
            O0.i$c r2 = r2.p1(r0)
        L14:
            if (r2 == 0) goto L26
            int r0 = r2.f14370d
            r0 = r0 & r3
            if (r0 == 0) goto L26
            int r0 = r2.f14369c
            r0 = r0 & r3
            if (r0 == 0) goto L21
            return r2
        L21:
            if (r2 == r1) goto L26
            O0.i$c r2 = r2.f14372f
            goto L14
        L26:
            r2 = 0
            return r2
    }

    @Override // p252m1.A
    public final long p(long r1) {
            r0 = this;
            long r1 = r0.I(r1)
            o1.E r0 = r0.f66708M
            o1.q0 r0 = p291o1.I.a(r0)
            androidx.compose.ui.platform.a r0 = (androidx.compose.ui.platform.a) r0
            r0.G()
            float[] r0 = r0.f30003C0
            long r0 = V0.T.b(r1, r0)
            return r0
    }

    @Override // p291o1.L
    public final p291o1.L p0() {
            r0 = this;
            o1.d0 r0 = r0.f66711U
            return r0
    }

    public final O0.i.c p1(boolean r3) {
            r2 = this;
            o1.E r0 = r2.f66708M
            o1.b0 r0 = r0.f66494i0
            o1.d0 r1 = r0.f66678d
            if (r1 != r2) goto Lb
            O0.i$c r2 = r0.f66680f
            return r2
        Lb:
            if (r3 == 0) goto L1a
            o1.d0 r2 = r2.f66712V
            if (r2 == 0) goto L23
            O0.i$c r2 = r2.n1()
            if (r2 == 0) goto L23
            O0.i$c r2 = r2.f14372f
            return r2
        L1a:
            o1.d0 r2 = r2.f66712V
            if (r2 == 0) goto L23
            O0.i$c r2 = r2.n1()
            return r2
        L23:
            r2 = 0
            return r2
    }

    @Override // p252m1.A
    public final long q(p252m1.A r1, long r2) {
            r0 = this;
            long r0 = r0.H(r1, r2)
            return r0
    }

    public final void s1(O0.i.c r8, p291o1.AbstractC5558d0.e r9, long r10, p291o1.C5585u r12, int r13, boolean r14) {
            r7 = this;
            if (r8 != 0) goto Lc
            r0 = r7
            r1 = r9
            r2 = r10
            r4 = r12
            r5 = r13
            r6 = r14
            r0.z1(r1, r2, r4, r5, r6)
            return
        Lc:
            int r0 = r12.f66800c
            int r1 = r0 + 1
            F.H<java.lang.Object> r2 = r12.f66798a
            int r3 = r2.f3527b
            r12.e(r1, r3)
            int r1 = r12.f66800c
            int r1 = r1 + 1
            r12.f66800c = r1
            r2.g(r8)
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2 = 0
            long r1 = Ij.b.b(r1, r14, r2)
            F.D r3 = r12.f66799b
            r3.a(r1)
            int r1 = r9.a()
            O0.i$c r8 = p291o1.C5564g0.a(r8, r1)
            r7.s1(r8, r9, r10, r12, r13, r14)
            r12.f66800c = r0
            return
    }

    public final void t1(O0.i.c r12, p291o1.AbstractC5558d0.e r13, long r14, p291o1.C5585u r16, int r17, boolean r18, float r19) {
            r11 = this;
            if (r12 != 0) goto Lf
            r0 = r11
            r1 = r13
            r2 = r14
            r4 = r16
            r5 = r17
            r6 = r18
            r0.z1(r1, r2, r4, r5, r6)
            return
        Lf:
            r4 = r16
            int r10 = r4.f66800c
            int r0 = r10 + 1
            F.H<java.lang.Object> r1 = r4.f66798a
            int r2 = r1.f3527b
            r4.e(r0, r2)
            int r0 = r4.f66800c
            int r0 = r0 + 1
            r4.f66800c = r0
            r1.g(r12)
            r0 = 0
            r7 = r18
            r8 = r19
            long r0 = Ij.b.b(r8, r7, r0)
            F.D r2 = r4.f66799b
            r2.a(r0)
            int r0 = r13.a()
            O0.i$c r1 = p291o1.C5564g0.a(r12, r0)
            r9 = 1
            r0 = r11
            r2 = r13
            r6 = r17
            r5 = r4
            r3 = r14
            r0.P1(r1, r2, r3, r5, r6, r7, r8, r9)
            r4 = r5
            r4.f66800c = r10
            return
    }

    @Override // p252m1.A
    public final void u(float[] r3) {
            r2 = this;
            o1.E r0 = r2.f66708M
            o1.q0 r0 = p291o1.I.a(r0)
            m1.A r1 = Gj.C1149a.m(r2)
            o1.d0 r1 = Y1(r1)
            r2.f2(r1, r3)
            i1.k r0 = (p173i1.InterfaceC5054k) r0
            r0.c(r3)
            return
    }

    @Override // p291o1.L
    public final boolean u0() {
            r0 = this;
            m1.b0 r0 = r0.f66719c0
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // p291o1.L
    public final p252m1.InterfaceC5436b0 w0() {
            r1 = this;
            m1.b0 r1 = r1.f66719c0
            if (r1 == 0) goto L5
            return r1
        L5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Asking for measurement result of unmeasured layout modifier"
            r1.<init>(r0)
            throw r1
    }

    public final void x1(p291o1.AbstractC5558d0.e r15, long r16, p291o1.C5585u r18, int r19, boolean r20) {
            r14 = this;
            r3 = r16
            r5 = r18
            r6 = r19
            int r0 = r15.a()
            O0.i$c r1 = r14.o1(r0)
            boolean r0 = r14.i2(r3)
            r8 = 0
            r9 = 2139095040(0x7f800000, float:Infinity)
            r10 = 2147483647(0x7fffffff, float:NaN)
            r11 = 1
            if (r0 != 0) goto L4b
            if (r6 != r11) goto L4a
            long r11 = r14.m1()
            float r0 = r14.X0(r3, r11)
            int r2 = java.lang.Float.floatToRawIntBits(r0)
            r2 = r2 & r10
            if (r2 >= r9) goto L4a
            int r2 = r5.f66800c
            int r7 = p042bi.o.s(r5)
            if (r2 != r7) goto L35
            goto L43
        L35:
            long r7 = Ij.b.b(r0, r8, r8)
            long r9 = r5.d()
            int r2 = p291o1.C5581p.a(r9, r7)
            if (r2 <= 0) goto L4a
        L43:
            r7 = 0
            r2 = r15
            r8 = r0
            r0 = r14
            r0.t1(r1, r2, r3, r5, r6, r7, r8)
        L4a:
            return
        L4b:
            if (r1 != 0) goto L51
            r14.z1(r15, r16, r18, r19, r20)
            return
        L51:
            r0 = 32
            long r2 = r16 >> r0
            int r0 = (int) r2
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r16 & r2
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            r3 = 0
            int r4 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r4 < 0) goto L8f
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 < 0) goto L8f
            int r3 = r14.T()
            float r3 = (float) r3
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L8f
            int r0 = r14.Q()
            float r0 = (float) r0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L8f
            r0 = r14
            r2 = r15
            r3 = r16
            r5 = r18
            r6 = r19
            r7 = r20
            r0.s1(r1, r2, r3, r5, r6, r7)
            return
        L8f:
            r3 = r16
            r5 = r18
            r6 = r19
            if (r6 != r11) goto La0
            long r12 = r14.m1()
            float r2 = r14.X0(r3, r12)
            goto La2
        La0:
            r2 = 2139095040(0x7f800000, float:Infinity)
        La2:
            int r7 = java.lang.Float.floatToRawIntBits(r2)
            r7 = r7 & r10
            if (r7 >= r9) goto Lc9
            int r7 = r5.f66800c
            int r9 = p042bi.o.s(r5)
            if (r7 != r9) goto Lb4
            r7 = r20
            goto Lc4
        Lb4:
            r7 = r20
            long r9 = Ij.b.b(r2, r7, r8)
            long r12 = r5.d()
            int r9 = p291o1.C5581p.a(r12, r9)
            if (r9 <= 0) goto Lcb
        Lc4:
            r9 = r11
        Lc5:
            r0 = r14
            r8 = r2
            r2 = r15
            goto Lcd
        Lc9:
            r7 = r20
        Lcb:
            r9 = r8
            goto Lc5
        Lcd:
            r0.P1(r1, r2, r3, r5, r6, r7, r8, r9)
            return
    }

    @Override // p252m1.A
    public final long y(long r2) {
            r1 = this;
            O0.i$c r0 = r1.n1()
            boolean r0 = r0.f14366H
            if (r0 != 0) goto Ld
            java.lang.String r0 = "LayoutCoordinate operations are only valid when isAttached is true"
            p234l1.a.b(r0)
        Ld:
            long r2 = r1.I(r2)
            o1.E r1 = r1.f66708M
            o1.q0 r1 = p291o1.I.a(r1)
            androidx.compose.ui.platform.a r1 = (androidx.compose.ui.platform.a) r1
            long r1 = r1.w(r2)
            return r1
    }

    @Override // O1.c
    public final float y1() {
            r0 = this;
            o1.E r0 = r0.f66708M
            O1.c r0 = r0.f66481b0
            float r0 = r0.y1()
            return r0
    }

    public void z1(p291o1.AbstractC5558d0.e r1, long r2, p291o1.C5585u r4, int r5, boolean r6) {
            r0 = this;
            o1.d0 r0 = r0.f66711U
            if (r0 == 0) goto Lb
            long r2 = r0.j1(r2)
            r0.x1(r1, r2, r4, r5, r6)
        Lb:
            return
    }
}
