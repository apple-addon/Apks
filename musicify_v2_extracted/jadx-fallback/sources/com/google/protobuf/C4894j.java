package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4894j implements com.google.protobuf.y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.protobuf.AbstractC4892i f55889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f55890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f55891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f55892d;

    public C4894j(com.google.protobuf.AbstractC4892i r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f55892d = r0
            java.lang.String r0 = "input"
            com.google.protobuf.K.a(r2, r0)
            r1.f55889a = r2
            r2.f55866d = r1
            return
    }

    public static void T(int r0) throws java.io.IOException {
            r0 = r0 & 3
            if (r0 != 0) goto L5
            return
        L5:
            com.google.protobuf.L r0 = com.google.protobuf.L.g()
            throw r0
    }

    public static void U(int r0) throws java.io.IOException {
            r0 = r0 & 7
            if (r0 != 0) goto L5
            return
        L5:
            com.google.protobuf.L r0 = com.google.protobuf.L.g()
            throw r0
    }

    @Override // com.google.protobuf.y0
    public final int A() throws java.io.IOException {
            r1 = this;
            int r0 = r1.f55892d
            if (r0 == 0) goto La
            r1.f55890b = r0
            r0 = 0
            r1.f55892d = r0
            goto L12
        La:
            com.google.protobuf.i r0 = r1.f55889a
            int r0 = r0.F()
            r1.f55890b = r0
        L12:
            int r0 = r1.f55890b
            if (r0 == 0) goto L1e
            int r1 = r1.f55891c
            if (r0 != r1) goto L1b
            goto L1e
        L1b:
            int r1 = r0 >>> 3
            return r1
        L1e:
            r1 = 2147483647(0x7fffffff, float:NaN)
            return r1
    }

    @Override // com.google.protobuf.y0
    public final void B(java.util.List<java.lang.String> r2) throws java.io.IOException {
            r1 = this;
            r0 = 0
            r1.Q(r2, r0)
            return
    }

    @Override // com.google.protobuf.y0
    public final void C(java.util.List<java.lang.Float> r6) throws java.io.IOException {
            r5 = this;
            boolean r0 = r6 instanceof com.google.protobuf.F
            r1 = 5
            r2 = 2
            com.google.protobuf.i r3 = r5.f55889a
            if (r0 == 0) goto L4d
            r0 = r6
            com.google.protobuf.F r0 = (com.google.protobuf.F) r0
            int r6 = r5.f55890b
            r6 = r6 & 7
            if (r6 == r2) goto L32
            if (r6 != r1) goto L2d
        L13:
            float r6 = r3.r()
            r0.e(r6)
            boolean r6 = r3.g()
            if (r6 == 0) goto L22
            goto L94
        L22:
            int r6 = r3.F()
            int r1 = r5.f55890b
            if (r6 == r1) goto L13
            r5.f55892d = r6
            return
        L2d:
            com.google.protobuf.L$a r5 = com.google.protobuf.L.d()
            throw r5
        L32:
            int r5 = r3.G()
            T(r5)
            int r6 = r3.f()
            int r4 = r6 + r5
        L3f:
            float r5 = r3.r()
            r0.e(r5)
            int r5 = r3.f()
            if (r5 < r4) goto L3f
            goto L94
        L4d:
            int r0 = r5.f55890b
            r0 = r0 & 7
            if (r0 == r2) goto L77
            if (r0 != r1) goto L72
        L55:
            float r0 = r3.r()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r6.add(r0)
            boolean r0 = r3.g()
            if (r0 == 0) goto L67
            goto L94
        L67:
            int r0 = r3.F()
            int r1 = r5.f55890b
            if (r0 == r1) goto L55
            r5.f55892d = r0
            return
        L72:
            com.google.protobuf.L$a r5 = com.google.protobuf.L.d()
            throw r5
        L77:
            int r5 = r3.G()
            T(r5)
            int r0 = r3.f()
            int r0 = r0 + r5
        L83:
            float r5 = r3.r()
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r6.add(r5)
            int r5 = r3.f()
            if (r5 < r0) goto L83
        L94:
            return
    }

    @Override // com.google.protobuf.y0
    public final boolean D() throws java.io.IOException {
            r2 = this;
            com.google.protobuf.i r0 = r2.f55889a
            boolean r1 = r0.g()
            if (r1 != 0) goto L14
            int r1 = r2.f55890b
            int r2 = r2.f55891c
            if (r1 != r2) goto Lf
            goto L14
        Lf:
            boolean r2 = r0.I(r1)
            return r2
        L14:
            r2 = 0
            return r2
    }

    @Override // com.google.protobuf.y0
    public final int E() throws java.io.IOException {
            r1 = this;
            r0 = 5
            r1.S(r0)
            com.google.protobuf.i r1 = r1.f55889a
            int r1 = r1.z()
            return r1
    }

    @Override // com.google.protobuf.y0
    public final void F(java.util.List<com.google.protobuf.AbstractC4890h> r3) throws java.io.IOException {
            r2 = this;
            int r0 = r2.f55890b
            r0 = r0 & 7
            r1 = 2
            if (r0 != r1) goto L22
        L7:
            com.google.protobuf.h r0 = r2.o()
            r3.add(r0)
            com.google.protobuf.i r0 = r2.f55889a
            boolean r1 = r0.g()
            if (r1 == 0) goto L17
            return
        L17:
            int r0 = r0.F()
            int r1 = r2.f55890b
            if (r0 == r1) goto L7
            r2.f55892d = r0
            return
        L22:
            com.google.protobuf.L$a r2 = com.google.protobuf.L.d()
            throw r2
    }

    @Override // com.google.protobuf.y0
    public final void G(java.util.List<java.lang.Double> r5) throws java.io.IOException {
            r4 = this;
            boolean r0 = r5 instanceof com.google.protobuf.r
            r1 = 2
            r2 = 1
            com.google.protobuf.i r3 = r4.f55889a
            if (r0 == 0) goto L4b
            r0 = r5
            com.google.protobuf.r r0 = (com.google.protobuf.r) r0
            int r5 = r4.f55890b
            r5 = r5 & 7
            if (r5 == r2) goto L32
            if (r5 != r1) goto L2d
            int r4 = r3.G()
            U(r4)
            int r5 = r3.f()
            int r5 = r5 + r4
        L1f:
            double r1 = r3.n()
            r0.e(r1)
            int r4 = r3.f()
            if (r4 < r5) goto L1f
            goto L87
        L2d:
            com.google.protobuf.L$a r4 = com.google.protobuf.L.d()
            throw r4
        L32:
            double r1 = r3.n()
            r0.e(r1)
            boolean r5 = r3.g()
            if (r5 == 0) goto L40
            goto L87
        L40:
            int r5 = r3.F()
            int r1 = r4.f55890b
            if (r5 == r1) goto L32
            r4.f55892d = r5
            return
        L4b:
            int r0 = r4.f55890b
            r0 = r0 & 7
            if (r0 == r2) goto L76
            if (r0 != r1) goto L71
            int r4 = r3.G()
            U(r4)
            int r0 = r3.f()
            int r0 = r0 + r4
        L5f:
            double r1 = r3.n()
            java.lang.Double r4 = java.lang.Double.valueOf(r1)
            r5.add(r4)
            int r4 = r3.f()
            if (r4 < r0) goto L5f
            goto L87
        L71:
            com.google.protobuf.L$a r4 = com.google.protobuf.L.d()
            throw r4
        L76:
            double r0 = r3.n()
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            r5.add(r0)
            boolean r0 = r3.g()
            if (r0 == 0) goto L88
        L87:
            return
        L88:
            int r0 = r3.F()
            int r1 = r4.f55890b
            if (r0 == r1) goto L76
            r4.f55892d = r0
            return
    }

    @Override // com.google.protobuf.y0
    public final long H() throws java.io.IOException {
            r2 = this;
            r0 = 0
            r2.S(r0)
            com.google.protobuf.i r2 = r2.f55889a
            long r0 = r2.u()
            return r0
    }

    @Override // com.google.protobuf.y0
    public final java.lang.String I() throws java.io.IOException {
            r1 = this;
            r0 = 2
            r1.S(r0)
            com.google.protobuf.i r1 = r1.f55889a
            java.lang.String r1 = r1.E()
            return r1
    }

    @Override // com.google.protobuf.y0
    @java.lang.Deprecated
    public final <T> void J(java.util.List<T> r4, com.google.protobuf.A0<T> r5, com.google.protobuf.C4919x r6) throws java.io.IOException {
            r3 = this;
            int r0 = r3.f55890b
            r1 = r0 & 7
            r2 = 3
            if (r1 != r2) goto L2a
        L7:
            java.lang.Object r1 = r5.d()
            r3.O(r1, r5, r6)
            r5.b(r1)
            r4.add(r1)
            com.google.protobuf.i r1 = r3.f55889a
            boolean r2 = r1.g()
            if (r2 != 0) goto L29
            int r2 = r3.f55892d
            if (r2 == 0) goto L21
            goto L29
        L21:
            int r1 = r1.F()
            if (r1 == r0) goto L7
            r3.f55892d = r1
        L29:
            return
        L2a:
            com.google.protobuf.L$a r3 = com.google.protobuf.L.d()
            throw r3
    }

    @Override // com.google.protobuf.y0
    public final <T> void K(java.util.List<T> r4, com.google.protobuf.A0<T> r5, com.google.protobuf.C4919x r6) throws java.io.IOException {
            r3 = this;
            int r0 = r3.f55890b
            r1 = r0 & 7
            r2 = 2
            if (r1 != r2) goto L2a
        L7:
            java.lang.Object r1 = r5.d()
            r3.P(r1, r5, r6)
            r5.b(r1)
            r4.add(r1)
            com.google.protobuf.i r1 = r3.f55889a
            boolean r2 = r1.g()
            if (r2 != 0) goto L29
            int r2 = r3.f55892d
            if (r2 == 0) goto L21
            goto L29
        L21:
            int r1 = r1.F()
            if (r1 == r0) goto L7
            r3.f55892d = r1
        L29:
            return
        L2a:
            com.google.protobuf.L$a r3 = com.google.protobuf.L.d()
            throw r3
    }

    @Override // com.google.protobuf.y0
    public final <T> void L(T r2, com.google.protobuf.A0<T> r3, com.google.protobuf.C4919x r4) throws java.io.IOException {
            r1 = this;
            r0 = 3
            r1.S(r0)
            r1.O(r2, r3, r4)
            return
    }

    @Override // com.google.protobuf.y0
    public final <T> void M(T r2, com.google.protobuf.A0<T> r3, com.google.protobuf.C4919x r4) throws java.io.IOException {
            r1 = this;
            r0 = 2
            r1.S(r0)
            r1.P(r2, r3, r4)
            return
    }

    @Override // com.google.protobuf.y0
    public final void N() {
            r0 = this;
            com.google.protobuf.i r0 = r0.f55889a
            r0.getClass()
            return
    }

    public final <T> void O(T r3, com.google.protobuf.A0<T> r4, com.google.protobuf.C4919x r5) throws java.io.IOException {
            r2 = this;
            int r0 = r2.f55891c
            int r1 = r2.f55890b
            int r1 = r1 >>> 3
            int r1 = r1 << 3
            r1 = r1 | 4
            r2.f55891c = r1
            r4.g(r3, r2, r5)     // Catch: java.lang.Throwable -> L1d
            int r3 = r2.f55890b     // Catch: java.lang.Throwable -> L1d
            int r4 = r2.f55891c     // Catch: java.lang.Throwable -> L1d
            if (r3 != r4) goto L18
            r2.f55891c = r0
            return
        L18:
            com.google.protobuf.L r3 = com.google.protobuf.L.g()     // Catch: java.lang.Throwable -> L1d
            throw r3     // Catch: java.lang.Throwable -> L1d
        L1d:
            r3 = move-exception
            r2.f55891c = r0
            throw r3
    }

    public final <T> void P(T r5, com.google.protobuf.A0<T> r6, com.google.protobuf.C4919x r7) throws java.io.IOException {
            r4 = this;
            com.google.protobuf.i r0 = r4.f55889a
            int r1 = r0.G()
            int r2 = r0.f55863a
            int r3 = r0.f55864b
            if (r2 >= r3) goto L27
            int r1 = r0.k(r1)
            int r2 = r0.f55863a
            int r2 = r2 + 1
            r0.f55863a = r2
            r6.g(r5, r4, r7)
            r4 = 0
            r0.a(r4)
            int r4 = r0.f55863a
            int r4 = r4 + (-1)
            r0.f55863a = r4
            r0.j(r1)
            return
        L27:
            com.google.protobuf.L r4 = new com.google.protobuf.L
            java.lang.String r5 = "Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit."
            r4.<init>(r5)
            throw r4
    }

    public final void Q(java.util.List<java.lang.String> r4, boolean r5) throws java.io.IOException {
            r3 = this;
            int r0 = r3.f55890b
            r0 = r0 & 7
            r1 = 2
            if (r0 != r1) goto L4b
            boolean r0 = r4 instanceof com.google.protobuf.Q
            com.google.protobuf.i r1 = r3.f55889a
            if (r0 == 0) goto L2b
            if (r5 != 0) goto L2b
            r0 = r4
            com.google.protobuf.Q r0 = (com.google.protobuf.Q) r0
        L12:
            com.google.protobuf.h r4 = r3.o()
            r0.G(r4)
            boolean r4 = r1.g()
            if (r4 == 0) goto L20
            goto L3f
        L20:
            int r4 = r1.F()
            int r5 = r3.f55890b
            if (r4 == r5) goto L12
            r3.f55892d = r4
            return
        L2b:
            if (r5 == 0) goto L32
            java.lang.String r0 = r3.I()
            goto L36
        L32:
            java.lang.String r0 = r3.z()
        L36:
            r4.add(r0)
            boolean r0 = r1.g()
            if (r0 == 0) goto L40
        L3f:
            return
        L40:
            int r0 = r1.F()
            int r2 = r3.f55890b
            if (r0 == r2) goto L2b
            r3.f55892d = r0
            return
        L4b:
            com.google.protobuf.L$a r3 = com.google.protobuf.L.d()
            throw r3
    }

    public final void R(int r1) throws java.io.IOException {
            r0 = this;
            com.google.protobuf.i r0 = r0.f55889a
            int r0 = r0.f()
            if (r0 != r1) goto L9
            return
        L9:
            com.google.protobuf.L r0 = com.google.protobuf.L.h()
            throw r0
    }

    public final void S(int r1) throws java.io.IOException {
            r0 = this;
            int r0 = r0.f55890b
            r0 = r0 & 7
            if (r0 != r1) goto L7
            return
        L7:
            com.google.protobuf.L$a r0 = com.google.protobuf.L.d()
            throw r0
    }

    @Override // com.google.protobuf.y0
    public final long a() throws java.io.IOException {
            r2 = this;
            r0 = 1
            r2.S(r0)
            com.google.protobuf.i r2 = r2.f55889a
            long r0 = r2.q()
            return r0
    }

    @Override // com.google.protobuf.y0
    public final void b(java.util.List<java.lang.Integer> r6) throws java.io.IOException {
            r5 = this;
            boolean r0 = r6 instanceof com.google.protobuf.J
            r1 = 5
            r2 = 2
            com.google.protobuf.i r3 = r5.f55889a
            if (r0 == 0) goto L4d
            r0 = r6
            com.google.protobuf.J r0 = (com.google.protobuf.J) r0
            int r6 = r5.f55890b
            r6 = r6 & 7
            if (r6 == r2) goto L32
            if (r6 != r1) goto L2d
        L13:
            int r6 = r3.z()
            r0.e(r6)
            boolean r6 = r3.g()
            if (r6 == 0) goto L22
            goto L94
        L22:
            int r6 = r3.F()
            int r1 = r5.f55890b
            if (r6 == r1) goto L13
            r5.f55892d = r6
            return
        L2d:
            com.google.protobuf.L$a r5 = com.google.protobuf.L.d()
            throw r5
        L32:
            int r5 = r3.G()
            T(r5)
            int r6 = r3.f()
            int r4 = r6 + r5
        L3f:
            int r5 = r3.z()
            r0.e(r5)
            int r5 = r3.f()
            if (r5 < r4) goto L3f
            goto L94
        L4d:
            int r0 = r5.f55890b
            r0 = r0 & 7
            if (r0 == r2) goto L77
            if (r0 != r1) goto L72
        L55:
            int r0 = r3.z()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6.add(r0)
            boolean r0 = r3.g()
            if (r0 == 0) goto L67
            goto L94
        L67:
            int r0 = r3.F()
            int r1 = r5.f55890b
            if (r0 == r1) goto L55
            r5.f55892d = r0
            return
        L72:
            com.google.protobuf.L$a r5 = com.google.protobuf.L.d()
            throw r5
        L77:
            int r5 = r3.G()
            T(r5)
            int r0 = r3.f()
            int r0 = r0 + r5
        L83:
            int r5 = r3.z()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r6.add(r5)
            int r5 = r3.f()
            if (r5 < r0) goto L83
        L94:
            return
    }

    @Override // com.google.protobuf.y0
    public final void c(java.util.List<java.lang.Long> r6) throws java.io.IOException {
            r5 = this;
            boolean r0 = r6 instanceof com.google.protobuf.T
            r1 = 2
            com.google.protobuf.i r2 = r5.f55889a
            if (r0 == 0) goto L4a
            r0 = r6
            com.google.protobuf.T r0 = (com.google.protobuf.T) r0
            int r6 = r5.f55890b
            r6 = r6 & 7
            if (r6 == 0) goto L31
            if (r6 != r1) goto L2c
            int r6 = r2.G()
            int r1 = r2.f()
            int r1 = r1 + r6
        L1b:
            long r3 = r2.C()
            r0.e(r3)
            int r6 = r2.f()
            if (r6 < r1) goto L1b
            r5.R(r1)
            return
        L2c:
            com.google.protobuf.L$a r5 = com.google.protobuf.L.d()
            throw r5
        L31:
            long r3 = r2.C()
            r0.e(r3)
            boolean r6 = r2.g()
            if (r6 == 0) goto L3f
            goto L86
        L3f:
            int r6 = r2.F()
            int r1 = r5.f55890b
            if (r6 == r1) goto L31
            r5.f55892d = r6
            return
        L4a:
            int r0 = r5.f55890b
            r0 = r0 & 7
            if (r0 == 0) goto L75
            if (r0 != r1) goto L70
            int r0 = r2.G()
            int r1 = r2.f()
            int r1 = r1 + r0
        L5b:
            long r3 = r2.C()
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            r6.add(r0)
            int r0 = r2.f()
            if (r0 < r1) goto L5b
            r5.R(r1)
            return
        L70:
            com.google.protobuf.L$a r5 = com.google.protobuf.L.d()
            throw r5
        L75:
            long r0 = r2.C()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r6.add(r0)
            boolean r0 = r2.g()
            if (r0 == 0) goto L87
        L86:
            return
        L87:
            int r0 = r2.F()
            int r1 = r5.f55890b
            if (r0 == r1) goto L75
            r5.f55892d = r0
            return
    }

    @Override // com.google.protobuf.y0
    public final boolean d() throws java.io.IOException {
            r1 = this;
            r0 = 0
            r1.S(r0)
            com.google.protobuf.i r1 = r1.f55889a
            boolean r1 = r1.l()
            return r1
    }

    @Override // com.google.protobuf.y0
    public final long e() throws java.io.IOException {
            r2 = this;
            r0 = 1
            r2.S(r0)
            com.google.protobuf.i r2 = r2.f55889a
            long r0 = r2.A()
            return r0
    }

    @Override // com.google.protobuf.y0
    public final void f(java.util.List<java.lang.Long> r6) throws java.io.IOException {
            r5 = this;
            boolean r0 = r6 instanceof com.google.protobuf.T
            r1 = 2
            com.google.protobuf.i r2 = r5.f55889a
            if (r0 == 0) goto L4a
            r0 = r6
            com.google.protobuf.T r0 = (com.google.protobuf.T) r0
            int r6 = r5.f55890b
            r6 = r6 & 7
            if (r6 == 0) goto L31
            if (r6 != r1) goto L2c
            int r6 = r2.G()
            int r1 = r2.f()
            int r1 = r1 + r6
        L1b:
            long r3 = r2.H()
            r0.e(r3)
            int r6 = r2.f()
            if (r6 < r1) goto L1b
            r5.R(r1)
            return
        L2c:
            com.google.protobuf.L$a r5 = com.google.protobuf.L.d()
            throw r5
        L31:
            long r3 = r2.H()
            r0.e(r3)
            boolean r6 = r2.g()
            if (r6 == 0) goto L3f
            goto L86
        L3f:
            int r6 = r2.F()
            int r1 = r5.f55890b
            if (r6 == r1) goto L31
            r5.f55892d = r6
            return
        L4a:
            int r0 = r5.f55890b
            r0 = r0 & 7
            if (r0 == 0) goto L75
            if (r0 != r1) goto L70
            int r0 = r2.G()
            int r1 = r2.f()
            int r1 = r1 + r0
        L5b:
            long r3 = r2.H()
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            r6.add(r0)
            int r0 = r2.f()
            if (r0 < r1) goto L5b
            r5.R(r1)
            return
        L70:
            com.google.protobuf.L$a r5 = com.google.protobuf.L.d()
            throw r5
        L75:
            long r0 = r2.H()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r6.add(r0)
            boolean r0 = r2.g()
            if (r0 == 0) goto L87
        L86:
            return
        L87:
            int r0 = r2.F()
            int r1 = r5.f55890b
            if (r0 == r1) goto L75
            r5.f55892d = r0
            return
    }

    @Override // com.google.protobuf.y0
    public final int g() throws java.io.IOException {
            r1 = this;
            r0 = 0
            r1.S(r0)
            com.google.protobuf.i r1 = r1.f55889a
            int r1 = r1.G()
            return r1
    }

    @Override // com.google.protobuf.y0
    public final int getTag() {
            r0 = this;
            int r0 = r0.f55890b
            return r0
    }

    @Override // com.google.protobuf.y0
    public final void h() throws java.io.IOException {
            r1 = this;
            r0 = 2
            r1.S(r0)
            com.google.protobuf.i r1 = r1.f55889a
            int r0 = r1.G()
            r1.k(r0)
            r1 = 0
            throw r1
    }

    @Override // com.google.protobuf.y0
    public final void i(java.util.List<java.lang.Long> r6) throws java.io.IOException {
            r5 = this;
            boolean r0 = r6 instanceof com.google.protobuf.T
            r1 = 2
            com.google.protobuf.i r2 = r5.f55889a
            if (r0 == 0) goto L4a
            r0 = r6
            com.google.protobuf.T r0 = (com.google.protobuf.T) r0
            int r6 = r5.f55890b
            r6 = r6 & 7
            if (r6 == 0) goto L31
            if (r6 != r1) goto L2c
            int r6 = r2.G()
            int r1 = r2.f()
            int r1 = r1 + r6
        L1b:
            long r3 = r2.u()
            r0.e(r3)
            int r6 = r2.f()
            if (r6 < r1) goto L1b
            r5.R(r1)
            return
        L2c:
            com.google.protobuf.L$a r5 = com.google.protobuf.L.d()
            throw r5
        L31:
            long r3 = r2.u()
            r0.e(r3)
            boolean r6 = r2.g()
            if (r6 == 0) goto L3f
            goto L86
        L3f:
            int r6 = r2.F()
            int r1 = r5.f55890b
            if (r6 == r1) goto L31
            r5.f55892d = r6
            return
        L4a:
            int r0 = r5.f55890b
            r0 = r0 & 7
            if (r0 == 0) goto L75
            if (r0 != r1) goto L70
            int r0 = r2.G()
            int r1 = r2.f()
            int r1 = r1 + r0
        L5b:
            long r3 = r2.u()
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            r6.add(r0)
            int r0 = r2.f()
            if (r0 < r1) goto L5b
            r5.R(r1)
            return
        L70:
            com.google.protobuf.L$a r5 = com.google.protobuf.L.d()
            throw r5
        L75:
            long r0 = r2.u()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r6.add(r0)
            boolean r0 = r2.g()
            if (r0 == 0) goto L87
        L86:
            return
        L87:
            int r0 = r2.F()
            int r1 = r5.f55890b
            if (r0 == r1) goto L75
            r5.f55892d = r0
            return
    }

    @Override // com.google.protobuf.y0
    public final void j(java.util.List<java.lang.Integer> r4) throws java.io.IOException {
            r3 = this;
            boolean r0 = r4 instanceof com.google.protobuf.J
            r1 = 2
            com.google.protobuf.i r2 = r3.f55889a
            if (r0 == 0) goto L4a
            r0 = r4
            com.google.protobuf.J r0 = (com.google.protobuf.J) r0
            int r4 = r3.f55890b
            r4 = r4 & 7
            if (r4 == 0) goto L31
            if (r4 != r1) goto L2c
            int r4 = r2.G()
            int r1 = r2.f()
            int r1 = r1 + r4
        L1b:
            int r4 = r2.o()
            r0.e(r4)
            int r4 = r2.f()
            if (r4 < r1) goto L1b
            r3.R(r1)
            return
        L2c:
            com.google.protobuf.L$a r3 = com.google.protobuf.L.d()
            throw r3
        L31:
            int r4 = r2.o()
            r0.e(r4)
            boolean r4 = r2.g()
            if (r4 == 0) goto L3f
            goto L86
        L3f:
            int r4 = r2.F()
            int r1 = r3.f55890b
            if (r4 == r1) goto L31
            r3.f55892d = r4
            return
        L4a:
            int r0 = r3.f55890b
            r0 = r0 & 7
            if (r0 == 0) goto L75
            if (r0 != r1) goto L70
            int r0 = r2.G()
            int r1 = r2.f()
            int r1 = r1 + r0
        L5b:
            int r0 = r2.o()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.add(r0)
            int r0 = r2.f()
            if (r0 < r1) goto L5b
            r3.R(r1)
            return
        L70:
            com.google.protobuf.L$a r3 = com.google.protobuf.L.d()
            throw r3
        L75:
            int r0 = r2.o()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.add(r0)
            boolean r0 = r2.g()
            if (r0 == 0) goto L87
        L86:
            return
        L87:
            int r0 = r2.F()
            int r1 = r3.f55890b
            if (r0 == r1) goto L75
            r3.f55892d = r0
            return
    }

    @Override // com.google.protobuf.y0
    public final int k() throws java.io.IOException {
            r1 = this;
            r0 = 0
            r1.S(r0)
            com.google.protobuf.i r1 = r1.f55889a
            int r1 = r1.o()
            return r1
    }

    @Override // com.google.protobuf.y0
    public final int l() throws java.io.IOException {
            r1 = this;
            r0 = 0
            r1.S(r0)
            com.google.protobuf.i r1 = r1.f55889a
            int r1 = r1.B()
            return r1
    }

    @Override // com.google.protobuf.y0
    public final void m(java.util.List<java.lang.Boolean> r4) throws java.io.IOException {
            r3 = this;
            boolean r0 = r4 instanceof com.google.protobuf.C4886f
            r1 = 2
            com.google.protobuf.i r2 = r3.f55889a
            if (r0 == 0) goto L4a
            r0 = r4
            com.google.protobuf.f r0 = (com.google.protobuf.C4886f) r0
            int r4 = r3.f55890b
            r4 = r4 & 7
            if (r4 == 0) goto L31
            if (r4 != r1) goto L2c
            int r4 = r2.G()
            int r1 = r2.f()
            int r1 = r1 + r4
        L1b:
            boolean r4 = r2.l()
            r0.e(r4)
            int r4 = r2.f()
            if (r4 < r1) goto L1b
            r3.R(r1)
            return
        L2c:
            com.google.protobuf.L$a r3 = com.google.protobuf.L.d()
            throw r3
        L31:
            boolean r4 = r2.l()
            r0.e(r4)
            boolean r4 = r2.g()
            if (r4 == 0) goto L3f
            goto L86
        L3f:
            int r4 = r2.F()
            int r1 = r3.f55890b
            if (r4 == r1) goto L31
            r3.f55892d = r4
            return
        L4a:
            int r0 = r3.f55890b
            r0 = r0 & 7
            if (r0 == 0) goto L75
            if (r0 != r1) goto L70
            int r0 = r2.G()
            int r1 = r2.f()
            int r1 = r1 + r0
        L5b:
            boolean r0 = r2.l()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r4.add(r0)
            int r0 = r2.f()
            if (r0 < r1) goto L5b
            r3.R(r1)
            return
        L70:
            com.google.protobuf.L$a r3 = com.google.protobuf.L.d()
            throw r3
        L75:
            boolean r0 = r2.l()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r4.add(r0)
            boolean r0 = r2.g()
            if (r0 == 0) goto L87
        L86:
            return
        L87:
            int r0 = r2.F()
            int r1 = r3.f55890b
            if (r0 == r1) goto L75
            r3.f55892d = r0
            return
    }

    @Override // com.google.protobuf.y0
    public final void n(java.util.List<java.lang.String> r2) throws java.io.IOException {
            r1 = this;
            r0 = 1
            r1.Q(r2, r0)
            return
    }

    @Override // com.google.protobuf.y0
    public final com.google.protobuf.AbstractC4890h o() throws java.io.IOException {
            r1 = this;
            r0 = 2
            r1.S(r0)
            com.google.protobuf.i r1 = r1.f55889a
            com.google.protobuf.h$h r1 = r1.m()
            return r1
    }

    @Override // com.google.protobuf.y0
    public final int p() throws java.io.IOException {
            r1 = this;
            r0 = 0
            r1.S(r0)
            com.google.protobuf.i r1 = r1.f55889a
            int r1 = r1.t()
            return r1
    }

    @Override // com.google.protobuf.y0
    public final void q(java.util.List<java.lang.Long> r5) throws java.io.IOException {
            r4 = this;
            boolean r0 = r5 instanceof com.google.protobuf.T
            r1 = 2
            r2 = 1
            com.google.protobuf.i r3 = r4.f55889a
            if (r0 == 0) goto L4b
            r0 = r5
            com.google.protobuf.T r0 = (com.google.protobuf.T) r0
            int r5 = r4.f55890b
            r5 = r5 & 7
            if (r5 == r2) goto L32
            if (r5 != r1) goto L2d
            int r4 = r3.G()
            U(r4)
            int r5 = r3.f()
            int r5 = r5 + r4
        L1f:
            long r1 = r3.q()
            r0.e(r1)
            int r4 = r3.f()
            if (r4 < r5) goto L1f
            goto L87
        L2d:
            com.google.protobuf.L$a r4 = com.google.protobuf.L.d()
            throw r4
        L32:
            long r1 = r3.q()
            r0.e(r1)
            boolean r5 = r3.g()
            if (r5 == 0) goto L40
            goto L87
        L40:
            int r5 = r3.F()
            int r1 = r4.f55890b
            if (r5 == r1) goto L32
            r4.f55892d = r5
            return
        L4b:
            int r0 = r4.f55890b
            r0 = r0 & 7
            if (r0 == r2) goto L76
            if (r0 != r1) goto L71
            int r4 = r3.G()
            U(r4)
            int r0 = r3.f()
            int r0 = r0 + r4
        L5f:
            long r1 = r3.q()
            java.lang.Long r4 = java.lang.Long.valueOf(r1)
            r5.add(r4)
            int r4 = r3.f()
            if (r4 < r0) goto L5f
            goto L87
        L71:
            com.google.protobuf.L$a r4 = com.google.protobuf.L.d()
            throw r4
        L76:
            long r0 = r3.q()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r5.add(r0)
            boolean r0 = r3.g()
            if (r0 == 0) goto L88
        L87:
            return
        L88:
            int r0 = r3.F()
            int r1 = r4.f55890b
            if (r0 == r1) goto L76
            r4.f55892d = r0
            return
    }

    @Override // com.google.protobuf.y0
    public final void r(java.util.List<java.lang.Integer> r4) throws java.io.IOException {
            r3 = this;
            boolean r0 = r4 instanceof com.google.protobuf.J
            r1 = 2
            com.google.protobuf.i r2 = r3.f55889a
            if (r0 == 0) goto L4a
            r0 = r4
            com.google.protobuf.J r0 = (com.google.protobuf.J) r0
            int r4 = r3.f55890b
            r4 = r4 & 7
            if (r4 == 0) goto L31
            if (r4 != r1) goto L2c
            int r4 = r2.G()
            int r1 = r2.f()
            int r1 = r1 + r4
        L1b:
            int r4 = r2.B()
            r0.e(r4)
            int r4 = r2.f()
            if (r4 < r1) goto L1b
            r3.R(r1)
            return
        L2c:
            com.google.protobuf.L$a r3 = com.google.protobuf.L.d()
            throw r3
        L31:
            int r4 = r2.B()
            r0.e(r4)
            boolean r4 = r2.g()
            if (r4 == 0) goto L3f
            goto L86
        L3f:
            int r4 = r2.F()
            int r1 = r3.f55890b
            if (r4 == r1) goto L31
            r3.f55892d = r4
            return
        L4a:
            int r0 = r3.f55890b
            r0 = r0 & 7
            if (r0 == 0) goto L75
            if (r0 != r1) goto L70
            int r0 = r2.G()
            int r1 = r2.f()
            int r1 = r1 + r0
        L5b:
            int r0 = r2.B()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.add(r0)
            int r0 = r2.f()
            if (r0 < r1) goto L5b
            r3.R(r1)
            return
        L70:
            com.google.protobuf.L$a r3 = com.google.protobuf.L.d()
            throw r3
        L75:
            int r0 = r2.B()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.add(r0)
            boolean r0 = r2.g()
            if (r0 == 0) goto L87
        L86:
            return
        L87:
            int r0 = r2.F()
            int r1 = r3.f55890b
            if (r0 == r1) goto L75
            r3.f55892d = r0
            return
    }

    @Override // com.google.protobuf.y0
    public final double readDouble() throws java.io.IOException {
            r2 = this;
            r0 = 1
            r2.S(r0)
            com.google.protobuf.i r2 = r2.f55889a
            double r0 = r2.n()
            return r0
    }

    @Override // com.google.protobuf.y0
    public final float readFloat() throws java.io.IOException {
            r1 = this;
            r0 = 5
            r1.S(r0)
            com.google.protobuf.i r1 = r1.f55889a
            float r1 = r1.r()
            return r1
    }

    @Override // com.google.protobuf.y0
    public final long s() throws java.io.IOException {
            r2 = this;
            r0 = 0
            r2.S(r0)
            com.google.protobuf.i r2 = r2.f55889a
            long r0 = r2.H()
            return r0
    }

    @Override // com.google.protobuf.y0
    public final void t(java.util.List<java.lang.Integer> r4) throws java.io.IOException {
            r3 = this;
            boolean r0 = r4 instanceof com.google.protobuf.J
            r1 = 2
            com.google.protobuf.i r2 = r3.f55889a
            if (r0 == 0) goto L4a
            r0 = r4
            com.google.protobuf.J r0 = (com.google.protobuf.J) r0
            int r4 = r3.f55890b
            r4 = r4 & 7
            if (r4 == 0) goto L31
            if (r4 != r1) goto L2c
            int r4 = r2.G()
            int r1 = r2.f()
            int r1 = r1 + r4
        L1b:
            int r4 = r2.G()
            r0.e(r4)
            int r4 = r2.f()
            if (r4 < r1) goto L1b
            r3.R(r1)
            return
        L2c:
            com.google.protobuf.L$a r3 = com.google.protobuf.L.d()
            throw r3
        L31:
            int r4 = r2.G()
            r0.e(r4)
            boolean r4 = r2.g()
            if (r4 == 0) goto L3f
            goto L86
        L3f:
            int r4 = r2.F()
            int r1 = r3.f55890b
            if (r4 == r1) goto L31
            r3.f55892d = r4
            return
        L4a:
            int r0 = r3.f55890b
            r0 = r0 & 7
            if (r0 == 0) goto L75
            if (r0 != r1) goto L70
            int r0 = r2.G()
            int r1 = r2.f()
            int r1 = r1 + r0
        L5b:
            int r0 = r2.G()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.add(r0)
            int r0 = r2.f()
            if (r0 < r1) goto L5b
            r3.R(r1)
            return
        L70:
            com.google.protobuf.L$a r3 = com.google.protobuf.L.d()
            throw r3
        L75:
            int r0 = r2.G()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.add(r0)
            boolean r0 = r2.g()
            if (r0 == 0) goto L87
        L86:
            return
        L87:
            int r0 = r2.F()
            int r1 = r3.f55890b
            if (r0 == r1) goto L75
            r3.f55892d = r0
            return
    }

    @Override // com.google.protobuf.y0
    public final int u() throws java.io.IOException {
            r1 = this;
            r0 = 5
            r1.S(r0)
            com.google.protobuf.i r1 = r1.f55889a
            int r1 = r1.p()
            return r1
    }

    @Override // com.google.protobuf.y0
    public final void v(java.util.List<java.lang.Long> r5) throws java.io.IOException {
            r4 = this;
            boolean r0 = r5 instanceof com.google.protobuf.T
            r1 = 2
            r2 = 1
            com.google.protobuf.i r3 = r4.f55889a
            if (r0 == 0) goto L4b
            r0 = r5
            com.google.protobuf.T r0 = (com.google.protobuf.T) r0
            int r5 = r4.f55890b
            r5 = r5 & 7
            if (r5 == r2) goto L32
            if (r5 != r1) goto L2d
            int r4 = r3.G()
            U(r4)
            int r5 = r3.f()
            int r5 = r5 + r4
        L1f:
            long r1 = r3.A()
            r0.e(r1)
            int r4 = r3.f()
            if (r4 < r5) goto L1f
            goto L87
        L2d:
            com.google.protobuf.L$a r4 = com.google.protobuf.L.d()
            throw r4
        L32:
            long r1 = r3.A()
            r0.e(r1)
            boolean r5 = r3.g()
            if (r5 == 0) goto L40
            goto L87
        L40:
            int r5 = r3.F()
            int r1 = r4.f55890b
            if (r5 == r1) goto L32
            r4.f55892d = r5
            return
        L4b:
            int r0 = r4.f55890b
            r0 = r0 & 7
            if (r0 == r2) goto L76
            if (r0 != r1) goto L71
            int r4 = r3.G()
            U(r4)
            int r0 = r3.f()
            int r0 = r0 + r4
        L5f:
            long r1 = r3.A()
            java.lang.Long r4 = java.lang.Long.valueOf(r1)
            r5.add(r4)
            int r4 = r3.f()
            if (r4 < r0) goto L5f
            goto L87
        L71:
            com.google.protobuf.L$a r4 = com.google.protobuf.L.d()
            throw r4
        L76:
            long r0 = r3.A()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r5.add(r0)
            boolean r0 = r3.g()
            if (r0 == 0) goto L88
        L87:
            return
        L88:
            int r0 = r3.F()
            int r1 = r4.f55890b
            if (r0 == r1) goto L76
            r4.f55892d = r0
            return
    }

    @Override // com.google.protobuf.y0
    public final void w(java.util.List<java.lang.Integer> r4) throws java.io.IOException {
            r3 = this;
            boolean r0 = r4 instanceof com.google.protobuf.J
            r1 = 2
            com.google.protobuf.i r2 = r3.f55889a
            if (r0 == 0) goto L4a
            r0 = r4
            com.google.protobuf.J r0 = (com.google.protobuf.J) r0
            int r4 = r3.f55890b
            r4 = r4 & 7
            if (r4 == 0) goto L31
            if (r4 != r1) goto L2c
            int r4 = r2.G()
            int r1 = r2.f()
            int r1 = r1 + r4
        L1b:
            int r4 = r2.t()
            r0.e(r4)
            int r4 = r2.f()
            if (r4 < r1) goto L1b
            r3.R(r1)
            return
        L2c:
            com.google.protobuf.L$a r3 = com.google.protobuf.L.d()
            throw r3
        L31:
            int r4 = r2.t()
            r0.e(r4)
            boolean r4 = r2.g()
            if (r4 == 0) goto L3f
            goto L86
        L3f:
            int r4 = r2.F()
            int r1 = r3.f55890b
            if (r4 == r1) goto L31
            r3.f55892d = r4
            return
        L4a:
            int r0 = r3.f55890b
            r0 = r0 & 7
            if (r0 == 0) goto L75
            if (r0 != r1) goto L70
            int r0 = r2.G()
            int r1 = r2.f()
            int r1 = r1 + r0
        L5b:
            int r0 = r2.t()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.add(r0)
            int r0 = r2.f()
            if (r0 < r1) goto L5b
            r3.R(r1)
            return
        L70:
            com.google.protobuf.L$a r3 = com.google.protobuf.L.d()
            throw r3
        L75:
            int r0 = r2.t()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.add(r0)
            boolean r0 = r2.g()
            if (r0 == 0) goto L87
        L86:
            return
        L87:
            int r0 = r2.F()
            int r1 = r3.f55890b
            if (r0 == r1) goto L75
            r3.f55892d = r0
            return
    }

    @Override // com.google.protobuf.y0
    public final void x(java.util.List<java.lang.Integer> r6) throws java.io.IOException {
            r5 = this;
            boolean r0 = r6 instanceof com.google.protobuf.J
            r1 = 5
            r2 = 2
            com.google.protobuf.i r3 = r5.f55889a
            if (r0 == 0) goto L4d
            r0 = r6
            com.google.protobuf.J r0 = (com.google.protobuf.J) r0
            int r6 = r5.f55890b
            r6 = r6 & 7
            if (r6 == r2) goto L32
            if (r6 != r1) goto L2d
        L13:
            int r6 = r3.p()
            r0.e(r6)
            boolean r6 = r3.g()
            if (r6 == 0) goto L22
            goto L94
        L22:
            int r6 = r3.F()
            int r1 = r5.f55890b
            if (r6 == r1) goto L13
            r5.f55892d = r6
            return
        L2d:
            com.google.protobuf.L$a r5 = com.google.protobuf.L.d()
            throw r5
        L32:
            int r5 = r3.G()
            T(r5)
            int r6 = r3.f()
            int r4 = r6 + r5
        L3f:
            int r5 = r3.p()
            r0.e(r5)
            int r5 = r3.f()
            if (r5 < r4) goto L3f
            goto L94
        L4d:
            int r0 = r5.f55890b
            r0 = r0 & 7
            if (r0 == r2) goto L77
            if (r0 != r1) goto L72
        L55:
            int r0 = r3.p()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6.add(r0)
            boolean r0 = r3.g()
            if (r0 == 0) goto L67
            goto L94
        L67:
            int r0 = r3.F()
            int r1 = r5.f55890b
            if (r0 == r1) goto L55
            r5.f55892d = r0
            return
        L72:
            com.google.protobuf.L$a r5 = com.google.protobuf.L.d()
            throw r5
        L77:
            int r5 = r3.G()
            T(r5)
            int r0 = r3.f()
            int r0 = r0 + r5
        L83:
            int r5 = r3.p()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r6.add(r5)
            int r5 = r3.f()
            if (r5 < r0) goto L83
        L94:
            return
    }

    @Override // com.google.protobuf.y0
    public final long y() throws java.io.IOException {
            r2 = this;
            r0 = 0
            r2.S(r0)
            com.google.protobuf.i r2 = r2.f55889a
            long r0 = r2.C()
            return r0
    }

    @Override // com.google.protobuf.y0
    public final java.lang.String z() throws java.io.IOException {
            r1 = this;
            r0 = 2
            r1.S(r0)
            com.google.protobuf.i r1 = r1.f55889a
            java.lang.String r1 = r1.D()
            return r1
    }
}
