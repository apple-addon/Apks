package H;

/* JADX INFO: renamed from: H.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1174l0 {
    public static final void a(I.C0 r16, O0.i r17, I.E r18, p308oi.l r19, H0.h r20, p506z0.InterfaceC6988n r21, int r22) {
            r1 = r16
            r2 = r17
            r3 = r18
            r5 = r20
            r6 = r22
            r0 = -1877370462(0xffffffff901999a2, float:-3.0292284E-29)
            r4 = r21
            z0.q r0 = r4.i(r0)
            r4 = r6 & 6
            if (r4 != 0) goto L22
            boolean r4 = r0.O(r1)
            if (r4 == 0) goto L1f
            r4 = 4
            goto L20
        L1f:
            r4 = 2
        L20:
            r4 = r4 | r6
            goto L23
        L22:
            r4 = r6
        L23:
            r8 = r6 & 48
            if (r8 != 0) goto L33
            boolean r8 = r0.O(r2)
            if (r8 == 0) goto L30
            r8 = 32
            goto L32
        L30:
            r8 = 16
        L32:
            r4 = r4 | r8
        L33:
            r8 = r6 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L43
            boolean r8 = r0.C(r3)
            if (r8 == 0) goto L40
            r8 = 256(0x100, float:3.59E-43)
            goto L42
        L40:
            r8 = 128(0x80, float:1.8E-43)
        L42:
            r4 = r4 | r8
        L43:
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            r8 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r8 != 0) goto L55
            boolean r8 = r0.C(r5)
            if (r8 == 0) goto L52
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L54
        L52:
            r8 = 8192(0x2000, float:1.148E-41)
        L54:
            r4 = r4 | r8
        L55:
            r8 = r4 & 9363(0x2493, float:1.312E-41)
            r9 = 9362(0x2492, float:1.3119E-41)
            r10 = 1
            r11 = 0
            if (r8 == r9) goto L5f
            r8 = r10
            goto L60
        L5f:
            r8 = r11
        L60:
            r9 = r4 & 1
            boolean r8 = r0.s(r9, r8)
            if (r8 == 0) goto L20c
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            java.lang.Object r9 = r0.A()
            if (r9 != r8) goto L75
            H.d0 r9 = H.C1158d0.f5783a
            r0.t(r9)
        L75:
            oi.l r9 = (p308oi.l) r9
            java.lang.Object r12 = r0.A()
            I.b0 r13 = r1.f6558a
            if (r12 != r8) goto L90
            M0.q r12 = new M0.q
            r12.<init>()
            z0.C0 r14 = r13.f6712b
            java.lang.Object r14 = r14.getValue()
            r12.add(r14)
            r0.t(r12)
        L90:
            M0.q r12 = (M0.q) r12
            java.lang.Object r14 = r0.A()
            if (r14 != r8) goto L9f
            F.K r14 = F.W.b()
            r0.t(r14)
        L9f:
            F.K r14 = (F.K) r14
            z0.C0 r13 = r13.f6712b
            java.lang.Object r13 = r13.getValue()
            z0.C0 r15 = r1.f6561d
            java.lang.Object r7 = r15.getValue()
            boolean r7 = kotlin.jvm.internal.l.c(r13, r7)
            r13 = 316295552(0x12da4980, float:1.3775853E-27)
            if (r7 == 0) goto L104
            r7 = 321145192(0x13244968, float:2.0735902E-27)
            r0.P(r7)
            int r7 = r12.size()
            if (r7 != r10) goto Ld8
            java.lang.Object r7 = r12.get(r11)
            java.lang.Object r10 = r15.getValue()
            boolean r7 = kotlin.jvm.internal.l.c(r7, r10)
            if (r7 != 0) goto Ld1
            goto Ld8
        Ld1:
            r0.P(r13)
        Ld4:
            r0.Y(r11)
            goto L100
        Ld8:
            r7 = 321279546(0x1326563a, float:2.0994659E-27)
            r0.P(r7)
            r4 = r4 & 14
            r7 = 4
            if (r4 != r7) goto Le5
            r4 = 1
            goto Le6
        Le5:
            r4 = r11
        Le6:
            java.lang.Object r7 = r0.A()
            if (r4 != 0) goto Lee
            if (r7 != r8) goto Lf7
        Lee:
            H.e0 r7 = new H.e0
            r4 = 0
            r7.<init>(r1, r4)
            r0.t(r7)
        Lf7:
            oi.l r7 = (p308oi.l) r7
            p042bi.s.K(r12, r7)
            r14.g()
            goto Ld4
        L100:
            r0.Y(r11)
            goto L108
        L104:
            r0.P(r13)
            goto L100
        L108:
            java.lang.Object r4 = r15.getValue()
            boolean r4 = r14.a(r4)
            if (r4 != 0) goto L178
            r4 = 321536443(0x132a41bb, float:2.1489424E-27)
            r0.P(r4)
            java.util.ListIterator r4 = r12.listIterator()
            r7 = r11
        L11d:
            r8 = r4
            M0.u r8 = (M0.u) r8
            boolean r10 = r8.hasNext()
            r13 = -1
            if (r10 == 0) goto L141
            java.lang.Object r8 = r8.next()
            java.lang.Object r8 = r9.invoke(r8)
            java.lang.Object r10 = r15.getValue()
            java.lang.Object r10 = r9.invoke(r10)
            boolean r8 = kotlin.jvm.internal.l.c(r8, r10)
            if (r8 == 0) goto L13e
            goto L142
        L13e:
            int r7 = r7 + 1
            goto L11d
        L141:
            r7 = r13
        L142:
            if (r7 != r13) goto L14c
            java.lang.Object r4 = r15.getValue()
            r12.add(r4)
            goto L153
        L14c:
            java.lang.Object r4 = r15.getValue()
            r12.set(r7, r4)
        L153:
            r14.g()
            int r4 = r12.size()
            r7 = r11
        L15b:
            if (r7 >= r4) goto L174
            java.lang.Object r8 = r12.get(r7)
            H.j0 r10 = new H.j0
            r10.<init>(r1, r3, r8, r5)
            r13 = -934471669(0xffffffffc84d180b, float:-210016.17)
            r15 = 1
            H0.h r10 = H0.i.c(r13, r15, r10, r0)
            r14.m(r8, r10)
            int r7 = r7 + 1
            goto L15b
        L174:
            r0.Y(r11)
            goto L17c
        L178:
            r0.P(r13)
            goto L174
        L17c:
            O0.e r4 = O0.c.a.f14339a
            m1.a0 r4 = S.C2076l.d(r4, r11)
            long r7 = r0.f86140T
            int r7 = java.lang.Long.hashCode(r7)
            z0.J0 r8 = r0.T()
            O0.i r10 = O0.h.c(r2, r0)
            o1.g$a r13 = p291o1.InterfaceC5563g.f66765I
            r13.getClass()
            o1.E$a r13 = p291o1.InterfaceC5563g.a.f66767b
            r0.G()
            boolean r15 = r0.f86139S
            if (r15 == 0) goto L1a2
            r0.H(r13)
            goto L1a5
        L1a2:
            r0.r()
        L1a5:
            o1.g$a$c r13 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r4, r13, r0)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r8, r4, r0)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r7)
            o1.g$a$b r7 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r0, r4, r7)
            o1.g$a$a r4 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r0, r4)
            o1.g$a$d r4 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r10, r4, r0)
            r4 = -1312707512(0xffffffffb1c1ac48, float:-5.6366254E-9)
            r0.P(r4)
            int r4 = r12.size()
            r7 = r11
        L1cd:
            if (r7 >= r4) goto L203
            java.lang.Object r8 = r12.get(r7)
            r10 = 1171574969(0x45d4d0b9, float:6810.0903)
            java.lang.Object r13 = r9.invoke(r8)
            r0.F(r10, r13)
            java.lang.Object r8 = r14.d(r8)
            oi.p r8 = (p308oi.p) r8
            if (r8 != 0) goto L1ef
            r8 = 1959122128(0x74c5d4d0, float:1.2539048E32)
            r0.P(r8)
        L1eb:
            r0.Y(r11)
            goto L1fd
        L1ef:
            r10 = 1171576145(0x45d4d551, float:6810.6646)
            r0.P(r10)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r11)
            r8.invoke(r0, r10)
            goto L1eb
        L1fd:
            r0.Y(r11)
            int r7 = r7 + 1
            goto L1cd
        L203:
            r0.Y(r11)
            r15 = 1
            r0.Y(r15)
            r4 = r9
            goto L211
        L20c:
            r0.I()
            r4 = r19
        L211:
            z0.S0 r7 = r0.a0()
            if (r7 == 0) goto L21e
            H.k0 r0 = new H.k0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L21e:
            return
    }

    public static final void b(java.lang.Object r14, O0.i r15, I.E r16, java.lang.String r17, H0.h r18, p506z0.InterfaceC6988n r19, int r20, int r21) {
            r6 = r20
            r0 = -513216493(0xffffffffe168f013, float:-2.6855899E20)
            r1 = r19
            z0.q r12 = r1.i(r0)
            r0 = r6 & 6
            if (r0 != 0) goto L23
            r0 = r6 & 8
            if (r0 != 0) goto L18
            boolean r0 = r12.O(r14)
            goto L1c
        L18:
            boolean r0 = r12.C(r14)
        L1c:
            if (r0 == 0) goto L20
            r0 = 4
            goto L21
        L20:
            r0 = 2
        L21:
            r0 = r0 | r6
            goto L24
        L23:
            r0 = r6
        L24:
            r1 = r21 & 2
            if (r1 == 0) goto L2b
            r0 = r0 | 48
            goto L3b
        L2b:
            r2 = r6 & 48
            if (r2 != 0) goto L3b
            boolean r2 = r12.O(r15)
            if (r2 == 0) goto L38
            r2 = 32
            goto L3a
        L38:
            r2 = 16
        L3a:
            r0 = r0 | r2
        L3b:
            r2 = r6 & 384(0x180, float:5.38E-43)
            r9 = r16
            if (r2 != 0) goto L4d
            boolean r2 = r12.C(r9)
            if (r2 == 0) goto L4a
            r2 = 256(0x100, float:3.59E-43)
            goto L4c
        L4a:
            r2 = 128(0x80, float:1.8E-43)
        L4c:
            r0 = r0 | r2
        L4d:
            r2 = r21 & 8
            if (r2 == 0) goto L56
            r0 = r0 | 3072(0xc00, float:4.305E-42)
        L53:
            r3 = r17
            goto L68
        L56:
            r3 = r6 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L53
            r3 = r17
            boolean r4 = r12.O(r3)
            if (r4 == 0) goto L65
            r4 = 2048(0x800, float:2.87E-42)
            goto L67
        L65:
            r4 = 1024(0x400, float:1.435E-42)
        L67:
            r0 = r0 | r4
        L68:
            r4 = r6 & 24576(0x6000, float:3.4438E-41)
            r11 = r18
            if (r4 != 0) goto L7a
            boolean r4 = r12.C(r11)
            if (r4 == 0) goto L77
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L79
        L77:
            r4 = 8192(0x2000, float:1.148E-41)
        L79:
            r0 = r0 | r4
        L7a:
            r4 = r0 & 9363(0x2493, float:1.312E-41)
            r5 = 9362(0x2492, float:1.3119E-41)
            r7 = 0
            if (r4 == r5) goto L83
            r4 = 1
            goto L84
        L83:
            r4 = r7
        L84:
            r5 = r0 & 1
            boolean r4 = r12.s(r5, r4)
            if (r4 == 0) goto Lae
            if (r1 == 0) goto L90
            O0.i$a r15 = O0.i.a.f14365a
        L90:
            r8 = r15
            if (r2 == 0) goto L96
            java.lang.String r15 = "Crossfade"
            goto L97
        L96:
            r15 = r3
        L97:
            r1 = r0 & 14
            int r2 = r0 >> 6
            r2 = r2 & 112(0x70, float:1.57E-43)
            r1 = r1 | r2
            I.C0 r7 = I.P0.e(r14, r15, r12, r1, r7)
            r1 = 58352(0xe3f0, float:8.1769E-41)
            r13 = r0 & r1
            r10 = 0
            a(r7, r8, r9, r10, r11, r12, r13)
            r4 = r15
            r2 = r8
            goto Lb3
        Lae:
            r12.I()
            r2 = r15
            r4 = r3
        Lb3:
            z0.S0 r15 = r12.a0()
            if (r15 == 0) goto Lc7
            H.c0 r0 = new H.c0
            r1 = r14
            r3 = r16
            r5 = r18
            r7 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r15.f85921d = r0
        Lc7:
            return
    }
}
