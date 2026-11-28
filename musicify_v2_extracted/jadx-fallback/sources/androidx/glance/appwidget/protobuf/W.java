package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W<T> implements androidx.glance.appwidget.protobuf.g0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.glance.appwidget.protobuf.S f31256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.glance.appwidget.protobuf.m0<?, ?> f31257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f31258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.glance.appwidget.protobuf.AbstractC2894q<?> f31259d;

    public W(androidx.glance.appwidget.protobuf.m0<?, ?> r1, androidx.glance.appwidget.protobuf.AbstractC2894q<?> r2, androidx.glance.appwidget.protobuf.S r3) {
            r0 = this;
            r0.<init>()
            r0.f31257b = r1
            boolean r1 = r2.e(r3)
            r0.f31258c = r1
            r0.f31259d = r2
            r0.f31256a = r3
            return
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final void a(T r4, T r5) {
            r3 = this;
            java.lang.Class<?> r0 = androidx.glance.appwidget.protobuf.h0.f31285a
            androidx.glance.appwidget.protobuf.m0<?, ?> r0 = r3.f31257b
            androidx.glance.appwidget.protobuf.n0 r1 = r0.g(r4)
            androidx.glance.appwidget.protobuf.n0 r2 = r0.g(r5)
            androidx.glance.appwidget.protobuf.n0 r1 = r0.k(r1, r2)
            r0.o(r4, r1)
            boolean r0 = r3.f31258c
            if (r0 == 0) goto L1c
            androidx.glance.appwidget.protobuf.q<?> r3 = r3.f31259d
            androidx.glance.appwidget.protobuf.h0.k(r3, r4, r5)
        L1c:
            return
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final void b(T r2) {
            r1 = this;
            androidx.glance.appwidget.protobuf.m0<?, ?> r0 = r1.f31257b
            r0.j(r2)
            androidx.glance.appwidget.protobuf.q<?> r1 = r1.f31259d
            r1.f(r2)
            return
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final boolean c(T r1) {
            r0 = this;
            androidx.glance.appwidget.protobuf.q<?> r0 = r0.f31259d
            androidx.glance.appwidget.protobuf.t r0 = r0.c(r1)
            r0.d()
            r0 = 1
            return r0
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final T d() {
            r1 = this;
            androidx.glance.appwidget.protobuf.S r1 = r1.f31256a
            boolean r0 = r1 instanceof androidx.glance.appwidget.protobuf.AbstractC2900x
            if (r0 == 0) goto Ld
            androidx.glance.appwidget.protobuf.x r1 = (androidx.glance.appwidget.protobuf.AbstractC2900x) r1
            androidx.glance.appwidget.protobuf.x r1 = r1.o()
            return r1
        Ld:
            androidx.glance.appwidget.protobuf.x$a r1 = r1.newBuilderForType()
            androidx.glance.appwidget.protobuf.x r1 = r1.e()
            return r1
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final void e(java.lang.Object r8, androidx.glance.appwidget.protobuf.C2888k r9, androidx.glance.appwidget.protobuf.C2893p r10) throws java.io.IOException {
            r7 = this;
            androidx.glance.appwidget.protobuf.m0<?, ?> r5 = r7.f31257b
            androidx.glance.appwidget.protobuf.n0 r6 = r5.f(r8)
            androidx.glance.appwidget.protobuf.q<?> r3 = r7.f31259d
            androidx.glance.appwidget.protobuf.t r4 = r3.d(r8)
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

    @Override // androidx.glance.appwidget.protobuf.g0
    public final void f(T r3, androidx.glance.appwidget.protobuf.t0 r4) throws java.io.IOException {
            r2 = this;
            androidx.glance.appwidget.protobuf.q<?> r0 = r2.f31259d
            androidx.glance.appwidget.protobuf.t r0 = r0.c(r3)
            java.util.Iterator r0 = r0.f()
            boolean r1 = r0.hasNext()
            if (r1 != 0) goto L1a
            androidx.glance.appwidget.protobuf.m0<?, ?> r2 = r2.f31257b
            androidx.glance.appwidget.protobuf.n0 r3 = r2.g(r3)
            r2.q(r3, r4)
            return
        L1a:
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getKey()
            androidx.glance.appwidget.protobuf.t$b r2 = (androidx.glance.appwidget.protobuf.C2896t.b) r2
            r2.h()
            r2 = 0
            throw r2
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final int g(androidx.glance.appwidget.protobuf.AbstractC2900x r3) {
            r2 = this;
            androidx.glance.appwidget.protobuf.m0<?, ?> r0 = r2.f31257b
            androidx.glance.appwidget.protobuf.n0 r0 = r0.g(r3)
            int r0 = r0.hashCode()
            boolean r1 = r2.f31258c
            if (r1 == 0) goto L1e
            androidx.glance.appwidget.protobuf.q<?> r2 = r2.f31259d
            androidx.glance.appwidget.protobuf.t r2 = r2.c(r3)
            int r0 = r0 * 53
            androidx.glance.appwidget.protobuf.i0 r2 = r2.f31373a
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            return r2
        L1e:
            return r0
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final void h(T r18, byte[] r19, int r20, int r21, androidx.glance.appwidget.protobuf.C2882e.a r22) throws java.io.IOException {
            r17 = this;
            r0 = r17
            r2 = r19
            r4 = r21
            r6 = r22
            r7 = 3
            r1 = r18
            androidx.glance.appwidget.protobuf.x r1 = (androidx.glance.appwidget.protobuf.AbstractC2900x) r1
            androidx.glance.appwidget.protobuf.n0 r3 = r1.unknownFields
            androidx.glance.appwidget.protobuf.n0 r5 = androidx.glance.appwidget.protobuf.n0.f31348f
            if (r3 != r5) goto L1a
            androidx.glance.appwidget.protobuf.n0 r3 = new androidx.glance.appwidget.protobuf.n0
            r3.<init>()
            r1.unknownFields = r3
        L1a:
            r5 = r3
            r1 = r18
            androidx.glance.appwidget.protobuf.x$c r1 = (androidx.glance.appwidget.protobuf.AbstractC2900x.c) r1
            androidx.glance.appwidget.protobuf.t<androidx.glance.appwidget.protobuf.x$d> r3 = r1.extensions
            boolean r8 = r3.f31374b
            if (r8 == 0) goto L2b
            androidx.glance.appwidget.protobuf.t r3 = r3.a()
            r1.extensions = r3
        L2b:
            r8 = 0
            r1 = r20
            r3 = r8
        L2f:
            if (r1 >= r4) goto Lb5
            r9 = r3
            int r3 = androidx.glance.appwidget.protobuf.C2882e.g(r2, r1, r6)
            int r1 = r6.f31268a
            r10 = 11
            androidx.glance.appwidget.protobuf.S r11 = r0.f31256a
            androidx.glance.appwidget.protobuf.q<?> r12 = r0.f31259d
            r13 = 2
            androidx.glance.appwidget.protobuf.p r14 = r6.f31271d
            if (r1 == r10) goto L5d
            r10 = r1 & 7
            if (r10 != r13) goto L58
            int r9 = r1 >>> 3
            androidx.glance.appwidget.protobuf.x$e r9 = r12.b(r14, r11, r9)
            if (r9 != 0) goto L55
            int r1 = androidx.glance.appwidget.protobuf.C2882e.e(r1, r2, r3, r4, r5, r6)
        L53:
            r3 = r9
            goto L2f
        L55:
            androidx.glance.appwidget.protobuf.d0 r0 = androidx.glance.appwidget.protobuf.d0.f31265c
            throw r8
        L58:
            int r1 = androidx.glance.appwidget.protobuf.C2882e.l(r1, r2, r3, r4, r6)
            goto L53
        L5d:
            r1 = 0
            r10 = r8
        L5f:
            if (r3 >= r4) goto La0
            int r3 = androidx.glance.appwidget.protobuf.C2882e.g(r2, r3, r6)
            int r15 = r6.f31268a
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
            int r3 = androidx.glance.appwidget.protobuf.C2882e.a(r2, r3, r6)
            java.lang.Object r7 = r6.f31270c
            r10 = r7
            androidx.glance.appwidget.protobuf.i r10 = (androidx.glance.appwidget.protobuf.AbstractC2886i) r10
        L81:
            r8 = r18
            r7 = 3
            r13 = 2
            goto L5f
        L86:
            androidx.glance.appwidget.protobuf.d0 r0 = androidx.glance.appwidget.protobuf.d0.f31265c
            throw r18
        L89:
            if (r7 != 0) goto L96
            int r3 = androidx.glance.appwidget.protobuf.C2882e.g(r2, r3, r6)
            int r1 = r6.f31268a
            androidx.glance.appwidget.protobuf.x$e r9 = r12.b(r14, r11, r1)
            goto L81
        L96:
            r7 = 12
            if (r15 != r7) goto L9b
            goto La2
        L9b:
            int r3 = androidx.glance.appwidget.protobuf.C2882e.l(r15, r2, r3, r4, r6)
            goto L81
        La0:
            r18 = r8
        La2:
            r16 = 3
            if (r10 == 0) goto Lad
            int r1 = r1 << 3
            r8 = 2
            r1 = r1 | r8
            r5.c(r1, r10)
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
            androidx.glance.appwidget.protobuf.A r0 = androidx.glance.appwidget.protobuf.A.f()
            throw r0
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final int i(androidx.glance.appwidget.protobuf.AbstractC2878a r3) {
            r2 = this;
            androidx.glance.appwidget.protobuf.m0<?, ?> r0 = r2.f31257b
            androidx.glance.appwidget.protobuf.n0 r1 = r0.g(r3)
            int r0 = r0.i(r1)
            boolean r1 = r2.f31258c
            if (r1 == 0) goto L41
            androidx.glance.appwidget.protobuf.q<?> r2 = r2.f31259d
            androidx.glance.appwidget.protobuf.t r2 = r2.c(r3)
            androidx.glance.appwidget.protobuf.i0 r2 = r2.f31373a
            java.util.List<androidx.glance.appwidget.protobuf.j0<K, V>$c> r3 = r2.f31313a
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
            androidx.glance.appwidget.protobuf.C2896t.c(r2)
            throw r1
        L38:
            r3 = 0
            java.util.Map$Entry r2 = r2.c(r3)
            androidx.glance.appwidget.protobuf.C2896t.c(r2)
            throw r1
        L41:
            return r0
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final boolean j(androidx.glance.appwidget.protobuf.AbstractC2900x r3, androidx.glance.appwidget.protobuf.AbstractC2900x r4) {
            r2 = this;
            androidx.glance.appwidget.protobuf.m0<?, ?> r0 = r2.f31257b
            androidx.glance.appwidget.protobuf.n0 r1 = r0.g(r3)
            androidx.glance.appwidget.protobuf.n0 r0 = r0.g(r4)
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L12
            r2 = 0
            return r2
        L12:
            boolean r0 = r2.f31258c
            if (r0 == 0) goto L25
            androidx.glance.appwidget.protobuf.q<?> r2 = r2.f31259d
            androidx.glance.appwidget.protobuf.t r3 = r2.c(r3)
            androidx.glance.appwidget.protobuf.t r2 = r2.c(r4)
            boolean r2 = r3.equals(r2)
            return r2
        L25:
            r2 = 1
            return r2
    }

    public final boolean k(androidx.glance.appwidget.protobuf.C2888k r7, androidx.glance.appwidget.protobuf.C2893p r8, androidx.glance.appwidget.protobuf.AbstractC2894q r9, androidx.glance.appwidget.protobuf.C2896t r10, androidx.glance.appwidget.protobuf.m0 r11, java.lang.Object r12) throws java.io.IOException {
            r6 = this;
            int r10 = r7.f31332b
            r0 = 0
            r1 = 0
            r2 = 11
            androidx.glance.appwidget.protobuf.S r6 = r6.f31256a
            if (r10 == r2) goto L25
            r2 = r10 & 7
            r3 = 2
            if (r2 != r3) goto L20
            int r10 = r10 >>> 3
            androidx.glance.appwidget.protobuf.x$e r6 = r9.b(r8, r6, r10)
            if (r6 != 0) goto L1c
            boolean r6 = r11.l(r0, r7, r12)
            return r6
        L1c:
            r9.h(r6)
            throw r1
        L20:
            boolean r6 = r7.w()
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
            int r4 = r7.f31332b
            r5 = 16
            if (r4 != r5) goto L46
            r7.v(r0)
            androidx.glance.appwidget.protobuf.j r10 = r7.f31331a
            int r3 = r10.x()
            androidx.glance.appwidget.protobuf.x$e r10 = r9.b(r8, r6, r3)
            goto L28
        L46:
            r5 = 26
            if (r4 != r5) goto L55
            if (r10 != 0) goto L51
            androidx.glance.appwidget.protobuf.i r2 = r7.e()
            goto L28
        L51:
            r9.h(r10)
            throw r1
        L55:
            boolean r4 = r7.w()
            if (r4 != 0) goto L28
        L5b:
            int r6 = r7.f31332b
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
            androidx.glance.appwidget.protobuf.A r6 = new androidx.glance.appwidget.protobuf.A
            java.lang.String r7 = "Protocol message end-group tag did not match expected tag."
            r6.<init>(r7)
            throw r6
    }
}
