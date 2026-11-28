package p417u7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d {
    public static final void a(O0.i r8, A7.a r9, H0.h r10, H0.h r11, H0.h r12, H0.h r13, p506z0.InterfaceC6988n r14, int r15) {
            r0 = 311820096(0x1295ff40, float:9.466146E-28)
            z0.q r14 = r14.i(r0)
            boolean r0 = r14.O(r8)
            if (r0 == 0) goto Lf
            r0 = 4
            goto L10
        Lf:
            r0 = 2
        L10:
            r0 = r0 | r15
            boolean r1 = r14.O(r9)
            if (r1 == 0) goto L1a
            r1 = 32
            goto L1c
        L1a:
            r1 = 16
        L1c:
            r0 = r0 | r1
            boolean r1 = r14.C(r10)
            if (r1 == 0) goto L26
            r1 = 256(0x100, float:3.59E-43)
            goto L28
        L26:
            r1 = 128(0x80, float:1.8E-43)
        L28:
            r0 = r0 | r1
            boolean r1 = r14.C(r11)
            if (r1 == 0) goto L32
            r1 = 2048(0x800, float:2.87E-42)
            goto L34
        L32:
            r1 = 1024(0x400, float:1.435E-42)
        L34:
            r0 = r0 | r1
            boolean r1 = r14.C(r12)
            if (r1 == 0) goto L3e
            r1 = 16384(0x4000, float:2.2959E-41)
            goto L40
        L3e:
            r1 = 8192(0x2000, float:1.148E-41)
        L40:
            r0 = r0 | r1
            boolean r1 = r14.C(r13)
            if (r1 == 0) goto L4a
            r1 = 131072(0x20000, float:1.83671E-40)
            goto L4c
        L4a:
            r1 = 65536(0x10000, float:9.1835E-41)
        L4c:
            r0 = r0 | r1
            r1 = 74899(0x12493, float:1.04956E-40)
            r1 = r1 & r0
            r2 = 74898(0x12492, float:1.04954E-40)
            if (r1 != r2) goto L62
            boolean r1 = r14.j()
            if (r1 != 0) goto L5d
            goto L62
        L5d:
            r14.I()
            goto L109
        L62:
            S.e$l r1 = S.C2057e.f18733c
            O0.e$a r2 = O0.c.a.f14350m
            r3 = 0
            S.z r1 = S.C2099x.a(r1, r2, r14, r3)
            long r4 = r14.f86140T
            int r2 = java.lang.Long.hashCode(r4)
            z0.J0 r4 = r14.T()
            O0.i r5 = O0.h.c(r8, r14)
            o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
            r6.getClass()
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            r14.G()
            boolean r7 = r14.f86139S
            if (r7 == 0) goto L8b
            r14.H(r6)
            goto L8e
        L8b:
            r14.r()
        L8e:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r6, r14)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r1, r14)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r14, r1, r2)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r14, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r5, r1, r14)
            r1 = 1567185061(0x5d6958a5, float:1.05089816E18)
            r14.P(r1)
            O0.i$a r1 = O0.i.a.f14365a
            if (r10 == 0) goto Lc9
            int r2 = r0 >> 6
            r2 = r2 & 14
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r10.invoke(r14, r2)
            float r2 = p417u7.e.f76493a
            O0.i r2 = S.C2062f1.f(r1, r2)
            E1.M.c(r2, r14)
        Lc9:
            r14.Y(r3)
            r2 = 1567192667(0x5d69765b, float:1.05142084E18)
            r14.P(r2)
            if (r9 == 0) goto Le3
            int r2 = r0 >> 3
            r2 = r2 & 14
            int r4 = r0 >> 9
            r5 = r4 & 112(0x70, float:1.57E-43)
            r2 = r2 | r5
            r4 = r4 & 896(0x380, float:1.256E-42)
            r2 = r2 | r4
            b(r9, r12, r13, r14, r2)
        Le3:
            r14.Y(r3)
            r2 = 1567199007(0x5d698f1f, float:1.0518565E18)
            r14.P(r2)
            if (r11 == 0) goto L102
            float r2 = p417u7.e.f76493a
            O0.i r1 = S.C2062f1.f(r1, r2)
            E1.M.c(r1, r14)
            int r0 = r0 >> 9
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r11.invoke(r14, r0)
        L102:
            r14.Y(r3)
            r0 = 1
            r14.Y(r0)
        L109:
            z0.S0 r14 = r14.a0()
            if (r14 == 0) goto L11d
            u7.a r0 = new u7.a
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r7 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r14.f85921d = r0
        L11d:
            return
    }

    public static final void b(A7.a r10, H0.h r11, H0.h r12, p506z0.InterfaceC6988n r13, int r14) {
            java.lang.String r0 = "footerData"
            kotlin.jvm.internal.l.g(r10, r0)
            r0 = -1767810014(0xffffffff96a15c22, float:-2.6069097E-25)
            z0.q r7 = r13.i(r0)
            r13 = r14 & 6
            if (r13 != 0) goto L24
            r13 = r14 & 8
            if (r13 != 0) goto L19
            boolean r13 = r7.O(r10)
            goto L1d
        L19:
            boolean r13 = r7.C(r10)
        L1d:
            if (r13 == 0) goto L21
            r13 = 4
            goto L22
        L21:
            r13 = 2
        L22:
            r13 = r13 | r14
            goto L25
        L24:
            r13 = r14
        L25:
            r0 = r14 & 48
            if (r0 != 0) goto L35
            boolean r0 = r7.C(r11)
            if (r0 == 0) goto L32
            r0 = 32
            goto L34
        L32:
            r0 = 16
        L34:
            r13 = r13 | r0
        L35:
            r0 = r14 & 384(0x180, float:5.38E-43)
            if (r0 != 0) goto L45
            boolean r0 = r7.C(r12)
            if (r0 == 0) goto L42
            r0 = 256(0x100, float:3.59E-43)
            goto L44
        L42:
            r0 = 128(0x80, float:1.8E-43)
        L44:
            r13 = r13 | r0
        L45:
            r0 = r13 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r0 != r1) goto L56
            boolean r0 = r7.j()
            if (r0 != 0) goto L52
            goto L56
        L52:
            r7.I()
            goto Lb3
        L56:
            Rb.d r0 = Rb.C1874c.b(r7)
            m7.d$a r0 = r0.f16994d
            int r0 = r0.f65136b
            long r4 = F3.m.c(r0)
            z0.E1 r0 = Rb.n.f17010e
            java.lang.Object r0 = r7.y(r0)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.f35716t
            z1.X r6 = r0.d(r7)
            r0 = 1276249736(0x4c120688, float:3.827971E7)
            r7.P(r0)
            if (r11 == 0) goto L83
            int r0 = r13 >> 3
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r11.invoke(r7, r0)
        L83:
            r0 = 0
            r7.Y(r0)
            r1 = 1276251864(0x4c120ed8, float:3.8288224E7)
            r7.P(r1)
            long r1 = r10.a()
            r8 = 0
            int r1 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r1 <= 0) goto La3
            int r1 = r10.b()
            long r2 = r10.a()
            r8 = 0
            c(r1, r2, r4, r6, r7, r8)
        La3:
            r7.Y(r0)
            if (r12 == 0) goto Lb3
            int r13 = r13 >> 6
            r13 = r13 & 14
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            r12.invoke(r7, r13)
        Lb3:
            z0.S0 r13 = r7.a0()
            if (r13 == 0) goto Lc0
            u7.b r0 = new u7.b
            r0.<init>(r10, r11, r12, r14)
            r13.f85921d = r0
        Lc0:
            return
    }

    public static final void c(int r29, long r30, long r32, p507z1.X r34, p506z0.InterfaceC6988n r35, int r36) {
            r1 = r29
            r2 = r30
            r0 = -183468036(0xfffffffff5107ffc, float:-1.8317543E32)
            r4 = r35
            z0.q r0 = r4.i(r0)
            boolean r4 = r0.e(r1)
            if (r4 == 0) goto L15
            r4 = 4
            goto L16
        L15:
            r4 = 2
        L16:
            r4 = r36 | r4
            boolean r5 = r0.f(r2)
            r6 = 32
            if (r5 == 0) goto L22
            r5 = r6
            goto L24
        L22:
            r5 = 16
        L24:
            r4 = r4 | r5
            r7 = r32
            boolean r5 = r0.f(r7)
            if (r5 == 0) goto L30
            r5 = 256(0x100, float:3.59E-43)
            goto L32
        L30:
            r5 = 128(0x80, float:1.8E-43)
        L32:
            r4 = r4 | r5
            r5 = r34
            boolean r9 = r0.O(r5)
            if (r9 == 0) goto L3e
            r9 = 2048(0x800, float:2.87E-42)
            goto L40
        L3e:
            r9 = 1024(0x400, float:1.435E-42)
        L40:
            r4 = r4 | r9
            r9 = r4 & 1171(0x493, float:1.641E-42)
            r10 = 1170(0x492, float:1.64E-42)
            if (r9 != r10) goto L55
            boolean r9 = r0.j()
            if (r9 != 0) goto L4e
            goto L55
        L4e:
            r0.I()
            r25 = r0
            goto L178
        L55:
            r9 = -1391831871(0xffffffffad0a54c1, float:-7.863211E-12)
            r0.P(r9)
            r9 = r4 & 112(0x70, float:1.57E-43)
            r10 = 0
            if (r9 != r6) goto L62
            r12 = 1
            goto L63
        L62:
            r12 = r10
        L63:
            java.lang.Object r13 = r0.A()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r12 != 0) goto L6d
            if (r13 != r14) goto L7b
        L6d:
            java.util.concurrent.TimeUnit r12 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r12 = r12.toHours(r2)
            int r12 = (int) r12
            java.lang.Integer r13 = java.lang.Integer.valueOf(r12)
            r0.t(r13)
        L7b:
            java.lang.Number r13 = (java.lang.Number) r13
            int r12 = r13.intValue()
            r0.Y(r10)
            r13 = -1391827768(0xffffffffad0a64c8, float:-7.86677E-12)
            r0.P(r13)
            if (r9 != r6) goto L8e
            r6 = 1
            goto L8f
        L8e:
            r6 = r10
        L8f:
            java.lang.Object r9 = r0.A()
            if (r6 != 0) goto L9a
            if (r9 != r14) goto L98
            goto L9a
        L98:
            r15 = r12
            goto Lbb
        L9a:
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r13 = r6.toMinutes(r2)
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.HOURS
            r15 = r12
            long r11 = r6.toHours(r2)
            long r11 = r9.toMinutes(r11)
            long r13 = r13 - r11
            int r6 = (int) r13
            if (r6 != 0) goto Lb3
            if (r15 != 0) goto Lb3
            r11 = 1
            goto Lb4
        Lb3:
            r11 = r6
        Lb4:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r11)
            r0.t(r9)
        Lbb:
            java.lang.Number r9 = (java.lang.Number) r9
            int r6 = r9.intValue()
            r0.Y(r10)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            r11 = 2131886128(0x7f120030, float:1.9406826E38)
            java.lang.String r9 = O1.q.q(r11, r1, r9, r0)
            r11 = 2131886099(0x7f120013, float:1.9406767E38)
            r12 = 2131886098(0x7f120012, float:1.9406765E38)
            if (r15 <= 0) goto L10a
            if (r6 <= 0) goto L10a
            r13 = -196470704(0xfffffffff44a1850, float:-6.4046453E31)
            r0.P(r13)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r15)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            java.lang.String r12 = O1.q.q(r12, r15, r13, r0)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            java.lang.String r6 = O1.q.q(r11, r6, r13, r0)
            r11 = 2132017999(0x7f14034f, float:1.9674292E38)
            java.lang.Object[] r6 = new java.lang.Object[]{r9, r12, r6}
            java.lang.String r6 = O1.q.r(r11, r6, r0)
            r0.Y(r10)
            goto L14a
        L10a:
            r13 = 2132017998(0x7f14034e, float:1.967429E38)
            if (r15 <= 0) goto L12d
            r6 = -196122357(0xfffffffff44f690b, float:-6.5730955E31)
            r0.P(r6)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r15)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.String r6 = O1.q.q(r12, r15, r6, r0)
            java.lang.Object[] r6 = new java.lang.Object[]{r9, r6}
            java.lang.String r6 = O1.q.r(r13, r6, r0)
            r0.Y(r10)
            goto L14a
        L12d:
            r12 = -195899901(0xfffffffff452ce03, float:-6.6806687E31)
            r0.P(r12)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            java.lang.String r6 = O1.q.q(r11, r6, r12, r0)
            java.lang.Object[] r6 = new java.lang.Object[]{r9, r6}
            java.lang.String r6 = O1.q.r(r13, r6, r0)
            r0.Y(r10)
        L14a:
            r9 = r4 & 896(0x380, float:1.256E-42)
            int r4 = r4 << 12
            r10 = 29360128(0x1c00000, float:7.052966E-38)
            r27 = r4 & r10
            r22 = 0
            r23 = 0
            r5 = 0
            r26 = r9
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r28 = 131066(0x1fffa, float:1.83663E-40)
            r24 = r34
            r25 = r0
            r4 = r6
            r6 = r32
            p446w0.S5.b(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
        L178:
            z0.S0 r8 = r25.a0()
            if (r8 == 0) goto L18b
            u7.c r0 = new u7.c
            r4 = r32
            r6 = r34
            r7 = r36
            r0.<init>(r1, r2, r4, r6, r7)
            r8.f85921d = r0
        L18b:
            return
    }
}
