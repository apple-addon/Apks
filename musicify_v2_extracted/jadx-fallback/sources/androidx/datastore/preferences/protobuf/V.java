package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V<T> implements androidx.datastore.preferences.protobuf.f0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.datastore.preferences.protobuf.Q f30640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.datastore.preferences.protobuf.l0<?, ?> f30641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f30642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.datastore.preferences.protobuf.AbstractC2843p<?> f30643d;

    public V(androidx.datastore.preferences.protobuf.l0<?, ?> r1, androidx.datastore.preferences.protobuf.AbstractC2843p<?> r2, androidx.datastore.preferences.protobuf.Q r3) {
            r0 = this;
            r0.<init>()
            r0.f30641b = r1
            boolean r1 = r2.e(r3)
            r0.f30642c = r1
            r0.f30643d = r2
            r0.f30640a = r3
            return
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final void a(T r4, T r5) {
            r3 = this;
            java.lang.Class<?> r0 = androidx.datastore.preferences.protobuf.g0.f30664a
            androidx.datastore.preferences.protobuf.l0<?, ?> r0 = r3.f30641b
            androidx.datastore.preferences.protobuf.m0 r1 = r0.g(r4)
            androidx.datastore.preferences.protobuf.m0 r2 = r0.g(r5)
            androidx.datastore.preferences.protobuf.m0 r1 = r0.k(r1, r2)
            r0.o(r4, r1)
            boolean r0 = r3.f30642c
            if (r0 == 0) goto L1c
            androidx.datastore.preferences.protobuf.p<?> r3 = r3.f30643d
            androidx.datastore.preferences.protobuf.g0.k(r3, r4, r5)
        L1c:
            return
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final void b(T r2) {
            r1 = this;
            androidx.datastore.preferences.protobuf.l0<?, ?> r0 = r1.f30641b
            r0.j(r2)
            androidx.datastore.preferences.protobuf.p<?> r1 = r1.f30643d
            r1.f(r2)
            return
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final boolean c(T r1) {
            r0 = this;
            androidx.datastore.preferences.protobuf.p<?> r0 = r0.f30643d
            androidx.datastore.preferences.protobuf.s r0 = r0.c(r1)
            r0.e()
            r0 = 1
            return r0
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final T d() {
            r1 = this;
            androidx.datastore.preferences.protobuf.Q r1 = r1.f30640a
            boolean r0 = r1 instanceof androidx.datastore.preferences.protobuf.AbstractC2849w
            if (r0 == 0) goto Ld
            androidx.datastore.preferences.protobuf.w r1 = (androidx.datastore.preferences.protobuf.AbstractC2849w) r1
            androidx.datastore.preferences.protobuf.w r1 = r1.l()
            return r1
        Ld:
            androidx.datastore.preferences.protobuf.w$a r1 = r1.newBuilderForType()
            androidx.datastore.preferences.protobuf.w r1 = r1.e()
            return r1
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final int e(androidx.datastore.preferences.protobuf.AbstractC2828a r3) {
            r2 = this;
            androidx.datastore.preferences.protobuf.l0<?, ?> r0 = r2.f30641b
            androidx.datastore.preferences.protobuf.m0 r1 = r0.g(r3)
            int r0 = r0.i(r1)
            boolean r1 = r2.f30642c
            if (r1 == 0) goto L41
            androidx.datastore.preferences.protobuf.p<?> r2 = r2.f30643d
            androidx.datastore.preferences.protobuf.s r2 = r2.c(r3)
            androidx.datastore.preferences.protobuf.h0 r2 = r2.f30753a
            java.util.List<androidx.datastore.preferences.protobuf.i0<K, V>$c> r3 = r2.f30692a
            int r3 = r3.size()
            r1 = 0
            if (r3 > 0) goto L38
            java.util.Set r2 = r2.d()
            java.util.Iterator r2 = r2.iterator()
            boolean r3 = r2.hasNext()
            if (r3 != 0) goto L2e
            goto L41
        L2e:
            java.lang.Object r2 = r2.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            androidx.datastore.preferences.protobuf.C2845s.d(r2)
            throw r1
        L38:
            r3 = 0
            java.util.Map$Entry r2 = r2.c(r3)
            androidx.datastore.preferences.protobuf.C2845s.d(r2)
            throw r1
        L41:
            return r0
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final void f(java.lang.Object r8, androidx.datastore.preferences.protobuf.C2837j r9, androidx.datastore.preferences.protobuf.C2842o r10) throws java.io.IOException {
            r7 = this;
            androidx.datastore.preferences.protobuf.l0<?, ?> r5 = r7.f30641b
            androidx.datastore.preferences.protobuf.m0 r6 = r5.f(r8)
            androidx.datastore.preferences.protobuf.p<?> r3 = r7.f30643d
            androidx.datastore.preferences.protobuf.s r4 = r3.d(r8)
        Lc:
            int r0 = r9.a()     // Catch: java.lang.Throwable -> L2a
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

    @Override // androidx.datastore.preferences.protobuf.f0
    public final int g(androidx.datastore.preferences.protobuf.AbstractC2849w r3) {
            r2 = this;
            androidx.datastore.preferences.protobuf.l0<?, ?> r0 = r2.f30641b
            androidx.datastore.preferences.protobuf.m0 r0 = r0.g(r3)
            int r0 = r0.hashCode()
            boolean r1 = r2.f30642c
            if (r1 == 0) goto L1e
            androidx.datastore.preferences.protobuf.p<?> r2 = r2.f30643d
            androidx.datastore.preferences.protobuf.s r2 = r2.c(r3)
            int r0 = r0 * 53
            androidx.datastore.preferences.protobuf.h0 r2 = r2.f30753a
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            return r2
        L1e:
            return r0
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final void h(T r3, androidx.datastore.preferences.protobuf.s0 r4) throws java.io.IOException {
            r2 = this;
            androidx.datastore.preferences.protobuf.p<?> r0 = r2.f30643d
            androidx.datastore.preferences.protobuf.s r0 = r0.c(r3)
            java.util.Iterator r0 = r0.g()
            boolean r1 = r0.hasNext()
            if (r1 != 0) goto L1a
            androidx.datastore.preferences.protobuf.l0<?, ?> r2 = r2.f30641b
            androidx.datastore.preferences.protobuf.m0 r3 = r2.g(r3)
            r2.q(r3, r4)
            return
        L1a:
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getKey()
            androidx.datastore.preferences.protobuf.s$b r2 = (androidx.datastore.preferences.protobuf.C2845s.b) r2
            r2.h()
            r2 = 0
            throw r2
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final boolean i(androidx.datastore.preferences.protobuf.AbstractC2849w r3, androidx.datastore.preferences.protobuf.AbstractC2849w r4) {
            r2 = this;
            androidx.datastore.preferences.protobuf.l0<?, ?> r0 = r2.f30641b
            androidx.datastore.preferences.protobuf.m0 r1 = r0.g(r3)
            androidx.datastore.preferences.protobuf.m0 r0 = r0.g(r4)
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L12
            r2 = 0
            return r2
        L12:
            boolean r0 = r2.f30642c
            if (r0 == 0) goto L25
            androidx.datastore.preferences.protobuf.p<?> r2 = r2.f30643d
            androidx.datastore.preferences.protobuf.s r3 = r2.c(r3)
            androidx.datastore.preferences.protobuf.s r2 = r2.c(r4)
            boolean r2 = r3.equals(r2)
            return r2
        L25:
            r2 = 1
            return r2
    }

    public final boolean j(androidx.datastore.preferences.protobuf.C2837j r7, androidx.datastore.preferences.protobuf.C2842o r8, androidx.datastore.preferences.protobuf.AbstractC2843p r9, androidx.datastore.preferences.protobuf.C2845s r10, androidx.datastore.preferences.protobuf.l0 r11, java.lang.Object r12) throws java.io.IOException {
            r6 = this;
            int r10 = r7.f30711b
            r0 = 0
            r1 = 0
            r2 = 11
            androidx.datastore.preferences.protobuf.Q r6 = r6.f30640a
            if (r10 == r2) goto L25
            r2 = r10 & 7
            r3 = 2
            if (r2 != r3) goto L20
            int r10 = r10 >>> 3
            androidx.datastore.preferences.protobuf.w$e r6 = r9.b(r8, r6, r10)
            if (r6 != 0) goto L1c
            boolean r6 = r11.l(r0, r7, r12)
            return r6
        L1c:
            r9.h(r6)
            throw r1
        L20:
            boolean r6 = r7.x()
            return r6
        L25:
            r3 = r0
            r10 = r1
            r2 = r10
        L28:
            int r4 = r7.a()
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 != r5) goto L32
            goto L5b
        L32:
            int r4 = r7.f30711b
            r5 = 16
            if (r4 != r5) goto L46
            r7.w(r0)
            androidx.datastore.preferences.protobuf.i r10 = r7.f30710a
            int r3 = r10.v()
            androidx.datastore.preferences.protobuf.w$e r10 = r9.b(r8, r6, r3)
            goto L28
        L46:
            r5 = 26
            if (r4 != r5) goto L55
            if (r10 != 0) goto L51
            androidx.datastore.preferences.protobuf.h r2 = r7.e()
            goto L28
        L51:
            r9.h(r10)
            throw r1
        L55:
            boolean r4 = r7.x()
            if (r4 != 0) goto L28
        L5b:
            int r6 = r7.f30711b
            r7 = 12
            if (r6 != r7) goto L6f
            r6 = 1
            if (r2 == 0) goto L6e
            if (r10 != 0) goto L6a
            r11.d(r12, r3, r2)
            return r6
        L6a:
            r9.i(r10)
            throw r1
        L6e:
            return r6
        L6f:
            androidx.datastore.preferences.protobuf.z r6 = new androidx.datastore.preferences.protobuf.z
            java.lang.String r7 = "Protocol message end-group tag did not match expected tag."
            r6.<init>(r7)
            throw r6
    }
}
