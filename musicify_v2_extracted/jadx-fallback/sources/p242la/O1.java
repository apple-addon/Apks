package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O1 {
    public static final void a(O0.i r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, V0.C2558y r34, float r35, p199j7.a r36, int r37, boolean r38, boolean r39, int r40, p506z0.InterfaceC6988n r41, int r42, int r43) {
            r1 = r30
            r2 = r31
            r0 = r32
            r3 = r43
            r4 = -1412757269(0xffffffffabcb08eb, float:-1.4426493E-12)
            r5 = r41
            z0.q r4 = r5.i(r4)
            boolean r5 = r4.O(r1)
            r6 = 2
            r7 = 4
            if (r5 == 0) goto L1b
            r5 = r7
            goto L1c
        L1b:
            r5 = r6
        L1c:
            r5 = r42 | r5
            boolean r8 = r4.O(r2)
            r9 = 16
            r10 = 32
            if (r8 == 0) goto L2a
            r8 = r10
            goto L2b
        L2a:
            r8 = r9
        L2b:
            r5 = r5 | r8
            boolean r8 = r4.O(r0)
            if (r8 == 0) goto L35
            r8 = 256(0x100, float:3.59E-43)
            goto L37
        L35:
            r8 = 128(0x80, float:1.8E-43)
        L37:
            r5 = r5 | r8
            r8 = r33
            boolean r11 = r4.O(r8)
            if (r11 == 0) goto L43
            r11 = 2048(0x800, float:2.87E-42)
            goto L45
        L43:
            r11 = 1024(0x400, float:1.435E-42)
        L45:
            r5 = r5 | r11
            r5 = r5 | 24576(0x6000, float:3.4438E-41)
            r12 = r34
            boolean r11 = r4.O(r12)
            if (r11 == 0) goto L53
            r11 = 131072(0x20000, float:1.83671E-40)
            goto L55
        L53:
            r11 = 65536(0x10000, float:9.1835E-41)
        L55:
            r5 = r5 | r11
            r11 = r3 & 64
            if (r11 == 0) goto L60
            r13 = 1572864(0x180000, float:2.204052E-39)
            r5 = r5 | r13
            r13 = r35
            goto L6e
        L60:
            r13 = r35
            boolean r14 = r4.d(r13)
            if (r14 == 0) goto L6b
            r14 = 1048576(0x100000, float:1.469368E-39)
            goto L6d
        L6b:
            r14 = 524288(0x80000, float:7.34684E-40)
        L6d:
            r5 = r5 | r14
        L6e:
            r14 = r3 & 256(0x100, float:3.59E-43)
            if (r14 == 0) goto L7c
            r15 = 100663296(0x6000000, float:2.4074124E-35)
            r5 = r5 | r15
            r15 = r37
        L77:
            r41 = r5
            r5 = r38
            goto L8c
        L7c:
            r15 = r37
            boolean r16 = r4.e(r15)
            if (r16 == 0) goto L87
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto L89
        L87:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        L89:
            r5 = r5 | r16
            goto L77
        L8c:
            boolean r16 = r4.c(r5)
            if (r16 == 0) goto L95
            r16 = 536870912(0x20000000, float:1.0842022E-19)
            goto L97
        L95:
            r16 = 268435456(0x10000000, float:2.524355E-29)
        L97:
            r21 = r41 | r16
            r5 = r39
            boolean r16 = r4.c(r5)
            if (r16 == 0) goto La2
            r6 = r7
        La2:
            r15 = r40
            boolean r7 = r4.e(r15)
            if (r7 == 0) goto Lab
            r9 = r10
        Lab:
            r22 = r6 | r9
            r6 = 306783379(0x12492493, float:6.34695E-28)
            r6 = r21 & r6
            r7 = 306783378(0x12492492, float:6.3469493E-28)
            if (r6 != r7) goto Lcd
            r6 = r22 & 19
            r7 = 18
            if (r6 != r7) goto Lcd
            boolean r6 = r4.j()
            if (r6 != 0) goto Lc4
            goto Lcd
        Lc4:
            r4.I()
            r8 = r37
            r5 = r4
            r6 = r13
            goto L21a
        Lcd:
            if (r11 == 0) goto Ld3
            r6 = 1071877689(0x3fe38e39, float:1.7777778)
            goto Ld4
        Ld3:
            r6 = r13
        Ld4:
            if (r14 == 0) goto Ld9
            r23 = 1
            goto Ldb
        Ld9:
            r23 = r37
        Ldb:
            S.e$l r9 = S.C2057e.f18733c
            O0.e$a r10 = O0.c.a.f14350m
            r11 = 0
            S.z r9 = S.C2099x.a(r9, r10, r4, r11)
            long r13 = r4.f86140T
            int r10 = java.lang.Long.hashCode(r13)
            z0.J0 r13 = r4.T()
            O0.i r14 = O0.h.c(r1, r4)
            o1.g$a r16 = p291o1.InterfaceC5563g.f66765I
            r16.getClass()
            o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
            r4.G()
            boolean r11 = r4.f86139S
            if (r11 == 0) goto L104
            r4.H(r7)
            goto L107
        L104:
            r4.r()
        L107:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r9, r7, r4)
            o1.g$a$e r7 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r13, r7, r4)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)
            o1.g$a$b r9 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r4, r7, r9)
            o1.g$a$a r7 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r4, r7)
            o1.g$a$d r7 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r14, r7, r4)
            java.lang.String r11 = r36.a()
            z0.E1 r7 = Rb.n.f17011f
            java.lang.Object r7 = r4.y(r7)
            bc.f r7 = (p036bc.f) r7
            a0.g r9 = r7.f35682g
            int r7 = r21 >> 6
            r10 = r7 & 1008(0x3f0, float:1.413E-42)
            int r13 = r21 >> 9
            r13 = r13 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r13
            int r13 = r21 << 6
            r14 = 29360128(0x1c00000, float:7.052966E-38)
            r13 = r13 & r14
            r18 = r10 | r13
            int r10 = r22 >> 3
            r19 = r10 & 14
            r14 = 0
            r16 = 0
            r5 = 0
            r10 = r7
            r7 = 0
            r13 = r10
            r10 = 0
            r17 = r13
            r13 = 0
            r20 = 2849(0xb21, float:3.992E-42)
            r0 = r8
            r8 = r6
            r6 = r0
            r24 = r17
            r0 = 0
            r17 = r4
            r4 = 1
            Sb.G1.a(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r27 = r8
            r5 = r17
            r6 = 902303225(0x35c80df9, float:1.4905228E-6)
            r5.P(r6)
            if (r2 == 0) goto L1c4
            O0.i$a r7 = O0.i.a.f14365a
            r6 = 2131166672(0x7f0705d0, float:1.7947596E38)
            float r9 = E1.M.f(r5, r6)
            r10 = 0
            r11 = 0
            r8 = 0
            r12 = 13
            O0.i r6 = S.O0.j(r7, r8, r9, r10, r11, r12)
            long r7 = Rb.C1872a.f(r5)
            z0.E1 r9 = Rb.n.f17010e
            java.lang.Object r9 = r5.y(r9)
            bc.g r9 = (p036bc.g) r9
            g8.a r9 = r9.f35694G
            z1.X r9 = r9.d(r5)
            long r11 = Rb.C1872a.d(r5)
            r13 = r4
            r4 = r9
            long r9 = Rb.C1872a.e(r5)
            r14 = r21 & 112(0x70, float:1.57E-43)
            int r15 = r21 >> 15
            r15 = r15 & 7168(0x1c00, float:1.0045E-41)
            r14 = r14 | r15
            int r15 = r22 << 24
            r16 = 234881024(0xe000000, float:1.5777218E-30)
            r15 = r15 & r16
            r14 = r14 | r15
            r15 = 1879048192(0x70000000, float:1.5845633E29)
            r15 = r21 & r15
            r17 = r14 | r15
            r2 = r6
            r6 = 0
            r15 = 0
            r18 = 1040(0x410, float:1.457E-42)
            r3 = r31
            r14 = r38
            r13 = r39
            r16 = r5
            r5 = r23
            Xb.f.a(r2, r3, r4, r5, r6, r7, r9, r11, r13, r14, r15, r16, r17, r18)
            r29 = r5
            r5 = r16
            goto L1c6
        L1c4:
            r29 = r23
        L1c6:
            r5.Y(r0)
            r2 = 902321861(0x35c856c5, float:1.4926414E-6)
            r5.P(r2)
            if (r32 == 0) goto L20f
            r2 = 0
            r4 = 1
            long r2 = Rb.C1872a.g(r2, r5, r4)
            z0.E1 r6 = Rb.n.f17010e
            java.lang.Object r6 = r5.y(r6)
            bc.g r6 = (p036bc.g) r6
            g8.a r6 = r6.w
            z1.X r22 = r6.d(r5)
            r24 = r24 & 14
            r20 = 0
            r21 = 0
            r28 = r4
            r23 = r5
            r4 = r2
            r3 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 2
            r18 = 0
            r19 = 1
            r25 = 24960(0x6180, float:3.4976E-41)
            r26 = 110586(0x1affa, float:1.54964E-40)
            r2 = r32
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r5 = r23
        L20f:
            r5.Y(r0)
            r4 = 1
            r5.Y(r4)
            r6 = r27
            r8 = r29
        L21a:
            z0.S0 r14 = r5.a0()
            if (r14 == 0) goto L23b
            la.N1 r0 = new la.N1
            r2 = r31
            r3 = r32
            r4 = r33
            r5 = r34
            r7 = r36
            r9 = r38
            r10 = r39
            r11 = r40
            r12 = r42
            r13 = r43
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r14.f85921d = r0
        L23b:
            return
    }
}
