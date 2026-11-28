package androidx.compose.ui.platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends android.view.ViewGroup implements p291o1.q0, T0.P, p291o1.E0, p173i1.InterfaceC5054k, androidx.lifecycle.InterfaceC2910h, p291o1.InterfaceC5580o0, android.view.ViewTreeObserver.OnGlobalLayoutListener, android.view.ViewTreeObserver.OnScrollChangedListener, android.view.ViewTreeObserver.OnTouchModeChangeListener, T0.InterfaceC2346n {

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public static java.lang.Class<?> f29996l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public static java.lang.reflect.Method f29997m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public static final F.H<androidx.compose.ui.platform.a> f29998n1 = null;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public static p312p1.RunnableC5668l f29999o1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static java.lang.reflect.Method f30000p1;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final int[] f30001A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public final float[] f30002B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public final float[] f30003C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public final float[] f30004D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public long f30005E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public boolean f30006F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public long f30007G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public p108ei.e f30008H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public final p506z0.C0 f30009H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public final p506z0.M f30010I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public p308oi.l<? super androidx.compose.ui.platform.a.b, kotlin.Unit> f30011J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public final E1.P f30012K0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final R0.b f30013L;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public final E1.N f30014L0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final p312p1.J0 f30015M;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<O0.l<p312p1.P>> f30016M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public final p312p1.C5677p0 f30017N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final p312p1.L f30018O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public final p506z0.C0 f30019P0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final p248lh.f f30020Q;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public final p506z0.C0 f30021Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public final p069d1.b f30022R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public final p091e1.c f30023S0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final p312p1.W f30024T;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public final p271n1.e f30025T0;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final p252m1.RunnableC5470t f30026U;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public final p312p1.Q f30027U0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final p291o1.E f30028V;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public android.view.MotionEvent f30029V0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final F.B<p291o1.E> f30030W;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public long f30031W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public final Qg.b f30032X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public final F.H<p308oi.a<kotlin.Unit>> f30033Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public float f30034Z0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f30035a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final p467x1.d f30036a0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public float f30037a1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f30038b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final androidx.compose.ui.platform.a f30039b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public final androidx.compose.ui.platform.a.m f30040b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p112f1.b f30041c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final p447w1.B f30042c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public final J4.RunnableC1379c f30043c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p291o1.H f30044d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final androidx.compose.ui.platform.b f30045d0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public boolean f30046d1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner.a f30047e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Q0.a f30048e0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public final p312p1.C0 f30049e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner.b f30050f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final p312p1.C5660h f30051f0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public final androidx.compose.ui.platform.a.l f30052f1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public J0.f f30053g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final V0.C2540f f30054g0;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public final p312p1.C5650c0 f30055g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p042bi.C3148l<p308oi.a<kotlin.Unit>> f30056h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final P0.l f30057h0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public boolean f30058h1;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final F.H<p291o1.p0> f30059i0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final p429v1.k f30060i1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final J4.RunnableC1374b f30061j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public F.H<p291o1.p0> f30062j0;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public android.view.View f30063j1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p506z0.C0 f30064k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f30065k0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public final androidx.compose.ui.platform.a.k f30066k1;
    public final android.view.View l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f30067l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final p173i1.C5055l f30068m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final p173i1.B f30069n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final p506z0.C0 f30070o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final P0.a f30071p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final P0.b f30072q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f30073r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final p312p1.C5664j f30074s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final p312p1.C5662i f30075t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final p291o1.A0 f30076u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public p312p1.X f30077v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public O1.a f30078w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f30079x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f30080x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final T0.C2350s f30081y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final p291o1.S f30082y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public long f30083z0;

    /* JADX INFO: renamed from: androidx.compose.ui.platform.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public final class C0347a extends O0.i.c implements p391t1.a, p291o1.G0, p214k1.a, p133g1.f, p291o1.B, p291o1.L0 {

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public final androidx.compose.ui.platform.a.C0347a.c f30084L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.ui.platform.a f30085M;

        /* JADX INFO: renamed from: androidx.compose.ui.platform.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0348a extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, kotlin.Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p252m1.y0 f30086a;

            public C0348a(p252m1.y0 r1) {
                    r0 = this;
                    r0.f30086a = r1
                    r1 = 1
                    r0.<init>(r1)
                    return
            }

            @Override // p308oi.l
            public final kotlin.Unit invoke(m1.y0.a r2) {
                    r1 = this;
                    m1.y0$a r2 = (m1.y0.a) r2
                    m1.y0 r1 = r1.f30086a
                    r0 = 0
                    m1.y0.a.i(r2, r1, r0, r0)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.platform.a$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends kotlin.jvm.internal.n implements p308oi.l<T0.J, java.lang.Boolean> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ T0.C2339g f30087a;

            public b(T0.C2339g r1) {
                    r0 = this;
                    r0.f30087a = r1
                    r1 = 1
                    r0.<init>(r1)
                    return
            }

            @Override // p308oi.l
            public final java.lang.Boolean invoke(T0.J r1) {
                    r0 = this;
                    T0.J r1 = (T0.J) r1
                    T0.g r0 = r0.f30087a
                    int r0 = r0.f20717a
                    boolean r0 = r1.v(r0)
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    return r0
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.platform.a$a$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends kotlin.jvm.internal.n implements p308oi.l<p252m1.H0, kotlin.Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ androidx.compose.ui.platform.a.C0347a f30088a;

            public c(androidx.compose.ui.platform.a.C0347a r1) {
                    r0 = this;
                    r0.f30088a = r1
                    r1 = 1
                    r0.<init>(r1)
                    return
            }

            @Override // p308oi.l
            public final kotlin.Unit invoke(p252m1.H0 r13) {
                    r12 = this;
                    r0 = r13
                    m1.H0 r0 = (p252m1.H0) r0
                    androidx.compose.ui.platform.a$a r12 = r12.f30088a
                    androidx.compose.ui.platform.a r13 = r12.f30085M
                    m1.t r13 = r13.getInsetsListener()
                    z0.A0 r13 = r13.f65006f
                    int r13 = r13.p()
                    if (r13 <= 0) goto Lc8
                    F.B r13 = p252m1.W0.f64935a
                    m1.A r13 = r0.e1()
                    long r1 = r13.a()
                    androidx.compose.ui.platform.a r12 = r12.f30085M
                    m1.t r13 = r12.getInsetsListener()
                    F.K r13 = r13.f65005e
                    r3 = 32
                    long r3 = r1 >> r3
                    int r4 = (int) r3
                    r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
                    long r1 = r1 & r5
                    int r5 = (int) r1
                    m1.U0[] r6 = p252m1.W0.f64936b
                    int r7 = r6.length
                    r8 = 0
                    r9 = r8
                L36:
                    if (r9 >= r7) goto L75
                    r10 = r6[r9]
                    java.lang.Object r1 = r13.d(r10)
                    kotlin.jvm.internal.l.d(r1)
                    r11 = r1
                    m1.X0 r11 = (p252m1.X0) r11
                    m1.A0 r1 = r10.b()
                    long r2 = r11.f64945h
                    p252m1.W0.a(r0, r1, r2, r4, r5)
                    z0.C0 r1 = r11.f64939b
                    java.lang.Object r1 = r1.getValue()
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    boolean r1 = r1.booleanValue()
                    if (r1 == 0) goto L69
                    long r2 = r11.f64947j
                    m1.B0 r1 = r11.f64943f
                    p252m1.W0.a(r0, r1, r2, r4, r5)
                    long r2 = r11.f64948k
                    m1.B0 r1 = r11.f64944g
                    p252m1.W0.a(r0, r1, r2, r4, r5)
                L69:
                    m1.A0 r1 = r10.c()
                    long r2 = r11.f64946i
                    p252m1.W0.a(r0, r1, r2, r4, r5)
                    int r9 = r9 + 1
                    goto L36
                L75:
                    m1.t r13 = r12.getInsetsListener()
                    F.H<z0.t0<android.graphics.Rect>> r13 = r13.f65007g
                    boolean r1 = r13.e()
                    if (r1 == 0) goto Lc8
                    m1.t r12 = r12.getInsetsListener()
                    M0.q<m1.A0> r12 = r12.f65008h
                    java.lang.Object[] r1 = r13.f3526a
                    int r13 = r13.f3527b
                L8b:
                    if (r8 >= r13) goto Lc8
                    r2 = r1[r8]
                    z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
                    java.lang.Object r3 = r12.get(r8)
                    m1.A0 r3 = (p252m1.A0) r3
                    java.lang.Object r2 = r2.getValue()
                    android.graphics.Rect r2 = (android.graphics.Rect) r2
                    m1.T0 r4 = r3.a()
                    int r5 = r2.left
                    float r5 = (float) r5
                    r0.C0(r4, r5)
                    m1.r r4 = r3.b()
                    int r5 = r2.top
                    float r5 = (float) r5
                    r0.C0(r4, r5)
                    m1.T0 r4 = r3.d()
                    int r5 = r2.right
                    float r5 = (float) r5
                    r0.C0(r4, r5)
                    m1.r r3 = r3.c()
                    int r2 = r2.bottom
                    float r2 = (float) r2
                    r0.C0(r3, r2)
                    int r8 = r8 + 1
                    goto L8b
                Lc8:
                    kotlin.Unit r12 = kotlin.Unit.f62964a
                    return r12
            }
        }

        public C0347a(androidx.compose.ui.platform.a r1) {
                r0 = this;
                r0.f30085M = r1
                r0.<init>()
                androidx.compose.ui.platform.a$a$c r1 = new androidx.compose.ui.platform.a$a$c
                r1.<init>(r0)
                r0.f30084L = r1
                return
        }

        @Override // p291o1.G0
        public final void I0(p447w1.L r1) {
                r0 = this;
                return
        }

        @Override // p133g1.f
        public final boolean O0(android.view.KeyEvent r1) {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // p391t1.a
        public final java.lang.Object Y1(p291o1.AbstractC5558d0 r3, p391t1.b r4, p150gi.c r5) {
                r2 = this;
                r0 = 0
                long r0 = r3.I(r0)
                java.lang.Object r3 = r4.invoke()
                U0.d r3 = (U0.d) r3
                if (r3 == 0) goto L13
                U0.d r3 = r3.k(r0)
                goto L14
            L13:
                r3 = 0
            L14:
                if (r3 == 0) goto L2d
                android.graphics.Rect r4 = new android.graphics.Rect
                float r5 = r3.f21745a
                int r5 = (int) r5
                float r0 = r3.f21746b
                int r0 = (int) r0
                float r1 = r3.f21747c
                int r1 = (int) r1
                float r3 = r3.f21748d
                int r3 = (int) r3
                r4.<init>(r5, r0, r1, r3)
                r3 = 0
                androidx.compose.ui.platform.a r2 = r2.f30085M
                r2.requestRectangleOnScreen(r4, r3)
            L2d:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }

        @Override // p133g1.f
        public final boolean g1(android.view.KeyEvent r8) {
                r7 = this;
                int[] r0 = T0.C2343k.f20718a
                long r0 = p133g1.c.i(r8)
                long r2 = p133g1.a.f58462b
                boolean r2 = p133g1.a.a(r0, r2)
                r3 = 1
                r4 = 2
                if (r2 == 0) goto L17
                T0.g r0 = new T0.g
                r0.<init>(r4)
                goto Lc9
            L17:
                long r5 = p133g1.a.f58463c
                boolean r2 = p133g1.a.a(r0, r5)
                if (r2 == 0) goto L26
                T0.g r0 = new T0.g
                r0.<init>(r3)
                goto Lc9
            L26:
                long r5 = p133g1.a.f58475p
                boolean r2 = p133g1.a.a(r0, r5)
                if (r2 == 0) goto L3f
                boolean r0 = r8.isShiftPressed()
                if (r0 == 0) goto L36
                r0 = r4
                goto L37
            L36:
                r0 = r3
            L37:
                T0.g r1 = new T0.g
                r1.<init>(r0)
                r0 = r1
                goto Lc9
            L3f:
                long r5 = p133g1.a.f58467g
                boolean r2 = p133g1.a.a(r0, r5)
                if (r2 == 0) goto L4f
                T0.g r0 = new T0.g
                r1 = 4
                r0.<init>(r1)
                goto Lc9
            L4f:
                long r5 = p133g1.a.f58466f
                boolean r2 = p133g1.a.a(r0, r5)
                if (r2 == 0) goto L5f
                T0.g r0 = new T0.g
                r1 = 3
                r0.<init>(r1)
                goto Lc9
            L5f:
                long r5 = p133g1.a.f58464d
                boolean r2 = p133g1.a.a(r0, r5)
                if (r2 != 0) goto Lc3
                long r5 = p133g1.a.f58457C
                boolean r2 = p133g1.a.a(r0, r5)
                if (r2 == 0) goto L70
                goto Lc3
            L70:
                long r5 = p133g1.a.f58465e
                boolean r2 = p133g1.a.a(r0, r5)
                if (r2 != 0) goto Lbc
                long r5 = p133g1.a.f58458D
                boolean r2 = p133g1.a.a(r0, r5)
                if (r2 == 0) goto L81
                goto Lbc
            L81:
                long r5 = p133g1.a.f58468h
                boolean r2 = p133g1.a.a(r0, r5)
                if (r2 != 0) goto Lb5
                long r5 = p133g1.a.f58477r
                boolean r2 = p133g1.a.a(r0, r5)
                if (r2 != 0) goto Lb5
                long r5 = p133g1.a.f58459E
                boolean r2 = p133g1.a.a(r0, r5)
                if (r2 == 0) goto L9a
                goto Lb5
            L9a:
                long r5 = p133g1.a.f58461a
                boolean r2 = p133g1.a.a(r0, r5)
                if (r2 != 0) goto Lad
                long r5 = p133g1.a.f58480u
                boolean r0 = p133g1.a.a(r0, r5)
                if (r0 == 0) goto Lab
                goto Lad
            Lab:
                r0 = 0
                goto Lc9
            Lad:
                T0.g r0 = new T0.g
                r1 = 8
                r0.<init>(r1)
                goto Lc9
            Lb5:
                T0.g r0 = new T0.g
                r1 = 7
                r0.<init>(r1)
                goto Lc9
            Lbc:
                T0.g r0 = new T0.g
                r1 = 6
                r0.<init>(r1)
                goto Lc9
            Lc3:
                T0.g r0 = new T0.g
                r1 = 5
                r0.<init>(r1)
            Lc9:
                r1 = 0
                if (r0 == 0) goto L142
                int r8 = p133g1.c.j(r8)
                if (r8 != r4) goto L142
                androidx.compose.ui.platform.a r7 = r7.f30085M
                T0.r r8 = r7.getFocusOwner()
                T0.J r8 = r8.f()
                int r2 = r0.f20717a
                if (r8 == 0) goto Leb
                boolean r8 = r8.f20685L
                if (r8 != r3) goto Leb
                boolean r8 = r7.z(r2)
                if (r8 == 0) goto Leb
                goto L106
            Leb:
                U0.d r8 = r7.getEmbeddedViewFocusRect()
                T0.r r5 = r7.getFocusOwner()
                androidx.compose.ui.platform.a$a$b r6 = new androidx.compose.ui.platform.a$a$b
                r6.<init>(r0)
                java.lang.Boolean r8 = r5.b(r2, r8, r6)
                if (r8 == 0) goto L103
                boolean r8 = r8.booleanValue()
                goto L104
            L103:
                r8 = r3
            L104:
                if (r8 == 0) goto L107
            L106:
                return r3
            L107:
                if (r2 != r3) goto L10a
                goto L10e
            L10a:
                if (r2 != r4) goto L10d
                goto L10e
            L10d:
                r3 = r1
            L10e:
                if (r3 == 0) goto L142
                java.lang.Integer r8 = T0.C2343k.c(r2)
                if (r8 == 0) goto L11a
                int r4 = r8.intValue()
            L11a:
                android.view.FocusFinder r8 = android.view.FocusFinder.getInstance()
                android.view.View r0 = r7.getRootView()
                java.lang.String r3 = "null cannot be cast to non-null type android.view.ViewGroup"
                kotlin.jvm.internal.l.e(r0, r3)
                android.view.ViewGroup r0 = (android.view.ViewGroup) r0
                android.view.View r3 = r7.getView()
                android.view.View r8 = r8.findNextFocus(r0, r3, r4)
                if (r8 == 0) goto L139
                boolean r8 = r8.equals(r7)
                if (r8 == 0) goto L142
            L139:
                T0.r r7 = r7.getFocusOwner()
                boolean r7 = r7.p(r2)
                return r7
            L142:
                return r1
        }

        @Override // p291o1.B
        public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r7, p252m1.Z r8, long r9) {
                r6 = this;
                m1.y0 r8 = r8.z(r9)
                int r1 = r8.f65019a
                int r2 = r8.f65020b
                androidx.compose.ui.platform.a$a$a r5 = new androidx.compose.ui.platform.a$a$a
                r5.<init>(r8)
                bi.y r3 = p042bi.y.f36259a
                androidx.compose.ui.platform.a$a$c r4 = r6.f30084L
                r0 = r7
                m1.b0 r6 = r0.e2(r1, r2, r3, r4, r5)
                return r6
        }

        @Override // p291o1.L0
        public final java.lang.Object x() {
                r0 = this;
                java.lang.String r0 = "androidx.compose.ui.layout.WindowInsetsRulers"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.lifecycle.C f30089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p218k5.e f30090b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final androidx.lifecycle.g0 f30091c;

        public b(androidx.lifecycle.C r1, p218k5.e r2, androidx.lifecycle.g0 r3) {
                r0 = this;
                r0.<init>()
                r0.f30089a = r1
                r0.f30090b = r2
                r0.f30091c = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.l<p091e1.a, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.ui.platform.a f30092a;

        public c(androidx.compose.ui.platform.a r1) {
                r0 = this;
                r0.f30092a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final java.lang.Boolean invoke(p091e1.a r3) {
                r2 = this;
                e1.a r3 = (p091e1.a) r3
                int r3 = r3.f57078a
                androidx.compose.ui.platform.a r2 = r2.f30092a
                r0 = 1
                if (r3 != r0) goto Le
                boolean r0 = r2.isInTouchMode()
                goto L1d
            Le:
                r1 = 2
                if (r3 != r1) goto L1c
                boolean r3 = r2.isInTouchMode()
                if (r3 == 0) goto L1d
                boolean r0 = r2.requestFocusFromTouch()
                goto L1d
            L1c:
                r0 = 0
            L1d:
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class d extends kotlin.jvm.internal.C5267k implements p308oi.a<Q0.f> {
        @Override // p308oi.a
        public final Q0.f invoke() {
                r2 = this;
                java.lang.Object r2 = r2.receiver
                android.view.View r2 = (android.view.View) r2
                p1.E$a r0 = p312p1.E.f67786a
                r0 = 1
                r2.setImportantForContentCapture(r0)
                android.view.contentcapture.ContentCaptureSession r0 = r2.getContentCaptureSession()
                if (r0 != 0) goto L12
                r2 = 0
                return r2
            L12:
                s1.a r1 = new s1.a
                r1.<init>(r0, r2)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.ui.platform.a f30093a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.view.KeyEvent f30094b;

        public e(androidx.compose.ui.platform.a r1, android.view.KeyEvent r2) {
                r0 = this;
                r0.f30093a = r1
                r0.f30094b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final java.lang.Boolean invoke() {
                r1 = this;
                androidx.compose.ui.platform.a r0 = r1.f30093a
                android.view.KeyEvent r1 = r1.f30094b
                boolean r1 = androidx.compose.ui.platform.a.h(r0, r1)
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class f extends kotlin.jvm.internal.C5267k implements p308oi.q<R0.m, U0.f, p308oi.l<? super X0.e, ? extends kotlin.Unit>, java.lang.Boolean> {
        @Override // p308oi.q
        public final java.lang.Boolean invoke(R0.m r5, U0.f r6, p308oi.l<? super X0.e, ? extends kotlin.Unit> r7) {
                r4 = this;
                R0.m r5 = (R0.m) r5
                U0.f r6 = (U0.f) r6
                long r0 = r6.f21757a
                oi.l r7 = (p308oi.l) r7
                java.lang.Object r4 = r4.receiver
                androidx.compose.ui.platform.a r4 = (androidx.compose.ui.platform.a) r4
                android.content.Context r6 = r4.getContext()
                android.content.res.Resources r6 = r6.getResources()
                android.util.DisplayMetrics r2 = r6.getDisplayMetrics()
                float r2 = r2.density
                android.content.res.Configuration r6 = r6.getConfiguration()
                float r6 = r6.fontScale
                O1.d r3 = new O1.d
                r3.<init>(r2, r6)
                R0.c r6 = new R0.c
                r6.<init>(r3, r0, r7)
                p1.z r7 = p312p1.C5695z.f68062a
                boolean r4 = r7.a(r4, r5, r6)
                java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.l<T0.J, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<T0.J> f30095a;

        public g(kotlin.jvm.internal.F<T0.J> r1) {
                r0 = this;
                r0.f30095a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final java.lang.Boolean invoke(T0.J r1) {
                r0 = this;
                T0.J r1 = (T0.J) r1
                kotlin.jvm.internal.F<T0.J> r0 = r0.f30095a
                r0.f62969a = r1
                java.lang.Boolean r0 = java.lang.Boolean.TRUE
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.l<T0.J, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final androidx.compose.ui.platform.a.h f30096a = null;

        static {
                androidx.compose.ui.platform.a$h r0 = new androidx.compose.ui.platform.a$h
                r1 = 1
                r0.<init>(r1)
                androidx.compose.ui.platform.a.h.f30096a = r0
                return
        }

        @Override // p308oi.l
        public final /* bridge */ /* synthetic */ java.lang.Boolean invoke(T0.J r1) {
                r0 = this;
                T0.J r1 = (T0.J) r1
                java.lang.Boolean r0 = java.lang.Boolean.TRUE
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.l<T0.C2339g, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.ui.platform.a f30097a;

        public i(androidx.compose.ui.platform.a r1) {
                r0 = this;
                r0.f30097a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(T0.C2339g r2) {
                r1 = this;
                T0.g r2 = (T0.C2339g) r2
                int r2 = r2.f20717a
                androidx.compose.ui.platform.a r1 = r1.f30097a
                T0.r r1 = r1.getFocusOwner()
                r0 = 0
                r1.c(r2, r0)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<p312p1.C5679q0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.ui.platform.a f30098a;

        public j(androidx.compose.ui.platform.a r1) {
                r0 = this;
                r0.f30098a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p312p1.C5679q0 invoke() {
                r0 = this;
                androidx.compose.ui.platform.a r0 = r0.f30098a
                p1.q0 r0 = p312p1.Y.a(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements p173i1.u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p173i1.InterfaceC5062t f30099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.ui.platform.a f30100b;

        public k(androidx.compose.ui.platform.a r1) {
                r0 = this;
                r0.<init>()
                r0.f30100b = r1
                i1.t$a r0 = p173i1.InterfaceC5062t.f59526a
                r0.getClass()
                return
        }

        @Override // p173i1.u
        public final p173i1.InterfaceC5062t a() {
                r0 = this;
                i1.t r0 = r0.f30099a
                return r0
        }

        @Override // p173i1.u
        public final void b(p173i1.InterfaceC5062t r1) {
                r0 = this;
                r0.f30099a = r1
                return
        }

        @Override // p173i1.u
        public final void c(p173i1.InterfaceC5062t r2) {
                r1 = this;
                if (r2 != 0) goto L9
                i1.t$a r2 = p173i1.InterfaceC5062t.f59526a
                r2.getClass()
                i1.b r2 = p173i1.v.f59528a
            L9:
                p1.C r0 = p312p1.C.f67778a
                androidx.compose.ui.platform.a r1 = r1.f30100b
                r0.a(r1, r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.ui.platform.a f30101a;

        public l(androidx.compose.ui.platform.a r1) {
                r0 = this;
                r0.f30101a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r2 = this;
                androidx.compose.ui.platform.a r2 = r2.f30101a
                android.view.MotionEvent r0 = r2.f30029V0
                if (r0 == 0) goto L1d
                int r0 = r0.getActionMasked()
                r1 = 7
                if (r0 == r1) goto L12
                r1 = 9
                if (r0 == r1) goto L12
                goto L1d
            L12:
                long r0 = android.os.SystemClock.uptimeMillis()
                r2.f30031W0 = r0
                androidx.compose.ui.platform.a$m r0 = r2.f30040b1
                r2.post(r0)
            L1d:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.ui.platform.a f30102a;

        public m(androidx.compose.ui.platform.a r1) {
                r0 = this;
                r0.<init>()
                r0.f30102a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r7 = this;
                androidx.compose.ui.platform.a r0 = r7.f30102a
                r0.removeCallbacks(r7)
                android.view.MotionEvent r2 = r0.f30029V0
                if (r2 == 0) goto L34
                r0 = 0
                int r1 = r2.getToolType(r0)
                r3 = 3
                r4 = 1
                if (r1 != r3) goto L13
                r0 = r4
            L13:
                int r1 = r2.getActionMasked()
                if (r0 == 0) goto L21
                r0 = 10
                if (r1 == r0) goto L20
                if (r1 == r4) goto L20
                goto L23
            L20:
                return
            L21:
                if (r1 == r4) goto L34
            L23:
                r0 = 7
                if (r1 == r0) goto L2b
                r3 = 9
                if (r1 == r3) goto L2b
                r0 = 2
            L2b:
                r3 = r0
                androidx.compose.ui.platform.a r1 = r7.f30102a
                long r4 = r1.f30031W0
                r6 = 0
                r1.O(r2, r3, r4, r6)
            L34:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"androidx/compose/ui/platform/a$n", "Lo1/Y;", "Landroidx/compose/ui/platform/a$a;", "Landroidx/compose/ui/platform/a;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class n extends p291o1.Y<androidx.compose.ui.platform.a.C0347a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.ui.platform.a f30103a;

        public n(androidx.compose.ui.platform.a r1) {
                r0 = this;
                r0.f30103a = r1
                r0.<init>()
                return
        }

        @Override // p291o1.Y
        public final O0.i.c a() {
                r1 = this;
                androidx.compose.ui.platform.a$a r0 = new androidx.compose.ui.platform.a$a
                androidx.compose.ui.platform.a r1 = r1.f30103a
                r0.<init>(r1)
                return r0
        }

        @Override // p291o1.Y
        public final /* bridge */ /* synthetic */ void c(O0.i.c r1) {
                r0 = this;
                androidx.compose.ui.platform.a$a r1 = (androidx.compose.ui.platform.a.C0347a) r1
                return
        }

        public final boolean equals(java.lang.Object r1) {
                r0 = this;
                if (r1 != r0) goto L4
                r0 = 1
                return r0
            L4:
                r0 = 0
                return r0
        }

        public final int hashCode() {
                r0 = this;
                androidx.compose.ui.platform.a r0 = r0.f30103a
                int r0 = r0.hashCode()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends kotlin.jvm.internal.n implements p308oi.l<p308oi.a<? extends kotlin.Unit>, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.ui.platform.a f30104a;

        public o(androidx.compose.ui.platform.a r1) {
                r0 = this;
                r0.f30104a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(p308oi.a<? extends kotlin.Unit> r3) {
                r2 = this;
                oi.a r3 = (p308oi.a) r3
                androidx.compose.ui.platform.a r2 = r2.f30104a
                r2.getUncaughtExceptionHandler$ui()
                android.os.Handler r0 = r2.getHandler()
                if (r0 == 0) goto L12
                android.os.Looper r0 = r0.getLooper()
                goto L13
            L12:
                r0 = 0
            L13:
                android.os.Looper r1 = android.os.Looper.myLooper()
                if (r0 != r1) goto L1d
                r3.invoke()
                goto L2c
            L1d:
                android.os.Handler r2 = r2.getHandler()
                if (r2 == 0) goto L2c
                p1.q r0 = new p1.q
                r1 = 0
                r0.<init>(r3, r1)
                r2.post(r0)
            L2c:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends kotlin.jvm.internal.n implements p308oi.a<androidx.compose.ui.platform.a.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.ui.platform.a f30105a;

        public p(androidx.compose.ui.platform.a r1) {
                r0 = this;
                r0.f30105a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.compose.ui.platform.a.b invoke() {
                r0 = this;
                androidx.compose.ui.platform.a r0 = r0.f30105a
                androidx.compose.ui.platform.a$b r0 = androidx.compose.ui.platform.a.j(r0)
                return r0
        }
    }

    static {
            F.H r0 = new F.H
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.platform.a.f29998n1 = r0
            return
    }

    public a(android.content.Context r18, p108ei.e r19) {
            r17 = this;
            r2 = r17
            r7 = r18
            r8 = 0
            r17.<init>(r18)
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r2.f30035a = r0
            r9 = 1
            r2.f30038b = r9
            o1.H r0 = new o1.H
            r0.<init>()
            r2.f30044d = r0
            J0.a r0 = J0.a.f7835a
            r2.f30053g = r0
            bi.l r0 = new bi.l
            r0.<init>()
            r2.f30056h = r0
            J4.b r0 = new J4.b
            r10 = 2
            r0.<init>(r2, r10)
            r2.f30061j = r0
            O1.e r0 = Nj.C1727u0.b(r7)
            z0.a1 r11 = p506z0.C6955a1.f85997a
            z0.C0 r1 = new z0.C0
            r1.<init>(r0, r11)
            r2.f30064k = r1
            int r12 = android.os.Build.VERSION.SDK_INT
            r0 = 35
            if (r12 < r0) goto L41
            r13 = r9
            goto L42
        L41:
            r13 = r8
        L42:
            r2.f30079x = r13
            w1.h r14 = new w1.h
            r14.<init>()
            T0.s r0 = new T0.s
            r0.<init>(r2, r2)
            r2.f30081y = r0
            r0 = r19
            r2.f30008H = r0
            R0.b r15 = new R0.b
            androidx.compose.ui.platform.a$f r0 = new androidx.compose.ui.platform.a$f
            java.lang.String r5 = "startDrag-12SF9DM(Landroidx/compose/ui/draganddrop/DragAndDropTransferData;JLkotlin/jvm/functions/Function1;)Z"
            r6 = 0
            r1 = 3
            java.lang.Class<androidx.compose.ui.platform.a> r3 = androidx.compose.ui.platform.a.class
            java.lang.String r4 = "startDrag"
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r15.<init>(r0)
            r2.f30013L = r15
            p1.J0 r0 = new p1.J0
            r0.<init>()
            r2.f30015M = r0
            lh.f r0 = new lh.f
            r0.<init>()
            r2.f30020Q = r0
            p1.W r0 = new p1.W
            android.view.ViewConfiguration r1 = android.view.ViewConfiguration.get(r7)
            r0.<init>(r1)
            r2.f30024T = r0
            m1.t r0 = new m1.t
            r0.<init>()
            r2.f30026U = r0
            o1.E r0 = new o1.E
            r1 = 3
            r0.<init>(r1)
            m1.E0 r1 = p252m1.E0.f64827b
            r0.d(r1)
            O1.c r1 = r2.getDensity()
            r0.k0(r1)
            p1.p1 r1 = r2.getViewConfiguration()
            r0.n0(r1)
            androidx.compose.ui.platform.a$n r1 = new androidx.compose.ui.platform.a$n
            r1.<init>(r2)
            T0.r r3 = r2.getFocusOwner()
            T0.t r3 = r3.a()
            O0.i r1 = r1.d1(r3)
            R0.b r3 = r2.getDragAndDropManager()
            R0.a r3 = r3.f16287c
            O0.i r1 = r1.d1(r3)
            r0.j(r1)
            r2.f30028V = r0
            F.B r0 = F.C1104l.f3644a
            F.B r0 = new F.B
            r0.<init>()
            r2.f30030W = r0
            x1.d r0 = new x1.d
            r2.getLayoutNodes()
            r0.<init>()
            r2.f30036a0 = r0
            r2.f30039b0 = r2
            w1.B r0 = new w1.B
            o1.E r1 = r2.getRoot()
            F.B r3 = r2.getLayoutNodes()
            r0.<init>(r1, r14, r3)
            r2.f30042c0 = r0
            androidx.compose.ui.platform.b r14 = new androidx.compose.ui.platform.b
            r14.<init>(r2)
            r2.f30045d0 = r14
            Q0.a r15 = new Q0.a
            androidx.compose.ui.platform.a$d r0 = new androidx.compose.ui.platform.a$d
            java.lang.String r5 = "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/contentcapture/ContentCaptureSessionWrapper;"
            r6 = 1
            r1 = 0
            java.lang.Class<p1.E> r3 = p312p1.E.class
            java.lang.String r4 = "getContentCaptureSessionCompat"
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r15.<init>(r2, r0)
            r2.f30048e0 = r15
            p1.h r0 = new p1.h
            r0.<init>(r7)
            r2.f30051f0 = r0
            V0.f r0 = new V0.f
            r0.<init>(r2)
            r2.f30054g0 = r0
            P0.l r0 = new P0.l
            r0.<init>()
            r2.f30057h0 = r0
            F.H r0 = new F.H
            r6 = 0
            r0.<init>(r6)
            r2.f30059i0 = r0
            i1.l r0 = new i1.l
            r0.<init>()
            r2.f30068m0 = r0
            i1.B r0 = new i1.B
            o1.E r1 = r2.getRoot()
            r0.<init>(r1)
            r2.f30069n0 = r0
            android.content.res.Configuration r0 = new android.content.res.Configuration
            android.content.res.Resources r1 = r7.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            r0.<init>(r1)
            z0.C0 r0 = C4.f.h(r0)
            r2.f30070o0 = r0
            P0.a r0 = new P0.a
            P0.l r1 = r2.getAutofillTree()
            r0.<init>(r2, r1)
            r2.f30071p0 = r0
            java.lang.Class<android.view.autofill.AutofillManager> r0 = android.view.autofill.AutofillManager.class
            java.lang.Object r0 = r7.getSystemService(r0)
            android.view.autofill.AutofillManager r0 = (android.view.autofill.AutofillManager) r0
            if (r0 == 0) goto L307
            P0.b r1 = new P0.b
            r3 = r1
            P0.q r1 = new P0.q
            r1.<init>(r0)
            w1.B r2 = r17.getSemanticsOwner()
            x1.d r4 = r17.getRectManager()
            java.lang.String r5 = r7.getPackageName()
            r0 = r3
            r3 = r17
            r0.<init>(r1, r2, r3, r4, r5)
            r2 = r3
            r2.f30072q0 = r0
            p1.j r0 = new p1.j
            r0.<init>(r7)
            r2.f30074s0 = r0
            p1.i r0 = new p1.i
            p1.j r1 = r2.getClipboardManager()
            r0.<init>(r1)
            r2.f30075t0 = r0
            o1.A0 r0 = new o1.A0
            androidx.compose.ui.platform.a$o r1 = new androidx.compose.ui.platform.a$o
            r1.<init>(r2)
            r0.<init>(r1)
            r2.f30076u0 = r0
            o1.S r0 = new o1.S
            o1.E r1 = r2.getRoot()
            r0.<init>(r1)
            r2.f30082y0 = r0
            r0 = 2147483647(0x7fffffff, float:NaN)
            long r0 = (long) r0
            r3 = 32
            long r3 = r0 << r3
            r15 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r15
            long r0 = r0 | r3
            r2.f30083z0 = r0
            int[] r0 = new int[]{r8, r8}
            r2.f30001A0 = r0
            float[] r0 = V0.T.a()
            r2.f30002B0 = r0
            float[] r0 = V0.T.a()
            r2.f30003C0 = r0
            float[] r0 = V0.T.a()
            r2.f30004D0 = r0
            r0 = -1
            r2.f30005E0 = r0
            r0 = 9187343241974906880(0x7f8000007f800000, double:1.404448428688076E306)
            r2.f30007G0 = r0
            z0.C0 r0 = C4.f.h(r6)
            r2.f30009H0 = r0
            androidx.compose.ui.platform.a$p r0 = new androidx.compose.ui.platform.a$p
            r0.<init>(r2)
            z0.M r0 = C4.f.f(r0)
            r2.f30010I0 = r0
            E1.P r0 = new E1.P
            android.view.View r1 = r2.getView()
            r0.<init>(r1, r2)
            r2.f30012K0 = r0
            E1.N r1 = new E1.N
            p1.E$a r3 = p312p1.E.f67786a
            r3.getClass()
            r1.<init>(r0)
            r2.f30014L0 = r1
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>(r6)
            r2.f30016M0 = r0
            p1.p0 r0 = new p1.p0
            E1.N r1 = r2.getTextInputService()
            r0.<init>(r1)
            r2.f30017N0 = r0
            p1.L r0 = new p1.L
            r0.<init>()
            r2.f30018O0 = r0
            D1.i r0 = D1.k.a(r7)
            z0.C0 r1 = new z0.C0
            r1.<init>(r0, r11)
            r2.f30019P0 = r1
            android.content.res.Resources r0 = r7.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = r0.getLayoutDirection()
            int[] r1 = T0.C2343k.f20718a
            if (r0 == 0) goto L234
            if (r0 == r9) goto L231
            r0 = r6
            goto L236
        L231:
            O1.n r0 = O1.n.Rtl
            goto L236
        L234:
            O1.n r0 = O1.n.Ltr
        L236:
            if (r0 != 0) goto L23a
            O1.n r0 = O1.n.Ltr
        L23a:
            z0.C0 r0 = C4.f.h(r0)
            r2.f30021Q0 = r0
            d1.b r0 = new d1.b
            r0.<init>(r2, r8)
            r2.f30022R0 = r0
            e1.c r0 = new e1.c
            boolean r1 = r2.isInTouchMode()
            if (r1 == 0) goto L250
            r10 = r9
        L250:
            androidx.compose.ui.platform.a$c r1 = new androidx.compose.ui.platform.a$c
            r1.<init>(r2)
            r0.<init>(r10, r1)
            r2.f30023S0 = r0
            n1.e r0 = new n1.e
            r0.<init>(r2)
            r2.f30025T0 = r0
            p1.Q r0 = new p1.Q
            r0.<init>()
            r1.a r1 = new r1.a
            com.apple.android.music.collection.mediaapi.fragment.E0 r3 = new com.apple.android.music.collection.mediaapi.fragment.E0
            r3.<init>(r0, r9)
            r1.<init>(r3)
            p1.f1 r1 = p312p1.f1.Hidden
            r2.f30027U0 = r0
            Qg.b r0 = new Qg.b
            r0.<init>()
            r2.f30032X0 = r0
            F.H r0 = new F.H
            r0.<init>(r6)
            r2.f30033Y0 = r0
            androidx.compose.ui.platform.a$m r0 = new androidx.compose.ui.platform.a$m
            r0.<init>(r2)
            r2.f30040b1 = r0
            J4.c r0 = new J4.c
            r1 = 4
            r0.<init>(r2, r1)
            r2.f30043c1 = r0
            p1.C0 r0 = new p1.C0
            androidx.compose.ui.platform.a$i r1 = new androidx.compose.ui.platform.a$i
            r1.<init>(r2)
            r0.<init>(r7, r1)
            r2.f30049e1 = r0
            androidx.compose.ui.platform.a$l r0 = new androidx.compose.ui.platform.a$l
            r0.<init>(r2)
            r2.f30052f1 = r0
            p1.c0 r0 = new p1.c0
            r0.<init>()
            r2.f30055g1 = r0
            Q0.a r0 = r2.f30048e0
            r2.addOnAttachStateChangeListener(r0)
            r2.setWillNotDraw(r8)
            r2.setFocusable(r9)
            p1.D r0 = p312p1.D.f67784a
            r0.a(r2, r9, r8)
            r2.setFocusableInTouchMode(r9)
            r2.setClipChildren(r8)
            p468x2.E.k(r2, r14)
            R0.b r0 = r2.getDragAndDropManager()
            r2.setOnDragListener(r0)
            o1.E r0 = r2.getRoot()
            r0.n(r2)
            p1.y r0 = p312p1.C5693y.f68057a
            r0.a(r2)
            if (r13 == 0) goto L2f4
            android.view.View r0 = new android.view.View
            r0.<init>(r7)
            android.view.ViewGroup$LayoutParams r1 = new android.view.ViewGroup$LayoutParams
            r1.<init>(r9, r9)
            r0.setLayoutParams(r1)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r3 = 2131363428(0x7f0a0664, float:1.8346665E38)
            r0.setTag(r3, r1)
            r2.l = r0
            r1 = -1
            r2.addView(r0, r1)
        L2f4:
            r0 = 31
            if (r12 < r0) goto L2fd
            v1.k r6 = new v1.k
            r6.<init>()
        L2fd:
            r2.f30060i1 = r6
            androidx.compose.ui.platform.a$k r0 = new androidx.compose.ui.platform.a$k
            r0.<init>(r2)
            r2.f30066k1 = r0
            return
        L307:
            java.lang.String r0 = "Autofill service could not be located."
            ai.h r0 = J3.C1336f.a(r0)
            throw r0
    }

    public static final void f(androidx.compose.ui.platform.a r2, int r3, android.view.accessibility.AccessibilityNodeInfo r4, java.lang.String r5) {
            androidx.compose.ui.platform.b r2 = r2.f30045d0
            java.lang.String r0 = r2.f30128g0
            boolean r0 = kotlin.jvm.internal.l.c(r5, r0)
            r1 = -1
            if (r0 == 0) goto L1b
            F.z r2 = r2.f30124e0
            int r2 = r2.b(r3)
            if (r2 == r1) goto L32
            android.os.Bundle r3 = r4.getExtras()
            r3.putInt(r5, r2)
            return
        L1b:
            java.lang.String r0 = r2.f30130h0
            boolean r0 = kotlin.jvm.internal.l.c(r5, r0)
            if (r0 == 0) goto L32
            F.z r2 = r2.f30126f0
            int r2 = r2.b(r3)
            if (r2 == r1) goto L32
            android.os.Bundle r3 = r4.getExtras()
            r3.putInt(r5, r2)
        L32:
            return
    }

    public static final /* synthetic */ boolean g(android.view.MotionEvent r0, androidx.compose.ui.platform.a r1) {
            boolean r0 = super.dispatchGenericMotionEvent(r0)
            return r0
    }

    @p020ai.InterfaceC2824d
    public static /* synthetic */ void getFontLoader$annotations() {
            return
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui$annotations() {
            return
    }

    /* JADX INFO: renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui$annotations, reason: not valid java name */
    public static /* synthetic */ void m12getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui$annotations() {
            return
    }

    public static /* synthetic */ void getRoot$annotations() {
            return
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
            return
    }

    @p020ai.InterfaceC2824d
    public static /* synthetic */ void getTextInputService$annotations() {
            return
    }

    private final androidx.compose.ui.platform.a.b get_viewTreeOwners() {
            r0 = this;
            z0.C0 r0 = r0.f30009H0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.platform.a$b r0 = (androidx.compose.ui.platform.a.b) r0
            return r0
    }

    public static final /* synthetic */ boolean h(androidx.compose.ui.platform.a r0, android.view.KeyEvent r1) {
            boolean r0 = super.dispatchKeyEvent(r1)
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.platform.a.b j(androidx.compose.ui.platform.a r0) {
            androidx.compose.ui.platform.a$b r0 = r0.get_viewTreeOwners()
            return r0
    }

    public static void k(android.view.ViewGroup r4) {
            int r0 = r4.getChildCount()
            r1 = 0
        L5:
            if (r1 >= r0) goto L21
            android.view.View r2 = r4.getChildAt(r1)
            boolean r3 = r2 instanceof androidx.compose.ui.platform.a
            if (r3 == 0) goto L15
            androidx.compose.ui.platform.a r2 = (androidx.compose.ui.platform.a) r2
            r2.B()
            goto L1e
        L15:
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L1e
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            k(r2)
        L1e:
            int r1 = r1 + 1
            goto L5
        L21:
            return
    }

    public static long l(int r4) {
            int r0 = android.view.View.MeasureSpec.getMode(r4)
            int r4 = android.view.View.MeasureSpec.getSize(r4)
            r1 = 32
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 0
            if (r0 == r2) goto L29
            if (r0 == 0) goto L20
            r2 = 1073741824(0x40000000, float:2.0)
            if (r0 != r2) goto L1a
            long r2 = (long) r4
            long r0 = r2 << r1
            long r0 = r0 | r2
            return r0
        L1a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            r4.<init>()
            throw r4
        L20:
            long r2 = (long) r3
            long r0 = r2 << r1
            r4 = 2147483647(0x7fffffff, float:NaN)
            long r2 = (long) r4
            long r0 = r0 | r2
            return r0
        L29:
            long r2 = (long) r3
            long r0 = r2 << r1
            long r2 = (long) r4
            long r0 = r0 | r2
            return r0
    }

    public static void q(p291o1.E r3) {
            r3.O()
            B0.c r3 = r3.K()
            T[] r0 = r3.f755a
            int r3 = r3.f757c
            r1 = 0
        Lc:
            if (r1 >= r3) goto L18
            r2 = r0[r1]
            o1.E r2 = (p291o1.E) r2
            q(r2)
            int r1 = r1 + 1
            goto Lc
        L18:
            return
    }

    public static boolean s(android.view.MotionEvent r7) {
            float r0 = r7.getX()
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            r1 = 2147483647(0x7fffffff, float:NaN)
            r0 = r0 & r1
            r2 = 0
            r3 = 1
            r4 = 2139095040(0x7f800000, float:Infinity)
            if (r0 >= r4) goto L35
            float r0 = r7.getY()
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            r0 = r0 & r1
            if (r0 >= r4) goto L35
            float r0 = r7.getRawX()
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            r0 = r0 & r1
            if (r0 >= r4) goto L35
            float r0 = r7.getRawY()
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            r0 = r0 & r1
            if (r0 >= r4) goto L35
            r0 = r2
            goto L36
        L35:
            r0 = r3
        L36:
            if (r0 != 0) goto L66
            int r5 = r7.getPointerCount()
            r6 = r3
        L3d:
            if (r6 >= r5) goto L66
            float r0 = r7.getX(r6)
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            r0 = r0 & r1
            if (r0 >= r4) goto L60
            float r0 = r7.getY(r6)
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            r0 = r0 & r1
            if (r0 >= r4) goto L60
            p1.L0 r0 = p312p1.L0.f67815a
            boolean r0 = r0.a(r7, r6)
            if (r0 != 0) goto L5e
            goto L60
        L5e:
            r0 = r2
            goto L61
        L60:
            r0 = r3
        L61:
            if (r0 != 0) goto L66
            int r6 = r6 + 1
            goto L3d
        L66:
            return r0
    }

    private void setDensity(O1.c r1) {
            r0 = this;
            z0.C0 r0 = r0.f30064k
            r0.setValue(r1)
            return
    }

    private void setFontFamilyResolver(D1.f.a r1) {
            r0 = this;
            z0.C0 r0 = r0.f30019P0
            r0.setValue(r1)
            return
    }

    private void setLayoutDirection(O1.n r1) {
            r0 = this;
            z0.C0 r0 = r0.f30021Q0
            r0.setValue(r1)
            return
    }

    private final void set_viewTreeOwners(androidx.compose.ui.platform.a.b r1) {
            r0 = this;
            z0.C0 r0 = r0.f30009H0
            r0.setValue(r1)
            return
    }

    public final void A(p291o1.p0 r2, boolean r3) {
            r1 = this;
            F.H<o1.p0> r0 = r1.f30059i0
            if (r3 != 0) goto L13
            boolean r3 = r1.f30065k0
            if (r3 != 0) goto L12
            r0.k(r2)
            F.H<o1.p0> r1 = r1.f30062j0
            if (r1 == 0) goto L12
            r1.k(r2)
        L12:
            return
        L13:
            boolean r3 = r1.f30065k0
            if (r3 != 0) goto L1b
            r0.g(r2)
            return
        L1b:
            F.H<o1.p0> r3 = r1.f30062j0
            if (r3 != 0) goto L27
            F.H r3 = new F.H
            r0 = 0
            r3.<init>(r0)
            r1.f30062j0 = r3
        L27:
            r3.g(r2)
            return
    }

    public final void B() {
            r12 = this;
            r0 = 1
            boolean r1 = r12.f30073r0
            r2 = 0
            r3 = 0
            if (r1 == 0) goto L4d
            o1.A0 r1 = r12.getSnapshotObserver()
            M0.t r1 = r1.f66444a
            o1.s0 r4 = p291o1.s0.f66796a
            java.lang.Object r5 = r1.f11930g
            monitor-enter(r5)
            B0.c<M0.t$a> r1 = r1.f11929f     // Catch: java.lang.Throwable -> L38
            int r6 = r1.f757c     // Catch: java.lang.Throwable -> L38
            r7 = r3
            r8 = r7
        L18:
            if (r7 >= r6) goto L3c
            T[] r9 = r1.f755a     // Catch: java.lang.Throwable -> L38
            r9 = r9[r7]     // Catch: java.lang.Throwable -> L38
            M0.t$a r9 = (M0.t.a) r9     // Catch: java.lang.Throwable -> L38
            r9.d(r4)     // Catch: java.lang.Throwable -> L38
            F.K<java.lang.Object, F.G<java.lang.Object>> r9 = r9.f11939f     // Catch: java.lang.Throwable -> L38
            boolean r9 = r9.f()     // Catch: java.lang.Throwable -> L38
            if (r9 != 0) goto L2d
            int r8 = r8 + r0
            goto L3a
        L2d:
            if (r8 <= 0) goto L3a
            T[] r9 = r1.f755a     // Catch: java.lang.Throwable -> L38
            int r10 = r7 - r8
            r11 = r9[r7]     // Catch: java.lang.Throwable -> L38
            r9[r10] = r11     // Catch: java.lang.Throwable -> L38
            goto L3a
        L38:
            r12 = move-exception
            goto L4b
        L3a:
            int r7 = r7 + r0
            goto L18
        L3c:
            T[] r4 = r1.f755a     // Catch: java.lang.Throwable -> L38
            int r7 = r6 - r8
            java.util.Arrays.fill(r4, r7, r6, r2)     // Catch: java.lang.Throwable -> L38
            r1.f757c = r7     // Catch: java.lang.Throwable -> L38
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L38
            monitor-exit(r5)
            r12.f30073r0 = r3
            goto L4d
        L4b:
            monitor-exit(r5)
            throw r12
        L4d:
            p1.X r1 = r12.f30077v0
            if (r1 == 0) goto L54
            k(r1)
        L54:
            P0.b r1 = r12.f30072q0
            if (r1 == 0) goto L71
            F.C r4 = r1.f15256h
            int r5 = r4.f3648d
            if (r5 != 0) goto L6b
            boolean r5 = r1.f15257j
            if (r5 == 0) goto L6b
            P0.q r5 = r1.f15249a
            android.view.autofill.AutofillManager r5 = r5.f15276a
            r5.commit()
            r1.f15257j = r3
        L6b:
            int r4 = r4.f3648d
            if (r4 == 0) goto L71
            r1.f15257j = r0
        L71:
            F.H<oi.a<kotlin.Unit>> r1 = r12.f30033Y0
            boolean r1 = r1.e()
            if (r1 == 0) goto Laf
            F.H<oi.a<kotlin.Unit>> r1 = r12.f30033Y0
            java.lang.Object r1 = r1.b(r3)
            if (r1 == 0) goto Laf
            F.H<oi.a<kotlin.Unit>> r1 = r12.f30033Y0
            int r1 = r1.f3527b
            r4 = r3
        L86:
            if (r4 >= r1) goto La9
            F.H<oi.a<kotlin.Unit>> r5 = r12.f30033Y0
            java.lang.Object r5 = r5.b(r4)
            oi.a r5 = (p308oi.a) r5
            F.H<oi.a<kotlin.Unit>> r6 = r12.f30033Y0
            if (r4 < 0) goto La5
            int r7 = r6.f3527b
            if (r4 >= r7) goto La5
            java.lang.Object[] r6 = r6.f3526a
            r7 = r6[r4]
            r6[r4] = r2
            if (r5 == 0) goto La3
            r5.invoke()
        La3:
            int r4 = r4 + r0
            goto L86
        La5:
            r6.f(r4)
            throw r2
        La9:
            F.H<oi.a<kotlin.Unit>> r4 = r12.f30033Y0
            r4.m(r3, r1)
            goto L71
        Laf:
            return
    }

    public final void C(p291o1.E r4) {
            r3 = this;
            androidx.compose.ui.platform.b r0 = r3.f30045d0
            r1 = 1
            r0.f30118a0 = r1
            boolean r2 = r0.v()
            if (r2 != 0) goto Lc
            goto Lf
        Lc:
            r0.w(r4)
        Lf:
            Q0.a r3 = r3.f30048e0
            r3.f15592g = r1
            boolean r4 = r3.e()
            if (r4 == 0) goto L20
            Pj.c r3 = r3.f15593h
            kotlin.Unit r4 = kotlin.Unit.f62964a
            r3.e(r4)
        L20:
            return
    }

    public final void D(p291o1.E r5, boolean r6, boolean r7, boolean r8) {
            r4 = this;
            o1.S r0 = r4.f30082y0
            if (r6 == 0) goto L9e
            r0.getClass()
            o1.E r6 = r5.f66495j
            if (r6 == 0) goto Lc
            goto L11
        Lc:
            java.lang.String r6 = "Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope"
            p234l1.a.b(r6)
        L11:
            o1.J r6 = r5.f66496j0
            o1.E$d r1 = r6.f66532d
            int[] r2 = o1.S.b.f66620a
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 1
            if (r1 == r2) goto La9
            r3 = 2
            if (r1 == r3) goto L93
            r3 = 3
            if (r1 == r3) goto L93
            r3 = 4
            if (r1 == r3) goto L93
            r3 = 5
            if (r1 != r3) goto L8d
            boolean r1 = r6.f66533e
            if (r1 == 0) goto L34
            if (r7 != 0) goto L34
            goto La9
        L34:
            r6.f66533e = r2
            o1.T r6 = r6.f66543p
            r6.f66629X = r2
            boolean r6 = r5.f66507t0
            if (r6 == 0) goto L3f
            goto La9
        L3f:
            java.lang.Boolean r6 = r5.S()
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
            o1.o r7 = r0.f66609b
            if (r6 != 0) goto L53
            boolean r6 = p291o1.S.h(r5)
            if (r6 == 0) goto L5f
        L53:
            o1.E r6 = r5.H()
            if (r6 == 0) goto L7e
            o1.J r6 = r6.f66496j0
            boolean r6 = r6.f66533e
            if (r6 != r2) goto L7e
        L5f:
            boolean r6 = r5.h()
            if (r6 != 0) goto L6b
            boolean r6 = p291o1.S.i(r5)
            if (r6 == 0) goto L83
        L6b:
            o1.E r6 = r5.H()
            if (r6 == 0) goto L78
            boolean r6 = r6.D()
            if (r6 != r2) goto L78
            goto L83
        L78:
            o1.y r6 = p291o1.EnumC5589y.Measurement
            r7.a(r5, r6)
            goto L83
        L7e:
            o1.y r6 = p291o1.EnumC5589y.LookaheadMeasurement
            r7.a(r5, r6)
        L83:
            boolean r6 = r0.f66611d
            if (r6 != 0) goto La9
            if (r8 == 0) goto La9
            r4.L(r5)
            return
        L8d:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
        L93:
            o1.S$a r4 = new o1.S$a
            r4.<init>(r5, r2, r7)
            B0.c<o1.S$a> r5 = r0.f66615h
            r5.e(r4)
            return
        L9e:
            boolean r6 = r0.p(r5, r7)
            if (r6 == 0) goto La9
            if (r8 == 0) goto La9
            r4.L(r5)
        La9:
            return
    }

    public final void E(p291o1.E r9, boolean r10, boolean r11) {
            r8 = this;
            r0 = 0
            r1 = 5
            r2 = 4
            r3 = 3
            r4 = 2
            o1.S r5 = r8.f30082y0
            r6 = 1
            if (r10 == 0) goto L97
            r5.getClass()
            o1.J r10 = r9.f66496j0
            o1.E$d r10 = r10.f66532d
            int[] r7 = o1.S.b.f66620a
            int r10 = r10.ordinal()
            r10 = r7[r10]
            if (r10 == r6) goto L119
            if (r10 == r4) goto L2a
            if (r10 == r3) goto L119
            if (r10 == r2) goto L2a
            if (r10 != r1) goto L24
            goto L2a
        L24:
            ai.n r8 = new ai.n
            r8.<init>()
            throw r8
        L2a:
            o1.J r10 = r9.f66496j0
            boolean r1 = r10.f66533e
            if (r1 != 0) goto L34
            boolean r1 = r10.f66534f
            if (r1 == 0) goto L38
        L34:
            if (r11 != 0) goto L38
            goto L119
        L38:
            r10.f66534f = r6
            r10.f66535g = r6
            o1.T r10 = r10.f66543p
            r10.f66630Y = r6
            r10.f66631Z = r6
            boolean r10 = r9.f66507t0
            if (r10 == 0) goto L48
            goto L119
        L48:
            o1.E r10 = r9.H()
            java.lang.Boolean r11 = r9.S()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r11 = kotlin.jvm.internal.l.c(r11, r1)
            o1.o r1 = r5.f66609b
            if (r11 == 0) goto L72
            if (r10 == 0) goto L63
            o1.J r11 = r10.f66496j0
            boolean r11 = r11.f66533e
            if (r11 != r6) goto L63
            goto L72
        L63:
            if (r10 == 0) goto L6c
            o1.J r11 = r10.f66496j0
            boolean r11 = r11.f66534f
            if (r11 != r6) goto L6c
            goto L72
        L6c:
            o1.y r10 = p291o1.EnumC5589y.LookaheadPlacement
            r1.a(r9, r10)
            goto L8f
        L72:
            boolean r11 = r9.h()
            if (r11 == 0) goto L8f
            if (r10 == 0) goto L81
            boolean r11 = r10.C()
            if (r11 != r6) goto L81
            goto L8f
        L81:
            if (r10 == 0) goto L8a
            boolean r10 = r10.D()
            if (r10 != r6) goto L8a
            goto L8f
        L8a:
            o1.y r10 = p291o1.EnumC5589y.Placement
            r1.a(r9, r10)
        L8f:
            boolean r9 = r5.f66611d
            if (r9 != 0) goto L119
            r8.L(r0)
            return
        L97:
            r5.getClass()
            o1.J r10 = r9.f66496j0
            o1.E$d r10 = r10.f66532d
            int[] r7 = o1.S.b.f66620a
            int r10 = r10.ordinal()
            r10 = r7[r10]
            if (r10 == r6) goto L119
            if (r10 == r4) goto L119
            if (r10 == r3) goto L119
            if (r10 == r2) goto L119
            if (r10 != r1) goto L113
            o1.E r10 = r9.H()
            if (r10 == 0) goto Lbf
            boolean r1 = r10.h()
            if (r1 == 0) goto Lbd
            goto Lbf
        Lbd:
            r1 = 0
            goto Lc0
        Lbf:
            r1 = r6
        Lc0:
            o1.J r2 = r9.f66496j0
            if (r11 != 0) goto Le1
            boolean r11 = r9.D()
            if (r11 != 0) goto L119
            boolean r11 = r9.C()
            if (r11 == 0) goto Le1
            boolean r11 = r9.h()
            if (r11 != r1) goto Le1
            boolean r11 = r9.h()
            o1.T r3 = r2.f66543p
            boolean r3 = r3.f66628W
            if (r11 != r3) goto Le1
            goto L119
        Le1:
            o1.T r11 = r2.f66543p
            r11.f66630Y = r6
            r11.f66631Z = r6
            boolean r2 = r9.f66507t0
            if (r2 == 0) goto Lec
            goto L119
        Lec:
            boolean r11 = r11.f66628W
            if (r11 == 0) goto L119
            if (r1 == 0) goto L119
            if (r10 == 0) goto Lfb
            boolean r11 = r10.C()
            if (r11 != r6) goto Lfb
            goto L10b
        Lfb:
            if (r10 == 0) goto L104
            boolean r10 = r10.D()
            if (r10 != r6) goto L104
            goto L10b
        L104:
            o1.o r10 = r5.f66609b
            o1.y r11 = p291o1.EnumC5589y.Placement
            r10.a(r9, r11)
        L10b:
            boolean r9 = r5.f66611d
            if (r9 != 0) goto L119
            r8.L(r0)
            return
        L113:
            ai.n r8 = new ai.n
            r8.<init>()
            throw r8
        L119:
            return
    }

    public final void F() {
            r3 = this;
            androidx.compose.ui.platform.b r0 = r3.f30045d0
            r1 = 1
            r0.f30118a0 = r1
            boolean r2 = r0.v()
            if (r2 == 0) goto L18
            boolean r2 = r0.f30136l0
            if (r2 != 0) goto L18
            r0.f30136l0 = r1
            android.os.Handler r2 = r0.f30134k
            U1.r r0 = r0.f30138n0
            r2.post(r0)
        L18:
            Q0.a r3 = r3.f30048e0
            r3.f15592g = r1
            boolean r0 = r3.e()
            if (r0 == 0) goto L2f
            boolean r0 = r3.f15584H
            if (r0 != 0) goto L2f
            r3.f15584H = r1
            android.os.Handler r0 = r3.f15594j
            J4.c r3 = r3.f15585L
            r0.post(r3)
        L2f:
            return
    }

    public final void G() {
            r6 = this;
            boolean r0 = r6.f30006F0
            if (r0 != 0) goto L5e
            long r0 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
            long r2 = r6.f30005E0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L5e
            r6.f30005E0 = r0
            p1.c0 r0 = r6.f30055g1
            float[] r1 = r6.f30003C0
            r0.a(r6, r1)
            float[] r0 = r6.f30004D0
            H1.n.f(r1, r0)
            android.view.ViewParent r0 = r6.getParent()
            r1 = r6
        L21:
            boolean r2 = r0 instanceof android.view.ViewGroup
            if (r2 == 0) goto L30
            r1 = r0
            android.view.View r1 = (android.view.View) r1
            r0 = r1
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            android.view.ViewParent r0 = r0.getParent()
            goto L21
        L30:
            int[] r0 = r6.f30001A0
            r1.getLocationOnScreen(r0)
            r2 = 0
            r3 = r0[r2]
            float r3 = (float) r3
            r4 = 1
            r5 = r0[r4]
            float r5 = (float) r5
            r1.getLocationInWindow(r0)
            r1 = r0[r2]
            float r1 = (float) r1
            r0 = r0[r4]
            float r0 = (float) r0
            float r3 = r3 - r1
            float r5 = r5 - r0
            int r0 = java.lang.Float.floatToRawIntBits(r3)
            long r0 = (long) r0
            int r2 = java.lang.Float.floatToRawIntBits(r5)
            long r2 = (long) r2
            r4 = 32
            long r0 = r0 << r4
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            long r0 = r0 | r2
            r6.f30007G0 = r0
        L5e:
            return
    }

    public final void H(android.view.MotionEvent r10) {
            r9 = this;
            long r0 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
            r9.f30005E0 = r0
            p1.c0 r0 = r9.f30055g1
            float[] r1 = r9.f30003C0
            r0.a(r9, r1)
            float[] r0 = r9.f30004D0
            H1.n.f(r1, r0)
            float r0 = r10.getX()
            float r2 = r10.getY()
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r3 = (long) r0
            int r0 = java.lang.Float.floatToRawIntBits(r2)
            long r5 = (long) r0
            r0 = 32
            long r2 = r3 << r0
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r5 & r7
            long r2 = r2 | r4
            long r1 = V0.T.b(r2, r1)
            float r3 = r10.getRawX()
            long r4 = r1 >> r0
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            float r3 = r3 - r4
            float r10 = r10.getRawY()
            long r1 = r1 & r7
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            float r10 = r10 - r1
            int r1 = java.lang.Float.floatToRawIntBits(r3)
            long r1 = (long) r1
            int r10 = java.lang.Float.floatToRawIntBits(r10)
            long r3 = (long) r10
            long r0 = r1 << r0
            long r2 = r3 & r7
            long r0 = r0 | r2
            r9.f30007G0 = r0
            return
    }

    public final void I(p308oi.a<kotlin.Unit> r2) {
            r1 = this;
            F.H<oi.a<kotlin.Unit>> r1 = r1.f30033Y0
            int r0 = r1.c(r2)
            if (r0 < 0) goto L9
            return
        L9:
            r1.g(r2)
            return
    }

    public final void J(p291o1.E r3) {
            r2 = this;
            o1.S r0 = r2.f30082y0
            V.P r0 = r0.f66612e
            r0.getClass()
            int r1 = r3.f66506s0
            if (r1 <= 0) goto L15
            java.lang.Object r0 = r0.f23050a
            B0.c r0 = (B0.c) r0
            r0.e(r3)
            r0 = 1
            r3.f66505r0 = r0
        L15:
            r3 = 0
            r2.L(r3)
            return
    }

    public final boolean K() {
            r2 = this;
            boolean r0 = r2.isFocused()
            if (r0 == 0) goto L8
            r2 = 1
            return r2
        L8:
            r0 = 130(0x82, float:1.82E-43)
            r1 = 0
            boolean r2 = super.requestFocus(r0, r1)
            return r2
    }

    public final void L(p291o1.E r4) {
            r3 = this;
            boolean r0 = r3.isLayoutRequested()
            if (r0 != 0) goto L58
            boolean r0 = r3.isAttachedToWindow()
            if (r0 == 0) goto L58
            if (r4 == 0) goto L44
        Le:
            if (r4 == 0) goto L3a
            o1.E$f r0 = r4.E()
            o1.E$f r1 = o1.E.f.InMeasureBlock
            if (r0 != r1) goto L3a
            boolean r0 = r3.f30080x0
            if (r0 != 0) goto L35
            o1.E r0 = r4.H()
            if (r0 == 0) goto L3a
            o1.b0 r0 = r0.f66494i0
            o1.v r0 = r0.f66677c
            long r0 = r0.f65022d
            boolean r2 = O1.a.f(r0)
            if (r2 == 0) goto L35
            boolean r0 = O1.a.e(r0)
            if (r0 == 0) goto L35
            goto L3a
        L35:
            o1.E r4 = r4.H()
            goto Le
        L3a:
            o1.E r0 = r3.getRoot()
            if (r4 != r0) goto L44
            r3.requestLayout()
            return
        L44:
            int r4 = r3.getWidth()
            if (r4 == 0) goto L55
            int r4 = r3.getHeight()
            if (r4 != 0) goto L51
            goto L55
        L51:
            r3.invalidate()
            return
        L55:
            r3.requestLayout()
        L58:
            return
    }

    public final long M(long r7) {
            r6 = this;
            r6.G()
            r0 = 32
            long r1 = r7 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            long r2 = r6.f30007G0
            long r2 = r2 >> r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r1 = r1 - r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r2
            int r7 = (int) r7
            float r7 = java.lang.Float.intBitsToFloat(r7)
            long r4 = r6.f30007G0
            long r4 = r4 & r2
            int r8 = (int) r4
            float r8 = java.lang.Float.intBitsToFloat(r8)
            float r7 = r7 - r8
            int r8 = java.lang.Float.floatToRawIntBits(r1)
            long r4 = (long) r8
            int r7 = java.lang.Float.floatToRawIntBits(r7)
            long r7 = (long) r7
            long r0 = r4 << r0
            long r7 = r7 & r2
            long r7 = r7 | r0
            float[] r6 = r6.f30004D0
            long r6 = V0.T.b(r7, r6)
            return r6
    }

    public final int N(android.view.MotionEvent r11) {
            r10 = this;
            boolean r0 = r10.f30058h1
            r1 = 0
            if (r0 == 0) goto L1a
            r10.f30058h1 = r1
            int r0 = r11.getMetaState()
            p1.J0 r2 = r10.f30015M
            r2.getClass()
            z0.C0 r2 = p312p1.s1.f68030a
            i1.H r3 = new i1.H
            r3.<init>(r0)
            r2.setValue(r3)
        L1a:
            i1.l r0 = r10.f30068m0
            i1.z r2 = r0.c(r11, r10)
            int r3 = r11.getActionMasked()
            i1.B r4 = r10.f30069n0
            if (r2 == 0) goto L79
            java.util.ArrayList r1 = r2.f59549a
            int r5 = r1.size()
            int r5 = r5 + (-1)
            r6 = 0
            r7 = 5
            if (r5 < 0) goto L4a
        L34:
            int r8 = r5 + (-1)
            java.lang.Object r5 = r1.get(r5)
            r9 = r5
            i1.A r9 = (p173i1.A) r9
            boolean r9 = r9.f59412e
            if (r9 == 0) goto L45
            if (r3 == 0) goto L4b
            if (r3 == r7) goto L4b
        L45:
            if (r8 >= 0) goto L48
            goto L4a
        L48:
            r5 = r8
            goto L34
        L4a:
            r5 = r6
        L4b:
            i1.A r5 = (p173i1.A) r5
            if (r5 == 0) goto L53
            long r8 = r5.f59411d
            r10.f30035a = r8
        L53:
            boolean r1 = r10.t(r11)
            int r10 = r4.a(r2, r10, r1)
            r2.f59550b = r6
            if (r3 == 0) goto L61
            if (r3 != r7) goto L65
        L61:
            r1 = r10 & 1
            if (r1 == 0) goto L66
        L65:
            return r10
        L66:
            int r1 = r11.getActionIndex()
            int r11 = r11.getPointerId(r1)
            android.util.SparseBooleanArray r1 = r0.f59502c
            r1.delete(r11)
            android.util.SparseLongArray r0 = r0.f59501b
            r0.delete(r11)
            return r10
        L79:
            boolean r10 = r4.f59423e
            if (r10 != 0) goto L89
            i1.y r10 = r4.f59421c
            F.u<i1.y$a> r10 = r10.f59545a
            r10.a()
            i1.f r10 = r4.f59420b
            r10.c()
        L89:
            return r1
    }

    public final void O(android.view.MotionEvent r19, int r20, long r21, boolean r23) {
            r18 = this;
            r0 = r18
            r1 = r19
            r5 = r20
            int r2 = r1.getActionMasked()
            r3 = 1
            r4 = -1
            r6 = 0
            if (r2 == r3) goto L18
            r7 = 6
            if (r2 == r7) goto L13
            goto L21
        L13:
            int r4 = r1.getActionIndex()
            goto L21
        L18:
            r2 = 9
            if (r5 == r2) goto L21
            r2 = 10
            if (r5 == r2) goto L21
            r4 = r6
        L21:
            int r2 = r1.getPointerCount()
            if (r4 < 0) goto L29
            r7 = r3
            goto L2a
        L29:
            r7 = r6
        L2a:
            int r2 = r2 - r7
            if (r2 != 0) goto L2e
            return
        L2e:
            android.view.MotionEvent$PointerProperties[] r7 = new android.view.MotionEvent.PointerProperties[r2]
            r8 = r6
        L31:
            if (r8 >= r2) goto L3d
            android.view.MotionEvent$PointerProperties r9 = new android.view.MotionEvent$PointerProperties
            r9.<init>()
            r7[r8] = r9
            int r8 = r8 + 1
            goto L31
        L3d:
            android.view.MotionEvent$PointerCoords[] r8 = new android.view.MotionEvent.PointerCoords[r2]
            r9 = r6
        L40:
            if (r9 >= r2) goto L4c
            android.view.MotionEvent$PointerCoords r10 = new android.view.MotionEvent$PointerCoords
            r10.<init>()
            r8[r9] = r10
            int r9 = r9 + 1
            goto L40
        L4c:
            r9 = r6
        L4d:
            if (r9 >= r2) goto L97
            if (r4 < 0) goto L56
            if (r9 >= r4) goto L54
            goto L56
        L54:
            r10 = r3
            goto L57
        L56:
            r10 = r6
        L57:
            int r10 = r10 + r9
            r11 = r7[r9]
            r1.getPointerProperties(r10, r11)
            r11 = r8[r9]
            r1.getPointerCoords(r10, r11)
            float r10 = r11.x
            float r12 = r11.y
            int r10 = java.lang.Float.floatToRawIntBits(r10)
            long r13 = (long) r10
            int r10 = java.lang.Float.floatToRawIntBits(r12)
            r15 = r4
            long r3 = (long) r10
            r10 = 32
            long r13 = r13 << r10
            r16 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r16
            long r3 = r3 | r13
            long r3 = r0.w(r3)
            long r13 = r3 >> r10
            int r10 = (int) r13
            float r10 = java.lang.Float.intBitsToFloat(r10)
            r11.x = r10
            long r3 = r3 & r16
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            r11.y = r3
            int r9 = r9 + 1
            r4 = r15
            r3 = 1
            goto L4d
        L97:
            if (r23 == 0) goto L9b
        L99:
            r10 = r6
            goto La0
        L9b:
            int r6 = r1.getButtonState()
            goto L99
        La0:
            long r3 = r1.getDownTime()
            long r13 = r1.getEventTime()
            int r3 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r3 != 0) goto Laf
            r3 = r21
            goto Lb3
        Laf:
            long r3 = r1.getDownTime()
        Lb3:
            int r9 = r1.getMetaState()
            float r11 = r1.getXPrecision()
            r6 = 1
            float r12 = r1.getYPrecision()
            int r13 = r1.getDeviceId()
            int r14 = r1.getEdgeFlags()
            int r15 = r1.getSource()
            int r16 = r1.getFlags()
            r6 = r2
            r1 = r3
            r3 = r21
            android.view.MotionEvent r1 = android.view.MotionEvent.obtain(r1, r3, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            i1.l r2 = r0.f30068m0
            i1.z r2 = r2.c(r1, r0)
            kotlin.jvm.internal.l.d(r2)
            i1.B r3 = r0.f30069n0
            r12 = 1
            r3.a(r2, r0, r12)
            r1.recycle()
            return
    }

    public final void P(android.content.res.Configuration r5) {
            r4 = this;
            android.content.res.Configuration r0 = r4.getConfiguration()
            boolean r1 = kotlin.jvm.internal.l.c(r0, r5)
            if (r1 != 0) goto L64
            android.content.res.Configuration r1 = new android.content.res.Configuration
            r1.<init>(r5)
            r4.setConfiguration(r1)
            float r1 = r0.fontScale
            float r2 = r5.fontScale
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L20
            int r1 = r0.densityDpi
            int r2 = r5.densityDpi
            if (r1 == r2) goto L2b
        L20:
            android.content.Context r1 = r4.getContext()
            O1.e r1 = Nj.C1727u0.b(r1)
            r4.setDensity(r1)
        L2b:
            p1.E$a r1 = p312p1.E.f67786a
            int r1 = r0.diff(r5)
            r2 = -1342235264(0xffffffffafff1d80, float:-4.640519E-10)
            r1 = r1 & r2
            if (r1 == 0) goto L44
            p1.J0 r1 = r4.f30015M
            z0.C0 r1 = r1.f67811b
            if (r1 == 0) goto L44
            p1.q0 r2 = p312p1.Y.a(r4)
            r1.setValue(r2)
        L44:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 0
            r3 = 31
            if (r1 < r3) goto L50
            int r0 = p312p1.C5666k.a(r0)
            goto L51
        L50:
            r0 = r2
        L51:
            if (r1 < r3) goto L57
            int r2 = p312p1.C5666k.a(r5)
        L57:
            if (r0 == r2) goto L64
            android.content.Context r5 = r4.getContext()
            D1.i r5 = D1.k.a(r5)
            r4.setFontFamilyResolver(r5)
        L64:
            return
    }

    public final void Q() {
            r20 = this;
            r0 = r20
            int[] r1 = r0.f30001A0
            r0.getLocationOnScreen(r1)
            long r2 = r0.f30083z0
            r4 = 32
            long r5 = r2 >> r4
            int r5 = (int) r5
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r6
            int r2 = (int) r2
            r3 = 0
            r8 = r1[r3]
            r9 = 1
            if (r5 != r8) goto L27
            r10 = r1[r9]
            if (r2 != r10) goto L27
            long r10 = r0.f30005E0
            r12 = 0
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L44
        L27:
            r1 = r1[r9]
            long r10 = (long) r8
            long r10 = r10 << r4
            long r12 = (long) r1
            long r12 = r12 & r6
            long r10 = r10 | r12
            r0.f30083z0 = r10
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r5 == r1) goto L44
            if (r2 == r1) goto L44
            o1.E r1 = r0.getRoot()
            o1.J r1 = r1.f66496j0
            o1.T r1 = r1.f66543p
            r1.n0()
            r1 = r9
            goto L45
        L44:
            r1 = r3
        L45:
            r0.G()
            android.view.View r2 = r0.f30063j1
            if (r2 != 0) goto L52
            android.view.View r2 = r0.getRootView()
            r0.f30063j1 = r2
        L52:
            x1.d r5 = r0.getRectManager()
            long r10 = r0.f30083z0
            long r12 = r0.f30007G0
            long r12 = E1.M.s(r12)
            int r8 = r2.getWidth()
            int r2 = r2.getHeight()
            r5.getClass()
            float[] r14 = r0.f30003C0
            int r15 = r14.length
            r16 = r3
            r3 = 16
            r17 = 2
            if (r15 >= r3) goto L78
            r3 = r16
            goto Le5
        L78:
            r3 = r14[r16]
            r15 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            r18 = 0
            if (r3 != 0) goto Lbd
            r3 = r14[r9]
            int r3 = (r3 > r18 ? 1 : (r3 == r18 ? 0 : -1))
            if (r3 != 0) goto Lbd
            r3 = r14[r17]
            int r3 = (r3 > r18 ? 1 : (r3 == r18 ? 0 : -1))
            if (r3 != 0) goto Lbd
            r3 = 4
            r3 = r14[r3]
            int r3 = (r3 > r18 ? 1 : (r3 == r18 ? 0 : -1))
            if (r3 != 0) goto Lbd
            r3 = 5
            r3 = r14[r3]
            int r3 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            if (r3 != 0) goto Lbd
            r3 = 6
            r3 = r14[r3]
            int r3 = (r3 > r18 ? 1 : (r3 == r18 ? 0 : -1))
            if (r3 != 0) goto Lbd
            r3 = 8
            r3 = r14[r3]
            int r3 = (r3 > r18 ? 1 : (r3 == r18 ? 0 : -1))
            if (r3 != 0) goto Lbd
            r3 = 9
            r3 = r14[r3]
            int r3 = (r3 > r18 ? 1 : (r3 == r18 ? 0 : -1))
            if (r3 != 0) goto Lbd
            r3 = 10
            r3 = r14[r3]
            int r3 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            if (r3 != 0) goto Lbd
            r3 = r9
            goto Lbf
        Lbd:
            r3 = r16
        Lbf:
            r19 = 12
            r19 = r14[r19]
            int r19 = (r19 > r18 ? 1 : (r19 == r18 ? 0 : -1))
            if (r19 != 0) goto Le1
            r19 = 13
            r19 = r14[r19]
            int r19 = (r19 > r18 ? 1 : (r19 == r18 ? 0 : -1))
            if (r19 != 0) goto Le1
            r19 = 14
            r19 = r14[r19]
            int r18 = (r19 > r18 ? 1 : (r19 == r18 ? 0 : -1))
            if (r18 != 0) goto Le1
            r18 = 15
            r18 = r14[r18]
            int r15 = (r18 > r15 ? 1 : (r18 == r15 ? 0 : -1))
            if (r15 != 0) goto Le1
            r15 = r9
            goto Le3
        Le1:
            r15 = r16
        Le3:
            int r3 = r3 << r9
            r3 = r3 | r15
        Le5:
            r3 = r3 & 2
            if (r3 != 0) goto Lea
            goto Leb
        Lea:
            r14 = 0
        Leb:
            x1.f r3 = r5.f82751b
            r17 = r6
            long r6 = r3.f82770d
            boolean r6 = O1.j.b(r12, r6)
            if (r6 != 0) goto Lfb
            r3.f82770d = r12
            r6 = r9
            goto Lfd
        Lfb:
            r6 = r16
        Lfd:
            long r12 = r3.f82771e
            boolean r7 = O1.j.b(r10, r12)
            if (r7 != 0) goto L108
            r3.f82771e = r10
            r6 = r9
        L108:
            if (r14 == 0) goto L10d
            r3.f82773g = r14
            r6 = r9
        L10d:
            long r7 = (long) r8
            long r7 = r7 << r4
            long r10 = (long) r2
            long r10 = r10 & r17
            long r7 = r7 | r10
            long r10 = r3.f82772f
            int r2 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r2 == 0) goto L11c
            r3.f82772f = r7
            r6 = r9
        L11c:
            if (r6 != 0) goto L126
            boolean r2 = r5.f82754e
            if (r2 == 0) goto L123
            goto L126
        L123:
            r3 = r16
            goto L127
        L126:
            r3 = r9
        L127:
            r5.f82754e = r3
            o1.S r2 = r0.f30082y0
            r2.a(r1)
            x1.d r0 = r0.getRectManager()
            r0.a()
            return
    }

    public final void R(float r3) {
            r2 = this;
            boolean r0 = r2.f30079x
            if (r0 == 0) goto L2e
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto L1a
            float r0 = r2.f30034Z0
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L17
            float r0 = r2.f30034Z0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L2e
        L17:
            r2.f30034Z0 = r3
            return
        L1a:
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto L2e
            float r0 = r2.f30037a1
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L2c
            float r0 = r2.f30037a1
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto L2e
        L2c:
            r2.f30037a1 = r3
        L2e:
            return
    }

    @Override // T0.InterfaceC2346n
    public final void a(T0.I r13, T0.J r14) {
            r12 = this;
            if (r13 == 0) goto L133
            O0.i$c r12 = r13.g()
            boolean r12 = r12.f14366H
            java.lang.String r0 = "visitAncestors called on an unattached node"
            if (r12 != 0) goto Lf
            p234l1.a.b(r0)
        Lf:
            O0.i$c r12 = r13.g()
            o1.E r13 = p291o1.C5571k.g(r13)
            r1 = 0
            r2 = r1
        L19:
            r3 = 1
            r4 = 16
            r5 = 2097152(0x200000, float:2.938736E-39)
            r6 = 0
            if (r13 == 0) goto L8f
            o1.b0 r7 = r13.f66494i0
            O0.i$c r7 = r7.f66680f
            int r7 = r7.f14370d
            r7 = r7 & r5
            if (r7 == 0) goto L80
        L2a:
            if (r12 == 0) goto L80
            int r7 = r12.f14369c
            r7 = r7 & r5
            if (r7 == 0) goto L7d
            r7 = r12
            r8 = r1
        L33:
            if (r7 == 0) goto L7d
            boolean r9 = r7 instanceof p112f1.d
            if (r9 == 0) goto L44
            if (r2 != 0) goto L40
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L40:
            r2.add(r7)
            goto L78
        L44:
            int r9 = r7.f14369c
            r9 = r9 & r5
            if (r9 == 0) goto L78
            boolean r9 = r7 instanceof p291o1.AbstractC5575m
            if (r9 == 0) goto L78
            r9 = r7
            o1.m r9 = (p291o1.AbstractC5575m) r9
            O0.i$c r9 = r9.f66782M
            r10 = r6
        L53:
            if (r9 == 0) goto L75
            int r11 = r9.f14369c
            r11 = r11 & r5
            if (r11 == 0) goto L72
            int r10 = r10 + 1
            if (r10 != r3) goto L60
            r7 = r9
            goto L72
        L60:
            if (r8 != 0) goto L69
            B0.c r8 = new B0.c
            O0.i$c[] r11 = new O0.i.c[r4]
            r8.<init>(r6, r11)
        L69:
            if (r7 == 0) goto L6f
            r8.e(r7)
            r7 = r1
        L6f:
            r8.e(r9)
        L72:
            O0.i$c r9 = r9.f14372f
            goto L53
        L75:
            if (r10 != r3) goto L78
            goto L33
        L78:
            O0.i$c r7 = p291o1.C5571k.b(r8)
            goto L33
        L7d:
            O0.i$c r12 = r12.f14371e
            goto L2a
        L80:
            o1.E r13 = r13.H()
            if (r13 == 0) goto L8d
            o1.b0 r12 = r13.f66494i0
            if (r12 == 0) goto L8d
            o1.I0 r12 = r12.f66679e
            goto L19
        L8d:
            r12 = r1
            goto L19
        L8f:
            if (r2 != 0) goto L93
            goto L133
        L93:
            if (r14 == 0) goto L116
            O0.i$c r12 = r14.f14367a
            boolean r12 = r12.f14366H
            if (r12 != 0) goto L9e
            p234l1.a.b(r0)
        L9e:
            O0.i$c r12 = r14.f14367a
            o1.E r13 = p291o1.C5571k.g(r14)
            r14 = r1
        La5:
            if (r13 == 0) goto L115
            o1.b0 r0 = r13.f66494i0
            O0.i$c r0 = r0.f66680f
            int r0 = r0.f14370d
            r0 = r0 & r5
            if (r0 == 0) goto L106
        Lb0:
            if (r12 == 0) goto L106
            int r0 = r12.f14369c
            r0 = r0 & r5
            if (r0 == 0) goto L103
            r0 = r12
            r7 = r1
        Lb9:
            if (r0 == 0) goto L103
            boolean r8 = r0 instanceof p112f1.d
            if (r8 == 0) goto Lca
            if (r14 != 0) goto Lc6
            java.util.LinkedHashSet r14 = new java.util.LinkedHashSet
            r14.<init>()
        Lc6:
            r14.add(r0)
            goto Lfe
        Lca:
            int r8 = r0.f14369c
            r8 = r8 & r5
            if (r8 == 0) goto Lfe
            boolean r8 = r0 instanceof p291o1.AbstractC5575m
            if (r8 == 0) goto Lfe
            r8 = r0
            o1.m r8 = (p291o1.AbstractC5575m) r8
            O0.i$c r8 = r8.f66782M
            r9 = r6
        Ld9:
            if (r8 == 0) goto Lfb
            int r10 = r8.f14369c
            r10 = r10 & r5
            if (r10 == 0) goto Lf8
            int r9 = r9 + 1
            if (r9 != r3) goto Le6
            r0 = r8
            goto Lf8
        Le6:
            if (r7 != 0) goto Lef
            B0.c r7 = new B0.c
            O0.i$c[] r10 = new O0.i.c[r4]
            r7.<init>(r6, r10)
        Lef:
            if (r0 == 0) goto Lf5
            r7.e(r0)
            r0 = r1
        Lf5:
            r7.e(r8)
        Lf8:
            O0.i$c r8 = r8.f14372f
            goto Ld9
        Lfb:
            if (r9 != r3) goto Lfe
            goto Lb9
        Lfe:
            O0.i$c r0 = p291o1.C5571k.b(r7)
            goto Lb9
        L103:
            O0.i$c r12 = r12.f14371e
            goto Lb0
        L106:
            o1.E r13 = r13.H()
            if (r13 == 0) goto L113
            o1.b0 r12 = r13.f66494i0
            if (r12 == 0) goto L113
            o1.I0 r12 = r12.f66679e
            goto La5
        L113:
            r12 = r1
            goto La5
        L115:
            r1 = r14
        L116:
            int r12 = r2.size()
            r13 = r6
        L11b:
            if (r13 >= r12) goto L133
            java.lang.Object r14 = r2.get(r13)
            f1.d r14 = (p112f1.d) r14
            if (r1 == 0) goto L12a
            boolean r0 = r1.contains(r14)
            goto L12b
        L12a:
            r0 = r6
        L12b:
            if (r0 != 0) goto L130
            r14.C1()
        L130:
            int r13 = r13 + 1
            goto L11b
        L133:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(java.util.ArrayList<android.view.View> r2, int r3, int r4) {
            r1 = this;
            T0.r r0 = r1.getFocusOwner()
            boolean r0 = r0.o()
            if (r0 == 0) goto L1c
            super.addFocusables(r2, r3, r4)
            T0.r r3 = r1.getFocusOwner()
            boolean r3 = r3.l()
            if (r3 != 0) goto L1c
            if (r2 == 0) goto L1c
            r2.remove(r1)
        L1c:
            return
    }

    @Override // android.view.ViewGroup
    public final void addView(android.view.View r2) {
            r1 = this;
            r0 = -1
            r1.addView(r2, r0)
            return
    }

    @Override // android.view.ViewGroup
    public final void addView(android.view.View r3, int r4) {
            r2 = this;
            kotlin.jvm.internal.l.d(r3)
            android.view.ViewGroup$LayoutParams r0 = r3.getLayoutParams()
            if (r0 != 0) goto Ld
            android.view.ViewGroup$LayoutParams r0 = r2.generateDefaultLayoutParams()
        Ld:
            r1 = 1
            r2.addViewInLayout(r3, r4, r0, r1)
            return
    }

    @Override // android.view.ViewGroup
    public final void addView(android.view.View r2, int r3, int r4) {
            r1 = this;
            android.view.ViewGroup$LayoutParams r0 = r1.generateDefaultLayoutParams()
            r0.width = r3
            r0.height = r4
            kotlin.Unit r3 = kotlin.Unit.f62964a
            r3 = 1
            r4 = -1
            r1.addViewInLayout(r2, r4, r0, r3)
            return
    }

    @Override // android.view.ViewGroup
    public final void addView(android.view.View r2, int r3, android.view.ViewGroup.LayoutParams r4) {
            r1 = this;
            r0 = 1
            r1.addViewInLayout(r2, r3, r4, r0)
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(android.view.View r3, android.view.ViewGroup.LayoutParams r4) {
            r2 = this;
            r0 = 1
            r1 = -1
            r2.addViewInLayout(r3, r1, r4, r0)
            return
    }

    @Override // android.view.View
    public final void autofill(android.util.SparseArray<android.view.autofill.AutofillValue> r10) {
            r9 = this;
            r0 = 0
            P0.b r1 = r9.f30072q0
            if (r1 == 0) goto L69
            int r2 = r10.size()
            r3 = r0
        La:
            if (r3 >= r2) goto L69
            int r4 = r10.keyAt(r3)
            java.lang.Object r5 = r10.get(r4)
            android.view.autofill.AutofillValue r5 = (android.view.autofill.AutofillValue) r5
            w1.B r6 = r1.f15250b
            F.B r6 = r6.f80047c
            java.lang.Object r4 = r6.b(r4)
            w1.s r4 = (p447w1.InterfaceC6563s) r4
            if (r4 == 0) goto L66
            w1.q r4 = r4.u()
            if (r4 == 0) goto L66
            w1.K<w1.a<oi.l<z1.c, java.lang.Boolean>>> r6 = p447w1.C6561p.f80159g
            java.lang.Object r6 = p447w1.r.a(r4, r6)
            w1.a r6 = (p447w1.C6546a) r6
            if (r6 == 0) goto L4b
            T extends ai.f<? extends java.lang.Boolean> r6 = r6.f80128b
            oi.l r6 = (p308oi.l) r6
            if (r6 == 0) goto L4b
            z1.c r7 = new z1.c
            java.lang.CharSequence r8 = r5.getTextValue()
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            java.lang.Object r6 = r6.invoke(r7)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
        L4b:
            w1.K<w1.a<oi.l<P0.p, java.lang.Boolean>>> r6 = p447w1.C6561p.f80160h
            java.lang.Object r4 = p447w1.r.a(r4, r6)
            w1.a r4 = (p447w1.C6546a) r4
            if (r4 == 0) goto L66
            T extends ai.f<? extends java.lang.Boolean> r4 = r4.f80128b
            oi.l r4 = (p308oi.l) r4
            if (r4 == 0) goto L66
            P0.g r6 = new P0.g
            r6.<init>(r5)
            java.lang.Object r4 = r4.invoke(r6)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
        L66:
            int r3 = r3 + 1
            goto La
        L69:
            P0.a r9 = r9.f30071p0
            if (r9 == 0) goto Lcf
            P0.l r9 = r9.f15246b
            java.util.LinkedHashMap r1 = r9.f15267a
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L78
            goto Lcf
        L78:
            int r1 = r10.size()
        L7c:
            if (r0 >= r1) goto Lcf
            int r2 = r10.keyAt(r0)
            java.lang.Object r3 = r10.get(r2)
            android.view.autofill.AutofillValue r3 = (android.view.autofill.AutofillValue) r3
            boolean r4 = r3.isText()
            if (r4 == 0) goto La2
            java.lang.CharSequence r3 = r3.getTextValue()
            r3.toString()
            java.util.LinkedHashMap r3 = r9.f15267a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r2 = r3.get(r2)
            P0.k r2 = (P0.k) r2
            goto Lb4
        La2:
            boolean r2 = r3.isDate()
            if (r2 != 0) goto Lc7
            boolean r2 = r3.isList()
            if (r2 != 0) goto Lbf
            boolean r2 = r3.isToggle()
            if (r2 != 0) goto Lb7
        Lb4:
            int r0 = r0 + 1
            goto L7c
        Lb7:
            ai.o r9 = new ai.o
            java.lang.String r10 = "An operation is not implemented: b/138604541:  Add onFill() callback for toggle"
            r9.<init>(r10)
            throw r9
        Lbf:
            ai.o r9 = new ai.o
            java.lang.String r10 = "An operation is not implemented: b/138604541: Add onFill() callback for list"
            r9.<init>(r10)
            throw r9
        Lc7:
            ai.o r9 = new ai.o
            java.lang.String r10 = "An operation is not implemented: b/138604541: Add onFill() callback for date"
            r9.<init>(r10)
            throw r9
        Lcf:
            return
    }

    @Override // p291o1.q0
    public final p129fi.a b(p308oi.p r5, p150gi.c r6) {
            r4 = this;
            boolean r0 = r6 instanceof p312p1.r
            if (r0 == 0) goto L13
            r0 = r6
            p1.r r0 = (p312p1.r) r0
            int r1 = r0.f68025c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f68025c = r1
            goto L18
        L13:
            p1.r r0 = new p1.r
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f68023a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f68025c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            p020ai.r.b(r6)
            goto L48
        L2f:
            p020ai.r.b(r6)
            java.util.concurrent.atomic.AtomicReference<O0.l<p1.P>> r6 = r4.f30016M0
            p1.s r2 = new p1.s
            r2.<init>(r4)
            r0.f68025c = r3
            O0.m r4 = new O0.m
            r3 = 0
            r4.<init>(r2, r6, r5, r3)
            java.lang.Object r4 = Nj.H.e(r4, r0)
            if (r4 != r1) goto L48
            return r1
        L48:
            ai.h r4 = new ai.h
            r4.<init>()
            throw r4
    }

    @Override // p173i1.InterfaceC5054k
    public final void c(float[] r22) {
            r21 = this;
            r0 = r21
            r1 = r22
            r0.G()
            float[] r2 = r0.f30003C0
            V0.T.e(r1, r2)
            long r2 = r0.f30007G0
            r4 = 32
            long r2 = r2 >> r4
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            long r3 = r0.f30007G0
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            p1.E$a r4 = p312p1.E.f67786a
            float[] r0 = r0.f30002B0
            V0.T.d(r0)
            V0.T.f(r0, r2, r3)
            r2 = 0
            float r3 = p312p1.E.b(r2, r0, r1, r2)
            r4 = 1
            float r5 = p312p1.E.b(r2, r0, r1, r4)
            r6 = 2
            float r7 = p312p1.E.b(r2, r0, r1, r6)
            r8 = 3
            float r9 = p312p1.E.b(r2, r0, r1, r8)
            float r10 = p312p1.E.b(r4, r0, r1, r2)
            float r11 = p312p1.E.b(r4, r0, r1, r4)
            float r12 = p312p1.E.b(r4, r0, r1, r6)
            float r13 = p312p1.E.b(r4, r0, r1, r8)
            float r14 = p312p1.E.b(r6, r0, r1, r2)
            float r15 = p312p1.E.b(r6, r0, r1, r4)
            float r16 = p312p1.E.b(r6, r0, r1, r6)
            float r17 = p312p1.E.b(r6, r0, r1, r8)
            float r18 = p312p1.E.b(r8, r0, r1, r2)
            float r19 = p312p1.E.b(r8, r0, r1, r4)
            float r20 = p312p1.E.b(r8, r0, r1, r6)
            float r0 = p312p1.E.b(r8, r0, r1, r8)
            r1[r2] = r3
            r1[r4] = r5
            r1[r6] = r7
            r1[r8] = r9
            r2 = 4
            r1[r2] = r10
            r2 = 5
            r1[r2] = r11
            r2 = 6
            r1[r2] = r12
            r2 = 7
            r1[r2] = r13
            r2 = 8
            r1[r2] = r14
            r2 = 9
            r1[r2] = r15
            r2 = 10
            r1[r2] = r16
            r2 = 11
            r1[r2] = r17
            r2 = 12
            r1[r2] = r18
            r2 = 13
            r1[r2] = r19
            r2 = 14
            r1[r2] = r20
            r2 = 15
            r1[r2] = r0
            return
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int r4) {
            r3 = this;
            r0 = 0
            long r1 = r3.f30035a
            androidx.compose.ui.platform.b r3 = r3.f30045d0
            boolean r3 = r3.m(r4, r1, r0)
            return r3
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int r4) {
            r3 = this;
            r0 = 1
            long r1 = r3.f30035a
            androidx.compose.ui.platform.b r3 = r3.f30045d0
            boolean r3 = r3.m(r4, r1, r0)
            return r3
    }

    @Override // p291o1.InterfaceC5580o0
    public final void d(p252m1.T r3) {
            r2 = this;
            bi.l<oi.a<kotlin.Unit>> r0 = r2.f30056h
            boolean r1 = r0.isEmpty()
            r0.addLast(r3)
            if (r1 == 0) goto L1f
            android.os.Handler r3 = r2.getHandler()
            if (r3 == 0) goto L17
            J4.b r2 = r2.f30061j
            r3.postAtFrontOfQueue(r2)
            return
        L17:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "schedule is called when outOfFrameExecutor is not available (view is detached)"
            r2.<init>(r3)
            throw r2
        L1f:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(android.graphics.Canvas r7) {
            r6 = this;
            boolean r0 = r6.isAttachedToWindow()
            if (r0 != 0) goto Ld
            o1.E r0 = r6.getRoot()
            q(r0)
        Ld:
            r0 = 1
            r6.x(r0)
            M0.g r1 = M0.n.j()
            r1.m()
            r6.f30065k0 = r0
            lh.f r0 = r6.f30020Q
            java.lang.Object r1 = r0.f64508a
            V0.b r1 = (V0.C2536b) r1
            android.graphics.Canvas r2 = r1.f23214a
            r1.f23214a = r7
            o1.E r3 = r6.getRoot()
            r4 = 0
            r3.s(r1, r4)
            java.lang.Object r0 = r0.f64508a
            V0.b r0 = (V0.C2536b) r0
            r0.f23214a = r2
            F.H<o1.p0> r0 = r6.f30059i0
            boolean r1 = r0.e()
            r2 = 0
            if (r1 == 0) goto L4c
            int r1 = r0.f3527b
            r3 = r2
        L3e:
            if (r3 >= r1) goto L4c
            java.lang.Object r5 = r0.b(r3)
            o1.p0 r5 = (p291o1.p0) r5
            r5.k()
            int r3 = r3 + 1
            goto L3e
        L4c:
            boolean r1 = p312p1.q1.f68016j
            if (r1 == 0) goto L5e
            int r1 = r7.save()
            r3 = 0
            r7.clipRect(r3, r3, r3, r3)
            super.dispatchDraw(r7)
            r7.restoreToCount(r1)
        L5e:
            r0.j()
            r6.f30065k0 = r2
            F.H<o1.p0> r1 = r6.f30062j0
            if (r1 == 0) goto L6d
            r0.h(r1)
            r1.j()
        L6d:
            boolean r0 = r6.f30079x
            if (r0 == 0) goto L9e
            float r0 = r6.f30034Z0
            p312p1.C5644a0.a(r6, r0)
            android.view.View r0 = r6.l
            if (r0 == 0) goto L98
            float r1 = r6.f30037a1
            p312p1.C5644a0.a(r0, r1)
            float r1 = r6.f30037a1
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L91
            r0.invalidate()
            long r1 = r6.getDrawingTime()
            r6.drawChild(r7, r0, r1)
        L91:
            r7 = 2143289344(0x7fc00000, float:NaN)
            r6.f30034Z0 = r7
            r6.f30037a1 = r7
            goto L9e
        L98:
            java.lang.String r6 = "frameRateCategoryView"
            kotlin.jvm.internal.l.m(r6)
            throw r4
        L9e:
            x1.d r6 = r6.getRectManager()
            r6.a()
            return
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(android.view.MotionEvent r39) {
            r38 = this;
            r0 = r38
            r1 = r39
            boolean r2 = r0.f30046d1
            r3 = 8
            r4 = 0
            if (r2 == 0) goto L1c
            J4.c r2 = r0.f30043c1
            r0.removeCallbacks(r2)
            int r5 = r1.getActionMasked()
            if (r5 != r3) goto L19
            r0.f30046d1 = r4
            goto L1c
        L19:
            r2.run()
        L1c:
            boolean r2 = s(r1)
            if (r2 != 0) goto L2aa
            boolean r2 = r0.isAttachedToWindow()
            if (r2 != 0) goto L2a
            goto L2aa
        L2a:
            int r2 = r1.getActionMasked()
            r5 = 1
            if (r2 != r3) goto L7d
            r2 = 4194304(0x400000, float:5.877472E-39)
            boolean r2 = r1.isFromSource(r2)
            if (r2 == 0) goto L74
            android.content.Context r2 = r0.getContext()
            android.view.ViewConfiguration r2 = android.view.ViewConfiguration.get(r2)
            r3 = 26
            float r3 = r1.getAxisValue(r3)
            float r3 = -r3
            k1.b r4 = new k1.b
            r0.getContext()
            float r5 = r2.getScaledVerticalScrollFactor()
            float r5 = r5 * r3
            r0.getContext()
            float r2 = r2.getScaledHorizontalScrollFactor()
            float r6 = r2 * r3
            long r8 = r1.getEventTime()
            int r7 = r1.getDeviceId()
            r4.<init>(r5, r6, r7, r8)
            T0.r r2 = r0.getFocusOwner()
            p1.n r3 = new p1.n
            r3.<init>(r1, r0)
            boolean r0 = r2.h(r4, r3)
            return r0
        L74:
            int r0 = r38.p(r39)
            r0 = r0 & r5
            if (r0 == 0) goto L7c
            return r5
        L7c:
            return r4
        L7d:
            r2 = 2097152(0x200000, float:2.938736E-39)
            boolean r3 = r1.isFromSource(r2)
            if (r3 == 0) goto L2a5
            f1.b r3 = r0.f30041c
            i1.l r6 = r0.f30068m0
            r6.getClass()
            int r7 = r1.getActionMasked()
            r6.b(r1)
            r8 = 3
            android.util.SparseLongArray r9 = r6.f59501b
            r10 = 2
            if (r7 != r8) goto La4
            r9.clear()
            android.util.SparseBooleanArray r1 = r6.f59502c
            r1.clear()
            r1 = 0
            goto L25b
        La4:
            r6.a(r1)
            r8 = 6
            if (r7 == r5) goto Lb3
            if (r7 == r8) goto Lae
            r11 = -1
            goto Lb4
        Lae:
            int r11 = r1.getActionIndex()
            goto Lb4
        Lb3:
            r11 = r4
        Lb4:
            r12 = 5
            if (r7 == 0) goto Lbd
            if (r7 == r10) goto Lbd
            if (r7 == r12) goto Lbd
            r13 = r4
            goto Lbe
        Lbd:
            r13 = r5
        Lbe:
            int r14 = r1.getPointerCount()
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>(r14)
            r8 = r4
        Lc8:
            if (r8 >= r14) goto L1e7
            int r12 = r1.getPointerId(r8)
            int r10 = r9.indexOfKey(r12)
            r16 = 1
            if (r10 < 0) goto Le3
            long r18 = r9.valueAt(r10)
            r36 = r18
            r18 = r5
            r4 = r36
            r20 = r3
            goto Lf0
        Le3:
            r18 = r5
            long r4 = r6.f59500a
            r20 = r3
            long r2 = r4 + r16
            r6.f59500a = r2
            r9.put(r12, r4)
        Lf0:
            float r2 = r1.getX(r8)
            float r3 = r1.getY(r8)
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            r12 = r11
            long r10 = (long) r2
            int r2 = java.lang.Float.floatToRawIntBits(r3)
            long r2 = (long) r2
            r21 = 32
            long r10 = r10 << r21
            r22 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r22
            long r26 = r10 | r2
            if (r8 == r12) goto L115
            r28 = r18
            goto L117
        L115:
            r28 = 0
        L117:
            F.u<i1.l$a> r2 = r6.f59504e
            java.lang.Object r3 = r2.b(r4)
            i1.l$a r3 = (p173i1.C5055l.a) r3
            r24 = 2147483647(0x7fffffff, double:1.060997895E-314)
            if (r8 != r12) goto L12f
            r2.j(r4)
            r35 = r9
            r2 = r21
            r31 = 65535(0xffff, float:9.1834E-41)
            goto L170
        L12f:
            if (r13 == 0) goto L16a
            long r29 = r1.getEventTime()
            long r29 = r29 & r24
            long r29 = r29 << r18
            long r29 = r16 | r29
            r31 = 65535(0xffff, float:9.1834E-41)
            long r10 = r26 >> r21
            int r10 = (int) r10
            float r10 = java.lang.Float.intBitsToFloat(r10)
            int r10 = (int) r10
            short r10 = (short) r10
            r11 = r9
            r32 = r10
            long r9 = r26 & r22
            int r9 = (int) r9
            float r9 = java.lang.Float.intBitsToFloat(r9)
            int r9 = (int) r9
            short r9 = (short) r9
            int r10 = r32 << 16
            r9 = r9 & r31
            r9 = r9 | r10
            long r9 = (long) r9
            long r9 = r9 << r21
            long r9 = r29 | r9
            r35 = r11
            i1.l$a r11 = new i1.l$a
            r11.<init>(r9)
            r2.i(r4, r11)
        L167:
            r2 = r21
            goto L170
        L16a:
            r35 = r9
            r31 = 65535(0xffff, float:9.1834E-41)
            goto L167
        L170:
            f1.c r21 = new f1.c
            r9 = r24
            long r24 = r1.getEventTime()
            float r29 = r1.getPressure(r8)
            if (r3 == 0) goto L187
            r32 = r9
            long r9 = r3.f59507a
            long r9 = r9 >> r18
            long r9 = r9 & r32
            goto L18b
        L187:
            long r9 = r1.getEventTime()
        L18b:
            if (r3 == 0) goto L1ae
            r32 = r4
            long r4 = r3.f59507a
            long r4 = r4 >>> r2
            int r4 = (int) r4
            int r5 = r4 >>> 16
            short r5 = (short) r5
            float r5 = (float) r5
            r4 = r4 & r31
            short r4 = (short) r4
            float r4 = (float) r4
            int r5 = java.lang.Float.floatToRawIntBits(r5)
            r30 = r2
            r11 = r3
            long r2 = (long) r5
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r4 = (long) r4
            long r2 = r2 << r30
            long r4 = r4 & r22
            long r2 = r2 | r4
            goto L1b3
        L1ae:
            r11 = r3
            r32 = r4
            r2 = r26
        L1b3:
            if (r11 == 0) goto L1cc
            long r4 = r11.f59507a
            long r4 = r4 & r16
            r16 = 0
            int r4 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r4 == 0) goto L1c2
            r4 = r18
            goto L1c3
        L1c2:
            r4 = 0
        L1c3:
            r34 = r4
        L1c5:
            r30 = r9
            r22 = r32
            r32 = r2
            goto L1cf
        L1cc:
            r34 = 0
            goto L1c5
        L1cf:
            r21.<init>(r22, r24, r26, r28, r29, r30, r32, r34)
            r2 = r21
            r15.add(r2)
            int r8 = r8 + 1
            r11 = r12
            r5 = r18
            r3 = r20
            r9 = r35
            r2 = 2097152(0x200000, float:2.938736E-39)
            r4 = 0
            r10 = 2
            r12 = 5
            goto Lc8
        L1e7:
            r20 = r3
            r18 = r5
            r6.d(r1)
            if (r20 == 0) goto L1f5
            r2 = r20
            int r2 = r2.f57475a
            goto L249
        L1f5:
            r2 = 2097152(0x200000, float:2.938736E-39)
            boolean r2 = r1.isFromSource(r2)
            if (r2 == 0) goto L29d
            android.view.InputDevice r2 = r1.getDevice()
            if (r2 == 0) goto L248
            r10 = 0
            android.view.InputDevice$MotionRange r3 = r2.getMotionRange(r10)
            r4 = r18
            android.view.InputDevice$MotionRange r2 = r2.getMotionRange(r4)
            if (r3 == 0) goto L214
            if (r2 != 0) goto L214
        L212:
            r2 = 1
            goto L249
        L214:
            if (r2 == 0) goto L21a
            if (r3 != 0) goto L21a
        L218:
            r2 = 2
            goto L249
        L21a:
            if (r3 == 0) goto L248
            if (r2 == 0) goto L248
            float r3 = r3.getRange()
            float r2 = r2.getRange()
            int r4 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            r5 = 1084227584(0x40a00000, float:5.0)
            r6 = 0
            if (r4 <= 0) goto L239
            int r4 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r4 != 0) goto L232
            goto L238
        L232:
            float r4 = r3 / r2
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 < 0) goto L239
        L238:
            goto L212
        L239:
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r4 <= 0) goto L248
            int r4 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r4 != 0) goto L242
            goto L247
        L242:
            float r2 = r2 / r3
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 < 0) goto L248
        L247:
            goto L218
        L248:
            r2 = 0
        L249:
            f1.a r3 = new f1.a
            if (r7 == 0) goto L257
            r4 = 1
            if (r7 == r4) goto L257
            r4 = 2
            if (r7 == r4) goto L257
            r4 = 5
            if (r7 == r4) goto L257
            r4 = 6
        L257:
            r3.<init>(r15, r2, r1)
            r1 = r3
        L25b:
            p1.C0 r2 = r0.f30049e1
            if (r1 == 0) goto L28f
            T0.r r0 = r0.getFocusOwner()
            boolean r0 = r0.w(r1)
            r2.getClass()
            android.view.MotionEvent r3 = r1.f57474c
            int r4 = r3.getAction()
            if (r4 == 0) goto L281
            r5 = 1
            if (r4 == r5) goto L279
            r1 = 2
            if (r4 == r1) goto L279
            goto L289
        L279:
            if (r0 == 0) goto L289
            r10 = 0
            r2.f67780b = r10
            r2.f67781c = r5
            goto L289
        L281:
            r5 = 1
            r10 = 0
            int r0 = r1.f57473b
            r2.f67780b = r0
            r2.f67781c = r10
        L289:
            android.view.GestureDetector r0 = r2.f67782d
            r0.onTouchEvent(r3)
            return r5
        L28f:
            r5 = 1
            r10 = 0
            T0.r r0 = r0.getFocusOwner()
            r0.j()
            r2.f67780b = r10
            r2.f67781c = r5
            return r5
        L29d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "MotionEvent must be a touch navigation source"
            r0.<init>(r1)
            throw r0
        L2a5:
            boolean r0 = super.dispatchGenericMotionEvent(r39)
            return r0
        L2aa:
            boolean r0 = super.dispatchGenericMotionEvent(r39)
            return r0
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(android.view.MotionEvent r24) {
            r23 = this;
            r0 = r23
            r1 = r24
            r2 = -1
            boolean r3 = r0.f30046d1
            J4.c r4 = r0.f30043c1
            if (r3 == 0) goto L11
            r0.removeCallbacks(r4)
            r4.run()
        L11:
            boolean r3 = s(r1)
            r5 = 0
            if (r3 != 0) goto L16b
            boolean r3 = r0.isAttachedToWindow()
            if (r3 != 0) goto L20
            goto L16b
        L20:
            androidx.compose.ui.platform.b r3 = r0.f30045d0
            android.view.accessibility.AccessibilityManager r6 = r3.f30127g
            boolean r7 = r6.isEnabled()
            r8 = 1
            if (r7 == 0) goto L33
            boolean r6 = r6.isTouchExplorationEnabled()
            if (r6 == 0) goto L33
            r6 = r8
            goto L34
        L33:
            r6 = r5
        L34:
            r7 = 10
            r9 = 7
            if (r6 != 0) goto L3b
            goto L124
        L3b:
            int r6 = r1.getAction()
            r10 = 256(0x100, float:3.59E-43)
            r11 = 12
            r12 = 0
            r13 = 128(0x80, float:1.8E-43)
            androidx.compose.ui.platform.a r14 = r3.f30121d
            r15 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r6 == r9) goto L6f
            r9 = 9
            if (r6 == r9) goto L6f
            if (r6 == r7) goto L54
            goto L124
        L54:
            int r2 = r3.f30123e
            if (r2 == r15) goto L66
            if (r2 != r15) goto L5c
            goto L124
        L5c:
            r3.f30123e = r15
            androidx.compose.ui.platform.b.E(r3, r15, r13, r12, r11)
            androidx.compose.ui.platform.b.E(r3, r2, r10, r12, r11)
            goto L124
        L66:
            p1.X r2 = r14.getAndroidViewsHandler$ui()
            r2.dispatchGenericMotionEvent(r1)
            goto L124
        L6f:
            float r6 = r1.getX()
            float r9 = r1.getY()
            r14.x(r8)
            o1.u r20 = new o1.u
            r20.<init>()
            o1.E r15 = r14.getRoot()
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            r16 = r9
            long r8 = (long) r6
            int r6 = java.lang.Float.floatToRawIntBits(r16)
            r16 = r8
            long r7 = (long) r6
            r6 = 32
            long r16 = r16 << r6
            r18 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r7 & r18
            long r6 = r16 | r6
            o1.E$c r8 = p291o1.E.f66463u0
            o1.b0 r8 = r15.f66494i0
            o1.d0 r9 = r8.f66678d
            o1.d0$d r15 = p291o1.AbstractC5558d0.f66701s0
            long r18 = r9.j1(r6)
            o1.d0 r6 = r8.f66678d
            o1.d0$b r17 = p291o1.AbstractC5558d0.f66707y0
            r21 = 1
            r22 = 1
            r16 = r6
            r16.x1(r17, r18, r20, r21, r22)
            r6 = r20
            int r7 = p042bi.o.s(r6)
        Lbd:
            if (r2 >= r7) goto Le0
            F.H<java.lang.Object> r8 = r6.f66798a
            java.lang.Object r8 = r8.b(r7)
            java.lang.String r9 = "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node"
            kotlin.jvm.internal.l.e(r8, r9)
            O0.i$c r8 = (O0.i.c) r8
            o1.E r8 = p291o1.C5571k.g(r8)
            p1.X r9 = r14.getAndroidViewsHandler$ui()
            java.util.HashMap r9 = r9.getLayoutNodeToHolder()
            java.lang.Object r9 = r9.get(r8)
            R1.b r9 = (R1.b) r9
            if (r9 == 0) goto Le3
        Le0:
            r15 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L110
        Le3:
            o1.b0 r9 = r8.f66494i0
            r15 = 8
            boolean r9 = r9.d(r15)
            if (r9 != 0) goto Lee
            goto L10d
        Lee:
            int r9 = r8.f66480b
            int r9 = r3.A(r9)
            w1.y r8 = p447w1.z.a(r8, r5)
            boolean r15 = p447w1.C.d(r8)
            if (r15 != 0) goto Lff
            goto L10d
        Lff:
            w1.q r8 = r8.k()
            w1.K<kotlin.Unit> r15 = p447w1.D.f80050A
            F.K<w1.K<?>, java.lang.Object> r8 = r8.f80178a
            boolean r8 = r8.b(r15)
            if (r8 == 0) goto L10f
        L10d:
            int r7 = r7 + r2
            goto Lbd
        L10f:
            r15 = r9
        L110:
            p1.X r2 = r14.getAndroidViewsHandler$ui()
            r2.dispatchGenericMotionEvent(r1)
            int r2 = r3.f30123e
            if (r2 != r15) goto L11c
            goto L124
        L11c:
            r3.f30123e = r15
            androidx.compose.ui.platform.b.E(r3, r15, r13, r12, r11)
            androidx.compose.ui.platform.b.E(r3, r2, r10, r12, r11)
        L124:
            int r2 = r1.getActionMasked()
            r3 = 7
            if (r2 == r3) goto L15b
            r3 = 10
            if (r2 == r3) goto L131
        L12f:
            r2 = 1
            goto L163
        L131:
            boolean r2 = r23.t(r24)
            if (r2 == 0) goto L12f
            int r2 = r1.getToolType(r5)
            r3 = 3
            if (r2 != r3) goto L145
            int r2 = r1.getButtonState()
            if (r2 == 0) goto L145
            goto L16b
        L145:
            android.view.MotionEvent r2 = r0.f30029V0
            if (r2 == 0) goto L14c
            r2.recycle()
        L14c:
            android.view.MotionEvent r1 = android.view.MotionEvent.obtainNoHistory(r1)
            r0.f30029V0 = r1
            r2 = 1
            r0.f30046d1 = r2
            r1 = 8
            r0.postDelayed(r4, r1)
            return r5
        L15b:
            r2 = 1
            boolean r3 = r23.v(r24)
            if (r3 != 0) goto L163
            goto L16b
        L163:
            int r0 = r23.p(r24)
            r0 = r0 & r2
            if (r0 == 0) goto L16b
            return r2
        L16b:
            return r5
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(android.view.KeyEvent r4) {
            r3 = this;
            boolean r0 = r3.isFocused()
            if (r0 == 0) goto L30
            int r0 = r4.getMetaState()
            p1.J0 r1 = r3.f30015M
            r1.getClass()
            z0.C0 r1 = p312p1.s1.f68030a
            i1.H r2 = new i1.H
            r2.<init>(r0)
            r1.setValue(r2)
            T0.r r0 = r3.getFocusOwner()
            T0.q r1 = T0.C2349q.f20725a
            boolean r0 = r0.m(r4, r1)
            if (r0 != 0) goto L2e
            boolean r3 = super.dispatchKeyEvent(r4)
            if (r3 == 0) goto L2c
            goto L2e
        L2c:
            r3 = 0
            return r3
        L2e:
            r3 = 1
            return r3
        L30:
            T0.r r0 = r3.getFocusOwner()
            androidx.compose.ui.platform.a$e r1 = new androidx.compose.ui.platform.a$e
            r1.<init>(r3, r4)
            boolean r3 = r0.m(r4, r1)
            return r3
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(android.view.KeyEvent r2) {
            r1 = this;
            boolean r0 = r1.isFocused()
            if (r0 == 0) goto L10
            T0.r r0 = r1.getFocusOwner()
            boolean r0 = r0.e(r2)
            if (r0 != 0) goto L16
        L10:
            boolean r1 = super.dispatchKeyEventPreIme(r2)
            if (r1 == 0) goto L18
        L16:
            r1 = 1
            return r1
        L18:
            r1 = 0
            return r1
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(android.view.MotionEvent r11) {
            r10 = this;
            boolean r0 = r10.f30046d1
            r1 = 0
            if (r0 == 0) goto L30
            J4.c r0 = r10.f30043c1
            r10.removeCallbacks(r0)
            android.view.MotionEvent r2 = r10.f30029V0
            kotlin.jvm.internal.l.d(r2)
            int r3 = r11.getActionMasked()
            if (r3 != 0) goto L2d
            int r3 = r2.getSource()
            int r4 = r11.getSource()
            if (r3 != r4) goto L2d
            int r2 = r2.getToolType(r1)
            int r3 = r11.getToolType(r1)
            if (r2 == r3) goto L2a
            goto L2d
        L2a:
            r10.f30046d1 = r1
            goto L30
        L2d:
            r0.run()
        L30:
            boolean r0 = s(r11)
            if (r0 != 0) goto Lf2
            boolean r0 = r10.isAttachedToWindow()
            if (r0 != 0) goto L3e
            goto Lf2
        L3e:
            int r0 = r11.getActionMasked()
            r2 = 2
            if (r0 != r2) goto L4d
            boolean r0 = r10.v(r11)
            if (r0 != 0) goto L4d
            goto Lf2
        L4d:
            int r0 = r10.p(r11)
            r2 = r0 & 2
            r3 = 1
            if (r2 == 0) goto L5d
            android.view.ViewParent r2 = r10.getParent()
            r2.requestDisallowInterceptTouchEvent(r3)
        L5d:
            int r2 = r11.getActionMasked()
            if (r2 == 0) goto L6d
            int r2 = r11.getActionMasked()
            r4 = 5
            if (r2 != r4) goto L6b
            goto L6d
        L6b:
            r2 = r1
            goto L6e
        L6d:
            r2 = r3
        L6e:
            r4 = 8194(0x2002, float:1.1482E-41)
            boolean r4 = r11.isFromSource(r4)
            if (r4 != 0) goto L82
            r4 = 1048584(0x100008, float:1.469379E-39)
            boolean r4 = r11.isFromSource(r4)
            if (r4 == 0) goto L80
            goto L82
        L80:
            r4 = r1
            goto L83
        L82:
            r4 = r3
        L83:
            if (r2 == 0) goto Led
            if (r4 == 0) goto Led
            android.view.ViewParent r2 = r10.getParent()
            boolean r4 = r2 instanceof android.view.View
            if (r4 == 0) goto L92
            android.view.View r2 = (android.view.View) r2
            goto L93
        L92:
            r2 = 0
        L93:
            if (r2 == 0) goto L9e
            r4 = 2131362092(0x7f0a012c, float:1.8343955E38)
            java.lang.Object r2 = r2.getTag(r4)
            if (r2 != 0) goto La3
        L9e:
            p1.b0 r2 = new p1.b0
            r2.<init>(r3)
        La3:
            p1.b0 r4 = new p1.b0
            r4.<init>(r3)
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto Led
            T0.r r2 = r10.getFocusOwner()
            T0.J r2 = r2.f()
            if (r2 == 0) goto Led
            o1.d0 r2 = p291o1.C5571k.f(r2)
            m1.A r4 = Gj.C1149a.m(r2)
            U0.d r2 = r4.N(r2, r3)
            float r4 = r11.getX()
            float r11 = r11.getY()
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r4 = (long) r4
            int r11 = java.lang.Float.floatToRawIntBits(r11)
            long r6 = (long) r11
            r11 = 32
            long r4 = r4 << r11
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r8
            long r4 = r4 | r6
            boolean r11 = r2.a(r4)
            if (r11 != 0) goto Led
            T0.r r10 = r10.getFocusOwner()
            r10.x(r1)
        Led:
            r10 = r0 & 1
            if (r10 == 0) goto Lf2
            return r3
        Lf2:
            return r1
    }

    @Override // p291o1.q0
    public final void e() {
            r1 = this;
            r0 = 1
            r1.f30067l0 = r0
            return
    }

    public final android.view.View findViewByAccessibilityIdTraversal(int r5) {
            r4 = this;
            r0 = 0
            java.lang.Class<android.view.View> r1 = android.view.View.class
            java.lang.String r2 = "findViewByAccessibilityIdTraversal"
            java.lang.Class r3 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> L26
            java.lang.Class[] r3 = new java.lang.Class[]{r3}     // Catch: java.lang.NoSuchMethodException -> L26
            java.lang.reflect.Method r1 = r1.getDeclaredMethod(r2, r3)     // Catch: java.lang.NoSuchMethodException -> L26
            r2 = 1
            r1.setAccessible(r2)     // Catch: java.lang.NoSuchMethodException -> L26
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.NoSuchMethodException -> L26
            java.lang.Object[] r5 = new java.lang.Object[]{r5}     // Catch: java.lang.NoSuchMethodException -> L26
            java.lang.Object r4 = r1.invoke(r4, r5)     // Catch: java.lang.NoSuchMethodException -> L26
            boolean r5 = r4 instanceof android.view.View     // Catch: java.lang.NoSuchMethodException -> L26
            if (r5 == 0) goto L26
            android.view.View r4 = (android.view.View) r4     // Catch: java.lang.NoSuchMethodException -> L26
            return r4
        L26:
            return r0
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final android.view.View focusSearch(android.view.View r7, int r8) {
            r6 = this;
            if (r7 == 0) goto L84
            o1.S r0 = r6.f30082y0
            boolean r0 = r0.f66610c
            if (r0 == 0) goto La
            goto L84
        La:
            android.view.View r0 = r6.getRootView()
            java.lang.String r1 = "null cannot be cast to non-null type android.view.ViewGroup"
            kotlin.jvm.internal.l.e(r0, r1)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            android.view.FocusFinder r1 = android.view.FocusFinder.getInstance()
            android.view.View r0 = r1.findNextFocus(r0, r7, r8)
            r1 = 0
            if (r0 == 0) goto L27
            boolean r2 = p312p1.E.a(r6, r0)
            if (r2 == 0) goto L27
            goto L28
        L27:
            r0 = r1
        L28:
            if (r7 != r6) goto L39
            T0.r r1 = r6.getFocusOwner()
            U0.d r1 = r1.q()
            if (r1 != 0) goto L3d
            U0.d r1 = T0.C2343k.a(r7, r6)
            goto L3d
        L39:
            U0.d r1 = T0.C2343k.a(r7, r6)
        L3d:
            T0.g r2 = T0.C2343k.d(r8)
            if (r2 == 0) goto L46
            int r2 = r2.f20717a
            goto L47
        L46:
            r2 = 6
        L47:
            kotlin.jvm.internal.F r3 = new kotlin.jvm.internal.F
            r3.<init>()
            T0.r r4 = r6.getFocusOwner()
            androidx.compose.ui.platform.a$g r5 = new androidx.compose.ui.platform.a$g
            r5.<init>(r3)
            java.lang.Boolean r4 = r4.b(r2, r1, r5)
            if (r4 != 0) goto L5c
            return r7
        L5c:
            T r3 = r3.f62969a
            if (r3 != 0) goto L67
            if (r0 != 0) goto L83
            android.view.View r6 = super.focusSearch(r7, r8)
            return r6
        L67:
            if (r0 != 0) goto L6a
            goto L82
        L6a:
            r7 = 1
            if (r2 != r7) goto L6e
            goto L82
        L6e:
            r7 = 2
            if (r2 != r7) goto L72
            goto L82
        L72:
            T0.J r3 = (T0.J) r3
            U0.d r7 = T0.L.b(r3)
            U0.d r8 = T0.C2343k.a(r0, r6)
            boolean r7 = T0.Q.g(r7, r8, r1, r2)
            if (r7 == 0) goto L83
        L82:
            return r6
        L83:
            return r0
        L84:
            android.view.View r6 = super.focusSearch(r7, r8)
            return r6
    }

    @Override // p291o1.q0
    public /* bridge */ /* synthetic */ p312p1.InterfaceC5658g getAccessibilityManager() {
            r0 = this;
            p1.h r0 = r0.getAccessibilityManager()
            return r0
    }

    @Override // p291o1.q0
    public p312p1.C5660h getAccessibilityManager() {
            r0 = this;
            p1.h r0 = r0.f30051f0
            return r0
    }

    public final p312p1.X getAndroidViewsHandler$ui() {
            r2 = this;
            p1.X r0 = r2.f30077v0
            if (r0 != 0) goto L16
            p1.X r0 = new p1.X
            android.content.Context r1 = r2.getContext()
            r0.<init>(r1)
            r2.f30077v0 = r0
            r1 = -1
            r2.addView(r0, r1)
            r2.requestLayout()
        L16:
            p1.X r2 = r2.f30077v0
            kotlin.jvm.internal.l.d(r2)
            return r2
    }

    @Override // p291o1.q0
    public P0.h getAutofill() {
            r0 = this;
            P0.a r0 = r0.f30071p0
            return r0
    }

    @Override // p291o1.q0
    public P0.j getAutofillManager() {
            r0 = this;
            P0.b r0 = r0.f30072q0
            return r0
    }

    @Override // p291o1.q0
    public P0.l getAutofillTree() {
            r0 = this;
            P0.l r0 = r0.f30057h0
            return r0
    }

    @Override // p291o1.q0
    public p312p1.C5662i getClipboard() {
            r0 = this;
            p1.i r0 = r0.f30075t0
            return r0
    }

    @Override // p291o1.q0
    public /* bridge */ /* synthetic */ p312p1.InterfaceC5669l0 getClipboard() {
            r0 = this;
            p1.i r0 = r0.getClipboard()
            return r0
    }

    @Override // p291o1.q0
    public p312p1.C5664j getClipboardManager() {
            r0 = this;
            p1.j r0 = r0.f30074s0
            return r0
    }

    @Override // p291o1.q0
    public /* bridge */ /* synthetic */ p312p1.InterfaceC5671m0 getClipboardManager() {
            r0 = this;
            p1.j r0 = r0.getClipboardManager()
            return r0
    }

    public final android.content.res.Configuration getConfiguration() {
            r0 = this;
            z0.C0 r0 = r0.f30070o0
            java.lang.Object r0 = r0.getValue()
            android.content.res.Configuration r0 = (android.content.res.Configuration) r0
            return r0
    }

    public final Q0.a getContentCaptureManager$ui() {
            r0 = this;
            Q0.a r0 = r0.f30048e0
            return r0
    }

    @Override // p291o1.q0
    public p108ei.e getCoroutineContext() {
            r0 = this;
            ei.e r0 = r0.f30008H
            return r0
    }

    @Override // p291o1.q0
    public O1.c getDensity() {
            r0 = this;
            z0.C0 r0 = r0.f30064k
            java.lang.Object r0 = r0.getValue()
            O1.c r0 = (O1.c) r0
            return r0
    }

    @Override // p291o1.q0
    public R0.b getDragAndDropManager() {
            r0 = this;
            R0.b r0 = r0.f30013L
            return r0
    }

    @Override // p291o1.q0
    public /* bridge */ /* synthetic */ R0.e getDragAndDropManager() {
            r0 = this;
            R0.b r0 = r0.getDragAndDropManager()
            return r0
    }

    @Override // T0.P
    public U0.d getEmbeddedViewFocusRect() {
            r1 = this;
            boolean r0 = r1.isFocused()
            if (r0 == 0) goto Lf
            T0.r r1 = r1.getFocusOwner()
            U0.d r1 = r1.q()
            return r1
        Lf:
            android.view.View r0 = r1.findFocus()
            if (r0 == 0) goto L1a
            U0.d r1 = T0.C2343k.a(r0, r1)
            return r1
        L1a:
            r1 = 0
            return r1
    }

    @Override // p291o1.q0
    public T0.r getFocusOwner() {
            r0 = this;
            T0.s r0 = r0.f30081y
            return r0
    }

    @Override // android.view.View
    public final void getFocusedRect(android.graphics.Rect r5) {
            r4 = this;
            U0.d r0 = r4.getEmbeddedViewFocusRect()
            if (r0 == 0) goto L27
            float r4 = r0.f21745a
            int r4 = java.lang.Math.round(r4)
            r5.left = r4
            float r4 = r0.f21746b
            int r4 = java.lang.Math.round(r4)
            r5.top = r4
            float r4 = r0.f21747c
            int r4 = java.lang.Math.round(r4)
            r5.right = r4
            float r4 = r0.f21748d
            int r4 = java.lang.Math.round(r4)
            r5.bottom = r4
            return
        L27:
            T0.r r0 = r4.getFocusOwner()
            r1 = 0
            androidx.compose.ui.platform.a$h r2 = androidx.compose.ui.platform.a.h.f30096a
            r3 = 6
            java.lang.Boolean r0 = r0.b(r3, r1, r2)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L41
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5.set(r4, r4, r4, r4)
            return
        L41:
            super.getFocusedRect(r5)
            return
    }

    @Override // p291o1.q0
    public D1.f.a getFontFamilyResolver() {
            r0 = this;
            z0.C0 r0 = r0.f30019P0
            java.lang.Object r0 = r0.getValue()
            D1.f$a r0 = (D1.f.a) r0
            return r0
    }

    @Override // p291o1.q0
    public D1.e.a getFontLoader() {
            r0 = this;
            p1.L r0 = r0.f30018O0
            return r0
    }

    public final androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner.a getFrameEndScheduler$ui() {
            r0 = this;
            androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner$a r0 = r0.f30047e
            return r0
    }

    @Override // p291o1.q0
    public V0.I getGraphicsContext() {
            r0 = this;
            V0.f r0 = r0.f30054g0
            return r0
    }

    @Override // p291o1.q0
    public p069d1.a getHapticFeedBack() {
            r0 = this;
            d1.b r0 = r0.f30022R0
            return r0
    }

    public boolean getHasPendingMeasureOrLayout() {
            r1 = this;
            o1.S r0 = r1.f30082y0
            o1.o r0 = r0.f66609b
            boolean r0 = r0.c()
            if (r0 != 0) goto L15
            bi.l<oi.a<kotlin.Unit>> r1 = r1.f30056h
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L13
            goto L15
        L13:
            r1 = 0
            return r1
        L15:
            r1 = 1
            return r1
    }

    @Override // android.view.View
    public int getImportantForAutofill() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p291o1.q0
    public p091e1.b getInputModeManager() {
            r0 = this;
            e1.c r0 = r0.f30023S0
            return r0
    }

    public final p252m1.RunnableC5470t getInsetsListener() {
            r0 = this;
            m1.t r0 = r0.f30026U
            return r0
    }

    public final long getLastMatrixRecalculationAnimationTime$ui() {
            r2 = this;
            long r0 = r2.f30005E0
            return r0
    }

    @Override // android.view.View, android.view.ViewParent, p291o1.q0
    public O1.n getLayoutDirection() {
            r0 = this;
            z0.C0 r0 = r0.f30021Q0
            java.lang.Object r0 = r0.getValue()
            O1.n r0 = (O1.n) r0
            return r0
    }

    public F.B<p291o1.E> getLayoutNodes() {
            r0 = this;
            F.B<o1.E> r0 = r0.f30030W
            return r0
    }

    /* JADX INFO: renamed from: getLayoutNodes, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ F.AbstractC1103k m15getLayoutNodes() {
            r0 = this;
            F.B r0 = r0.getLayoutNodes()
            return r0
    }

    public long getMeasureIteration() {
            r2 = this;
            o1.S r2 = r2.f30082y0
            boolean r0 = r2.f66610c
            if (r0 != 0) goto Lb
            java.lang.String r0 = "measureIteration should be only used during the measure/layout pass"
            p234l1.a.a(r0)
        Lb:
            long r0 = r2.f66614g
            return r0
    }

    @Override // p291o1.q0
    public p271n1.e getModifierLocalManager() {
            r0 = this;
            n1.e r0 = r0.f30025T0
            return r0
    }

    @Override // p291o1.q0
    public androidx.compose.ui.platform.a getOutOfFrameExecutor() {
            r1 = this;
            boolean r0 = r1.isAttachedToWindow()
            if (r0 == 0) goto L7
            return r1
        L7:
            r1 = 0
            return r1
    }

    @Override // p291o1.q0
    public /* bridge */ /* synthetic */ p291o1.InterfaceC5580o0 getOutOfFrameExecutor() {
            r0 = this;
            androidx.compose.ui.platform.a r0 = r0.getOutOfFrameExecutor()
            return r0
    }

    @Override // p291o1.q0
    public m1.y0.a getPlacementScope() {
            r1 = this;
            m1.z0$a r0 = p252m1.z0.f65027a
            m1.u0 r0 = new m1.u0
            r0.<init>(r1)
            return r0
    }

    @Override // p291o1.q0
    public p173i1.u getPointerIconService() {
            r0 = this;
            androidx.compose.ui.platform.a$k r0 = r0.f30066k1
            return r0
    }

    /* JADX INFO: renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui, reason: not valid java name */
    public final p112f1.b m13getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui() {
            r0 = this;
            f1.b r0 = r0.f30041c
            return r0
    }

    @Override // p291o1.q0
    public p467x1.d getRectManager() {
            r0 = this;
            x1.d r0 = r0.f30036a0
            return r0
    }

    @Override // p291o1.q0
    public J0.f getRetainedValuesStore() {
            r0 = this;
            J0.f r0 = r0.f30053g
            return r0
    }

    @Override // p291o1.q0
    public p291o1.E getRoot() {
            r0 = this;
            o1.E r0 = r0.f30028V
            return r0
    }

    public p291o1.E0 getRootForTest() {
            r0 = this;
            androidx.compose.ui.platform.a r0 = r0.f30039b0
            return r0
    }

    public final boolean getScrollCaptureInProgress$ui() {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L17
            v1.k r2 = r2.f30060i1
            if (r2 == 0) goto L17
            z0.C0 r2 = r2.f77180a
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            return r2
        L17:
            r2 = 0
            return r2
    }

    @Override // p291o1.q0
    public p447w1.B getSemanticsOwner() {
            r0 = this;
            w1.B r0 = r0.f30042c0
            return r0
    }

    @Override // p291o1.q0
    public p291o1.H getSharedDrawScope() {
            r0 = this;
            o1.H r0 = r0.f30044d
            return r0
    }

    @Override // p291o1.q0
    public boolean getShowLayoutBounds() {
            r1 = this;
            p1.Z r0 = p312p1.Z.f67872a
            boolean r1 = r0.a(r1)
            return r1
    }

    @Override // p291o1.q0
    public p291o1.A0 getSnapshotObserver() {
            r0 = this;
            o1.A0 r0 = r0.f30076u0
            return r0
    }

    @Override // p291o1.q0
    public p312p1.InterfaceC5645a1 getSoftwareKeyboardController() {
            r0 = this;
            p1.p0 r0 = r0.f30017N0
            return r0
    }

    @Override // p291o1.q0
    public E1.N getTextInputService() {
            r0 = this;
            E1.N r0 = r0.f30014L0
            return r0
    }

    @Override // p291o1.q0
    public p312p1.e1 getTextToolbar() {
            r0 = this;
            p1.Q r0 = r0.f30027U0
            return r0
    }

    public final o1.E0.a getUncaughtExceptionHandler$ui() {
            r0 = this;
            r0 = 0
            return r0
    }

    public android.view.View getView() {
            r0 = this;
            return r0
    }

    @Override // p291o1.q0
    public p312p1.p1 getViewConfiguration() {
            r0 = this;
            p1.W r0 = r0.f30024T
            return r0
    }

    public final androidx.compose.ui.platform.a.b getViewTreeOwners() {
            r0 = this;
            z0.M r0 = r0.f30010I0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.platform.a$b r0 = (androidx.compose.ui.platform.a.b) r0
            return r0
    }

    @Override // p291o1.q0
    public p312p1.r1 getWindowInfo() {
            r0 = this;
            p1.J0 r0 = r0.f30015M
            return r0
    }

    public final P0.b get_autofillManager$ui() {
            r0 = this;
            P0.b r0 = r0.f30072q0
            return r0
    }

    public final p291o1.p0 n(p308oi.p r8, p291o1.AbstractC5558d0.f r9, Y0.e r10) {
            r7 = this;
            if (r10 == 0) goto Ld
            p1.A0 r0 = new p1.A0
            r2 = 0
            r3 = r7
            r4 = r8
            r5 = r9
            r1 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        Ld:
            r3 = r7
            r4 = r8
            r5 = r9
        L10:
            Qg.b r7 = r3.f30032X0
            java.lang.Object r8 = r7.f15829b
            java.lang.ref.ReferenceQueue r8 = (java.lang.ref.ReferenceQueue) r8
            java.lang.ref.Reference r8 = r8.poll()
            java.lang.Object r7 = r7.f15828a
            B0.c r7 = (B0.c) r7
            if (r8 == 0) goto L23
            r7.s(r8)
        L23:
            if (r8 != 0) goto L10
        L25:
            int r8 = r7.f757c
            if (r8 == 0) goto L38
            int r8 = r8 + (-1)
            java.lang.Object r8 = r7.t(r8)
            java.lang.ref.Reference r8 = (java.lang.ref.Reference) r8
            java.lang.Object r8 = r8.get()
            if (r8 == 0) goto L25
            goto L39
        L38:
            r8 = 0
        L39:
            o1.p0 r8 = (p291o1.p0) r8
            if (r8 == 0) goto L41
            r8.h(r4, r5)
            return r8
        L41:
            p1.A0 r1 = new p1.A0
            V0.I r7 = r3.getGraphicsContext()
            Y0.e r2 = r7.c()
            r6 = r5
            r5 = r4
            r4 = r3
            V0.I r3 = r4.getGraphicsContext()
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
    }

    public final void o(p291o1.E r1, boolean r2) {
            r0 = this;
            o1.S r0 = r0.f30082y0
            r0.f(r1, r2)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r8 = this;
            super.onAttachedToWindow()
            m1.t r0 = r8.f30026U
            r0.onViewAttachedToWindow(r8)
            p1.l r0 = androidx.compose.ui.platform.a.f29999o1
            r1 = 0
            if (r0 != 0) goto L4f
            p1.l r0 = new p1.l
            r0.<init>()
            androidx.compose.ui.platform.a.f29999o1 = r0
            android.os.StrictMode$VmPolicy r2 = android.os.StrictMode.getVmPolicy()
            java.lang.Class<?> r3 = androidx.compose.ui.platform.a.f29996l1     // Catch: java.lang.Throwable -> L4c
            if (r3 != 0) goto L24
            java.lang.String r3 = "android.os.SystemProperties"
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: java.lang.Throwable -> L4c
            androidx.compose.ui.platform.a.f29996l1 = r3     // Catch: java.lang.Throwable -> L4c
        L24:
            java.lang.reflect.Method r3 = androidx.compose.ui.platform.a.f29997m1     // Catch: java.lang.Throwable -> L4c
            if (r3 != 0) goto L41
            android.os.StrictMode$VmPolicy r3 = android.os.StrictMode.VmPolicy.LAX     // Catch: java.lang.Throwable -> L4c
            android.os.StrictMode.setVmPolicy(r3)     // Catch: java.lang.Throwable -> L4c
            java.lang.Class<?> r3 = androidx.compose.ui.platform.a.f29996l1     // Catch: java.lang.Throwable -> L4c
            if (r3 == 0) goto L3e
            java.lang.String r4 = "addChangeCallback"
            java.lang.Class<java.lang.Runnable> r5 = java.lang.Runnable.class
            java.lang.Class[] r5 = new java.lang.Class[]{r5}     // Catch: java.lang.Throwable -> L4c
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r4, r5)     // Catch: java.lang.Throwable -> L4c
            goto L3f
        L3e:
            r3 = r1
        L3f:
            androidx.compose.ui.platform.a.f29997m1 = r3     // Catch: java.lang.Throwable -> L4c
        L41:
            java.lang.reflect.Method r3 = androidx.compose.ui.platform.a.f29997m1     // Catch: java.lang.Throwable -> L4c
            if (r3 == 0) goto L4c
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch: java.lang.Throwable -> L4c
            r3.invoke(r1, r0)     // Catch: java.lang.Throwable -> L4c
        L4c:
            android.os.StrictMode.setVmPolicy(r2)
        L4f:
            F.H<androidx.compose.ui.platform.a> r0 = androidx.compose.ui.platform.a.f29998n1
            monitor-enter(r0)
            r0.g(r8)     // Catch: java.lang.Throwable -> L1de
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1de
            monitor-exit(r0)
            p1.J0 r0 = r8.f30015M
            boolean r2 = r8.hasWindowFocus()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            z0.C0 r0 = r0.f67812c
            r0.setValue(r2)
            p1.J0 r0 = r8.f30015M
            androidx.compose.ui.platform.a$j r2 = new androidx.compose.ui.platform.a$j
            r2.<init>(r8)
            z0.C0 r3 = r0.f67811b
            if (r3 != 0) goto L74
            r0.f67810a = r2
        L74:
            p1.J0 r0 = r8.f30015M
            z0.C0 r0 = r0.f67811b
            if (r0 == 0) goto L81
            p1.q0 r2 = p312p1.Y.a(r8)
            r0.setValue(r2)
        L81:
            o1.E r0 = r8.getRoot()
            r8.r(r0)
            o1.E r0 = r8.getRoot()
            q(r0)
            o1.A0 r0 = r8.getSnapshotObserver()
            M0.t r0 = r0.f66444a
            r0.d()
            P0.a r0 = r8.f30071p0
            if (r0 == 0) goto La6
            P0.i r2 = P0.i.f15266a
            r2.getClass()
            android.view.autofill.AutofillManager r0 = r0.f15247c
            r0.registerCallback(r2)
        La6:
            androidx.lifecycle.C r0 = Jc.a.b(r8)
            k5.e r2 = W.K.d(r8)
            androidx.lifecycle.g0 r3 = D1.v.d(r8)
            androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner$a r4 = r8.f30047e
            if (r0 == 0) goto L10f
            if (r3 == 0) goto L10f
            if (r4 != 0) goto Lbb
            goto L10f
        Lbb:
            androidx.lifecycle.f0 r4 = r3.getViewModelStore()
            androidx.lifecycle.e0$d r5 = new androidx.lifecycle.e0$d
            r5.<init>()
            s3.a$a r6 = p374s3.a.C0822a.f75177b
            java.lang.String r7 = "store"
            kotlin.jvm.internal.l.g(r4, r7)
            java.lang.String r7 = "extras"
            kotlin.jvm.internal.l.g(r6, r7)
            u3.d r7 = new u3.d
            r7.<init>(r4, r5, r6)
            kotlin.jvm.internal.H r4 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner> r5 = androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner.class
            vi.d r4 = r4.b(r5)
            java.lang.String r5 = r4.h()
            if (r5 == 0) goto L107
            java.lang.String r6 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r5 = r6.concat(r5)
            androidx.lifecycle.b0 r4 = r7.a(r5, r4)
            androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner r4 = (androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner) r4
            android.view.ViewParent r5 = r8.getParent()
            java.lang.String r6 = "null cannot be cast to non-null type android.view.View"
            kotlin.jvm.internal.l.e(r5, r6)
            android.view.View r5 = (android.view.View) r5
            int r5 = r5.getId()
            androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner$b r4 = r4.getOrCreateRetainedValuesStoreEntry(r5)
            r8.f30050f = r4
            Ck.q0 r4 = r4.f29993b
            goto L110
        L107:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Local and anonymous classes can not be ViewModels"
            r8.<init>(r0)
            throw r8
        L10f:
            r4 = r1
        L110:
            if (r4 != 0) goto L114
            J0.a r4 = J0.a.f7835a
        L114:
            r8.f30053g = r4
            androidx.compose.ui.platform.a$b r4 = r8.getViewTreeOwners()
            if (r4 == 0) goto L12c
            if (r0 == 0) goto L155
            if (r2 == 0) goto L155
            androidx.lifecycle.C r5 = r4.f30089a
            if (r0 != r5) goto L12c
            k5.e r5 = r4.f30090b
            if (r2 != r5) goto L12c
            androidx.lifecycle.g0 r5 = r4.f30091c
            if (r3 == r5) goto L155
        L12c:
            if (r0 == 0) goto L1d6
            if (r2 == 0) goto L1ce
            if (r4 == 0) goto L13d
            androidx.lifecycle.C r4 = r4.f30089a
            androidx.lifecycle.u r4 = r4.getLifecycle()
            if (r4 == 0) goto L13d
            r4.d(r8)
        L13d:
            androidx.lifecycle.u r4 = r0.getLifecycle()
            r4.a(r8)
            androidx.compose.ui.platform.a$b r4 = new androidx.compose.ui.platform.a$b
            r4.<init>(r0, r2, r3)
            r8.set_viewTreeOwners(r4)
            oi.l<? super androidx.compose.ui.platform.a$b, kotlin.Unit> r0 = r8.f30011J0
            if (r0 == 0) goto L153
            r0.invoke(r4)
        L153:
            r8.f30011J0 = r1
        L155:
            e1.c r0 = r8.f30023S0
            boolean r2 = r8.isInTouchMode()
            if (r2 == 0) goto L15f
            r2 = 1
            goto L160
        L15f:
            r2 = 2
        L160:
            r0.getClass()
            e1.a r3 = new e1.a
            r3.<init>(r2)
            z0.C0 r0 = r0.f57079a
            r0.setValue(r3)
            androidx.compose.ui.platform.a$b r0 = r8.getViewTreeOwners()
            if (r0 == 0) goto L179
            androidx.lifecycle.C r0 = r0.f30089a
            androidx.lifecycle.u r1 = r0.getLifecycle()
        L179:
            if (r1 == 0) goto L1c7
            r1.a(r8)
            Q0.a r0 = r8.f30048e0
            r1.a(r0)
            android.view.ViewTreeObserver r0 = r8.getViewTreeObserver()
            r0.addOnGlobalLayoutListener(r8)
            android.view.ViewTreeObserver r0 = r8.getViewTreeObserver()
            r0.addOnScrollChangedListener(r8)
            android.view.ViewTreeObserver r0 = r8.getViewTreeObserver()
            r0.addOnTouchModeChangeListener(r8)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L1a3
            p1.B r0 = p312p1.B.f67775a
            r0.b(r8)
        L1a3:
            P0.b r0 = r8.f30072q0
            if (r0 == 0) goto L1bb
            T0.r r1 = r8.getFocusOwner()
            F.H r1 = r1.u()
            r1.g(r0)
            w1.B r1 = r8.getSemanticsOwner()
            F.H<w1.t> r1 = r1.f80048d
            r1.g(r0)
        L1bb:
            T0.r r0 = r8.getFocusOwner()
            F.H r0 = r0.u()
            r0.g(r8)
            return
        L1c7:
            java.lang.String r8 = "No lifecycle owner exists"
            ai.h r8 = J3.C1336f.a(r8)
            throw r8
        L1ce:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!"
            r8.<init>(r0)
            throw r8
        L1d6:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "Composed into the View which doesn't propagate ViewTreeLifecycleOwner!"
            r8.<init>(r0)
            throw r8
        L1de:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
            r2 = this;
            java.util.concurrent.atomic.AtomicReference<O0.l<p1.P>> r0 = r2.f30016M0
            java.lang.Object r0 = r0.get()
            O0.l r0 = (O0.l) r0
            r1 = 0
            if (r0 == 0) goto Le
            T r0 = r0.f14381b
            goto Lf
        Le:
            r0 = r1
        Lf:
            p1.P r0 = (p312p1.P) r0
            if (r0 != 0) goto L18
            E1.P r2 = r2.f30012K0
            boolean r2 = r2.f3081d
            return r2
        L18:
            java.util.concurrent.atomic.AtomicReference<O0.l<p1.F0>> r2 = r0.f67832d
            java.lang.Object r2 = r2.get()
            O0.l r2 = (O0.l) r2
            if (r2 == 0) goto L24
            T r1 = r2.f14381b
        L24:
            p1.F0 r1 = (p312p1.F0) r1
            if (r1 == 0) goto L2f
            boolean r2 = r1.f67796e
            r0 = 1
            r2 = r2 ^ r0
            if (r2 != r0) goto L2f
            return r0
        L2f:
            r2 = 0
            return r2
    }

    @Override // android.view.View
    public final void onConfigurationChanged(android.content.res.Configuration r1) {
            r0 = this;
            super.onConfigurationChanged(r1)
            r0.P(r1)
            return
    }

    @Override // android.view.View
    public final android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo r15) {
            r14 = this;
            r0 = 1
            java.util.concurrent.atomic.AtomicReference<O0.l<p1.P>> r1 = r14.f30016M0
            java.lang.Object r1 = r1.get()
            O0.l r1 = (O0.l) r1
            r2 = 0
            if (r1 == 0) goto Lf
            T r1 = r1.f14381b
            goto L10
        Lf:
            r1 = r2
        L10:
            p1.P r1 = (p312p1.P) r1
            if (r1 != 0) goto L12a
            E1.P r14 = r14.f30012K0
            boolean r1 = r14.f3081d
            if (r1 != 0) goto L1c
            goto L170
        L1c:
            E1.q r1 = r14.f3085h
            E1.L r2 = r14.f3084g
            int r3 = r1.f3152e
            boolean r4 = r1.f3148a
            r5 = 0
            r6 = 4
            r7 = 7
            r8 = 5
            r9 = 6
            r10 = 3
            r11 = 2
            if (r3 != r0) goto L33
            if (r4 == 0) goto L31
        L2f:
            r12 = r9
            goto L4e
        L31:
            r12 = r5
            goto L4e
        L33:
            if (r3 != 0) goto L37
            r12 = r0
            goto L4e
        L37:
            if (r3 != r11) goto L3b
            r12 = r11
            goto L4e
        L3b:
            if (r3 != r9) goto L3f
            r12 = r8
            goto L4e
        L3f:
            if (r3 != r8) goto L43
            r12 = r7
            goto L4e
        L43:
            if (r3 != r10) goto L47
            r12 = r10
            goto L4e
        L47:
            if (r3 != r6) goto L4b
            r12 = r6
            goto L4e
        L4b:
            if (r3 != r7) goto L122
            goto L2f
        L4e:
            r15.imeOptions = r12
            int r13 = r1.f3151d
            if (r13 != r0) goto L57
            r15.inputType = r0
            goto L91
        L57:
            if (r13 != r11) goto L61
            r15.inputType = r0
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r6 | r12
            r15.imeOptions = r6
            goto L91
        L61:
            if (r13 != r10) goto L66
            r15.inputType = r11
            goto L91
        L66:
            if (r13 != r6) goto L6b
            r15.inputType = r10
            goto L91
        L6b:
            if (r13 != r8) goto L72
            r6 = 17
            r15.inputType = r6
            goto L91
        L72:
            if (r13 != r9) goto L79
            r6 = 33
            r15.inputType = r6
            goto L91
        L79:
            if (r13 != r7) goto L80
            r6 = 129(0x81, float:1.81E-43)
            r15.inputType = r6
            goto L91
        L80:
            r6 = 8
            if (r13 != r6) goto L89
            r6 = 18
            r15.inputType = r6
            goto L91
        L89:
            r6 = 9
            if (r13 != r6) goto L11a
            r6 = 8194(0x2002, float:1.1482E-41)
            r15.inputType = r6
        L91:
            if (r4 != 0) goto La7
            int r4 = r15.inputType
            r6 = r4 & 1
            if (r6 != r0) goto La7
            r6 = 131072(0x20000, float:1.83671E-40)
            r4 = r4 | r6
            r15.inputType = r4
            if (r3 != r0) goto La7
            int r3 = r15.imeOptions
            r4 = 1073741824(0x40000000, float:2.0)
            r3 = r3 | r4
            r15.imeOptions = r3
        La7:
            int r3 = r15.inputType
            r4 = r3 & 1
            if (r4 != r0) goto Lcf
            int r4 = r1.f3149b
            if (r4 != r0) goto Lb6
            r0 = r3 | 4096(0x1000, float:5.74E-42)
            r15.inputType = r0
            goto Lc3
        Lb6:
            if (r4 != r11) goto Lbd
            r0 = r3 | 8192(0x2000, float:1.148E-41)
            r15.inputType = r0
            goto Lc3
        Lbd:
            if (r4 != r10) goto Lc3
            r0 = r3 | 16384(0x4000, float:2.2959E-41)
            r15.inputType = r0
        Lc3:
            boolean r0 = r1.f3150c
            if (r0 == 0) goto Lcf
            int r0 = r15.inputType
            r1 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 | r1
            r15.inputType = r0
        Lcf:
            long r0 = r2.f3072b
            int r3 = p507z1.W.f86328c
            r3 = 32
            long r3 = r0 >> r3
            int r3 = (int) r3
            r15.initialSelStart = r3
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r3
            int r0 = (int) r0
            r15.initialSelEnd = r0
            z1.c r0 = r2.f3071a
            java.lang.String r0 = r0.f86347b
            r15.setInitialSurroundingSubText(r0, r5)
            int r0 = r15.imeOptions
            r1 = 33554432(0x2000000, float:9.403955E-38)
            r0 = r0 | r1
            r15.imeOptions = r0
            boolean r0 = androidx.emoji2.text.c.d()
            if (r0 != 0) goto Lf8
            goto Lff
        Lf8:
            androidx.emoji2.text.c r0 = androidx.emoji2.text.c.a()
            r0.i(r15)
        Lff:
            E1.L r15 = r14.f3084g
            E1.q r0 = r14.f3085h
            boolean r0 = r0.f3150c
            E1.S r1 = new E1.S
            r1.<init>(r14)
            E1.F r2 = new E1.F
            r2.<init>(r15, r1, r0)
            java.util.ArrayList r14 = r14.f3086i
            java.lang.ref.WeakReference r15 = new java.lang.ref.WeakReference
            r15.<init>(r2)
            r14.add(r15)
            return r2
        L11a:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "Invalid Keyboard Type"
            r14.<init>(r15)
            throw r14
        L122:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "invalid ImeAction"
            r14.<init>(r15)
            throw r14
        L12a:
            java.util.concurrent.atomic.AtomicReference<O0.l<p1.F0>> r14 = r1.f67832d
            java.lang.Object r14 = r14.get()
            O0.l r14 = (O0.l) r14
            if (r14 == 0) goto L137
            T r14 = r14.f14381b
            goto L138
        L137:
            r14 = r2
        L138:
            p1.F0 r14 = (p312p1.F0) r14
            if (r14 == 0) goto L170
            java.lang.Object r1 = r14.f67794c
            monitor-enter(r1)
            boolean r3 = r14.f67796e     // Catch: java.lang.Throwable -> L16d
            if (r3 == 0) goto L145
            monitor-exit(r1)
            return r2
        L145:
            p1.P0 r2 = r14.f67792a     // Catch: java.lang.Throwable -> L16d
            android.view.inputmethod.InputConnection r15 = r2.a(r15)     // Catch: java.lang.Throwable -> L16d
            S0.u r2 = new S0.u     // Catch: java.lang.Throwable -> L16d
            r2.<init>(r14, r0)     // Catch: java.lang.Throwable -> L16d
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L16d
            r3 = 34
            if (r0 < r3) goto L15c
            E1.A r0 = new E1.A     // Catch: java.lang.Throwable -> L16d
            r0.<init>(r15, r2)     // Catch: java.lang.Throwable -> L16d
            goto L161
        L15c:
            E1.x r0 = new E1.x     // Catch: java.lang.Throwable -> L16d
            r0.<init>(r15, r2)     // Catch: java.lang.Throwable -> L16d
        L161:
            B0.c<o1.O0<E1.w>> r14 = r14.f67795d     // Catch: java.lang.Throwable -> L16d
            o1.O0 r15 = new o1.O0     // Catch: java.lang.Throwable -> L16d
            r15.<init>(r0)     // Catch: java.lang.Throwable -> L16d
            r14.e(r15)     // Catch: java.lang.Throwable -> L16d
            monitor-exit(r1)
            return r0
        L16d:
            r14 = move-exception
            monitor-exit(r1)
            throw r14
        L170:
            return r2
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] r7, int[] r8, java.util.function.Consumer<android.view.translation.ViewTranslationRequest> r9) {
            r6 = this;
            Q0.a r6 = r6.f30048e0
            r6.getClass()
            int r8 = r7.length
            r0 = 0
        L7:
            if (r0 >= r8) goto L5a
            r1 = r7[r0]
            F.k r3 = r6.d()
            int r1 = (int) r1
            java.lang.Object r1 = r3.b(r1)
            w1.A r1 = (p447w1.A) r1
            if (r1 == 0) goto L57
            w1.y r1 = r1.f80043a
            if (r1 != 0) goto L1d
            goto L57
        L1d:
            J4.C1413i3.a()
            androidx.compose.ui.platform.a r2 = r6.f15586a
            android.view.autofill.AutofillId r2 = r2.getAutofillId()
            int r3 = r1.f80192g
            long r3 = (long) r3
            android.view.translation.ViewTranslationRequest$Builder r2 = K3.I.b(r2, r3)
            w1.K<java.util.List<z1.c>> r3 = p447w1.D.f80051B
            w1.q r1 = r1.f80189d
            java.lang.Object r1 = p447w1.r.a(r1, r3)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L57
            java.lang.String r3 = "\n"
            r4 = 0
            r5 = 62
            java.lang.String r1 = Q1.a.b(r1, r3, r4, r5)
            if (r1 == 0) goto L57
            z1.c r3 = new z1.c
            r3.<init>(r1)
            android.view.translation.TranslationRequestValue r1 = J4.C1447p2.b(r3)
            Q0.b.c(r2, r1)
            android.view.translation.ViewTranslationRequest r1 = K3.U.b(r2)
            r9.accept(r1)
        L57:
            int r0 = r0 + 1
            goto L7
        L5a:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r4 = this;
            super.onDetachedFromWindow()
            m1.t r0 = r4.f30026U
            r0.onViewDetachedFromWindow(r4)
            boolean r0 = r4.f30079x
            r1 = 0
            if (r0 == 0) goto L1b
            android.view.View r0 = r4.l
            if (r0 == 0) goto L15
            r4.removeView(r0)
            goto L1b
        L15:
            java.lang.String r4 = "frameRateCategoryView"
            kotlin.jvm.internal.l.m(r4)
            throw r1
        L1b:
            F.H<androidx.compose.ui.platform.a> r0 = androidx.compose.ui.platform.a.f29998n1
            monitor-enter(r0)
            r0.k(r4)     // Catch: java.lang.Throwable -> Lc5
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lc5
            monitor-exit(r0)
            o1.A0 r0 = r4.getSnapshotObserver()
            M0.t r0 = r0.f66444a
            J4.o3 r2 = r0.f11931h
            if (r2 == 0) goto L31
            r2.dispose()
        L31:
            r0.a()
            p1.J0 r0 = r4.f30015M
            z0.C0 r2 = r0.f67811b
            if (r2 != 0) goto L3c
            r0.f67810a = r1
        L3c:
            androidx.compose.ui.platform.a$b r0 = r4.getViewTreeOwners()
            if (r0 == 0) goto L49
            androidx.lifecycle.C r0 = r0.f30089a
            androidx.lifecycle.u r0 = r0.getLifecycle()
            goto L4a
        L49:
            r0 = r1
        L4a:
            if (r0 == 0) goto Lbe
            Q0.a r2 = r4.f30048e0
            r0.d(r2)
            r0.d(r4)
            P0.a r0 = r4.f30071p0
            if (r0 == 0) goto L62
            P0.i r2 = P0.i.f15266a
            r2.getClass()
            android.view.autofill.AutofillManager r0 = r0.f15247c
            r0.unregisterCallback(r2)
        L62:
            android.view.ViewTreeObserver r0 = r4.getViewTreeObserver()
            r0.removeOnGlobalLayoutListener(r4)
            android.view.ViewTreeObserver r0 = r4.getViewTreeObserver()
            r0.removeOnScrollChangedListener(r4)
            android.view.ViewTreeObserver r0 = r4.getViewTreeObserver()
            r0.removeOnTouchModeChangeListener(r4)
            androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner$b r0 = r4.f30050f
            if (r0 == 0) goto L7e
            r2 = 0
            r0.f29994c = r2
        L7e:
            r4.f30050f = r1
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r0 < r2) goto L8b
            p1.B r0 = p312p1.B.f67775a
            r0.a(r4)
        L8b:
            P0.b r0 = r4.f30072q0
            if (r0 == 0) goto La3
            w1.B r2 = r4.getSemanticsOwner()
            F.H<w1.t> r2 = r2.f80048d
            r2.k(r0)
            T0.r r2 = r4.getFocusOwner()
            F.H r2 = r2.u()
            r2.k(r0)
        La3:
            x1.d r0 = r4.getRectManager()
            Gf.o r2 = r0.f82756g
            if (r2 == 0) goto Lb2
            android.os.Handler r3 = O0.b.f14338a
            r3.removeCallbacks(r2)
            r0.f82756g = r1
        Lb2:
            T0.r r0 = r4.getFocusOwner()
            F.H r0 = r0.u()
            r0.k(r4)
            return
        Lbe:
            java.lang.String r4 = "No lifecycle owner exists"
            ai.h r4 = J3.C1336f.a(r4)
            throw r4
        Lc5:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
    }

    @Override // android.view.View
    public final void onDraw(android.graphics.Canvas r1) {
            r0 = this;
            return
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean r1, int r2, android.graphics.Rect r3) {
            r0 = this;
            super.onFocusChanged(r1, r2, r3)
            if (r1 != 0) goto L12
            boolean r1 = r0.hasFocus()
            if (r1 != 0) goto L12
            T0.r r0 = r0.getFocusOwner()
            r0.t()
        L12:
            return
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
            r2 = this;
            r0 = 0
            r2.f30005E0 = r0
            r2.Q()
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 32
            if (r1 > r0) goto L1c
            r1 = 34
            if (r0 >= r1) goto L1c
            android.content.res.Resources r0 = r2.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            r2.P(r0)
        L1c:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
            r2 = this;
            r0 = 0
            r2.f30005E0 = r0
            androidx.compose.ui.platform.a$l r3 = r2.f30052f1
            o1.S r0 = r2.f30082y0
            r0.j(r3)
            r3 = 0
            r2.f30078w0 = r3
            r2.Q()
            p1.X r3 = r2.f30077v0
            if (r3 == 0) goto L1f
            p1.X r2 = r2.getAndroidViewsHandler$ui()
            int r6 = r6 - r4
            int r7 = r7 - r5
            r3 = 0
            r2.layout(r3, r3, r6, r7)
        L1f:
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r9, int r10) {
            r8 = this;
            o1.S r0 = r8.f30082y0
            java.lang.String r1 = "AndroidOwner:onMeasure"
            android.os.Trace.beginSection(r1)
            boolean r1 = r8.isAttachedToWindow()     // Catch: java.lang.Throwable -> L97
            if (r1 != 0) goto L14
            o1.E r1 = r8.getRoot()     // Catch: java.lang.Throwable -> L97
            r8.r(r1)     // Catch: java.lang.Throwable -> L97
        L14:
            long r1 = l(r9)     // Catch: java.lang.Throwable -> L97
            r9 = 32
            long r3 = r1 >>> r9
            int r3 = (int) r3     // Catch: java.lang.Throwable -> L97
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r4
            int r1 = (int) r1     // Catch: java.lang.Throwable -> L97
            long r6 = l(r10)     // Catch: java.lang.Throwable -> L97
            long r9 = r6 >>> r9
            int r9 = (int) r9     // Catch: java.lang.Throwable -> L97
            long r4 = r4 & r6
            int r10 = (int) r4     // Catch: java.lang.Throwable -> L97
            long r9 = O1.a.C0145a.a(r3, r1, r9, r10)     // Catch: java.lang.Throwable -> L97
            O1.a r1 = r8.f30078w0     // Catch: java.lang.Throwable -> L97
            if (r1 != 0) goto L40
            O1.a r1 = new O1.a     // Catch: java.lang.Throwable -> L97
            r1.<init>(r9)     // Catch: java.lang.Throwable -> L97
            r8.f30078w0 = r1     // Catch: java.lang.Throwable -> L97
            r1 = 0
            r8.f30080x0 = r1     // Catch: java.lang.Throwable -> L97
            goto L4b
        L40:
            long r1 = r1.f14391a     // Catch: java.lang.Throwable -> L97
            boolean r1 = O1.a.b(r1, r9)     // Catch: java.lang.Throwable -> L97
            if (r1 != 0) goto L4b
            r1 = 1
            r8.f30080x0 = r1     // Catch: java.lang.Throwable -> L97
        L4b:
            r0.q(r9)     // Catch: java.lang.Throwable -> L97
            r0.l()     // Catch: java.lang.Throwable -> L97
            o1.E r9 = r8.getRoot()     // Catch: java.lang.Throwable -> L97
            o1.J r9 = r9.f66496j0     // Catch: java.lang.Throwable -> L97
            o1.T r9 = r9.f66543p     // Catch: java.lang.Throwable -> L97
            int r9 = r9.f65019a     // Catch: java.lang.Throwable -> L97
            o1.E r10 = r8.getRoot()     // Catch: java.lang.Throwable -> L97
            o1.J r10 = r10.f66496j0     // Catch: java.lang.Throwable -> L97
            o1.T r10 = r10.f66543p     // Catch: java.lang.Throwable -> L97
            int r10 = r10.f65020b     // Catch: java.lang.Throwable -> L97
            r8.setMeasuredDimension(r9, r10)     // Catch: java.lang.Throwable -> L97
            p1.X r9 = r8.f30077v0     // Catch: java.lang.Throwable -> L97
            if (r9 == 0) goto L91
            p1.X r9 = r8.getAndroidViewsHandler$ui()     // Catch: java.lang.Throwable -> L97
            o1.E r10 = r8.getRoot()     // Catch: java.lang.Throwable -> L97
            o1.J r10 = r10.f66496j0     // Catch: java.lang.Throwable -> L97
            o1.T r10 = r10.f66543p     // Catch: java.lang.Throwable -> L97
            int r10 = r10.f65019a     // Catch: java.lang.Throwable -> L97
            r0 = 1073741824(0x40000000, float:2.0)
            int r10 = android.view.View.MeasureSpec.makeMeasureSpec(r10, r0)     // Catch: java.lang.Throwable -> L97
            o1.E r8 = r8.getRoot()     // Catch: java.lang.Throwable -> L97
            o1.J r8 = r8.f66496j0     // Catch: java.lang.Throwable -> L97
            o1.T r8 = r8.f66543p     // Catch: java.lang.Throwable -> L97
            int r8 = r8.f65020b     // Catch: java.lang.Throwable -> L97
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r0)     // Catch: java.lang.Throwable -> L97
            r9.measure(r10, r8)     // Catch: java.lang.Throwable -> L97
        L91:
            kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L97
            android.os.Trace.endSection()
            return
        L97:
            r8 = move-exception
            android.os.Trace.endSection()
            throw r8
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(android.view.ViewStructure r12, int r13) {
            r11 = this;
            r13 = 1
            if (r12 == 0) goto L10b
            P0.b r0 = r11.f30072q0
            if (r0 == 0) goto Lad
            w1.B r1 = r0.f15250b
            o1.E r1 = r1.f80045a
            android.view.autofill.AutofillId r2 = r0.f15255g
            java.lang.String r3 = r0.f15253e
            x1.d r0 = r0.f15252d
            P0.r.a(r12, r1, r2, r3, r0)
            java.lang.Object[] r4 = F.Q.f3529a
            F.H r4 = new F.H
            r5 = 2
            r4.<init>(r5)
            r4.g(r1)
            r4.g(r12)
        L22:
            boolean r1 = r4.e()
            if (r1 == 0) goto Lad
            int r1 = r4.f3527b
            int r1 = r1 - r13
            java.lang.Object r1 = r4.l(r1)
            java.lang.String r5 = "null cannot be cast to non-null type android.view.ViewStructure"
            kotlin.jvm.internal.l.e(r1, r5)
            android.view.ViewStructure r1 = (android.view.ViewStructure) r1
            int r5 = r4.f3527b
            int r5 = r5 - r13
            java.lang.Object r5 = r4.l(r5)
            java.lang.String r6 = "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsInfo"
            kotlin.jvm.internal.l.e(r5, r6)
            w1.s r5 = (p447w1.InterfaceC6563s) r5
            java.util.List r5 = r5.w()
            r6 = r5
            java.util.Collection r6 = (java.util.Collection) r6
            int r6 = r6.size()
            r7 = 0
        L50:
            if (r7 >= r6) goto L22
            java.lang.Object r8 = r5.get(r7)
            w1.s r8 = (p447w1.InterfaceC6563s) r8
            boolean r9 = r8.k()
            if (r9 != 0) goto Lab
            boolean r9 = r8.b()
            if (r9 == 0) goto Lab
            boolean r9 = r8.h()
            if (r9 != 0) goto L6b
            goto Lab
        L6b:
            w1.q r9 = r8.u()
            if (r9 == 0) goto La5
            w1.K<w1.a<oi.l<z1.c, java.lang.Boolean>>> r10 = p447w1.C6561p.f80159g
            F.K<w1.K<?>, java.lang.Object> r9 = r9.f80178a
            boolean r10 = r9.a(r10)
            if (r10 != 0) goto L93
            w1.K<w1.a<oi.l<P0.p, java.lang.Boolean>>> r10 = p447w1.C6561p.f80160h
            boolean r10 = r9.a(r10)
            if (r10 != 0) goto L93
            w1.K<P0.n> r10 = p447w1.D.f80081q
            boolean r10 = r9.a(r10)
            if (r10 != 0) goto L93
            w1.K<P0.m> r10 = p447w1.D.f80082r
            boolean r9 = r9.a(r10)
            if (r9 == 0) goto La5
        L93:
            int r9 = r1.addChildCount(r13)
            android.view.ViewStructure r9 = r1.newChild(r9)
            P0.r.a(r9, r8, r2, r3, r0)
            r4.g(r8)
            r4.g(r9)
            goto Lab
        La5:
            r4.g(r8)
            r4.g(r1)
        Lab:
            int r7 = r7 + r13
            goto L50
        Lad:
            P0.a r11 = r11.f30071p0
            if (r11 == 0) goto L10b
            P0.l r0 = r11.f15246b
            java.util.LinkedHashMap r1 = r0.f15267a
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto Lbc
            goto L10b
        Lbc:
            java.util.LinkedHashMap r0 = r0.f15267a
            int r1 = r0.size()
            int r1 = r12.addChildCount(r1)
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
            boolean r2 = r0.hasNext()
            if (r2 != 0) goto Ld5
            goto L10b
        Ld5:
            java.lang.Object r0 = r0.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r2 = r0.getKey()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r0 = r0.getValue()
            P0.k r0 = (P0.k) r0
            android.view.ViewStructure r12 = r12.newChild(r1)
            android.view.autofill.AutofillId r1 = r11.f15248d
            r12.setAutofillId(r1, r2)
            androidx.compose.ui.platform.a r11 = r11.f15245a
            android.content.Context r11 = r11.getContext()
            java.lang.String r11 = r11.getPackageName()
            r1 = 0
            r12.setId(r2, r11, r1, r1)
            r12.setAutofillType(r13)
            r0.getClass()
            java.util.ArrayList r11 = new java.util.ArrayList
            throw r1
        L10b:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final android.view.PointerIcon onResolvePointerIcon(android.view.MotionEvent r3, int r4) {
            r2 = this;
            int r0 = r3.getToolType(r4)
            r1 = 8194(0x2002, float:1.1482E-41)
            boolean r1 = r3.isFromSource(r1)
            if (r1 != 0) goto L42
            r1 = 16386(0x4002, float:2.2962E-41)
            boolean r1 = r3.isFromSource(r1)
            if (r1 == 0) goto L42
            r1 = 2
            if (r0 == r1) goto L1a
            r1 = 4
            if (r0 != r1) goto L42
        L1a:
            i1.u r0 = r2.getPointerIconService()
            i1.t r0 = r0.a()
            if (r0 == 0) goto L42
            android.content.Context r2 = r2.getContext()
            boolean r3 = r0 instanceof p173i1.C5044a
            if (r3 == 0) goto L2e
            r2 = 0
            return r2
        L2e:
            boolean r3 = r0 instanceof p173i1.C5045b
            if (r3 == 0) goto L3b
            i1.b r0 = (p173i1.C5045b) r0
            int r3 = r0.f59477b
            android.view.PointerIcon r2 = android.view.PointerIcon.getSystemIcon(r2, r3)
            return r2
        L3b:
            r3 = 1000(0x3e8, float:1.401E-42)
            android.view.PointerIcon r2 = android.view.PointerIcon.getSystemIcon(r2, r3)
            return r2
        L42:
            android.view.PointerIcon r2 = super.onResolvePointerIcon(r3, r4)
            return r2
    }

    @Override // androidx.lifecycle.InterfaceC2910h
    public final void onResume(androidx.lifecycle.C r4) {
            r3 = this;
            androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner$b r4 = r3.f30050f
            if (r4 == 0) goto L44
            androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner$a r3 = r3.f30047e
            kotlin.jvm.internal.l.d(r3)
            Ck.q0 r0 = r4.f29992a
            java.lang.Object r1 = r0.f2390a
            J0.d r1 = (J0.d) r1
            boolean r2 = r1.f7838a
            if (r2 == 0) goto L44
            boolean r1 = r1.f7840c
            if (r1 != 0) goto L44
            androidx.compose.ui.platform.c r1 = new androidx.compose.ui.platform.c     // Catch: java.util.concurrent.CancellationException -> L21
            r1.<init>(r4)     // Catch: java.util.concurrent.CancellationException -> L21
            z0.f r3 = r3.a(r1)     // Catch: java.util.concurrent.CancellationException -> L21
            goto L3a
        L21:
            java.lang.Object r3 = r0.f2390a
            J0.d r3 = (J0.d) r3
            boolean r0 = r3.f7839b
            if (r0 == 0) goto L2a
            goto L39
        L2a:
            boolean r0 = r3.f7840c
            if (r0 == 0) goto L33
            java.lang.String r0 = "ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?"
            K0.a.a(r0)
        L33:
            r3.a()
            r0 = 1
            r3.f7840c = r0
        L39:
            r3 = 0
        L3a:
            z0.f r0 = r4.f29995d
            if (r0 == 0) goto L41
            r0.cancel()
        L41:
            r4.f29995d = r3
        L44:
            return
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int r2) {
            r1 = this;
            boolean r0 = r1.f30038b
            if (r0 == 0) goto L19
            int[] r0 = T0.C2343k.f20718a
            if (r2 == 0) goto L10
            r0 = 1
            if (r2 == r0) goto Ld
            r2 = 0
            goto L12
        Ld:
            O1.n r2 = O1.n.Rtl
            goto L12
        L10:
            O1.n r2 = O1.n.Ltr
        L12:
            if (r2 != 0) goto L16
            O1.n r2 = O1.n.Ltr
        L16:
            r1.setLayoutDirection(r2)
        L19:
            return
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(android.graphics.Rect r15, android.graphics.Point r16, java.util.function.Consumer<android.view.ScrollCaptureTarget> r17) {
            r14 = this;
            r6 = 1
            r0 = 0
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r1 < r2) goto L9e
            v1.k r4 = r14.f30060i1
            if (r4 == 0) goto L9e
            w1.B r1 = r14.getSemanticsOwner()
            ei.e r2 = r14.getCoroutineContext()
            B0.c r9 = new B0.c
            r3 = 16
            v1.l[] r3 = new p429v1.l[r3]
            r9.<init>(r0, r3)
            w1.y r1 = r1.a()
            v1.h r7 = new v1.h
            java.lang.Class<B0.c> r10 = B0.c.class
            java.lang.String r11 = "add"
            r8 = 1
            java.lang.String r12 = "add(Ljava/lang/Object;)Z"
            r13 = 8
            r7.<init>(r8, r9, r10, r11, r12, r13)
            p229kg.b.e(r1, r0, r7)
            r1 = 2
            oi.l[] r1 = new p308oi.l[r1]
            v1.i r3 = p429v1.i.f77178a
            r1[r0] = r3
            v1.j r3 = p429v1.j.f77179a
            r1[r6] = r3
            di.a r1 = com.apple.android.music.library3.librarypin.o.f(r1)
            T[] r3 = r9.f755a
            int r7 = r9.f757c
            p242la.C5335f0.I(r3, r1, r0, r7)
            int r0 = r9.f757c
            if (r0 != 0) goto L4e
            r0 = 0
            goto L53
        L4e:
            int r0 = r0 - r6
            T[] r1 = r9.f755a
            r0 = r1[r0]
        L53:
            r7 = r0
            v1.l r7 = (p429v1.l) r7
            if (r7 != 0) goto L59
            goto L9e
        L59:
            Uj.d r3 = Nj.H.a(r2)
            v1.a r0 = new v1.a
            w1.y r1 = r7.f77181a
            O1.k r2 = r7.f77183c
            r5 = r14
            r0.<init>(r1, r2, r3, r4, r5)
            o1.d0 r1 = r7.f77184d
            m1.A r3 = Gj.C1149a.m(r1)
            U0.d r1 = r3.N(r1, r6)
            long r3 = r2.c()
            O1.k r1 = C3.C0984b.l(r1)
            android.graphics.Rect r1 = com.apple.android.music.library3.librarypin.q.p(r1)
            android.graphics.Point r6 = new android.graphics.Point
            r7 = 32
            long r7 = r3 >> r7
            int r7 = (int) r7
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r8
            int r3 = (int) r3
            r6.<init>(r7, r3)
            android.view.ScrollCaptureTarget r0 = J3.C1349l0.a(r14, r1, r6, r0)
            android.graphics.Rect r1 = com.apple.android.music.library3.librarypin.q.p(r2)
            J3.C1351m0.b(r0, r1)
            r1 = r17
            r1.accept(r0)
        L9e:
            return
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
            r0 = this;
            r0.Q()
            return
    }

    @Override // androidx.lifecycle.InterfaceC2910h
    public final void onStop(androidx.lifecycle.C r2) {
            r1 = this;
            androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner$b r1 = r1.f30050f
            if (r1 == 0) goto L3b
            Ck.q0 r2 = r1.f29992a
            java.lang.Object r2 = r2.f2390a
            J0.d r2 = (J0.d) r2
            boolean r0 = r2.f7838a
            if (r0 == 0) goto L1d
            boolean r0 = r2.f7840c
            if (r0 != 0) goto L1d
            z0.f r2 = r1.f29995d
            if (r2 == 0) goto L19
            r2.cancel()
        L19:
            r2 = 0
            r1.f29995d = r2
            return
        L1d:
            boolean r1 = r2.f7839b
            if (r1 == 0) goto L22
            goto L3b
        L22:
            boolean r1 = r2.f7840c
            if (r1 != 0) goto L2b
            java.lang.String r1 = "ManagedValuesStore tried to leave composition twice. Is the store installed in multiple places?"
            K0.a.a(r1)
        L2b:
            F.K<java.lang.Object, java.lang.Object> r1 = r2.f7841d
            boolean r1 = r1.e()
            if (r1 != 0) goto L38
            java.lang.String r1 = "Attempted to start retaining exited values with pending exited values"
            K0.a.a(r1)
        L38:
            r1 = 0
            r2.f7840c = r1
        L3b:
            return
    }

    @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
    public final void onTouchModeChanged(boolean r2) {
            r1 = this;
            if (r2 == 0) goto L4
            r2 = 1
            goto L5
        L4:
            r2 = 2
        L5:
            e1.c r1 = r1.f30023S0
            r1.getClass()
            e1.a r0 = new e1.a
            r0.<init>(r2)
            z0.C0 r1 = r1.f57079a
            r1.setValue(r0)
            return
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(android.util.LongSparseArray<android.view.translation.ViewTranslationResponse> r3) {
            r2 = this;
            Q0.a r2 = r2.f30048e0
            r2.getClass()
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 >= r1) goto Lc
            return
        Lc:
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            java.lang.Thread r0 = r0.getThread()
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L22
            Q0.a.b.a(r2, r3)
            return
        L22:
            J4.u2 r0 = new J4.u2
            r1 = 1
            r0.<init>(r2, r1, r3)
            androidx.compose.ui.platform.a r2 = r2.f15586a
            r2.post(r0)
            return
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean r3) {
            r2 = this;
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            p1.J0 r1 = r2.f30015M
            z0.C0 r1 = r1.f67812c
            r1.setValue(r0)
            r0 = 1
            r2.f30058h1 = r0
            super.onWindowFocusChanged(r3)
            return
    }

    public final int p(android.view.MotionEvent r17) {
            r16 = this;
            r1 = r16
            r0 = r17
            androidx.compose.ui.platform.a$m r2 = r1.f30040b1
            r1.removeCallbacks(r2)
            r7 = 0
            r16.H(r17)     // Catch: java.lang.Throwable -> L165
            r8 = 1
            r1.f30006F0 = r8     // Catch: java.lang.Throwable -> L165
            r1.x(r7)     // Catch: java.lang.Throwable -> L165
            java.lang.String r2 = "AndroidOwner:onTouch"
            android.os.Trace.beginSection(r2)     // Catch: java.lang.Throwable -> L165
            int r9 = r0.getActionMasked()     // Catch: java.lang.Throwable -> L2b
            android.view.MotionEvent r2 = r1.f30029V0     // Catch: java.lang.Throwable -> L2b
            r10 = 3
            if (r2 == 0) goto L29
            int r3 = r2.getToolType(r7)     // Catch: java.lang.Throwable -> L2b
            if (r3 != r10) goto L29
            r11 = r8
            goto L2e
        L29:
            r11 = r7
            goto L2e
        L2b:
            r0 = move-exception
            goto L167
        L2e:
            r12 = 10
            i1.B r13 = r1.f30069n0
            if (r2 == 0) goto L7c
            int r3 = r2.getSource()     // Catch: java.lang.Throwable -> L7a
            int r4 = r0.getSource()     // Catch: java.lang.Throwable -> L7a
            if (r3 != r4) goto L4b
            int r3 = r2.getToolType(r7)     // Catch: java.lang.Throwable -> L7a
            int r4 = r0.getToolType(r7)     // Catch: java.lang.Throwable -> L7a
            if (r3 == r4) goto L49
            goto L4b
        L49:
            r3 = r7
            goto L4c
        L4b:
            r3 = r8
        L4c:
            if (r3 == 0) goto L7c
            int r3 = r2.getButtonState()     // Catch: java.lang.Throwable -> L7a
            if (r3 == 0) goto L56
        L54:
            r14 = r2
            goto L7e
        L56:
            int r3 = r2.getActionMasked()     // Catch: java.lang.Throwable -> L7a
            if (r3 == 0) goto L54
            r4 = 2
            if (r3 == r4) goto L54
            r4 = 6
            if (r3 == r4) goto L54
            int r3 = r2.getActionMasked()     // Catch: java.lang.Throwable -> L7a
            if (r3 == r12) goto L7c
            if (r11 == 0) goto L7c
            long r4 = r2.getEventTime()     // Catch: java.lang.Throwable -> L7a
            r6 = 1
            r3 = 10
            r1.O(r2, r3, r4, r6)     // Catch: java.lang.Throwable -> L7a
            r14 = r2
            goto L8e
        L76:
            r1 = r16
            goto L167
        L7a:
            r0 = move-exception
            goto L76
        L7c:
            r14 = r2
            goto L8e
        L7e:
            boolean r1 = r13.f59423e     // Catch: java.lang.Throwable -> L7a
            if (r1 != 0) goto L8e
            i1.y r1 = r13.f59421c     // Catch: java.lang.Throwable -> L7a
            F.u<i1.y$a> r1 = r1.f59545a     // Catch: java.lang.Throwable -> L7a
            r1.a()     // Catch: java.lang.Throwable -> L7a
            i1.f r1 = r13.f59420b     // Catch: java.lang.Throwable -> L7a
            r1.c()     // Catch: java.lang.Throwable -> L7a
        L8e:
            int r1 = r0.getToolType(r7)     // Catch: java.lang.Throwable -> L7a
            if (r1 != r10) goto L96
            r1 = r8
            goto L97
        L96:
            r1 = r7
        L97:
            r15 = 9
            if (r11 != 0) goto Lb5
            if (r1 == 0) goto Lb5
            if (r9 == r10) goto Lb5
            if (r9 == r15) goto Lb5
            boolean r1 = r16.t(r17)     // Catch: java.lang.Throwable -> L7a
            if (r1 == 0) goto Lb5
            long r4 = r0.getEventTime()     // Catch: java.lang.Throwable -> L7a
            r6 = 1
            r3 = 9
            r1 = r16
            r2 = r0
            r1.O(r2, r3, r4, r6)     // Catch: java.lang.Throwable -> L2b
            goto Lb7
        Lb5:
            r1 = r16
        Lb7:
            if (r14 == 0) goto Lbc
            r14.recycle()     // Catch: java.lang.Throwable -> L2b
        Lbc:
            android.view.MotionEvent r0 = r1.f30029V0     // Catch: java.lang.Throwable -> L2b
            if (r0 == 0) goto L155
            int r0 = r0.getAction()     // Catch: java.lang.Throwable -> L2b
            if (r0 != r12) goto L155
            android.view.MotionEvent r0 = r1.f30029V0     // Catch: java.lang.Throwable -> L2b
            if (r0 == 0) goto Lcf
            int r0 = r0.getPointerId(r7)     // Catch: java.lang.Throwable -> L2b
            goto Ld0
        Lcf:
            r0 = -1
        Ld0:
            int r2 = r17.getAction()     // Catch: java.lang.Throwable -> L2b
            i1.l r3 = r1.f30068m0
            if (r2 != r15) goto Lec
            int r2 = r17.getHistorySize()     // Catch: java.lang.Throwable -> L2b
            if (r2 != 0) goto Lec
            if (r0 < 0) goto L155
            android.util.SparseBooleanArray r2 = r3.f59502c     // Catch: java.lang.Throwable -> L2b
            r2.delete(r0)     // Catch: java.lang.Throwable -> L2b
            android.util.SparseLongArray r2 = r3.f59501b     // Catch: java.lang.Throwable -> L2b
            r2.delete(r0)     // Catch: java.lang.Throwable -> L2b
            goto L155
        Lec:
            int r2 = r17.getAction()     // Catch: java.lang.Throwable -> L2b
            if (r2 != 0) goto L155
            int r2 = r17.getHistorySize()     // Catch: java.lang.Throwable -> L2b
            if (r2 != 0) goto L155
            android.view.MotionEvent r2 = r1.f30029V0     // Catch: java.lang.Throwable -> L2b
            r4 = 2143289344(0x7fc00000, float:NaN)
            if (r2 == 0) goto L103
            float r2 = r2.getX()     // Catch: java.lang.Throwable -> L2b
            goto L104
        L103:
            r2 = r4
        L104:
            android.view.MotionEvent r5 = r1.f30029V0     // Catch: java.lang.Throwable -> L2b
            if (r5 == 0) goto L10c
            float r4 = r5.getY()     // Catch: java.lang.Throwable -> L2b
        L10c:
            float r5 = r17.getX()     // Catch: java.lang.Throwable -> L2b
            float r6 = r17.getY()     // Catch: java.lang.Throwable -> L2b
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 != 0) goto L11e
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 != 0) goto L11e
            r2 = r7
            goto L11f
        L11e:
            r2 = r8
        L11f:
            android.view.MotionEvent r4 = r1.f30029V0     // Catch: java.lang.Throwable -> L2b
            if (r4 == 0) goto L128
            long r4 = r4.getEventTime()     // Catch: java.lang.Throwable -> L2b
            goto L12a
        L128:
            r4 = -1
        L12a:
            long r9 = r17.getEventTime()     // Catch: java.lang.Throwable -> L2b
            int r4 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r4 == 0) goto L134
            r4 = r8
            goto L135
        L134:
            r4 = r7
        L135:
            if (r2 != 0) goto L139
            if (r4 == 0) goto L155
        L139:
            if (r0 < 0) goto L145
            android.util.SparseBooleanArray r2 = r3.f59502c     // Catch: java.lang.Throwable -> L2b
            r2.delete(r0)     // Catch: java.lang.Throwable -> L2b
            android.util.SparseLongArray r2 = r3.f59501b     // Catch: java.lang.Throwable -> L2b
            r2.delete(r0)     // Catch: java.lang.Throwable -> L2b
        L145:
            i1.f r0 = r13.f59420b     // Catch: java.lang.Throwable -> L2b
            boolean r2 = r0.f59485d     // Catch: java.lang.Throwable -> L2b
            if (r2 == 0) goto L14e
            r0.f59485d = r8     // Catch: java.lang.Throwable -> L2b
            goto L155
        L14e:
            i1.n r0 = r0.f59488g     // Catch: java.lang.Throwable -> L2b
            B0.c<i1.m> r0 = r0.f59516a     // Catch: java.lang.Throwable -> L2b
            r0.o()     // Catch: java.lang.Throwable -> L2b
        L155:
            android.view.MotionEvent r0 = android.view.MotionEvent.obtainNoHistory(r17)     // Catch: java.lang.Throwable -> L2b
            r1.f30029V0 = r0     // Catch: java.lang.Throwable -> L2b
            int r0 = r16.N(r17)     // Catch: java.lang.Throwable -> L2b
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> L165
            r1.f30006F0 = r7
            return r0
        L165:
            r0 = move-exception
            goto L16b
        L167:
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> L165
            throw r0     // Catch: java.lang.Throwable -> L165
        L16b:
            r1.f30006F0 = r7
            throw r0
    }

    public final void r(p291o1.E r4) {
            r3 = this;
            o1.S r0 = r3.f30082y0
            r1 = 0
            r0.p(r4, r1)
            B0.c r4 = r4.K()
            T[] r0 = r4.f755a
            int r4 = r4.f757c
        Le:
            if (r1 >= r4) goto L1a
            r2 = r0[r1]
            o1.E r2 = (p291o1.E) r2
            r3.r(r2)
            int r1 = r1 + 1
            goto Le
        L1a:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int r5, android.graphics.Rect r6) {
            r4 = this;
            boolean r0 = r4.isFocused()
            r1 = 1
            if (r0 == 0) goto L8
            goto L44
        L8:
            T0.g r5 = T0.C2343k.d(r5)
            if (r5 == 0) goto L11
            int r5 = r5.f20717a
            goto L12
        L11:
            r5 = 7
        L12:
            T0.r r0 = r4.getFocusOwner()
            r2 = 0
            if (r6 == 0) goto L1e
            U0.d r6 = com.apple.android.music.library3.librarypin.q.r(r6)
            goto L1f
        L1e:
            r6 = r2
        L1f:
            p1.o r3 = new p1.o
            r3.<init>(r5)
            java.lang.Boolean r6 = r0.b(r5, r6, r3)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r6 = kotlin.jvm.internal.l.c(r6, r0)
            if (r6 == 0) goto L31
            goto L44
        L31:
            T0.r r6 = r4.getFocusOwner()
            p1.p r3 = new p1.p
            r3.<init>(r5)
            java.lang.Boolean r6 = r6.b(r5, r2, r3)
            boolean r6 = kotlin.jvm.internal.l.c(r6, r0)
            if (r6 == 0) goto L45
        L44:
            return r1
        L45:
            boolean r6 = r4.hasFocus()
            if (r6 == 0) goto L5a
            if (r5 != r1) goto L4e
            goto L51
        L4e:
            r6 = 2
            if (r5 != r6) goto L5a
        L51:
            T0.r r4 = r4.getFocusOwner()
            boolean r4 = r4.p(r5)
            return r4
        L5a:
            r4 = 0
            return r4
    }

    public void setAccessibilityEventBatchIntervalMillis(long r1) {
            r0 = this;
            androidx.compose.ui.platform.b r0 = r0.f30045d0
            r0.f30129h = r1
            return
    }

    public final void setConfiguration(android.content.res.Configuration r1) {
            r0 = this;
            z0.C0 r0 = r0.f30070o0
            r0.setValue(r1)
            return
    }

    public final void setContentCaptureManager$ui(Q0.a r1) {
            r0 = this;
            r0.f30048e0 = r1
            return
    }

    public void setCoroutineContext(p108ei.e r11) {
            r10 = this;
            r10.f30008H = r11
            o1.E r10 = r10.getRoot()
            o1.b0 r10 = r10.f66494i0
            O0.i$c r10 = r10.f66680f
            boolean r11 = r10 instanceof p173i1.O
            if (r11 == 0) goto L14
            r11 = r10
            i1.O r11 = (p173i1.O) r11
            r11.M0()
        L14:
            O0.i$c r11 = r10.f14367a
            boolean r11 = r11.f14366H
            if (r11 != 0) goto L1f
            java.lang.String r11 = "visitSubtreeIf called on an unattached node"
            p234l1.a.b(r11)
        L1f:
            B0.c r11 = new B0.c
            r0 = 16
            O0.i$c[] r1 = new O0.i.c[r0]
            r2 = 0
            r11.<init>(r2, r1)
            O0.i$c r10 = r10.f14367a
            O0.i$c r1 = r10.f14372f
            if (r1 != 0) goto L33
            p291o1.C5571k.a(r11, r10)
            goto L36
        L33:
            r11.e(r1)
        L36:
            int r10 = r11.f757c
            if (r10 == 0) goto La9
            int r10 = r10 + (-1)
            java.lang.Object r10 = r11.t(r10)
            O0.i$c r10 = (O0.i.c) r10
            int r1 = r10.f14370d
            r1 = r1 & r0
            if (r1 == 0) goto La5
            r1 = r10
        L48:
            if (r1 == 0) goto La5
            boolean r3 = r1.f14366H
            if (r3 == 0) goto La5
            int r3 = r1.f14369c
            r3 = r3 & r0
            if (r3 == 0) goto La2
            r3 = 0
            r4 = r1
            r5 = r3
        L56:
            if (r4 == 0) goto La2
            boolean r6 = r4 instanceof p291o1.D0
            if (r6 == 0) goto L68
            o1.D0 r4 = (p291o1.D0) r4
            boolean r6 = r4 instanceof p173i1.O
            if (r6 == 0) goto L9d
            i1.O r4 = (p173i1.O) r4
            r4.M0()
            goto L9d
        L68:
            int r6 = r4.f14369c
            r6 = r6 & r0
            if (r6 == 0) goto L9d
            boolean r6 = r4 instanceof p291o1.AbstractC5575m
            if (r6 == 0) goto L9d
            r6 = r4
            o1.m r6 = (p291o1.AbstractC5575m) r6
            O0.i$c r6 = r6.f66782M
            r7 = r2
        L77:
            r8 = 1
            if (r6 == 0) goto L9a
            int r9 = r6.f14369c
            r9 = r9 & r0
            if (r9 == 0) goto L97
            int r7 = r7 + 1
            if (r7 != r8) goto L85
            r4 = r6
            goto L97
        L85:
            if (r5 != 0) goto L8e
            B0.c r5 = new B0.c
            O0.i$c[] r8 = new O0.i.c[r0]
            r5.<init>(r2, r8)
        L8e:
            if (r4 == 0) goto L94
            r5.e(r4)
            r4 = r3
        L94:
            r5.e(r6)
        L97:
            O0.i$c r6 = r6.f14372f
            goto L77
        L9a:
            if (r7 != r8) goto L9d
            goto L56
        L9d:
            O0.i$c r4 = p291o1.C5571k.b(r5)
            goto L56
        La2:
            O0.i$c r1 = r1.f14372f
            goto L48
        La5:
            p291o1.C5571k.a(r11, r10)
            goto L36
        La9:
            return
    }

    public final void setFrameEndScheduler$ui(androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner.a r1) {
            r0 = this;
            r0.f30047e = r1
            return
    }

    public final void setLastMatrixRecalculationAnimationTime$ui(long r1) {
            r0 = this;
            r0.f30005E0 = r1
            return
    }

    public final void setOnViewTreeOwnersAvailable(p308oi.l<? super androidx.compose.ui.platform.a.b, kotlin.Unit> r2) {
            r1 = this;
            androidx.compose.ui.platform.a$b r0 = r1.getViewTreeOwners()
            if (r0 == 0) goto L9
            r2.invoke(r0)
        L9:
            boolean r0 = r1.isAttachedToWindow()
            if (r0 != 0) goto L11
            r1.f30011J0 = r2
        L11:
            return
    }

    /* JADX INFO: renamed from: setPrimaryDirectionalMotionAxisOverride-r2epLt8$ui, reason: not valid java name */
    public final void m14setPrimaryDirectionalMotionAxisOverrider2epLt8$ui(p112f1.b r1) {
            r0 = this;
            r0.f30041c = r1
            return
    }

    @Override // p291o1.q0
    public void setShowLayoutBounds(boolean r1) {
            r0 = this;
            return
    }

    public void setUncaughtExceptionHandler(o1.E0.a r1) {
            r0 = this;
            o1.S r0 = r0.f30082y0
            r0.getClass()
            return
    }

    public final void setUncaughtExceptionHandler$ui(o1.E0.a r1) {
            r0 = this;
            return
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final boolean t(android.view.MotionEvent r4) {
            r3 = this;
            float r0 = r4.getX()
            float r4 = r4.getY()
            r1 = 0
            int r2 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r2 > 0) goto L25
            int r2 = r3.getWidth()
            float r2 = (float) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L25
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 > 0) goto L25
            int r3 = r3.getHeight()
            float r3 = (float) r3
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 > 0) goto L25
            r3 = 1
            return r3
        L25:
            r3 = 0
            return r3
    }

    public final boolean v(android.view.MotionEvent r4) {
            r3 = this;
            int r0 = r4.getPointerCount()
            r1 = 1
            if (r0 == r1) goto L8
            goto L30
        L8:
            android.view.MotionEvent r3 = r3.f30029V0
            if (r3 == 0) goto L30
            int r0 = r3.getPointerCount()
            int r2 = r4.getPointerCount()
            if (r0 != r2) goto L30
            float r0 = r4.getRawX()
            float r2 = r3.getRawX()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L30
            float r4 = r4.getRawY()
            float r3 = r3.getRawY()
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 != 0) goto L30
            r3 = 0
            return r3
        L30:
            return r1
    }

    public final long w(long r8) {
            r7 = this;
            r7.G()
            float[] r0 = r7.f30003C0
            long r8 = V0.T.b(r8, r0)
            r0 = 32
            long r1 = r8 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            long r2 = r7.f30007G0
            long r2 = r2 >> r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r2 = r2 + r1
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r8 = r8 & r3
            int r8 = (int) r8
            float r8 = java.lang.Float.intBitsToFloat(r8)
            long r5 = r7.f30007G0
            long r5 = r5 & r3
            int r7 = (int) r5
            float r7 = java.lang.Float.intBitsToFloat(r7)
            float r7 = r7 + r8
            int r8 = java.lang.Float.floatToRawIntBits(r2)
            long r8 = (long) r8
            int r7 = java.lang.Float.floatToRawIntBits(r7)
            long r1 = (long) r7
            long r7 = r8 << r0
            long r0 = r1 & r3
            long r7 = r7 | r0
            return r7
    }

    public final void x(boolean r3) {
            r2 = this;
            o1.S r0 = r2.f30082y0
            o1.o r1 = r0.f66609b
            boolean r1 = r1.c()
            if (r1 != 0) goto L16
            V.P r1 = r0.f66612e
            java.lang.Object r1 = r1.f23050a
            B0.c r1 = (B0.c) r1
            int r1 = r1.f757c
            if (r1 == 0) goto L15
            goto L16
        L15:
            return
        L16:
            java.lang.String r1 = "AndroidOwner:measureAndLayout"
            android.os.Trace.beginSection(r1)
            if (r3 == 0) goto L20
            androidx.compose.ui.platform.a$l r3 = r2.f30052f1     // Catch: java.lang.Throwable -> L41
            goto L21
        L20:
            r3 = 0
        L21:
            boolean r3 = r0.j(r3)     // Catch: java.lang.Throwable -> L41
            if (r3 == 0) goto L2a
            r2.requestLayout()     // Catch: java.lang.Throwable -> L41
        L2a:
            r3 = 0
            r0.a(r3)     // Catch: java.lang.Throwable -> L41
            boolean r0 = r2.f30067l0     // Catch: java.lang.Throwable -> L41
            if (r0 == 0) goto L3b
            android.view.ViewTreeObserver r0 = r2.getViewTreeObserver()     // Catch: java.lang.Throwable -> L41
            r0.dispatchOnGlobalLayout()     // Catch: java.lang.Throwable -> L41
            r2.f30067l0 = r3     // Catch: java.lang.Throwable -> L41
        L3b:
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L41
            android.os.Trace.endSection()
            return
        L41:
            r2 = move-exception
            android.os.Trace.endSection()
            throw r2
    }

    public final void y(p291o1.E r3, long r4) {
            r2 = this;
            o1.S r0 = r2.f30082y0
            java.lang.String r1 = "AndroidOwner:measureAndLayout"
            android.os.Trace.beginSection(r1)
            r0.k(r3, r4)     // Catch: java.lang.Throwable -> L30
            o1.o r3 = r0.f66609b     // Catch: java.lang.Throwable -> L30
            boolean r3 = r3.c()     // Catch: java.lang.Throwable -> L30
            if (r3 != 0) goto L23
            r3 = 0
            r0.a(r3)     // Catch: java.lang.Throwable -> L30
            boolean r4 = r2.f30067l0     // Catch: java.lang.Throwable -> L30
            if (r4 == 0) goto L23
            android.view.ViewTreeObserver r4 = r2.getViewTreeObserver()     // Catch: java.lang.Throwable -> L30
            r4.dispatchOnGlobalLayout()     // Catch: java.lang.Throwable -> L30
            r2.f30067l0 = r3     // Catch: java.lang.Throwable -> L30
        L23:
            x1.d r2 = r2.getRectManager()     // Catch: java.lang.Throwable -> L30
            r2.a()     // Catch: java.lang.Throwable -> L30
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L30
            android.os.Trace.endSection()
            return
        L30:
            r2 = move-exception
            android.os.Trace.endSection()
            throw r2
    }

    public final boolean z(int r7) {
            r6 = this;
            r0 = 7
            if (r7 != r0) goto L4
            goto L67
        L4:
            r0 = 8
            if (r7 != r0) goto L9
            goto L67
        L9:
            java.lang.Integer r0 = T0.C2343k.c(r7)
            java.lang.String r1 = "Invalid focus direction"
            if (r0 == 0) goto L76
            int r0 = r0.intValue()
            T0.r r2 = r6.getFocusOwner()
            T0.J r2 = r2.f()
            if (r2 == 0) goto L6e
            java.lang.Integer r7 = T0.C2343k.c(r7)
            if (r7 == 0) goto L69
            int r7 = r7.intValue()
            o1.E r1 = p291o1.C5571k.g(r2)
            R1.s r1 = r1.f66469M
            r2 = 0
            if (r1 == 0) goto L37
            android.view.View r1 = r1.getInteropView()
            goto L38
        L37:
            r1 = r2
        L38:
            android.view.View r3 = r6.findFocus()
            android.view.FocusFinder r4 = android.view.FocusFinder.getInstance()
            android.view.View r6 = r6.getRootView()
            java.lang.String r5 = "null cannot be cast to non-null type android.view.ViewGroup"
            kotlin.jvm.internal.l.e(r6, r5)
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            android.view.View r6 = r4.findNextFocus(r6, r3, r7)
            if (r6 == 0) goto L5b
            if (r1 == 0) goto L5b
            boolean r7 = p312p1.E.a(r1, r6)
            r1 = 1
            if (r7 != r1) goto L5b
            goto L5c
        L5b:
            r6 = r2
        L5c:
            if (r6 == 0) goto L67
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            boolean r6 = T0.C2343k.b(r6, r7, r2)
            return r6
        L67:
            r6 = 0
            return r6
        L69:
            ai.h r6 = J3.C1336f.a(r1)
            throw r6
        L6e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "findNextViewInEmbeddedView called when owner does not have anything focused."
            r6.<init>(r7)
            throw r6
        L76:
            ai.h r6 = J3.C1336f.a(r1)
            throw r6
    }
}
