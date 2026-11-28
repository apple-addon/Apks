package p011a9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class m {
    public static final void a(java.lang.String r20, O0.i.a r21, boolean r22, p011a9.i r23, H0.h r24, p506z0.InterfaceC6988n r25, int r26, int r27) {
            r1 = r20
            r4 = r23
            java.lang.String r0 = "title"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 769464672(0x2ddd1960, float:2.513606E-11)
            r2 = r25
            z0.q r14 = r2.i(r0)
            boolean r0 = r14.O(r1)
            r2 = 2
            r3 = 4
            if (r0 == 0) goto L1c
            r0 = r3
            goto L1d
        L1c:
            r0 = r2
        L1d:
            r0 = r26 | r0
            r5 = r0 | 48
            r6 = r27 & 4
            if (r6 == 0) goto L2b
            r0 = r0 | 432(0x1b0, float:6.05E-43)
            r5 = r0
            r0 = r22
            goto L39
        L2b:
            r0 = r22
            boolean r7 = r14.c(r0)
            if (r7 == 0) goto L36
            r7 = 256(0x100, float:3.59E-43)
            goto L38
        L36:
            r7 = 128(0x80, float:1.8E-43)
        L38:
            r5 = r5 | r7
        L39:
            boolean r7 = r14.O(r4)
            r8 = 2048(0x800, float:2.87E-42)
            if (r7 == 0) goto L43
            r7 = r8
            goto L45
        L43:
            r7 = 1024(0x400, float:1.435E-42)
        L45:
            r5 = r5 | r7
            r5 = r5 | 24576(0x6000, float:3.4438E-41)
            r7 = 74899(0x12493, float:1.04956E-40)
            r7 = r7 & r5
            r9 = 74898(0x12492, float:1.04954E-40)
            if (r7 != r9) goto L60
            boolean r7 = r14.j()
            if (r7 != 0) goto L58
            goto L60
        L58:
            r14.I()
            r2 = r21
            r3 = r0
            goto L153
        L60:
            O0.i$a r7 = O0.i.a.f14365a
            r9 = 0
            if (r6 == 0) goto L66
            r0 = r9
        L66:
            r6 = 1065353216(0x3f800000, float:1.0)
            O0.i r6 = S.C2062f1.d(r7, r6)
            O0.e r10 = O0.c.a.f14339a
            m1.a0 r10 = S.C2076l.d(r10, r9)
            long r11 = r14.f86140T
            int r11 = java.lang.Long.hashCode(r11)
            z0.J0 r12 = r14.T()
            O0.i r6 = O0.h.c(r6, r14)
            o1.g$a r13 = p291o1.InterfaceC5563g.f66765I
            r13.getClass()
            o1.E$a r13 = p291o1.InterfaceC5563g.a.f66767b
            r14.G()
            boolean r15 = r14.f86139S
            if (r15 == 0) goto L92
            r14.H(r13)
            goto L95
        L92:
            r14.r()
        L95:
            o1.g$a$c r13 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r10, r13, r14)
            o1.g$a$e r10 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r12, r10, r14)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r11)
            o1.g$a$b r11 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r14, r10, r11)
            o1.g$a$a r10 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r14, r10)
            o1.g$a$d r10 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r6, r10, r14)
            mh.w r6 = Gj.f.m(r14)
            r10 = 6
            r11 = 0
            O0.i r10 = Gj.f.k(r7, r6, r11, r10)
            Sb.v r12 = Sb.C2298v.f20504a
            r12.getClass()
            r12 = 390(0x186, float:5.47E-43)
            S.T0 r11 = Sb.C2298v.e(r9, r11, r14, r12, r2)
            z0.E1 r12 = Rb.n.f17008c
            java.lang.Object r12 = r14.y(r12)
            bc.l r12 = (p036bc.l) r12
            float r12 = r12.f35817b
            S.T0 r2 = S.O0.a(r12, r2)
            S.T0 r2 = O2.j.j(r11, r2, r14)
            r11 = 904113605(0x35e3adc5, float:1.6963392E-6)
            r14.P(r11)
            r11 = r5 & 14
            r12 = 1
            if (r11 != r3) goto Le6
            r3 = r12
            goto Le7
        Le6:
            r3 = r9
        Le7:
            r5 = r5 & 7168(0x1c00, float:1.0045E-41)
            if (r5 != r8) goto Led
            r5 = r12
            goto Lee
        Led:
            r5 = r9
        Lee:
            r3 = r3 | r5
            java.lang.Object r5 = r14.A()
            if (r3 != 0) goto Lfd
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r3) goto Lfa
            goto Lfd
        Lfa:
            r8 = r24
            goto L108
        Lfd:
            a9.j r5 = new a9.j
            r3 = 0
            r8 = r24
            r5.<init>(r1, r8, r4, r3)
            r14.t(r5)
        L108:
            r13 = r5
            oi.l r13 = (p308oi.l) r13
            r14.Y(r9)
            r11 = 0
            r3 = r12
            r12 = 0
            r5 = r6
            r6 = 0
            r8 = 0
            r15 = r9
            r9 = 0
            r16 = r5
            r5 = r10
            r10 = 0
            r17 = r15
            r15 = 0
            r18 = r16
            r16 = 506(0x1fa, float:7.09E-43)
            r21 = r7
            r7 = r2
            r2 = r21
            r21 = r0
            r0 = r3
            r3 = r17
            r19 = r18
            U.C2403c.a(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r5 = 904134820(0x35e400a4, float:1.698751E-6)
            r14.P(r5)
            if (r21 == 0) goto L13c
            r5 = 0
            Sb.E1.a(r5, r14, r3, r0)
        L13c:
            r14.Y(r3)
            z0.E1 r3 = Rb.n.f17007b
            r5 = r19
            z0.P0 r3 = r3.b(r5)
            H0.h r5 = p011a9.b.f28864a
            r6 = 56
            p506z0.F.a(r3, r5, r14, r6)
            r14.Y(r0)
            r3 = r21
        L153:
            z0.S0 r8 = r14.a0()
            if (r8 == 0) goto L166
            a9.k r0 = new a9.k
            r5 = r24
            r6 = r26
            r7 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L166:
            return
    }
}
