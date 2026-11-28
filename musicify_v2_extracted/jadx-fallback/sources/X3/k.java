package X3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements z3.V.b {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final X3.ExecutorC2708b f25678u = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f25679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X3.k.f f25680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.util.SparseArray<X3.k.c> f25681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f25682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final X3.C2711e f25683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C3.Q f25684f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArraySet<X3.k.d> f25685g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f25686h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final X3.p f25687i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C3.T<X3.k.g> f25688j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p509z3.r f25689k;
    public C3.InterfaceC1001t l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public X3.n f25690m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public android.util.Pair<android.view.Surface, C3.L> f25691n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f25692o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f25693p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f25694q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f25695r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f25696s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f25697t;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f25698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final X3.o f25699b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public X3.k.f f25700c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f25701d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public C3.Q f25702e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f25703f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f25704g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final X3.p f25705h;

        public a(android.content.Context r1, X3.o r2) {
                r0 = this;
                r0.<init>()
                android.content.Context r1 = r1.getApplicationContext()
                r0.f25698a = r1
                r0.f25699b = r2
                r1 = 15000(0x3a98, double:7.411E-320)
                r0.f25704g = r1
                X3.p r1 = new X3.p
                r1.<init>()
                r0.f25705h = r1
                C3.Q r1 = C3.InterfaceC0992j.f1768a
                r0.f25702e = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b implements X3.J.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ X3.k f25706b;

        public b(X3.k r1) {
                r0 = this;
                r0.<init>()
                r0.f25706b = r1
                return
        }

        @Override // X3.J.a
        public final void a() {
                r1 = this;
                X3.k r1 = r1.f25706b
                java.util.concurrent.CopyOnWriteArraySet<X3.k$d> r1 = r1.f25685g
                java.util.Iterator r1 = r1.iterator()
            L8:
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L18
                java.lang.Object r0 = r1.next()
                X3.k$d r0 = (X3.k.d) r0
                r0.a()
                goto L8
            L18:
                return
        }

        @Override // X3.J.a
        public final void d() {
                r1 = this;
                X3.k r1 = r1.f25706b
                java.util.concurrent.CopyOnWriteArraySet<X3.k$d> r1 = r1.f25685g
                java.util.Iterator r1 = r1.iterator()
            L8:
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L18
                java.lang.Object r0 = r1.next()
                X3.k$d r0 = (X3.k.d) r0
                r0.d()
                goto L8
            L18:
                return
        }

        @Override // X3.J.a
        public final void onVideoSizeChanged(p509z3.W r2) {
                r1 = this;
                X3.k r1 = r1.f25706b
                java.util.concurrent.CopyOnWriteArraySet<X3.k$d> r1 = r1.f25685g
                java.util.Iterator r1 = r1.iterator()
            L8:
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L18
                java.lang.Object r0 = r1.next()
                X3.k$d r0 = (X3.k.d) r0
                r0.onVideoSizeChanged(r2)
                goto L8
            L18:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c implements X3.J, X3.k.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f25707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Uf.E<java.lang.Object> f25708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p509z3.r f25709c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f25710d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f25711e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f25712f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public X3.J.a f25713g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public java.util.concurrent.Executor f25714h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f25715i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ X3.k f25716j;

        public c(X3.k r1, android.content.Context r2) {
                r0 = this;
                r0.<init>()
                r0.f25716j = r1
                boolean r1 = C3.d0.J(r2)
                if (r1 == 0) goto Ld
                r1 = 1
                goto Le
            Ld:
                r1 = 5
            Le:
                r0.f25707a = r1
                Uf.E$b r1 = Uf.E.f22670b
                Uf.l0 r1 = Uf.l0.f22820e
                r0.f25708b = r1
                r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r0.f25711e = r1
                X3.J$a$a r1 = X3.J.a.f25574a
                r0.f25713g = r1
                X3.b r1 = X3.k.f25678u
                r0.f25714h = r1
                return
        }

        @Override // X3.k.d
        public final void a() {
                r3 = this;
                X3.J$a r0 = r3.f25713g
                java.util.concurrent.Executor r3 = r3.f25714h
                java.util.Objects.requireNonNull(r0)
                J4.Z0 r1 = new J4.Z0
                r2 = 2
                r1.<init>(r0, r2)
                r3.execute(r1)
                return
        }

        @Override // X3.J
        public final void b() {
                r1 = this;
                boolean r0 = r1.f25715i
                if (r0 != 0) goto L5
                return
            L5:
                X3.k r1 = r1.f25716j
                r0 = 0
                X3.k.a(r1, r0)
                r1 = 0
                throw r1
        }

        @Override // X3.J
        public final android.view.Surface c() {
                r0 = this;
                boolean r0 = r0.f25715i
                F3.m.y(r0)
                r0 = 0
                throw r0
        }

        @Override // X3.k.d
        public final void d() {
                r3 = this;
                X3.J$a r0 = r3.f25713g
                java.util.concurrent.Executor r3 = r3.f25714h
                java.util.Objects.requireNonNull(r0)
                J4.Y0 r1 = new J4.Y0
                r2 = 1
                r1.<init>(r0, r2)
                r3.execute(r1)
                return
        }

        @Override // X3.J
        public final void e(long r1) {
                r0 = this;
                r0.f25710d = r1
                return
        }

        @Override // X3.J
        public final void f() {
                r4 = this;
                long r0 = r4.f25711e
                X3.k r4 = r4.f25716j
                long r2 = r4.f25694q
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 < 0) goto L12
                X3.e r0 = r4.f25683e
                r0.f()
                r0 = 1
                r4.f25695r = r0
            L12:
                return
        }

        @Override // X3.J
        public final void g(java.util.List<java.lang.Object> r2) {
                r1 = this;
                Uf.E<java.lang.Object> r0 = r1.f25708b
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L9
                goto L16
            L9:
                Uf.E r2 = Uf.E.y(r2)
                r1.f25708b = r2
                z3.r r2 = r1.f25709c
                if (r2 == 0) goto L16
                r1.w(r2)
            L16:
                return
        }

        @Override // X3.J
        public final boolean h(boolean r3) {
                r2 = this;
                r0 = 0
                r1 = 1
                if (r3 == 0) goto La
                boolean r3 = r2.f25715i
                if (r3 == 0) goto La
                r3 = r1
                goto Lb
            La:
                r3 = r0
            Lb:
                X3.k r2 = r2.f25716j
                if (r3 == 0) goto L14
                int r3 = r2.f25692o
                if (r3 != 0) goto L14
                r0 = r1
            L14:
                X3.e r2 = r2.f25683e
                X3.o r2 = r2.f25580a
                boolean r2 = r2.b(r0)
                return r2
        }

        @Override // X3.J
        public final void i() {
                r11 = this;
                X3.k r11 = r11.f25716j
                C3.T<X3.k$g> r0 = r11.f25688j
                int r0 = r0.h()
                X3.e r1 = r11.f25683e
                if (r0 != 0) goto L10
                r1.i()
                return
            L10:
                C3.T r0 = new C3.T
                r0.<init>()
                r2 = 1
                r3 = r2
            L17:
                C3.T<X3.k$g> r4 = r11.f25688j
                int r4 = r4.h()
                if (r4 <= 0) goto L49
                C3.T<X3.k$g> r4 = r11.f25688j
                java.lang.Object r4 = r4.e()
                X3.k$g r4 = (X3.k.g) r4
                r4.getClass()
                if (r3 == 0) goto L43
                int r3 = r4.f25720b
                if (r3 == 0) goto L37
                if (r3 != r2) goto L33
                goto L37
            L33:
                r1.i()
                goto L42
            L37:
                X3.k$g r5 = new X3.k$g
                long r9 = r4.f25721c
                long r6 = r4.f25719a
                r8 = 0
                r5.<init>(r6, r8, r9)
                r4 = r5
            L42:
                r3 = 0
            L43:
                long r5 = r4.f25721c
                r0.a(r5, r4)
                goto L17
            L49:
                r11.f25688j = r0
                return
        }

        @Override // X3.J
        public final boolean isEnded() {
                r1 = this;
                boolean r0 = r1.f25715i
                if (r0 == 0) goto L18
                X3.k r1 = r1.f25716j
                int r0 = r1.f25692o
                if (r0 != 0) goto L18
                boolean r0 = r1.f25695r
                if (r0 == 0) goto L18
                X3.e r1 = r1.f25683e
                boolean r1 = r1.isEnded()
                if (r1 == 0) goto L18
                r1 = 1
                return r1
            L18:
                r1 = 0
                return r1
        }

        @Override // X3.J
        public final boolean isInitialized() {
                r0 = this;
                boolean r0 = r0.f25715i
                return r0
        }

        @Override // X3.J
        public final void j(float r2) {
                r1 = this;
                X3.k r1 = r1.f25716j
                X3.p r0 = r1.f25687i
                r0.c(r2)
                X3.e r1 = r1.f25683e
                r1.j(r2)
                return
        }

        @Override // X3.J
        public final void k(p509z3.r r7, long r8, int r10, java.util.List r11) {
                r6 = this;
                boolean r0 = r6.f25715i
                F3.m.y(r0)
                Uf.E r11 = Uf.E.y(r11)
                r6.f25708b = r11
                r11 = 1
                r6.f25709c = r7
                X3.k r0 = r6.f25716j
                r1 = 0
                r0.f25695r = r1
                r6.w(r7)
                long r2 = r6.f25711e
                r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r7 != 0) goto L22
                goto L23
            L22:
                r11 = r1
            L23:
                boolean r7 = r0.f25682d
                if (r7 != 0) goto L2b
                if (r11 == 0) goto L2a
                goto L2b
            L2a:
                return
            L2b:
                if (r11 == 0) goto L30
                r1 = -4611686018427387904(0xc000000000000000, double:-2.0)
                goto L34
            L30:
                r4 = 1
                long r1 = r2 + r4
            L34:
                C3.T<X3.k$g> r0 = r0.f25688j
                r7 = r6
                X3.k$g r6 = new X3.k$g
                long r3 = r7.f25710d
                long r7 = r8 + r3
                r9 = r10
                r10 = r1
                r6.<init>(r7, r9, r10)
                r0.a(r10, r6)
                return
        }

        @Override // X3.J
        public final void l() {
                r1 = this;
                X3.k r1 = r1.f25716j
                boolean r0 = r1.f25682d
                if (r0 == 0) goto Lb
                X3.e r1 = r1.f25683e
                r1.l()
            Lb:
                return
        }

        @Override // X3.J
        public final void m() {
                r1 = this;
                X3.k r1 = r1.f25716j
                boolean r0 = r1.f25682d
                if (r0 == 0) goto Lb
                X3.e r1 = r1.f25683e
                r1.m()
            Lb:
                return
        }

        @Override // X3.J
        public final void n(int r1) {
                r0 = this;
                X3.k r0 = r0.f25716j
                X3.e r0 = r0.f25683e
                r0.n(r1)
                return
        }

        @Override // X3.J
        public final void o() {
                r3 = this;
                X3.k r3 = r3.f25716j
                r3.getClass()
                C3.L r0 = C3.L.f1641c
                int r1 = r0.f1642a
                r2 = 0
                int r0 = r0.f1643b
                r3.b(r2, r1, r0)
                r3.f25691n = r2
                return
        }

        @Override // X3.k.d
        public final void onVideoSizeChanged(p509z3.W r4) {
                r3 = this;
                X3.J$a r0 = r3.f25713g
                java.util.concurrent.Executor r3 = r3.f25714h
                X3.l r1 = new X3.l
                r2 = 0
                r1.<init>(r0, r2, r4)
                r3.execute(r1)
                return
        }

        @Override // X3.J
        public final void p(android.view.Surface r2, C3.L r3) {
                r1 = this;
                X3.k r1 = r1.f25716j
                android.util.Pair<android.view.Surface, C3.L> r0 = r1.f25691n
                if (r0 == 0) goto L1d
                java.lang.Object r0 = r0.first
                android.view.Surface r0 = (android.view.Surface) r0
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L1d
                android.util.Pair<android.view.Surface, C3.L> r0 = r1.f25691n
                java.lang.Object r0 = r0.second
                C3.L r0 = (C3.L) r0
                boolean r0 = r0.equals(r3)
                if (r0 == 0) goto L1d
                return
            L1d:
                android.util.Pair r0 = android.util.Pair.create(r2, r3)
                r1.f25691n = r0
                int r0 = r3.f1642a
                int r3 = r3.f1643b
                r1.b(r2, r0, r3)
                return
        }

        @Override // X3.J
        public final void q(boolean r5) {
                r4 = this;
                boolean r0 = r4.f25715i
                X3.k r1 = r4.f25716j
                if (r0 != 0) goto L11
                r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r4.f25711e = r2
                X3.k.a(r1, r5)
                return
            L11:
                r4 = 0
                throw r4
        }

        @Override // X3.J
        public final boolean r(long r9, X3.C2715i.a r11) {
                r8 = this;
                boolean r0 = r8.f25715i
                F3.m.y(r0)
                long r0 = r8.f25710d
                long r9 = r9 + r0
                X3.k r0 = r8.f25716j
                X3.p r1 = r0.f25687i
                long r2 = r1.f25741a
                r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r6 != 0) goto L19
                r9 = r4
                goto L23
            L19:
                long r6 = r1.f25742b
                double r6 = (double) r6
                long r9 = r9 - r2
                double r9 = (double) r9
                double r1 = r1.f25743c
                double r9 = r9 * r1
                double r9 = r9 + r6
                long r9 = (long) r9
            L23:
                int r1 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
                r2 = 1
                if (r1 == 0) goto L3e
                long r6 = r0.f25686h
                int r1 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
                if (r1 == 0) goto L3e
                int r9 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
                if (r9 >= 0) goto L3e
                int r9 = r8.f25712f
                r10 = 2
                if (r9 >= r10) goto L3e
                int r9 = r9 + r2
                r8.f25712f = r9
                r11.b()
                return r2
            L3e:
                int r8 = r0.f25696s
                r9 = -1
                r10 = 0
                if (r8 == r9) goto L4b
                int r9 = r0.f25697t
                if (r8 == r9) goto L49
                goto L4b
            L49:
                r8 = 0
                throw r8
            L4b:
                return r10
        }

        @Override // X3.J
        public final void release() {
                r2 = this;
                X3.k r2 = r2.f25716j
                int r0 = r2.f25693p
                r1 = 2
                if (r0 != r1) goto L8
                return
            L8:
                C3.t r0 = r2.l
                if (r0 == 0) goto Lf
                r0.b()
            Lf:
                r0 = 0
                r2.f25691n = r0
                r2.f25693p = r1
                return
        }

        @Override // X3.J
        public final void render(long r3, long r5) throws X3.J.c {
                r2 = this;
                long r0 = r2.f25710d
                long r3 = r3 + r0
                X3.k r2 = r2.f25716j
                X3.e r2 = r2.f25683e
                r2.render(r3, r5)
                return
        }

        @Override // X3.J
        public final void s(X3.C2714h r1, Zf.h r2) {
                r0 = this;
                r0.f25713g = r1
                r0.f25714h = r2
                return
        }

        @Override // X3.J
        public final void t(X3.n r1) {
                r0 = this;
                X3.k r0 = r0.f25716j
                r0.f25690m = r1
                X3.e r0 = r0.f25683e
                r0.f25589j = r1
                return
        }

        @Override // X3.J
        public final boolean u(p509z3.r r19) throws X3.J.c {
                r18 = this;
                r0 = r18
                r1 = r19
                boolean r2 = r0.f25715i
                r3 = 1
                r2 = r2 ^ r3
                F3.m.y(r2)
                java.lang.String r2 = "Color transfer "
                X3.k r0 = r0.f25716j
                int r4 = r0.f25693p
                r5 = 0
                if (r4 != 0) goto L16
                r4 = r3
                goto L17
            L16:
                r4 = r5
            L17:
                F3.m.y(r4)
                z3.l r4 = r1.f86883E
                if (r4 == 0) goto L25
                boolean r6 = r4.d()
                if (r6 == 0) goto L25
                goto L27
            L25:
                z3.l r4 = p509z3.C7049l.f86771h
            L27:
                java.lang.String r6 = "EGL_EXT_gl_colorspace_bt2020_pq"
                r7 = 33
                r8 = 7
                int r9 = r4.f86779c
                if (r9 != r8) goto L5c
                int r10 = android.os.Build.VERSION.SDK_INT     // Catch: C3.C1000s.a -> L5a
                r11 = 34
                if (r10 >= r11) goto L5c
                if (r10 < r7) goto L40
                boolean r10 = C3.C1000s.c(r6)     // Catch: C3.C1000s.a -> L5a
                if (r10 == 0) goto L40
                r10 = r3
                goto L41
            L40:
                r10 = r5
            L41:
                if (r10 != 0) goto L44
                goto L5c
            L44:
                int r12 = r4.f86777a     // Catch: C3.C1000s.a -> L5a
                int r13 = r4.f86778b     // Catch: C3.C1000s.a -> L5a
                byte[] r2 = r4.f86780d     // Catch: C3.C1000s.a -> L5a
                int r15 = r4.f86781e     // Catch: C3.C1000s.a -> L5a
                int r3 = r4.f86782f     // Catch: C3.C1000s.a -> L5a
                z3.l r11 = new z3.l     // Catch: C3.C1000s.a -> L5a
                r14 = 6
                r17 = r2
                r16 = r3
                r11.<init>(r12, r13, r14, r15, r16, r17)     // Catch: C3.C1000s.a -> L5a
                r4 = r11
                goto L98
            L5a:
                r0 = move-exception
                goto Lba
            L5c:
                r10 = 6
                if (r9 != r10) goto L6c
                int r8 = android.os.Build.VERSION.SDK_INT     // Catch: C3.C1000s.a -> L5a
                if (r8 < r7) goto L6a
                boolean r6 = C3.C1000s.c(r6)     // Catch: C3.C1000s.a -> L5a
                if (r6 == 0) goto L6a
                goto L74
            L6a:
                r3 = r5
                goto L74
            L6c:
                if (r9 != r8) goto L74
                java.lang.String r3 = "EGL_EXT_gl_colorspace_bt2020_hlg"
                boolean r3 = C3.C1000s.c(r3)     // Catch: C3.C1000s.a -> L5a
            L74:
                if (r3 == 0) goto L80
                r2 = 2
                if (r9 == r2) goto L7d
                r2 = 10
                if (r9 != r2) goto L98
            L7d:
                z3.l r4 = p509z3.C7049l.f86771h     // Catch: C3.C1000s.a -> L5a
                goto L98
            L80:
                java.util.Locale r3 = java.util.Locale.US     // Catch: C3.C1000s.a -> L5a
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: C3.C1000s.a -> L5a
                r3.<init>(r2)     // Catch: C3.C1000s.a -> L5a
                r3.append(r9)     // Catch: C3.C1000s.a -> L5a
                java.lang.String r2 = " is not supported. Falling back to OpenGl tone mapping."
                r3.append(r2)     // Catch: C3.C1000s.a -> L5a
                java.lang.String r2 = r3.toString()     // Catch: C3.C1000s.a -> L5a
                C3.C1005x.g(r2)     // Catch: C3.C1000s.a -> L5a
                z3.l r4 = p509z3.C7049l.f86771h     // Catch: C3.C1000s.a -> L5a
            L98:
                android.os.Looper r1 = android.os.Looper.myLooper()
                r1.getClass()
                C3.Q r2 = r0.f25684f
                r3 = 0
                C3.S r1 = r2.createHandler(r1, r3)
                r0.l = r1
                I3.T r2 = new I3.T
                r2.<init>(r1)
                X3.k$f r1 = r0.f25680b
                android.content.Context r3 = r0.f25679a
                z3.V r0 = r1.a(r3, r4, r0, r2)
                r0.f()
                r0 = 0
                throw r0
            Lba:
                X3.J$c r2 = new X3.J$c
                r2.<init>(r0, r1)
                throw r2
        }

        @Override // X3.J
        public final void v(boolean r2) {
                r1 = this;
                X3.k r1 = r1.f25716j
                boolean r0 = r1.f25682d
                if (r0 == 0) goto Lb
                X3.e r1 = r1.f25683e
                r1.v(r2)
            Lb:
                return
        }

        public final void w(p509z3.r r2) {
                r1 = this;
                z3.r$a r1 = r2.a()
                z3.l r2 = r2.f86883E
                if (r2 == 0) goto Lf
                boolean r0 = r2.d()
                if (r0 == 0) goto Lf
                goto L11
            Lf:
                z3.l r2 = p509z3.C7049l.f86771h
            L11:
                r1.f86929D = r2
                r1.a()
                r1 = 0
                throw r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        default void a() {
                r0 = this;
                return
        }

        default void d() {
                r0 = this;
                return
        }

        default void onVideoSizeChanged(p509z3.W r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements z3.U.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Tf.r<java.lang.Class<?>> f25717a = null;

        static {
                X3.m r0 = new X3.m
                r0.<init>()
                Tf.r r0 = Tf.s.a(r0)
                X3.k.e.f25717a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements z3.V.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final X3.k.e f25718a;

        public f() {
                r1 = this;
                r1.<init>()
                X3.k$e r0 = new X3.k$e
                r0.<init>()
                r1.f25718a = r0
                return
        }

        @Override // z3.V.a
        public final p509z3.V a(android.content.Context r3, p509z3.C7049l r4, z3.V.b r5, I3.T r6) {
                r2 = this;
                java.lang.String r0 = "androidx.media3.effect.SingleInputVideoGraph$Factory"
                java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.Exception -> L21
                java.lang.Class<z3.U$b> r1 = z3.U.b.class
                java.lang.Class[] r1 = new java.lang.Class[]{r1}     // Catch: java.lang.Exception -> L21
                java.lang.reflect.Constructor r0 = r0.getConstructor(r1)     // Catch: java.lang.Exception -> L21
                X3.k$e r2 = r2.f25718a     // Catch: java.lang.Exception -> L21
                java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Exception -> L21
                java.lang.Object r2 = r0.newInstance(r2)     // Catch: java.lang.Exception -> L21
                z3.V$a r2 = (z3.V.a) r2     // Catch: java.lang.Exception -> L21
                z3.V r2 = r2.a(r3, r4, r5, r6)
                return r2
            L21:
                r2 = move-exception
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                r3.<init>(r2)
                throw r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f25719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f25720b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f25721c;

        public g(long r1, int r3, long r4) {
                r0 = this;
                r0.<init>()
                r0.f25719a = r1
                r0.f25720b = r3
                r0.f25721c = r4
                return
        }
    }

    static {
            X3.b r0 = new X3.b
            r0.<init>()
            X3.k.f25678u = r0
            return
    }

    public k(X3.k.a r7) {
            r6 = this;
            r6.<init>()
            android.content.Context r0 = r7.f25698a
            r6.f25679a = r0
            C3.T r0 = new C3.T
            r0.<init>()
            r6.f25688j = r0
            X3.k$f r0 = r7.f25700c
            r0.getClass()
            r6.f25680b = r0
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            r6.f25681c = r0
            Uf.E$b r0 = Uf.E.f22670b
            Uf.l0 r0 = Uf.l0.f22820e
            boolean r0 = r7.f25701d
            r6.f25682d = r0
            C3.Q r0 = r7.f25702e
            r6.f25684f = r0
            long r1 = r7.f25704g
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L35
            long r1 = -r1
            goto L36
        L35:
            r1 = r3
        L36:
            r6.f25686h = r1
            X3.p r1 = r7.f25705h
            r6.f25687i = r1
            X3.e r2 = new X3.e
            X3.o r7 = r7.f25699b
            r2.<init>(r7, r1, r0)
            r6.f25683e = r2
            java.util.concurrent.CopyOnWriteArraySet r7 = new java.util.concurrent.CopyOnWriteArraySet
            r7.<init>()
            r6.f25685g = r7
            z3.r$a r7 = new z3.r$a
            r7.<init>()
            z3.r r0 = new z3.r
            r0.<init>(r7)
            r6.f25689k = r0
            r6.f25694q = r3
            r7 = -1
            r6.f25696s = r7
            r7 = 0
            r6.f25693p = r7
            return
    }

    public static void a(X3.k r8, boolean r9) {
            r0 = 1
            int r1 = r8.f25693p
            if (r1 != r0) goto L56
            int r1 = r8.f25692o
            int r1 = r1 + r0
            r8.f25692o = r1
            X3.e r2 = r8.f25683e
            r2.q(r9)
        Lf:
            C3.T<X3.k$g> r1 = r8.f25688j
            int r1 = r1.h()
            if (r1 <= r0) goto L1d
            C3.T<X3.k$g> r1 = r8.f25688j
            r1.e()
            goto Lf
        L1d:
            C3.T<X3.k$g> r1 = r8.f25688j
            int r1 = r1.h()
            if (r1 != r0) goto L3d
            C3.T<X3.k$g> r1 = r8.f25688j
            java.lang.Object r1 = r1.e()
            X3.k$g r1 = (X3.k.g) r1
            r1.getClass()
            Uf.E$b r3 = Uf.E.f22670b
            Uf.l0 r7 = Uf.l0.f22820e
            z3.r r3 = r8.f25689k
            long r4 = r1.f25719a
            int r6 = r1.f25720b
            r2.k(r3, r4, r6, r7)
        L3d:
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r8.f25694q = r1
            if (r9 == 0) goto L49
            r9 = 0
            r8.f25695r = r9
        L49:
            C3.t r9 = r8.l
            r9.getClass()
            I3.y r1 = new I3.y
            r1.<init>(r8, r0)
            r9.post(r1)
        L56:
            return
    }

    public final void b(android.view.Surface r1, int r2, int r3) {
            r0 = this;
            return
    }
}
