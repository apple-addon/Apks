package Ub;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class u {
    public static final void a(O0.i r24, long r25, V0.f0 r27, p308oi.a r28, H0.h r29, p506z0.InterfaceC6988n r30, int r31) {
            r1 = r24
            r2 = r25
            r4 = r27
            r9 = r28
            r0 = r29
            r11 = r31
            r5 = 1374578953(0x51ee6909, float:1.2799555E11)
            r6 = r30
            z0.q r12 = r6.i(r5)
            r5 = r11 & 6
            if (r5 != 0) goto L24
            boolean r5 = r12.O(r1)
            if (r5 == 0) goto L21
            r5 = 4
            goto L22
        L21:
            r5 = 2
        L22:
            r5 = r5 | r11
            goto L25
        L24:
            r5 = r11
        L25:
            r6 = r11 & 48
            r13 = 32
            if (r6 != 0) goto L36
            boolean r6 = r12.f(r2)
            if (r6 == 0) goto L33
            r6 = r13
            goto L35
        L33:
            r6 = 16
        L35:
            r5 = r5 | r6
        L36:
            r6 = r11 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L46
            boolean r6 = r12.O(r4)
            if (r6 == 0) goto L43
            r6 = 256(0x100, float:3.59E-43)
            goto L45
        L43:
            r6 = 128(0x80, float:1.8E-43)
        L45:
            r5 = r5 | r6
        L46:
            r6 = r11 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L56
            boolean r6 = r12.C(r9)
            if (r6 == 0) goto L53
            r6 = 2048(0x800, float:2.87E-42)
            goto L55
        L53:
            r6 = 1024(0x400, float:1.435E-42)
        L55:
            r5 = r5 | r6
        L56:
            r6 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r6 != 0) goto L66
            boolean r6 = r12.C(r0)
            if (r6 == 0) goto L63
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L65
        L63:
            r6 = 8192(0x2000, float:1.148E-41)
        L65:
            r5 = r5 | r6
        L66:
            r14 = r5
            r5 = r14 & 9363(0x2493, float:1.312E-41)
            r6 = 9362(0x2492, float:1.3119E-41)
            if (r5 != r6) goto L79
            boolean r5 = r12.j()
            if (r5 != 0) goto L74
            goto L79
        L74:
            r12.I()
            goto L13c
        L79:
            O0.i r15 = Kf.f.f(r1, r4)
            O0.i$a r16 = O0.i.a.f14365a
            if (r9 == 0) goto L8f
            r7 = 0
            r8 = 0
            r6 = 0
            r10 = 15
            r5 = r16
            O0.i r16 = K.U.c(r5, r6, r7, r8, r9, r10)
            r6 = r16
            goto L92
        L8f:
            r5 = r16
            r6 = r5
        L92:
            O0.i r16 = r15.d1(r6)
            r21 = 0
            r22 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r23 = 458751(0x6ffff, float:6.42847E-40)
            O0.i r6 = V0.L.c(r16, r17, r18, r19, r20, r21, r22, r23)
            r7 = -1570925994(0xffffffffa25d9256, float:-3.0028555E-18)
            r12.P(r7)
            r7 = r14 & 112(0x70, float:1.57E-43)
            r8 = 1
            r9 = 0
            if (r7 != r13) goto Lb7
            r7 = r8
            goto Lb8
        Lb7:
            r7 = r9
        Lb8:
            java.lang.Object r10 = r12.A()
            if (r7 != 0) goto Lc2
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r10 != r7) goto Lca
        Lc2:
            Ub.s r10 = new Ub.s
            r10.<init>(r2)
            r12.t(r10)
        Lca:
            oi.l r10 = (p308oi.l) r10
            r12.Y(r9)
            O0.i r6 = S0.l.a(r6, r10)
            O0.e r7 = O0.c.a.f14339a
            m1.a0 r7 = S.C2076l.d(r7, r9)
            long r9 = r12.f86140T
            int r9 = java.lang.Long.hashCode(r9)
            z0.J0 r10 = r12.T()
            O0.i r6 = O0.h.c(r6, r12)
            o1.g$a r13 = p291o1.InterfaceC5563g.f66765I
            r13.getClass()
            o1.E$a r13 = p291o1.InterfaceC5563g.a.f66767b
            r12.G()
            boolean r15 = r12.f86139S
            if (r15 == 0) goto Lf9
            r12.H(r13)
            goto Lfc
        Lf9:
            r12.r()
        Lfc:
            o1.g$a$c r13 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r7, r13, r12)
            o1.g$a$e r7 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r10, r7, r12)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r9)
            o1.g$a$b r9 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r12, r7, r9)
            o1.g$a$a r7 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r12, r7)
            o1.g$a$d r7 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r6, r7, r12)
            r21 = 0
            r22 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r23 = 393215(0x5ffff, float:5.51012E-40)
            r16 = r5
            O0.i r5 = V0.L.c(r16, r17, r18, r19, r20, r21, r22, r23)
            int r6 = r14 >> 9
            r6 = r6 & 112(0x70, float:1.57E-43)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r0.invoke(r5, r12, r6)
            r12.Y(r8)
        L13c:
            z0.S0 r8 = r12.a0()
            if (r8 == 0) goto L14e
            Ub.t r0 = new Ub.t
            r5 = r28
            r6 = r29
            r7 = r11
            r0.<init>(r1, r2, r4, r5, r6, r7)
            r8.f85921d = r0
        L14e:
            return
    }
}
