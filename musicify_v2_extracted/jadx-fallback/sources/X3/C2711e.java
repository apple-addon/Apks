package X3;

/* JADX INFO: renamed from: X3.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2711e implements X3.J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X3.o f25580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X3.p f25581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final X3.y f25582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayDeque f25583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.view.Surface f25584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p509z3.r f25585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f25586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public X3.J.a f25587h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public java.util.concurrent.Executor f25588i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public X3.n f25589j;

    /* JADX INFO: renamed from: X3.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p509z3.r f25590a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ X3.C2711e f25591b;

        public a(X3.C2711e r1) {
                r0 = this;
                r0.<init>()
                r0.f25591b = r1
                return
        }
    }

    public C2711e(X3.o r2, X3.p r3, C3.Q r4) {
            r1 = this;
            r1.<init>()
            r1.f25580a = r2
            r1.f25581b = r3
            r2.l = r4
            X3.y r4 = new X3.y
            X3.e$a r0 = new X3.e$a
            r0.<init>(r1)
            r4.<init>(r0, r2, r3)
            r1.f25582c = r4
            java.util.ArrayDeque r2 = new java.util.ArrayDeque
            r2.<init>()
            r1.f25583d = r2
            z3.r$a r2 = new z3.r$a
            r2.<init>()
            z3.r r3 = new z3.r
            r3.<init>(r2)
            r1.f25585f = r3
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r1.f25586g = r2
            X3.J$a$a r2 = X3.J.a.f25574a
            r1.f25587h = r2
            X3.b r2 = new X3.b
            r2.<init>()
            r1.f25588i = r2
            X3.c r2 = new X3.c
            r2.<init>()
            r1.f25589j = r2
            return
    }

    @Override // X3.J
    public final void b() {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // X3.J
    public final android.view.Surface c() {
            r0 = this;
            android.view.Surface r0 = r0.f25584e
            r0.getClass()
            return r0
    }

    @Override // X3.J
    public final void e(long r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // X3.J
    public final void f() {
            r4 = this;
            X3.y r4 = r4.f25582c
            long r0 = r4.f25777h
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L13
            r0 = -9223372036854775808
            r4.f25777h = r0
            r4.f25778i = r0
        L13:
            long r0 = r4.f25777h
            r4.f25779j = r0
            return
    }

    @Override // X3.J
    public final void g(java.util.List<java.lang.Object> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // X3.J
    public final boolean h(boolean r1) {
            r0 = this;
            X3.o r0 = r0.f25580a
            boolean r0 = r0.b(r1)
            return r0
    }

    @Override // X3.J
    public final void i() {
            r1 = this;
            X3.o r1 = r1.f25580a
            int r0 = r1.f25729e
            if (r0 != 0) goto L9
            r0 = 1
            r1.f25729e = r0
        L9:
            return
    }

    @Override // X3.J
    public final boolean isEnded() {
            r4 = this;
            X3.y r4 = r4.f25582c
            long r0 = r4.f25779j
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L15
            long r2 = r4.f25778i
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 != 0) goto L15
            r4 = 1
            return r4
        L15:
            r4 = 0
            return r4
    }

    @Override // X3.J
    public final boolean isInitialized() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // X3.J
    public final void j(float r1) {
            r0 = this;
            X3.o r0 = r0.f25580a
            r0.h(r1)
            return
    }

    @Override // X3.J
    public final void k(p509z3.r r10, long r11, int r13, java.util.List r14) {
            r9 = this;
            boolean r14 = r14.isEmpty()
            F3.m.y(r14)
            int r14 = r10.f86922v
            z3.r r0 = r9.f25585f
            int r1 = r0.f86922v
            r2 = 1
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            X3.y r6 = r9.f25582c
            int r7 = r10.w
            if (r14 != r1) goto L1e
            int r0 = r0.w
            if (r7 == r0) goto L32
        L1e:
            long r0 = r6.f25777h
            int r8 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r8 != 0) goto L27
            r0 = 0
            goto L28
        L27:
            long r0 = r0 + r2
        L28:
            z3.W r8 = new z3.W
            r8.<init>(r14, r7)
            C3.T<z3.W> r14 = r6.f25773d
            r14.a(r0, r8)
        L32:
            z3.r r14 = r9.f25585f
            float r14 = r14.f86925z
            float r0 = r10.f86925z
            int r14 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
            if (r14 == 0) goto L41
            X3.o r14 = r9.f25580a
            r14.f(r0)
        L41:
            r9.f25585f = r10
            long r0 = r9.f25586g
            int r10 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r10 == 0) goto L6c
            C3.z r10 = r6.f25775f
            int r10 = r10.f1837c
            if (r10 != 0) goto L57
            X3.o r10 = r6.f25771b
            r10.e(r13)
            r6.l = r11
            goto L6a
        L57:
            long r13 = r6.f25777h
            int r10 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r10 != 0) goto L60
            r13 = -4611686018427387904(0xc000000000000000, double:-2.0)
            goto L61
        L60:
            long r13 = r13 + r2
        L61:
            java.lang.Long r10 = java.lang.Long.valueOf(r11)
            C3.T<java.lang.Long> r0 = r6.f25774e
            r0.a(r13, r10)
        L6a:
            r9.f25586g = r11
        L6c:
            return
    }

    @Override // X3.J
    public final void l() {
            r3 = this;
            X3.p r0 = r3.f25581b
            r0.b()
            X3.o r3 = r3.f25580a
            r0 = 0
            r3.f25728d = r0
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.f25733i = r1
            X3.q r3 = r3.f25726b
            r3.f25748d = r0
            X3.q$a r0 = r3.f25747c
            if (r0 == 0) goto L1c
            r0.b()
        L1c:
            r3.a()
            return
    }

    @Override // X3.J
    public final void m() {
            r1 = this;
            X3.p r0 = r1.f25581b
            r0.b()
            X3.o r1 = r1.f25580a
            r1.d()
            return
    }

    @Override // X3.J
    public final void n(int r2) {
            r1 = this;
            X3.o r1 = r1.f25580a
            X3.q r1 = r1.f25726b
            int r0 = r1.f25754j
            if (r0 != r2) goto L9
            return
        L9:
            r1.f25754j = r2
            r2 = 1
            r1.d(r2)
            return
    }

    @Override // X3.J
    public final void o() {
            r1 = this;
            r0 = 0
            r1.f25584e = r0
            X3.o r1 = r1.f25580a
            r1.g(r0)
            return
    }

    @Override // X3.J
    public final void p(android.view.Surface r1, C3.L r2) {
            r0 = this;
            r0.f25584e = r1
            X3.o r0 = r0.f25580a
            r0.g(r1)
            return
    }

    @Override // X3.J
    public final void q(boolean r7) {
            r6 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2 = 1
            r3 = 0
            if (r7 == 0) goto L20
            X3.o r7 = r6.f25580a
            X3.q r4 = r7.f25726b
            r4.b()
            r7.f25732h = r0
            r7.f25730f = r0
            int r4 = r7.f25729e
            int r4 = java.lang.Math.min(r4, r2)
            r7.f25729e = r4
            r7.f25733i = r0
            r7.f25737n = r3
        L20:
            X3.p r7 = r6.f25581b
            r7.b()
            X3.y r7 = r6.f25582c
            C3.z r4 = r7.f25775f
            r4.f1835a = r3
            r5 = -1
            r4.f1836b = r5
            r4.f1837c = r3
            r7.f25777h = r0
            r7.f25778i = r0
            r7.f25779j = r0
            C3.T<java.lang.Long> r0 = r7.f25774e
            int r1 = r0.h()
            if (r1 <= 0) goto L63
            int r1 = r0.h()
            if (r1 <= 0) goto L46
            r1 = r2
            goto L47
        L46:
            r1 = r3
        L47:
            F3.m.n(r1)
        L4a:
            int r1 = r0.h()
            if (r1 <= r2) goto L54
            r0.e()
            goto L4a
        L54:
            java.lang.Object r0 = r0.e()
            r0.getClass()
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r7.l = r0
        L63:
            C3.T<z3.W> r7 = r7.f25773d
            int r0 = r7.h()
            if (r0 <= 0) goto L8d
            int r0 = r7.h()
            if (r0 <= 0) goto L72
            r3 = r2
        L72:
            F3.m.n(r3)
        L75:
            int r0 = r7.h()
            if (r0 <= r2) goto L7f
            r7.e()
            goto L75
        L7f:
            java.lang.Object r0 = r7.e()
            r0.getClass()
            z3.W r0 = (p509z3.W) r0
            r1 = 0
            r7.a(r1, r0)
        L8d:
            java.util.ArrayDeque r6 = r6.f25583d
            r6.clear()
            return
    }

    @Override // X3.J
    public final boolean r(long r9, X3.C2715i.a r11) {
            r8 = this;
            java.util.ArrayDeque r0 = r8.f25583d
            r0.add(r11)
            X3.y r11 = r8.f25582c
            C3.z r0 = r11.f25775f
            int r1 = r0.f1837c
            long[] r2 = r0.f1838d
            int r3 = r2.length
            r4 = 1
            if (r1 != r3) goto L37
            int r1 = r2.length
            int r1 = r1 << r4
            if (r1 < 0) goto L31
            long[] r3 = new long[r1]
            int r5 = r2.length
            int r6 = r0.f1835a
            int r5 = r5 - r6
            r7 = 0
            java.lang.System.arraycopy(r2, r6, r3, r7, r5)
            long[] r2 = r0.f1838d
            java.lang.System.arraycopy(r2, r7, r3, r5, r6)
            r0.f1835a = r7
            int r2 = r0.f1837c
            int r2 = r2 - r4
            r0.f1836b = r2
            r0.f1838d = r3
            int r1 = r1 - r4
            r0.f1839e = r1
            goto L37
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>()
            throw r8
        L37:
            int r1 = r0.f1836b
            int r1 = r1 + r4
            int r2 = r0.f1839e
            r1 = r1 & r2
            r0.f1836b = r1
            long[] r2 = r0.f1838d
            r2[r1] = r9
            int r1 = r0.f1837c
            int r1 = r1 + r4
            r0.f1837c = r1
            r11.f25777h = r9
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r11.f25779j = r9
            java.util.concurrent.Executor r9 = r8.f25588i
            X3.d r10 = new X3.d
            r11 = 0
            r10.<init>(r8, r11)
            r9.execute(r10)
            return r4
    }

    @Override // X3.J
    public final void release() {
            r0 = this;
            return
    }

    @Override // X3.J
    public final void render(long r2, long r4) throws X3.J.c {
            r1 = this;
            X3.y r0 = r1.f25582c     // Catch: I3.C1290k -> L6
            r0.a(r2, r4)     // Catch: I3.C1290k -> L6
            return
        L6:
            r2 = move-exception
            X3.J$c r3 = new X3.J$c
            z3.r r1 = r1.f25585f
            r3.<init>(r2, r1)
            throw r3
    }

    @Override // X3.J
    public final void s(X3.C2714h r1, Zf.h r2) {
            r0 = this;
            r0.f25587h = r1
            r0.f25588i = r2
            return
    }

    @Override // X3.J
    public final void t(X3.n r1) {
            r0 = this;
            r0.f25589j = r1
            return
    }

    @Override // X3.J
    public final boolean u(p509z3.r r1) {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // X3.J
    public final void v(boolean r1) {
            r0 = this;
            X3.o r0 = r0.f25580a
            r0.c(r1)
            return
    }
}
