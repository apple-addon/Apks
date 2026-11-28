package O2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements Re.Q {
    public static final gk.k b(ek.c r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r3 instanceof gk.k
            if (r0 == 0) goto Ld
            r0 = r3
            gk.k r0 = (gk.k) r0
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 == 0) goto L11
            return r0
        L11:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got "
            r1.<init>(r2)
            java.lang.Class r3 = r3.getClass()
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.String r3 = J3.C1330c.c(r2, r3, r1)
            r0.<init>(r3)
            throw r0
    }

    public static final gk.p c(ek.d r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r3 instanceof gk.p
            if (r0 == 0) goto Ld
            r0 = r3
            gk.p r0 = (gk.p) r0
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 == 0) goto L11
            return r0
        L11:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got "
            r1.<init>(r2)
            java.lang.Class r3 = r3.getClass()
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.String r3 = J3.C1330c.c(r2, r3, r1)
            r0.<init>(r3)
            throw r0
    }

    public static final p426uj.AbstractC6333z d(java.util.ArrayList r1, java.util.List r2, Bi.m r3) {
            uj.P r0 = new uj.P
            r0.<init>(r1)
            uj.k0 r1 = p426uj.k0.e(r0)
            java.lang.Object r2 = p042bi.v.b0(r2)
            uj.z r2 = (p426uj.AbstractC6333z) r2
            uj.p0 r0 = p426uj.p0.OUT_VARIANCE
            uj.z r1 = r1.j(r2, r0)
            if (r1 != 0) goto L1b
            uj.H r1 = r3.n()
        L1b:
            return r1
    }

    public static final float e(long r9, U0.d r11) {
            boolean r0 = p311p0.Y.a(r9, r11)
            if (r0 == 0) goto L8
            r9 = 0
            return r9
        L8:
            long r0 = r11.f()
            long r0 = U0.c.e(r0, r9)
            float r0 = U0.c.d(r0)
            r1 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 >= 0) goto L1c
            goto L1d
        L1c:
            r0 = r1
        L1d:
            float r1 = r11.f21747c
            int r2 = java.lang.Float.floatToRawIntBits(r1)
            long r2 = (long) r2
            float r4 = r11.f21746b
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r4 = (long) r4
            r6 = 32
            long r2 = r2 << r6
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r7
            long r2 = r2 | r4
            long r2 = U0.c.e(r2, r9)
            float r2 = U0.c.d(r2)
            int r3 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r3 >= 0) goto L42
            r0 = r2
        L42:
            float r2 = r11.f21745a
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r2 = (long) r2
            float r11 = r11.f21748d
            int r4 = java.lang.Float.floatToRawIntBits(r11)
            long r4 = (long) r4
            long r2 = r2 << r6
            long r4 = r4 & r7
            long r2 = r2 | r4
            long r2 = U0.c.e(r2, r9)
            float r2 = U0.c.d(r2)
            int r3 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r3 >= 0) goto L60
            r0 = r2
        L60:
            int r1 = java.lang.Float.floatToRawIntBits(r1)
            long r1 = (long) r1
            int r11 = java.lang.Float.floatToRawIntBits(r11)
            long r3 = (long) r11
            long r1 = r1 << r6
            long r3 = r3 & r7
            long r1 = r1 | r3
            long r9 = U0.c.e(r1, r9)
            float r9 = U0.c.d(r9)
            int r10 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r10 >= 0) goto L7a
            return r9
        L7a:
            return r0
    }

    public static final java.lang.Object f(K2.InterfaceC1581i r2, p308oi.p r3, p150gi.c r4) {
            O2.i r0 = new O2.i
            r1 = 0
            r0.<init>(r3, r1)
            java.lang.Object r2 = r2.a(r0, r4)
            return r2
    }

    public static p227ke.b g(com.google.android.gms.common.api.Status r1) {
            android.app.PendingIntent r0 = r1.f52829c
            if (r0 == 0) goto La
            ke.j r0 = new ke.j
            r0.<init>(r1)
            return r0
        La:
            ke.b r0 = new ke.b
            r0.<init>(r1)
            return r0
    }

    public static final int h(p088dk.e r7, p088dk.e[] r8) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "typeParams"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = r7.h()
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            int r8 = java.util.Arrays.hashCode(r8)
            int r0 = r0 + r8
            int r8 = r7.d()
            r1 = 1
            r2 = r1
        L1f:
            r3 = 0
            if (r8 <= 0) goto L24
            r4 = r1
            goto L25
        L24:
            r4 = r3
        L25:
            if (r4 == 0) goto L41
            int r4 = r7.d()
            int r5 = r8 + (-1)
            int r4 = r4 - r8
            dk.e r8 = r7.g(r4)
            int r2 = r2 * 31
            java.lang.String r8 = r8.h()
            if (r8 == 0) goto L3e
            int r3 = r8.hashCode()
        L3e:
            int r2 = r2 + r3
            r8 = r5
            goto L1f
        L41:
            int r8 = r7.d()
            r4 = r1
        L46:
            if (r8 <= 0) goto L4a
            r5 = r1
            goto L4b
        L4a:
            r5 = r3
        L4b:
            if (r5 == 0) goto L69
            int r5 = r7.d()
            int r6 = r8 + (-1)
            int r5 = r5 - r8
            dk.e r8 = r7.g(r5)
            int r4 = r4 * 31
            dk.i r8 = r8.getKind()
            if (r8 == 0) goto L65
            int r8 = r8.hashCode()
            goto L66
        L65:
            r8 = r3
        L66:
            int r4 = r4 + r8
            r8 = r6
            goto L46
        L69:
            int r0 = r0 * 31
            int r0 = r0 + r2
            int r0 = r0 * 31
            int r0 = r0 + r4
            return r0
    }

    public static final boolean i(com.apple.android.music.mediaapi.repository.MediaApiResponse r4) {
            r0 = 0
            if (r4 == 0) goto L44
            com.apple.android.music.mediaapi.models.Error[] r1 = r4.getErrors()
            r2 = 1
            if (r1 == 0) goto L14
            int r1 = r1.length
            if (r1 != 0) goto Lf
            r1 = r2
            goto L10
        Lf:
            r1 = r0
        L10:
            r1 = r1 ^ r2
            if (r1 != r2) goto L14
            goto L44
        L14:
            java.lang.Integer r1 = r4.getHttpStatusCode()
            if (r1 != 0) goto L1b
            goto L23
        L1b:
            int r1 = r1.intValue()
            r3 = 202(0xca, float:2.83E-43)
            if (r1 == r3) goto L43
        L23:
            java.lang.Integer r1 = r4.getHttpStatusCode()
            if (r1 != 0) goto L2a
            goto L32
        L2a:
            int r1 = r1.intValue()
            r3 = 200(0xc8, float:2.8E-43)
            if (r1 == r3) goto L43
        L32:
            java.lang.Integer r4 = r4.getHttpStatusCode()
            if (r4 != 0) goto L39
            goto L42
        L39:
            int r4 = r4.intValue()
            r1 = 204(0xcc, float:2.86E-43)
            if (r4 != r1) goto L42
            goto L43
        L42:
            return r0
        L43:
            return r2
        L44:
            return r0
    }

    public static final S.T0 j(S.T0 r4, S.R0 r5, p506z0.InterfaceC6988n r6) {
            r0 = 230370042(0xdbb2afa, float:1.1535111E-30)
            r6.P(r0)
            O1.n r0 = O1.n.Ltr
            float r1 = S.O0.d(r4, r0)
            float r2 = S.O0.d(r5, r0)
            float r2 = r2 + r1
            float r1 = r5.d()
            float r3 = r4.f18671c
            float r1 = r1 + r3
            float r3 = S.O0.c(r4, r0)
            float r0 = S.O0.c(r5, r0)
            float r0 = r0 + r3
            float r5 = r5.a()
            float r4 = r4.f18673e
            float r5 = r5 + r4
            S.T0 r4 = new S.T0
            r4.<init>(r2, r1, r0, r5)
            r6.J()
            return r4
    }

    public static final p482xh.Q k(com.apple.android.music.ui.modal.EnumC4126u0 r19, p308oi.l r20, I.R0 r21, p308oi.p r22, p506z0.InterfaceC6988n r23, int r24) {
            r0 = r20
            r4 = r23
            java.lang.String r1 = "initialValue"
            r6 = r19
            kotlin.jvm.internal.l.g(r6, r1)
            java.lang.String r1 = "defineValues"
            kotlin.jvm.internal.l.g(r0, r1)
            r1 = 322889818(0x133ee85a, float:2.409593E-27)
            r4.z(r1)
            w0.A r1 = p446w0.A.f77935a
            r1 = r24 & 16
            r11 = 0
            if (r1 == 0) goto L25
            I.l0 r1 = new I.l0
            r2 = 7
            r1.<init>(r11, r2)
            r9 = r1
            goto L27
        L25:
            r9 = r21
        L27:
            r1 = r24 & 32
            if (r1 == 0) goto L2f
            xh.S r1 = p482xh.S.f83974a
            r15 = r1
            goto L31
        L2f:
            r15 = r22
        L31:
            kotlin.jvm.internal.F r16 = new kotlin.jvm.internal.F
            r16.<init>()
            kotlin.jvm.internal.F r13 = new kotlin.jvm.internal.F
            r13.<init>()
            r1 = 773894976(0x2e20b340, float:3.6538994E-11)
            r4.z(r1)
            r1 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r4.z(r1)
            java.lang.Object r2 = r4.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r3) goto L62
            z0.S r2 = p506z0.V.f85954a
            ei.e r2 = r4.p()
            z0.e1 r5 = new z0.e1
            r5.<init>(r2)
            z0.I r2 = new z0.I
            r2.<init>(r5)
            r4.t(r2)
        L62:
            r4.N()
            z0.I r2 = (p506z0.I) r2
            Nj.G r14 = r2.f85887a
            r4.N()
            r4.z(r1)
            java.lang.Object r2 = r4.A()
            if (r2 != r3) goto L7c
            z0.C0 r2 = C4.f.h(r11)
            r4.t(r2)
        L7c:
            r4.N()
            r18 = r2
            z0.t0 r18 = (p506z0.InterfaceC7000t0) r18
            r4.z(r1)
            java.lang.Object r1 = r4.A()
            if (r1 != r3) goto L96
            z0.z0 r1 = new z0.z0
            r2 = 2143289344(0x7fc00000, float:NaN)
            r1.<init>(r2)
            r4.t(r1)
        L96:
            r4.N()
            r17 = r1
            z0.q0 r17 = (p506z0.InterfaceC6995q0) r17
            xh.U r10 = new xh.U
            r12 = r10
            r12.<init>(r13, r14, r15, r16, r17, r18)
            r12 = r16
            r14 = r17
            r1 = -532443080(0xffffffffe0439038, float:-5.63673E19)
            r4.z(r1)
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "positionalThreshold"
            xh.q r7 = p482xh.C6872q.f84089a
            kotlin.jvm.internal.l.g(r7, r2)
            java.lang.String r2 = "velocityThreshold"
            xh.r r8 = p482xh.r.f84090a
            kotlin.jvm.internal.l.g(r8, r2)
            xh.j r2 = new xh.j
            r2.<init>(r7, r8, r9, r10)
            L0.u r15 = new L0.u
            xh.i r5 = p482xh.C6864i.f84036a
            r15.<init>(r5, r2)
            xh.c r5 = new xh.c
            r5.<init>(r6, r7, r8, r9, r10)
            r6 = 4
            r2 = r3
            r3 = r5
            r5 = 72
            r7 = r2
            r2 = r15
            java.lang.Object r1 = L0.d.c(r1, r2, r3, r4, r5, r6)
            xh.o r1 = (p482xh.C6870o) r1
            r4.N()
            r13.f62969a = r1
            java.lang.String r2 = "draggableState"
            if (r1 == 0) goto L139
            xh.Y r1 = r1.e()
            xh.V r3 = new xh.V
            r3.<init>(r13, r14, r11)
            p506z0.V.g(r1, r3, r4)
            T r1 = r13.f62969a
            if (r1 == 0) goto L135
            xh.o r1 = (p482xh.C6870o) r1
            r2 = 1931186180(0x731b9004, float:1.2324936E31)
            r4.z(r2)
            z0.E1 r2 = p312p1.C5675o0.f67966h
            java.lang.Object r2 = r4.y(r2)
            O1.c r2 = (O1.c) r2
            r3 = 1157296644(0x44faf204, float:2007.563)
            r4.z(r3)
            boolean r3 = r4.O(r1)
            java.lang.Object r5 = r4.A()
            if (r3 != 0) goto L117
            if (r5 != r7) goto L11f
        L117:
            xh.Q r5 = new xh.Q
            r5.<init>(r1, r0, r2)
            r4.t(r5)
        L11f:
            r4.N()
            xh.Q r5 = (p482xh.Q) r5
            r4.N()
            r12.f62969a = r5
            if (r5 == 0) goto L12f
            r4.N()
            return r5
        L12f:
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.m(r0)
            throw r11
        L135:
            kotlin.jvm.internal.l.m(r2)
            throw r11
        L139:
            kotlin.jvm.internal.l.m(r2)
            throw r11
    }

    public static final p426uj.AbstractC6333z l(Ei.g0 r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r5, r0)
            Ei.k r0 = r5.d()
            java.lang.String r1 = "getContainingDeclaration(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            boolean r1 = r0 instanceof Ei.InterfaceC1076i
            java.lang.String r2 = "getUpperBounds(...)"
            java.lang.String r3 = "getTypeConstructor(...)"
            r4 = 10
            if (r1 == 0) goto L5d
            Ei.i r0 = (Ei.InterfaceC1076i) r0
            uj.Y r0 = r0.i()
            java.util.List r0 = r0.getParameters()
            java.lang.String r1 = "getParameters(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            int r4 = p042bi.p.A(r0, r4)
            r1.<init>(r4)
            java.util.Iterator r0 = r0.iterator()
        L36:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L4d
            java.lang.Object r4 = r0.next()
            Ei.g0 r4 = (Ei.g0) r4
            uj.Y r4 = r4.i()
            kotlin.jvm.internal.l.f(r4, r3)
            r1.add(r4)
            goto L36
        L4d:
            java.util.List r0 = r5.getUpperBounds()
            kotlin.jvm.internal.l.f(r0, r2)
            Bi.m r5 = p232kj.d.e(r5)
            uj.z r5 = d(r1, r0, r5)
            return r5
        L5d:
            boolean r1 = r0 instanceof Ei.InterfaceC1088v
            if (r1 == 0) goto La2
            Ei.v r0 = (Ei.InterfaceC1088v) r0
            java.util.List r0 = r0.getTypeParameters()
            java.lang.String r1 = "getTypeParameters(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            int r4 = p042bi.p.A(r0, r4)
            r1.<init>(r4)
            java.util.Iterator r0 = r0.iterator()
        L7b:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L92
            java.lang.Object r4 = r0.next()
            Ei.g0 r4 = (Ei.g0) r4
            uj.Y r4 = r4.i()
            kotlin.jvm.internal.l.f(r4, r3)
            r1.add(r4)
            goto L7b
        L92:
            java.util.List r0 = r5.getUpperBounds()
            kotlin.jvm.internal.l.f(r0, r2)
            Bi.m r5 = p232kj.d.e(r5)
            uj.z r5 = d(r1, r0, r5)
            return r5
        La2:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unsupported descriptor type to build star projection type based on type parameters of it"
            r5.<init>(r0)
            throw r5
    }

    public static /* synthetic */ boolean m(java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1, com.google.android.gms.internal.play_billing.m3 r2, java.lang.Object r3, java.lang.Object r4) {
        L0:
            boolean r0 = r1.compareAndSet(r2, r3, r4)
            if (r0 == 0) goto L8
            r1 = 1
            return r1
        L8:
            java.lang.Object r0 = r1.get(r2)
            if (r0 == r3) goto L0
            java.lang.Object r0 = r1.get(r2)
            if (r0 == r3) goto L0
            r1 = 0
            return r1
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r0 = this;
            com.google.android.gms.internal.measurement.a5 r0 = com.google.android.gms.internal.measurement.C4565a5.f53684b
            java.lang.Object r0 = r0.get()
            com.google.android.gms.internal.measurement.d5 r0 = (com.google.android.gms.internal.measurement.InterfaceC4586d5) r0
            boolean r0 = r0.a()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }
}
