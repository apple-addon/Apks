package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Z0 {
    public static final void a(O0.i r2, p506z0.InterfaceC6988n r3, int r4) {
            r0 = 542588216(0x20573d38, float:1.8231464E-19)
            z0.q r3 = r3.i(r0)
            r0 = r4 & 6
            if (r0 != 0) goto L17
            r0 = 0
            boolean r0 = r3.C(r0)
            if (r0 == 0) goto L14
            r0 = 4
            goto L15
        L14:
            r0 = 2
        L15:
            r0 = r0 | r4
            goto L18
        L17:
            r0 = r4
        L18:
            r1 = r4 & 48
            if (r1 != 0) goto L28
            boolean r1 = r3.O(r2)
            if (r1 == 0) goto L25
            r1 = 32
            goto L27
        L25:
            r1 = 16
        L27:
            r0 = r0 | r1
        L28:
            r0 = r0 & 19
            r1 = 18
            if (r0 != r1) goto L38
            boolean r0 = r3.j()
            if (r0 != 0) goto L35
            goto L38
        L35:
            r3.I()
        L38:
            z0.S0 r3 = r3.a0()
            if (r3 == 0) goto L45
            Sb.Y0 r0 = new Sb.Y0
            r0.<init>(r2, r4)
            r3.f85921d = r0
        L45:
            return
    }

    public static final void b(int r32, int r33, O0.i r34, java.lang.String r35, java.lang.String r36, p506z0.InterfaceC6988n r37) {
            r0 = r35
            java.lang.String r1 = "message"
            kotlin.jvm.internal.l.g(r0, r1)
            r1 = -1589194373(0xffffffffa146d17b, float:-6.7362255E-19)
            r2 = r37
            z0.q r1 = r2.i(r1)
            boolean r2 = r1.O(r0)
            if (r2 == 0) goto L18
            r2 = 4
            goto L19
        L18:
            r2 = 2
        L19:
            r2 = r32 | r2
            r3 = r33 & 2
            if (r3 == 0) goto L24
            r2 = r2 | 48
        L21:
            r4 = r34
            goto L36
        L24:
            r4 = r32 & 48
            if (r4 != 0) goto L21
            r4 = r34
            boolean r5 = r1.O(r4)
            if (r5 == 0) goto L33
            r5 = 32
            goto L35
        L33:
            r5 = 16
        L35:
            r2 = r2 | r5
        L36:
            r5 = r33 & 4
            if (r5 == 0) goto L3f
            r2 = r2 | 384(0x180, float:5.38E-43)
            r6 = r36
            goto L4d
        L3f:
            r6 = r36
            boolean r7 = r1.O(r6)
            if (r7 == 0) goto L4a
            r7 = 256(0x100, float:3.59E-43)
            goto L4c
        L4a:
            r7 = 128(0x80, float:1.8E-43)
        L4c:
            r2 = r2 | r7
        L4d:
            r2 = r2 | 3072(0xc00, float:4.305E-42)
            r7 = r2 & 1171(0x493, float:1.641E-42)
            r8 = 1170(0x492, float:1.64E-42)
            if (r7 != r8) goto L64
            boolean r7 = r1.j()
            if (r7 != 0) goto L5c
            goto L64
        L5c:
            r1.I()
            r2 = r1
            r3 = r4
            r5 = r6
            goto L1e6
        L64:
            O0.i$a r8 = O0.i.a.f14365a
            if (r3 == 0) goto L6a
            r3 = r8
            goto L6b
        L6a:
            r3 = r4
        L6b:
            if (r5 == 0) goto L6f
            r4 = 0
            goto L70
        L6f:
            r4 = r6
        L70:
            O0.e r5 = O0.c.a.f14343e
            r6 = 0
            m1.a0 r5 = S.C2076l.d(r5, r6)
            long r9 = r1.f86140T
            int r7 = java.lang.Long.hashCode(r9)
            z0.J0 r9 = r1.T()
            O0.i r10 = O0.h.c(r8, r1)
            o1.g$a r11 = p291o1.InterfaceC5563g.f66765I
            r11.getClass()
            o1.E$a r11 = p291o1.InterfaceC5563g.a.f66767b
            r1.G()
            boolean r12 = r1.f86139S
            if (r12 == 0) goto L97
            r1.H(r11)
            goto L9a
        L97:
            r1.r()
        L9a:
            o1.g$a$c r12 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r12, r1)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r9, r5, r1)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            o1.g$a$b r9 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r1, r7, r9)
            o1.g$a$a r7 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r1, r7)
            o1.g$a$d r13 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r10, r13, r1)
            float r10 = Sb.C2154a1.f20023b
            r14 = 0
            r15 = 1
            O0.i r10 = S.C2062f1.t(r3, r14, r10, r15)
            float r14 = Sb.C2154a1.f20024c
            O0.i r10 = S.O0.f(r10, r14)
            S.e$c r14 = S.C2057e.f18735e
            O0.e$a r6 = O0.c.a.f14351n
            r15 = 54
            S.z r6 = S.C2099x.a(r14, r6, r1, r15)
            r14 = r2
            r16 = r3
            long r2 = r1.f86140T
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r1.T()
            O0.i r10 = O0.h.c(r10, r1)
            r1.G()
            boolean r15 = r1.f86139S
            if (r15 == 0) goto Leb
            r1.H(r11)
            goto Lee
        Leb:
            r1.r()
        Lee:
            p506z0.H1.c(r6, r12, r1)
            p506z0.H1.c(r3, r5, r1)
            J3.C1366x.f(r2, r1, r9, r1, r7)
            p506z0.H1.c(r10, r13, r1)
            r2 = -725829861(0xffffffffd4bcb71b, float:-6.484207E12)
            r1.P(r2)
            r2 = 3
            if (r4 == 0) goto L17a
            r3 = 2131166631(0x7f0705a7, float:1.7947513E38)
            float r12 = E1.M.f(r1, r3)
            r10 = 0
            r11 = 0
            r9 = 0
            r13 = 7
            O0.i r3 = S.O0.j(r8, r9, r10, r11, r12, r13)
            r27 = r8
            z0.E1 r5 = Rb.n.f17010e
            java.lang.Object r5 = r1.y(r5)
            bc.g r5 = (p036bc.g) r5
            g8.a r5 = r5.f35703f
            z1.X r22 = r5.d(r1)
            z0.E1 r5 = Rb.n.f17009d
            java.lang.Object r5 = r1.y(r5)
            bc.a r5 = (p036bc.a) r5
            long r5 = r5.f35667z
            r7 = r14
            K1.h r14 = new K1.h
            r14.<init>(r2)
            int r8 = r7 >> 6
            r24 = r8 & 14
            r20 = 0
            r21 = 0
            r8 = r5
            r5 = r7
            r6 = 0
            r10 = r2
            r2 = r4
            r30 = r8
            r9 = r5
            r4 = r30
            r8 = 0
            r11 = r9
            r9 = 0
            r12 = r10
            r10 = 0
            r13 = r11
            r15 = r12
            r11 = 0
            r17 = r13
            r13 = 0
            r19 = r15
            r18 = r16
            r15 = 0
            r23 = r17
            r17 = 0
            r25 = r18
            r18 = 0
            r26 = r19
            r19 = 0
            r28 = r25
            r25 = 0
            r29 = r26
            r26 = 130040(0x1fbf8, float:1.82225E-40)
            r0 = r23
            r23 = r1
            r1 = r0
            r0 = 0
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r25 = r2
            r2 = r23
            goto L183
        L17a:
            r2 = r1
            r25 = r4
            r27 = r8
            r1 = r14
            r28 = r16
            r0 = 0
        L183:
            r2.Y(r0)
            z0.E1 r0 = Rb.n.f17010e
            java.lang.Object r0 = r2.y(r0)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.f35716t
            z1.X r20 = r0.d(r2)
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r0 = r2.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r3 = r0.f35614A
            K1.h r12 = new K1.h
            r10 = 3
            r12.<init>(r10)
            r22 = r1 & 14
            r18 = 0
            r19 = 0
            r1 = 0
            r21 = r2
            r2 = r3
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r23 = 0
            r24 = 130042(0x1fbfa, float:1.82228E-40)
            r0 = r35
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r2 = r21
            float r10 = Sb.C2154a1.f20022a
            r11 = 0
            r12 = 0
            r9 = 0
            r13 = 13
            r8 = r27
            O0.i r0 = S.O0.j(r8, r9, r10, r11, r12, r13)
            r1 = 54
            a(r0, r2, r1)
            r0 = 1
            r2.Y(r0)
            r2.Y(r0)
            r5 = r25
            r3 = r28
        L1e6:
            z0.S0 r6 = r2.a0()
            if (r6 == 0) goto L1f9
            Sb.X0 r0 = new Sb.X0
            r1 = r32
            r2 = r33
            r4 = r35
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L1f9:
            return
    }
}
