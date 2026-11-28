package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class K2 {
    public static final void a(O0.i r22, p308oi.p r23, p308oi.p r24, H0.h r25, long r26, boolean r28, p506z0.InterfaceC6988n r29, int r30, int r31) {
            r8 = r30
            r0 = -1718497947(0xffffffff9991cd65, float:-1.5075607E-23)
            r1 = r29
            z0.q r15 = r1.i(r0)
            r0 = r31 & 1
            if (r0 == 0) goto L15
            r1 = r8 | 6
            r2 = r1
            r1 = r22
            goto L21
        L15:
            r1 = r22
            boolean r2 = r15.O(r1)
            if (r2 == 0) goto L1f
            r2 = 4
            goto L20
        L1f:
            r2 = 2
        L20:
            r2 = r2 | r8
        L21:
            r3 = r31 & 2
            if (r3 == 0) goto L2a
            r2 = r2 | 48
        L27:
            r4 = r23
            goto L3c
        L2a:
            r4 = r8 & 48
            if (r4 != 0) goto L27
            r4 = r23
            boolean r5 = r15.C(r4)
            if (r5 == 0) goto L39
            r5 = 32
            goto L3b
        L39:
            r5 = 16
        L3b:
            r2 = r2 | r5
        L3c:
            r5 = r31 & 4
            if (r5 == 0) goto L45
            r2 = r2 | 384(0x180, float:5.38E-43)
        L42:
            r6 = r24
            goto L57
        L45:
            r6 = r8 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L42
            r6 = r24
            boolean r7 = r15.C(r6)
            if (r7 == 0) goto L54
            r7 = 256(0x100, float:3.59E-43)
            goto L56
        L54:
            r7 = 128(0x80, float:1.8E-43)
        L56:
            r2 = r2 | r7
        L57:
            r7 = r31 & 16
            r9 = r26
            if (r7 != 0) goto L66
            boolean r7 = r15.f(r9)
            if (r7 == 0) goto L66
            r7 = 16384(0x4000, float:2.2959E-41)
            goto L68
        L66:
            r7 = 8192(0x2000, float:1.148E-41)
        L68:
            r2 = r2 | r7
            r7 = r31 & 32
            r11 = 196608(0x30000, float:2.75506E-40)
            if (r7 == 0) goto L73
            r2 = r2 | r11
        L70:
            r11 = r28
            goto L84
        L73:
            r11 = r11 & r8
            if (r11 != 0) goto L70
            r11 = r28
            boolean r12 = r15.c(r11)
            if (r12 == 0) goto L81
            r12 = 131072(0x20000, float:1.83671E-40)
            goto L83
        L81:
            r12 = 65536(0x10000, float:9.1835E-41)
        L83:
            r2 = r2 | r12
        L84:
            r12 = 74899(0x12493, float:1.04956E-40)
            r12 = r12 & r2
            r13 = 74898(0x12492, float:1.04954E-40)
            if (r12 != r13) goto L9d
            boolean r12 = r15.j()
            if (r12 != 0) goto L94
            goto L9d
        L94:
            r15.I()
            r2 = r4
            r3 = r6
            r5 = r9
            r7 = r11
            goto L1b4
        L9d:
            r15.z0()
            r12 = r8 & 1
            r13 = 0
            r14 = -57345(0xffffffffffff1fff, float:NaN)
            if (r12 == 0) goto Lc0
            boolean r12 = r15.g0()
            if (r12 == 0) goto Laf
            goto Lc0
        Laf:
            r15.I()
            r0 = r31 & 16
            if (r0 == 0) goto Lb7
            r2 = r2 & r14
        Lb7:
            r0 = r1
            r19 = r2
            r1 = r9
            r18 = r11
            r9 = r4
            r10 = r6
            goto Lf1
        Lc0:
            if (r0 == 0) goto Lc5
            O0.i$a r0 = O0.i.a.f14365a
            goto Lc6
        Lc5:
            r0 = r1
        Lc6:
            if (r3 == 0) goto Lcb
            H0.h r1 = Sb.C2202h0.f20183a
            goto Lcc
        Lcb:
            r1 = r4
        Lcc:
            if (r5 == 0) goto Ld1
            H0.h r3 = Sb.C2202h0.f20184b
            r6 = r3
        Ld1:
            r3 = r31 & 16
            if (r3 == 0) goto Le1
            z0.E1 r3 = Rb.n.f17009d
            java.lang.Object r3 = r15.y(r3)
            bc.a r3 = (p036bc.a) r3
            long r3 = r3.f35660r
            r2 = r2 & r14
            r9 = r3
        Le1:
            r19 = r2
            if (r7 == 0) goto Lee
            r18 = r13
        Le7:
            r20 = r9
            r9 = r1
            r10 = r6
            r1 = r20
            goto Lf1
        Lee:
            r18 = r11
            goto Le7
        Lf1:
            r15.Z()
            S.e$l r3 = S.C2057e.f18733c
            O0.e$a r4 = O0.c.a.f14350m
            S.z r3 = S.C2099x.a(r3, r4, r15, r13)
            long r4 = r15.f86140T
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r15.T()
            O0.i r6 = O0.h.c(r0, r15)
            o1.g$a r7 = p291o1.InterfaceC5563g.f66765I
            r7.getClass()
            o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
            r15.G()
            boolean r11 = r15.f86139S
            if (r11 == 0) goto L11c
            r15.H(r7)
            goto L11f
        L11c:
            r15.r()
        L11f:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r7, r15)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r3, r15)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r15, r3, r4)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r15, r3)
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r6, r3, r15)
            int r3 = r19 >> 3
            r3 = r3 & 14
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r9.invoke(r15, r3)
            int r3 = r19 >> 12
            r6 = r3 & 14
            r7 = 14
            r3 = 0
            r5 = r15
            w0.N r11 = p446w0.O.a(r1, r3, r5, r6, r7)
            z0.E1 r3 = Rb.n.f17011f
            java.lang.Object r3 = r15.y(r3)
            bc.f r3 = (p036bc.f) r3
            a0.g r3 = r3.f35685j
            r4 = 1279510923(0x4c43c98b, float:5.132446E7)
            r15.P(r4)
            if (r18 == 0) goto L17c
            r4 = 2131166736(0x7f070610, float:1.7947726E38)
            float r4 = E1.M.f(r15, r4)
            z0.E1 r5 = Rb.n.f17009d
            java.lang.Object r5 = r15.y(r5)
            bc.a r5 = (p036bc.a) r5
            long r5 = r5.f35629P
            K.M r4 = Bd.c.b(r5, r4)
            goto L17d
        L17c:
            r4 = 0
        L17d:
            r15.Y(r13)
            Sb.J2 r5 = new Sb.J2
            r6 = r25
            r5.<init>(r6)
            r7 = -996897155(0xffffffffc4948e7d, float:-1188.4528)
            r12 = 1
            H0.h r14 = H0.i.c(r7, r12, r5, r15)
            r5 = r9
            r9 = 0
            r7 = r12
            r12 = 0
            r16 = 196608(0x30000, float:2.75506E-40)
            r17 = 9
            r13 = r10
            r10 = r3
            r3 = r13
            r13 = r4
            p446w0.T.a(r9, r10, r11, r12, r13, r14, r15, r16, r17)
            int r4 = r19 >> 6
            r4 = r4 & 14
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.invoke(r15, r4)
            r15.Y(r7)
            r20 = r1
            r2 = r5
            r5 = r20
            r1 = r0
            r7 = r18
        L1b4:
            z0.S0 r10 = r15.a0()
            if (r10 == 0) goto L1c5
            Sb.I2 r0 = new Sb.I2
            r4 = r25
            r9 = r31
            r0.<init>(r1, r2, r3, r4, r5, r7, r8, r9)
            r10.f85921d = r0
        L1c5:
            return
    }
}
