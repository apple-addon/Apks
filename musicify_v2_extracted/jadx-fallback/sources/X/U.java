package X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class U implements O.e1 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final X.S f25223A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f25224B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final W.C2638e0 f25225C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final p506z0.InterfaceC7000t0<kotlin.Unit> f25226D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final p506z0.InterfaceC7000t0<kotlin.Unit> f25227E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final p506z0.C0 f25228F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final p506z0.C0 f25229G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final p506z0.C0 f25230H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final p506z0.C0 f25231I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f25232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public X.J f25233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p506z0.C0 f25234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final X.M f25235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f25238g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f25239h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f25240i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f25241j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final O.D f25242k;
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f25243m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public W.C2640f0.b f25244n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f25245o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p506z0.C0 f25246p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public O1.c f25247q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Q.l f25248r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final p506z0.A0 f25249s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final p506z0.A0 f25250t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final p506z0.M f25251u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final W.C2640f0 f25252v;
    public final X.C2690q w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final W.C2649k f25253x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final W.C2633c f25254y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final p506z0.C0 f25255z;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.pager.PagerState", f = "PagerState.kt", l = {691, 696}, m = "scroll$suspendImpl", v = 1)
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public X.U f25256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public K.O0 f25257b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p308oi.p f25258c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f25259d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ X.U f25260e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f25261f;

        public a(X.U r1, kotlin.coroutines.Continuation<? super X.U.a> r2) {
                r0 = this;
                r0.f25260e = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f25259d = r2
                int r2 = r1.f25261f
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f25261f = r2
                X.U r2 = r1.f25260e
                r0 = 0
                java.lang.Object r1 = X.U.u(r2, r0, r0, r1)
                return r1
        }
    }

    public U(int r5, float r6) {
            r4 = this;
            r4.<init>()
            double r0 = (double) r6
            r2 = -4620693217682128896(0xbfe0000000000000, double:-0.5)
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 > 0) goto L11
            r2 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L11
            goto L27
        L11:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "currentPageOffsetFraction "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r1 = " is not within the range -0.5 to 0.5"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            R.d.a(r0)
        L27:
            U0.c r0 = new U0.c
            r1 = 0
            r0.<init>(r1)
            z0.C0 r0 = C4.f.h(r0)
            r4.f25234c = r0
            X.M r0 = new X.M
            r0.<init>(r5, r6, r4)
            r4.f25235d = r0
            r4.f25236e = r5
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r4.f25238g = r0
            Vb.A0 r6 = new Vb.A0
            r0 = 1
            r6.<init>(r4, r0)
            O.D r0 = new O.D
            r0.<init>(r6)
            r4.f25242k = r0
            r6 = 1
            r4.l = r6
            r6 = -1
            r4.f25243m = r6
            X.J r0 = X.X.f25269c
            z0.v0 r1 = p506z0.C7004v0.f86196a
            z0.C0 r2 = new z0.C0
            r2.<init>(r0, r1)
            r4.f25246p = r2
            X.X$b r0 = X.X.f25268b
            r4.f25247q = r0
            Q.l r0 = new Q.l
            r0.<init>()
            r4.f25248r = r0
            z0.A0 r0 = new z0.A0
            r0.<init>(r6)
            r4.f25249s = r0
            z0.A0 r6 = new z0.A0
            r6.<init>(r5)
            r4.f25250t = r6
            z0.G1 r5 = p506z0.G1.f85886a
            G5.e r6 = new G5.e
            r0 = 3
            r6.<init>(r4, r0)
            z0.M r6 = C4.f.g(r6, r5)
            r4.f25251u = r6
            G5.f r6 = new G5.f
            r0 = 4
            r6.<init>(r4, r0)
            C4.f.g(r6, r5)
            W.f0 r5 = new W.f0
            R4.j r6 = new R4.j
            r0 = 3
            r6.<init>(r4, r0)
            r0 = 0
            r5.<init>(r0, r6)
            r4.f25252v = r5
            C3.b r5 = new C3.b
            r5.<init>(r4)
            X.q r6 = new X.q
            Ba.K r1 = new Ba.K
            r2 = 1
            r1.<init>(r4, r2)
            r6.<init>(r5)
            r4.w = r6
            W.k r5 = new W.k
            r5.<init>()
            r4.f25253x = r5
            W.c r5 = new W.c
            r5.<init>()
            r4.f25254y = r5
            z0.C0 r5 = C4.f.h(r0)
            r4.f25255z = r5
            X.S r5 = new X.S
            r5.<init>(r4)
            r4.f25223A = r5
            r5 = 15
            r6 = 0
            long r5 = O1.b.b(r6, r6, r5)
            r4.f25224B = r5
            W.e0 r5 = new W.e0
            r5.<init>()
            r4.f25225C = r5
            z0.t0 r5 = W.B0.a()
            r4.f25226D = r5
            z0.t0 r5 = W.B0.a()
            r4.f25227E = r5
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            z0.C0 r6 = C4.f.h(r5)
            r4.f25228F = r6
            z0.C0 r6 = C4.f.h(r5)
            r4.f25229G = r6
            z0.C0 r6 = C4.f.h(r5)
            r4.f25230H = r6
            z0.C0 r5 = C4.f.h(r5)
            r4.f25231I = r5
            return
    }

    public static /* synthetic */ java.lang.Object g(X.C2677d r3, int r4, p150gi.i r5) {
            r0 = 7
            r1 = 0
            r2 = 0
            I.l0 r0 = I.C1251m.e(r2, r2, r1, r0)
            java.lang.Object r3 = r3.f(r4, r0, r5)
            return r3
    }

    public static int j(boolean r1, X.J r2) {
            int r0 = r2.f25186h
            if (r1 == 0) goto L1c
            int r0 = r0 + 1
            if (r0 >= 0) goto Lc
            r1 = 2147483647(0x7fffffff, float:NaN)
            return r1
        Lc:
            java.util.List r1 = r2.i()
            java.lang.Object r1 = p042bi.v.l0(r1)
            X.m r1 = (X.InterfaceC2686m) r1
            int r1 = r1.getIndex()
            int r1 = r1 + r0
            return r1
        L1c:
            java.util.List r1 = r2.i()
            java.lang.Object r1 = p042bi.v.b0(r1)
            X.m r1 = (X.InterfaceC2686m) r1
            int r1 = r1.getIndex()
            int r1 = r1 - r0
            int r1 = r1 + (-1)
            return r1
    }

    public static java.lang.Object u(X.U r5, K.O0 r6, p308oi.p<? super O.O0, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            boolean r0 = r8 instanceof X.U.a
            if (r0 == 0) goto L13
            r0 = r8
            X.U$a r0 = (X.U.a) r0
            int r1 = r0.f25261f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25261f = r1
            goto L18
        L13:
            X.U$a r0 = new X.U$a
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f25259d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f25261f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            X.U r5 = r0.f25256a
            p020ai.r.b(r8)
            goto L73
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            oi.p r7 = r0.f25258c
            K.O0 r6 = r0.f25257b
            X.U r5 = r0.f25256a
            p020ai.r.b(r8)
            goto L50
        L3e:
            p020ai.r.b(r8)
            r0.f25256a = r5
            r0.f25257b = r6
            r0.f25258c = r7
            r0.f25261f = r4
            java.lang.Object r8 = r5.i(r0)
            if (r8 != r1) goto L50
            goto L72
        L50:
            O.D r8 = r5.f25242k
            boolean r8 = r8.b()
            if (r8 != 0) goto L61
            int r8 = r5.l()
            z0.A0 r2 = r5.f25250t
            r2.f(r8)
        L61:
            r0.f25256a = r5
            r8 = 0
            r0.f25257b = r8
            r0.f25258c = r8
            r0.f25261f = r3
            O.D r8 = r5.f25242k
            java.lang.Object r6 = r8.a(r6, r7, r0)
            if (r6 != r1) goto L73
        L72:
            return r1
        L73:
            z0.A0 r5 = r5.f25249s
            r6 = -1
            r5.f(r6)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }

    @Override // O.e1
    public final java.lang.Object a(K.O0 r1, p308oi.p<? super O.O0, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r0 = this;
            java.lang.Object r0 = u(r0, r1, r2, r3)
            return r0
    }

    @Override // O.e1
    public final boolean b() {
            r0 = this;
            O.D r0 = r0.f25242k
            boolean r0 = r0.b()
            return r0
    }

    @Override // O.e1
    public final boolean c() {
            r0 = this;
            z0.C0 r0 = r0.f25229G
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // O.e1
    public final boolean d() {
            r0 = this;
            z0.C0 r0 = r0.f25228F
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // O.e1
    public final float e(float r1) {
            r0 = this;
            O.D r0 = r0.f25242k
            float r0 = r0.e(r1)
            return r0
    }

    public final java.lang.Object f(int r12, I.C1250l0 r13, p150gi.c r14) {
            r11 = this;
            boolean r0 = r14 instanceof X.P
            if (r0 == 0) goto L13
            r0 = r14
            X.P r0 = (X.P) r0
            int r1 = r0.f25213e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25213e = r1
            goto L18
        L13:
            X.P r0 = new X.P
            r0.<init>(r11, r14)
        L18:
            java.lang.Object r14 = r0.f25211c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f25213e
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3d
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2c
            p020ai.r.b(r14)
            goto La9
        L2c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L34:
            int r12 = r0.f25209a
            I.l r13 = r0.f25210b
            p020ai.r.b(r14)
        L3b:
            r9 = r13
            goto L65
        L3d:
            p020ai.r.b(r14)
            int r14 = r11.l()
            if (r12 != r14) goto L4f
            float r14 = r11.m()
            int r14 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r14 != 0) goto L4f
            goto L55
        L4f:
            int r14 = r11.o()
            if (r14 != 0) goto L58
        L55:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L58:
            r0.f25210b = r13
            r0.f25209a = r12
            r0.f25213e = r5
            java.lang.Object r14 = r11.i(r0)
            if (r14 != r1) goto L3b
            goto La8
        L65:
            double r13 = (double) r3
            r5 = -4620693217682128896(0xbfe0000000000000, double:-0.5)
            int r2 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r2 > 0) goto L73
            r5 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r13 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
            if (r13 > 0) goto L73
            goto L89
        L73:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "pageOffsetFraction "
            r13.<init>(r14)
            r13.append(r3)
            java.lang.String r14 = " is not within the range -0.5 to 0.5"
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            R.d.a(r13)
        L89:
            int r7 = r11.k(r12)
            int r12 = r11.q()
            float r12 = (float) r12
            float r8 = r3 * r12
            X.Q r5 = new X.Q
            r10 = 0
            r6 = r11
            r5.<init>(r6, r7, r8, r9, r10)
            r11 = 0
            r0.f25210b = r11
            r0.f25213e = r4
            K.O0 r11 = K.O0.Default
            java.lang.Object r11 = r6.a(r11, r5, r0)
            if (r11 != r1) goto La9
        La8:
            return r1
        La9:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }

    public final void h(X.J r9, boolean r10, boolean r11) {
            r8 = this;
            java.lang.Object r0 = r9.f25179a
            int r1 = r0.size()
            W.f0 r2 = r8.f25252v
            r2.f24498f = r1
            if (r10 != 0) goto L13
            boolean r1 = r8.f25232a
            if (r1 == 0) goto L13
            r8.f25233b = r9
            return
        L13:
            r1 = 1
            if (r10 == 0) goto L18
            r8.f25232a = r1
        L18:
            r10 = 0
            X.M r2 = r8.f25235d
            r3 = 0
            float r4 = r9.f25189k
            if (r11 == 0) goto L26
            z0.z0 r11 = r2.f25202c
            r11.o(r4)
            goto L7c
        L26:
            r2.getClass()
            X.l r11 = r9.f25188j
            if (r11 == 0) goto L30
            java.lang.Object r5 = r11.f25318d
            goto L31
        L30:
            r5 = r3
        L31:
            r2.f25204e = r5
            boolean r5 = r2.f25203d
            if (r5 != 0) goto L3f
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L56
        L3f:
            r2.f25203d = r1
            if (r11 == 0) goto L46
            int r11 = r11.f25315a
            goto L47
        L46:
            r11 = r10
        L47:
            z0.A0 r0 = r2.f25201b
            r0.f(r11)
            W.a0 r0 = r2.f25205f
            r0.d(r11)
            z0.z0 r11 = r2.f25202c
            r11.o(r4)
        L56:
            int r11 = r8.f25243m
            r0 = -1
            if (r11 == r0) goto L7c
            java.util.List r11 = r9.i()
            java.util.Collection r11 = (java.util.Collection) r11
            boolean r11 = r11.isEmpty()
            if (r11 != 0) goto L7c
            boolean r11 = r8.f25245o
            int r11 = j(r11, r9)
            int r2 = r8.f25243m
            if (r2 == r11) goto L7c
            r8.f25243m = r0
            W.f0$b r11 = r8.f25244n
            if (r11 == 0) goto L7a
            r11.cancel()
        L7a:
            r8.f25244n = r3
        L7c:
            z0.C0 r11 = r8.f25246p
            r11.setValue(r9)
            boolean r11 = r9.f25190m
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
            z0.C0 r0 = r8.f25228F
            r0.setValue(r11)
            X.l r11 = r9.f25187i
            if (r11 == 0) goto L93
            int r0 = r11.f25315a
            goto L94
        L93:
            r0 = r10
        L94:
            int r2 = r9.l
            if (r0 != 0) goto L9c
            if (r2 == 0) goto L9b
            goto L9c
        L9b:
            r1 = r10
        L9c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            z0.C0 r1 = r8.f25229G
            r1.setValue(r0)
            if (r11 == 0) goto Lab
            int r11 = r11.f25315a
            r8.f25236e = r11
        Lab:
            r8.f25237f = r2
            M0.g r11 = M0.g.a.a()
            if (r11 == 0) goto Lb7
            oi.l r3 = r11.e()
        Lb7:
            M0.g r0 = M0.g.a.b(r11)
            boolean r1 = r8.l     // Catch: java.lang.Throwable -> L12c
            r2 = 32
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r1 != 0) goto Lca
        Lc6:
            M0.g.a.d(r11, r0, r3)
            goto L12e
        Lca:
            int r1 = r9.f25186h     // Catch: java.lang.Throwable -> L12c
            int r6 = r8.o()     // Catch: java.lang.Throwable -> L12c
            if (r1 < r6) goto Ld3
            goto Lc6
        Ld3:
            float r1 = r8.f25241j     // Catch: java.lang.Throwable -> L12c
            float r1 = java.lang.Math.abs(r1)     // Catch: java.lang.Throwable -> L12c
            r6 = 1056964608(0x3f000000, float:0.5)
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r1 > 0) goto Le0
            goto Lc6
        Le0:
            float r1 = r8.f25241j     // Catch: java.lang.Throwable -> L12c
            X.B r6 = r8.n()     // Catch: java.lang.Throwable -> L12c
            O.D0 r6 = r6.a()     // Catch: java.lang.Throwable -> L12c
            O.D0 r7 = O.D0.Vertical     // Catch: java.lang.Throwable -> L12c
            if (r6 != r7) goto L106
            float r1 = java.lang.Math.signum(r1)     // Catch: java.lang.Throwable -> L12c
            long r6 = r8.r()     // Catch: java.lang.Throwable -> L12c
            long r6 = r6 & r4
            int r6 = (int) r6     // Catch: java.lang.Throwable -> L12c
            float r6 = java.lang.Float.intBitsToFloat(r6)     // Catch: java.lang.Throwable -> L12c
            float r6 = -r6
            float r6 = java.lang.Math.signum(r6)     // Catch: java.lang.Throwable -> L12c
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r1 != 0) goto L11e
            goto L124
        L106:
            float r1 = java.lang.Math.signum(r1)     // Catch: java.lang.Throwable -> L12c
            long r6 = r8.r()     // Catch: java.lang.Throwable -> L12c
            long r6 = r6 >> r2
            int r6 = (int) r6     // Catch: java.lang.Throwable -> L12c
            float r6 = java.lang.Float.intBitsToFloat(r6)     // Catch: java.lang.Throwable -> L12c
            float r6 = -r6
            float r6 = java.lang.Math.signum(r6)     // Catch: java.lang.Throwable -> L12c
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r1 != 0) goto L11e
            goto L124
        L11e:
            boolean r1 = r8.s()     // Catch: java.lang.Throwable -> L12c
            if (r1 == 0) goto Lc6
        L124:
            float r1 = r8.f25241j     // Catch: java.lang.Throwable -> L12c
            r8.t(r1, r9)     // Catch: java.lang.Throwable -> L12c
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L12c
            goto Lc6
        L12c:
            r8 = move-exception
            goto L162
        L12e:
            int r11 = r8.o()
            long r0 = X.X.a(r9, r11)
            r8.f25238g = r0
            r8.o()
            O.D0 r11 = O.D0.Horizontal
            O.D0 r0 = r9.f25183e
            if (r0 != r11) goto L148
            long r0 = r9.c()
            long r0 = r0 >> r2
        L146:
            int r11 = (int) r0
            goto L14e
        L148:
            long r0 = r9.c()
            long r0 = r0 & r4
            goto L146
        L14e:
            P.o$a r9 = r9.f25191n
            r9.getClass()
            int r9 = p425ui.j.h(r10, r10, r11)
            long r9 = (long) r9
            long r0 = r8.f25238g
            int r11 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r11 <= 0) goto L15f
            r9 = r0
        L15f:
            r8.f25239h = r9
            return
        L162:
            M0.g.a.d(r11, r0, r3)
            throw r8
    }

    public final java.lang.Object i(p150gi.c r3) {
            r2 = this;
            z0.C0 r0 = r2.f25246p
            java.lang.Object r0 = r0.getValue()
            X.J r1 = X.X.f25269c
            if (r0 != r1) goto L18
            W.c r2 = r2.f25254y
            java.lang.Object r2 = r2.e(r3)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L15
            return r2
        L15:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L18:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public final int k(int r3) {
            r2 = this;
            int r0 = r2.o()
            r1 = 0
            if (r0 <= 0) goto L12
            int r2 = r2.o()
            int r2 = r2 + (-1)
            int r2 = p425ui.j.h(r3, r1, r2)
            return r2
        L12:
            return r1
    }

    public final int l() {
            r0 = this;
            X.M r0 = r0.f25235d
            z0.A0 r0 = r0.f25201b
            int r0 = r0.p()
            return r0
    }

    public final float m() {
            r0 = this;
            X.M r0 = r0.f25235d
            z0.z0 r0 = r0.f25202c
            float r0 = r0.a()
            return r0
    }

    public final X.B n() {
            r0 = this;
            z0.C0 r0 = r0.f25246p
            java.lang.Object r0 = r0.getValue()
            X.B r0 = (X.B) r0
            return r0
    }

    public abstract int o();

    public final int p() {
            r0 = this;
            z0.C0 r0 = r0.f25246p
            java.lang.Object r0 = r0.getValue()
            X.J r0 = (X.J) r0
            int r0 = r0.f25180b
            return r0
    }

    public final int q() {
            r1 = this;
            int r0 = r1.p()
            z0.C0 r1 = r1.f25246p
            java.lang.Object r1 = r1.getValue()
            X.J r1 = (X.J) r1
            int r1 = r1.f25181c
            int r1 = r1 + r0
            return r1
    }

    public final long r() {
            r2 = this;
            z0.C0 r2 = r2.f25234c
            java.lang.Object r2 = r2.getValue()
            U0.c r2 = (U0.c) r2
            long r0 = r2.f21743a
            return r0
    }

    public final boolean s() {
            r4 = this;
            long r0 = r4.r()
            r2 = 32
            long r0 = r0 >> r2
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            int r0 = (int) r0
            if (r0 != 0) goto L23
            long r0 = r4.r()
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r4 = (int) r0
            float r4 = java.lang.Float.intBitsToFloat(r4)
            int r4 = (int) r4
            if (r4 != 0) goto L23
            r4 = 1
            return r4
        L23:
            r4 = 0
            return r4
    }

    public final void t(float r8, X.J r9) {
            r7 = this;
            boolean r0 = r7.l
            if (r0 != 0) goto L6
            goto L89
        L6:
            java.util.List r0 = r9.i()
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L89
            r0 = 0
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 <= 0) goto L19
            r0 = 1
            goto L1a
        L19:
            r0 = 0
        L1a:
            int r2 = j(r0, r9)
            if (r2 < 0) goto L89
            int r1 = r7.o()
            if (r2 >= r1) goto L89
            int r1 = r7.f25243m
            if (r2 == r1) goto L45
            boolean r1 = r7.f25245o
            if (r1 == r0) goto L35
            W.f0$b r1 = r7.f25244n
            if (r1 == 0) goto L35
            r1.cancel()
        L35:
            r7.f25245o = r0
            r7.f25243m = r2
            long r3 = r7.f25224B
            W.f0 r1 = r7.f25252v
            r6 = 0
            r5 = 1
            W.f0$b r1 = r1.a(r2, r3, r5, r6)
            r7.f25244n = r1
        L45:
            if (r0 == 0) goto L6b
            java.util.List r0 = r9.i()
            java.lang.Object r0 = p042bi.v.l0(r0)
            X.m r0 = (X.InterfaceC2686m) r0
            int r1 = r9.f25181c
            int r2 = r9.f25180b
            int r1 = r1 + r2
            int r0 = r0.a()
            int r0 = r0 + r1
            int r9 = r9.f25185g
            int r0 = r0 - r9
            float r9 = (float) r0
            int r8 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            if (r8 >= 0) goto L89
            W.f0$b r7 = r7.f25244n
            if (r7 == 0) goto L89
            r7.c()
            return
        L6b:
            java.util.List r0 = r9.i()
            java.lang.Object r0 = p042bi.v.b0(r0)
            X.m r0 = (X.InterfaceC2686m) r0
            int r0 = r0.a()
            int r9 = r9.f25184f
            int r9 = r9 - r0
            float r9 = (float) r9
            float r8 = -r8
            int r8 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            if (r8 >= 0) goto L89
            W.f0$b r7 = r7.f25244n
            if (r7 == 0) goto L89
            r7.c()
        L89:
            return
    }

    public final void v(float r4, int r5, boolean r6) {
            r3 = this;
            X.M r0 = r3.f25235d
            z0.A0 r1 = r0.f25201b
            int r1 = r1.p()
            z0.z0 r2 = r0.f25202c
            if (r1 != r5) goto L15
            float r1 = r2.a()
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 != 0) goto L15
            goto L1a
        L15:
            X.q r1 = r3.w
            r1.b()
        L1a:
            z0.A0 r1 = r0.f25201b
            r1.f(r5)
            W.a0 r1 = r0.f25205f
            r1.d(r5)
            r2.o(r4)
            r4 = 0
            r0.f25204e = r4
            if (r6 == 0) goto L3a
            z0.C0 r3 = r3.f25255z
            java.lang.Object r3 = r3.getValue()
            m1.C0 r3 = (p252m1.C0) r3
            if (r3 == 0) goto L39
            r3.f()
        L39:
            return
        L3a:
            z0.t0<kotlin.Unit> r3 = r3.f25227E
            W.B0.b(r3)
            return
    }
}
