package D0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h<E> extends p042bi.AbstractC3143g<E> implements java.util.Collection, p328pi.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public D0.c f2471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object[] f2472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Object[] f2473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bh.b f2475e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.Object[] f2476f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.Object[] f2477g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2478h;

    public h(D0.c r2, java.lang.Object[] r3, java.lang.Object[] r4, int r5) {
            r1 = this;
            r1.<init>()
            r1.f2471a = r2
            r1.f2472b = r3
            r1.f2473c = r4
            r1.f2474d = r5
            Bh.b r5 = new Bh.b
            r0 = 1
            r5.<init>(r0)
            r1.f2475e = r5
            r1.f2476f = r3
            r1.f2477g = r4
            int r2 = r2.d()
            r1.f2478h = r2
            return
    }

    public static void g(java.lang.Object[] r2, int r3, java.util.Iterator r4) {
        L0:
            r0 = 32
            if (r3 >= r0) goto L14
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L14
            int r0 = r3 + 1
            java.lang.Object r1 = r4.next()
            r2[r3] = r1
            r3 = r0
            goto L0
        L14:
            return
    }

    public final boolean A(java.lang.Object[] r3) {
            r2 = this;
            int r0 = r3.length
            r1 = 33
            if (r0 != r1) goto Lf
            r0 = 32
            r3 = r3[r0]
            Bh.b r2 = r2.f2475e
            if (r3 != r2) goto Lf
            r2 = 1
            return r2
        Lf:
            r2 = 0
            return r2
    }

    public final D0.a B(int r4) {
            r3 = this;
            java.lang.Object[] r0 = r3.f2476f
            if (r0 == 0) goto L1f
            int r1 = r3.W()
            int r1 = r1 >> 5
            p423ue.a.e(r4, r1)
            int r3 = r3.f2474d
            if (r3 != 0) goto L17
            D0.k r3 = new D0.k
            r3.<init>(r0, r4)
            return r3
        L17:
            int r3 = r3 / 5
            D0.m r2 = new D0.m
            r2.<init>(r0, r4, r1, r3)
            return r2
        L1f:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "Invalid root"
            r3.<init>(r4)
            throw r3
    }

    public final java.lang.Object[] D(java.lang.Object[] r4) {
            r3 = this;
            if (r4 != 0) goto L7
            java.lang.Object[] r3 = r3.F()
            return r3
        L7:
            boolean r0 = r3.A(r4)
            if (r0 == 0) goto Le
            return r4
        Le:
            java.lang.Object[] r3 = r3.F()
            int r0 = r4.length
            r1 = 32
            if (r0 <= r1) goto L18
            r0 = r1
        L18:
            r1 = 6
            r2 = 0
            p242la.C5335f0.l(r2, r0, r1, r4, r3)
            return r3
    }

    public final java.lang.Object[] E(int r3, java.lang.Object[] r4) {
            r2 = this;
            boolean r0 = r2.A(r4)
            r1 = 0
            if (r0 == 0) goto Ld
            int r2 = 32 - r3
            p242la.C5335f0.g(r3, r1, r2, r4, r4)
            return r4
        Ld:
            java.lang.Object[] r2 = r2.F()
            int r0 = 32 - r3
            p242la.C5335f0.g(r3, r1, r0, r4, r2)
            return r2
    }

    public final java.lang.Object[] F() {
            r2 = this;
            r0 = 33
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 32
            Bh.b r2 = r2.f2475e
            r0[r1] = r2
            return r0
    }

    public final java.lang.Object[] H(java.lang.Object r3) {
            r2 = this;
            r0 = 33
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r0[r1] = r3
            r3 = 32
            Bh.b r2 = r2.f2475e
            r0[r3] = r2
            return r0
    }

    public final java.lang.Object[] I(java.lang.Object[] r4, int r5, int r6) {
            r3 = this;
            if (r6 < 0) goto L3
            goto L8
        L3:
            java.lang.String r0 = "shift should be positive"
            p506z0.K0.a(r0)
        L8:
            if (r6 != 0) goto Lb
            return r4
        Lb:
            int r0 = D0.n.h(r5, r6)
            r1 = r4[r0]
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r1, r2)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            int r6 = r6 + (-5)
            java.lang.Object[] r5 = r3.I(r1, r5, r6)
            r6 = 31
            if (r0 >= r6) goto L3d
            int r6 = r0 + 1
            r1 = r4[r6]
            if (r1 == 0) goto L3d
            boolean r1 = r3.A(r4)
            if (r1 == 0) goto L34
            r1 = 32
            r2 = 0
            java.util.Arrays.fill(r4, r6, r1, r2)
        L34:
            java.lang.Object[] r1 = r3.F()
            r2 = 0
            p242la.C5335f0.g(r2, r2, r6, r4, r1)
            r4 = r1
        L3d:
            r6 = r4[r0]
            if (r5 == r6) goto L48
            java.lang.Object[] r3 = r3.D(r4)
            r3[r0] = r5
            return r3
        L48:
            return r4
    }

    public final java.lang.Object[] J(java.lang.Object[] r6, int r7, int r8, D0.e r9) {
            r5 = this;
            int r0 = r8 + (-1)
            int r0 = D0.n.h(r0, r7)
            r1 = 0
            r2 = 5
            if (r7 != r2) goto L10
            r7 = r6[r0]
            r9.f2464a = r7
            r7 = r1
            goto L1e
        L10:
            r3 = r6[r0]
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r3, r4)
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            int r7 = r7 - r2
            java.lang.Object[] r7 = r5.J(r3, r7, r8, r9)
        L1e:
            if (r7 != 0) goto L23
            if (r0 != 0) goto L23
            return r1
        L23:
            java.lang.Object[] r5 = r5.D(r6)
            r5[r0] = r7
            return r5
    }

    public final void K(java.lang.Object[] r4, int r5, int r6) {
            r3 = this;
            r0 = 0
            r1 = 0
            if (r6 != 0) goto L11
            r3.f2476f = r1
            if (r4 != 0) goto La
            java.lang.Object[] r4 = new java.lang.Object[r0]
        La:
            r3.f2477g = r4
            r3.f2478h = r5
            r3.f2474d = r6
            return
        L11:
            D0.e r2 = new D0.e
            r2.<init>(r1)
            kotlin.jvm.internal.l.d(r4)
            java.lang.Object[] r4 = r3.J(r4, r6, r5, r2)
            kotlin.jvm.internal.l.d(r4)
            java.lang.Object r1 = r2.f2464a
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r1, r2)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            r3.f2477g = r1
            r3.f2478h = r5
            r5 = 1
            r5 = r4[r5]
            if (r5 != 0) goto L3d
            r4 = r4[r0]
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            r3.f2476f = r4
            int r6 = r6 + (-5)
            r3.f2474d = r6
            return
        L3d:
            r3.f2476f = r4
            r3.f2474d = r6
            return
    }

    public final java.lang.Object[] L(java.lang.Object[] r5, int r6, int r7, java.util.Iterator<java.lang.Object[]> r8) {
            r4 = this;
            boolean r0 = r8.hasNext()
            if (r0 != 0) goto Lb
            java.lang.String r0 = "invalid buffersIterator"
            p506z0.K0.a(r0)
        Lb:
            r0 = 0
            r1 = 1
            if (r7 < 0) goto L11
            r2 = r1
            goto L12
        L11:
            r2 = r0
        L12:
            if (r2 != 0) goto L19
            java.lang.String r2 = "negative shift"
            p506z0.K0.a(r2)
        L19:
            if (r7 != 0) goto L22
            java.lang.Object r4 = r8.next()
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            return r4
        L22:
            java.lang.Object[] r5 = r4.D(r5)
            int r2 = D0.n.h(r6, r7)
            r3 = r5[r2]
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            int r7 = r7 + (-5)
            java.lang.Object[] r6 = r4.L(r3, r6, r7, r8)
            r5[r2] = r6
        L36:
            int r2 = r2 + r1
            r6 = 32
            if (r2 >= r6) goto L4c
            boolean r6 = r8.hasNext()
            if (r6 == 0) goto L4c
            r6 = r5[r2]
            java.lang.Object[] r6 = (java.lang.Object[]) r6
            java.lang.Object[] r6 = r4.L(r6, r0, r7, r8)
            r5[r2] = r6
            goto L36
        L4c:
            return r5
    }

    public final java.lang.Object[] M(java.lang.Object[] r5, int r6, java.lang.Object[][] r7) {
            r4 = this;
            kotlin.jvm.internal.b r7 = D1.c.s(r7)
            int r0 = r6 >> 5
            int r1 = r4.f2474d
            r2 = 1
            int r3 = r2 << r1
            if (r0 >= r3) goto L12
            java.lang.Object[] r5 = r4.L(r5, r6, r1, r7)
            goto L16
        L12:
            java.lang.Object[] r5 = r4.D(r5)
        L16:
            boolean r6 = r7.hasNext()
            if (r6 == 0) goto L2e
            int r6 = r4.f2474d
            int r6 = r6 + 5
            r4.f2474d = r6
            java.lang.Object[] r5 = r4.H(r5)
            int r6 = r4.f2474d
            int r0 = r2 << r6
            r4.L(r5, r0, r6, r7)
            goto L16
        L2e:
            return r5
    }

    public final void N(java.lang.Object[] r6, java.lang.Object[] r7, java.lang.Object[] r8) {
            r5 = this;
            int r0 = r5.f2478h
            int r1 = r0 >> 5
            int r2 = r5.f2474d
            r3 = 1
            int r4 = r3 << r2
            if (r1 <= r4) goto L27
            java.lang.Object[] r6 = r5.H(r6)
            int r0 = r5.f2474d
            int r0 = r0 + 5
            java.lang.Object[] r6 = r5.O(r0, r6, r7)
            r5.f2476f = r6
            r5.f2477g = r8
            int r6 = r5.f2474d
            int r6 = r6 + 5
            r5.f2474d = r6
            int r6 = r5.f2478h
            int r6 = r6 + r3
            r5.f2478h = r6
            return
        L27:
            if (r6 != 0) goto L31
            r5.f2476f = r7
            r5.f2477g = r8
            int r0 = r0 + r3
            r5.f2478h = r0
            return
        L31:
            java.lang.Object[] r6 = r5.O(r2, r6, r7)
            r5.f2476f = r6
            r5.f2477g = r8
            int r6 = r5.f2478h
            int r6 = r6 + r3
            r5.f2478h = r6
            return
    }

    public final java.lang.Object[] O(int r4, java.lang.Object[] r5, java.lang.Object[] r6) {
            r3 = this;
            int r0 = r3.d()
            int r0 = r0 + (-1)
            int r0 = D0.n.h(r0, r4)
            java.lang.Object[] r5 = r3.D(r5)
            r1 = 5
            if (r4 != r1) goto L14
            r5[r0] = r6
            return r5
        L14:
            r2 = r5[r0]
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            int r4 = r4 - r1
            java.lang.Object[] r3 = r3.O(r4, r2, r6)
            r5[r0] = r3
            return r5
    }

    public final int P(p308oi.l r7, java.lang.Object[] r8, int r9, int r10, D0.e r11, java.util.ArrayList r12, java.util.ArrayList r13) {
            r6 = this;
            boolean r0 = r6.A(r8)
            if (r0 == 0) goto L9
            r12.add(r8)
        L9:
            java.lang.Object r0 = r11.f2464a
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r0, r1)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            r1 = 0
            r3 = r0
            r2 = r1
        L15:
            if (r2 >= r9) goto L4b
            r4 = r8[r2]
            java.lang.Object r5 = r7.invoke(r4)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L48
            r5 = 32
            if (r10 != r5) goto L43
            boolean r10 = r12.isEmpty()
            if (r10 != 0) goto L3d
            int r10 = r12.size()
            int r10 = r10 + (-1)
            java.lang.Object r10 = r12.remove(r10)
            java.lang.Object[] r10 = (java.lang.Object[]) r10
        L3b:
            r3 = r10
            goto L42
        L3d:
            java.lang.Object[] r10 = r6.F()
            goto L3b
        L42:
            r10 = r1
        L43:
            int r5 = r10 + 1
            r3[r10] = r4
            r10 = r5
        L48:
            int r2 = r2 + 1
            goto L15
        L4b:
            r11.f2464a = r3
            if (r0 == r3) goto L52
            r13.add(r0)
        L52:
            return r10
    }

    public final int Q(p308oi.l<? super E, java.lang.Boolean> r7, java.lang.Object[] r8, int r9, D0.e r10) {
            r6 = this;
            r0 = 0
            r2 = r8
            r3 = r9
            r1 = r0
        L4:
            if (r0 >= r9) goto L27
            r4 = r8[r0]
            java.lang.Object r5 = r7.invoke(r4)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L1d
            if (r1 != 0) goto L24
            java.lang.Object[] r2 = r6.D(r8)
            r1 = 1
            r3 = r0
            goto L24
        L1d:
            if (r1 == 0) goto L24
            int r5 = r3 + 1
            r2[r3] = r4
            r3 = r5
        L24:
            int r0 = r0 + 1
            goto L4
        L27:
            r10.f2464a = r2
            return r3
    }

    public final int R(p308oi.l<? super E, java.lang.Boolean> r2, int r3, D0.e r4) {
            r1 = this;
            java.lang.Object[] r0 = r1.f2477g
            int r2 = r1.Q(r2, r0, r3, r4)
            if (r2 != r3) goto L9
            return r3
        L9:
            java.lang.Object r4 = r4.f2464a
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r4, r0)
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            r0 = 0
            java.util.Arrays.fill(r4, r2, r3, r0)
            r1.f2477g = r4
            int r4 = r1.f2478h
            int r3 = r3 - r2
            int r4 = r4 - r3
            r1.f2478h = r4
            return r2
    }

    public final boolean T(p308oi.l<? super E, java.lang.Boolean> r16) {
            r15 = this;
            r1 = r16
            int r8 = r15.Z()
            D0.e r5 = new D0.e
            r9 = 0
            r5.<init>(r9)
            java.lang.Object[] r0 = r15.f2476f
            r10 = 1
            r11 = 0
            if (r0 != 0) goto L1b
            int r0 = r15.R(r1, r8, r5)
            if (r0 == r8) goto Ld5
        L18:
            r11 = r10
            goto Ld5
        L1b:
            D0.a r12 = r15.B(r11)
            r13 = 32
            r0 = r13
        L22:
            if (r0 != r13) goto L35
            boolean r2 = r12.hasNext()
            if (r2 == 0) goto L35
            java.lang.Object r0 = r12.next()
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            int r0 = r15.Q(r1, r0, r13, r5)
            goto L22
        L35:
            if (r0 != r13) goto L49
            int r0 = r15.R(r1, r8, r5)
            if (r0 != 0) goto L46
            java.lang.Object[] r1 = r15.f2476f
            int r2 = r15.f2478h
            int r3 = r15.f2474d
            r15.K(r1, r2, r3)
        L46:
            if (r0 == r8) goto Ld5
            goto L18
        L49:
            int r2 = r12.f2459a
            int r2 = r2 - r10
            int r14 = r2 << 5
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r4 = r0
        L59:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L70
            java.lang.Object r0 = r12.next()
            r2 = r0
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r3 = 32
            r0 = r15
            int r4 = r0.P(r1, r2, r3, r4, r5, r6, r7)
            r1 = r16
            goto L59
        L70:
            java.lang.Object[] r2 = r15.f2477g
            r0 = r15
            r1 = r16
            r3 = r8
            int r1 = r0.P(r1, r2, r3, r4, r5, r6, r7)
            java.lang.Object r2 = r5.f2464a
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r2, r3)
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            java.util.Arrays.fill(r2, r1, r13, r9)
            boolean r4 = r7.isEmpty()
            if (r4 == 0) goto L92
            java.lang.Object[] r4 = r15.f2476f
            kotlin.jvm.internal.l.d(r4)
            goto L9e
        L92:
            java.lang.Object[] r4 = r15.f2476f
            int r5 = r15.f2474d
            java.util.Iterator r6 = r7.iterator()
            java.lang.Object[] r4 = r15.L(r4, r14, r5, r6)
        L9e:
            int r5 = r7.size()
            int r5 = r5 << 5
            int r14 = r14 + r5
            r5 = r14 & 31
            if (r5 != 0) goto Laa
            goto Laf
        Laa:
            java.lang.String r5 = "invalid size"
            p506z0.K0.a(r5)
        Laf:
            if (r14 != 0) goto Lb4
            r15.f2474d = r11
            goto Lcc
        Lb4:
            int r5 = r14 + (-1)
        Lb6:
            int r6 = r15.f2474d
            int r7 = r5 >> r6
            if (r7 != 0) goto Lc8
            int r6 = r6 + (-5)
            r15.f2474d = r6
            r4 = r4[r11]
            kotlin.jvm.internal.l.e(r4, r3)
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            goto Lb6
        Lc8:
            java.lang.Object[] r9 = r15.I(r4, r5, r6)
        Lcc:
            r15.f2476f = r9
            r15.f2477g = r2
            int r14 = r14 + r1
            r15.f2478h = r14
            goto L18
        Ld5:
            if (r11 == 0) goto Ldc
            int r1 = r15.modCount
            int r1 = r1 + r10
            r15.modCount = r1
        Ldc:
            return r11
    }

    public final java.lang.Object[] U(java.lang.Object[] r7, int r8, int r9, D0.e r10) {
            r6 = this;
            int r0 = D0.n.h(r9, r8)
            r1 = 31
            if (r8 != 0) goto L1c
            r8 = r7[r0]
            java.lang.Object[] r6 = r6.D(r7)
            int r9 = r0 + 1
            r2 = 32
            p242la.C5335f0.g(r0, r9, r2, r7, r6)
            java.lang.Object r7 = r10.f2464a
            r6[r1] = r7
            r10.f2464a = r8
            return r6
        L1c:
            r2 = r7[r1]
            if (r2 != 0) goto L2a
            int r1 = r6.W()
            int r1 = r1 + (-1)
            int r1 = D0.n.h(r1, r8)
        L2a:
            java.lang.Object[] r7 = r6.D(r7)
            int r8 = r8 + (-5)
            int r2 = r0 + 1
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            if (r2 > r1) goto L49
        L36:
            r4 = r7[r1]
            kotlin.jvm.internal.l.e(r4, r3)
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            r5 = 0
            java.lang.Object[] r4 = r6.U(r4, r8, r5, r10)
            r7[r1] = r4
            if (r1 == r2) goto L49
            int r1 = r1 + (-1)
            goto L36
        L49:
            r1 = r7[r0]
            kotlin.jvm.internal.l.e(r1, r3)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            java.lang.Object[] r6 = r6.U(r1, r8, r9, r10)
            r7[r0] = r6
            return r7
    }

    public final java.lang.Object V(java.lang.Object[] r7, int r8, int r9, int r10) {
            r6 = this;
            int r0 = r6.f2478h
            int r0 = r0 - r8
            r1 = 1
            if (r0 != r1) goto Lf
            java.lang.Object[] r10 = r6.f2477g
            r0 = 0
            r10 = r10[r0]
            r6.K(r7, r8, r9)
            return r10
        Lf:
            java.lang.Object[] r2 = r6.f2477g
            r3 = r2[r10]
            java.lang.Object[] r4 = r6.D(r2)
            int r5 = r10 + 1
            p242la.C5335f0.g(r10, r5, r0, r2, r4)
            int r10 = r0 + (-1)
            r2 = 0
            r4[r10] = r2
            r6.f2476f = r7
            r6.f2477g = r4
            int r8 = r8 + r0
            int r8 = r8 - r1
            r6.f2478h = r8
            r6.f2474d = r9
            return r3
    }

    public final int W() {
            r1 = this;
            int r1 = r1.f2478h
            r0 = 32
            if (r1 > r0) goto L8
            r1 = 0
            return r1
        L8:
            int r1 = r1 + (-1)
            r1 = r1 & (-32)
            return r1
    }

    public final java.lang.Object[] X(java.lang.Object[] r10, int r11, int r12, E r13, D0.e r14) {
            r9 = this;
            int r0 = D0.n.h(r12, r11)
            java.lang.Object[] r1 = r9.D(r10)
            if (r11 != 0) goto L19
            if (r1 == r10) goto L12
            int r10 = r9.modCount
            int r10 = r10 + 1
            r9.modCount = r10
        L12:
            r9 = r1[r0]
            r14.f2464a = r9
            r1[r0] = r13
            return r1
        L19:
            r10 = r1[r0]
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r10, r2)
            r4 = r10
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            int r5 = r11 + (-5)
            r3 = r9
            r6 = r12
            r7 = r13
            r8 = r14
            java.lang.Object[] r9 = r3.X(r4, r5, r6, r7, r8)
            r1[r0] = r9
            return r1
    }

    public final void Y(java.util.Collection<? extends E> r6, int r7, java.lang.Object[] r8, int r9, java.lang.Object[][] r10, int r11, java.lang.Object[] r12) {
            r5 = this;
            r0 = 1
            if (r11 < r0) goto L4
            goto L9
        L4:
            java.lang.String r1 = "requires at least one nullBuffer"
            p506z0.K0.a(r1)
        L9:
            java.lang.Object[] r8 = r5.D(r8)
            r1 = 0
            r10[r1] = r8
            r2 = r7 & 31
            int r3 = r6.size()
            int r3 = r3 + r7
            int r3 = r3 - r0
            r7 = r3 & 31
            int r3 = r9 - r2
            int r3 = r3 + r7
            r4 = 32
            if (r3 >= r4) goto L26
            int r7 = r7 + r0
            p242la.C5335f0.g(r7, r2, r9, r8, r12)
            goto L3e
        L26:
            int r3 = r3 + (-31)
            if (r11 != r0) goto L2c
            r4 = r8
            goto L34
        L2c:
            java.lang.Object[] r4 = r5.F()
            int r11 = r11 + (-1)
            r10[r11] = r4
        L34:
            int r3 = r9 - r3
            p242la.C5335f0.g(r1, r3, r9, r8, r12)
            int r7 = r7 + r0
            p242la.C5335f0.g(r7, r2, r3, r8, r4)
            r12 = r4
        L3e:
            java.util.Iterator r6 = r6.iterator()
            g(r8, r2, r6)
        L45:
            if (r0 >= r11) goto L53
            java.lang.Object[] r7 = r5.F()
            g(r7, r1, r6)
            r10[r0] = r7
            int r0 = r0 + 1
            goto L45
        L53:
            g(r12, r1, r6)
            return
    }

    public final int Z() {
            r1 = this;
            int r1 = r1.f2478h
            r0 = 32
            if (r1 > r0) goto L7
            return r1
        L7:
            int r0 = r1 + (-1)
            r0 = r0 & (-32)
            int r1 = r1 - r0
            return r1
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r9, E r10) {
            r8 = this;
            int r0 = r8.d()
            p423ue.a.e(r9, r0)
            int r0 = r8.d()
            if (r9 != r0) goto L11
            r8.add(r10)
            return
        L11:
            int r0 = r8.modCount
            int r0 = r0 + 1
            r8.modCount = r0
            int r0 = r8.W()
            if (r9 < r0) goto L24
            java.lang.Object[] r1 = r8.f2476f
            int r9 = r9 - r0
            r8.y(r9, r10, r1)
            return
        L24:
            D0.e r7 = new D0.e
            r0 = 0
            r7.<init>(r0)
            java.lang.Object[] r3 = r8.f2476f
            kotlin.jvm.internal.l.d(r3)
            int r4 = r8.f2474d
            r2 = r8
            r5 = r9
            r6 = r10
            java.lang.Object[] r8 = r2.u(r3, r4, r5, r6, r7)
            java.lang.Object r9 = r7.f2464a
            r10 = 0
            r2.y(r10, r9, r8)
            return
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E r4) {
            r3 = this;
            int r0 = r3.modCount
            r1 = 1
            int r0 = r0 + r1
            r3.modCount = r0
            int r0 = r3.Z()
            r2 = 32
            if (r0 >= r2) goto L20
            java.lang.Object[] r2 = r3.f2477g
            java.lang.Object[] r2 = r3.D(r2)
            r2[r0] = r4
            r3.f2477g = r2
            int r4 = r3.d()
            int r4 = r4 + r1
            r3.f2478h = r4
            goto L2b
        L20:
            java.lang.Object[] r4 = r3.H(r4)
            java.lang.Object[] r0 = r3.f2476f
            java.lang.Object[] r2 = r3.f2477g
            r3.N(r0, r2, r4)
        L2b:
            return r1
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int r14, java.util.Collection<? extends E> r15) {
            r13 = this;
            int r0 = r13.f2478h
            p423ue.a.e(r14, r0)
            int r0 = r13.f2478h
            if (r14 != r0) goto Le
            boolean r13 = r13.addAll(r15)
            return r13
        Le:
            boolean r0 = r15.isEmpty()
            r1 = 0
            if (r0 == 0) goto L16
            return r1
        L16:
            int r0 = r13.modCount
            r2 = 1
            int r0 = r0 + r2
            r13.modCount = r0
            int r0 = r14 >> 5
            int r0 = r0 << 5
            int r3 = r13.f2478h
            int r3 = r3 - r0
            int r4 = r15.size()
            int r4 = r4 + r3
            int r4 = r4 - r2
            r3 = 32
            int r10 = r4 / 32
            if (r10 != 0) goto L5a
            r0 = r14 & 31
            int r1 = r15.size()
            int r1 = r1 + r14
            int r1 = r1 - r2
            r14 = r1 & 31
            java.lang.Object[] r1 = r13.f2477g
            java.lang.Object[] r3 = r13.D(r1)
            int r14 = r14 + r2
            int r4 = r13.Z()
            p242la.C5335f0.g(r14, r0, r4, r1, r3)
            java.util.Iterator r14 = r15.iterator()
            g(r3, r0, r14)
            r13.f2477g = r3
            int r14 = r13.f2478h
            int r15 = r15.size()
            int r15 = r15 + r14
            r13.f2478h = r15
            return r2
        L5a:
            java.lang.Object[][] r7 = new java.lang.Object[r10][]
            int r9 = r13.Z()
            int r4 = r13.f2478h
            int r5 = r15.size()
            int r5 = r5 + r4
            if (r5 > r3) goto L6a
            goto L6f
        L6a:
            int r4 = r5 + (-1)
            r4 = r4 & (-32)
            int r5 = r5 - r4
        L6f:
            int r4 = r13.W()
            if (r14 < r4) goto L85
            java.lang.Object[] r12 = r13.F()
            java.lang.Object[] r8 = r13.f2477g
            r5 = r13
            r6 = r15
            r11 = r10
            r10 = r7
            r7 = r14
            r5.Y(r6, r7, r8, r9, r10, r11, r12)
            r7 = r10
            goto Lb7
        L85:
            r6 = r15
            if (r5 <= r9) goto L99
            int r8 = r5 - r9
            java.lang.Object[] r15 = r13.f2477g
            java.lang.Object[] r11 = r13.E(r8, r15)
            r5 = r13
            r9 = r7
            r7 = r14
            r5.s(r6, r7, r8, r9, r10, r11)
            r7 = r9
            r12 = r11
            goto Lb7
        L99:
            java.lang.Object[] r15 = r13.f2477g
            java.lang.Object[] r12 = r13.F()
            int r4 = r9 - r5
            p242la.C5335f0.g(r1, r4, r9, r15, r12)
            int r3 = r3 - r4
            java.lang.Object[] r15 = r13.f2477g
            java.lang.Object[] r9 = r13.E(r3, r15)
            int r8 = r10 + (-1)
            r7[r8] = r9
            r5 = r14
            r4 = r6
            r6 = r3
            r3 = r13
            r3.s(r4, r5, r6, r7, r8, r9)
            r6 = r4
        Lb7:
            java.lang.Object[] r14 = r13.f2476f
            java.lang.Object[] r14 = r13.M(r14, r0, r7)
            r13.f2476f = r14
            r13.f2477g = r12
            int r14 = r13.f2478h
            int r15 = r6.size()
            int r15 = r15 + r14
            r13.f2478h = r15
            return r2
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(java.util.Collection<? extends E> r8) {
            r7 = this;
            boolean r0 = r8.isEmpty()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            int r0 = r7.modCount
            r2 = 1
            int r0 = r0 + r2
            r7.modCount = r0
            int r0 = r7.Z()
            java.util.Iterator r3 = r8.iterator()
            int r4 = 32 - r0
            int r5 = r8.size()
            if (r4 < r5) goto L33
            java.lang.Object[] r1 = r7.f2477g
            java.lang.Object[] r1 = r7.D(r1)
            g(r1, r0, r3)
            r7.f2477g = r1
            int r0 = r7.f2478h
            int r8 = r8.size()
            int r8 = r8 + r0
            r7.f2478h = r8
            return r2
        L33:
            int r4 = r8.size()
            int r4 = r4 + r0
            int r4 = r4 - r2
            int r4 = r4 / 32
            java.lang.Object[][] r5 = new java.lang.Object[r4][]
            java.lang.Object[] r6 = r7.f2477g
            java.lang.Object[] r6 = r7.D(r6)
            g(r6, r0, r3)
            r5[r1] = r6
            r0 = r2
        L49:
            if (r0 >= r4) goto L57
            java.lang.Object[] r6 = r7.F()
            g(r6, r1, r3)
            r5[r0] = r6
            int r0 = r0 + 1
            goto L49
        L57:
            java.lang.Object[] r0 = r7.f2476f
            int r4 = r7.W()
            java.lang.Object[] r0 = r7.M(r0, r4, r5)
            r7.f2476f = r0
            java.lang.Object[] r0 = r7.F()
            g(r0, r1, r3)
            r7.f2477g = r0
            int r0 = r7.f2478h
            int r8 = r8.size()
            int r8 = r8 + r0
            r7.f2478h = r8
            return r2
    }

    @Override // p042bi.AbstractC3143g
    public final int d() {
            r0 = this;
            int r0 = r0.f2478h
            return r0
    }

    @Override // p042bi.AbstractC3143g
    public final E e(int r6) {
            r5 = this;
            int r0 = r5.d()
            p423ue.a.c(r6, r0)
            int r0 = r5.modCount
            int r0 = r0 + 1
            r5.modCount = r0
            int r0 = r5.W()
            if (r6 < r0) goto L1d
            java.lang.Object[] r1 = r5.f2476f
            int r2 = r5.f2474d
            int r6 = r6 - r0
            java.lang.Object r5 = r5.V(r1, r0, r2, r6)
            return r5
        L1d:
            D0.e r1 = new D0.e
            java.lang.Object[] r2 = r5.f2477g
            r3 = 0
            r2 = r2[r3]
            r1.<init>(r2)
            java.lang.Object[] r2 = r5.f2476f
            kotlin.jvm.internal.l.d(r2)
            int r4 = r5.f2474d
            java.lang.Object[] r6 = r5.U(r2, r4, r6, r1)
            int r2 = r5.f2474d
            r5.V(r6, r0, r2, r3)
            java.lang.Object r5 = r1.f2464a
            return r5
    }

    public final D0.c f() {
            r5 = this;
            java.lang.Object[] r0 = r5.f2476f
            java.lang.Object[] r1 = r5.f2472b
            if (r0 != r1) goto Lf
            java.lang.Object[] r1 = r5.f2477g
            java.lang.Object[] r2 = r5.f2473c
            if (r1 != r2) goto Lf
            D0.c r0 = r5.f2471a
            goto L40
        Lf:
            Bh.b r1 = new Bh.b
            r2 = 1
            r1.<init>(r2)
            r5.f2475e = r1
            r5.f2472b = r0
            java.lang.Object[] r1 = r5.f2477g
            r5.f2473c = r1
            if (r0 != 0) goto L36
            int r0 = r1.length
            if (r0 != 0) goto L25
            D0.l r0 = D0.l.f2486b
            goto L40
        L25:
            D0.l r0 = new D0.l
            int r2 = r5.f2478h
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r2)
            java.lang.String r2 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r0.<init>(r1)
            goto L40
        L36:
            D0.f r2 = new D0.f
            int r3 = r5.f2478h
            int r4 = r5.f2474d
            r2.<init>(r0, r1, r3, r4)
            r0 = r2
        L40:
            r5.f2471a = r0
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int r3) {
            r2 = this;
            int r0 = r2.d()
            p423ue.a.c(r3, r0)
            int r0 = r2.W()
            if (r0 > r3) goto L10
            java.lang.Object[] r2 = r2.f2477g
            goto L2a
        L10:
            java.lang.Object[] r0 = r2.f2476f
            kotlin.jvm.internal.l.d(r0)
            int r2 = r2.f2474d
        L17:
            if (r2 <= 0) goto L29
            int r1 = D0.n.h(r3, r2)
            r0 = r0[r1]
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r0, r1)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            int r2 = r2 + (-5)
            goto L17
        L29:
            r2 = r0
        L2a:
            r3 = r3 & 31
            r2 = r2[r3]
            return r2
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final java.util.Iterator<E> iterator() {
            r1 = this;
            r0 = 0
            java.util.ListIterator r1 = r1.listIterator(r0)
            return r1
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.util.ListIterator<E> listIterator() {
            r1 = this;
            r0 = 0
            java.util.ListIterator r1 = r1.listIterator(r0)
            return r1
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.util.ListIterator<E> listIterator(int r2) {
            r1 = this;
            int r0 = r1.f2478h
            p423ue.a.e(r2, r0)
            D0.j r0 = new D0.j
            r0.<init>(r1, r2)
            return r0
    }

    public final int q() {
            r0 = this;
            int r0 = r0.modCount
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(java.util.Collection<?> r3) {
            r2 = this;
            D0.g r0 = new D0.g
            r1 = 0
            r0.<init>(r3, r1)
            boolean r2 = r2.T(r0)
            return r2
    }

    public final void s(java.util.Collection<? extends E> r10, int r11, int r12, java.lang.Object[][] r13, int r14, java.lang.Object[] r15) {
            r9 = this;
            java.lang.Object[] r0 = r9.f2476f
            if (r0 == 0) goto L53
            int r0 = r11 >> 5
            int r1 = r9.W()
            int r1 = r1 >> 5
            D0.a r1 = r9.B(r1)
            r3 = r14
            r2 = r15
        L12:
            int r4 = r1.f2459a
            int r4 = r4 + (-1)
            if (r4 == r0) goto L2f
            java.lang.Object r4 = r1.previous()
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            int r5 = 32 - r12
            r6 = 0
            r7 = 32
            p242la.C5335f0.g(r6, r5, r7, r4, r2)
            java.lang.Object[] r2 = r9.E(r12, r4)
            int r3 = r3 + (-1)
            r13[r3] = r2
            goto L12
        L2f:
            java.lang.Object r12 = r1.previous()
            r4 = r12
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            int r12 = r9.W()
            int r12 = r12 >> 5
            int r12 = r12 + (-1)
            int r12 = r12 - r0
            int r7 = r14 - r12
            if (r7 >= r14) goto L48
            r15 = r13[r7]
            kotlin.jvm.internal.l.d(r15)
        L48:
            r8 = r15
            r5 = 32
            r1 = r9
            r2 = r10
            r3 = r11
            r6 = r13
            r1.Y(r2, r3, r4, r5, r6, r7, r8)
            return
        L53:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "root is null"
            r9.<init>(r10)
            throw r9
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int r9, E r10) {
            r8 = this;
            int r0 = r8.d()
            p423ue.a.c(r9, r0)
            int r0 = r8.W()
            if (r0 > r9) goto L26
            java.lang.Object[] r0 = r8.f2477g
            java.lang.Object[] r0 = r8.D(r0)
            java.lang.Object[] r1 = r8.f2477g
            if (r0 == r1) goto L1d
            int r1 = r8.modCount
            int r1 = r1 + 1
            r8.modCount = r1
        L1d:
            r9 = r9 & 31
            r1 = r0[r9]
            r0[r9] = r10
            r8.f2477g = r0
            return r1
        L26:
            D0.e r7 = new D0.e
            r0 = 0
            r7.<init>(r0)
            java.lang.Object[] r3 = r8.f2476f
            kotlin.jvm.internal.l.d(r3)
            int r4 = r8.f2474d
            r2 = r8
            r5 = r9
            r6 = r10
            java.lang.Object[] r8 = r2.X(r3, r4, r5, r6, r7)
            r2.f2476f = r8
            java.lang.Object r8 = r7.f2464a
            return r8
    }

    public final java.lang.Object[] u(java.lang.Object[] r8, int r9, int r10, java.lang.Object r11, D0.e r12) {
            r7 = this;
            int r0 = D0.n.h(r10, r9)
            if (r9 != 0) goto L18
            r9 = 31
            r10 = r8[r9]
            r12.f2464a = r10
            java.lang.Object[] r7 = r7.D(r8)
            int r10 = r0 + 1
            p242la.C5335f0.g(r10, r0, r9, r8, r7)
            r7[r0] = r11
            return r7
        L18:
            java.lang.Object[] r8 = r7.D(r8)
            int r3 = r9 + (-5)
            r9 = r8[r0]
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r9, r1)
            r2 = r9
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r1 = r7
            r4 = r10
            r5 = r11
            r6 = r12
            java.lang.Object[] r7 = r1.u(r2, r3, r4, r5, r6)
            r8[r0] = r7
        L32:
            int r0 = r0 + 1
            r7 = 32
            if (r0 >= r7) goto L49
            r7 = r8[r0]
            if (r7 == 0) goto L49
            r2 = r7
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            java.lang.Object r5 = r6.f2464a
            r4 = 0
            java.lang.Object[] r7 = r1.u(r2, r3, r4, r5, r6)
            r8[r0] = r7
            goto L32
        L49:
            return r8
    }

    public final void y(int r6, java.lang.Object r7, java.lang.Object[] r8) {
            r5 = this;
            int r0 = r5.Z()
            java.lang.Object[] r1 = r5.f2477g
            java.lang.Object[] r1 = r5.D(r1)
            r2 = 32
            if (r0 >= r2) goto L22
            java.lang.Object[] r2 = r5.f2477g
            int r3 = r6 + 1
            p242la.C5335f0.g(r3, r6, r0, r2, r1)
            r1[r6] = r7
            r5.f2476f = r8
            r5.f2477g = r1
            int r6 = r5.f2478h
            int r6 = r6 + 1
            r5.f2478h = r6
            return
        L22:
            java.lang.Object[] r0 = r5.f2477g
            r2 = 31
            r3 = r0[r2]
            int r4 = r6 + 1
            p242la.C5335f0.g(r4, r6, r2, r0, r1)
            r1[r6] = r7
            java.lang.Object[] r6 = r5.H(r3)
            r5.N(r8, r1, r6)
            return
    }
}
