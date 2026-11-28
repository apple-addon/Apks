package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Z3 {
    public static final void a(O0.i r36, java.lang.String r37, Sb.U3 r38, boolean r39, p308oi.a r40, p506z0.InterfaceC6988n r41, int r42, int r43) {
            r2 = r37
            r4 = r39
            r6 = r42
            r1 = 32
            r3 = 4
            java.lang.String r5 = "title"
            kotlin.jvm.internal.l.g(r2, r5)
            r5 = -928596582(0xffffffffc8a6bd9a, float:-341484.8)
            r7 = r41
            z0.q r5 = r7.i(r5)
            r7 = 1
            r8 = r43 & 1
            if (r8 == 0) goto L22
            r9 = r6 | 6
            r10 = r9
            r9 = r36
            goto L36
        L22:
            r9 = r6 & 6
            if (r9 != 0) goto L33
            r9 = r36
            boolean r10 = r5.O(r9)
            if (r10 == 0) goto L30
            r10 = r3
            goto L31
        L30:
            r10 = 2
        L31:
            r10 = r10 | r6
            goto L36
        L33:
            r9 = r36
            r10 = r6
        L36:
            r11 = r6 & 48
            if (r11 != 0) goto L45
            boolean r11 = r5.O(r2)
            if (r11 == 0) goto L42
            r11 = r1
            goto L44
        L42:
            r11 = 16
        L44:
            r10 = r10 | r11
        L45:
            r3 = r43 & 4
            r11 = 0
            if (r3 == 0) goto L4d
            r10 = r10 | 384(0x180, float:5.38E-43)
            goto L5d
        L4d:
            r3 = r6 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L5d
            boolean r3 = r5.O(r11)
            if (r3 == 0) goto L5a
            r3 = 256(0x100, float:3.59E-43)
            goto L5c
        L5a:
            r3 = 128(0x80, float:1.8E-43)
        L5c:
            r10 = r10 | r3
        L5d:
            r3 = r6 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L76
            r3 = r43 & 8
            if (r3 != 0) goto L70
            r3 = r38
            boolean r12 = r5.O(r3)
            if (r12 == 0) goto L72
            r12 = 2048(0x800, float:2.87E-42)
            goto L74
        L70:
            r3 = r38
        L72:
            r12 = 1024(0x400, float:1.435E-42)
        L74:
            r10 = r10 | r12
            goto L78
        L76:
            r3 = r38
        L78:
            r12 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L88
            boolean r12 = r5.c(r4)
            if (r12 == 0) goto L85
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L87
        L85:
            r12 = 8192(0x2000, float:1.148E-41)
        L87:
            r10 = r10 | r12
        L88:
            r1 = r43 & 32
            r13 = 196608(0x30000, float:2.75506E-40)
            if (r1 == 0) goto L92
            r10 = r10 | r13
        L8f:
            r13 = r40
            goto La3
        L92:
            r13 = r13 & r6
            if (r13 != 0) goto L8f
            r13 = r40
            boolean r14 = r5.C(r13)
            if (r14 == 0) goto La0
            r14 = 131072(0x20000, float:1.83671E-40)
            goto La2
        La0:
            r14 = 65536(0x10000, float:9.1835E-41)
        La2:
            r10 = r10 | r14
        La3:
            r14 = 74899(0x12493, float:1.04956E-40)
            r14 = r14 & r10
            r15 = 74898(0x12492, float:1.04954E-40)
            if (r14 != r15) goto Lbb
            boolean r14 = r5.j()
            if (r14 != 0) goto Lb3
            goto Lbb
        Lb3:
            r5.I()
            r7 = r5
            r1 = r9
            r5 = r13
            goto L26c
        Lbb:
            r5.z0()
            r14 = r6 & 1
            O0.i$a r15 = O0.i.a.f14365a
            if (r14 == 0) goto Ld8
            boolean r14 = r5.g0()
            if (r14 == 0) goto Lcb
            goto Ld8
        Lcb:
            r5.I()
            r1 = r43 & 8
            if (r1 == 0) goto Ld4
            r10 = r10 & (-7169(0xffffffffffffe3ff, float:NaN))
        Ld4:
            r16 = r9
            r1 = r13
            goto Lea
        Ld8:
            if (r8 == 0) goto Ldb
            r9 = r15
        Ldb:
            r8 = r43 & 8
            if (r8 == 0) goto Le5
            Sb.U3 r3 = Sb.V3.a(r5)
            r10 = r10 & (-7169(0xffffffffffffe3ff, float:NaN))
        Le5:
            if (r1 == 0) goto Ld4
            r16 = r9
            r1 = r11
        Lea:
            r5.Z()
            z1.c$b r8 = new z1.c$b
            r8.<init>()
            r8.c(r2)
            bi.y r9 = p042bi.y.f36259a
            r11 = -1047834322(0xffffffffc18b512e, float:-17.414639)
            r5.P(r11)
            if (r4 == 0) goto L153
            float r9 = Sb.C2157a4.f20039a
            r9 = 8239(0x202f, float:1.1545E-41)
            java.lang.StringBuilder r11 = r8.f86350a
            r11.append(r9)
            z0.E1 r9 = p312p1.C5675o0.f67966h
            java.lang.Object r9 = r5.y(r9)
            O1.c r9 = (O1.c) r9
            float r9 = r9.y1()
            long r13 = r3.f19857b
            b0.L0 r11 = new b0.L0
            z1.A r17 = new z1.A
            float r12 = (float) r7
            r36 = r1
            r0 = 8589934592(0x200000000, double:4.243991582E-314)
            long r19 = O1.q.p(r0, r12)
            long r21 = O1.q.p(r0, r12)
            r18 = 1
            r17.<init>(r18, r19, r21)
            r0 = r17
            Sb.Y3 r1 = new Sb.Y3
            r1.<init>(r13, r9)
            H0.h r9 = new H0.h
            r12 = -731606624(0xffffffffd46491a0, float:-3.926783E12)
            r9.<init>(r12, r1, r7)
            r11.<init>(r0, r9)
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "chevron-id"
            r0.<init>(r1, r11)
            java.util.Map r9 = p042bi.G.o(r0)
            p024b0.M0.a(r8, r1)
        L14f:
            r22 = r9
            r0 = 0
            goto L156
        L153:
            r36 = r1
            goto L14f
        L156:
            r5.Y(r0)
            float r18 = Sb.C2157a4.f20039a
            r19 = 0
            r20 = 0
            r17 = 0
            r21 = 13
            O0.i r29 = S.O0.j(r16, r17, r18, r19, r20, r21)
            r0 = r16
            r1 = -1047814401(0xffffffffc18b9eff, float:-17.452635)
            r5.P(r1)
            java.lang.Object r1 = r5.A()
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r9) goto L17b
            Q.l r1 = J3.C1344j.c(r5)
        L17b:
            r30 = r1
            Q.k r30 = (Q.k) r30
            r1 = 0
            r5.Y(r1)
            r1 = -1047811503(0xffffffffc18baa51, float:-17.458162)
            r5.P(r1)
            r1 = 458752(0x70000, float:6.42848E-40)
            r1 = r1 & r10
            r10 = 131072(0x20000, float:1.83671E-40)
            if (r1 != r10) goto L192
            r1 = r7
            goto L193
        L192:
            r1 = 0
        L193:
            java.lang.Object r10 = r5.A()
            if (r1 != 0) goto L1a0
            if (r10 != r9) goto L19c
            goto L1a0
        L19c:
            r9 = 0
            r1 = r36
            goto L1ab
        L1a0:
            Sb.W3 r10 = new Sb.W3
            r1 = r36
            r9 = 0
            r10.<init>(r9, r1)
            r5.t(r10)
        L1ab:
            r34 = r10
            oi.a r34 = (p308oi.a) r34
            r5.Y(r9)
            r32 = 0
            r33 = 0
            r31 = 0
            r35 = 28
            O0.i r10 = K.U.b(r29, r30, r31, r32, r33, r34, r35)
            S.e$l r11 = S.C2057e.f18733c
            O0.e$a r12 = O0.c.a.f14350m
            S.z r11 = S.C2099x.a(r11, r12, r5, r9)
            long r12 = r5.f86140T
            int r9 = java.lang.Long.hashCode(r12)
            z0.J0 r12 = r5.T()
            O0.i r10 = O0.h.c(r10, r5)
            o1.g$a r13 = p291o1.InterfaceC5563g.f66765I
            r13.getClass()
            o1.E$a r13 = p291o1.InterfaceC5563g.a.f66767b
            r5.G()
            boolean r14 = r5.f86139S
            if (r14 == 0) goto L1e6
            r5.H(r13)
            goto L1e9
        L1e6:
            r5.r()
        L1e9:
            o1.g$a$c r13 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r11, r13, r5)
            o1.g$a$e r11 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r12, r11, r5)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            o1.g$a$b r11 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r5, r9, r11)
            o1.g$a$a r9 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r5, r9)
            o1.g$a$d r9 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r10, r9, r5)
            z1.c r8 = r8.i()
            long r9 = r3.f19856a
            z0.E1 r11 = Rb.n.f17010e
            java.lang.Object r11 = r5.y(r11)
            bc.g r11 = (p036bc.g) r11
            g8.a r11 = r11.f35703f
            z1.X r24 = r11.d(r5)
            r23 = 0
            r26 = 0
            r11 = r7
            r7 = r8
            r8 = 0
            r13 = r11
            r11 = 0
            r16 = r13
            r13 = 0
            r17 = r15
            r15 = 0
            r18 = r16
            r19 = r17
            r16 = 0
            r20 = r18
            r18 = 0
            r21 = r19
            r19 = 0
            r25 = r20
            r20 = 0
            r27 = r21
            r21 = 0
            r28 = r27
            r27 = 0
            r29 = r28
            r28 = 196602(0x2fffa, float:2.75498E-40)
            r25 = r5
            r5 = r29
            p446w0.S5.c(r7, r8, r9, r11, r13, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r7 = r25
            r8 = 203608137(0xc22d049, float:1.2542705E-31)
            r7.P(r8)
            float r8 = Sb.C2157a4.f20040b
            O0.i r5 = S.C2062f1.f(r5, r8)
            E1.M.c(r5, r7)
            r9 = 0
            r7.Y(r9)
            r11 = 1
            r7.Y(r11)
            r5 = r1
            r1 = r0
        L26c:
            z0.S0 r8 = r7.a0()
            if (r8 == 0) goto L27b
            Sb.X3 r0 = new Sb.X3
            r7 = r43
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L27b:
            return
    }
}
