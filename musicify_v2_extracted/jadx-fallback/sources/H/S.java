package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S {
    public static final void a(I.C0 r19, p308oi.l r20, O0.i r21, H.M0 r22, H.O0 r23, p308oi.p r24, H0.h r25, p506z0.InterfaceC6988n r26, int r27) {
            r1 = r19
            r2 = r20
            r3 = r21
            r6 = r24
            r7 = r25
            r8 = r27
            r0 = 0
            r4 = 1
            r5 = 1912839215(0x72039c2f, float:2.6068064E30)
            r9 = r26
            z0.q r13 = r9.i(r5)
            r5 = r8 & 6
            r9 = 4
            if (r5 != 0) goto L27
            boolean r5 = r13.O(r1)
            if (r5 == 0) goto L24
            r5 = r9
            goto L25
        L24:
            r5 = 2
        L25:
            r5 = r5 | r8
            goto L28
        L27:
            r5 = r8
        L28:
            r10 = r8 & 48
            if (r10 != 0) goto L38
            boolean r10 = r13.C(r2)
            if (r10 == 0) goto L35
            r10 = 32
            goto L37
        L35:
            r10 = 16
        L37:
            r5 = r5 | r10
        L38:
            r10 = r8 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L48
            boolean r10 = r13.O(r3)
            if (r10 == 0) goto L45
            r10 = 256(0x100, float:3.59E-43)
            goto L47
        L45:
            r10 = 128(0x80, float:1.8E-43)
        L47:
            r5 = r5 | r10
        L48:
            r10 = r8 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L5b
            r10 = r22
            boolean r11 = r13.O(r10)
            if (r11 == 0) goto L57
            r11 = 2048(0x800, float:2.87E-42)
            goto L59
        L57:
            r11 = 1024(0x400, float:1.435E-42)
        L59:
            r5 = r5 | r11
            goto L5d
        L5b:
            r10 = r22
        L5d:
            r11 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L70
            r11 = r23
            boolean r12 = r13.O(r11)
            if (r12 == 0) goto L6c
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L6e
        L6c:
            r12 = 8192(0x2000, float:1.148E-41)
        L6e:
            r5 = r5 | r12
            goto L72
        L70:
            r11 = r23
        L72:
            r12 = 196608(0x30000, float:2.75506E-40)
            r12 = r12 & r8
            if (r12 != 0) goto L83
            boolean r12 = r13.C(r6)
            if (r12 == 0) goto L80
            r12 = 131072(0x20000, float:1.83671E-40)
            goto L82
        L80:
            r12 = 65536(0x10000, float:9.1835E-41)
        L82:
            r5 = r5 | r12
        L83:
            r12 = 1572864(0x180000, float:2.204052E-39)
            r5 = r5 | r12
            r12 = 12582912(0xc00000, float:1.7632415E-38)
            r12 = r12 & r8
            if (r12 != 0) goto L97
            boolean r12 = r13.C(r7)
            if (r12 == 0) goto L94
            r12 = 8388608(0x800000, float:1.1754944E-38)
            goto L96
        L94:
            r12 = 4194304(0x400000, float:5.877472E-39)
        L96:
            r5 = r5 | r12
        L97:
            r12 = 4793491(0x492493, float:6.717112E-39)
            r12 = r12 & r5
            r14 = 4793490(0x492492, float:6.71711E-39)
            if (r12 == r14) goto La2
            r12 = r4
            goto La3
        La2:
            r12 = r0
        La3:
            r14 = r5 & 1
            boolean r12 = r13.s(r14, r12)
            if (r12 == 0) goto L2d9
            z0.C0 r12 = r1.f6561d
            java.lang.Object r12 = r12.getValue()
            java.lang.Object r12 = r2.invoke(r12)
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            r14 = -272333293(0xffffffffefc48613, float:-1.216423E29)
            I.b0 r15 = r1.f6558a
            if (r12 != 0) goto Le9
            z0.C0 r12 = r15.f6712b
            java.lang.Object r12 = r12.getValue()
            java.lang.Object r12 = r2.invoke(r12)
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 != 0) goto Le9
            boolean r12 = r1.f()
            if (r12 != 0) goto Le9
            boolean r12 = r1.c()
            if (r12 == 0) goto Le1
            goto Le9
        Le1:
            r13.P(r14)
            r13.Y(r0)
            goto L2dc
        Le9:
            r12 = -232413539(0xfffffffff225a69d, float:-3.2810528E30)
            r13.P(r12)
            r12 = r5 & 14
            r16 = r12 | 48
            r4 = r16 & 14
            r14 = r4 ^ 6
            if (r14 <= r9) goto Lff
            boolean r14 = r13.O(r1)
            if (r14 != 0) goto L103
        Lff:
            r14 = r16 & 6
            if (r14 != r9) goto L105
        L103:
            r14 = 1
            goto L106
        L105:
            r14 = r0
        L106:
            java.lang.Object r9 = r13.A()
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r14 != 0) goto L110
            if (r9 != r0) goto L119
        L110:
            z0.C0 r9 = r15.f6712b
            java.lang.Object r9 = r9.getValue()
            r13.t(r9)
        L119:
            boolean r14 = r1.f()
            if (r14 == 0) goto L125
            z0.C0 r9 = r15.f6712b
            java.lang.Object r9 = r9.getValue()
        L125:
            r14 = 1844425648(0x6defb3b0, float:9.273018E27)
            r13.P(r14)
            H.m0 r9 = h(r1, r2, r9, r13)
            r15 = 0
            r13.Y(r15)
            z0.C0 r15 = r1.f6561d
            java.lang.Object r15 = r15.getValue()
            r13.P(r14)
            H.m0 r14 = h(r1, r2, r15, r13)
            r15 = 0
            r13.Y(r15)
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            I.H0 r15 = I.P0.f6663a
            r15 = r4 & 14
            r15 = r15 ^ 6
            r2 = 4
            if (r15 <= r2) goto L155
            boolean r16 = r13.O(r1)
            if (r16 != 0) goto L158
        L155:
            r17 = r4
            goto L15b
        L158:
            r17 = r4
            goto L15f
        L15b:
            r4 = r17 & 6
            if (r4 != r2) goto L161
        L15f:
            r2 = 1
            goto L162
        L161:
            r2 = 0
        L162:
            java.lang.Object r4 = r13.A()
            if (r2 != 0) goto L16e
            if (r4 != r0) goto L16b
            goto L16e
        L16b:
            r18 = r5
            goto L18a
        L16e:
            I.C0 r4 = new I.C0
            I.b0 r2 = new I.b0
            r2.<init>(r9)
            r18 = r5
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r8 = r1.f6560c
            java.lang.String r10 = " > EnterExitTransition"
            java.lang.String r5 = J3.B.a(r5, r8, r10)
            r4.<init>(r2, r1, r5)
            r13.t(r4)
        L18a:
            I.C0 r4 = (I.C0) r4
            r2 = 4
            if (r15 <= r2) goto L195
            boolean r5 = r13.O(r1)
            if (r5 != 0) goto L199
        L195:
            r5 = r17 & 6
            if (r5 != r2) goto L19b
        L199:
            r2 = 1
            goto L19c
        L19b:
            r2 = 0
        L19c:
            boolean r5 = r13.O(r4)
            r2 = r2 | r5
            java.lang.Object r5 = r13.A()
            if (r2 != 0) goto L1a9
            if (r5 != r0) goto L1b2
        L1a9:
            I.F0 r5 = new I.F0
            r15 = 0
            r5.<init>(r1, r15, r4)
            r13.t(r5)
        L1b2:
            oi.l r5 = (p308oi.l) r5
            p506z0.V.c(r4, r5, r13)
            boolean r2 = r1.f()
            if (r2 == 0) goto L1c1
            r4.i(r9, r14)
            goto L1cb
        L1c1:
            r4.j(r14)
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            z0.C0 r5 = r4.f6568k
            r5.setValue(r2)
        L1cb:
            z0.t0 r2 = C4.f.j(r6, r13)
            I.b0 r5 = r4.f6558a
            z0.C0 r5 = r5.f6712b
            java.lang.Object r5 = r5.getValue()
            z0.C0 r8 = r4.f6561d
            java.lang.Object r9 = r8.getValue()
            java.lang.Object r5 = r6.invoke(r5, r9)
            boolean r9 = r13.O(r4)
            boolean r10 = r13.O(r2)
            r9 = r9 | r10
            java.lang.Object r10 = r13.A()
            if (r9 != 0) goto L1f2
            if (r10 != r0) goto L1fb
        L1f2:
            H.C r10 = new H.C
            r9 = 0
            r10.<init>(r4, r2, r9)
            r13.t(r10)
        L1fb:
            oi.p r10 = (p308oi.p) r10
            z0.t0 r2 = C4.f.i(r5, r10, r13)
            I.b0 r5 = r4.f6558a
            z0.C0 r5 = r5.f6712b
            java.lang.Object r5 = r5.getValue()
            H.m0 r9 = H.EnumC1176m0.PostExit
            if (r5 != r9) goto L22d
            java.lang.Object r5 = r8.getValue()
            if (r5 != r9) goto L22d
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L220
            goto L22d
        L220:
            r2 = -272333293(0xffffffffefc48613, float:-1.216423E29)
            r13.P(r2)
            r15 = 0
            r13.Y(r15)
            r15 = 0
            goto L2d5
        L22d:
            r2 = -231383533(0xfffffffff2355e13, float:-3.592353E30)
            r13.P(r2)
            r2 = 4
            if (r12 != r2) goto L238
            r2 = 1
            goto L239
        L238:
            r2 = 0
        L239:
            java.lang.Object r5 = r13.A()
            if (r2 != 0) goto L241
            if (r5 != r0) goto L249
        L241:
            H.V r5 = new H.V
            r5.<init>(r4)
            r13.t(r5)
        L249:
            H.V r5 = (H.V) r5
            int r2 = r18 >> 6
            r8 = r2 & 112(0x70, float:1.57E-43)
            r8 = r8 | 24576(0x6000, float:3.4438E-41)
            r2 = r2 & 896(0x380, float:1.256E-42)
            r14 = r8 | r2
            java.lang.String r12 = "Built-in"
            r10 = r22
            r9 = r4
            O0.i r2 = H.C1182p0.a(r9, r10, r11, r12, r13, r14)
            r4 = -7432681(0xffffffffff8e9617, float:NaN)
            r13.P(r4)
            r15 = 0
            r13.Y(r15)
            O0.i$a r4 = O0.i.a.f14365a
            O0.i r2 = r2.d1(r4)
            O0.i r2 = r3.d1(r2)
            java.lang.Object r4 = r13.A()
            if (r4 != r0) goto L280
            H.A r4 = new H.A
            r4.<init>(r5)
            r13.t(r4)
        L280:
            H.A r4 = (H.A) r4
            long r8 = r13.f86140T
            int r0 = java.lang.Long.hashCode(r8)
            z0.J0 r8 = r13.T()
            O0.i r2 = O0.h.c(r2, r13)
            o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
            r9.getClass()
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            r13.G()
            boolean r10 = r13.f86139S
            if (r10 == 0) goto L2a2
            r13.H(r9)
            goto L2a5
        L2a2:
            r13.r()
        L2a5:
            o1.g$a$c r9 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r4, r9, r13)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r8, r4, r13)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r13, r0, r4)
            o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r13, r0)
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r0, r13)
            int r0 = r18 >> 18
            r0 = r0 & 112(0x70, float:1.57E-43)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r7.invoke(r5, r13, r0)
            r0 = 1
            r13.Y(r0)
            r15 = 0
            r13.Y(r15)
        L2d5:
            r13.Y(r15)
            goto L2dc
        L2d9:
            r13.I()
        L2dc:
            z0.S0 r9 = r13.a0()
            if (r9 == 0) goto L2f1
            H.B r0 = new H.B
            r2 = r20
            r4 = r22
            r5 = r23
            r8 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L2f1:
            return
    }

    public static final void b(I.C1230b0 r16, O0.i.a r17, H.N0 r18, H.P0 r19, java.lang.String r20, H0.h r21, p506z0.InterfaceC6988n r22, int r23) {
            r1 = r16
            r7 = r23
            r0 = 657024243(0x272964f3, float:2.3508186E-15)
            r2 = r22
            z0.q r14 = r2.i(r0)
            r0 = r7 & 6
            if (r0 != 0) goto L25
            r0 = r7 & 8
            if (r0 != 0) goto L1a
            boolean r0 = r14.O(r1)
            goto L1e
        L1a:
            boolean r0 = r14.C(r1)
        L1e:
            if (r0 == 0) goto L22
            r0 = 4
            goto L23
        L22:
            r0 = 2
        L23:
            r0 = r0 | r7
            goto L26
        L25:
            r0 = r7
        L26:
            r0 = r0 | 48
            r2 = r7 & 384(0x180, float:5.38E-43)
            r11 = r18
            if (r2 != 0) goto L3a
            boolean r2 = r14.O(r11)
            if (r2 == 0) goto L37
            r2 = 256(0x100, float:3.59E-43)
            goto L39
        L37:
            r2 = 128(0x80, float:1.8E-43)
        L39:
            r0 = r0 | r2
        L3a:
            r2 = r7 & 3072(0xc00, float:4.305E-42)
            r12 = r19
            if (r2 != 0) goto L4c
            boolean r2 = r14.O(r12)
            if (r2 == 0) goto L49
            r2 = 2048(0x800, float:2.87E-42)
            goto L4b
        L49:
            r2 = 1024(0x400, float:1.435E-42)
        L4b:
            r0 = r0 | r2
        L4c:
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
            r2 = 196608(0x30000, float:2.75506E-40)
            r2 = r2 & r7
            r13 = r21
            if (r2 != 0) goto L61
            boolean r2 = r14.C(r13)
            if (r2 == 0) goto L5e
            r2 = 131072(0x20000, float:1.83671E-40)
            goto L60
        L5e:
            r2 = 65536(0x10000, float:9.1835E-41)
        L60:
            r0 = r0 | r2
        L61:
            r2 = 74899(0x12493, float:1.04956E-40)
            r2 = r2 & r0
            r3 = 74898(0x12492, float:1.04954E-40)
            if (r2 == r3) goto L6c
            r2 = 1
            goto L6d
        L6c:
            r2 = 0
        L6d:
            r3 = r0 & 1
            boolean r2 = r14.s(r3, r2)
            if (r2 == 0) goto Lad
            O0.i$a r10 = O0.i.a.f14365a
            r2 = r0 & 14
            int r3 = r0 >> 9
            r3 = r3 & 112(0x70, float:1.57E-43)
            r2 = r2 | r3
            java.lang.String r3 = "AnimatedVisibility"
            I.C0 r8 = I.P0.d(r1, r3, r14, r2)
            java.lang.Object r2 = r14.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r4) goto L91
            H.L r2 = H.L.f5638a
            r14.t(r2)
        L91:
            r9 = r2
            oi.l r9 = (p308oi.l) r9
            int r2 = r0 << 3
            r4 = r2 & 896(0x380, float:1.256E-42)
            r4 = r4 | 48
            r5 = r2 & 7168(0x1c00, float:1.0045E-41)
            r4 = r4 | r5
            r5 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r5
            r2 = r2 | r4
            r4 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r4
            r15 = r2 | r0
            g(r8, r9, r10, r11, r12, r13, r14, r15)
            r5 = r3
            r2 = r10
            goto Lb4
        Lad:
            r14.I()
            r2 = r17
            r5 = r20
        Lb4:
            z0.S0 r8 = r14.a0()
            if (r8 == 0) goto Lc7
            H.M r0 = new H.M
            r3 = r18
            r4 = r19
            r6 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        Lc7:
            return
    }

    public static final void c(boolean r16, O0.i.a r17, H.N0 r18, H.P0 r19, java.lang.String r20, H0.h r21, p506z0.InterfaceC6988n r22, int r23) {
            r0 = 234057107(0xdf36d93, float:1.500241E-30)
            r1 = r22
            z0.q r7 = r1.i(r0)
            r9 = r16
            boolean r0 = r7.c(r9)
            if (r0 == 0) goto L14
            r0 = 32
            goto L16
        L14:
            r0 = 16
        L16:
            r0 = r23 | r0
            r1 = 196992(0x30180, float:2.76045E-40)
            r0 = r0 | r1
            r1 = 599185(0x92491, float:8.39637E-40)
            r1 = r1 & r0
            r2 = 599184(0x92490, float:8.39636E-40)
            r3 = 0
            if (r1 == r2) goto L28
            r1 = 1
            goto L29
        L28:
            r1 = r3
        L29:
            r2 = r0 & 1
            boolean r1 = r7.s(r2, r1)
            if (r1 == 0) goto L63
            O0.i$a r1 = O0.i.a.f14365a
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r9)
            int r0 = r0 >> 3
            r0 = r0 & 14
            r0 = r0 | 48
            java.lang.String r10 = "AnimatedVisibility"
            I.C0 r0 = I.P0.e(r2, r10, r7, r0, r3)
            java.lang.Object r2 = r7.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r3) goto L50
            H.H r2 = H.H.f5618a
            r7.t(r2)
        L50:
            oi.l r2 = (p308oi.l) r2
            r8 = 224688(0x36db0, float:3.14855E-40)
            r4 = r18
            r5 = r19
            r6 = r21
            r3 = r1
            r1 = r0
            g(r1, r2, r3, r4, r5, r6, r7, r8)
            r13 = r10
            r10 = r3
            goto L6a
        L63:
            r7.I()
            r10 = r17
            r13 = r20
        L6a:
            z0.S0 r0 = r7.a0()
            if (r0 == 0) goto L7f
            H.I r8 = new H.I
            r11 = r18
            r12 = r19
            r14 = r21
            r15 = r23
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            r0.f85921d = r8
        L7f:
            return
    }

    public static final void d(boolean r16, O0.i r17, H.N0 r18, H.P0 r19, java.lang.String r20, H0.h r21, p506z0.InterfaceC6988n r22, int r23, int r24) {
            r7 = r23
            r0 = -1448730565(0xffffffffa9a6203b, float:-7.377472E-14)
            r1 = r22
            z0.q r14 = r1.i(r0)
            r0 = r7 & 6
            r1 = r16
            if (r0 != 0) goto L1c
            boolean r0 = r14.c(r1)
            if (r0 == 0) goto L19
            r0 = 4
            goto L1a
        L19:
            r0 = 2
        L1a:
            r0 = r0 | r7
            goto L1d
        L1c:
            r0 = r7
        L1d:
            r2 = r24 & 2
            if (r2 == 0) goto L26
            r0 = r0 | 48
        L23:
            r3 = r17
            goto L38
        L26:
            r3 = r7 & 48
            if (r3 != 0) goto L23
            r3 = r17
            boolean r4 = r14.O(r3)
            if (r4 == 0) goto L35
            r4 = 32
            goto L37
        L35:
            r4 = 16
        L37:
            r0 = r0 | r4
        L38:
            r4 = r7 & 384(0x180, float:5.38E-43)
            r11 = r18
            if (r4 != 0) goto L4a
            boolean r4 = r14.O(r11)
            if (r4 == 0) goto L47
            r4 = 256(0x100, float:3.59E-43)
            goto L49
        L47:
            r4 = 128(0x80, float:1.8E-43)
        L49:
            r0 = r0 | r4
        L4a:
            r4 = r7 & 3072(0xc00, float:4.305E-42)
            r12 = r19
            if (r4 != 0) goto L5c
            boolean r4 = r14.O(r12)
            if (r4 == 0) goto L59
            r4 = 2048(0x800, float:2.87E-42)
            goto L5b
        L59:
            r4 = 1024(0x400, float:1.435E-42)
        L5b:
            r0 = r0 | r4
        L5c:
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
            r4 = 196608(0x30000, float:2.75506E-40)
            r4 = r4 & r7
            r13 = r21
            if (r4 != 0) goto L71
            boolean r4 = r14.C(r13)
            if (r4 == 0) goto L6e
            r4 = 131072(0x20000, float:1.83671E-40)
            goto L70
        L6e:
            r4 = 65536(0x10000, float:9.1835E-41)
        L70:
            r0 = r0 | r4
        L71:
            r4 = 74899(0x12493, float:1.04956E-40)
            r4 = r4 & r0
            r5 = 74898(0x12492, float:1.04954E-40)
            r6 = 0
            if (r4 == r5) goto L7d
            r4 = 1
            goto L7e
        L7d:
            r4 = r6
        L7e:
            r5 = r0 & 1
            boolean r4 = r14.s(r5, r4)
            if (r4 == 0) goto Lc7
            if (r2 == 0) goto L8c
            O0.i$a r2 = O0.i.a.f14365a
            r10 = r2
            goto L8d
        L8c:
            r10 = r3
        L8d:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            r3 = r0 & 14
            int r4 = r0 >> 9
            r4 = r4 & 112(0x70, float:1.57E-43)
            r3 = r3 | r4
            java.lang.String r4 = "AnimatedVisibility"
            I.C0 r8 = I.P0.e(r2, r4, r14, r3, r6)
            java.lang.Object r2 = r14.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r3) goto Lab
            H.D r2 = H.D.f5598a
            r14.t(r2)
        Lab:
            r9 = r2
            oi.l r9 = (p308oi.l) r9
            int r2 = r0 << 3
            r3 = r2 & 896(0x380, float:1.256E-42)
            r3 = r3 | 48
            r5 = r2 & 7168(0x1c00, float:1.0045E-41)
            r3 = r3 | r5
            r5 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r5
            r2 = r2 | r3
            r3 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r3
            r15 = r2 | r0
            g(r8, r9, r10, r11, r12, r13, r14, r15)
            r5 = r4
            r2 = r10
            goto Lcd
        Lc7:
            r14.I()
            r5 = r20
            r2 = r3
        Lcd:
            z0.S0 r9 = r14.a0()
            if (r9 == 0) goto Le2
            H.G r0 = new H.G
            r3 = r18
            r4 = r19
            r6 = r21
            r8 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        Le2:
            return
    }

    public static final void e(I.C1230b0 r11, O0.i.a r12, H.N0 r13, H.P0 r14, java.lang.String r15, H0.h r16, p506z0.InterfaceC6988n r17, int r18) {
            r0 = -1238803325(0xffffffffb6295c83, float:-2.5236811E-6)
            r2 = r17
            z0.q r8 = r2.i(r0)
            boolean r0 = r8.O(r11)
            if (r0 == 0) goto L12
            r0 = 32
            goto L14
        L12:
            r0 = 16
        L14:
            r0 = r18 | r0
            r0 = r0 | 384(0x180, float:5.38E-43)
            boolean r2 = r8.O(r13)
            if (r2 == 0) goto L21
            r2 = 2048(0x800, float:2.87E-42)
            goto L23
        L21:
            r2 = 1024(0x400, float:1.435E-42)
        L23:
            r0 = r0 | r2
            boolean r2 = r8.O(r14)
            if (r2 == 0) goto L2d
            r2 = 16384(0x4000, float:2.2959E-41)
            goto L2f
        L2d:
            r2 = 8192(0x2000, float:1.148E-41)
        L2f:
            r0 = r0 | r2
            r2 = 196608(0x30000, float:2.75506E-40)
            r0 = r0 | r2
            r5 = 599185(0x92491, float:8.39637E-40)
            r5 = r5 & r0
            r6 = 599184(0x92490, float:8.39636E-40)
            if (r5 == r6) goto L3e
            r5 = 1
            goto L3f
        L3e:
            r5 = 0
        L3f:
            r6 = r0 & 1
            boolean r5 = r8.s(r6, r5)
            if (r5 == 0) goto L7c
            O0.i$a r4 = O0.i.a.f14365a
            int r5 = r0 >> 3
            r5 = r5 & 14
            r5 = r5 | 48
            java.lang.String r10 = "AnimatedVisibility"
            I.C0 r5 = I.P0.d(r11, r10, r8, r5)
            java.lang.Object r6 = r8.A()
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r7) goto L62
            H.E r6 = H.E.f5600a
            r8.t(r6)
        L62:
            oi.l r6 = (p308oi.l) r6
            r7 = r0 & 7168(0x1c00, float:1.0045E-41)
            r9 = 432(0x1b0, float:6.05E-43)
            r7 = r7 | r9
            r9 = 57344(0xe000, float:8.0356E-41)
            r0 = r0 & r9
            r0 = r0 | r7
            r9 = r0 | r2
            r7 = r16
            r2 = r5
            r3 = r6
            r5 = r13
            r6 = r14
            g(r2, r3, r4, r5, r6, r7, r8, r9)
            r2 = r4
            r5 = r10
            goto L81
        L7c:
            r8.I()
            r2 = r12
            r5 = r15
        L81:
            z0.S0 r8 = r8.a0()
            if (r8 == 0) goto L95
            H.F r0 = new H.F
            r1 = r11
            r3 = r13
            r4 = r14
            r6 = r16
            r7 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L95:
            return
    }

    public static final void f(boolean r16, O0.i r17, H.N0 r18, H.P0 r19, java.lang.String r20, H0.h r21, p506z0.InterfaceC6988n r22, int r23, int r24) {
            r7 = r23
            r0 = 1799879339(0x6b47faab, float:2.4175998E26)
            r1 = r22
            z0.q r14 = r1.i(r0)
            r1 = r16
            boolean r0 = r14.c(r1)
            if (r0 == 0) goto L16
            r0 = 32
            goto L18
        L16:
            r0 = 16
        L18:
            r0 = r0 | r7
            r2 = r24 & 2
            if (r2 == 0) goto L22
            r0 = r0 | 384(0x180, float:5.38E-43)
            r3 = r17
            goto L30
        L22:
            r3 = r17
            boolean r4 = r14.O(r3)
            if (r4 == 0) goto L2d
            r4 = 256(0x100, float:3.59E-43)
            goto L2f
        L2d:
            r4 = 128(0x80, float:1.8E-43)
        L2f:
            r0 = r0 | r4
        L30:
            r4 = r7 & 3072(0xc00, float:4.305E-42)
            r11 = r18
            if (r4 != 0) goto L42
            boolean r4 = r14.O(r11)
            if (r4 == 0) goto L3f
            r4 = 2048(0x800, float:2.87E-42)
            goto L41
        L3f:
            r4 = 1024(0x400, float:1.435E-42)
        L41:
            r0 = r0 | r4
        L42:
            r4 = r7 & 24576(0x6000, float:3.4438E-41)
            r12 = r19
            if (r4 != 0) goto L54
            boolean r4 = r14.O(r12)
            if (r4 == 0) goto L51
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L53
        L51:
            r4 = 8192(0x2000, float:1.148E-41)
        L53:
            r0 = r0 | r4
        L54:
            r4 = 196608(0x30000, float:2.75506E-40)
            r0 = r0 | r4
            r5 = 599185(0x92491, float:8.39637E-40)
            r5 = r5 & r0
            r6 = 599184(0x92490, float:8.39636E-40)
            r8 = 0
            if (r5 == r6) goto L63
            r5 = 1
            goto L64
        L63:
            r5 = r8
        L64:
            r6 = r0 & 1
            boolean r5 = r14.s(r6, r5)
            if (r5 == 0) goto La8
            if (r2 == 0) goto L72
            O0.i$a r2 = O0.i.a.f14365a
            r10 = r2
            goto L73
        L72:
            r10 = r3
        L73:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            int r3 = r0 >> 3
            r3 = r3 & 14
            r3 = r3 | 48
            java.lang.String r5 = "AnimatedVisibility"
            I.C0 r8 = I.P0.e(r2, r5, r14, r3, r8)
            java.lang.Object r2 = r14.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r3) goto L90
            H.J r2 = H.J.f5627a
            r14.t(r2)
        L90:
            r9 = r2
            oi.l r9 = (p308oi.l) r9
            r2 = r0 & 896(0x380, float:1.256E-42)
            r2 = r2 | 48
            r3 = r0 & 7168(0x1c00, float:1.0045E-41)
            r2 = r2 | r3
            r3 = 57344(0xe000, float:8.0356E-41)
            r0 = r0 & r3
            r0 = r0 | r2
            r15 = r0 | r4
            r13 = r21
            g(r8, r9, r10, r11, r12, r13, r14, r15)
            r2 = r10
            goto Lae
        La8:
            r14.I()
            r5 = r20
            r2 = r3
        Lae:
            z0.S0 r9 = r14.a0()
            if (r9 == 0) goto Lc3
            H.K r0 = new H.K
            r3 = r18
            r4 = r19
            r6 = r21
            r8 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        Lc3:
            return
    }

    public static final void g(I.C0 r16, p308oi.l r17, O0.i r18, H.N0 r19, H.P0 r20, H0.h r21, p506z0.InterfaceC6988n r22, int r23) {
            r0 = r16
            r1 = r17
            r9 = r18
            r10 = r23
            r2 = 1706321816(0x65b46798, float:1.0649212E23)
            r3 = r22
            z0.q r7 = r3.i(r2)
            r2 = r10 & 6
            r3 = 4
            if (r2 != 0) goto L21
            boolean r2 = r7.O(r0)
            if (r2 == 0) goto L1e
            r2 = r3
            goto L1f
        L1e:
            r2 = 2
        L1f:
            r2 = r2 | r10
            goto L22
        L21:
            r2 = r10
        L22:
            r4 = r10 & 48
            r5 = 32
            if (r4 != 0) goto L33
            boolean r4 = r7.C(r1)
            if (r4 == 0) goto L30
            r4 = r5
            goto L32
        L30:
            r4 = 16
        L32:
            r2 = r2 | r4
        L33:
            r4 = r10 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L43
            boolean r4 = r7.O(r9)
            if (r4 == 0) goto L40
            r4 = 256(0x100, float:3.59E-43)
            goto L42
        L40:
            r4 = 128(0x80, float:1.8E-43)
        L42:
            r2 = r2 | r4
        L43:
            r4 = r10 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L56
            r4 = r19
            boolean r6 = r7.O(r4)
            if (r6 == 0) goto L52
            r6 = 2048(0x800, float:2.87E-42)
            goto L54
        L52:
            r6 = 1024(0x400, float:1.435E-42)
        L54:
            r2 = r2 | r6
            goto L58
        L56:
            r4 = r19
        L58:
            r6 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r6 != 0) goto L6b
            r6 = r20
            boolean r8 = r7.O(r6)
            if (r8 == 0) goto L67
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L69
        L67:
            r8 = 8192(0x2000, float:1.148E-41)
        L69:
            r2 = r2 | r8
            goto L6d
        L6b:
            r6 = r20
        L6d:
            r8 = 196608(0x30000, float:2.75506E-40)
            r11 = r10 & r8
            if (r11 != 0) goto L82
            r11 = r21
            boolean r12 = r7.C(r11)
            if (r12 == 0) goto L7e
            r12 = 131072(0x20000, float:1.83671E-40)
            goto L80
        L7e:
            r12 = 65536(0x10000, float:9.1835E-41)
        L80:
            r2 = r2 | r12
            goto L84
        L82:
            r11 = r21
        L84:
            r12 = 74899(0x12493, float:1.04956E-40)
            r12 = r12 & r2
            r13 = 1
            r14 = 74898(0x12492, float:1.04954E-40)
            r15 = 0
            if (r12 == r14) goto L91
            r12 = r13
            goto L92
        L91:
            r12 = r15
        L92:
            r14 = r2 & 1
            boolean r12 = r7.s(r14, r12)
            if (r12 == 0) goto Le6
            r12 = r2 & 112(0x70, float:1.57E-43)
            if (r12 != r5) goto La0
            r5 = r13
            goto La1
        La0:
            r5 = r15
        La1:
            r14 = r2 & 14
            if (r14 != r3) goto La6
            goto La7
        La6:
            r13 = r15
        La7:
            r3 = r5 | r13
            java.lang.Object r5 = r7.A()
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != 0) goto Lb3
            if (r5 != r13) goto Lbb
        Lb3:
            H.O r5 = new H.O
            r5.<init>(r1, r0)
            r7.t(r5)
        Lbb:
            oi.q r5 = (p308oi.q) r5
            O0.i r3 = p252m1.O.a(r9, r5)
            java.lang.Object r5 = r7.A()
            if (r5 != r13) goto Lcc
            H.P r5 = H.P.f5681a
            r7.t(r5)
        Lcc:
            oi.p r5 = (p308oi.p) r5
            r8 = r8 | r14
            r8 = r8 | r12
            r12 = r2 & 7168(0x1c00, float:1.0045E-41)
            r8 = r8 | r12
            r12 = 57344(0xe000, float:8.0356E-41)
            r12 = r12 & r2
            r8 = r8 | r12
            r12 = 29360128(0x1c00000, float:7.052966E-38)
            int r2 = r2 << 6
            r2 = r2 & r12
            r8 = r8 | r2
            r2 = r3
            r3 = r4
            r4 = r6
            r6 = r11
            a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            goto Le9
        Le6:
            r7.I()
        Le9:
            z0.S0 r8 = r7.a0()
            if (r8 == 0) goto L102
            H.Q r0 = new H.Q
            r1 = r16
            r2 = r17
            r4 = r19
            r5 = r20
            r6 = r21
            r3 = r9
            r7 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L102:
            return
    }

    public static final H.EnumC1176m0 h(I.C0 r2, p308oi.l r3, java.lang.Object r4, p506z0.InterfaceC6988n r5) {
            r0 = -422486745(0xffffffffe6d15d27, float:-4.9434648E23)
            r5.F(r0, r2)
            boolean r0 = r2.f()
            I.b0 r2 = r2.f6558a
            if (r0 == 0) goto L3e
            r0 = -212166497(0xfffffffff35a989f, float:-1.7318973E31)
            r5.P(r0)
            r5.J()
            java.lang.Object r4 = r3.invoke(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L26
            H.m0 r2 = H.EnumC1176m0.Visible
            goto L91
        L26:
            z0.C0 r2 = r2.f6712b
            java.lang.Object r2 = r2.getValue()
            java.lang.Object r2 = r3.invoke(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L3b
            H.m0 r2 = H.EnumC1176m0.PostExit
            goto L91
        L3b:
            H.m0 r2 = H.EnumC1176m0.PreEnter
            goto L91
        L3e:
            r0 = -211892364(0xfffffffff35ec774, float:-1.765038E31)
            r5.P(r0)
            java.lang.Object r0 = r5.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L55
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r0)
            r5.t(r0)
        L55:
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            z0.C0 r2 = r2.f6712b
            java.lang.Object r2 = r2.getValue()
            java.lang.Object r2 = r3.invoke(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L6e
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r0.setValue(r2)
        L6e:
            java.lang.Object r2 = r3.invoke(r4)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L7d
            H.m0 r2 = H.EnumC1176m0.Visible
            goto L8e
        L7d:
            java.lang.Object r2 = r0.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L8c
            H.m0 r2 = H.EnumC1176m0.PostExit
            goto L8e
        L8c:
            H.m0 r2 = H.EnumC1176m0.PreEnter
        L8e:
            r5.J()
        L91:
            r5.M()
            return r2
    }
}
