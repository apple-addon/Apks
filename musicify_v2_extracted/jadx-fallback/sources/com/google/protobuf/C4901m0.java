package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4901m0<T> implements com.google.protobuf.A0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.protobuf.InterfaceC4889g0 f55928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.protobuf.L0<?, ?> f55929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f55930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.protobuf.AbstractC4920y<?> f55931d;

    public C4901m0(com.google.protobuf.L0<?, ?> r1, com.google.protobuf.AbstractC4920y<?> r2, com.google.protobuf.InterfaceC4889g0 r3) {
            r0 = this;
            r0.<init>()
            r0.f55929b = r1
            boolean r1 = r2.e(r3)
            r0.f55930c = r1
            r0.f55931d = r2
            r0.f55928a = r3
            return
    }

    @Override // com.google.protobuf.A0
    public final void a(T r4, T r5) {
            r3 = this;
            java.lang.Class<?> r0 = com.google.protobuf.B0.f55615a
            com.google.protobuf.L0<?, ?> r0 = r3.f55929b
            java.lang.Object r1 = r0.g(r4)
            java.lang.Object r2 = r0.g(r5)
            java.lang.Object r1 = r0.k(r1, r2)
            r0.o(r4, r1)
            boolean r0 = r3.f55930c
            if (r0 == 0) goto L1c
            com.google.protobuf.y<?> r3 = r3.f55931d
            com.google.protobuf.B0.z(r3, r4, r5)
        L1c:
            return
    }

    @Override // com.google.protobuf.A0
    public final void b(T r2) {
            r1 = this;
            com.google.protobuf.L0<?, ?> r0 = r1.f55929b
            r0.j(r2)
            com.google.protobuf.y<?> r1 = r1.f55931d
            r1.f(r2)
            return
    }

    @Override // com.google.protobuf.A0
    public final boolean c(T r1) {
            r0 = this;
            com.google.protobuf.y<?> r0 = r0.f55931d
            com.google.protobuf.D r0 = r0.c(r1)
            boolean r0 = r0.m()
            return r0
    }

    @Override // com.google.protobuf.A0
    public final T d() {
            r1 = this;
            com.google.protobuf.g0 r1 = r1.f55928a
            boolean r0 = r1 instanceof com.google.protobuf.H
            if (r0 == 0) goto Lf
            com.google.protobuf.H r1 = (com.google.protobuf.H) r1
            java.lang.Object r1 = r1.a()
            com.google.protobuf.H r1 = (com.google.protobuf.H) r1
            return r1
        Lf:
            com.google.protobuf.g0$a r1 = r1.newBuilderForType()
            com.google.protobuf.g0 r1 = r1.buildPartial()
            return r1
    }

    @Override // com.google.protobuf.A0
    public final void e(T r6, com.google.protobuf.U0 r7) throws java.io.IOException {
            r5 = this;
            com.google.protobuf.y<?> r0 = r5.f55931d
            com.google.protobuf.D r0 = r0.c(r6)
            java.util.Iterator r0 = r0.p()
        La:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L64
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            com.google.protobuf.D$c r2 = (com.google.protobuf.D.c) r2
            com.google.protobuf.T0$c r3 = r2.h()
            com.google.protobuf.T0$c r4 = com.google.protobuf.T0.c.MESSAGE
            if (r3 != r4) goto L5c
            boolean r3 = r2.i()
            if (r3 != 0) goto L5c
            boolean r3 = r2.k()
            if (r3 != 0) goto L5c
            boolean r3 = r1 instanceof com.google.protobuf.N.a
            if (r3 == 0) goto L4d
            int r2 = r2.getNumber()
            com.google.protobuf.N$a r1 = (com.google.protobuf.N.a) r1
            java.util.Map$Entry<K, com.google.protobuf.N> r1 = r1.f55789a
            java.lang.Object r1 = r1.getValue()
            com.google.protobuf.N r1 = (com.google.protobuf.N) r1
            com.google.protobuf.h r1 = r1.b()
            r3 = r7
            com.google.protobuf.l r3 = (com.google.protobuf.C4898l) r3
            r3.o(r2, r1)
            goto La
        L4d:
            int r2 = r2.getNumber()
            java.lang.Object r1 = r1.getValue()
            r3 = r7
            com.google.protobuf.l r3 = (com.google.protobuf.C4898l) r3
            r3.o(r2, r1)
            goto La
        L5c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Found invalid MessageSet item."
            r5.<init>(r6)
            throw r5
        L64:
            com.google.protobuf.L0<?, ?> r5 = r5.f55929b
            java.lang.Object r6 = r5.g(r6)
            r5.r(r6, r7)
            return
    }

    @Override // com.google.protobuf.A0
    public final int f(com.google.protobuf.AbstractC4878b r3) {
            r2 = this;
            com.google.protobuf.L0<?, ?> r0 = r2.f55929b
            java.lang.Object r1 = r0.g(r3)
            int r0 = r0.i(r1)
            boolean r1 = r2.f55930c
            if (r1 == 0) goto L1a
            com.google.protobuf.y<?> r2 = r2.f55931d
            com.google.protobuf.D r2 = r2.c(r3)
            int r2 = r2.i()
            int r2 = r2 + r0
            return r2
        L1a:
            return r0
    }

    @Override // com.google.protobuf.A0
    public final void g(T r8, com.google.protobuf.y0 r9, com.google.protobuf.C4919x r10) throws java.io.IOException {
            r7 = this;
            com.google.protobuf.L0<?, ?> r5 = r7.f55929b
            java.lang.Object r6 = r5.f(r8)
            com.google.protobuf.y<?> r3 = r7.f55931d
            com.google.protobuf.D r4 = r3.d(r8)
        Lc:
            int r0 = r9.A()     // Catch: java.lang.Throwable -> L2a
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 != r1) goto L19
            r5.n(r8, r6)
            return
        L19:
            r0 = r7
            r1 = r9
            r2 = r10
            boolean r7 = r0.j(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L2a
            if (r7 == 0) goto L26
            r7 = r0
            r9 = r1
            r10 = r2
            goto Lc
        L26:
            r5.n(r8, r6)
            return
        L2a:
            r0 = move-exception
            r7 = r0
            r5.n(r8, r6)
            throw r7
    }

    @Override // com.google.protobuf.A0
    public final int h(com.google.protobuf.H r3) {
            r2 = this;
            com.google.protobuf.L0<?, ?> r0 = r2.f55929b
            java.lang.Object r0 = r0.g(r3)
            int r0 = r0.hashCode()
            boolean r1 = r2.f55930c
            if (r1 == 0) goto L1e
            com.google.protobuf.y<?> r2 = r2.f55931d
            com.google.protobuf.D r2 = r2.c(r3)
            int r0 = r0 * 53
            com.google.protobuf.E0<T extends com.google.protobuf.D$c<T>, java.lang.Object> r2 = r2.f55637a
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            return r2
        L1e:
            return r0
    }

    @Override // com.google.protobuf.A0
    public final boolean i(com.google.protobuf.H r3, com.google.protobuf.H r4) {
            r2 = this;
            com.google.protobuf.L0<?, ?> r0 = r2.f55929b
            java.lang.Object r1 = r0.g(r3)
            java.lang.Object r0 = r0.g(r4)
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L12
            r2 = 0
            return r2
        L12:
            boolean r0 = r2.f55930c
            if (r0 == 0) goto L25
            com.google.protobuf.y<?> r2 = r2.f55931d
            com.google.protobuf.D r3 = r2.c(r3)
            com.google.protobuf.D r2 = r2.c(r4)
            boolean r2 = r3.equals(r2)
            return r2
        L25:
            r2 = 1
            return r2
    }

    public final <UT, UB, ET extends com.google.protobuf.D.c<ET>> boolean j(com.google.protobuf.y0 r7, com.google.protobuf.C4919x r8, com.google.protobuf.AbstractC4920y<ET> r9, com.google.protobuf.D<ET> r10, com.google.protobuf.L0<UT, UB> r11, UB r12) throws java.io.IOException {
            r6 = this;
            int r0 = r7.getTag()
            r1 = 0
            r2 = 11
            com.google.protobuf.g0 r6 = r6.f55928a
            if (r0 == r2) goto L26
            r2 = r0 & 7
            r3 = 2
            if (r2 != r3) goto L21
            int r0 = r0 >>> 3
            java.lang.Object r6 = r9.b(r8, r6, r0)
            if (r6 != 0) goto L1d
            boolean r6 = r11.l(r12, r7)
            return r6
        L1d:
            r9.h(r7, r6, r8, r10)
            throw r1
        L21:
            boolean r6 = r7.D()
            return r6
        L26:
            r0 = 0
            r2 = r1
            r3 = r2
        L29:
            int r4 = r7.A()
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 != r5) goto L33
            goto L59
        L33:
            int r4 = r7.getTag()
            r5 = 16
            if (r4 != r5) goto L44
            int r0 = r7.g()
            java.lang.Object r2 = r9.b(r8, r6, r0)
            goto L29
        L44:
            r5 = 26
            if (r4 != r5) goto L53
            if (r2 != 0) goto L4f
            com.google.protobuf.h r3 = r7.o()
            goto L29
        L4f:
            r9.h(r7, r2, r8, r10)
            throw r1
        L53:
            boolean r4 = r7.D()
            if (r4 != 0) goto L29
        L59:
            int r6 = r7.getTag()
            r7 = 12
            if (r6 != r7) goto L6f
            r6 = 1
            if (r3 == 0) goto L6e
            if (r2 != 0) goto L6a
            r11.d(r12, r0, r3)
            return r6
        L6a:
            r9.i(r2)
            throw r1
        L6e:
            return r6
        L6f:
            com.google.protobuf.L r6 = com.google.protobuf.L.a()
            throw r6
    }
}
