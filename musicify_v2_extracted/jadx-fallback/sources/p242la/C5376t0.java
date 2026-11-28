package p242la;

/* JADX INFO: renamed from: la.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5376t0 {

    /* JADX INFO: renamed from: la.t0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<S.InterfaceC2050b1, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f64178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f64179b;

        public a(int r1, long r2) {
                r0 = this;
                r0.<init>()
                r0.f64178a = r1
                r0.f64179b = r2
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.InterfaceC2050b1 r11, p506z0.InterfaceC6988n r12, java.lang.Integer r13) {
                r10 = this;
                S.b1 r11 = (S.InterfaceC2050b1) r11
                r7 = r12
                z0.n r7 = (p506z0.InterfaceC6988n) r7
                java.lang.Number r13 = (java.lang.Number) r13
                int r12 = r13.intValue()
                java.lang.String r13 = "$this$Button"
                kotlin.jvm.internal.l.g(r11, r13)
                r11 = r12 & 17
                r12 = 16
                if (r11 != r12) goto L21
                boolean r11 = r7.j()
                if (r11 != 0) goto L1d
                goto L21
            L1d:
                r7.I()
                goto L3d
            L21:
                int r11 = r10.f64178a
                r12 = 0
                Z0.c r0 = p411u1.c.a(r11, r7, r12)
                m1.k$a$e r4 = p252m1.InterfaceC5453k.a.f64980b
                V0.r r6 = new V0.r
                long r10 = r10.f64179b
                r12 = 5
                r6.<init>(r10, r12)
                r8 = 24632(0x6038, float:3.4517E-41)
                r9 = 44
                r1 = 0
                r2 = 0
                r3 = 0
                r5 = 0
                K.A0.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            L3d:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }
    }

    public static final void a(p308oi.a<kotlin.Unit> r21, int r22, java.lang.String r23, long r24, long r26, float r28, O0.i r29, boolean r30, p506z0.InterfaceC6988n r31, int r32, int r33) {
            r0 = r21
            r13 = r22
            r14 = r23
            r3 = r24
            r15 = r28
            r11 = r32
            java.lang.String r1 = "onClick"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.String r1 = "label"
            kotlin.jvm.internal.l.g(r14, r1)
            r1 = -463224102(0xffffffffe463c2da, float:-1.6805806E22)
            r2 = r31
            z0.q r9 = r2.i(r1)
            r1 = r11 & 6
            if (r1 != 0) goto L2e
            boolean r1 = r9.C(r0)
            if (r1 == 0) goto L2b
            r1 = 4
            goto L2c
        L2b:
            r1 = 2
        L2c:
            r1 = r1 | r11
            goto L2f
        L2e:
            r1 = r11
        L2f:
            r2 = r11 & 48
            if (r2 != 0) goto L3f
            boolean r2 = r9.e(r13)
            if (r2 == 0) goto L3c
            r2 = 32
            goto L3e
        L3c:
            r2 = 16
        L3e:
            r1 = r1 | r2
        L3f:
            r2 = r11 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L4f
            boolean r2 = r9.O(r14)
            if (r2 == 0) goto L4c
            r2 = 256(0x100, float:3.59E-43)
            goto L4e
        L4c:
            r2 = 128(0x80, float:1.8E-43)
        L4e:
            r1 = r1 | r2
        L4f:
            r2 = r11 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L5f
            boolean r2 = r9.f(r3)
            if (r2 == 0) goto L5c
            r2 = 2048(0x800, float:2.87E-42)
            goto L5e
        L5c:
            r2 = 1024(0x400, float:1.435E-42)
        L5e:
            r1 = r1 | r2
        L5f:
            r2 = r11 & 24576(0x6000, float:3.4438E-41)
            r6 = r26
            if (r2 != 0) goto L71
            boolean r2 = r9.f(r6)
            if (r2 == 0) goto L6e
            r2 = 16384(0x4000, float:2.2959E-41)
            goto L70
        L6e:
            r2 = 8192(0x2000, float:1.148E-41)
        L70:
            r1 = r1 | r2
        L71:
            r2 = 196608(0x30000, float:2.75506E-40)
            r2 = r2 & r11
            if (r2 != 0) goto L82
            boolean r2 = r9.d(r15)
            if (r2 == 0) goto L7f
            r2 = 131072(0x20000, float:1.83671E-40)
            goto L81
        L7f:
            r2 = 65536(0x10000, float:9.1835E-41)
        L81:
            r1 = r1 | r2
        L82:
            r2 = 1572864(0x180000, float:2.204052E-39)
            r2 = r2 | r1
            r12 = r33
            r8 = r12 & 128(0x80, float:1.8E-43)
            if (r8 == 0) goto L91
            r2 = 14155776(0xd80000, float:1.9836467E-38)
            r2 = r2 | r1
        L8e:
            r1 = r30
            goto La4
        L91:
            r1 = 12582912(0xc00000, float:1.7632415E-38)
            r1 = r1 & r11
            if (r1 != 0) goto L8e
            r1 = r30
            boolean r10 = r9.c(r1)
            if (r10 == 0) goto La1
            r10 = 8388608(0x800000, float:1.1754944E-38)
            goto La3
        La1:
            r10 = 4194304(0x400000, float:5.877472E-39)
        La3:
            r2 = r2 | r10
        La4:
            r10 = 4793491(0x492493, float:6.717112E-39)
            r10 = r10 & r2
            r5 = 4793490(0x492492, float:6.71711E-39)
            if (r10 != r5) goto Lbc
            boolean r5 = r9.j()
            if (r5 != 0) goto Lb4
            goto Lbc
        Lb4:
            r9.I()
            r20 = r29
            r10 = r1
            goto L151
        Lbc:
            O0.i$a r5 = O0.i.a.f14365a
            if (r8 == 0) goto Lc3
            r16 = 1
            goto Lc5
        Lc3:
            r16 = r1
        Lc5:
            O0.i r1 = S.C2062f1.n(r5, r15)
            if (r16 == 0) goto Lce
            r8 = 1065353216(0x3f800000, float:1.0)
            goto Ld1
        Lce:
            r8 = 1051931443(0x3eb33333, float:0.35)
        Ld1:
            O0.i r1 = R6.b.d(r1, r8)
            r8 = 89586067(0x556f993, float:1.0108071E-35)
            r9.P(r8)
            r8 = r2 & 896(0x380, float:1.256E-42)
            r10 = 256(0x100, float:3.59E-43)
            if (r8 != r10) goto Le3
            r8 = 1
            goto Le4
        Le3:
            r8 = 0
        Le4:
            java.lang.Object r10 = r9.A()
            if (r8 != 0) goto Lee
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r10 != r8) goto Lf7
        Lee:
            U5.B r10 = new U5.B
            r8 = 2
            r10.<init>(r14, r8)
            r9.t(r10)
        Lf7:
            oi.l r10 = (p308oi.l) r10
            r8 = 0
            r9.Y(r8)
            O0.i r17 = p447w1.v.b(r1, r8, r10)
            a0.g r18 = p003a0.h.f28635a
            r10 = 0
            r1 = r5
            r5 = r26
            r19 = r8
            r7 = r24
            r20 = r1
            r0 = r19
            r19 = r2
            r1 = r26
            w0.B r5 = p446w0.C.a(r1, r3, r5, r7, r9, r10)
            r1 = r3
            float r0 = (float) r0
            r3 = 30
            w0.F r3 = p446w0.C.b(r0, r3)
            S.T0 r7 = new S.T0
            r7.<init>(r0, r0, r0, r0)
            la.t0$a r0 = new la.t0$a
            r0.<init>(r13, r1)
            r4 = -241548598(0xfffffffff19a42ca, float:-1.5277259E30)
            r6 = 1
            H0.h r0 = H0.i.c(r4, r6, r0, r9)
            r4 = r19 & 14
            r6 = 817889280(0x30c00000, float:1.3969839E-9)
            r4 = r4 | r6
            int r6 = r19 >> 15
            r6 = r6 & 896(0x380, float:1.256E-42)
            r4 = r4 | r6
            r6 = 0
            r8 = 0
            r12 = 320(0x140, float:4.48E-43)
            r11 = r4
            r4 = r5
            r10 = r9
            r2 = r16
            r1 = r17
            r9 = r0
            r5 = r3
            r3 = r18
            r0 = r21
            p446w0.L.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r9 = r10
            r10 = r2
        L151:
            z0.S0 r0 = r9.a0()
            if (r0 == 0) goto L16f
            r1 = r0
            la.s0 r0 = new la.s0
            r4 = r24
            r6 = r26
            r11 = r32
            r12 = r33
            r2 = r13
            r3 = r14
            r8 = r15
            r9 = r20
            r13 = r1
            r1 = r21
            r0.<init>(r1, r2, r3, r4, r6, r8, r9, r10, r11, r12)
            r13.f85921d = r0
        L16f:
            return
    }

    public static final void b(int r26, O0.i.a r27, java.lang.String r28, p506z0.InterfaceC6988n r29) {
            r0 = r26
            r1 = r28
            java.lang.String r2 = "title"
            kotlin.jvm.internal.l.g(r1, r2)
            r2 = 1124777993(0x430ac009, float:138.75014)
            r3 = r29
            z0.q r2 = r3.i(r2)
            boolean r3 = r2.O(r1)
            if (r3 == 0) goto L1a
            r3 = 4
            goto L1b
        L1a:
            r3 = 2
        L1b:
            r3 = r3 | r0
            r3 = r3 | 48
            r4 = r3 & 19
            r5 = 18
            if (r4 != r5) goto L33
            boolean r4 = r2.j()
            if (r4 != 0) goto L2b
            goto L33
        L2b:
            r2.I()
            r22 = r2
            r2 = r27
            goto L70
        L33:
            O0.i$a r4 = O0.i.a.f14365a
            z0.E1 r5 = Rb.n.f17010e
            java.lang.Object r5 = r2.y(r5)
            bc.g r5 = (p036bc.g) r5
            g8.a r5 = r5.f35699b
            z1.X r21 = r5.d(r2)
            r22 = r2
            r5 = r3
            r2 = r4
            long r3 = Rb.C1872a.f(r22)
            K1.h r13 = new K1.h
            r6 = 3
            r13.<init>(r6)
            r23 = r5 & 126(0x7e, float:1.77E-43)
            r19 = 1
            r20 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r14 = 0
            r16 = 2
            r17 = 0
            r18 = 2
            r24 = 221568(0x36180, float:3.10483E-40)
            r25 = 76792(0x12bf8, float:1.07609E-40)
            p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
        L70:
            z0.S0 r3 = r22.a0()
            if (r3 == 0) goto L7d
            com.apple.android.music.commerce.activities.h r4 = new com.apple.android.music.commerce.activities.h
            r4.<init>(r1, r2, r0)
            r3.f85921d = r4
        L7d:
            return
    }

    public static final void c(O0.i.a r23, java.lang.String r24, p268mh.C5525w r25, p308oi.a r26, p506z0.InterfaceC6988n r27, int r28) {
            r2 = r24
            r3 = r25
            r4 = r26
            r0 = r28
            java.lang.String r1 = "text"
            kotlin.jvm.internal.l.g(r2, r1)
            r1 = 1858623110(0x6ec85686, float:3.1000801E28)
            r5 = r27
            z0.q r1 = r5.i(r1)
            r5 = r0 | 6
            r6 = r0 & 48
            r7 = 32
            if (r6 != 0) goto L29
            boolean r6 = r1.O(r2)
            if (r6 == 0) goto L26
            r6 = r7
            goto L28
        L26:
            r6 = 16
        L28:
            r5 = r5 | r6
        L29:
            r6 = r0 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L39
            boolean r6 = r1.O(r3)
            if (r6 == 0) goto L36
            r6 = 256(0x100, float:3.59E-43)
            goto L38
        L36:
            r6 = 128(0x80, float:1.8E-43)
        L38:
            r5 = r5 | r6
        L39:
            r6 = r0 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L49
            boolean r6 = r1.C(r4)
            if (r6 == 0) goto L46
            r6 = 2048(0x800, float:2.87E-42)
            goto L48
        L46:
            r6 = 1024(0x400, float:1.435E-42)
        L48:
            r5 = r5 | r6
        L49:
            r6 = r5 & 1171(0x493, float:1.641E-42)
            r8 = 1170(0x492, float:1.64E-42)
            if (r6 != r8) goto L5e
            boolean r6 = r1.j()
            if (r6 != 0) goto L56
            goto L5e
        L56:
            r1.I()
            r8 = r1
            r1 = r23
            goto L155
        L5e:
            O0.i$a r4 = O0.i.a.f14365a
            long r10 = Rb.C1872a.f(r1)
            la.r0 r12 = new la.r0
            long r8 = V0.C2558y.f23307e
            r12.<init>(r8)
            float r6 = p242la.F1.f63544c
            a0.g r6 = p003a0.h.a(r6)
            r8 = 2132019683(0x7f1409e3, float:1.9677708E38)
            java.lang.String r8 = O1.q.s(r1, r8)
            O0.i r6 = Kf.f.f(r4, r6)
            r9 = 2145161160(0x7fdc8fc8, float:NaN)
            r1.P(r9)
            r5 = r5 & 112(0x70, float:1.57E-43)
            r13 = 1
            r14 = 0
            if (r5 != r7) goto L8a
            r5 = r13
            goto L8b
        L8a:
            r5 = r14
        L8b:
            java.lang.Object r7 = r1.A()
            if (r5 != 0) goto L95
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r5) goto L9e
        L95:
            F7.e r7 = new F7.e
            r5 = 6
            r7.<init>(r2, r5)
            r1.t(r7)
        L9e:
            oi.l r7 = (p308oi.l) r7
            r1.Y(r14)
            O0.i r15 = p447w1.v.b(r6, r13, r7)
            if (r26 == 0) goto Lbc
            w1.l r7 = new w1.l
            r7.<init>(r14)
            r9 = 9
            r5 = 0
            r6 = r8
            r8 = r26
            O0.i r5 = K.U.c(r4, r5, r6, r7, r8, r9)
            r16 = r4
            r4 = r5
            goto Lbe
        Lbc:
            r16 = r4
        Lbe:
            O0.i r4 = r15.d1(r4)
            O0.e r5 = O0.c.a.f14339a
            m1.a0 r5 = S.C2076l.d(r5, r14)
            long r6 = r1.f86140T
            int r6 = java.lang.Long.hashCode(r6)
            z0.J0 r7 = r1.T()
            O0.i r4 = O0.h.c(r4, r1)
            o1.g$a r8 = p291o1.InterfaceC5563g.f66765I
            r8.getClass()
            o1.E$a r8 = p291o1.InterfaceC5563g.a.f66767b
            r1.G()
            boolean r9 = r1.f86139S
            if (r9 == 0) goto Le8
            r1.H(r8)
            goto Leb
        Le8:
            r1.r()
        Leb:
            o1.g$a$c r8 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r8, r1)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r7, r5, r1)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r1, r5, r6)
            o1.g$a$a r5 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r1, r5)
            o1.g$a$d r5 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r5, r1)
            S.q r4 = S.C2086q.f18836a
            r5 = -373234573(0xffffffffe9c0e473, float:-2.9149072E25)
            r1.P(r5)
            boolean r5 = Rb.I.e(r1)
            if (r5 == 0) goto L135
            O0.i r4 = r4.b()
            mh.x r17 = new mh.x
            long r20 = V0.C2558y.f23310h
            bi.x r22 = p042bi.x.f36258a
            r5 = 20
            float r5 = (float) r5
            r19 = 24
            r18 = r5
            r17.<init>(r18, r19, r20, r22)
            r5 = r17
            r6 = 4
            r7 = 0
            O0.i r4 = p268mh.C5511h.b(r4, r3, r5, r7, r6)
            E1.M.c(r4, r1)
        L135:
            r1.Y(r14)
            la.u0 r4 = new la.u0
            r4.<init>(r10, r2)
            r5 = -41464357(0xfffffffffd874ddb, float:-2.2481254E37)
            H0.h r7 = H0.i.c(r5, r13, r4, r1)
            r4 = 0
            r6 = 0
            r9 = 1600896(0x186d80, float:2.243333E-39)
            r10 = 33
            r8 = r1
            r5 = r12
            Ub.r.a(r4, r5, r6, r7, r8, r9, r10)
            r8.Y(r13)
            r1 = r16
        L155:
            z0.S0 r7 = r8.a0()
            if (r7 == 0) goto L167
            Ba.c r0 = new Ba.c
            r6 = 1
            r4 = r26
            r5 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L167:
            return
    }
}
