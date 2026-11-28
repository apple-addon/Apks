package p011a9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h {
    public static final void a(java.lang.String r23, O0.i.a r24, boolean r25, p011a9.i r26, p011a9.i r27, H0.h r28, H0.h r29, p506z0.InterfaceC6988n r30, int r31) {
            r1 = r23
            r3 = r25
            r4 = r26
            r5 = r27
            r6 = r28
            r0 = 0
            java.lang.String r2 = "title"
            kotlin.jvm.internal.l.g(r1, r2)
            r2 = -2076200513(0xffffffff843fb1bf, float:-2.253356E-36)
            r7 = r30
            z0.q r2 = r7.i(r2)
            boolean r7 = r2.O(r1)
            if (r7 == 0) goto L21
            r7 = 4
            goto L22
        L21:
            r7 = 2
        L22:
            r7 = r31 | r7
            r7 = r7 | 48
            boolean r10 = r2.c(r3)
            if (r10 == 0) goto L2f
            r10 = 256(0x100, float:3.59E-43)
            goto L31
        L2f:
            r10 = 128(0x80, float:1.8E-43)
        L31:
            r7 = r7 | r10
            boolean r10 = r2.O(r4)
            if (r10 == 0) goto L3b
            r10 = 2048(0x800, float:2.87E-42)
            goto L3d
        L3b:
            r10 = 1024(0x400, float:1.435E-42)
        L3d:
            r7 = r7 | r10
            boolean r10 = r2.O(r5)
            if (r10 == 0) goto L47
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L49
        L47:
            r10 = 8192(0x2000, float:1.148E-41)
        L49:
            r19 = r7 | r10
            r7 = 599187(0x92493, float:8.3964E-40)
            r7 = r19 & r7
            r10 = 599186(0x92492, float:8.39638E-40)
            if (r7 != r10) goto L66
            boolean r7 = r2.j()
            if (r7 != 0) goto L5c
            goto L66
        L5c:
            r2.I()
            r0 = r29
            r7 = r2
            r2 = r24
            goto L1ca
        L66:
            O0.i$a r7 = O0.i.a.f14365a
            r10 = 1065353216(0x3f800000, float:1.0)
            O0.i r11 = S.C2062f1.d(r7, r10)
            O0.e r12 = O0.c.a.f14339a
            m1.a0 r12 = S.C2076l.d(r12, r0)
            long r13 = r2.f86140T
            int r13 = java.lang.Long.hashCode(r13)
            z0.J0 r14 = r2.T()
            O0.i r11 = O0.h.c(r11, r2)
            o1.g$a r15 = p291o1.InterfaceC5563g.f66765I
            r15.getClass()
            o1.E$a r15 = p291o1.InterfaceC5563g.a.f66767b
            r2.G()
            boolean r8 = r2.f86139S
            if (r8 == 0) goto L94
            r2.H(r15)
            goto L97
        L94:
            r2.r()
        L97:
            o1.g$a$c r8 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r12, r8, r2)
            o1.g$a$e r12 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r14, r12, r2)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            o1.g$a$b r14 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r2, r13, r14)
            o1.g$a$a r13 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r2, r13)
            o1.g$a$d r9 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r11, r9, r2)
            mh.w r11 = Gj.f.m(r2)
            O0.i r0 = S.C2062f1.d(r7, r10)
            r10 = 0
            r3 = 6
            O0.i r0 = Gj.f.k(r0, r11, r10, r3)
            S.e$l r10 = S.C2057e.f18733c
            r20 = r3
            O0.e$a r3 = O0.c.a.f14350m
            r17 = r7
            r7 = 0
            S.z r3 = S.C2099x.a(r10, r3, r2, r7)
            r7 = r11
            long r10 = r2.f86140T
            int r10 = java.lang.Long.hashCode(r10)
            z0.J0 r11 = r2.T()
            O0.i r0 = O0.h.c(r0, r2)
            r2.G()
            r18 = r7
            boolean r7 = r2.f86139S
            if (r7 == 0) goto Leb
            r2.H(r15)
            goto Lee
        Leb:
            r2.r()
        Lee:
            p506z0.H1.c(r3, r8, r2)
            p506z0.H1.c(r11, r12, r2)
            J3.C1366x.f(r10, r2, r14, r2, r13)
            p506z0.H1.c(r0, r9, r2)
            r0 = 1065353216(0x3f800000, float:1.0)
            double r7 = (double) r0
            r9 = 0
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 <= 0) goto L104
            goto L109
        L104:
            java.lang.String r3 = "invalid weight; must be greater than zero"
            T.a.a(r3)
        L109:
            S.x0 r7 = new S.x0
            r3 = 1
            r7.<init>(r0, r3)
            Sb.v r0 = Sb.C2298v.f20504a
            r0.getClass()
            r0 = 54
            r8 = 0
            S.T0 r0 = Sb.C2298v.g(r8, r2, r0, r8)
            z0.E1 r8 = Rb.n.f17008c
            java.lang.Object r8 = r2.y(r8)
            bc.l r8 = (p036bc.l) r8
            float r8 = r8.f35817b
            r9 = 2
            S.T0 r8 = S.O0.a(r8, r9)
            S.T0 r9 = O2.j.j(r0, r8, r2)
            r0 = -1805032006(0xffffffff946965ba, float:-1.1783556E-26)
            r2.P(r0)
            r0 = r19 & 14
            r8 = 4
            if (r0 != r8) goto L13b
            r0 = r3
            goto L13c
        L13b:
            r0 = 0
        L13c:
            java.lang.Object r8 = r2.A()
            if (r0 != 0) goto L14b
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != r0) goto L147
            goto L14b
        L147:
            r0 = r29
            r10 = 0
            goto L156
        L14b:
            a9.c r8 = new a9.c
            r0 = r29
            r10 = 0
            r8.<init>(r1, r10, r0)
            r2.t(r8)
        L156:
            r15 = r8
            oi.l r15 = (p308oi.l) r15
            r2.Y(r10)
            r13 = 0
            r14 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r16 = r17
            r17 = 0
            r21 = r18
            r18 = 506(0x1fa, float:7.09E-43)
            r22 = r16
            r16 = r2
            r2 = r22
            r22 = r21
            U.C2403c.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r7 = r16
            r8 = -1805026297(0xffffffff94697c07, float:-1.1787954E-26)
            r7.P(r8)
            if (r6 != 0) goto L181
        L17f:
            r8 = 0
            goto L18b
        L181:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r20)
            r6.invoke(r7, r8)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            goto L17f
        L18b:
            r7.Y(r8)
            r8 = -1805025433(0xffffffff94697f67, float:-1.17886195E-26)
            r7.P(r8)
            if (r4 != 0) goto L19b
            if (r5 == 0) goto L199
            goto L19b
        L199:
            r8 = 0
            goto L1a3
        L19b:
            int r8 = r19 >> 9
            r8 = r8 & 126(0x7e, float:1.77E-43)
            c(r4, r5, r7, r8)
            goto L199
        L1a3:
            r7.Y(r8)
            r7.Y(r3)
            r9 = 807261311(0x301dd47f, float:5.741824E-10)
            r7.P(r9)
            if (r25 == 0) goto L1b5
            r9 = 0
            Sb.E1.a(r9, r7, r8, r3)
        L1b5:
            r7.Y(r8)
            z0.E1 r8 = Rb.n.f17007b
            r9 = r22
            z0.P0 r8 = r8.b(r9)
            H0.h r9 = p011a9.a.f28862a
            r10 = 56
            p506z0.F.a(r8, r9, r7, r10)
            r7.Y(r3)
        L1ca:
            z0.S0 r9 = r7.a0()
            if (r9 == 0) goto L1dd
            a9.d r0 = new a9.d
            r3 = r25
            r7 = r29
            r8 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L1dd:
            return
    }

    public static final void b(p011a9.i r11, int r12, p506z0.InterfaceC6988n r13, int r14) {
            S.c1 r0 = S.C2053c1.f18727a
            r1 = -1411955792(0xffffffffabd743b0, float:-1.5295456E-12)
            z0.q r6 = r13.i(r1)
            r13 = r14 & 6
            if (r13 != 0) goto L18
            boolean r13 = r6.O(r0)
            if (r13 == 0) goto L15
            r13 = 4
            goto L16
        L15:
            r13 = 2
        L16:
            r13 = r13 | r14
            goto L19
        L18:
            r13 = r14
        L19:
            r1 = r14 & 48
            if (r1 != 0) goto L29
            boolean r1 = r6.O(r11)
            if (r1 == 0) goto L26
            r1 = 32
            goto L28
        L26:
            r1 = 16
        L28:
            r13 = r13 | r1
        L29:
            r1 = r14 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L39
            boolean r1 = r6.e(r12)
            if (r1 == 0) goto L36
            r1 = 256(0x100, float:3.59E-43)
            goto L38
        L36:
            r1 = 128(0x80, float:1.8E-43)
        L38:
            r13 = r13 | r1
        L39:
            r1 = r13 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r1 != r2) goto L4b
            boolean r1 = r6.j()
            if (r1 != 0) goto L46
            goto L4b
        L46:
            r6.I()
            r4 = r12
            goto Lb8
        L4b:
            O0.i$a r1 = O0.i.a.f14365a
            r2 = 1065353216(0x3f800000, float:1.0)
            r9 = 1
            O0.i r0 = r0.a(r1, r2, r9)
            O0.e r1 = O0.c.a.f14339a
            r10 = 0
            m1.a0 r1 = S.C2076l.d(r1, r10)
            long r2 = r6.f86140T
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r6.T()
            O0.i r0 = O0.h.c(r0, r6)
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            r6.G()
            boolean r5 = r6.f86139S
            if (r5 == 0) goto L7b
            r6.H(r4)
            goto L7e
        L7b:
            r6.r()
        L7e:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r4, r6)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r1, r6)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r6, r1, r2)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r6, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r1, r6)
            r0 = -557500164(0xffffffffdec538fc, float:-7.105693E18)
            r6.P(r0)
            if (r11 != 0) goto La5
            r4 = r12
            goto Lb2
        La5:
            r7 = r13 & 896(0x380, float:1.256E-42)
            boolean r3 = r11.f28885b
            oi.a<kotlin.Unit> r5 = r11.f28886c
            java.lang.String r2 = r11.f28884a
            r8 = 0
            r4 = r12
            p011a9.o.a(r2, r3, r4, r5, r6, r7, r8)
        Lb2:
            r6.Y(r10)
            r6.Y(r9)
        Lb8:
            z0.S0 r12 = r6.a0()
            if (r12 == 0) goto Lc5
            a9.f r13 = new a9.f
            r13.<init>(r11, r4, r14)
            r12.f85921d = r13
        Lc5:
            return
    }

    public static final void c(p011a9.i r23, p011a9.i r24, p506z0.InterfaceC6988n r25, int r26) {
            r0 = r23
            r1 = r24
            r2 = r26
            r3 = -946644595(0xffffffffc793598d, float:-75443.1)
            r4 = r25
            z0.q r8 = r4.i(r3)
            r3 = r2 & 6
            if (r3 != 0) goto L1e
            boolean r3 = r8.O(r0)
            if (r3 == 0) goto L1b
            r3 = 4
            goto L1c
        L1b:
            r3 = 2
        L1c:
            r3 = r3 | r2
            goto L1f
        L1e:
            r3 = r2
        L1f:
            r4 = r2 & 48
            if (r4 != 0) goto L2f
            boolean r4 = r8.O(r1)
            if (r4 == 0) goto L2c
            r4 = 32
            goto L2e
        L2c:
            r4 = 16
        L2e:
            r3 = r3 | r4
        L2f:
            r4 = r3 & 19
            r5 = 18
            if (r4 != r5) goto L41
            boolean r4 = r8.j()
            if (r4 != 0) goto L3c
            goto L41
        L3c:
            r8.I()
            goto L13b
        L41:
            O0.i$a r12 = O0.i.a.f14365a
            r13 = 1065353216(0x3f800000, float:1.0)
            O0.i r4 = S.C2062f1.e(r12, r13)
            z0.E1 r5 = Rb.n.f17009d
            java.lang.Object r6 = r8.y(r5)
            bc.a r6 = (p036bc.a) r6
            long r6 = r6.f35658p
            V0.a0$a r9 = V0.a0.f23213a
            O0.i r4 = K.C1565w.b(r4, r6, r9)
            S.e$l r6 = S.C2057e.f18733c
            O0.e$a r7 = O0.c.a.f14350m
            r14 = 0
            S.z r6 = S.C2099x.a(r6, r7, r8, r14)
            long r9 = r8.f86140T
            int r7 = java.lang.Long.hashCode(r9)
            z0.J0 r9 = r8.T()
            O0.i r4 = O0.h.c(r4, r8)
            o1.g$a r10 = p291o1.InterfaceC5563g.f66765I
            r10.getClass()
            o1.E$a r15 = p291o1.InterfaceC5563g.a.f66767b
            r8.G()
            boolean r10 = r8.f86139S
            if (r10 == 0) goto L82
            r8.H(r15)
            goto L85
        L82:
            r8.r()
        L85:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r6, r10, r8)
            o1.g$a$e r6 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r9, r6, r8)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            o1.g$a$b r9 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r8, r7, r9)
            o1.g$a$a r7 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r8, r7)
            o1.g$a$d r14 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r14, r8)
            r4 = 2131165680(0x7f0701f0, float:1.7945584E38)
            float r4 = E1.M.f(r8, r4)
            java.lang.Object r5 = r8.y(r5)
            bc.a r5 = (p036bc.a) r5
            r16 = r12
            long r11 = r5.f35620G
            r5 = r10
            r10 = 1
            r17 = r5
            r5 = r4
            r4 = 0
            r18 = r9
            r9 = 0
            r20 = r7
            r19 = r18
            r21 = r11
            r12 = r6
            r6 = r21
            r11 = r17
            p446w0.C1.a(r4, r5, r6, r8, r9, r10)
            r4 = r16
            O0.i r4 = S.C2062f1.e(r4, r13)
            Sb.v r5 = Sb.C2298v.f20504a
            r5.getClass()
            r5 = 0
            r6 = 48
            r7 = 1
            S.T0 r6 = Sb.C2298v.d(r5, r8, r6, r7)
            O0.i r4 = S.O0.e(r4, r6)
            z0.E1 r6 = Rb.n.f17008c
            java.lang.Object r6 = r8.y(r6)
            bc.l r6 = (p036bc.l) r6
            float r6 = r6.f35817b
            r9 = 2
            O0.i r4 = S.O0.h(r4, r6, r5, r9)
            S.e$k r5 = S.C2057e.f18731a
            O0.e$b r6 = O0.c.a.f14348j
            r9 = 0
            S.a1 r5 = S.Y0.a(r5, r6, r8, r9)
            long r9 = r8.f86140T
            int r6 = java.lang.Long.hashCode(r9)
            z0.J0 r9 = r8.T()
            O0.i r4 = O0.h.c(r4, r8)
            r8.G()
            boolean r10 = r8.f86139S
            if (r10 == 0) goto L112
            r8.H(r15)
            goto L115
        L112:
            r8.r()
        L115:
            p506z0.H1.c(r5, r11, r8)
            p506z0.H1.c(r9, r12, r8)
            r5 = r19
            r9 = r20
            J3.C1366x.f(r6, r8, r5, r8, r9)
            p506z0.H1.c(r4, r14, r8)
            r4 = r3 & 112(0x70, float:1.57E-43)
            r5 = 6
            r4 = r4 | r5
            r6 = 5
            b(r1, r6, r8, r4)
            int r3 = r3 << 3
            r3 = r3 & 112(0x70, float:1.57E-43)
            r3 = r3 | r5
            b(r0, r5, r8, r3)
            r8.Y(r7)
            r8.Y(r7)
        L13b:
            z0.S0 r3 = r8.a0()
            if (r3 == 0) goto L148
            a9.e r4 = new a9.e
            r4.<init>(r0, r1, r2)
            r3.f85921d = r4
        L148:
            return
    }
}
