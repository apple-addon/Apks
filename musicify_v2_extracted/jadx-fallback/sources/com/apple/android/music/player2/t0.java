package com.apple.android.music.player2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class t0 {
    public static final void a(O0.i r31, java.lang.String r32, long r33, long r35, p506z0.InterfaceC6988n r37, int r38) {
            r1 = r31
            r2 = r32
            java.lang.String r0 = "title"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = -1248588822(0xffffffffb5940bea, float:-1.1030327E-6)
            r3 = r37
            z0.q r7 = r3.i(r0)
            boolean r0 = r7.O(r1)
            if (r0 == 0) goto L1a
            r0 = 4
            goto L1b
        L1a:
            r0 = 2
        L1b:
            r0 = r38 | r0
            boolean r3 = r7.O(r2)
            if (r3 == 0) goto L26
            r3 = 32
            goto L28
        L26:
            r3 = 16
        L28:
            r0 = r0 | r3
            r3 = r33
            boolean r5 = r7.f(r3)
            if (r5 == 0) goto L34
            r5 = 256(0x100, float:3.59E-43)
            goto L36
        L34:
            r5 = 128(0x80, float:1.8E-43)
        L36:
            r0 = r0 | r5
            r5 = r35
            boolean r8 = r7.f(r5)
            if (r8 == 0) goto L42
            r8 = 2048(0x800, float:2.87E-42)
            goto L44
        L42:
            r8 = 1024(0x400, float:1.435E-42)
        L44:
            r0 = r0 | r8
            r8 = r0 & 1171(0x493, float:1.641E-42)
            r9 = 1170(0x492, float:1.64E-42)
            if (r8 != r9) goto L57
            boolean r8 = r7.j()
            if (r8 != 0) goto L52
            goto L57
        L52:
            r7.I()
            goto L147
        L57:
            O0.e$b r8 = O0.c.a.f14349k
            S.e$k r9 = S.C2057e.f18731a
            r10 = 48
            S.a1 r8 = S.Y0.a(r9, r8, r7, r10)
            long r9 = r7.f86140T
            int r9 = java.lang.Long.hashCode(r9)
            z0.J0 r10 = r7.T()
            O0.i r11 = O0.h.c(r1, r7)
            o1.g$a r12 = p291o1.InterfaceC5563g.f66765I
            r12.getClass()
            o1.E$a r12 = p291o1.InterfaceC5563g.a.f66767b
            r7.G()
            boolean r13 = r7.f86139S
            if (r13 == 0) goto L81
            r7.H(r12)
            goto L84
        L81:
            r7.r()
        L84:
            o1.g$a$c r12 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r8, r12, r7)
            o1.g$a$e r8 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r10, r8, r7)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r9)
            o1.g$a$b r9 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r7, r8, r9)
            o1.g$a$a r8 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r7, r8)
            o1.g$a$d r8 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r11, r8, r7)
            r8 = 2131034129(0x7f050011, float:1.7678767E38)
            boolean r27 = E1.M.e(r7, r8)
            r8 = 0
            if (r27 == 0) goto Lc5
            r9 = 1667962388(0x636b1614, float:4.3365758E21)
            r7.P(r9)
            z0.E1 r9 = Rb.n.f17010e
            java.lang.Object r9 = r7.y(r9)
            bc.g r9 = (p036bc.g) r9
            g8.a r9 = r9.f35701d
            z1.X r9 = r9.d(r7)
            r7.Y(r8)
        Lc2:
            r22 = r9
            goto Ldd
        Lc5:
            r9 = 1668055636(0x636c8254, float:4.3628227E21)
            r7.P(r9)
            z0.E1 r9 = Rb.n.f17010e
            java.lang.Object r9 = r7.y(r9)
            bc.g r9 = (p036bc.g) r9
            g8.a r9 = r9.f35703f
            z1.X r9 = r9.d(r7)
            r7.Y(r8)
            goto Lc2
        Ldd:
            z0.E1 r8 = Rb.n.f17009d
            java.lang.Object r8 = r7.y(r8)
            bc.a r8 = (p036bc.a) r8
            long r8 = r8.f35667z
            r10 = 1065353216(0x3f800000, float:1.0)
            double r11 = (double) r10
            r13 = 0
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 <= 0) goto Lf1
            goto Lf6
        Lf1:
            java.lang.String r11 = "invalid weight; must be greater than zero"
            T.a.a(r11)
        Lf6:
            S.x0 r3 = new S.x0
            r4 = 1
            r3.<init>(r10, r4)
            int r0 = r0 >> 3
            r24 = r0 & 14
            r20 = 0
            r21 = 0
            r23 = r7
            r6 = 0
            r29 = r8
            r9 = r4
            r4 = r29
            r8 = 0
            r10 = r9
            r9 = 0
            r11 = r10
            r10 = 0
            r13 = r11
            r11 = 0
            r14 = r13
            r13 = 0
            r15 = r14
            r14 = 0
            r17 = r15
            r15 = 0
            r18 = r17
            r17 = 0
            r19 = r18
            r18 = 0
            r25 = r19
            r19 = 0
            r26 = r25
            r25 = 0
            r28 = r26
            r26 = 131064(0x1fff8, float:1.8366E-40)
            r1 = r28
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r8 = r0 & 1008(0x3f0, float:1.413E-42)
            r3 = r33
            r5 = r35
            r7 = r23
            r2 = r27
            com.apple.android.music.player2.n0.a(r2, r3, r5, r7, r8)
            r7.Y(r1)
        L147:
            z0.S0 r8 = r7.a0()
            if (r8 == 0) goto L15e
            com.apple.android.music.player2.s0 r0 = new com.apple.android.music.player2.s0
            r1 = r31
            r2 = r32
            r3 = r33
            r5 = r35
            r7 = r38
            r0.<init>(r1, r2, r3, r5, r7)
            r8.f85921d = r0
        L15e:
            return
    }
}
