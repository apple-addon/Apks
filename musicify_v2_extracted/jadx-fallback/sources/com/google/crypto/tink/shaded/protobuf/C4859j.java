package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4859j implements com.google.crypto.tink.shaded.protobuf.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.crypto.tink.shaded.protobuf.AbstractC4858i f55480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f55481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f55482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f55483d;

    public C4859j(com.google.crypto.tink.shaded.protobuf.AbstractC4858i r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f55483d = r0
            java.lang.String r0 = "input"
            com.google.crypto.tink.shaded.protobuf.C4873y.a(r2, r0)
            r1.f55480a = r2
            r2.f55450c = r1
            return
    }

    public static void S(int r0) throws java.io.IOException {
            r0 = r0 & 3
            if (r0 != 0) goto L5
            return
        L5:
            com.google.crypto.tink.shaded.protobuf.z r0 = com.google.crypto.tink.shaded.protobuf.C4874z.e()
            throw r0
    }

    public static void T(int r0) throws java.io.IOException {
            r0 = r0 & 7
            if (r0 != 0) goto L5
            return
        L5:
            com.google.crypto.tink.shaded.protobuf.z r0 = com.google.crypto.tink.shaded.protobuf.C4874z.e()
            throw r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final int A() throws java.io.IOException {
            r1 = this;
            int r0 = r1.f55483d
            if (r0 == 0) goto La
            r1.f55481b = r0
            r0 = 0
            r1.f55483d = r0
            goto L12
        La:
            com.google.crypto.tink.shaded.protobuf.i r0 = r1.f55480a
            int r0 = r0.w()
            r1.f55481b = r0
        L12:
            int r0 = r1.f55481b
            if (r0 == 0) goto L1e
            int r1 = r1.f55482c
            if (r0 != r1) goto L1b
            goto L1e
        L1b:
            int r1 = r0 >>> 3
            return r1
        L1e:
            r1 = 2147483647(0x7fffffff, float:NaN)
            return r1
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void B(java.util.List<java.lang.String> r2) throws java.io.IOException {
            r1 = this;
            r0 = 0
            r1.P(r2, r0)
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void C(java.util.List<java.lang.Float> r6) throws java.io.IOException {
            r5 = this;
            boolean r0 = r6 instanceof com.google.crypto.tink.shaded.protobuf.C4869u
            r1 = 5
            r2 = 2
            com.google.crypto.tink.shaded.protobuf.i r3 = r5.f55480a
            if (r0 == 0) goto L4d
            r0 = r6
            com.google.crypto.tink.shaded.protobuf.u r0 = (com.google.crypto.tink.shaded.protobuf.C4869u) r0
            int r6 = r5.f55481b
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
            int r1 = r5.f55481b
            if (r6 == r1) goto L13
            r5.f55483d = r6
            return
        L2d:
            com.google.crypto.tink.shaded.protobuf.z$a r5 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
            throw r5
        L32:
            int r5 = r3.x()
            S(r5)
            int r6 = r3.d()
            int r4 = r6 + r5
        L3f:
            float r5 = r3.n()
            r0.e(r5)
            int r5 = r3.d()
            if (r5 < r4) goto L3f
            goto L94
        L4d:
            int r0 = r5.f55481b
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
            int r1 = r5.f55481b
            if (r0 == r1) goto L55
            r5.f55483d = r0
            return
        L72:
            com.google.crypto.tink.shaded.protobuf.z$a r5 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
            throw r5
        L77:
            int r5 = r3.x()
            S(r5)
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

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final boolean D() throws java.io.IOException {
            r2 = this;
            com.google.crypto.tink.shaded.protobuf.i r0 = r2.f55480a
            boolean r1 = r0.e()
            if (r1 != 0) goto L14
            int r1 = r2.f55481b
            int r2 = r2.f55482c
            if (r1 != r2) goto Lf
            goto L14
        Lf:
            boolean r2 = r0.z(r1)
            return r2
        L14:
            r2 = 0
            return r2
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final int E() throws java.io.IOException {
            r1 = this;
            r0 = 5
            r1.R(r0)
            com.google.crypto.tink.shaded.protobuf.i r1 = r1.f55480a
            int r1 = r1.q()
            return r1
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void F(java.util.List<com.google.crypto.tink.shaded.protobuf.AbstractC4857h> r3) throws java.io.IOException {
            r2 = this;
            int r0 = r2.f55481b
            r0 = r0 & 7
            r1 = 2
            if (r0 != r1) goto L22
        L7:
            com.google.crypto.tink.shaded.protobuf.h r0 = r2.o()
            r3.add(r0)
            com.google.crypto.tink.shaded.protobuf.i r0 = r2.f55480a
            boolean r1 = r0.e()
            if (r1 == 0) goto L17
            return
        L17:
            int r0 = r0.w()
            int r1 = r2.f55481b
            if (r0 == r1) goto L7
            r2.f55483d = r0
            return
        L22:
            com.google.crypto.tink.shaded.protobuf.z$a r2 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
            throw r2
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void G(java.util.List<java.lang.Double> r5) throws java.io.IOException {
            r4 = this;
            boolean r0 = r5 instanceof com.google.crypto.tink.shaded.protobuf.C4862m
            r1 = 2
            r2 = 1
            com.google.crypto.tink.shaded.protobuf.i r3 = r4.f55480a
            if (r0 == 0) goto L4b
            r0 = r5
            com.google.crypto.tink.shaded.protobuf.m r0 = (com.google.crypto.tink.shaded.protobuf.C4862m) r0
            int r5 = r4.f55481b
            r5 = r5 & 7
            if (r5 == r2) goto L32
            if (r5 != r1) goto L2d
            int r4 = r3.x()
            T(r4)
            int r5 = r3.d()
            int r5 = r5 + r4
        L1f:
            double r1 = r3.j()
            r0.e(r1)
            int r4 = r3.d()
            if (r4 < r5) goto L1f
            goto L87
        L2d:
            com.google.crypto.tink.shaded.protobuf.z$a r4 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
            throw r4
        L32:
            double r1 = r3.j()
            r0.e(r1)
            boolean r5 = r3.e()
            if (r5 == 0) goto L40
            goto L87
        L40:
            int r5 = r3.w()
            int r1 = r4.f55481b
            if (r5 == r1) goto L32
            r4.f55483d = r5
            return
        L4b:
            int r0 = r4.f55481b
            r0 = r0 & 7
            if (r0 == r2) goto L76
            if (r0 != r1) goto L71
            int r4 = r3.x()
            T(r4)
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
            com.google.crypto.tink.shaded.protobuf.z$a r4 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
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
            int r1 = r4.f55481b
            if (r0 == r1) goto L76
            r4.f55483d = r0
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final long H() throws java.io.IOException {
            r2 = this;
            r0 = 0
            r2.R(r0)
            com.google.crypto.tink.shaded.protobuf.i r2 = r2.f55480a
            long r0 = r2.p()
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final java.lang.String I() throws java.io.IOException {
            r1 = this;
            r0 = 2
            r1.R(r0)
            com.google.crypto.tink.shaded.protobuf.i r1 = r1.f55480a
            java.lang.String r1 = r1.v()
            return r1
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final <T> T J(com.google.crypto.tink.shaded.protobuf.f0<T> r2, com.google.crypto.tink.shaded.protobuf.C4864o r3) throws java.io.IOException {
            r1 = this;
            r0 = 3
            r1.R(r0)
            java.lang.Object r1 = r1.N(r2, r3)
            return r1
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final <T> void K(java.util.List<T> r4, com.google.crypto.tink.shaded.protobuf.f0<T> r5, com.google.crypto.tink.shaded.protobuf.C4864o r6) throws java.io.IOException {
            r3 = this;
            int r0 = r3.f55481b
            r1 = r0 & 7
            r2 = 2
            if (r1 != r2) goto L24
        L7:
            java.lang.Object r1 = r3.O(r5, r6)
            r4.add(r1)
            com.google.crypto.tink.shaded.protobuf.i r1 = r3.f55480a
            boolean r2 = r1.e()
            if (r2 != 0) goto L23
            int r2 = r3.f55483d
            if (r2 == 0) goto L1b
            goto L23
        L1b:
            int r1 = r1.w()
            if (r1 == r0) goto L7
            r3.f55483d = r1
        L23:
            return
        L24:
            com.google.crypto.tink.shaded.protobuf.z$a r3 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
            throw r3
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final <T> T L(com.google.crypto.tink.shaded.protobuf.f0<T> r2, com.google.crypto.tink.shaded.protobuf.C4864o r3) throws java.io.IOException {
            r1 = this;
            r0 = 2
            r1.R(r0)
            java.lang.Object r1 = r1.O(r2, r3)
            return r1
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final <T> void M(java.util.List<T> r4, com.google.crypto.tink.shaded.protobuf.f0<T> r5, com.google.crypto.tink.shaded.protobuf.C4864o r6) throws java.io.IOException {
            r3 = this;
            int r0 = r3.f55481b
            r1 = r0 & 7
            r2 = 3
            if (r1 != r2) goto L24
        L7:
            java.lang.Object r1 = r3.N(r5, r6)
            r4.add(r1)
            com.google.crypto.tink.shaded.protobuf.i r1 = r3.f55480a
            boolean r2 = r1.e()
            if (r2 != 0) goto L23
            int r2 = r3.f55483d
            if (r2 == 0) goto L1b
            goto L23
        L1b:
            int r1 = r1.w()
            if (r1 == r0) goto L7
            r3.f55483d = r1
        L23:
            return
        L24:
            com.google.crypto.tink.shaded.protobuf.z$a r3 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
            throw r3
    }

    public final <T> T N(com.google.crypto.tink.shaded.protobuf.f0<T> r3, com.google.crypto.tink.shaded.protobuf.C4864o r4) throws java.io.IOException {
            r2 = this;
            int r0 = r2.f55482c
            int r1 = r2.f55481b
            int r1 = r1 >>> 3
            int r1 = r1 << 3
            r1 = r1 | 4
            r2.f55482c = r1
            java.lang.Object r1 = r3.d()     // Catch: java.lang.Throwable -> L24
            r3.e(r1, r2, r4)     // Catch: java.lang.Throwable -> L24
            r3.b(r1)     // Catch: java.lang.Throwable -> L24
            int r3 = r2.f55481b     // Catch: java.lang.Throwable -> L24
            int r4 = r2.f55482c     // Catch: java.lang.Throwable -> L24
            if (r3 != r4) goto L1f
            r2.f55482c = r0
            return r1
        L1f:
            com.google.crypto.tink.shaded.protobuf.z r3 = com.google.crypto.tink.shaded.protobuf.C4874z.e()     // Catch: java.lang.Throwable -> L24
            throw r3     // Catch: java.lang.Throwable -> L24
        L24:
            r3 = move-exception
            r2.f55482c = r0
            throw r3
    }

    public final <T> T O(com.google.crypto.tink.shaded.protobuf.f0<T> r5, com.google.crypto.tink.shaded.protobuf.C4864o r6) throws java.io.IOException {
            r4 = this;
            com.google.crypto.tink.shaded.protobuf.i r0 = r4.f55480a
            int r1 = r0.x()
            int r2 = r0.f55448a
            int r3 = r0.f55449b
            if (r2 >= r3) goto L2e
            int r1 = r0.g(r1)
            java.lang.Object r2 = r5.d()
            int r3 = r0.f55448a
            int r3 = r3 + 1
            r0.f55448a = r3
            r5.e(r2, r4, r6)
            r5.b(r2)
            r4 = 0
            r0.a(r4)
            int r4 = r0.f55448a
            int r4 = r4 + (-1)
            r0.f55448a = r4
            r0.f(r1)
            return r2
        L2e:
            com.google.crypto.tink.shaded.protobuf.z r4 = new com.google.crypto.tink.shaded.protobuf.z
            java.lang.String r5 = "Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit."
            r4.<init>(r5)
            throw r4
    }

    public final void P(java.util.List<java.lang.String> r4, boolean r5) throws java.io.IOException {
            r3 = this;
            int r0 = r3.f55481b
            r0 = r0 & 7
            r1 = 2
            if (r0 != r1) goto L4b
            boolean r0 = r4 instanceof com.google.crypto.tink.shaded.protobuf.E
            com.google.crypto.tink.shaded.protobuf.i r1 = r3.f55480a
            if (r0 == 0) goto L2b
            if (r5 != 0) goto L2b
            r0 = r4
            com.google.crypto.tink.shaded.protobuf.E r0 = (com.google.crypto.tink.shaded.protobuf.E) r0
        L12:
            com.google.crypto.tink.shaded.protobuf.h r4 = r3.o()
            r0.D0(r4)
            boolean r4 = r1.e()
            if (r4 == 0) goto L20
            goto L3f
        L20:
            int r4 = r1.w()
            int r5 = r3.f55481b
            if (r4 == r5) goto L12
            r3.f55483d = r4
            return
        L2b:
            if (r5 == 0) goto L32
            java.lang.String r0 = r3.I()
            goto L36
        L32:
            java.lang.String r0 = r3.z()
        L36:
            r4.add(r0)
            boolean r0 = r1.e()
            if (r0 == 0) goto L40
        L3f:
            return
        L40:
            int r0 = r1.w()
            int r2 = r3.f55481b
            if (r0 == r2) goto L2b
            r3.f55483d = r0
            return
        L4b:
            com.google.crypto.tink.shaded.protobuf.z$a r3 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
            throw r3
    }

    public final void Q(int r1) throws java.io.IOException {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.i r0 = r0.f55480a
            int r0 = r0.d()
            if (r0 != r1) goto L9
            return
        L9:
            com.google.crypto.tink.shaded.protobuf.z r0 = com.google.crypto.tink.shaded.protobuf.C4874z.f()
            throw r0
    }

    public final void R(int r1) throws java.io.IOException {
            r0 = this;
            int r0 = r0.f55481b
            r0 = r0 & 7
            if (r0 != r1) goto L7
            return
        L7:
            com.google.crypto.tink.shaded.protobuf.z$a r0 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
            throw r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final long a() throws java.io.IOException {
            r2 = this;
            r0 = 1
            r2.R(r0)
            com.google.crypto.tink.shaded.protobuf.i r2 = r2.f55480a
            long r0 = r2.m()
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void b(java.util.List<java.lang.Integer> r6) throws java.io.IOException {
            r5 = this;
            boolean r0 = r6 instanceof com.google.crypto.tink.shaded.protobuf.C4872x
            r1 = 5
            r2 = 2
            com.google.crypto.tink.shaded.protobuf.i r3 = r5.f55480a
            if (r0 == 0) goto L4d
            r0 = r6
            com.google.crypto.tink.shaded.protobuf.x r0 = (com.google.crypto.tink.shaded.protobuf.C4872x) r0
            int r6 = r5.f55481b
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
            int r1 = r5.f55481b
            if (r6 == r1) goto L13
            r5.f55483d = r6
            return
        L2d:
            com.google.crypto.tink.shaded.protobuf.z$a r5 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
            throw r5
        L32:
            int r5 = r3.x()
            S(r5)
            int r6 = r3.d()
            int r4 = r6 + r5
        L3f:
            int r5 = r3.q()
            r0.e(r5)
            int r5 = r3.d()
            if (r5 < r4) goto L3f
            goto L94
        L4d:
            int r0 = r5.f55481b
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
            int r1 = r5.f55481b
            if (r0 == r1) goto L55
            r5.f55483d = r0
            return
        L72:
            com.google.crypto.tink.shaded.protobuf.z$a r5 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
            throw r5
        L77:
            int r5 = r3.x()
            S(r5)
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

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void c(java.util.List<java.lang.Long> r6) throws java.io.IOException {
            r5 = this;
            boolean r0 = r6 instanceof com.google.crypto.tink.shaded.protobuf.G
            r1 = 2
            com.google.crypto.tink.shaded.protobuf.i r2 = r5.f55480a
            if (r0 == 0) goto L4a
            r0 = r6
            com.google.crypto.tink.shaded.protobuf.G r0 = (com.google.crypto.tink.shaded.protobuf.G) r0
            int r6 = r5.f55481b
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
            r5.Q(r1)
            return
        L2c:
            com.google.crypto.tink.shaded.protobuf.z$a r5 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
            throw r5
        L31:
            long r3 = r2.t()
            r0.e(r3)
            boolean r6 = r2.e()
            if (r6 == 0) goto L3f
            goto L86
        L3f:
            int r6 = r2.w()
            int r1 = r5.f55481b
            if (r6 == r1) goto L31
            r5.f55483d = r6
            return
        L4a:
            int r0 = r5.f55481b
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
            r5.Q(r1)
            return
        L70:
            com.google.crypto.tink.shaded.protobuf.z$a r5 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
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
            int r1 = r5.f55481b
            if (r0 == r1) goto L75
            r5.f55483d = r0
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final boolean d() throws java.io.IOException {
            r1 = this;
            r0 = 0
            r1.R(r0)
            com.google.crypto.tink.shaded.protobuf.i r1 = r1.f55480a
            boolean r1 = r1.h()
            return r1
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final long e() throws java.io.IOException {
            r2 = this;
            r0 = 1
            r2.R(r0)
            com.google.crypto.tink.shaded.protobuf.i r2 = r2.f55480a
            long r0 = r2.r()
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void f(java.util.List<java.lang.Long> r6) throws java.io.IOException {
            r5 = this;
            boolean r0 = r6 instanceof com.google.crypto.tink.shaded.protobuf.G
            r1 = 2
            com.google.crypto.tink.shaded.protobuf.i r2 = r5.f55480a
            if (r0 == 0) goto L4a
            r0 = r6
            com.google.crypto.tink.shaded.protobuf.G r0 = (com.google.crypto.tink.shaded.protobuf.G) r0
            int r6 = r5.f55481b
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
            r5.Q(r1)
            return
        L2c:
            com.google.crypto.tink.shaded.protobuf.z$a r5 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
            throw r5
        L31:
            long r3 = r2.y()
            r0.e(r3)
            boolean r6 = r2.e()
            if (r6 == 0) goto L3f
            goto L86
        L3f:
            int r6 = r2.w()
            int r1 = r5.f55481b
            if (r6 == r1) goto L31
            r5.f55483d = r6
            return
        L4a:
            int r0 = r5.f55481b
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
            r5.Q(r1)
            return
        L70:
            com.google.crypto.tink.shaded.protobuf.z$a r5 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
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
            int r1 = r5.f55481b
            if (r0 == r1) goto L75
            r5.f55483d = r0
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final int g() throws java.io.IOException {
            r1 = this;
            r0 = 0
            r1.R(r0)
            com.google.crypto.tink.shaded.protobuf.i r1 = r1.f55480a
            int r1 = r1.x()
            return r1
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final int getTag() {
            r0 = this;
            int r0 = r0.f55481b
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void h() throws java.io.IOException {
            r1 = this;
            r0 = 2
            r1.R(r0)
            com.google.crypto.tink.shaded.protobuf.i r1 = r1.f55480a
            int r0 = r1.x()
            r1.g(r0)
            r1 = 0
            throw r1
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void i(java.util.List<java.lang.Long> r6) throws java.io.IOException {
            r5 = this;
            boolean r0 = r6 instanceof com.google.crypto.tink.shaded.protobuf.G
            r1 = 2
            com.google.crypto.tink.shaded.protobuf.i r2 = r5.f55480a
            if (r0 == 0) goto L4a
            r0 = r6
            com.google.crypto.tink.shaded.protobuf.G r0 = (com.google.crypto.tink.shaded.protobuf.G) r0
            int r6 = r5.f55481b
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
            r5.Q(r1)
            return
        L2c:
            com.google.crypto.tink.shaded.protobuf.z$a r5 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
            throw r5
        L31:
            long r3 = r2.p()
            r0.e(r3)
            boolean r6 = r2.e()
            if (r6 == 0) goto L3f
            goto L86
        L3f:
            int r6 = r2.w()
            int r1 = r5.f55481b
            if (r6 == r1) goto L31
            r5.f55483d = r6
            return
        L4a:
            int r0 = r5.f55481b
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
            r5.Q(r1)
            return
        L70:
            com.google.crypto.tink.shaded.protobuf.z$a r5 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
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
            int r1 = r5.f55481b
            if (r0 == r1) goto L75
            r5.f55483d = r0
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void j(java.util.List<java.lang.Integer> r4) throws java.io.IOException {
            r3 = this;
            boolean r0 = r4 instanceof com.google.crypto.tink.shaded.protobuf.C4872x
            r1 = 2
            com.google.crypto.tink.shaded.protobuf.i r2 = r3.f55480a
            if (r0 == 0) goto L4a
            r0 = r4
            com.google.crypto.tink.shaded.protobuf.x r0 = (com.google.crypto.tink.shaded.protobuf.C4872x) r0
            int r4 = r3.f55481b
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
            r3.Q(r1)
            return
        L2c:
            com.google.crypto.tink.shaded.protobuf.z$a r3 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
            throw r3
        L31:
            int r4 = r2.k()
            r0.e(r4)
            boolean r4 = r2.e()
            if (r4 == 0) goto L3f
            goto L86
        L3f:
            int r4 = r2.w()
            int r1 = r3.f55481b
            if (r4 == r1) goto L31
            r3.f55483d = r4
            return
        L4a:
            int r0 = r3.f55481b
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
            r3.Q(r1)
            return
        L70:
            com.google.crypto.tink.shaded.protobuf.z$a r3 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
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
            int r1 = r3.f55481b
            if (r0 == r1) goto L75
            r3.f55483d = r0
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final int k() throws java.io.IOException {
            r1 = this;
            r0 = 0
            r1.R(r0)
            com.google.crypto.tink.shaded.protobuf.i r1 = r1.f55480a
            int r1 = r1.k()
            return r1
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final int l() throws java.io.IOException {
            r1 = this;
            r0 = 0
            r1.R(r0)
            com.google.crypto.tink.shaded.protobuf.i r1 = r1.f55480a
            int r1 = r1.s()
            return r1
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void m(java.util.List<java.lang.Boolean> r4) throws java.io.IOException {
            r3 = this;
            boolean r0 = r4 instanceof com.google.crypto.tink.shaded.protobuf.C4855f
            r1 = 2
            com.google.crypto.tink.shaded.protobuf.i r2 = r3.f55480a
            if (r0 == 0) goto L4a
            r0 = r4
            com.google.crypto.tink.shaded.protobuf.f r0 = (com.google.crypto.tink.shaded.protobuf.C4855f) r0
            int r4 = r3.f55481b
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
            r3.Q(r1)
            return
        L2c:
            com.google.crypto.tink.shaded.protobuf.z$a r3 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
            throw r3
        L31:
            boolean r4 = r2.h()
            r0.e(r4)
            boolean r4 = r2.e()
            if (r4 == 0) goto L3f
            goto L86
        L3f:
            int r4 = r2.w()
            int r1 = r3.f55481b
            if (r4 == r1) goto L31
            r3.f55483d = r4
            return
        L4a:
            int r0 = r3.f55481b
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
            r3.Q(r1)
            return
        L70:
            com.google.crypto.tink.shaded.protobuf.z$a r3 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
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
            int r1 = r3.f55481b
            if (r0 == r1) goto L75
            r3.f55483d = r0
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void n(java.util.List<java.lang.String> r2) throws java.io.IOException {
            r1 = this;
            r0 = 1
            r1.P(r2, r0)
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final com.google.crypto.tink.shaded.protobuf.AbstractC4857h o() throws java.io.IOException {
            r1 = this;
            r0 = 2
            r1.R(r0)
            com.google.crypto.tink.shaded.protobuf.i r1 = r1.f55480a
            com.google.crypto.tink.shaded.protobuf.h$f r1 = r1.i()
            return r1
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final int p() throws java.io.IOException {
            r1 = this;
            r0 = 0
            r1.R(r0)
            com.google.crypto.tink.shaded.protobuf.i r1 = r1.f55480a
            int r1 = r1.o()
            return r1
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void q(java.util.List<java.lang.Long> r5) throws java.io.IOException {
            r4 = this;
            boolean r0 = r5 instanceof com.google.crypto.tink.shaded.protobuf.G
            r1 = 2
            r2 = 1
            com.google.crypto.tink.shaded.protobuf.i r3 = r4.f55480a
            if (r0 == 0) goto L4b
            r0 = r5
            com.google.crypto.tink.shaded.protobuf.G r0 = (com.google.crypto.tink.shaded.protobuf.G) r0
            int r5 = r4.f55481b
            r5 = r5 & 7
            if (r5 == r2) goto L32
            if (r5 != r1) goto L2d
            int r4 = r3.x()
            T(r4)
            int r5 = r3.d()
            int r5 = r5 + r4
        L1f:
            long r1 = r3.m()
            r0.e(r1)
            int r4 = r3.d()
            if (r4 < r5) goto L1f
            goto L87
        L2d:
            com.google.crypto.tink.shaded.protobuf.z$a r4 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
            throw r4
        L32:
            long r1 = r3.m()
            r0.e(r1)
            boolean r5 = r3.e()
            if (r5 == 0) goto L40
            goto L87
        L40:
            int r5 = r3.w()
            int r1 = r4.f55481b
            if (r5 == r1) goto L32
            r4.f55483d = r5
            return
        L4b:
            int r0 = r4.f55481b
            r0 = r0 & 7
            if (r0 == r2) goto L76
            if (r0 != r1) goto L71
            int r4 = r3.x()
            T(r4)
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
            com.google.crypto.tink.shaded.protobuf.z$a r4 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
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
            int r1 = r4.f55481b
            if (r0 == r1) goto L76
            r4.f55483d = r0
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void r(java.util.List<java.lang.Integer> r4) throws java.io.IOException {
            r3 = this;
            boolean r0 = r4 instanceof com.google.crypto.tink.shaded.protobuf.C4872x
            r1 = 2
            com.google.crypto.tink.shaded.protobuf.i r2 = r3.f55480a
            if (r0 == 0) goto L4a
            r0 = r4
            com.google.crypto.tink.shaded.protobuf.x r0 = (com.google.crypto.tink.shaded.protobuf.C4872x) r0
            int r4 = r3.f55481b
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
            r3.Q(r1)
            return
        L2c:
            com.google.crypto.tink.shaded.protobuf.z$a r3 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
            throw r3
        L31:
            int r4 = r2.s()
            r0.e(r4)
            boolean r4 = r2.e()
            if (r4 == 0) goto L3f
            goto L86
        L3f:
            int r4 = r2.w()
            int r1 = r3.f55481b
            if (r4 == r1) goto L31
            r3.f55483d = r4
            return
        L4a:
            int r0 = r3.f55481b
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
            r3.Q(r1)
            return
        L70:
            com.google.crypto.tink.shaded.protobuf.z$a r3 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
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
            int r1 = r3.f55481b
            if (r0 == r1) goto L75
            r3.f55483d = r0
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final double readDouble() throws java.io.IOException {
            r2 = this;
            r0 = 1
            r2.R(r0)
            com.google.crypto.tink.shaded.protobuf.i r2 = r2.f55480a
            double r0 = r2.j()
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final float readFloat() throws java.io.IOException {
            r1 = this;
            r0 = 5
            r1.R(r0)
            com.google.crypto.tink.shaded.protobuf.i r1 = r1.f55480a
            float r1 = r1.n()
            return r1
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final long s() throws java.io.IOException {
            r2 = this;
            r0 = 0
            r2.R(r0)
            com.google.crypto.tink.shaded.protobuf.i r2 = r2.f55480a
            long r0 = r2.y()
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void t(java.util.List<java.lang.Integer> r4) throws java.io.IOException {
            r3 = this;
            boolean r0 = r4 instanceof com.google.crypto.tink.shaded.protobuf.C4872x
            r1 = 2
            com.google.crypto.tink.shaded.protobuf.i r2 = r3.f55480a
            if (r0 == 0) goto L4a
            r0 = r4
            com.google.crypto.tink.shaded.protobuf.x r0 = (com.google.crypto.tink.shaded.protobuf.C4872x) r0
            int r4 = r3.f55481b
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
            r3.Q(r1)
            return
        L2c:
            com.google.crypto.tink.shaded.protobuf.z$a r3 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
            throw r3
        L31:
            int r4 = r2.x()
            r0.e(r4)
            boolean r4 = r2.e()
            if (r4 == 0) goto L3f
            goto L86
        L3f:
            int r4 = r2.w()
            int r1 = r3.f55481b
            if (r4 == r1) goto L31
            r3.f55483d = r4
            return
        L4a:
            int r0 = r3.f55481b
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
            r3.Q(r1)
            return
        L70:
            com.google.crypto.tink.shaded.protobuf.z$a r3 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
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
            int r1 = r3.f55481b
            if (r0 == r1) goto L75
            r3.f55483d = r0
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final int u() throws java.io.IOException {
            r1 = this;
            r0 = 5
            r1.R(r0)
            com.google.crypto.tink.shaded.protobuf.i r1 = r1.f55480a
            int r1 = r1.l()
            return r1
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void v(java.util.List<java.lang.Long> r5) throws java.io.IOException {
            r4 = this;
            boolean r0 = r5 instanceof com.google.crypto.tink.shaded.protobuf.G
            r1 = 2
            r2 = 1
            com.google.crypto.tink.shaded.protobuf.i r3 = r4.f55480a
            if (r0 == 0) goto L4b
            r0 = r5
            com.google.crypto.tink.shaded.protobuf.G r0 = (com.google.crypto.tink.shaded.protobuf.G) r0
            int r5 = r4.f55481b
            r5 = r5 & 7
            if (r5 == r2) goto L32
            if (r5 != r1) goto L2d
            int r4 = r3.x()
            T(r4)
            int r5 = r3.d()
            int r5 = r5 + r4
        L1f:
            long r1 = r3.r()
            r0.e(r1)
            int r4 = r3.d()
            if (r4 < r5) goto L1f
            goto L87
        L2d:
            com.google.crypto.tink.shaded.protobuf.z$a r4 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
            throw r4
        L32:
            long r1 = r3.r()
            r0.e(r1)
            boolean r5 = r3.e()
            if (r5 == 0) goto L40
            goto L87
        L40:
            int r5 = r3.w()
            int r1 = r4.f55481b
            if (r5 == r1) goto L32
            r4.f55483d = r5
            return
        L4b:
            int r0 = r4.f55481b
            r0 = r0 & 7
            if (r0 == r2) goto L76
            if (r0 != r1) goto L71
            int r4 = r3.x()
            T(r4)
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
            com.google.crypto.tink.shaded.protobuf.z$a r4 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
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
            int r1 = r4.f55481b
            if (r0 == r1) goto L76
            r4.f55483d = r0
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void w(java.util.List<java.lang.Integer> r4) throws java.io.IOException {
            r3 = this;
            boolean r0 = r4 instanceof com.google.crypto.tink.shaded.protobuf.C4872x
            r1 = 2
            com.google.crypto.tink.shaded.protobuf.i r2 = r3.f55480a
            if (r0 == 0) goto L4a
            r0 = r4
            com.google.crypto.tink.shaded.protobuf.x r0 = (com.google.crypto.tink.shaded.protobuf.C4872x) r0
            int r4 = r3.f55481b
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
            r3.Q(r1)
            return
        L2c:
            com.google.crypto.tink.shaded.protobuf.z$a r3 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
            throw r3
        L31:
            int r4 = r2.o()
            r0.e(r4)
            boolean r4 = r2.e()
            if (r4 == 0) goto L3f
            goto L86
        L3f:
            int r4 = r2.w()
            int r1 = r3.f55481b
            if (r4 == r1) goto L31
            r3.f55483d = r4
            return
        L4a:
            int r0 = r3.f55481b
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
            r3.Q(r1)
            return
        L70:
            com.google.crypto.tink.shaded.protobuf.z$a r3 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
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
            int r1 = r3.f55481b
            if (r0 == r1) goto L75
            r3.f55483d = r0
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void x(java.util.List<java.lang.Integer> r6) throws java.io.IOException {
            r5 = this;
            boolean r0 = r6 instanceof com.google.crypto.tink.shaded.protobuf.C4872x
            r1 = 5
            r2 = 2
            com.google.crypto.tink.shaded.protobuf.i r3 = r5.f55480a
            if (r0 == 0) goto L4d
            r0 = r6
            com.google.crypto.tink.shaded.protobuf.x r0 = (com.google.crypto.tink.shaded.protobuf.C4872x) r0
            int r6 = r5.f55481b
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
            int r1 = r5.f55481b
            if (r6 == r1) goto L13
            r5.f55483d = r6
            return
        L2d:
            com.google.crypto.tink.shaded.protobuf.z$a r5 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
            throw r5
        L32:
            int r5 = r3.x()
            S(r5)
            int r6 = r3.d()
            int r4 = r6 + r5
        L3f:
            int r5 = r3.l()
            r0.e(r5)
            int r5 = r3.d()
            if (r5 < r4) goto L3f
            goto L94
        L4d:
            int r0 = r5.f55481b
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
            int r1 = r5.f55481b
            if (r0 == r1) goto L55
            r5.f55483d = r0
            return
        L72:
            com.google.crypto.tink.shaded.protobuf.z$a r5 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
            throw r5
        L77:
            int r5 = r3.x()
            S(r5)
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

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final long y() throws java.io.IOException {
            r2 = this;
            r0 = 0
            r2.R(r0)
            com.google.crypto.tink.shaded.protobuf.i r2 = r2.f55480a
            long r0 = r2.t()
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final java.lang.String z() throws java.io.IOException {
            r1 = this;
            r0 = 2
            r1.R(r0)
            com.google.crypto.tink.shaded.protobuf.i r1 = r1.f55480a
            java.lang.String r1 = r1.u()
            return r1
    }
}
