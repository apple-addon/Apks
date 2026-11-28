package p251m0;

/* JADX INFO: renamed from: m0.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5424d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p233l0.m1 f64684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p507z1.Q f64685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f64686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f64687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p251m0.C5430j f64688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p213k0.b f64689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p233l0.G0 f64690g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f64691h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p233l0.p1 f64692i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.String f64693j;

    public C5424d(p233l0.m1 r1, p507z1.Q r2, boolean r3, float r4, p251m0.C5430j r5) {
            r0 = this;
            r0.<init>()
            r0.f64684a = r1
            r0.f64685b = r2
            r0.f64686c = r3
            r0.f64687d = r4
            r0.f64688e = r5
            M0.g r2 = M0.g.a.a()
            if (r2 == 0) goto L18
            oi.l r3 = r2.e()
            goto L19
        L18:
            r3 = 0
        L19:
            M0.g r4 = M0.g.a.b(r2)
            k0.b r5 = r1.d()     // Catch: java.lang.Throwable -> L3f
            r0.f64689f = r5     // Catch: java.lang.Throwable -> L3f
            z0.C0 r1 = r1.f63329e     // Catch: java.lang.Throwable -> L3f
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L3f
            l0.G0 r1 = (p233l0.G0) r1     // Catch: java.lang.Throwable -> L3f
            r0.f64690g = r1     // Catch: java.lang.Throwable -> L3f
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L3f
            M0.g.a.d(r2, r4, r3)
            long r1 = r5.f61739d
            r0.f64691h = r1
            java.lang.CharSequence r1 = r5.f61738c
            java.lang.String r1 = r1.toString()
            r0.f64693j = r1
            return
        L3f:
            r0 = move-exception
            M0.g.a.d(r2, r4, r3)
            throw r0
    }

    public final void a() {
            r9 = this;
            java.lang.String r0 = r9.f64693j
            int r0 = r0.length()
            if (r0 <= 0) goto L44
            k0.b r0 = r9.f64689f
            long r1 = r0.f61739d
            boolean r1 = p507z1.W.d(r1)
            l0.m1 r2 = r9.f64684a
            if (r1 != 0) goto L18
            r2.c()
            goto L38
        L18:
            r1 = 32
            long r3 = r0.f61739d
            long r0 = r3 >> r1
            int r0 = (int) r0
            long r3 = r9.f64691h
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            int r1 = (int) r3
            long r5 = Nj.C1727u0.d(r0, r1)
            boolean r0 = r9.f64686c
            r7 = r0 ^ 1
            l0.m1 r3 = r9.f64684a
            java.lang.String r4 = ""
            r8 = 4
            p233l0.m1.i(r3, r4, r5, r7, r8)
        L38:
            k0.b r0 = r2.d()
            long r0 = r0.f61739d
            r9.f64691h = r0
            l0.p1 r0 = p233l0.p1.Start
            r9.f64692i = r0
        L44:
            return
    }

    public final boolean b() {
            r6 = this;
            r0 = 1
            z1.Q r1 = r6.f64685b
            if (r1 == 0) goto L1e
            long r2 = r6.f64691h
            int r6 = p507z1.W.f86328c
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            int r6 = (int) r2
            K1.g r6 = r1.i(r6)
            if (r6 != 0) goto L17
            goto L1e
        L17:
            K1.g r1 = K1.g.Ltr
            if (r6 != r1) goto L1c
            return r0
        L1c:
            r6 = 0
            return r6
        L1e:
            return r0
    }

    public final int c(p507z1.Q r8, int r9) {
            r7 = this;
            long r0 = r7.f64691h
            int r2 = p507z1.W.f86328c
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r0 = (int) r0
            m0.j r1 = r7.f64688e
            float r4 = r1.f64717a
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 == 0) goto L1d
            U0.d r4 = r8.c(r0)
            float r4 = r4.f21745a
            r1.f64717a = r4
        L1d:
            z1.s r4 = r8.f86314b
            int r0 = r4.d(r0)
            int r0 = r0 + r9
            if (r0 >= 0) goto L29
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            return r7
        L29:
            z1.s r9 = r8.f86314b
            int r4 = r9.f86402f
            if (r0 < r4) goto L33
            r7 = 2147483647(0x7fffffff, float:NaN)
            return r7
        L33:
            float r4 = r9.b(r0)
            r5 = 1
            float r6 = (float) r5
            float r4 = r4 - r6
            float r1 = r1.f64717a
            boolean r6 = r7.b()
            if (r6 == 0) goto L4a
            float r6 = r8.g(r0)
            int r6 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r6 >= 0) goto L58
        L4a:
            boolean r7 = r7.b()
            if (r7 != 0) goto L5d
            float r7 = r8.f(r0)
            int r7 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r7 > 0) goto L5d
        L58:
            int r7 = r9.c(r0, r5)
            return r7
        L5d:
            int r7 = java.lang.Float.floatToRawIntBits(r1)
            long r7 = (long) r7
            int r0 = java.lang.Float.floatToRawIntBits(r4)
            long r0 = (long) r0
            r4 = 32
            long r7 = r7 << r4
            long r0 = r0 & r2
            long r7 = r7 | r0
            int r7 = r9.g(r7)
            return r7
    }

    public final int d(int r7) {
            r6 = this;
            k0.b r0 = r6.f64689f
            long r0 = r0.f61739d
            int r2 = p507z1.W.f86328c
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r0 = (int) r0
            z1.Q r1 = r6.f64685b
            if (r1 == 0) goto L61
            float r6 = r6.f64687d
            boolean r4 = java.lang.Float.isNaN(r6)
            if (r4 == 0) goto L1a
            goto L61
        L1a:
            U0.d r0 = r1.c(r0)
            float r7 = (float) r7
            float r6 = r6 * r7
            r7 = 0
            U0.d r6 = r0.j(r7, r6)
            z1.s r7 = r1.f86314b
            float r0 = r6.f21746b
            int r1 = r7.e(r0)
            float r1 = r7.b(r1)
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            float r4 = r6.f21748d
            float r1 = r4 - r1
            float r1 = java.lang.Math.abs(r1)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L4b
            long r0 = r6.f()
            int r6 = r7.g(r0)
            return r6
        L4b:
            float r6 = r6.f21745a
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r0 = (long) r6
            int r6 = java.lang.Float.floatToRawIntBits(r4)
            long r4 = (long) r6
            r6 = 32
            long r0 = r0 << r6
            long r2 = r2 & r4
            long r0 = r0 | r2
            int r6 = r7.g(r0)
            return r6
        L61:
            return r0
    }

    public final void e() {
            r6 = this;
            r0 = 2147483647(0x7fffffff, float:NaN)
            z1.Q r1 = r6.f64685b
            if (r1 == 0) goto Ld
            r2 = 1
            int r1 = r6.c(r1, r2)
            goto Le
        Ld:
            r1 = r0
        Le:
            if (r1 != r0) goto L16
            m0.j r0 = r6.f64688e
            r2 = 2143289344(0x7fc00000, float:NaN)
            r0.f64717a = r2
        L16:
            java.lang.String r0 = r6.f64693j
            int r2 = r0.length()
            if (r2 <= 0) goto L53
            long r2 = r6.f64691h
            int r4 = p507z1.W.f86328c
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            int r2 = (int) r2
            int r0 = r0.length()
            if (r1 <= r0) goto L30
            r1 = r0
        L30:
            l0.m1 r0 = r6.f64684a
            long r0 = p251m0.K.a(r1, r2, r0)
            r3 = 32
            long r3 = r0 >> r3
            int r3 = (int) r3
            l0.p1 r0 = p251m0.C5422b.a(r0)
            if (r3 != r2) goto L49
            long r1 = r6.f64691h
            boolean r1 = p507z1.W.d(r1)
            if (r1 != 0) goto L4f
        L49:
            long r1 = Nj.C1727u0.d(r3, r3)
            r6.f64691h = r1
        L4f:
            if (r0 == 0) goto L53
            r6.f64692i = r0
        L53:
            return
    }

    public final void f() {
            r6 = this;
            java.lang.String r0 = r6.f64693j
            int r0 = r0.length()
            if (r0 <= 0) goto L3b
            long r0 = r6.f64691h
            int r2 = p507z1.W.f86328c
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r0 = (int) r0
            r1 = 1
            int r1 = r6.d(r1)
            l0.m1 r2 = r6.f64684a
            long r1 = p251m0.K.a(r1, r0, r2)
            r3 = 32
            long r3 = r1 >> r3
            int r3 = (int) r3
            l0.p1 r1 = p251m0.C5422b.a(r1)
            if (r3 != r0) goto L31
            long r4 = r6.f64691h
            boolean r0 = p507z1.W.d(r4)
            if (r0 != 0) goto L37
        L31:
            long r2 = Nj.C1727u0.d(r3, r3)
            r6.f64691h = r2
        L37:
            if (r1 == 0) goto L3b
            r6.f64692i = r1
        L3b:
            return
    }

    public final void g() {
            r6 = this;
            m0.j r0 = r6.f64688e
            r1 = 2143289344(0x7fc00000, float:NaN)
            r0.f64717a = r1
            java.lang.String r0 = r6.f64693j
            int r1 = r0.length()
            if (r1 <= 0) goto L40
            long r1 = r6.f64691h
            int r3 = p507z1.W.f86328c
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            int r1 = (int) r1
            int r0 = Fi.i.g(r1, r0)
            l0.m1 r2 = r6.f64684a
            long r2 = p251m0.K.a(r0, r1, r2)
            r0 = 32
            long r4 = r2 >> r0
            int r0 = (int) r4
            l0.p1 r2 = p251m0.C5422b.a(r2)
            if (r0 != r1) goto L36
            long r3 = r6.f64691h
            boolean r1 = p507z1.W.d(r3)
            if (r1 != 0) goto L3c
        L36:
            long r0 = Nj.C1727u0.d(r0, r0)
            r6.f64691h = r0
        L3c:
            if (r2 == 0) goto L40
            r6.f64692i = r2
        L40:
            return
    }

    public final void h() {
            r6 = this;
            m0.j r0 = r6.f64688e
            r1 = 2143289344(0x7fc00000, float:NaN)
            r0.f64717a = r1
            java.lang.String r0 = r6.f64693j
            int r1 = r0.length()
            if (r1 <= 0) goto L56
            long r1 = r6.f64691h
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r1
            int r3 = (int) r3
            int r1 = p507z1.W.f(r1)
            int r1 = p287ni.a.d(r1, r0)
            long r4 = r6.f64691h
            int r2 = p507z1.W.f(r4)
            if (r1 != r2) goto L33
            int r2 = r0.length()
            if (r1 == r2) goto L33
            int r1 = r1 + 1
            int r1 = p287ni.a.d(r1, r0)
        L33:
            l0.m1 r0 = r6.f64684a
            long r0 = p251m0.K.a(r1, r3, r0)
            r2 = 32
            long r4 = r0 >> r2
            int r2 = (int) r4
            l0.p1 r0 = p251m0.C5422b.a(r0)
            if (r2 != r3) goto L4c
            long r3 = r6.f64691h
            boolean r1 = p507z1.W.d(r3)
            if (r1 != 0) goto L52
        L4c:
            long r1 = Nj.C1727u0.d(r2, r2)
            r6.f64691h = r1
        L52:
            if (r0 == 0) goto L56
            r6.f64692i = r0
        L56:
            return
    }

    public final void i() {
            r9 = this;
            m0.j r0 = r9.f64688e
            r1 = 2143289344(0x7fc00000, float:NaN)
            r0.f64717a = r1
            java.lang.String r0 = r9.f64693j
            int r1 = r0.length()
            if (r1 <= 0) goto L6f
            long r1 = r9.f64691h
            int r3 = p507z1.W.f86328c
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            int r1 = (int) r1
            z1.Q r2 = r9.f64685b
            if (r2 == 0) goto L48
            r5 = r1
        L1e:
            k0.b r6 = r9.f64689f
            java.lang.CharSequence r7 = r6.f61738c
            int r7 = r7.length()
            if (r5 < r7) goto L2f
            java.lang.CharSequence r0 = r6.f61738c
            int r0 = r0.length()
            goto L4c
        L2f:
            int r6 = r0.length()
            int r6 = r6 + (-1)
            if (r5 <= r6) goto L38
            goto L39
        L38:
            r6 = r5
        L39:
            long r6 = r2.k(r6)
            int r8 = p507z1.W.f86328c
            long r6 = r6 & r3
            int r6 = (int) r6
            if (r6 > r5) goto L46
            int r5 = r5 + 1
            goto L1e
        L46:
            r0 = r6
            goto L4c
        L48:
            int r0 = r0.length()
        L4c:
            l0.m1 r2 = r9.f64684a
            long r2 = p251m0.K.a(r0, r1, r2)
            r0 = 32
            long r4 = r2 >> r0
            int r0 = (int) r4
            l0.p1 r2 = p251m0.C5422b.a(r2)
            if (r0 != r1) goto L65
            long r3 = r9.f64691h
            boolean r1 = p507z1.W.d(r3)
            if (r1 != 0) goto L6b
        L65:
            long r0 = Nj.C1727u0.d(r0, r0)
            r9.f64691h = r0
        L6b:
            if (r2 == 0) goto L6f
            r9.f64692i = r2
        L6f:
            return
    }

    public final void j() {
            r6 = this;
            m0.j r0 = r6.f64688e
            r1 = 2143289344(0x7fc00000, float:NaN)
            r0.f64717a = r1
            java.lang.String r0 = r6.f64693j
            int r1 = r0.length()
            if (r1 <= 0) goto L40
            long r1 = r6.f64691h
            int r3 = p507z1.W.f86328c
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            int r1 = (int) r1
            int r0 = Fi.i.h(r1, r0)
            l0.m1 r2 = r6.f64684a
            long r2 = p251m0.K.a(r0, r1, r2)
            r0 = 32
            long r4 = r2 >> r0
            int r0 = (int) r4
            l0.p1 r2 = p251m0.C5422b.a(r2)
            if (r0 != r1) goto L36
            long r3 = r6.f64691h
            boolean r1 = p507z1.W.d(r3)
            if (r1 != 0) goto L3c
        L36:
            long r0 = Nj.C1727u0.d(r0, r0)
            r6.f64691h = r0
        L3c:
            if (r2 == 0) goto L40
            r6.f64692i = r2
        L40:
            return
    }

    public final void k() {
            r6 = this;
            m0.j r0 = r6.f64688e
            r1 = 2143289344(0x7fc00000, float:NaN)
            r0.f64717a = r1
            java.lang.String r0 = r6.f64693j
            int r1 = r0.length()
            if (r1 <= 0) goto L52
            long r1 = r6.f64691h
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r1
            int r3 = (int) r3
            int r1 = p507z1.W.g(r1)
            int r1 = p287ni.a.e(r1, r0)
            long r4 = r6.f64691h
            int r2 = p507z1.W.g(r4)
            if (r1 != r2) goto L2f
            if (r1 == 0) goto L2f
            int r1 = r1 + (-1)
            int r1 = p287ni.a.e(r1, r0)
        L2f:
            l0.m1 r0 = r6.f64684a
            long r0 = p251m0.K.a(r1, r3, r0)
            r2 = 32
            long r4 = r0 >> r2
            int r2 = (int) r4
            l0.p1 r0 = p251m0.C5422b.a(r0)
            if (r2 != r3) goto L48
            long r3 = r6.f64691h
            boolean r1 = p507z1.W.d(r3)
            if (r1 != 0) goto L4e
        L48:
            long r1 = Nj.C1727u0.d(r2, r2)
            r6.f64691h = r1
        L4e:
            if (r0 == 0) goto L52
            r6.f64692i = r0
        L52:
            return
    }

    public final void l() {
            r9 = this;
            m0.j r0 = r9.f64688e
            r1 = 2143289344(0x7fc00000, float:NaN)
            r0.f64717a = r1
            java.lang.String r0 = r9.f64693j
            int r1 = r0.length()
            if (r1 <= 0) goto L5d
            long r1 = r9.f64691h
            int r3 = p507z1.W.f86328c
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            int r1 = (int) r1
            r2 = 32
            r3 = 0
            z1.Q r4 = r9.f64685b
            if (r4 == 0) goto L3c
            r5 = r1
        L21:
            if (r5 > 0) goto L24
            goto L3c
        L24:
            int r6 = r0.length()
            int r6 = r6 + (-1)
            if (r5 <= r6) goto L2d
            goto L2e
        L2d:
            r6 = r5
        L2e:
            long r6 = r4.k(r6)
            int r8 = p507z1.W.f86328c
            long r6 = r6 >> r2
            int r6 = (int) r6
            if (r6 < r5) goto L3b
            int r5 = r5 + (-1)
            goto L21
        L3b:
            r3 = r6
        L3c:
            l0.m1 r0 = r9.f64684a
            long r3 = p251m0.K.a(r3, r1, r0)
            long r5 = r3 >> r2
            int r0 = (int) r5
            l0.p1 r2 = p251m0.C5422b.a(r3)
            if (r0 != r1) goto L53
            long r3 = r9.f64691h
            boolean r1 = p507z1.W.d(r3)
            if (r1 != 0) goto L59
        L53:
            long r0 = Nj.C1727u0.d(r0, r0)
            r9.f64691h = r0
        L59:
            if (r2 == 0) goto L5d
            r9.f64692i = r2
        L5d:
            return
    }

    public final void m() {
            r6 = this;
            m0.j r0 = r6.f64688e
            r1 = 2143289344(0x7fc00000, float:NaN)
            r0.f64717a = r1
            java.lang.String r0 = r6.f64693j
            int r1 = r0.length()
            if (r1 <= 0) goto L40
            long r1 = r6.f64691h
            int r3 = p507z1.W.f86328c
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            int r1 = (int) r1
            int r0 = r0.length()
            l0.m1 r2 = r6.f64684a
            long r2 = p251m0.K.a(r0, r1, r2)
            r0 = 32
            long r4 = r2 >> r0
            int r0 = (int) r4
            l0.p1 r2 = p251m0.C5422b.a(r2)
            if (r0 != r1) goto L36
            long r3 = r6.f64691h
            boolean r1 = p507z1.W.d(r3)
            if (r1 != 0) goto L3c
        L36:
            long r0 = Nj.C1727u0.d(r0, r0)
            r6.f64691h = r0
        L3c:
            if (r2 == 0) goto L40
            r6.f64692i = r2
        L40:
            return
    }

    public final void n() {
            r6 = this;
            m0.j r0 = r6.f64688e
            r1 = 2143289344(0x7fc00000, float:NaN)
            r0.f64717a = r1
            java.lang.String r0 = r6.f64693j
            int r0 = r0.length()
            if (r0 <= 0) goto L3d
            long r0 = r6.f64691h
            int r2 = p507z1.W.f86328c
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r0 = (int) r0
            r1 = 0
            l0.m1 r2 = r6.f64684a
            long r1 = p251m0.K.a(r1, r0, r2)
            r3 = 32
            long r3 = r1 >> r3
            int r3 = (int) r3
            l0.p1 r1 = p251m0.C5422b.a(r1)
            if (r3 != r0) goto L33
            long r4 = r6.f64691h
            boolean r0 = p507z1.W.d(r4)
            if (r0 != 0) goto L39
        L33:
            long r2 = Nj.C1727u0.d(r3, r3)
            r6.f64691h = r2
        L39:
            if (r1 == 0) goto L3d
            r6.f64692i = r1
        L3d:
            return
    }

    public final void o() {
            r6 = this;
            m0.j r0 = r6.f64688e
            r1 = 2143289344(0x7fc00000, float:NaN)
            r0.f64717a = r1
            java.lang.String r0 = r6.f64693j
            int r1 = r0.length()
            if (r1 <= 0) goto L54
            long r1 = r6.f64691h
            int r3 = p507z1.W.f86328c
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r1
            int r3 = (int) r3
            z1.Q r4 = r6.f64685b
            if (r4 == 0) goto L2d
            int r0 = p507z1.W.f(r1)
            z1.s r1 = r4.f86314b
            int r0 = r1.d(r0)
            r2 = 1
            int r0 = r1.c(r0, r2)
            goto L31
        L2d:
            int r0 = r0.length()
        L31:
            l0.m1 r1 = r6.f64684a
            long r0 = p251m0.K.a(r0, r3, r1)
            r2 = 32
            long r4 = r0 >> r2
            int r2 = (int) r4
            l0.p1 r0 = p251m0.C5422b.a(r0)
            if (r2 != r3) goto L4a
            long r3 = r6.f64691h
            boolean r1 = p507z1.W.d(r3)
            if (r1 != 0) goto L50
        L4a:
            long r1 = Nj.C1727u0.d(r2, r2)
            r6.f64691h = r1
        L50:
            if (r0 == 0) goto L54
            r6.f64692i = r0
        L54:
            return
    }

    public final void p() {
            r5 = this;
            m0.j r0 = r5.f64688e
            r1 = 2143289344(0x7fc00000, float:NaN)
            r0.f64717a = r1
            java.lang.String r0 = r5.f64693j
            int r0 = r0.length()
            if (r0 <= 0) goto L50
            long r0 = r5.f64691h
            int r2 = p507z1.W.f86328c
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            int r2 = (int) r2
            z1.Q r3 = r5.f64685b
            if (r3 == 0) goto L2c
            int r0 = p507z1.W.g(r0)
            z1.s r1 = r3.f86314b
            int r0 = r1.d(r0)
            int r0 = r3.h(r0)
            goto L2d
        L2c:
            r0 = 0
        L2d:
            l0.m1 r1 = r5.f64684a
            long r0 = p251m0.K.a(r0, r2, r1)
            r3 = 32
            long r3 = r0 >> r3
            int r3 = (int) r3
            l0.p1 r0 = p251m0.C5422b.a(r0)
            if (r3 != r2) goto L46
            long r1 = r5.f64691h
            boolean r1 = p507z1.W.d(r1)
            if (r1 != 0) goto L4c
        L46:
            long r1 = Nj.C1727u0.d(r3, r3)
            r5.f64691h = r1
        L4c:
            if (r0 == 0) goto L50
            r5.f64692i = r0
        L50:
            return
    }

    public final void q() {
            r6 = this;
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            z1.Q r1 = r6.f64685b
            if (r1 == 0) goto Lc
            r2 = -1
            int r1 = r6.c(r1, r2)
            goto Ld
        Lc:
            r1 = r0
        Ld:
            if (r1 != r0) goto L15
            m0.j r0 = r6.f64688e
            r2 = 2143289344(0x7fc00000, float:NaN)
            r0.f64717a = r2
        L15:
            java.lang.String r0 = r6.f64693j
            int r0 = r0.length()
            if (r0 <= 0) goto L4e
            long r2 = r6.f64691h
            int r0 = p507z1.W.f86328c
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            int r0 = (int) r2
            if (r1 >= 0) goto L2b
            r1 = 0
        L2b:
            l0.m1 r2 = r6.f64684a
            long r1 = p251m0.K.a(r1, r0, r2)
            r3 = 32
            long r3 = r1 >> r3
            int r3 = (int) r3
            l0.p1 r1 = p251m0.C5422b.a(r1)
            if (r3 != r0) goto L44
            long r4 = r6.f64691h
            boolean r0 = p507z1.W.d(r4)
            if (r0 != 0) goto L4a
        L44:
            long r2 = Nj.C1727u0.d(r3, r3)
            r6.f64691h = r2
        L4a:
            if (r1 == 0) goto L4e
            r6.f64692i = r1
        L4e:
            return
    }

    public final void r() {
            r6 = this;
            java.lang.String r0 = r6.f64693j
            int r0 = r0.length()
            if (r0 <= 0) goto L3b
            long r0 = r6.f64691h
            int r2 = p507z1.W.f86328c
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r0 = (int) r0
            r1 = -1
            int r1 = r6.d(r1)
            l0.m1 r2 = r6.f64684a
            long r1 = p251m0.K.a(r1, r0, r2)
            r3 = 32
            long r3 = r1 >> r3
            int r3 = (int) r3
            l0.p1 r1 = p251m0.C5422b.a(r1)
            if (r3 != r0) goto L31
            long r4 = r6.f64691h
            boolean r0 = p507z1.W.d(r4)
            if (r0 != 0) goto L37
        L31:
            long r2 = Nj.C1727u0.d(r3, r3)
            r6.f64691h = r2
        L37:
            if (r1 == 0) goto L3b
            r6.f64692i = r1
        L3b:
            return
    }

    public final void s() {
            r5 = this;
            java.lang.String r0 = r5.f64693j
            int r0 = r0.length()
            if (r0 <= 0) goto L21
            k0.b r0 = r5.f64689f
            long r0 = r0.f61739d
            int r2 = p507z1.W.f86328c
            r2 = 32
            long r0 = r0 >> r2
            int r0 = (int) r0
            long r1 = r5.f64691h
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            int r1 = (int) r1
            long r0 = Nj.C1727u0.d(r0, r1)
            r5.f64691h = r0
        L21:
            return
    }
}
