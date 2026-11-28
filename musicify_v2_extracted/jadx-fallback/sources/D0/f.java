package D0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f<E> extends D0.c<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object[] f2465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object[] f2466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2468d;

    public f(java.lang.Object[] r1, java.lang.Object[] r2, int r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f2465a = r1
            r0.f2466b = r2
            r0.f2467c = r3
            r0.f2468d = r4
            int r1 = r0.d()
            r3 = 32
            if (r1 <= r3) goto L15
            r1 = 1
            goto L16
        L15:
            r1 = 0
        L16:
            if (r1 != 0) goto L2d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Trie-based persistent vector should have at least 33 elements, got "
            r1.<init>(r3)
            int r0 = r0.d()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            p506z0.K0.a(r0)
        L2d:
            int r0 = r2.length
            return
    }

    public static java.lang.Object[] A(java.lang.Object[] r5, int r6, int r7, java.lang.Object r8, D0.e r9) {
            int r0 = D0.n.h(r7, r6)
            java.lang.String r1 = "copyOf(...)"
            r2 = 32
            if (r6 != 0) goto L24
            if (r0 != 0) goto Lf
            java.lang.Object[] r6 = new java.lang.Object[r2]
            goto L16
        Lf:
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r5, r2)
            kotlin.jvm.internal.l.f(r6, r1)
        L16:
            int r7 = r0 + 1
            r1 = 31
            p242la.C5335f0.g(r7, r0, r1, r5, r6)
            r5 = r5[r1]
            r9.f2464a = r5
            r6[r0] = r8
            return r6
        L24:
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r5, r2)
            kotlin.jvm.internal.l.f(r3, r1)
            int r6 = r6 + (-5)
            r1 = r5[r0]
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r1, r4)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            java.lang.Object[] r7 = A(r1, r6, r7, r8, r9)
            r3[r0] = r7
        L3c:
            int r0 = r0 + 1
            if (r0 >= r2) goto L55
            r7 = r3[r0]
            if (r7 == 0) goto L55
            r7 = r5[r0]
            kotlin.jvm.internal.l.e(r7, r4)
            java.lang.Object[] r7 = (java.lang.Object[]) r7
            java.lang.Object r8 = r9.f2464a
            r1 = 0
            java.lang.Object[] r7 = A(r7, r6, r1, r8, r9)
            r3[r0] = r7
            goto L3c
        L55:
            return r3
    }

    public static java.lang.Object[] D(java.lang.Object[] r5, int r6, int r7, D0.e r8) {
            int r0 = D0.n.h(r7, r6)
            r1 = 0
            r2 = 5
            if (r6 != r2) goto Le
            r6 = r5[r0]
            r8.f2464a = r6
            r6 = r1
            goto L1c
        Le:
            r3 = r5[r0]
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r3, r4)
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            int r6 = r6 - r2
            java.lang.Object[] r6 = D(r3, r6, r7, r8)
        L1c:
            if (r6 != 0) goto L21
            if (r0 != 0) goto L21
            return r1
        L21:
            r7 = 32
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r7)
            java.lang.String r7 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r5, r7)
            r5[r0] = r6
            return r5
    }

    public static java.lang.Object[] K(java.lang.Object[] r3, int r4, int r5, java.lang.Object r6) {
            int r0 = D0.n.h(r5, r4)
            r1 = 32
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r1)
            java.lang.String r1 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r3, r1)
            if (r4 != 0) goto L14
            r3[r0] = r6
            return r3
        L14:
            r1 = r3[r0]
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r1, r2)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            int r4 = r4 + (-5)
            java.lang.Object[] r4 = K(r1, r4, r5, r6)
            r3[r0] = r4
            return r3
    }

    public final D0.f B(int r7, java.lang.Object r8, java.lang.Object[] r9) {
            r6 = this;
            int r0 = r6.J()
            int r1 = r6.f2467c
            int r0 = r1 - r0
            java.lang.Object[] r2 = r6.f2466b
            r3 = 32
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r2, r3)
            java.lang.String r5 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            if (r0 >= r3) goto L28
            int r3 = r7 + 1
            p242la.C5335f0.g(r3, r7, r0, r2, r4)
            r4[r7] = r8
            D0.f r7 = new D0.f
            int r1 = r1 + 1
            int r6 = r6.f2468d
            r7.<init>(r9, r4, r1, r6)
            return r7
        L28:
            r1 = 31
            r1 = r2[r1]
            int r5 = r7 + 1
            int r0 = r0 + (-1)
            p242la.C5335f0.g(r5, r7, r0, r2, r4)
            r4[r7] = r8
            java.lang.Object[] r7 = new java.lang.Object[r3]
            r8 = 0
            r7[r8] = r1
            D0.f r6 = r6.E(r9, r4, r7)
            return r6
    }

    public final D0.f<E> E(java.lang.Object[] r6, java.lang.Object[] r7, java.lang.Object[] r8) {
            r5 = this;
            int r0 = r5.f2467c
            int r1 = r0 >> 5
            r2 = 1
            int r3 = r5.f2468d
            int r4 = r2 << r3
            if (r1 <= r4) goto L1f
            r1 = 32
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r4 = 0
            r1[r4] = r6
            int r3 = r3 + 5
            java.lang.Object[] r5 = r5.F(r3, r1, r7)
            D0.f r6 = new D0.f
            int r0 = r0 + r2
            r6.<init>(r5, r8, r0, r3)
            return r6
        L1f:
            java.lang.Object[] r5 = r5.F(r3, r6, r7)
            D0.f r6 = new D0.f
            int r0 = r0 + r2
            r6.<init>(r5, r8, r0, r3)
            return r6
    }

    public final java.lang.Object[] F(int r4, java.lang.Object[] r5, java.lang.Object[] r6) {
            r3 = this;
            int r0 = r3.d()
            int r0 = r0 + (-1)
            int r0 = D0.n.h(r0, r4)
            r1 = 32
            if (r5 == 0) goto L18
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r1)
            java.lang.String r1 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r5, r1)
            goto L1a
        L18:
            java.lang.Object[] r5 = new java.lang.Object[r1]
        L1a:
            r1 = 5
            if (r4 != r1) goto L20
            r5[r0] = r6
            return r5
        L20:
            r2 = r5[r0]
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            int r4 = r4 - r1
            java.lang.Object[] r3 = r3.F(r4, r2, r6)
            r5[r0] = r3
            return r5
    }

    public final java.lang.Object[] H(java.lang.Object[] r7, int r8, int r9, D0.e r10) {
            r6 = this;
            int r0 = D0.n.h(r9, r8)
            r1 = 31
            java.lang.String r2 = "copyOf(...)"
            r3 = 32
            if (r8 != 0) goto L26
            if (r0 != 0) goto L11
            java.lang.Object[] r6 = new java.lang.Object[r3]
            goto L18
        L11:
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r7, r3)
            kotlin.jvm.internal.l.f(r6, r2)
        L18:
            int r8 = r0 + 1
            p242la.C5335f0.g(r0, r8, r3, r7, r6)
            java.lang.Object r8 = r10.f2464a
            r6[r1] = r8
            r7 = r7[r0]
            r10.f2464a = r7
            return r6
        L26:
            r4 = r7[r1]
            if (r4 != 0) goto L34
            int r1 = r6.J()
            int r1 = r1 + (-1)
            int r1 = D0.n.h(r1, r8)
        L34:
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r7, r3)
            kotlin.jvm.internal.l.f(r7, r2)
            int r8 = r8 + (-5)
            int r2 = r0 + 1
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            if (r2 > r1) goto L56
        L43:
            r4 = r7[r1]
            kotlin.jvm.internal.l.e(r4, r3)
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            r5 = 0
            java.lang.Object[] r4 = r6.H(r4, r8, r5, r10)
            r7[r1] = r4
            if (r1 == r2) goto L56
            int r1 = r1 + (-1)
            goto L43
        L56:
            r1 = r7[r0]
            kotlin.jvm.internal.l.e(r1, r3)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            java.lang.Object[] r6 = r6.H(r1, r8, r9, r10)
            r7[r0] = r6
            return r7
    }

    public final D0.c I(java.lang.Object[] r7, int r8, int r9, int r10) {
            r6 = this;
            int r0 = r6.f2467c
            int r0 = r0 - r8
            r1 = 1
            r2 = 0
            java.lang.String r3 = "copyOf(...)"
            r4 = 32
            if (r0 != r1) goto L50
            if (r9 != 0) goto L1f
            int r6 = r7.length
            r8 = 33
            if (r6 != r8) goto L19
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r7, r4)
            kotlin.jvm.internal.l.f(r7, r3)
        L19:
            D0.l r6 = new D0.l
            r6.<init>(r7)
            return r6
        L1f:
            D0.e r6 = new D0.e
            r6.<init>(r2)
            int r10 = r8 + (-1)
            java.lang.Object[] r7 = D(r7, r9, r10, r6)
            kotlin.jvm.internal.l.d(r7)
            java.lang.Object r6 = r6.f2464a
            java.lang.String r10 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r6, r10)
            java.lang.Object[] r6 = (java.lang.Object[]) r6
            r0 = r7[r1]
            if (r0 != 0) goto L4a
            r0 = 0
            r7 = r7[r0]
            kotlin.jvm.internal.l.e(r7, r10)
            java.lang.Object[] r7 = (java.lang.Object[]) r7
            D0.f r10 = new D0.f
            int r9 = r9 + (-5)
            r10.<init>(r7, r6, r8, r9)
            return r10
        L4a:
            D0.f r10 = new D0.f
            r10.<init>(r7, r6, r8, r9)
            return r10
        L50:
            java.lang.Object[] r6 = r6.f2466b
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r6, r4)
            kotlin.jvm.internal.l.f(r4, r3)
            int r3 = r0 + (-1)
            if (r10 >= r3) goto L62
            int r5 = r10 + 1
            p242la.C5335f0.g(r10, r5, r0, r6, r4)
        L62:
            r4[r3] = r2
            D0.f r6 = new D0.f
            int r8 = r8 + r0
            int r8 = r8 - r1
            r6.<init>(r7, r4, r8, r9)
            return r6
    }

    public final int J() {
            r0 = this;
            int r0 = r0.f2467c
            int r0 = r0 + (-1)
            r0 = r0 & (-32)
            return r0
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
            r0 = this;
            int r0 = r0.f2467c
            return r0
    }

    @Override // D0.c
    public final D0.c e(int r4, E r5) {
            r3 = this;
            int r0 = r3.f2467c
            p423ue.a.e(r4, r0)
            if (r4 != r0) goto Lc
            D0.c r3 = r3.f(r5)
            return r3
        Lc:
            int r0 = r3.J()
            java.lang.Object[] r1 = r3.f2465a
            if (r4 < r0) goto L1a
            int r4 = r4 - r0
            D0.f r3 = r3.B(r4, r5, r1)
            return r3
        L1a:
            D0.e r0 = new D0.e
            r2 = 0
            r0.<init>(r2)
            int r2 = r3.f2468d
            java.lang.Object[] r4 = A(r1, r2, r4, r5, r0)
            java.lang.Object r5 = r0.f2464a
            r0 = 0
            D0.f r3 = r3.B(r0, r5, r4)
            return r3
    }

    @Override // D0.c
    public final D0.c f(E r6) {
            r5 = this;
            int r0 = r5.J()
            int r1 = r5.f2467c
            int r0 = r1 - r0
            r2 = 32
            java.lang.Object[] r3 = r5.f2465a
            java.lang.Object[] r4 = r5.f2466b
            if (r0 >= r2) goto L25
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r4, r2)
            java.lang.String r4 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r2, r4)
            r2[r0] = r6
            D0.f r6 = new D0.f
            int r1 = r1 + 1
            int r5 = r5.f2468d
            r6.<init>(r3, r2, r1, r5)
            return r6
        L25:
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r1 = 0
            r0[r1] = r6
            D0.f r5 = r5.E(r3, r4, r0)
            return r5
    }

    @Override // java.util.List
    public final E get(int r3) {
            r2 = this;
            int r0 = r2.d()
            p423ue.a.c(r3, r0)
            int r0 = r2.J()
            if (r0 > r3) goto L10
            java.lang.Object[] r2 = r2.f2466b
            goto L27
        L10:
            java.lang.Object[] r0 = r2.f2465a
            int r2 = r2.f2468d
        L14:
            if (r2 <= 0) goto L26
            int r1 = D0.n.h(r3, r2)
            r0 = r0[r1]
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r0, r1)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            int r2 = r2 + (-5)
            goto L14
        L26:
            r2 = r0
        L27:
            r3 = r3 & 31
            r2 = r2[r3]
            return r2
    }

    @Override // p042bi.AbstractC3139c, java.util.List
    public final java.util.ListIterator<E> listIterator(int r8) {
            r7 = this;
            int r0 = r7.f2467c
            p423ue.a.e(r8, r0)
            D0.i r1 = new D0.i
            int r0 = r7.f2468d
            int r0 = r0 / 5
            int r4 = r0 + 1
            java.lang.Object[] r5 = r7.f2465a
            java.lang.Object[] r6 = r7.f2466b
            int r3 = r7.f2467c
            r2 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
    }

    @Override // D0.c
    public final D0.h q() {
            r4 = this;
            D0.h r0 = new D0.h
            java.lang.Object[] r1 = r4.f2465a
            java.lang.Object[] r2 = r4.f2466b
            int r3 = r4.f2468d
            r0.<init>(r4, r1, r2, r3)
            return r0
    }

    @Override // D0.c
    public final D0.c s(D0.b r5) {
            r4 = this;
            D0.h r0 = new D0.h
            java.lang.Object[] r1 = r4.f2465a
            java.lang.Object[] r2 = r4.f2466b
            int r3 = r4.f2468d
            r0.<init>(r4, r1, r2, r3)
            r0.T(r5)
            D0.c r4 = r0.f()
            return r4
    }

    @Override // D0.c
    public final D0.c u(int r7) {
            r6 = this;
            int r0 = r6.f2467c
            p423ue.a.c(r7, r0)
            int r0 = r6.J()
            java.lang.Object[] r1 = r6.f2465a
            int r2 = r6.f2468d
            if (r7 < r0) goto L15
            int r7 = r7 - r0
            D0.c r6 = r6.I(r1, r0, r2, r7)
            return r6
        L15:
            D0.e r3 = new D0.e
            java.lang.Object[] r4 = r6.f2466b
            r5 = 0
            r4 = r4[r5]
            r3.<init>(r4)
            java.lang.Object[] r7 = r6.H(r1, r2, r7, r3)
            D0.c r6 = r6.I(r7, r0, r2, r5)
            return r6
    }

    @Override // D0.c
    public final D0.c y(int r5, E r6) {
            r4 = this;
            int r0 = r4.f2467c
            p423ue.a.c(r5, r0)
            int r1 = r4.J()
            java.lang.Object[] r2 = r4.f2465a
            java.lang.Object[] r3 = r4.f2466b
            int r4 = r4.f2468d
            if (r1 > r5) goto L26
            r1 = 32
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r3, r1)
            java.lang.String r3 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            r5 = r5 & 31
            r1[r5] = r6
            D0.f r5 = new D0.f
            r5.<init>(r2, r1, r0, r4)
            return r5
        L26:
            java.lang.Object[] r5 = K(r2, r4, r5, r6)
            D0.f r6 = new D0.f
            r6.<init>(r5, r3, r0, r4)
            return r6
    }
}
