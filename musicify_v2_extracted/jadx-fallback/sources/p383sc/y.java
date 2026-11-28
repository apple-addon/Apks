package p383sc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class y {
    public static final void a(java.lang.String r18, O0.i r19, int r20, p506z0.InterfaceC6988n r21, int r22) {
            r2 = r18
            r0 = r19
            r1 = r20
            java.lang.String r3 = "modifier"
            kotlin.jvm.internal.l.g(r0, r3)
            r3 = 2054919818(0x7a7b968a, float:3.2657995E35)
            r4 = r21
            z0.q r13 = r4.i(r3)
            boolean r3 = r13.O(r2)
            if (r3 == 0) goto L1c
            r3 = 4
            goto L1d
        L1c:
            r3 = 2
        L1d:
            r3 = r22 | r3
            r4 = r22 & 48
            if (r4 != 0) goto L2f
            boolean r4 = r13.e(r1)
            if (r4 == 0) goto L2c
            r4 = 32
            goto L2e
        L2c:
            r4 = 16
        L2e:
            r3 = r3 | r4
        L2f:
            boolean r4 = r13.O(r0)
            if (r4 == 0) goto L38
            r4 = 256(0x100, float:3.59E-43)
            goto L3a
        L38:
            r4 = 128(0x80, float:1.8E-43)
        L3a:
            r3 = r3 | r4
            r4 = r3 & 147(0x93, float:2.06E-43)
            r5 = 146(0x92, float:2.05E-43)
            if (r4 != r5) goto L4e
            boolean r4 = r13.j()
            if (r4 != 0) goto L48
            goto L4e
        L48:
            r13.I()
            r10 = r2
            goto Lb8
        L4e:
            int r4 = r3 >> 3
            r4 = r4 & 14
            Z0.c r10 = p411u1.c.a(r1, r13, r4)
            m1.k$a$a r4 = p252m1.InterfaceC5453k.a.f64979a
            r5 = 0
            if (r2 == 0) goto L61
            boolean r6 = Gj.A.Q(r2)
            if (r6 == 0) goto L66
        L61:
            r15 = r5
            r0 = r10
            r10 = r2
            r5 = r4
            goto L9b
        L66:
            r6 = -153506576(0xfffffffff6d9acf0, float:-2.2074922E33)
            r13.P(r6)
            int r6 = r3 >> 6
            r6 = r6 & 14
            r7 = 196608(0x30000, float:2.75506E-40)
            r6 = r6 | r7
            int r3 = r3 << 6
            r3 = r3 & 896(0x380, float:1.256E-42)
            r14 = r6 | r3
            r11 = 0
            r12 = 0
            r1 = 0
            r3 = 0
            r6 = r5
            r5 = r4
            r4 = 0
            r7 = r6
            r6 = 0
            r8 = r7
            r7 = 0
            r9 = r8
            r8 = 0
            r15 = r9
            r9 = 0
            r16 = r15
            r15 = 8
            r17 = r16
            r16 = 7130(0x1bda, float:9.991E-42)
            Sb.F0.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r10 = r2
            r15 = 0
            r13.Y(r15)
            r0 = r19
            goto Lb8
        L9b:
            r1 = -153695273(0xfffffffff6d6cbd7, float:-2.1782928E33)
            r13.P(r1)
            r1 = 24632(0x6038, float:3.4517E-41)
            r2 = r3 & 896(0x380, float:1.256E-42)
            r8 = r1 | r2
            r4 = r5
            r5 = 0
            r6 = 0
            r1 = 0
            r3 = 0
            r9 = 104(0x68, float:1.46E-43)
            r2 = r19
            r7 = r13
            K.A0.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r0 = r2
            r13.Y(r15)
        Lb8:
            z0.S0 r1 = r13.a0()
            if (r1 == 0) goto Lc9
            sc.x r2 = new sc.x
            r3 = r20
            r4 = r22
            r2.<init>(r10, r3, r0, r4)
            r1.f85921d = r2
        Lc9:
            return
    }

    public static final void b(java.lang.String r36, boolean r37, boolean r38, java.lang.String r39, H0.h r40, p506z0.InterfaceC6988n r41, int r42, int r43) {
            r5 = r40
            r6 = r42
            O0.i$a r0 = O0.i.a.f14365a
            r1 = -1610711315(0xffffffff9ffe7eed, float:-1.07783165E-19)
            r2 = r41
            z0.q r12 = r2.i(r1)
            r1 = r6 & 6
            if (r1 != 0) goto L1e
            boolean r1 = r12.O(r0)
            if (r1 == 0) goto L1b
            r1 = 4
            goto L1c
        L1b:
            r1 = 2
        L1c:
            r1 = r1 | r6
            goto L1f
        L1e:
            r1 = r6
        L1f:
            r2 = r43 & 2
            if (r2 == 0) goto L28
            r1 = r1 | 48
        L25:
            r3 = r36
            goto L3a
        L28:
            r3 = r6 & 48
            if (r3 != 0) goto L25
            r3 = r36
            boolean r4 = r12.O(r3)
            if (r4 == 0) goto L37
            r4 = 32
            goto L39
        L37:
            r4 = 16
        L39:
            r1 = r1 | r4
        L3a:
            r4 = r43 & 4
            if (r4 == 0) goto L43
            r1 = r1 | 384(0x180, float:5.38E-43)
        L40:
            r7 = r37
            goto L55
        L43:
            r7 = r6 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L40
            r7 = r37
            boolean r8 = r12.c(r7)
            if (r8 == 0) goto L52
            r8 = 256(0x100, float:3.59E-43)
            goto L54
        L52:
            r8 = 128(0x80, float:1.8E-43)
        L54:
            r1 = r1 | r8
        L55:
            r8 = r1 | 3072(0xc00, float:4.305E-42)
            r9 = r43 & 16
            if (r9 == 0) goto L60
            r8 = r1 | 27648(0x6c00, float:3.8743E-41)
        L5d:
            r1 = r39
            goto L72
        L60:
            r1 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r1 != 0) goto L5d
            r1 = r39
            boolean r10 = r12.O(r1)
            if (r10 == 0) goto L6f
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L71
        L6f:
            r10 = 8192(0x2000, float:1.148E-41)
        L71:
            r8 = r8 | r10
        L72:
            r10 = 196608(0x30000, float:2.75506E-40)
            r10 = r10 & r6
            if (r10 != 0) goto L83
            boolean r10 = r12.C(r5)
            if (r10 == 0) goto L80
            r10 = 131072(0x20000, float:1.83671E-40)
            goto L82
        L80:
            r10 = 65536(0x10000, float:9.1835E-41)
        L82:
            r8 = r8 | r10
        L83:
            r13 = r8
            r8 = 74899(0x12493, float:1.04956E-40)
            r8 = r8 & r13
            r10 = 74898(0x12492, float:1.04954E-40)
            if (r8 != r10) goto L9e
            boolean r8 = r12.j()
            if (r8 != 0) goto L94
            goto L9e
        L94:
            r12.I()
            r4 = r1
            r1 = r3
            r2 = r7
            r3 = r38
            goto L2e5
        L9e:
            r8 = 0
            if (r2 == 0) goto La2
            r3 = r8
        La2:
            if (r4 == 0) goto La6
            r4 = 1
            goto La7
        La6:
            r4 = r7
        La7:
            if (r9 == 0) goto Laa
            r1 = r8
        Laa:
            z0.T r7 = p383sc.A.f75595a
            java.lang.Object r7 = r12.y(r7)
            r14 = r7
            sc.q r14 = (p383sc.q) r14
            r15 = 1065353216(0x3f800000, float:1.0)
            O0.i r7 = S.C2062f1.e(r0, r15)
            r9 = 3
            O0.i r7 = S.C2062f1.v(r7, r8, r9)
            float r8 = p302oc.b.f67342k
            a0.g r8 = p003a0.h.a(r8)
            O0.i r7 = Kf.f.f(r7, r8)
            O0.e r8 = O0.c.a.f14339a
            r10 = 0
            m1.a0 r8 = S.C2076l.d(r8, r10)
            r36 = r3
            long r2 = r12.f86140T
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r12.T()
            O0.i r7 = O0.h.c(r7, r12)
            o1.g$a r11 = p291o1.InterfaceC5563g.f66765I
            r11.getClass()
            o1.E$a r11 = p291o1.InterfaceC5563g.a.f66767b
            r12.G()
            boolean r9 = r12.f86139S
            if (r9 == 0) goto Lf1
            r12.H(r11)
            goto Lf4
        Lf1:
            r12.r()
        Lf4:
            o1.g$a$c r9 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r8, r9, r12)
            o1.g$a$e r8 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r8, r12)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r12, r2, r3)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r12, r2)
            o1.g$a$d r10 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r7, r10, r12)
            S.q r7 = S.C2086q.f18836a
            V0.y r15 = r14.f75645d
            O0.i r7 = r7.b()
            r16 = r1
            r1 = 2131231569(0x7f080351, float:1.8079223E38)
            r32 = r4
            r4 = 6
            e(r1, r15, r7, r12, r4)
            r1 = -219945627(0xfffffffff2e3e565, float:-9.0278935E30)
            r12.P(r1)
            r1 = 1065353216(0x3f800000, float:1.0)
            O0.i r17 = S.C2062f1.e(r0, r1)
            float r19 = p302oc.b.f67349s
            r18 = 0
            r21 = 0
            r22 = 9
            r20 = r19
            O0.i r1 = S.O0.j(r17, r18, r19, r20, r21, r22)
            O0.e r4 = O0.c.a.f14341c
            r7 = 0
            m1.a0 r4 = S.C2076l.d(r4, r7)
            long r6 = r12.f86140T
            int r6 = java.lang.Long.hashCode(r6)
            z0.J0 r7 = r12.T()
            O0.i r1 = O0.h.c(r1, r12)
            r12.G()
            boolean r15 = r12.f86139S
            if (r15 == 0) goto L15e
            r12.H(r11)
            goto L161
        L15e:
            r12.r()
        L161:
            p506z0.H1.c(r4, r9, r12)
            p506z0.H1.c(r7, r8, r12)
            J3.C1366x.f(r6, r12, r3, r12, r2)
            p506z0.H1.c(r1, r10, r12)
            float r1 = p302oc.b.f67348r
            O0.i r4 = S.C2062f1.n(r0, r1)
            O0.e r6 = O0.c.a.f14343e
            r7 = 0
            m1.a0 r6 = S.C2076l.d(r6, r7)
            r39 = r8
            long r7 = r12.f86140T
            int r7 = java.lang.Long.hashCode(r7)
            z0.J0 r8 = r12.T()
            O0.i r4 = O0.h.c(r4, r12)
            r12.G()
            boolean r15 = r12.f86139S
            if (r15 == 0) goto L195
            r12.H(r11)
            goto L198
        L195:
            r12.r()
        L198:
            p506z0.H1.c(r6, r9, r12)
            r6 = r39
            p506z0.H1.c(r8, r6, r12)
            J3.C1366x.f(r7, r12, r3, r12, r2)
            p506z0.H1.c(r4, r10, r12)
            r4 = 1058642330(0x3f19999a, float:0.6)
            float r1 = r1 * r4
            O0.i r1 = S.C2062f1.n(r0, r1)
            r7 = 2131232356(0x7f080664, float:1.8080819E38)
            r4 = r9
            r8 = r10
            long r9 = r14.f75644c
            r15 = r8
            r8 = 390(0x186, float:5.47E-43)
            r33 = r11
            r11 = r1
            r1 = r6
            r6 = r33
            r33 = r15
            r15 = r4
            r4 = 0
            f(r7, r8, r9, r11, r12)
            r7 = 1
            F9.k.g(r12, r7, r7, r4)
            r7 = 1065353216(0x3f800000, float:1.0)
            O0.i r8 = S.C2062f1.e(r0, r7)
            S.e$l r7 = S.C2057e.f18733c
            O0.e$a r9 = O0.c.a.f14350m
            S.z r7 = S.C2099x.a(r7, r9, r12, r4)
            long r9 = r12.f86140T
            int r9 = java.lang.Long.hashCode(r9)
            z0.J0 r10 = r12.T()
            O0.i r8 = O0.h.c(r8, r12)
            r12.G()
            boolean r11 = r12.f86139S
            if (r11 == 0) goto L1f0
            r12.H(r6)
            goto L1f3
        L1f0:
            r12.r()
        L1f3:
            p506z0.H1.c(r7, r15, r12)
            p506z0.H1.c(r10, r1, r12)
            J3.C1366x.f(r9, r12, r3, r12, r2)
            r7 = r33
            p506z0.H1.c(r8, r7, r12)
            r8 = -1658717228(0xffffffff9d21fbd4, float:-2.1438365E-21)
            r12.P(r8)
            if (r32 == 0) goto L215
            if (r36 == 0) goto L215
            int r8 = r13 >> 3
            r8 = r8 & 14
            r9 = r36
            g(r9, r12, r8)
            goto L217
        L215:
            r9 = r36
        L217:
            r12.Y(r4)
            if (r16 == 0) goto L2c4
            r10 = 119543366(0x7201646, float:1.2043608E-34)
            r12.P(r10)
            float r10 = p302oc.b.f67310F
            O0.i r11 = S.C2062f1.f(r0, r10)
            E1.M.c(r11, r12)
            r36 = 15
            r11 = 1065353216(0x3f800000, float:1.0)
            O0.i r8 = S.C2062f1.e(r0, r11)
            O0.i r8 = S.O0.f(r8, r10)
            O0.e r11 = O0.c.a.f14346h
            m1.a0 r11 = S.C2076l.d(r11, r4)
            long r4 = r12.f86140T
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r12.T()
            O0.i r8 = O0.h.c(r8, r12)
            r12.G()
            r17 = r9
            boolean r9 = r12.f86139S
            if (r9 == 0) goto L258
            r12.H(r6)
            goto L25b
        L258:
            r12.r()
        L25b:
            p506z0.H1.c(r11, r15, r12)
            p506z0.H1.c(r5, r1, r12)
            J3.C1366x.f(r4, r12, r3, r12, r2)
            p506z0.H1.c(r8, r7, r12)
            r28 = r12
            long r11 = O1.q.k(r36)
            D1.p r1 = D1.p.f2518e
            r7 = 1065353216(0x3f800000, float:1.0)
            O0.i r8 = S.C2062f1.e(r0, r7)
            K1.h r2 = new K1.h
            r3 = 3
            r2.<init>(r3)
            int r3 = r13 >> 12
            r3 = r3 & 14
            r4 = 1597488(0x186030, float:2.238557E-39)
            r29 = r3 | r4
            r26 = 0
            r27 = 0
            long r3 = r14.f75643b
            r13 = 0
            r15 = 0
            r7 = r16
            r9 = r17
            r16 = 0
            r18 = 0
            r20 = 0
            r22 = 0
            r23 = 0
            r24 = 2
            r25 = 0
            r30 = 24576(0x6000, float:3.4438E-41)
            r31 = 244648(0x3bba8, float:3.42825E-40)
            r14 = r1
            r19 = r2
            r1 = r10
            r34 = r3
            r3 = r9
            r9 = r34
            p446w0.S5.b(r7, r8, r9, r11, r13, r14, r15, r16, r18, r19, r20, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            r12 = r28
            r2 = 1
            r12.Y(r2)
            O0.i r0 = S.C2062f1.f(r0, r1)
            E1.M.c(r0, r12)
            r15 = 0
            r12.Y(r15)
            r5 = r40
        L2c2:
            r2 = 1
            goto L2da
        L2c4:
            r15 = r4
            r3 = r9
            r7 = r16
            r36 = 15
            r0 = 120401074(0x72d2cb2, float:1.3028208E-34)
            r12.P(r0)
            int r0 = r13 >> 15
            r0 = r0 & 14
            r5 = r40
            I.B0.g(r0, r5, r12, r15)
            goto L2c2
        L2da:
            r12.Y(r2)
            r12.Y(r2)
            r1 = r3
            r4 = r7
            r3 = r2
            r2 = r32
        L2e5:
            z0.S0 r8 = r12.a0()
            if (r8 == 0) goto L2f6
            sc.r r0 = new sc.r
            r6 = r42
            r7 = r43
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L2f6:
            return
    }

    public static final void c(p383sc.k r30, p506z0.InterfaceC6988n r31, int r32) {
            r0 = r30
            r1 = r32
            float r2 = p302oc.b.f67307C
            java.lang.String r3 = "item"
            kotlin.jvm.internal.l.g(r0, r3)
            r3 = 972379127(0x39f553f7, float:4.67926E-4)
            r4 = r31
            z0.q r7 = r4.i(r3)
            boolean r3 = r7.O(r0)
            r10 = 2
            if (r3 == 0) goto L1d
            r3 = 4
            goto L1e
        L1d:
            r3 = r10
        L1e:
            r3 = r3 | r1
            r5 = r3 & 147(0x93, float:2.06E-43)
            r6 = 146(0x92, float:2.05E-43)
            if (r5 != r6) goto L31
            boolean r5 = r7.j()
            if (r5 != 0) goto L2c
            goto L31
        L2c:
            r7.I()
            goto L202
        L31:
            z0.T r5 = p383sc.A.f75595a
            java.lang.Object r5 = r7.y(r5)
            r11 = r5
            sc.q r11 = (p383sc.q) r11
            z0.E1 r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r5 = r7.y(r5)
            android.content.Context r5 = (android.content.Context) r5
            android.content.res.Resources r5 = r5.getResources()
            android.content.res.Configuration r5 = r5.getConfiguration()
            float r12 = r5.fontScale
            O0.i$a r13 = O0.i.a.f14365a
            float r5 = p302oc.b.f67343m
            float r6 = (float) r10
            float r6 = r6 * r5
            float r6 = r6 + r2
            O0.i r6 = S.C2062f1.s(r13, r6)
            O0.i r5 = S.O0.f(r6, r5)
            O0.e$a r6 = O0.c.a.f14351n
            S.e$l r8 = S.C2057e.f18733c
            r9 = 48
            S.z r6 = S.C2099x.a(r8, r6, r7, r9)
            long r8 = r7.f86140T
            int r8 = java.lang.Long.hashCode(r8)
            z0.J0 r9 = r7.T()
            O0.i r5 = O0.h.c(r5, r7)
            o1.g$a r14 = p291o1.InterfaceC5563g.f66765I
            r14.getClass()
            o1.E$a r14 = p291o1.InterfaceC5563g.a.f66767b
            r7.G()
            boolean r15 = r7.f86139S
            if (r15 == 0) goto L85
            r7.H(r14)
            goto L88
        L85:
            r7.r()
        L88:
            o1.g$a$c r15 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r6, r15, r7)
            o1.g$a$e r6 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r9, r6, r7)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            o1.g$a$b r9 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r7, r8, r9)
            o1.g$a$a r8 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r7, r8)
            o1.g$a$d r10 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r5, r10, r7)
            O0.e r5 = O0.c.a.f14339a
            r16 = r12
            r12 = 0
            m1.a0 r5 = S.C2076l.d(r5, r12)
            r18 = r5
            long r4 = r7.f86140T
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r7.T()
            O0.i r12 = O0.h.c(r13, r7)
            r7.G()
            r20 = r3
            boolean r3 = r7.f86139S
            if (r3 == 0) goto Lcd
            r7.H(r14)
        Lca:
            r3 = r18
            goto Ld1
        Lcd:
            r7.r()
            goto Lca
        Ld1:
            p506z0.H1.c(r3, r15, r7)
            p506z0.H1.c(r5, r6, r7)
            J3.C1366x.f(r4, r7, r9, r7, r8)
            p506z0.H1.c(r12, r10, r7)
            r3 = 6
            boolean r4 = r0.f75623h
            O0.i r3 = h(r2, r4, r7, r3)
            java.lang.String r4 = r0.f75619d
            int r5 = r0.f75624i
            r12 = 0
            a(r4, r3, r5, r7, r12)
            r3 = -674071525(0xffffffffd7d27c1b, float:-4.6286094E14)
            r7.P(r3)
            java.lang.Integer r3 = r0.f75621f
            if (r3 == 0) goto L173
            O0.i r21 = S.C2062f1.n(r13, r2)
            float r24 = p302oc.b.w
            r22 = 0
            r23 = 0
            r26 = 3
            r25 = r24
            O0.i r2 = S.O0.j(r21, r22, r23, r24, r25, r26)
            O0.e r3 = O0.c.a.f14347i
            r4 = 0
            m1.a0 r3 = S.C2076l.d(r3, r4)
            long r4 = r7.f86140T
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r7.T()
            O0.i r2 = O0.h.c(r2, r7)
            r7.G()
            boolean r12 = r7.f86139S
            if (r12 == 0) goto L128
            r7.H(r14)
            goto L12b
        L128:
            r7.r()
        L12b:
            p506z0.H1.c(r3, r15, r7)
            p506z0.H1.c(r5, r6, r7)
            J3.C1366x.f(r4, r7, r9, r7, r8)
            p506z0.H1.c(r2, r10, r7)
            r2 = 17634262(0x10d13d6, float:2.5911842E-38)
            r7.P(r2)
            r2 = r20 & 14
            r3 = 4
            if (r2 != r3) goto L144
            r2 = 1
            goto L145
        L144:
            r2 = 0
        L145:
            java.lang.Object r3 = r7.A()
            if (r2 != 0) goto L14f
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r2) goto L159
        L14f:
            Ba.W r3 = new Ba.W
            r2 = 13
            r3.<init>(r0, r2)
            r7.t(r3)
        L159:
            r4 = r3
            oi.l r4 = (p308oi.l) r4
            r12 = 0
            r7.Y(r12)
            float r2 = p302oc.b.f67318N
            O0.i r5 = S.C2062f1.n(r13, r2)
            r9 = 4
            r6 = 0
            r8 = 48
            R1.e.b(r4, r5, r6, r7, r8, r9)
            r2 = 1
            r7.Y(r2)
        L171:
            r12 = 0
            goto L175
        L173:
            r2 = 1
            goto L171
        L175:
            r7.Y(r12)
            r7.Y(r2)
            r3 = -159196859(0xfffffffff682d945, float:-1.3269636E33)
            r7.P(r3)
            java.lang.String r3 = r0.f75616a
            if (r3 == 0) goto L1fa
            float r4 = p302oc.b.f67352v
            O0.i r4 = S.C2062f1.f(r13, r4)
            E1.M.c(r4, r7)
            boolean r4 = r0.f75622g
            if (r4 == 0) goto L1a3
            mc.O r4 = p263mc.O.f65263a
            r4.getClass()
            android.text.SpannableString r4 = p263mc.O.b(r3)
            if (r4 == 0) goto L1a3
            java.lang.String r4 = r4.toString()
            if (r4 != 0) goto L1a4
        L1a3:
            r4 = r3
        L1a4:
            long r5 = r11.f75642a
            r3 = 12
            long r8 = O1.q.k(r3)
            D1.p r11 = D1.p.f2518e
            r3 = 1069547520(0x3fc00000, float:1.5)
            int r3 = (r16 > r3 ? 1 : (r16 == r3 ? 0 : -1))
            r10 = 3
            if (r3 <= 0) goto L1b8
            r21 = r10
            goto L1ba
        L1b8:
            r21 = 2
        L1ba:
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.e(r13, r3)
            K1.h r13 = new K1.h
            r13.<init>(r10)
            r24 = 0
            r26 = 1597488(0x186030, float:2.238557E-39)
            r10 = 0
            r19 = r12
            r12 = 0
            r16 = r13
            r13 = 0
            r15 = 0
            r17 = 0
            r20 = r19
            r19 = 2
            r22 = r20
            r20 = 0
            r23 = r22
            r22 = 0
            r25 = r23
            r23 = 0
            r27 = 384(0x180, float:5.38E-43)
            r28 = 240552(0x3aba8, float:3.37085E-40)
            r29 = r3
            r3 = r2
            r2 = r25
            r25 = r7
            r6 = r5
            r5 = r29
            p446w0.S5.b(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r7 = r25
            goto L1fc
        L1fa:
            r3 = r2
            r2 = r12
        L1fc:
            r7.Y(r2)
            r7.Y(r3)
        L202:
            z0.S0 r2 = r7.a0()
            if (r2 == 0) goto L20f
            b3.j r3 = new b3.j
            r3.<init>(r0, r1)
            r2.f85921d = r3
        L20f:
            return
    }

    public static final void d(p383sc.k r46, float r47, boolean r48, boolean r49, p506z0.InterfaceC6988n r50, int r51, int r52) {
            r1 = r46
            r5 = r51
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = -170437637(0xfffffffff5d753fb, float:-5.4592146E32)
            r2 = r50
            z0.q r11 = r2.i(r0)
            boolean r0 = r11.O(r1)
            r2 = 2
            if (r0 == 0) goto L1b
            r0 = 4
            goto L1c
        L1b:
            r0 = r2
        L1c:
            r0 = r0 | r5
            r3 = r52 & 2
            if (r3 == 0) goto L26
            r0 = r0 | 48
        L23:
            r4 = r47
            goto L38
        L26:
            r4 = r5 & 48
            if (r4 != 0) goto L23
            r4 = r47
            boolean r6 = r11.d(r4)
            if (r6 == 0) goto L35
            r6 = 32
            goto L37
        L35:
            r6 = 16
        L37:
            r0 = r0 | r6
        L38:
            r6 = r52 & 4
            if (r6 == 0) goto L41
            r0 = r0 | 384(0x180, float:5.38E-43)
        L3e:
            r7 = r48
            goto L53
        L41:
            r7 = r5 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L3e
            r7 = r48
            boolean r8 = r11.c(r7)
            if (r8 == 0) goto L50
            r8 = 256(0x100, float:3.59E-43)
            goto L52
        L50:
            r8 = 128(0x80, float:1.8E-43)
        L52:
            r0 = r0 | r8
        L53:
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            r8 = r0 & 1171(0x493, float:1.641E-42)
            r9 = 1170(0x492, float:1.64E-42)
            if (r8 != r9) goto L6b
            boolean r8 = r11.j()
            if (r8 != 0) goto L62
            goto L6b
        L62:
            r11.I()
            r2 = r4
            r3 = r7
            r4 = r49
            goto L402
        L6b:
            if (r3 == 0) goto L70
            float r3 = p302oc.b.f67353x
            goto L71
        L70:
            r3 = r4
        L71:
            if (r6 == 0) goto L76
            r31 = 0
            goto L78
        L76:
            r31 = r7
        L78:
            z0.T r6 = p383sc.A.f75595a
            java.lang.Object r6 = r11.y(r6)
            sc.q r6 = (p383sc.q) r6
            z0.E1 r7 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r7 = r11.y(r7)
            android.content.Context r7 = (android.content.Context) r7
            android.content.res.Resources r7 = r7.getResources()
            android.content.res.Configuration r7 = r7.getConfiguration()
            float r7 = r7.fontScale
            O0.i$a r8 = O0.i.a.f14365a
            r9 = 1065353216(0x3f800000, float:1.0)
            O0.i r10 = S.C2062f1.e(r8, r9)
            float r14 = p302oc.b.f67343m
            r12 = 0
            O0.i r10 = S.O0.h(r10, r14, r12, r2)
            O0.e$b r12 = O0.c.a.f14349k
            S.e$k r13 = S.C2057e.f18731a
            r15 = 48
            S.a1 r2 = S.Y0.a(r13, r12, r11, r15)
            long r4 = r11.f86140T
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r11.T()
            O0.i r10 = O0.h.c(r10, r11)
            o1.g$a r16 = p291o1.InterfaceC5563g.f66765I
            r16.getClass()
            o1.E$a r15 = p291o1.InterfaceC5563g.a.f66767b
            r11.G()
            boolean r9 = r11.f86139S
            if (r9 == 0) goto Lcb
            r11.H(r15)
            goto Lce
        Lcb:
            r11.r()
        Lce:
            o1.g$a$c r9 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r9, r11)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r2, r11)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r4, r5)
            o1.g$a$a r4 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r4)
            r16 = r15
            o1.g$a$d r15 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r10, r15, r11)
            r17 = r12
            r10 = 1065353216(0x3f800000, float:1.0)
            O0.i r12 = S.C2062f1.e(r8, r10)
            r18 = r13
            float r13 = p302oc.b.f67344n
            r19 = r17
            r17 = 4
            r20 = r15
            r15 = 0
            r21 = r16
            r16 = r14
            r32 = r0
            r33 = r3
            r48 = r8
            r0 = r18
            r10 = r19
            r8 = r20
            r3 = r21
            r18 = r7
            r7 = 48
            O0.i r12 = S.O0.j(r12, r13, r14, r15, r16, r17)
            S.a1 r0 = S.Y0.a(r0, r10, r11, r7)
            r7 = r14
            long r13 = r11.f86140T
            int r10 = java.lang.Long.hashCode(r13)
            z0.J0 r13 = r11.T()
            O0.i r12 = O0.h.c(r12, r11)
            r11.G()
            boolean r14 = r11.f86139S
            if (r14 == 0) goto L138
            r11.H(r3)
            goto L13b
        L138:
            r11.r()
        L13b:
            p506z0.H1.c(r0, r9, r11)
            p506z0.H1.c(r13, r2, r11)
            J3.C1366x.f(r10, r11, r5, r11, r4)
            p506z0.H1.c(r12, r8, r11)
            r0 = 1028170295(0x3d48a237, float:0.048982825)
            r11.P(r0)
            r34 = 15
            if (r31 == 0) goto L1d4
            java.lang.Integer r10 = r1.f75620e
            if (r10 == 0) goto L1d4
            java.lang.String r10 = r10.toString()
            r20 = r8
            r12 = r9
            long r8 = r6.f75642a
            r13 = r6
            r6 = r10
            r27 = r11
            long r10 = O1.q.k(r34)
            r14 = r13
            D1.p r13 = D1.p.f2518e
            r15 = 18
            float r15 = (float) r15
            r0 = r48
            O0.i r15 = S.C2062f1.s(r0, r15)
            r48 = r0
            K1.h r0 = new K1.h
            r16 = r6
            r6 = 3
            r0.<init>(r6)
            r26 = 0
            r28 = 1597488(0x186030, float:2.238557E-39)
            r6 = r12
            r12 = 0
            r17 = r14
            r14 = 0
            r19 = r6
            r21 = r7
            r7 = r15
            r6 = r16
            r15 = 0
            r22 = r17
            r17 = 0
            r23 = r19
            r24 = r20
            r19 = 0
            r25 = r21
            r21 = 0
            r29 = r22
            r22 = 0
            r30 = r23
            r23 = 0
            r36 = r24
            r24 = 0
            r37 = r25
            r25 = 0
            r38 = r29
            r29 = 0
            r39 = r30
            r30 = 261032(0x3fba8, float:3.65784E-40)
            r40 = r36
            r36 = r18
            r18 = r0
            r0 = r48
            r48 = r4
            r4 = r37
            r37 = r5
            r5 = r39
            p446w0.S5.b(r6, r7, r8, r10, r12, r13, r14, r15, r17, r18, r19, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r11 = r27
            O0.i r6 = S.C2062f1.s(r0, r4)
            E1.M.c(r6, r11)
        L1d2:
            r6 = 0
            goto L1e3
        L1d4:
            r0 = r48
            r48 = r4
            r37 = r5
            r38 = r6
            r4 = r7
            r40 = r8
            r5 = r9
            r36 = r18
            goto L1d2
        L1e3:
            r11.Y(r6)
            r35 = 3
            int r7 = r32 >> 3
            r7 = r7 & 14
            boolean r8 = r1.f75623h
            r9 = r33
            O0.i r7 = h(r9, r8, r11, r7)
            java.lang.String r8 = r1.f75619d
            int r10 = r1.f75624i
            a(r8, r7, r10, r11, r6)
            r6 = 1
            r32 = 1069547520(0x3fc00000, float:1.5)
            java.lang.String r7 = r1.f75617b
            if (r7 == 0) goto L212
            boolean r8 = Gj.A.Q(r7)
            if (r8 == 0) goto L209
            goto L212
        L209:
            int r8 = (r36 > r32 ? 1 : (r36 == r32 ? 0 : -1))
            if (r8 >= 0) goto L212
            r33 = r6
        L20f:
            r10 = 1065353216(0x3f800000, float:1.0)
            goto L215
        L212:
            r33 = 0
            goto L20f
        L215:
            double r12 = (double) r10
            r14 = 0
            int r8 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r8 <= 0) goto L21d
            goto L222
        L21d:
            java.lang.String r8 = "invalid weight; must be greater than zero"
            T.a.a(r8)
        L222:
            S.x0 r12 = new S.x0
            r12.<init>(r10, r6)
            float r13 = p302oc.b.l
            float r15 = p302oc.b.f67345o
            r14 = 0
            r16 = 0
            r17 = 10
            O0.i r8 = S.O0.j(r12, r13, r14, r15, r16, r17)
            S.e$c r10 = S.C2057e.f18735e
            O0.e$a r12 = O0.c.a.f14350m
            r13 = 6
            S.z r10 = S.C2099x.a(r10, r12, r11, r13)
            long r12 = r11.f86140T
            int r12 = java.lang.Long.hashCode(r12)
            z0.J0 r13 = r11.T()
            O0.i r8 = O0.h.c(r8, r11)
            r11.G()
            boolean r14 = r11.f86139S
            if (r14 == 0) goto L256
            r11.H(r3)
            goto L259
        L256:
            r11.r()
        L259:
            p506z0.H1.c(r10, r5, r11)
            p506z0.H1.c(r13, r2, r11)
            r13 = r48
            r10 = r37
            J3.C1366x.f(r12, r11, r10, r11, r13)
            r12 = r40
            p506z0.H1.c(r8, r12, r11)
            r8 = 571296869(0x220d4c65, float:1.9149506E-18)
            r11.P(r8)
            r8 = r6
            java.lang.String r6 = r1.f75618c
            if (r6 == 0) goto L2e6
            r14 = 1067030938(0x3f99999a, float:1.2)
            int r14 = (r36 > r14 ? 1 : (r36 == r14 ? 0 : -1))
            if (r14 > 0) goto L2e6
            r16 = r8
            r15 = r9
            r14 = r38
            long r8 = r14.f75643b
            r17 = 11
            long r17 = O1.q.k(r17)
            r19 = r13
            D1.p r13 = D1.p.f2518e
            r26 = 0
            r28 = 1597440(0x186000, float:2.23849E-39)
            r20 = r7
            r7 = 0
            r24 = r12
            r12 = 0
            r38 = r14
            r14 = 0
            r21 = r15
            r22 = r16
            r15 = 0
            r37 = r10
            r27 = r11
            r10 = r17
            r17 = 0
            r18 = 0
            r23 = r19
            r25 = r20
            r19 = 0
            r29 = r21
            r21 = 2
            r30 = r22
            r22 = 0
            r35 = r23
            r23 = 1
            r40 = r24
            r24 = 0
            r39 = r25
            r25 = 0
            r41 = r29
            r29 = 24960(0x6180, float:3.4976E-41)
            r42 = r30
            r30 = 241578(0x3afaa, float:3.38523E-40)
            r48 = r2
            r44 = r35
            r43 = r37
            r2 = r38
            r35 = r39
            r45 = r40
            r39 = r5
            r5 = r42
            p446w0.S5.b(r6, r7, r8, r10, r12, r13, r14, r15, r17, r18, r19, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r11 = r27
        L2e4:
            r6 = 0
            goto L2f8
        L2e6:
            r48 = r2
            r39 = r5
            r35 = r7
            r5 = r8
            r41 = r9
            r43 = r10
            r45 = r12
            r44 = r13
            r2 = r38
            goto L2e4
        L2f8:
            r11.Y(r6)
            boolean r6 = r1.f75622g
            java.lang.String r7 = ""
            java.lang.String r8 = r1.f75616a
            if (r6 == 0) goto L31a
            mc.O r6 = p263mc.O.f65263a
            r6.getClass()
            android.text.SpannableString r6 = p263mc.O.b(r8)
            if (r6 == 0) goto L314
            java.lang.String r6 = r6.toString()
            if (r6 != 0) goto L31d
        L314:
            if (r8 != 0) goto L318
        L316:
            r6 = r7
            goto L31d
        L318:
            r6 = r8
            goto L31d
        L31a:
            if (r8 != 0) goto L318
            goto L316
        L31d:
            long r8 = r2.f75642a
            r27 = r11
            long r10 = O1.q.k(r34)
            D1.p r13 = D1.p.f2518e
            if (r35 == 0) goto L32f
            boolean r7 = Gj.A.Q(r35)
            if (r7 == 0) goto L336
        L32f:
            int r7 = (r36 > r32 ? 1 : (r36 == r32 ? 0 : -1))
            if (r7 >= 0) goto L336
            r23 = 2
            goto L338
        L336:
            r23 = r5
        L338:
            r26 = 0
            r28 = 1597440(0x186000, float:2.23849E-39)
            r7 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r21 = 2
            r22 = 0
            r24 = 0
            r25 = 0
            r29 = 384(0x180, float:5.38E-43)
            r30 = 241578(0x3afaa, float:3.38523E-40)
            p446w0.S5.b(r6, r7, r8, r10, r12, r13, r14, r15, r17, r18, r19, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r11 = r27
            r6 = 571333995(0x220ddd6b, float:1.922628E-18)
            r11.P(r6)
            if (r33 == 0) goto L396
            kotlin.jvm.internal.l.d(r35)
            long r6 = O1.q.k(r34)
            D1.p r13 = D1.p.f2517d
            r26 = 0
            r28 = 1597440(0x186000, float:2.23849E-39)
            r27 = r11
            r10 = r6
            r7 = 0
            long r8 = r2.f75643b
            r12 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r21 = 2
            r22 = 0
            r23 = 1
            r24 = 0
            r25 = 0
            r29 = 24960(0x6180, float:3.4976E-41)
            r30 = 241578(0x3afaa, float:3.38523E-40)
            r6 = r35
            p446w0.S5.b(r6, r7, r8, r10, r12, r13, r14, r15, r17, r18, r19, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r11 = r27
        L396:
            r6 = 0
            r11.Y(r6)
            r11.Y(r5)
            r7 = 1028258302(0x3d49f9fe, float:0.049310677)
            r11.P(r7)
            O0.i r4 = S.O0.f(r0, r4)
            O0.e r7 = O0.c.a.f14339a
            m1.a0 r7 = S.C2076l.d(r7, r6)
            long r8 = r11.f86140T
            int r6 = java.lang.Long.hashCode(r8)
            z0.J0 r8 = r11.T()
            O0.i r4 = O0.h.c(r4, r11)
            r11.G()
            boolean r9 = r11.f86139S
            if (r9 == 0) goto L3c8
            r11.H(r3)
        L3c5:
            r12 = r39
            goto L3cc
        L3c8:
            r11.r()
            goto L3c5
        L3cc:
            p506z0.H1.c(r7, r12, r11)
            r3 = r48
            p506z0.H1.c(r8, r3, r11)
            r10 = r43
            r13 = r44
            J3.C1366x.f(r6, r11, r10, r11, r13)
            r12 = r45
            p506z0.H1.c(r4, r12, r11)
            float r3 = p302oc.b.f67317M
            O0.i r10 = S.C2062f1.n(r0, r3)
            r6 = 2131231573(0x7f080355, float:1.807923E38)
            long r8 = r2.f75643b
            r7 = 390(0x186, float:5.47E-43)
            f(r6, r7, r8, r10, r11)
            r11.Y(r5)
            r6 = 0
            r11.Y(r6)
            r11.Y(r5)
            r11.Y(r5)
            r4 = r5
            r3 = r31
            r2 = r41
        L402:
            z0.S0 r7 = r11.a0()
            if (r7 == 0) goto L413
            sc.s r0 = new sc.s
            r5 = r51
            r6 = r52
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L413:
            return
    }

    public static final void e(int r7, V0.C2558y r8, O0.i r9, p506z0.InterfaceC6988n r10, int r11) {
            r0 = -1622889428(0xffffffff9f44ac2c, float:-4.1647032E-20)
            z0.q r4 = r10.i(r0)
            boolean r10 = r4.O(r8)
            r0 = 32
            if (r10 == 0) goto L11
            r10 = r0
            goto L13
        L11:
            r10 = 16
        L13:
            r10 = r10 | r11
            boolean r1 = r4.O(r9)
            if (r1 == 0) goto L1d
            r1 = 256(0x100, float:3.59E-43)
            goto L1f
        L1d:
            r1 = 128(0x80, float:1.8E-43)
        L1f:
            r10 = r10 | r1
            r1 = r10 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r1 != r2) goto L32
            boolean r1 = r4.j()
            if (r1 != 0) goto L2d
            goto L32
        L2d:
            r4.I()
            r2 = r9
            goto L7f
        L32:
            r1 = 1037344591(0x3dd49f4f, float:0.10381948)
            r4.P(r1)
            java.lang.Object r1 = r4.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r2) goto L4a
            Q7.b r1 = new Q7.b
            r3 = 8
            r1.<init>(r3)
            r4.t(r1)
        L4a:
            oi.l r1 = (p308oi.l) r1
            r3 = 0
            r4.Y(r3)
            r5 = 1037348629(0x3dd4af15, float:0.10384957)
            r4.P(r5)
            r5 = r10 & 112(0x70, float:1.57E-43)
            if (r5 != r0) goto L5c
            r0 = 1
            goto L5d
        L5c:
            r0 = r3
        L5d:
            java.lang.Object r5 = r4.A()
            if (r0 != 0) goto L65
            if (r5 != r2) goto L6d
        L65:
            sc.w r5 = new sc.w
            r5.<init>(r7, r8)
            r4.t(r5)
        L6d:
            oi.l r5 = (p308oi.l) r5
            r4.Y(r3)
            int r10 = r10 >> 3
            r10 = r10 & 112(0x70, float:1.57E-43)
            r10 = r10 | 6
            r6 = 0
            r2 = r9
            r3 = r5
            r5 = r10
            R1.e.b(r1, r2, r3, r4, r5, r6)
        L7f:
            z0.S0 r9 = r4.a0()
            if (r9 == 0) goto L8c
            cb.D r10 = new cb.D
            r10.<init>(r7, r8, r2, r11)
            r9.f85921d = r10
        L8c:
            return
    }

    public static final void f(int r7, int r8, long r9, O0.i r11, p506z0.InterfaceC6988n r12) {
            r0 = 1580915201(0x5e3ada01, float:3.3660188E18)
            z0.q r4 = r12.i(r0)
            boolean r12 = r4.f(r9)
            r0 = 32
            if (r12 == 0) goto L11
            r12 = r0
            goto L13
        L11:
            r12 = 16
        L13:
            r12 = r12 | r8
            r1 = r12 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r1 != r2) goto L26
            boolean r1 = r4.j()
            if (r1 != 0) goto L21
            goto L26
        L21:
            r4.I()
            r12 = r11
            goto L6e
        L26:
            r1 = 949181918(0x38935dde, float:7.02699E-5)
            r4.P(r1)
            java.lang.Object r1 = r4.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r2) goto L3d
            S.z1 r1 = new S.z1
            r3 = 7
            r1.<init>(r3)
            r4.t(r1)
        L3d:
            oi.l r1 = (p308oi.l) r1
            r3 = 0
            r4.Y(r3)
            r5 = 949185965(0x38936dad, float:7.029935E-5)
            r4.P(r5)
            r12 = r12 & 112(0x70, float:1.57E-43)
            if (r12 != r0) goto L4f
            r12 = 1
            goto L50
        L4f:
            r12 = r3
        L50:
            java.lang.Object r0 = r4.A()
            if (r12 != 0) goto L58
            if (r0 != r2) goto L60
        L58:
            sc.u r0 = new sc.u
            r0.<init>(r7, r9)
            r4.t(r0)
        L60:
            oi.l r0 = (p308oi.l) r0
            r4.Y(r3)
            r5 = 54
            r6 = 0
            r2 = r11
            r3 = r0
            R1.e.b(r1, r2, r3, r4, r5, r6)
            r12 = r2
        L6e:
            z0.S0 r0 = r4.a0()
            if (r0 == 0) goto L7e
            r10 = r9
            r9 = r8
            r8 = r7
            sc.v r7 = new sc.v
            r7.<init>(r8, r9, r10, r12)
            r0.f85921d = r7
        L7e:
            return
    }

    public static final void g(java.lang.String r25, p506z0.InterfaceC6988n r26, int r27) {
            r0 = r25
            r1 = 931903053(0x378bb64d, float:1.6654982E-5)
            r2 = r26
            z0.q r1 = r2.i(r1)
            r2 = r27 & 6
            r3 = 4
            r4 = 2
            if (r2 != 0) goto L1d
            boolean r2 = r1.O(r0)
            if (r2 == 0) goto L19
            r2 = r3
            goto L1a
        L19:
            r2 = r4
        L1a:
            r2 = r27 | r2
            goto L1f
        L1d:
            r2 = r27
        L1f:
            r5 = r2 & 3
            if (r5 != r4) goto L2f
            boolean r5 = r1.j()
            if (r5 != 0) goto L2a
            goto L2f
        L2a:
            r1.I()
            goto Lda
        L2f:
            z0.E1 r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r5 = r1.y(r5)
            android.content.Context r5 = (android.content.Context) r5
            android.content.res.Resources r5 = r5.getResources()
            android.content.res.Configuration r5 = r5.getConfiguration()
            float r5 = r5.fontScale
            O0.i$a r6 = O0.i.a.f14365a
            float r7 = p302oc.b.f67341j
            float r4 = (float) r4
            float r4 = r4 * r7
            r8 = 6
            float r8 = (float) r8
            float r4 = r4 + r8
            float r8 = p302oc.b.f67350t
            float r8 = r8 / r5
            float r3 = (float) r3
            O0.i r3 = S.O0.i(r6, r7, r8, r4, r3)
            S.e$k r4 = S.C2057e.f18731a
            O0.e$b r5 = O0.c.a.f14348j
            r6 = 0
            S.a1 r4 = S.Y0.a(r4, r5, r1, r6)
            long r5 = r1.f86140T
            int r5 = java.lang.Long.hashCode(r5)
            z0.J0 r6 = r1.T()
            O0.i r3 = O0.h.c(r3, r1)
            o1.g$a r7 = p291o1.InterfaceC5563g.f66765I
            r7.getClass()
            o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
            r1.G()
            boolean r8 = r1.f86139S
            if (r8 == 0) goto L7b
            r1.H(r7)
            goto L7e
        L7b:
            r1.r()
        L7e:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r4, r7, r1)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r6, r4, r1)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r1, r4, r5)
            o1.g$a$a r4 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r1, r4)
            o1.g$a$d r4 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r4, r1)
            z0.T r3 = p383sc.A.f75595a
            java.lang.Object r3 = r1.y(r3)
            sc.q r3 = (p383sc.q) r3
            long r3 = r3.f75644c
            r5 = 17
            long r5 = O1.q.k(r5)
            D1.p r7 = D1.p.f2518e
            r2 = r2 & 14
            r8 = 1597440(0x186000, float:2.23849E-39)
            r22 = r2 | r8
            r19 = 0
            r20 = 0
            r21 = r1
            r1 = 0
            r2 = r3
            r4 = r5
            r6 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 2
            r16 = 0
            r17 = 1
            r18 = 0
            r23 = 24960(0x6180, float:3.4976E-41)
            r24 = 241578(0x3afaa, float:3.38523E-40)
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r1 = r21
            r2 = 1
            r1.Y(r2)
        Lda:
            z0.S0 r1 = r1.a0()
            if (r1 == 0) goto Le9
            sc.t r2 = new sc.t
            r3 = r27
            r2.<init>(r0, r3)
            r1.f85921d = r2
        Le9:
            return
    }

    public static final O0.i h(float r0, boolean r1, p506z0.InterfaceC6988n r2, int r3) {
            r3 = 1302846441(0x4da7dbe9, float:3.520259E8)
            r2.P(r3)
            if (r1 == 0) goto Lb
            a0.g r1 = p003a0.h.f28635a
            goto L16
        Lb:
            float r1 = p302oc.b.a(r0)
            float r3 = p302oc.b.f67306B
            float r1 = r1 + r3
            a0.g r1 = p003a0.h.a(r1)
        L16:
            O0.i r0 = i(r0, r1, r2)
            r2.J()
            return r0
    }

    public static final O0.i i(float r3, p003a0.g r4, p506z0.InterfaceC6988n r5) {
            java.lang.String r0 = "shape"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 105579300(0x64b0324, float:3.8182364E-35)
            r5.P(r0)
            O0.i$a r0 = O0.i.a.f14365a
            O0.i r3 = S.C2062f1.n(r0, r3)
            O0.i r3 = Kf.f.f(r3, r4)
            float r0 = p302oc.b.f67306B
            r1 = 2131099691(0x7f06002b, float:1.7811742E38)
            long r1 = p411u1.a.a(r5, r1)
            O0.i r3 = K.E.a(r0, r1, r3, r4)
            r5.J()
            return r3
    }
}
