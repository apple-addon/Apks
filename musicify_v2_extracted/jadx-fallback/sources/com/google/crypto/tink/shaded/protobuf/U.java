package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U<T> implements com.google.crypto.tink.shaded.protobuf.f0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.crypto.tink.shaded.protobuf.P f55410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.crypto.tink.shaded.protobuf.l0<?, ?> f55411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f55412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.crypto.tink.shaded.protobuf.AbstractC4865p<?> f55413d;

    public U(com.google.crypto.tink.shaded.protobuf.l0<?, ?> r1, com.google.crypto.tink.shaded.protobuf.AbstractC4865p<?> r2, com.google.crypto.tink.shaded.protobuf.P r3) {
            r0 = this;
            r0.<init>()
            r0.f55411b = r1
            boolean r1 = r2.e(r3)
            r0.f55412c = r1
            r0.f55413d = r2
            r0.f55410a = r3
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final void a(T r18, byte[] r19, int r20, int r21, com.google.crypto.tink.shaded.protobuf.C4854e.a r22) throws java.io.IOException {
            r17 = this;
            r0 = r17
            r2 = r19
            r4 = r21
            r6 = r22
            r7 = 3
            r1 = r18
            com.google.crypto.tink.shaded.protobuf.w r1 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w) r1
            com.google.crypto.tink.shaded.protobuf.m0 r3 = r1.unknownFields
            com.google.crypto.tink.shaded.protobuf.m0 r5 = com.google.crypto.tink.shaded.protobuf.m0.f55493f
            if (r3 != r5) goto L1a
            com.google.crypto.tink.shaded.protobuf.m0 r3 = new com.google.crypto.tink.shaded.protobuf.m0
            r3.<init>()
            r1.unknownFields = r3
        L1a:
            r5 = r3
            r1 = r18
            com.google.crypto.tink.shaded.protobuf.w$c r1 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w.c) r1
            com.google.crypto.tink.shaded.protobuf.s<com.google.crypto.tink.shaded.protobuf.w$d> r3 = r1.extensions
            boolean r8 = r3.f55523b
            if (r8 == 0) goto L2b
            com.google.crypto.tink.shaded.protobuf.s r3 = r3.a()
            r1.extensions = r3
        L2b:
            r8 = 0
            r1 = r20
            r3 = r8
        L2f:
            if (r1 >= r4) goto Lb5
            r9 = r3
            int r3 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r2, r1, r6)
            int r1 = r6.f55429a
            r10 = 11
            com.google.crypto.tink.shaded.protobuf.P r11 = r0.f55410a
            com.google.crypto.tink.shaded.protobuf.p<?> r12 = r0.f55413d
            r13 = 2
            com.google.crypto.tink.shaded.protobuf.o r14 = r6.f55432d
            if (r1 == r10) goto L5d
            r10 = r1 & 7
            if (r10 != r13) goto L58
            int r9 = r1 >>> 3
            com.google.crypto.tink.shaded.protobuf.w$e r9 = r12.b(r14, r11, r9)
            if (r9 != 0) goto L55
            int r1 = com.google.crypto.tink.shaded.protobuf.C4854e.i(r1, r2, r3, r4, r5, r6)
        L53:
            r3 = r9
            goto L2f
        L55:
            com.google.crypto.tink.shaded.protobuf.b0 r0 = com.google.crypto.tink.shaded.protobuf.b0.f55416c
            throw r8
        L58:
            int r1 = com.google.crypto.tink.shaded.protobuf.C4854e.n(r1, r2, r3, r4, r6)
            goto L53
        L5d:
            r1 = 0
            r10 = r8
        L5f:
            if (r3 >= r4) goto La0
            int r3 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r2, r3, r6)
            int r15 = r6.f55429a
            r18 = r8
            int r8 = r15 >>> 3
            r7 = r15 & 7
            if (r8 == r13) goto L89
            r13 = 3
            if (r8 == r13) goto L73
            goto L96
        L73:
            if (r9 != 0) goto L86
            r8 = 2
            if (r7 != r8) goto L96
            int r3 = com.google.crypto.tink.shaded.protobuf.C4854e.a(r2, r3, r6)
            java.lang.Object r7 = r6.f55431c
            r10 = r7
            com.google.crypto.tink.shaded.protobuf.h r10 = (com.google.crypto.tink.shaded.protobuf.AbstractC4857h) r10
        L81:
            r8 = r18
            r7 = 3
            r13 = 2
            goto L5f
        L86:
            com.google.crypto.tink.shaded.protobuf.b0 r0 = com.google.crypto.tink.shaded.protobuf.b0.f55416c
            throw r18
        L89:
            if (r7 != 0) goto L96
            int r3 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r2, r3, r6)
            int r1 = r6.f55429a
            com.google.crypto.tink.shaded.protobuf.w$e r9 = r12.b(r14, r11, r1)
            goto L81
        L96:
            r7 = 12
            if (r15 != r7) goto L9b
            goto La2
        L9b:
            int r3 = com.google.crypto.tink.shaded.protobuf.C4854e.n(r15, r2, r3, r4, r6)
            goto L81
        La0:
            r18 = r8
        La2:
            r16 = 3
            if (r10 == 0) goto Lad
            int r1 = r1 << 3
            r8 = 2
            r1 = r1 | r8
            r5.b(r1, r10)
        Lad:
            r8 = r18
            r1 = r3
            r3 = r9
            r7 = r16
            goto L2f
        Lb5:
            if (r1 != r4) goto Lb8
            return
        Lb8:
            com.google.crypto.tink.shaded.protobuf.z r0 = com.google.crypto.tink.shaded.protobuf.C4874z.e()
            throw r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final void b(T r2) {
            r1 = this;
            com.google.crypto.tink.shaded.protobuf.l0<?, ?> r0 = r1.f55411b
            r0.j(r2)
            com.google.crypto.tink.shaded.protobuf.p<?> r1 = r1.f55413d
            r1.f(r2)
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final boolean c(T r1) {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.p<?> r0 = r0.f55413d
            com.google.crypto.tink.shaded.protobuf.s r0 = r0.c(r1)
            r0.d()
            r0 = 1
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final T d() {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.P r0 = r0.f55410a
            com.google.crypto.tink.shaded.protobuf.w$a r0 = r0.e()
            com.google.crypto.tink.shaded.protobuf.w r0 = r0.g()
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final void e(T r8, com.google.crypto.tink.shaded.protobuf.e0 r9, com.google.crypto.tink.shaded.protobuf.C4864o r10) throws java.io.IOException {
            r7 = this;
            com.google.crypto.tink.shaded.protobuf.l0<?, ?> r5 = r7.f55411b
            com.google.crypto.tink.shaded.protobuf.m0 r6 = r5.f(r8)
            com.google.crypto.tink.shaded.protobuf.p<?> r3 = r7.f55413d
            com.google.crypto.tink.shaded.protobuf.s r4 = r3.d(r8)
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
            boolean r7 = r0.k(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L2a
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

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final boolean f(com.google.crypto.tink.shaded.protobuf.AbstractC4871w r3, com.google.crypto.tink.shaded.protobuf.AbstractC4871w r4) {
            r2 = this;
            com.google.crypto.tink.shaded.protobuf.l0<?, ?> r0 = r2.f55411b
            com.google.crypto.tink.shaded.protobuf.m0 r1 = r0.g(r3)
            com.google.crypto.tink.shaded.protobuf.m0 r0 = r0.g(r4)
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L12
            r2 = 0
            return r2
        L12:
            boolean r0 = r2.f55412c
            if (r0 == 0) goto L25
            com.google.crypto.tink.shaded.protobuf.p<?> r2 = r2.f55413d
            com.google.crypto.tink.shaded.protobuf.s r3 = r2.c(r3)
            com.google.crypto.tink.shaded.protobuf.s r2 = r2.c(r4)
            boolean r2 = r3.equals(r2)
            return r2
        L25:
            r2 = 1
            return r2
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final int g(com.google.crypto.tink.shaded.protobuf.AbstractC4871w r3) {
            r2 = this;
            com.google.crypto.tink.shaded.protobuf.l0<?, ?> r0 = r2.f55411b
            com.google.crypto.tink.shaded.protobuf.m0 r0 = r0.g(r3)
            int r0 = r0.hashCode()
            boolean r1 = r2.f55412c
            if (r1 == 0) goto L1e
            com.google.crypto.tink.shaded.protobuf.p<?> r2 = r2.f55413d
            com.google.crypto.tink.shaded.protobuf.s r2 = r2.c(r3)
            int r0 = r0 * 53
            com.google.crypto.tink.shaded.protobuf.h0 r2 = r2.f55522a
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            return r2
        L1e:
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final void h(T r3, com.google.crypto.tink.shaded.protobuf.t0 r4) throws java.io.IOException {
            r2 = this;
            com.google.crypto.tink.shaded.protobuf.p<?> r0 = r2.f55413d
            com.google.crypto.tink.shaded.protobuf.s r0 = r0.c(r3)
            java.util.Iterator r0 = r0.f()
            boolean r1 = r0.hasNext()
            if (r1 != 0) goto L1a
            com.google.crypto.tink.shaded.protobuf.l0<?, ?> r2 = r2.f55411b
            com.google.crypto.tink.shaded.protobuf.m0 r3 = r2.g(r3)
            r2.q(r3, r4)
            return
        L1a:
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getKey()
            com.google.crypto.tink.shaded.protobuf.s$b r2 = (com.google.crypto.tink.shaded.protobuf.C4867s.b) r2
            r2.h()
            r2 = 0
            throw r2
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final int i(com.google.crypto.tink.shaded.protobuf.AbstractC4850a r3) {
            r2 = this;
            com.google.crypto.tink.shaded.protobuf.l0<?, ?> r0 = r2.f55411b
            com.google.crypto.tink.shaded.protobuf.m0 r1 = r0.g(r3)
            int r0 = r0.i(r1)
            boolean r1 = r2.f55412c
            if (r1 == 0) goto L41
            com.google.crypto.tink.shaded.protobuf.p<?> r2 = r2.f55413d
            com.google.crypto.tink.shaded.protobuf.s r2 = r2.c(r3)
            com.google.crypto.tink.shaded.protobuf.h0 r2 = r2.f55522a
            java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r3 = r2.f55460b
            int r3 = r3.size()
            r1 = 0
            if (r3 > 0) goto L38
            java.lang.Iterable r2 = r2.d()
            java.util.Iterator r2 = r2.iterator()
            boolean r3 = r2.hasNext()
            if (r3 != 0) goto L2e
            goto L41
        L2e:
            java.lang.Object r2 = r2.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            com.google.crypto.tink.shaded.protobuf.C4867s.c(r2)
            throw r1
        L38:
            r3 = 0
            java.util.Map$Entry r2 = r2.c(r3)
            com.google.crypto.tink.shaded.protobuf.C4867s.c(r2)
            throw r1
        L41:
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final void j(com.google.crypto.tink.shaded.protobuf.AbstractC4871w r4, com.google.crypto.tink.shaded.protobuf.AbstractC4871w r5) {
            r3 = this;
            java.lang.Class<?> r0 = com.google.crypto.tink.shaded.protobuf.g0.f55438a
            com.google.crypto.tink.shaded.protobuf.l0<?, ?> r0 = r3.f55411b
            com.google.crypto.tink.shaded.protobuf.m0 r1 = r0.g(r4)
            com.google.crypto.tink.shaded.protobuf.m0 r2 = r0.g(r5)
            com.google.crypto.tink.shaded.protobuf.m0 r1 = r0.k(r1, r2)
            r0.o(r4, r1)
            boolean r0 = r3.f55412c
            if (r0 == 0) goto L1c
            com.google.crypto.tink.shaded.protobuf.p<?> r3 = r3.f55413d
            com.google.crypto.tink.shaded.protobuf.g0.y(r3, r4, r5)
        L1c:
            return
    }

    public final <UT, UB, ET extends com.google.crypto.tink.shaded.protobuf.C4867s.b<ET>> boolean k(com.google.crypto.tink.shaded.protobuf.e0 r6, com.google.crypto.tink.shaded.protobuf.C4864o r7, com.google.crypto.tink.shaded.protobuf.AbstractC4865p<ET> r8, com.google.crypto.tink.shaded.protobuf.C4867s<ET> r9, com.google.crypto.tink.shaded.protobuf.l0<UT, UB> r10, UB r11) throws java.io.IOException {
            r5 = this;
            int r9 = r6.getTag()
            r0 = 0
            r1 = 11
            com.google.crypto.tink.shaded.protobuf.P r5 = r5.f55410a
            if (r9 == r1) goto L26
            r1 = r9 & 7
            r2 = 2
            if (r1 != r2) goto L21
            int r9 = r9 >>> 3
            com.google.crypto.tink.shaded.protobuf.w$e r5 = r8.b(r7, r5, r9)
            if (r5 != 0) goto L1d
            boolean r5 = r10.l(r11, r6)
            return r5
        L1d:
            r8.h(r5)
            throw r0
        L21:
            boolean r5 = r6.D()
            return r5
        L26:
            r9 = 0
            r1 = r0
            r2 = r1
        L29:
            int r3 = r6.A()
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r3 != r4) goto L33
            goto L59
        L33:
            int r3 = r6.getTag()
            r4 = 16
            if (r3 != r4) goto L44
            int r9 = r6.g()
            com.google.crypto.tink.shaded.protobuf.w$e r1 = r8.b(r7, r5, r9)
            goto L29
        L44:
            r4 = 26
            if (r3 != r4) goto L53
            if (r1 != 0) goto L4f
            com.google.crypto.tink.shaded.protobuf.h r2 = r6.o()
            goto L29
        L4f:
            r8.h(r1)
            throw r0
        L53:
            boolean r3 = r6.D()
            if (r3 != 0) goto L29
        L59:
            int r5 = r6.getTag()
            r6 = 12
            if (r5 != r6) goto L6f
            r5 = 1
            if (r2 == 0) goto L6e
            if (r1 != 0) goto L6a
            r10.d(r11, r9, r2)
            return r5
        L6a:
            r8.i(r1)
            throw r0
        L6e:
            return r5
        L6f:
            com.google.crypto.tink.shaded.protobuf.z r5 = new com.google.crypto.tink.shaded.protobuf.z
            java.lang.String r6 = "Protocol message end-group tag did not match expected tag."
            r5.<init>(r6)
            throw r5
    }
}
