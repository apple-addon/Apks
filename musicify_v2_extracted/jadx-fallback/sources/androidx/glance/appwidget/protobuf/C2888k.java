package androidx.glance.appwidget.protobuf;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2888k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.glance.appwidget.protobuf.AbstractC2887j f31331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31334d;

    public C2888k(androidx.glance.appwidget.protobuf.AbstractC2887j r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f31334d = r0
            java.lang.String r0 = "input"
            androidx.glance.appwidget.protobuf.C2902z.a(r2, r0)
            r1.f31331a = r2
            r2.f31297d = r1
            return
    }

    public static void x(int r0) throws java.io.IOException {
            r0 = r0 & 3
            if (r0 != 0) goto L5
            return
        L5:
            androidx.glance.appwidget.protobuf.A r0 = androidx.glance.appwidget.protobuf.A.f()
            throw r0
    }

    public static void y(int r0) throws java.io.IOException {
            r0 = r0 & 7
            if (r0 != 0) goto L5
            return
        L5:
            androidx.glance.appwidget.protobuf.A r0 = androidx.glance.appwidget.protobuf.A.f()
            throw r0
    }

    public final int a() throws java.io.IOException {
            r1 = this;
            int r0 = r1.f31334d
            if (r0 == 0) goto La
            r1.f31332b = r0
            r0 = 0
            r1.f31334d = r0
            goto L12
        La:
            androidx.glance.appwidget.protobuf.j r0 = r1.f31331a
            int r0 = r0.w()
            r1.f31332b = r0
        L12:
            int r0 = r1.f31332b
            if (r0 == 0) goto L1e
            int r1 = r1.f31333c
            if (r0 != r1) goto L1b
            goto L1e
        L1b:
            int r1 = r0 >>> 3
            return r1
        L1e:
            r1 = 2147483647(0x7fffffff, float:NaN)
            return r1
    }

    public final <T> void b(T r3, androidx.glance.appwidget.protobuf.g0<T> r4, androidx.glance.appwidget.protobuf.C2893p r5) throws java.io.IOException {
            r2 = this;
            int r0 = r2.f31333c
            int r1 = r2.f31332b
            int r1 = r1 >>> 3
            int r1 = r1 << 3
            r1 = r1 | 4
            r2.f31333c = r1
            r4.e(r3, r2, r5)     // Catch: java.lang.Throwable -> L1d
            int r3 = r2.f31332b     // Catch: java.lang.Throwable -> L1d
            int r4 = r2.f31333c     // Catch: java.lang.Throwable -> L1d
            if (r3 != r4) goto L18
            r2.f31333c = r0
            return
        L18:
            androidx.glance.appwidget.protobuf.A r3 = androidx.glance.appwidget.protobuf.A.f()     // Catch: java.lang.Throwable -> L1d
            throw r3     // Catch: java.lang.Throwable -> L1d
        L1d:
            r3 = move-exception
            r2.f31333c = r0
            throw r3
    }

    public final <T> void c(T r5, androidx.glance.appwidget.protobuf.g0<T> r6, androidx.glance.appwidget.protobuf.C2893p r7) throws java.io.IOException {
            r4 = this;
            androidx.glance.appwidget.protobuf.j r0 = r4.f31331a
            int r1 = r0.x()
            int r2 = r0.f31294a
            int r3 = r0.f31295b
            if (r2 >= r3) goto L27
            int r1 = r0.g(r1)
            int r2 = r0.f31294a
            int r2 = r2 + 1
            r0.f31294a = r2
            r6.e(r5, r4, r7)
            r4 = 0
            r0.a(r4)
            int r4 = r0.f31294a
            int r4 = r4 + (-1)
            r0.f31294a = r4
            r0.f(r1)
            return
        L27:
            androidx.glance.appwidget.protobuf.A r4 = new androidx.glance.appwidget.protobuf.A
            java.lang.String r5 = "Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit."
            r4.<init>(r5)
            throw r4
    }

    public final void d(java.util.List<java.lang.Boolean> r4) throws java.io.IOException {
            r3 = this;
            boolean r0 = r4 instanceof androidx.glance.appwidget.protobuf.C2883f
            r1 = 2
            androidx.glance.appwidget.protobuf.j r2 = r3.f31331a
            if (r0 == 0) goto L4a
            r0 = r4
            androidx.glance.appwidget.protobuf.f r0 = (androidx.glance.appwidget.protobuf.C2883f) r0
            int r4 = r3.f31332b
            r4 = r4 & 7
            if (r4 == 0) goto L31
            if (r4 != r1) goto L2c
            int r4 = r2.x()
            int r1 = r2.d()
            int r1 = r1 + r4
        L1b:
            boolean r4 = r2.h()
            r0.e(r4)
            int r4 = r2.d()
            if (r4 < r1) goto L1b
            r3.u(r1)
            return
        L2c:
            androidx.glance.appwidget.protobuf.A$a r3 = androidx.glance.appwidget.protobuf.A.c()
            throw r3
        L31:
            boolean r4 = r2.h()
            r0.e(r4)
            boolean r4 = r2.e()
            if (r4 == 0) goto L3f
            goto L86
        L3f:
            int r4 = r2.w()
            int r1 = r3.f31332b
            if (r4 == r1) goto L31
            r3.f31334d = r4
            return
        L4a:
            int r0 = r3.f31332b
            r0 = r0 & 7
            if (r0 == 0) goto L75
            if (r0 != r1) goto L70
            int r0 = r2.x()
            int r1 = r2.d()
            int r1 = r1 + r0
        L5b:
            boolean r0 = r2.h()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r4.add(r0)
            int r0 = r2.d()
            if (r0 < r1) goto L5b
            r3.u(r1)
            return
        L70:
            androidx.glance.appwidget.protobuf.A$a r3 = androidx.glance.appwidget.protobuf.A.c()
            throw r3
        L75:
            boolean r0 = r2.h()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r4.add(r0)
            boolean r0 = r2.e()
            if (r0 == 0) goto L87
        L86:
            return
        L87:
            int r0 = r2.w()
            int r1 = r3.f31332b
            if (r0 == r1) goto L75
            r3.f31334d = r0
            return
    }

    public final androidx.glance.appwidget.protobuf.AbstractC2886i e() throws java.io.IOException {
            r1 = this;
            r0 = 2
            r1.v(r0)
            androidx.glance.appwidget.protobuf.j r1 = r1.f31331a
            androidx.glance.appwidget.protobuf.i$f r1 = r1.i()
            return r1
    }

    public final void f(java.util.List<androidx.glance.appwidget.protobuf.AbstractC2886i> r3) throws java.io.IOException {
            r2 = this;
            int r0 = r2.f31332b
            r0 = r0 & 7
            r1 = 2
            if (r0 != r1) goto L22
        L7:
            androidx.glance.appwidget.protobuf.i r0 = r2.e()
            r3.add(r0)
            androidx.glance.appwidget.protobuf.j r0 = r2.f31331a
            boolean r1 = r0.e()
            if (r1 == 0) goto L17
            return
        L17:
            int r0 = r0.w()
            int r1 = r2.f31332b
            if (r0 == r1) goto L7
            r2.f31334d = r0
            return
        L22:
            androidx.glance.appwidget.protobuf.A$a r2 = androidx.glance.appwidget.protobuf.A.c()
            throw r2
    }

    public final void g(java.util.List<java.lang.Double> r5) throws java.io.IOException {
            r4 = this;
            boolean r0 = r5 instanceof androidx.glance.appwidget.protobuf.C2891n
            r1 = 2
            r2 = 1
            androidx.glance.appwidget.protobuf.j r3 = r4.f31331a
            if (r0 == 0) goto L4b
            r0 = r5
            androidx.glance.appwidget.protobuf.n r0 = (androidx.glance.appwidget.protobuf.C2891n) r0
            int r5 = r4.f31332b
            r5 = r5 & 7
            if (r5 == r2) goto L32
            if (r5 != r1) goto L2d
            int r4 = r3.x()
            y(r4)
            int r5 = r3.d()
            int r5 = r5 + r4
        L1f:
            double r1 = r3.j()
            r0.e(r1)
            int r4 = r3.d()
            if (r4 < r5) goto L1f
            goto L87
        L2d:
            androidx.glance.appwidget.protobuf.A$a r4 = androidx.glance.appwidget.protobuf.A.c()
            throw r4
        L32:
            double r1 = r3.j()
            r0.e(r1)
            boolean r5 = r3.e()
            if (r5 == 0) goto L40
            goto L87
        L40:
            int r5 = r3.w()
            int r1 = r4.f31332b
            if (r5 == r1) goto L32
            r4.f31334d = r5
            return
        L4b:
            int r0 = r4.f31332b
            r0 = r0 & 7
            if (r0 == r2) goto L76
            if (r0 != r1) goto L71
            int r4 = r3.x()
            y(r4)
            int r0 = r3.d()
            int r0 = r0 + r4
        L5f:
            double r1 = r3.j()
            java.lang.Double r4 = java.lang.Double.valueOf(r1)
            r5.add(r4)
            int r4 = r3.d()
            if (r4 < r0) goto L5f
            goto L87
        L71:
            androidx.glance.appwidget.protobuf.A$a r4 = androidx.glance.appwidget.protobuf.A.c()
            throw r4
        L76:
            double r0 = r3.j()
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            r5.add(r0)
            boolean r0 = r3.e()
            if (r0 == 0) goto L88
        L87:
            return
        L88:
            int r0 = r3.w()
            int r1 = r4.f31332b
            if (r0 == r1) goto L76
            r4.f31334d = r0
            return
    }

    public final void h(java.util.List<java.lang.Integer> r4) throws java.io.IOException {
            r3 = this;
            boolean r0 = r4 instanceof androidx.glance.appwidget.protobuf.C2901y
            r1 = 2
            androidx.glance.appwidget.protobuf.j r2 = r3.f31331a
            if (r0 == 0) goto L4a
            r0 = r4
            androidx.glance.appwidget.protobuf.y r0 = (androidx.glance.appwidget.protobuf.C2901y) r0
            int r4 = r3.f31332b
            r4 = r4 & 7
            if (r4 == 0) goto L31
            if (r4 != r1) goto L2c
            int r4 = r2.x()
            int r1 = r2.d()
            int r1 = r1 + r4
        L1b:
            int r4 = r2.k()
            r0.e(r4)
            int r4 = r2.d()
            if (r4 < r1) goto L1b
            r3.u(r1)
            return
        L2c:
            androidx.glance.appwidget.protobuf.A$a r3 = androidx.glance.appwidget.protobuf.A.c()
            throw r3
        L31:
            int r4 = r2.k()
            r0.e(r4)
            boolean r4 = r2.e()
            if (r4 == 0) goto L3f
            goto L86
        L3f:
            int r4 = r2.w()
            int r1 = r3.f31332b
            if (r4 == r1) goto L31
            r3.f31334d = r4
            return
        L4a:
            int r0 = r3.f31332b
            r0 = r0 & 7
            if (r0 == 0) goto L75
            if (r0 != r1) goto L70
            int r0 = r2.x()
            int r1 = r2.d()
            int r1 = r1 + r0
        L5b:
            int r0 = r2.k()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.add(r0)
            int r0 = r2.d()
            if (r0 < r1) goto L5b
            r3.u(r1)
            return
        L70:
            androidx.glance.appwidget.protobuf.A$a r3 = androidx.glance.appwidget.protobuf.A.c()
            throw r3
        L75:
            int r0 = r2.k()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.add(r0)
            boolean r0 = r2.e()
            if (r0 == 0) goto L87
        L86:
            return
        L87:
            int r0 = r2.w()
            int r1 = r3.f31332b
            if (r0 == r1) goto L75
            r3.f31334d = r0
            return
    }

    public final void i(java.util.List<java.lang.Integer> r6) throws java.io.IOException {
            r5 = this;
            boolean r0 = r6 instanceof androidx.glance.appwidget.protobuf.C2901y
            r1 = 5
            r2 = 2
            androidx.glance.appwidget.protobuf.j r3 = r5.f31331a
            if (r0 == 0) goto L4d
            r0 = r6
            androidx.glance.appwidget.protobuf.y r0 = (androidx.glance.appwidget.protobuf.C2901y) r0
            int r6 = r5.f31332b
            r6 = r6 & 7
            if (r6 == r2) goto L32
            if (r6 != r1) goto L2d
        L13:
            int r6 = r3.l()
            r0.e(r6)
            boolean r6 = r3.e()
            if (r6 == 0) goto L22
            goto L94
        L22:
            int r6 = r3.w()
            int r1 = r5.f31332b
            if (r6 == r1) goto L13
            r5.f31334d = r6
            return
        L2d:
            androidx.glance.appwidget.protobuf.A$a r5 = androidx.glance.appwidget.protobuf.A.c()
            throw r5
        L32:
            int r5 = r3.x()
            x(r5)
            int r6 = r3.d()
            int r4 = r6 + r5
        L3f:
            int r5 = r3.l()
            r0.e(r5)
            int r5 = r3.d()
            if (r5 < r4) goto L3f
            goto L94
        L4d:
            int r0 = r5.f31332b
            r0 = r0 & 7
            if (r0 == r2) goto L77
            if (r0 != r1) goto L72
        L55:
            int r0 = r3.l()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6.add(r0)
            boolean r0 = r3.e()
            if (r0 == 0) goto L67
            goto L94
        L67:
            int r0 = r3.w()
            int r1 = r5.f31332b
            if (r0 == r1) goto L55
            r5.f31334d = r0
            return
        L72:
            androidx.glance.appwidget.protobuf.A$a r5 = androidx.glance.appwidget.protobuf.A.c()
            throw r5
        L77:
            int r5 = r3.x()
            x(r5)
            int r0 = r3.d()
            int r0 = r0 + r5
        L83:
            int r5 = r3.l()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r6.add(r5)
            int r5 = r3.d()
            if (r5 < r0) goto L83
        L94:
            return
    }

    public final void j(java.util.List<java.lang.Long> r5) throws java.io.IOException {
            r4 = this;
            boolean r0 = r5 instanceof androidx.glance.appwidget.protobuf.I
            r1 = 2
            r2 = 1
            androidx.glance.appwidget.protobuf.j r3 = r4.f31331a
            if (r0 == 0) goto L4b
            r0 = r5
            androidx.glance.appwidget.protobuf.I r0 = (androidx.glance.appwidget.protobuf.I) r0
            int r5 = r4.f31332b
            r5 = r5 & 7
            if (r5 == r2) goto L32
            if (r5 != r1) goto L2d
            int r4 = r3.x()
            y(r4)
            int r5 = r3.d()
            int r5 = r5 + r4
        L1f:
            long r1 = r3.m()
            r0.e(r1)
            int r4 = r3.d()
            if (r4 < r5) goto L1f
            goto L87
        L2d:
            androidx.glance.appwidget.protobuf.A$a r4 = androidx.glance.appwidget.protobuf.A.c()
            throw r4
        L32:
            long r1 = r3.m()
            r0.e(r1)
            boolean r5 = r3.e()
            if (r5 == 0) goto L40
            goto L87
        L40:
            int r5 = r3.w()
            int r1 = r4.f31332b
            if (r5 == r1) goto L32
            r4.f31334d = r5
            return
        L4b:
            int r0 = r4.f31332b
            r0 = r0 & 7
            if (r0 == r2) goto L76
            if (r0 != r1) goto L71
            int r4 = r3.x()
            y(r4)
            int r0 = r3.d()
            int r0 = r0 + r4
        L5f:
            long r1 = r3.m()
            java.lang.Long r4 = java.lang.Long.valueOf(r1)
            r5.add(r4)
            int r4 = r3.d()
            if (r4 < r0) goto L5f
            goto L87
        L71:
            androidx.glance.appwidget.protobuf.A$a r4 = androidx.glance.appwidget.protobuf.A.c()
            throw r4
        L76:
            long r0 = r3.m()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r5.add(r0)
            boolean r0 = r3.e()
            if (r0 == 0) goto L88
        L87:
            return
        L88:
            int r0 = r3.w()
            int r1 = r4.f31332b
            if (r0 == r1) goto L76
            r4.f31334d = r0
            return
    }

    public final void k(java.util.List<java.lang.Float> r6) throws java.io.IOException {
            r5 = this;
            boolean r0 = r6 instanceof androidx.glance.appwidget.protobuf.C2898v
            r1 = 5
            r2 = 2
            androidx.glance.appwidget.protobuf.j r3 = r5.f31331a
            if (r0 == 0) goto L4d
            r0 = r6
            androidx.glance.appwidget.protobuf.v r0 = (androidx.glance.appwidget.protobuf.C2898v) r0
            int r6 = r5.f31332b
            r6 = r6 & 7
            if (r6 == r2) goto L32
            if (r6 != r1) goto L2d
        L13:
            float r6 = r3.n()
            r0.e(r6)
            boolean r6 = r3.e()
            if (r6 == 0) goto L22
            goto L94
        L22:
            int r6 = r3.w()
            int r1 = r5.f31332b
            if (r6 == r1) goto L13
            r5.f31334d = r6
            return
        L2d:
            androidx.glance.appwidget.protobuf.A$a r5 = androidx.glance.appwidget.protobuf.A.c()
            throw r5
        L32:
            int r5 = r3.x()
            x(r5)
            int r6 = r3.d()
            int r4 = r6 + r5
        L3f:
            float r5 = r3.n()
            r0.e(r5)
            int r5 = r3.d()
            if (r5 < r4) goto L3f
            goto L94
        L4d:
            int r0 = r5.f31332b
            r0 = r0 & 7
            if (r0 == r2) goto L77
            if (r0 != r1) goto L72
        L55:
            float r0 = r3.n()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r6.add(r0)
            boolean r0 = r3.e()
            if (r0 == 0) goto L67
            goto L94
        L67:
            int r0 = r3.w()
            int r1 = r5.f31332b
            if (r0 == r1) goto L55
            r5.f31334d = r0
            return
        L72:
            androidx.glance.appwidget.protobuf.A$a r5 = androidx.glance.appwidget.protobuf.A.c()
            throw r5
        L77:
            int r5 = r3.x()
            x(r5)
            int r0 = r3.d()
            int r0 = r0 + r5
        L83:
            float r5 = r3.n()
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r6.add(r5)
            int r5 = r3.d()
            if (r5 < r0) goto L83
        L94:
            return
    }

    public final void l(java.util.List<java.lang.Integer> r4) throws java.io.IOException {
            r3 = this;
            boolean r0 = r4 instanceof androidx.glance.appwidget.protobuf.C2901y
            r1 = 2
            androidx.glance.appwidget.protobuf.j r2 = r3.f31331a
            if (r0 == 0) goto L4a
            r0 = r4
            androidx.glance.appwidget.protobuf.y r0 = (androidx.glance.appwidget.protobuf.C2901y) r0
            int r4 = r3.f31332b
            r4 = r4 & 7
            if (r4 == 0) goto L31
            if (r4 != r1) goto L2c
            int r4 = r2.x()
            int r1 = r2.d()
            int r1 = r1 + r4
        L1b:
            int r4 = r2.o()
            r0.e(r4)
            int r4 = r2.d()
            if (r4 < r1) goto L1b
            r3.u(r1)
            return
        L2c:
            androidx.glance.appwidget.protobuf.A$a r3 = androidx.glance.appwidget.protobuf.A.c()
            throw r3
        L31:
            int r4 = r2.o()
            r0.e(r4)
            boolean r4 = r2.e()
            if (r4 == 0) goto L3f
            goto L86
        L3f:
            int r4 = r2.w()
            int r1 = r3.f31332b
            if (r4 == r1) goto L31
            r3.f31334d = r4
            return
        L4a:
            int r0 = r3.f31332b
            r0 = r0 & 7
            if (r0 == 0) goto L75
            if (r0 != r1) goto L70
            int r0 = r2.x()
            int r1 = r2.d()
            int r1 = r1 + r0
        L5b:
            int r0 = r2.o()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.add(r0)
            int r0 = r2.d()
            if (r0 < r1) goto L5b
            r3.u(r1)
            return
        L70:
            androidx.glance.appwidget.protobuf.A$a r3 = androidx.glance.appwidget.protobuf.A.c()
            throw r3
        L75:
            int r0 = r2.o()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.add(r0)
            boolean r0 = r2.e()
            if (r0 == 0) goto L87
        L86:
            return
        L87:
            int r0 = r2.w()
            int r1 = r3.f31332b
            if (r0 == r1) goto L75
            r3.f31334d = r0
            return
    }

    public final void m(java.util.List<java.lang.Long> r6) throws java.io.IOException {
            r5 = this;
            boolean r0 = r6 instanceof androidx.glance.appwidget.protobuf.I
            r1 = 2
            androidx.glance.appwidget.protobuf.j r2 = r5.f31331a
            if (r0 == 0) goto L4a
            r0 = r6
            androidx.glance.appwidget.protobuf.I r0 = (androidx.glance.appwidget.protobuf.I) r0
            int r6 = r5.f31332b
            r6 = r6 & 7
            if (r6 == 0) goto L31
            if (r6 != r1) goto L2c
            int r6 = r2.x()
            int r1 = r2.d()
            int r1 = r1 + r6
        L1b:
            long r3 = r2.p()
            r0.e(r3)
            int r6 = r2.d()
            if (r6 < r1) goto L1b
            r5.u(r1)
            return
        L2c:
            androidx.glance.appwidget.protobuf.A$a r5 = androidx.glance.appwidget.protobuf.A.c()
            throw r5
        L31:
            long r3 = r2.p()
            r0.e(r3)
            boolean r6 = r2.e()
            if (r6 == 0) goto L3f
            goto L86
        L3f:
            int r6 = r2.w()
            int r1 = r5.f31332b
            if (r6 == r1) goto L31
            r5.f31334d = r6
            return
        L4a:
            int r0 = r5.f31332b
            r0 = r0 & 7
            if (r0 == 0) goto L75
            if (r0 != r1) goto L70
            int r0 = r2.x()
            int r1 = r2.d()
            int r1 = r1 + r0
        L5b:
            long r3 = r2.p()
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            r6.add(r0)
            int r0 = r2.d()
            if (r0 < r1) goto L5b
            r5.u(r1)
            return
        L70:
            androidx.glance.appwidget.protobuf.A$a r5 = androidx.glance.appwidget.protobuf.A.c()
            throw r5
        L75:
            long r0 = r2.p()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r6.add(r0)
            boolean r0 = r2.e()
            if (r0 == 0) goto L87
        L86:
            return
        L87:
            int r0 = r2.w()
            int r1 = r5.f31332b
            if (r0 == r1) goto L75
            r5.f31334d = r0
            return
    }

    public final void n(java.util.List<java.lang.Integer> r6) throws java.io.IOException {
            r5 = this;
            boolean r0 = r6 instanceof androidx.glance.appwidget.protobuf.C2901y
            r1 = 5
            r2 = 2
            androidx.glance.appwidget.protobuf.j r3 = r5.f31331a
            if (r0 == 0) goto L4d
            r0 = r6
            androidx.glance.appwidget.protobuf.y r0 = (androidx.glance.appwidget.protobuf.C2901y) r0
            int r6 = r5.f31332b
            r6 = r6 & 7
            if (r6 == r2) goto L32
            if (r6 != r1) goto L2d
        L13:
            int r6 = r3.q()
            r0.e(r6)
            boolean r6 = r3.e()
            if (r6 == 0) goto L22
            goto L94
        L22:
            int r6 = r3.w()
            int r1 = r5.f31332b
            if (r6 == r1) goto L13
            r5.f31334d = r6
            return
        L2d:
            androidx.glance.appwidget.protobuf.A$a r5 = androidx.glance.appwidget.protobuf.A.c()
            throw r5
        L32:
            int r5 = r3.x()
            x(r5)
            int r6 = r3.d()
            int r4 = r6 + r5
        L3f:
            int r5 = r3.q()
            r0.e(r5)
            int r5 = r3.d()
            if (r5 < r4) goto L3f
            goto L94
        L4d:
            int r0 = r5.f31332b
            r0 = r0 & 7
            if (r0 == r2) goto L77
            if (r0 != r1) goto L72
        L55:
            int r0 = r3.q()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6.add(r0)
            boolean r0 = r3.e()
            if (r0 == 0) goto L67
            goto L94
        L67:
            int r0 = r3.w()
            int r1 = r5.f31332b
            if (r0 == r1) goto L55
            r5.f31334d = r0
            return
        L72:
            androidx.glance.appwidget.protobuf.A$a r5 = androidx.glance.appwidget.protobuf.A.c()
            throw r5
        L77:
            int r5 = r3.x()
            x(r5)
            int r0 = r3.d()
            int r0 = r0 + r5
        L83:
            int r5 = r3.q()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r6.add(r5)
            int r5 = r3.d()
            if (r5 < r0) goto L83
        L94:
            return
    }

    public final void o(java.util.List<java.lang.Long> r5) throws java.io.IOException {
            r4 = this;
            boolean r0 = r5 instanceof androidx.glance.appwidget.protobuf.I
            r1 = 2
            r2 = 1
            androidx.glance.appwidget.protobuf.j r3 = r4.f31331a
            if (r0 == 0) goto L4b
            r0 = r5
            androidx.glance.appwidget.protobuf.I r0 = (androidx.glance.appwidget.protobuf.I) r0
            int r5 = r4.f31332b
            r5 = r5 & 7
            if (r5 == r2) goto L32
            if (r5 != r1) goto L2d
            int r4 = r3.x()
            y(r4)
            int r5 = r3.d()
            int r5 = r5 + r4
        L1f:
            long r1 = r3.r()
            r0.e(r1)
            int r4 = r3.d()
            if (r4 < r5) goto L1f
            goto L87
        L2d:
            androidx.glance.appwidget.protobuf.A$a r4 = androidx.glance.appwidget.protobuf.A.c()
            throw r4
        L32:
            long r1 = r3.r()
            r0.e(r1)
            boolean r5 = r3.e()
            if (r5 == 0) goto L40
            goto L87
        L40:
            int r5 = r3.w()
            int r1 = r4.f31332b
            if (r5 == r1) goto L32
            r4.f31334d = r5
            return
        L4b:
            int r0 = r4.f31332b
            r0 = r0 & 7
            if (r0 == r2) goto L76
            if (r0 != r1) goto L71
            int r4 = r3.x()
            y(r4)
            int r0 = r3.d()
            int r0 = r0 + r4
        L5f:
            long r1 = r3.r()
            java.lang.Long r4 = java.lang.Long.valueOf(r1)
            r5.add(r4)
            int r4 = r3.d()
            if (r4 < r0) goto L5f
            goto L87
        L71:
            androidx.glance.appwidget.protobuf.A$a r4 = androidx.glance.appwidget.protobuf.A.c()
            throw r4
        L76:
            long r0 = r3.r()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r5.add(r0)
            boolean r0 = r3.e()
            if (r0 == 0) goto L88
        L87:
            return
        L88:
            int r0 = r3.w()
            int r1 = r4.f31332b
            if (r0 == r1) goto L76
            r4.f31334d = r0
            return
    }

    public final void p(java.util.List<java.lang.Integer> r4) throws java.io.IOException {
            r3 = this;
            boolean r0 = r4 instanceof androidx.glance.appwidget.protobuf.C2901y
            r1 = 2
            androidx.glance.appwidget.protobuf.j r2 = r3.f31331a
            if (r0 == 0) goto L4a
            r0 = r4
            androidx.glance.appwidget.protobuf.y r0 = (androidx.glance.appwidget.protobuf.C2901y) r0
            int r4 = r3.f31332b
            r4 = r4 & 7
            if (r4 == 0) goto L31
            if (r4 != r1) goto L2c
            int r4 = r2.x()
            int r1 = r2.d()
            int r1 = r1 + r4
        L1b:
            int r4 = r2.s()
            r0.e(r4)
            int r4 = r2.d()
            if (r4 < r1) goto L1b
            r3.u(r1)
            return
        L2c:
            androidx.glance.appwidget.protobuf.A$a r3 = androidx.glance.appwidget.protobuf.A.c()
            throw r3
        L31:
            int r4 = r2.s()
            r0.e(r4)
            boolean r4 = r2.e()
            if (r4 == 0) goto L3f
            goto L86
        L3f:
            int r4 = r2.w()
            int r1 = r3.f31332b
            if (r4 == r1) goto L31
            r3.f31334d = r4
            return
        L4a:
            int r0 = r3.f31332b
            r0 = r0 & 7
            if (r0 == 0) goto L75
            if (r0 != r1) goto L70
            int r0 = r2.x()
            int r1 = r2.d()
            int r1 = r1 + r0
        L5b:
            int r0 = r2.s()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.add(r0)
            int r0 = r2.d()
            if (r0 < r1) goto L5b
            r3.u(r1)
            return
        L70:
            androidx.glance.appwidget.protobuf.A$a r3 = androidx.glance.appwidget.protobuf.A.c()
            throw r3
        L75:
            int r0 = r2.s()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.add(r0)
            boolean r0 = r2.e()
            if (r0 == 0) goto L87
        L86:
            return
        L87:
            int r0 = r2.w()
            int r1 = r3.f31332b
            if (r0 == r1) goto L75
            r3.f31334d = r0
            return
    }

    public final void q(java.util.List<java.lang.Long> r6) throws java.io.IOException {
            r5 = this;
            boolean r0 = r6 instanceof androidx.glance.appwidget.protobuf.I
            r1 = 2
            androidx.glance.appwidget.protobuf.j r2 = r5.f31331a
            if (r0 == 0) goto L4a
            r0 = r6
            androidx.glance.appwidget.protobuf.I r0 = (androidx.glance.appwidget.protobuf.I) r0
            int r6 = r5.f31332b
            r6 = r6 & 7
            if (r6 == 0) goto L31
            if (r6 != r1) goto L2c
            int r6 = r2.x()
            int r1 = r2.d()
            int r1 = r1 + r6
        L1b:
            long r3 = r2.t()
            r0.e(r3)
            int r6 = r2.d()
            if (r6 < r1) goto L1b
            r5.u(r1)
            return
        L2c:
            androidx.glance.appwidget.protobuf.A$a r5 = androidx.glance.appwidget.protobuf.A.c()
            throw r5
        L31:
            long r3 = r2.t()
            r0.e(r3)
            boolean r6 = r2.e()
            if (r6 == 0) goto L3f
            goto L86
        L3f:
            int r6 = r2.w()
            int r1 = r5.f31332b
            if (r6 == r1) goto L31
            r5.f31334d = r6
            return
        L4a:
            int r0 = r5.f31332b
            r0 = r0 & 7
            if (r0 == 0) goto L75
            if (r0 != r1) goto L70
            int r0 = r2.x()
            int r1 = r2.d()
            int r1 = r1 + r0
        L5b:
            long r3 = r2.t()
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            r6.add(r0)
            int r0 = r2.d()
            if (r0 < r1) goto L5b
            r5.u(r1)
            return
        L70:
            androidx.glance.appwidget.protobuf.A$a r5 = androidx.glance.appwidget.protobuf.A.c()
            throw r5
        L75:
            long r0 = r2.t()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r6.add(r0)
            boolean r0 = r2.e()
            if (r0 == 0) goto L87
        L86:
            return
        L87:
            int r0 = r2.w()
            int r1 = r5.f31332b
            if (r0 == r1) goto L75
            r5.f31334d = r0
            return
    }

    public final void r(java.util.List<java.lang.String> r5, boolean r6) throws java.io.IOException {
            r4 = this;
            int r0 = r4.f31332b
            r0 = r0 & 7
            r1 = 2
            if (r0 != r1) goto L50
            boolean r0 = r5 instanceof androidx.glance.appwidget.protobuf.E
            androidx.glance.appwidget.protobuf.j r2 = r4.f31331a
            if (r0 == 0) goto L2a
            if (r6 != 0) goto L2a
            r0 = r5
            androidx.glance.appwidget.protobuf.E r0 = (androidx.glance.appwidget.protobuf.E) r0
        L12:
            r4.e()
            r0.z()
            boolean r5 = r2.e()
            if (r5 == 0) goto L1f
            goto L44
        L1f:
            int r5 = r2.w()
            int r6 = r4.f31332b
            if (r5 == r6) goto L12
            r4.f31334d = r5
            return
        L2a:
            if (r6 == 0) goto L34
            r4.v(r1)
            java.lang.String r0 = r2.v()
            goto L3b
        L34:
            r4.v(r1)
            java.lang.String r0 = r2.u()
        L3b:
            r5.add(r0)
            boolean r0 = r2.e()
            if (r0 == 0) goto L45
        L44:
            return
        L45:
            int r0 = r2.w()
            int r3 = r4.f31332b
            if (r0 == r3) goto L2a
            r4.f31334d = r0
            return
        L50:
            androidx.glance.appwidget.protobuf.A$a r4 = androidx.glance.appwidget.protobuf.A.c()
            throw r4
    }

    public final void s(java.util.List<java.lang.Integer> r4) throws java.io.IOException {
            r3 = this;
            boolean r0 = r4 instanceof androidx.glance.appwidget.protobuf.C2901y
            r1 = 2
            androidx.glance.appwidget.protobuf.j r2 = r3.f31331a
            if (r0 == 0) goto L4a
            r0 = r4
            androidx.glance.appwidget.protobuf.y r0 = (androidx.glance.appwidget.protobuf.C2901y) r0
            int r4 = r3.f31332b
            r4 = r4 & 7
            if (r4 == 0) goto L31
            if (r4 != r1) goto L2c
            int r4 = r2.x()
            int r1 = r2.d()
            int r1 = r1 + r4
        L1b:
            int r4 = r2.x()
            r0.e(r4)
            int r4 = r2.d()
            if (r4 < r1) goto L1b
            r3.u(r1)
            return
        L2c:
            androidx.glance.appwidget.protobuf.A$a r3 = androidx.glance.appwidget.protobuf.A.c()
            throw r3
        L31:
            int r4 = r2.x()
            r0.e(r4)
            boolean r4 = r2.e()
            if (r4 == 0) goto L3f
            goto L86
        L3f:
            int r4 = r2.w()
            int r1 = r3.f31332b
            if (r4 == r1) goto L31
            r3.f31334d = r4
            return
        L4a:
            int r0 = r3.f31332b
            r0 = r0 & 7
            if (r0 == 0) goto L75
            if (r0 != r1) goto L70
            int r0 = r2.x()
            int r1 = r2.d()
            int r1 = r1 + r0
        L5b:
            int r0 = r2.x()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.add(r0)
            int r0 = r2.d()
            if (r0 < r1) goto L5b
            r3.u(r1)
            return
        L70:
            androidx.glance.appwidget.protobuf.A$a r3 = androidx.glance.appwidget.protobuf.A.c()
            throw r3
        L75:
            int r0 = r2.x()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.add(r0)
            boolean r0 = r2.e()
            if (r0 == 0) goto L87
        L86:
            return
        L87:
            int r0 = r2.w()
            int r1 = r3.f31332b
            if (r0 == r1) goto L75
            r3.f31334d = r0
            return
    }

    public final void t(java.util.List<java.lang.Long> r6) throws java.io.IOException {
            r5 = this;
            boolean r0 = r6 instanceof androidx.glance.appwidget.protobuf.I
            r1 = 2
            androidx.glance.appwidget.protobuf.j r2 = r5.f31331a
            if (r0 == 0) goto L4a
            r0 = r6
            androidx.glance.appwidget.protobuf.I r0 = (androidx.glance.appwidget.protobuf.I) r0
            int r6 = r5.f31332b
            r6 = r6 & 7
            if (r6 == 0) goto L31
            if (r6 != r1) goto L2c
            int r6 = r2.x()
            int r1 = r2.d()
            int r1 = r1 + r6
        L1b:
            long r3 = r2.y()
            r0.e(r3)
            int r6 = r2.d()
            if (r6 < r1) goto L1b
            r5.u(r1)
            return
        L2c:
            androidx.glance.appwidget.protobuf.A$a r5 = androidx.glance.appwidget.protobuf.A.c()
            throw r5
        L31:
            long r3 = r2.y()
            r0.e(r3)
            boolean r6 = r2.e()
            if (r6 == 0) goto L3f
            goto L86
        L3f:
            int r6 = r2.w()
            int r1 = r5.f31332b
            if (r6 == r1) goto L31
            r5.f31334d = r6
            return
        L4a:
            int r0 = r5.f31332b
            r0 = r0 & 7
            if (r0 == 0) goto L75
            if (r0 != r1) goto L70
            int r0 = r2.x()
            int r1 = r2.d()
            int r1 = r1 + r0
        L5b:
            long r3 = r2.y()
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            r6.add(r0)
            int r0 = r2.d()
            if (r0 < r1) goto L5b
            r5.u(r1)
            return
        L70:
            androidx.glance.appwidget.protobuf.A$a r5 = androidx.glance.appwidget.protobuf.A.c()
            throw r5
        L75:
            long r0 = r2.y()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r6.add(r0)
            boolean r0 = r2.e()
            if (r0 == 0) goto L87
        L86:
            return
        L87:
            int r0 = r2.w()
            int r1 = r5.f31332b
            if (r0 == r1) goto L75
            r5.f31334d = r0
            return
    }

    public final void u(int r1) throws java.io.IOException {
            r0 = this;
            androidx.glance.appwidget.protobuf.j r0 = r0.f31331a
            int r0 = r0.d()
            if (r0 != r1) goto L9
            return
        L9:
            androidx.glance.appwidget.protobuf.A r0 = androidx.glance.appwidget.protobuf.A.g()
            throw r0
    }

    public final void v(int r1) throws java.io.IOException {
            r0 = this;
            int r0 = r0.f31332b
            r0 = r0 & 7
            if (r0 != r1) goto L7
            return
        L7:
            androidx.glance.appwidget.protobuf.A$a r0 = androidx.glance.appwidget.protobuf.A.c()
            throw r0
    }

    public final boolean w() throws java.io.IOException {
            r2 = this;
            androidx.glance.appwidget.protobuf.j r0 = r2.f31331a
            boolean r1 = r0.e()
            if (r1 != 0) goto L14
            int r1 = r2.f31332b
            int r2 = r2.f31333c
            if (r1 != r2) goto Lf
            goto L14
        Lf:
            boolean r2 = r0.z(r1)
            return r2
        L14:
            r2 = 0
            return r2
    }
}
