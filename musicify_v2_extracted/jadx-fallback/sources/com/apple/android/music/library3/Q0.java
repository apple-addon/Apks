package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Q0 implements Re.InterfaceC1941l, Re.Q, na.b {
    public static final int A(int r0, int r1) {
            int r0 = r0 >> r1
            r0 = r0 & 31
            return r0
    }

    public static final Nj.J0 B(Qj.InterfaceC1832g r2, Nj.G r3) {
            Qj.l r0 = new Qj.l
            r1 = 0
            r0.<init>(r2, r1)
            r2 = 3
            Nj.J0 r2 = Nj.C1699g.c(r3, r1, r1, r0, r2)
            return r2
    }

    public static final Rj.k C(Qj.InterfaceC1832g r2, p308oi.p r3) {
            int r0 = Qj.O.f16010a
            Qj.N r0 = new Qj.N
            r1 = 0
            r0.<init>(r3, r1)
            Rj.k r2 = H(r2, r0)
            return r2
    }

    public static final Qj.C1825c D(Pj.v r2) {
            Qj.c r0 = new Qj.c
            r1 = 0
            r0.<init>(r2, r1)
            return r0
    }

    public static final Qj.l0 E(Qj.InterfaceC1832g r7, Nj.G r8, Qj.u0 r9, java.lang.Object r10) {
            r0 = 1
            Qj.t0 r7 = Qj.Z.a(r7, r0)
            Qj.y0 r3 = Qj.z0.a(r10)
            E5.c r0 = Qj.u0.a.f16218a
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L15
            Nj.I r0 = Nj.I.DEFAULT
        L13:
            r6 = r0
            goto L18
        L15:
            Nj.I r0 = Nj.I.UNDISPATCHED
            goto L13
        L18:
            Qj.Y r0 = new Qj.Y
            r5 = 0
            Qj.g<T> r2 = r7.f16211a
            r1 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            ei.e r7 = r7.f16214d
            Nj.J0 r7 = Nj.C1699g.b(r8, r7, r6, r0)
            Qj.l0 r8 = new Qj.l0
            r8.<init>(r3, r7)
            return r8
    }

    public static final Qj.I F(Qj.InterfaceC1832g r1, int r2) {
            if (r2 <= 0) goto L8
            Qj.I r0 = new Qj.I
            r0.<init>(r1, r2)
            return r0
        L8:
            java.lang.String r1 = "Requested element count "
            java.lang.String r0 = " should be positive"
            java.lang.String r1 = J3.C1358q.d(r2, r1, r0)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }

    public static final java.lang.Object G(Qj.C1822a0 r4, java.util.Collection r5, p150gi.c r6) {
            boolean r0 = r6 instanceof Qj.C1838m
            if (r0 == 0) goto L13
            r0 = r6
            Qj.m r0 = (Qj.C1838m) r0
            int r1 = r0.f16138c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16138c = r1
            goto L18
        L13:
            Qj.m r0 = new Qj.m
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f16137b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f16138c
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.util.Collection r4 = r0.f16136a
            java.util.Collection r4 = (java.util.Collection) r4
            p020ai.r.b(r6)
            return r4
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p020ai.r.b(r6)
            Qj.n r6 = new Qj.n
            r6.<init>(r5)
            r2 = r5
            java.util.Collection r2 = (java.util.Collection) r2
            r0.f16136a = r2
            r0.f16138c = r3
            java.lang.Object r4 = r4.collect(r6, r0)
            if (r4 != r1) goto L49
            return r1
        L49:
            return r5
    }

    public static final Rj.k H(Qj.InterfaceC1832g r7, p308oi.q r8) {
            int r0 = Qj.O.f16010a
            Rj.k r1 = new Rj.k
            ei.f r4 = p108ei.f.f57341a
            Pj.a r6 = Pj.a.SUSPEND
            r5 = -2
            r3 = r7
            r2 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
    }

    public static final long I(long r7, long r9) {
            int r0 = p507z1.W.g(r7)
            int r1 = p507z1.W.f(r7)
            int r2 = p507z1.W.g(r9)
            int r3 = p507z1.W.f(r7)
            r4 = 0
            r5 = 1
            if (r2 >= r3) goto L16
            r2 = r5
            goto L17
        L16:
            r2 = r4
        L17:
            int r3 = p507z1.W.g(r7)
            int r6 = p507z1.W.f(r9)
            if (r3 >= r6) goto L22
            r4 = r5
        L22:
            r2 = r2 & r4
            if (r2 == 0) goto L57
            boolean r2 = p507z1.W.a(r9, r7)
            if (r2 == 0) goto L31
            int r0 = p507z1.W.g(r9)
            r1 = r0
            goto L67
        L31:
            boolean r7 = p507z1.W.a(r7, r9)
            if (r7 == 0) goto L3d
            int r7 = p507z1.W.e(r9)
        L3b:
            int r1 = r1 - r7
            goto L67
        L3d:
            int r7 = p507z1.W.g(r9)
            int r8 = p507z1.W.f(r9)
            if (r0 >= r8) goto L52
            if (r7 > r0) goto L52
            int r0 = p507z1.W.g(r9)
            int r7 = p507z1.W.e(r9)
            goto L3b
        L52:
            int r1 = p507z1.W.g(r9)
            goto L67
        L57:
            int r7 = p507z1.W.g(r9)
            if (r1 <= r7) goto L67
            int r7 = p507z1.W.e(r9)
            int r0 = r0 - r7
            int r7 = p507z1.W.e(r9)
            goto L3b
        L67:
            long r7 = Nj.C1727u0.d(r0, r1)
            return r7
    }

    public static boolean J(java.lang.Object r2, java.lang.Object r3) {
            r0 = 1
            if (r2 == r3) goto Le
            r1 = 0
            if (r2 == 0) goto Ld
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto Ld
            return r0
        Ld:
            return r1
        Le:
            return r0
    }

    public static final java.lang.Object[] b(java.lang.Object[] r3, int r4, java.lang.Object r5, java.lang.Object r6) {
            int r0 = r3.length
            int r0 = r0 + 2
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r2 = 6
            p242la.C5335f0.l(r1, r4, r2, r3, r0)
            int r1 = r4 + 2
            int r2 = r3.length
            p242la.C5335f0.g(r1, r4, r2, r3, r0)
            r0[r4] = r5
            int r4 = r4 + 1
            r0[r4] = r6
            return r0
    }

    public static final java.lang.Object[] d(int r3, java.lang.Object[] r4) {
            int r0 = r4.length
            int r0 = r0 + (-2)
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r2 = 6
            p242la.C5335f0.l(r1, r3, r2, r4, r0)
            int r1 = r3 + 2
            int r2 = r4.length
            p242la.C5335f0.g(r3, r1, r2, r4, r0)
            return r0
    }

    public static final Qj.k0 e(Qj.o0 r2) {
            Qj.k0 r0 = new Qj.k0
            r1 = 0
            r0.<init>(r2, r1)
            return r0
    }

    public static final Qj.l0 f(Qj.j0 r2) {
            Qj.l0 r0 = new Qj.l0
            r1 = 0
            r0.<init>(r2, r1)
            return r0
    }

    public static Qj.InterfaceC1832g g(Qj.InterfaceC1832g r7, int r8) {
            Pj.a r0 = Pj.a.SUSPEND
            r1 = -1
            if (r8 >= 0) goto L1b
            r2 = -2
            if (r8 == r2) goto L1b
            if (r8 != r1) goto Lb
            goto L1b
        Lb:
            java.lang.String r7 = "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was "
            java.lang.String r7 = F9.c.a(r8, r7)
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
        L1b:
            if (r8 != r1) goto L20
            Pj.a r0 = Pj.a.DROP_OLDEST
            r8 = 0
        L20:
            r4 = r8
            r5 = r0
            boolean r8 = r7 instanceof Rj.r
            if (r8 == 0) goto L2f
            Rj.r r7 = (Rj.r) r7
            r8 = 1
            r0 = 0
            Qj.g r7 = Rj.r.a.a(r7, r0, r4, r5, r8)
            return r7
        L2f:
            Rj.j r1 = new Rj.j
            r6 = 2
            r3 = 0
            r2 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
    }

    public static final Qj.C1823b h(p308oi.p r4) {
            Qj.b r0 = new Qj.b
            ei.f r1 = p108ei.f.f57341a
            Pj.a r2 = Pj.a.SUSPEND
            r3 = -2
            r0.<init>(r4, r1, r3, r2)
            return r0
    }

    public static final java.io.Serializable i(Qj.InterfaceC1832g r4, Qj.InterfaceC1833h r5, p150gi.c r6) {
            boolean r0 = r6 instanceof Qj.A
            if (r0 == 0) goto L13
            r0 = r6
            Qj.A r0 = (Qj.A) r0
            int r1 = r0.f15919c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15919c = r1
            goto L18
        L13:
            Qj.A r0 = new Qj.A
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f15918b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f15919c
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.jvm.internal.F r4 = r0.f15917a
            p020ai.r.b(r6)     // Catch: java.lang.Throwable -> L29
            goto L47
        L29:
            r5 = move-exception
            goto L4b
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.jvm.internal.F r6 = J3.C1367y.a(r6)
            Qj.B r2 = new Qj.B     // Catch: java.lang.Throwable -> L49
            r2.<init>(r5, r6)     // Catch: java.lang.Throwable -> L49
            r0.f15917a = r6     // Catch: java.lang.Throwable -> L49
            r0.f15919c = r3     // Catch: java.lang.Throwable -> L49
            java.lang.Object r4 = r4.collect(r2, r0)     // Catch: java.lang.Throwable -> L49
            if (r4 != r1) goto L47
            return r1
        L47:
            r4 = 0
            return r4
        L49:
            r5 = move-exception
            r4 = r6
        L4b:
            T r4 = r4.f62969a
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            if (r4 == 0) goto L57
            boolean r6 = r4.equals(r5)
            if (r6 != 0) goto L79
        L57:
            ei.e r6 = r0.getContext()
            Nj.r0$a r0 = Nj.InterfaceC1721r0.a.f13653a
            ei.e$a r6 = r6.get(r0)
            Nj.r0 r6 = (Nj.InterfaceC1721r0) r6
            if (r6 == 0) goto L7a
            boolean r0 = r6.e0()
            if (r0 != 0) goto L6c
            goto L7a
        L6c:
            java.util.concurrent.CancellationException r6 = r6.i()
            if (r6 == 0) goto L7a
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L79
            goto L7a
        L79:
            throw r5
        L7a:
            if (r4 != 0) goto L7d
            return r5
        L7d:
            boolean r6 = r5 instanceof java.util.concurrent.CancellationException
            if (r6 == 0) goto L85
            L0.a.g(r4, r5)
            throw r4
        L85:
            L0.a.g(r5, r4)
            throw r5
    }

    public static final java.lang.Object j(Qj.InterfaceC1832g r1, kotlin.coroutines.Continuation r2) {
            Rj.t r0 = Rj.t.f18531a
            java.lang.Object r1 = r1.collect(r0, r2)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto Lb
            return r1
        Lb:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public static final java.lang.Object k(Qj.InterfaceC1832g r0, p308oi.p r1, kotlin.coroutines.Continuation r2) {
            Rj.k r0 = C(r0, r1)
            r1 = 0
            Qj.g r0 = g(r0, r1)
            java.lang.Object r0 = j(r0, r2)
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            if (r0 != r1) goto L12
            return r0
        L12:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static final p484xj.f l(p484xj.f r4, java.util.HashSet r5) {
            vj.r r0 = vj.r.f77928a
            uj.Y r1 = r0.p0(r4)
            boolean r2 = r5.add(r1)
            if (r2 != 0) goto Le
            goto Lae
        Le:
            Ei.g0 r2 = vj.b.a.q(r1)
            if (r2 == 0) goto L8f
            boolean r1 = r2 instanceof Ei.g0
            if (r1 == 0) goto L6c
            Ei.g0 r2 = (Ei.g0) r2
            uj.z r1 = D1.c.n(r2)
            xj.f r5 = l(r1, r5)
            if (r5 == 0) goto Lae
            uj.Y r2 = r0.p0(r1)
            boolean r2 = vj.b.a.B(r2)
            if (r2 != 0) goto L3e
            boolean r2 = r1 instanceof p484xj.h
            if (r2 == 0) goto L3c
            r2 = r1
            xj.h r2 = (p484xj.h) r2
            boolean r2 = vj.b.a.H(r2)
            if (r2 == 0) goto L3c
            goto L3e
        L3c:
            r2 = 0
            goto L3f
        L3e:
            r2 = 1
        L3f:
            boolean r3 = r5 instanceof p484xj.h
            if (r3 == 0) goto L59
            r3 = r5
            xj.h r3 = (p484xj.h) r3
            boolean r3 = vj.b.a.H(r3)
            if (r3 == 0) goto L59
            boolean r3 = vj.b.a.G(r4)
            if (r3 == 0) goto L59
            if (r2 == 0) goto L59
            xj.f r4 = r0.q0(r1)
            return r4
        L59:
            boolean r1 = vj.b.a.G(r5)
            if (r1 != 0) goto L6b
            boolean r4 = vj.b.a.E(r4)
            if (r4 != 0) goto L66
            goto L6b
        L66:
            xj.f r4 = r0.q0(r5)
            return r4
        L6b:
            return r5
        L6c:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "ClassicTypeSystemContext couldn't handle: "
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r5 = ", "
            r4.append(r5)
            java.lang.Class r5 = r2.getClass()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.String r4 = J3.C1330c.c(r0, r5, r4)
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
        L8f:
            boolean r1 = vj.b.a.B(r1)
            if (r1 == 0) goto Lf4
            java.lang.String r1 = "$receiver"
            kotlin.jvm.internal.l.g(r4, r1)
            boolean r1 = r4 instanceof p426uj.AbstractC6333z
            if (r1 == 0) goto Ld1
            r1 = r4
            uj.z r1 = (p426uj.AbstractC6333z) r1
            uj.H r1 = p151gj.j.i(r1)
            if (r1 != 0) goto La8
            goto Lae
        La8:
            xj.f r5 = l(r1, r5)
            if (r5 != 0) goto Lb0
        Lae:
            r4 = 0
            return r4
        Lb0:
            boolean r1 = vj.b.a.G(r4)
            if (r1 != 0) goto Lb7
            return r5
        Lb7:
            boolean r1 = vj.b.a.G(r5)
            if (r1 == 0) goto Lbe
            goto Lf4
        Lbe:
            boolean r1 = r5 instanceof p484xj.h
            if (r1 == 0) goto Lcc
            r1 = r5
            xj.h r1 = (p484xj.h) r1
            boolean r1 = vj.b.a.H(r1)
            if (r1 == 0) goto Lcc
            goto Lf4
        Lcc:
            xj.f r4 = r0.q0(r5)
            return r4
        Ld1:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "ClassicTypeSystemContext couldn't handle: "
            r5.<init>(r0)
            r5.append(r4)
            java.lang.String r0 = ", "
            r5.append(r0)
            java.lang.Class r4 = r4.getClass()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.String r4 = J3.C1330c.c(r0, r4, r5)
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
        Lf4:
            return r4
    }

    public static final Qj.C1825c m(Pj.c r2) {
            Qj.c r0 = new Qj.c
            r1 = 1
            r0.<init>(r2, r1)
            return r0
    }

    public static byte[] n(byte[] r6) {
            int r0 = r6.length
            r1 = 16
            if (r0 != r1) goto L36
            byte[] r0 = new byte[r1]
            r2 = 0
            r3 = r2
        L9:
            r4 = 15
            if (r3 >= r1) goto L28
            r5 = r6[r3]
            int r5 = r5 << 1
            r5 = r5 & 254(0xfe, float:3.56E-43)
            byte r5 = (byte) r5
            r0[r3] = r5
            if (r3 >= r4) goto L25
            int r4 = r3 + 1
            r4 = r6[r4]
            int r4 = r4 >> 7
            r4 = r4 & 1
            byte r4 = (byte) r4
            r4 = r4 | r5
            byte r4 = (byte) r4
            r0[r3] = r4
        L25:
            int r3 = r3 + 1
            goto L9
        L28:
            r1 = r0[r4]
            r6 = r6[r2]
            int r6 = r6 >> 7
            r6 = r6 & 135(0x87, float:1.89E-43)
            byte r6 = (byte) r6
            r6 = r6 ^ r1
            byte r6 = (byte) r6
            r0[r4] = r6
            return r0
        L36:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "value must be a block."
            r6.<init>(r0)
            throw r6
    }

    public static final Qj.InterfaceC1832g o(Qj.InterfaceC1832g r2) {
            boolean r0 = r2 instanceof Qj.x0
            if (r0 == 0) goto L5
            return r2
        L5:
            K.o r0 = Qj.C1844t.f16209a
            Qj.s r1 = Qj.C1844t.f16210b
            Qj.e r2 = Qj.C1844t.a(r2, r0, r1)
            return r2
    }

    public static final Qj.D p(Qj.InterfaceC1832g r1, int r2) {
            if (r2 < 0) goto L8
            Qj.D r0 = new Qj.D
            r0.<init>(r1, r2)
            return r0
        L8:
            java.lang.String r1 = "Drop count should be non-negative, but had "
            java.lang.String r1 = F9.c.a(r2, r1)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }

    public static final java.lang.Object q(Qj.InterfaceC1833h r1, Qj.InterfaceC1832g r2, kotlin.coroutines.Continuation r3) {
            boolean r0 = r1 instanceof Qj.E0
            if (r0 != 0) goto L10
            java.lang.Object r1 = r2.collect(r1, r3)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto Ld
            return r1
        Ld:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L10:
            Qj.E0 r1 = (Qj.E0) r1
            java.lang.Throwable r1 = r1.f15956a
            throw r1
    }

    public static final int r(int r7, java.util.List r8) {
            java.lang.Object r0 = p042bi.v.l0(r8)
            z1.u r0 = (p507z1.C7032u) r0
            int r0 = r0.f86412c
            java.lang.Object r1 = p042bi.v.l0(r8)
            z1.u r1 = (p507z1.C7032u) r1
            int r1 = r1.f86412c
            if (r7 > r1) goto L13
            goto L2c
        L13:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Index "
            r1.<init>(r2)
            r1.append(r7)
            java.lang.String r2 = " should be less or equal than last line's end "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            F1.a.a(r0)
        L2c:
            int r0 = r8.size()
            r1 = 1
            int r0 = r0 - r1
            r2 = 0
            r3 = r2
        L34:
            if (r3 > r0) goto L56
            int r4 = r3 + r0
            int r4 = r4 >>> r1
            java.lang.Object r5 = r8.get(r4)
            z1.u r5 = (p507z1.C7032u) r5
            int r6 = r5.f86411b
            if (r6 <= r7) goto L45
            r5 = r1
            goto L4c
        L45:
            int r5 = r5.f86412c
            if (r5 > r7) goto L4b
            r5 = -1
            goto L4c
        L4b:
            r5 = r2
        L4c:
            if (r5 >= 0) goto L51
            int r3 = r4 + 1
            goto L34
        L51:
            if (r5 <= 0) goto L58
            int r0 = r4 + (-1)
            goto L34
        L56:
            int r3 = r3 + r1
            int r4 = -r3
        L58:
            if (r4 < 0) goto L64
            r0 = r8
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            if (r4 >= r0) goto L64
            return r4
        L64:
            java.lang.String r0 = "Found paragraph index "
            java.lang.String r1 = " should be in range [0, "
            java.lang.StringBuilder r0 = J3.C1334e.c(r4, r0, r1)
            int r1 = r8.size()
            r0.append(r1)
            java.lang.String r1 = ").\nDebug info: index="
            r0.append(r1)
            r0.append(r7)
            java.lang.String r7 = ", paragraphs=["
            r0.append(r7)
            I.U0 r7 = new I.U0
            r1 = 9
            r7.<init>(r1)
            r1 = 31
            r2 = 0
            java.lang.String r7 = Q1.a.b(r8, r2, r7, r1)
            r0.append(r7)
            r7 = 93
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            F1.a.a(r7)
            return r4
    }

    public static final int s(int r7, java.util.List r8) {
            int r0 = r8.size()
            r1 = 1
            int r0 = r0 - r1
            r2 = 0
            r3 = r2
        L8:
            if (r3 > r0) goto L2b
            int r4 = r3 + r0
            int r4 = r4 >>> r1
            java.lang.Object r5 = r8.get(r4)
            z1.u r5 = (p507z1.C7032u) r5
            int r6 = r5.f86413d
            if (r6 <= r7) goto L19
            r5 = r1
            goto L20
        L19:
            int r5 = r5.f86414e
            if (r5 > r7) goto L1f
            r5 = -1
            goto L20
        L1f:
            r5 = r2
        L20:
            if (r5 >= 0) goto L25
            int r3 = r4 + 1
            goto L8
        L25:
            if (r5 <= 0) goto L2a
            int r0 = r4 + (-1)
            goto L8
        L2a:
            return r4
        L2b:
            int r3 = r3 + r1
            int r7 = -r3
            return r7
    }

    public static final int t(java.util.ArrayList r7, float r8) {
            r0 = 0
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            r1 = 0
            if (r0 > 0) goto L7
            return r1
        L7:
            java.lang.Object r0 = p042bi.v.l0(r7)
            z1.u r0 = (p507z1.C7032u) r0
            float r0 = r0.f86416g
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 < 0) goto L18
            int r7 = p042bi.o.s(r7)
            return r7
        L18:
            int r0 = r7.size()
            r2 = 1
            int r0 = r0 - r2
            r3 = r1
        L1f:
            if (r3 > r0) goto L46
            int r4 = r3 + r0
            int r4 = r4 >>> r2
            java.lang.Object r5 = r7.get(r4)
            z1.u r5 = (p507z1.C7032u) r5
            float r6 = r5.f86415f
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 <= 0) goto L32
            r5 = r2
            goto L3b
        L32:
            float r5 = r5.f86416g
            int r5 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r5 > 0) goto L3a
            r5 = -1
            goto L3b
        L3a:
            r5 = r1
        L3b:
            if (r5 >= 0) goto L40
            int r3 = r4 + 1
            goto L1f
        L40:
            if (r5 <= 0) goto L45
            int r0 = r4 + (-1)
            goto L1f
        L45:
            return r4
        L46:
            int r3 = r3 + r2
            int r7 = -r3
            return r7
    }

    public static final void u(java.util.ArrayList r5, long r6, p308oi.l r8) {
            int r0 = p507z1.W.g(r6)
            int r0 = r(r0, r5)
            int r1 = r5.size()
        Lc:
            if (r0 >= r1) goto L28
            java.lang.Object r2 = r5.get(r0)
            z1.u r2 = (p507z1.C7032u) r2
            int r3 = r2.f86411b
            int r4 = p507z1.W.f(r6)
            if (r3 >= r4) goto L28
            int r3 = r2.f86411b
            int r4 = r2.f86412c
            if (r3 == r4) goto L25
            r8.invoke(r2)
        L25:
            int r0 = r0 + 1
            goto Lc
        L28:
            return
    }

    public static final java.lang.Object v(Qj.InterfaceC1832g r5, kotlin.coroutines.Continuation r6) {
            boolean r0 = r6 instanceof Qj.S
            if (r0 == 0) goto L13
            r0 = r6
            Qj.S r0 = (Qj.S) r0
            int r1 = r0.f16022d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16022d = r1
            goto L18
        L13:
            Qj.S r0 = new Qj.S
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f16021c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f16022d
            Uj.y r3 = Rj.u.f18532a
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L2f
            Qj.P r5 = r0.f16020b
            kotlin.jvm.internal.F r1 = r0.f16019a
            p020ai.r.b(r6)     // Catch: Rj.C2043a -> L2d
            goto L60
        L2d:
            r6 = move-exception
            goto L55
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.jvm.internal.F r6 = J3.C1367y.a(r6)
            r6.f62969a = r3
            Qj.P r2 = new Qj.P
            r2.<init>(r6)
            r0.f16019a = r6     // Catch: Rj.C2043a -> L51
            r0.f16020b = r2     // Catch: Rj.C2043a -> L51
            r0.f16022d = r4     // Catch: Rj.C2043a -> L51
            java.lang.Object r5 = r5.collect(r2, r0)     // Catch: Rj.C2043a -> L51
            if (r5 != r1) goto L4f
            return r1
        L4f:
            r1 = r6
            goto L60
        L51:
            r5 = move-exception
            r1 = r6
            r6 = r5
            r5 = r2
        L55:
            java.lang.Object r2 = r6.f18461a
            if (r2 != r5) goto L6d
            ei.e r5 = r0.getContext()
            Nj.C1727u0.i(r5)
        L60:
            T r5 = r1.f62969a
            if (r5 == r3) goto L65
            return r5
        L65:
            java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
            java.lang.String r6 = "Expected at least one element"
            r5.<init>(r6)
            throw r5
        L6d:
            throw r6
    }

    public static final java.lang.Object w(Qj.InterfaceC1832g r5, p308oi.p r6, kotlin.coroutines.Continuation r7) {
            boolean r0 = r7 instanceof Qj.T
            if (r0 == 0) goto L13
            r0 = r7
            Qj.T r0 = (Qj.T) r0
            int r1 = r0.f16026d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16026d = r1
            goto L18
        L13:
            Qj.T r0 = new Qj.T
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f16025c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f16026d
            Uj.y r3 = Rj.u.f18532a
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L2f
            Qj.Q r5 = r0.f16024b
            kotlin.jvm.internal.F r6 = r0.f16023a
            p020ai.r.b(r7)     // Catch: Rj.C2043a -> L2d
            goto L60
        L2d:
            r7 = move-exception
            goto L55
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.jvm.internal.F r7 = J3.C1367y.a(r7)
            r7.f62969a = r3
            Qj.Q r2 = new Qj.Q
            r2.<init>(r6, r7)
            r0.f16023a = r7     // Catch: Rj.C2043a -> L51
            r0.f16024b = r2     // Catch: Rj.C2043a -> L51
            r0.f16026d = r4     // Catch: Rj.C2043a -> L51
            java.lang.Object r5 = r5.collect(r2, r0)     // Catch: Rj.C2043a -> L51
            if (r5 != r1) goto L4f
            return r1
        L4f:
            r6 = r7
            goto L60
        L51:
            r5 = move-exception
            r6 = r7
            r7 = r5
            r5 = r2
        L55:
            java.lang.Object r1 = r7.f18461a
            if (r1 != r5) goto L6d
            ei.e r5 = r0.getContext()
            Nj.C1727u0.i(r5)
        L60:
            T r5 = r6.f62969a
            if (r5 == r3) goto L65
            return r5
        L65:
            java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
            java.lang.String r6 = "Expected at least one element matching the predicate"
            r5.<init>(r6)
            throw r5
        L6d:
            throw r7
    }

    public static final java.lang.Object x(Qj.InterfaceC1832g r4, kotlin.coroutines.Continuation r5) {
            boolean r0 = r5 instanceof Qj.W
            if (r0 == 0) goto L13
            r0 = r5
            Qj.W r0 = (Qj.W) r0
            int r1 = r0.f16038d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16038d = r1
            goto L18
        L13:
            Qj.W r0 = new Qj.W
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f16037c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f16038d
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            Qj.U r4 = r0.f16036b
            kotlin.jvm.internal.F r1 = r0.f16035a
            p020ai.r.b(r5)     // Catch: Rj.C2043a -> L2b
            goto L5c
        L2b:
            r5 = move-exception
            goto L51
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.jvm.internal.F r5 = J3.C1367y.a(r5)
            Qj.U r2 = new Qj.U
            r2.<init>(r5)
            r0.f16035a = r5     // Catch: Rj.C2043a -> L4d
            r0.f16036b = r2     // Catch: Rj.C2043a -> L4d
            r0.f16038d = r3     // Catch: Rj.C2043a -> L4d
            java.lang.Object r4 = r4.collect(r2, r0)     // Catch: Rj.C2043a -> L4d
            if (r4 != r1) goto L4b
            return r1
        L4b:
            r1 = r5
            goto L5c
        L4d:
            r4 = move-exception
            r1 = r5
            r5 = r4
            r4 = r2
        L51:
            java.lang.Object r2 = r5.f18461a
            if (r2 != r4) goto L5f
            ei.e r4 = r0.getContext()
            Nj.C1727u0.i(r4)
        L5c:
            T r4 = r1.f62969a
            return r4
        L5f:
            throw r5
    }

    public static final java.lang.Object y(Qj.InterfaceC1832g r4, p308oi.p r5, p150gi.c r6) {
            boolean r0 = r6 instanceof Qj.X
            if (r0 == 0) goto L13
            r0 = r6
            Qj.X r0 = (Qj.X) r0
            int r1 = r0.f16042d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16042d = r1
            goto L18
        L13:
            Qj.X r0 = new Qj.X
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f16041c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f16042d
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            Qj.V r4 = r0.f16040b
            kotlin.jvm.internal.F r5 = r0.f16039a
            p020ai.r.b(r6)     // Catch: Rj.C2043a -> L2b
            goto L5c
        L2b:
            r6 = move-exception
            goto L51
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.jvm.internal.F r6 = J3.C1367y.a(r6)
            Qj.V r2 = new Qj.V
            r2.<init>(r5, r6)
            r0.f16039a = r6     // Catch: Rj.C2043a -> L4d
            r0.f16040b = r2     // Catch: Rj.C2043a -> L4d
            r0.f16042d = r3     // Catch: Rj.C2043a -> L4d
            java.lang.Object r4 = r4.collect(r2, r0)     // Catch: Rj.C2043a -> L4d
            if (r4 != r1) goto L4b
            return r1
        L4b:
            r5 = r6
            goto L5c
        L4d:
            r4 = move-exception
            r5 = r6
            r6 = r4
            r4 = r2
        L51:
            java.lang.Object r1 = r6.f18461a
            if (r1 != r4) goto L5f
            ei.e r4 = r0.getContext()
            Nj.C1727u0.i(r4)
        L5c:
            T r4 = r5.f62969a
            return r4
        L5f:
            throw r6
    }

    public static final Qj.InterfaceC1832g z(Qj.InterfaceC1832g r6, p108ei.e r7) {
            Nj.r0$a r0 = Nj.InterfaceC1721r0.a.f13653a
            ei.e$a r0 = r7.get(r0)
            if (r0 != 0) goto L2b
            ei.f r0 = p108ei.f.f57341a
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L11
            return r6
        L11:
            boolean r0 = r6 instanceof Rj.r
            if (r0 == 0) goto L1f
            Rj.r r6 = (Rj.r) r6
            r0 = 0
            r1 = 6
            r2 = 0
            Qj.g r6 = Rj.r.a.a(r6, r7, r2, r0, r1)
            return r6
        L1f:
            Rj.j r0 = new Rj.j
            r4 = 0
            r5 = 12
            r3 = 0
            r1 = r6
            r2 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        L2b:
            r2 = r7
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Flow context cannot contain job in it. Had "
            r6.<init>(r7)
            r6.append(r2)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.j0()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
    }

    @Override // Re.InterfaceC1941l
    public java.lang.String c(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0 = 0
            return r0
    }
}
