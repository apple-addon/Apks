package Vb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q0 {
    public static final void a(O0.i r8, p506z0.InterfaceC6988n r9, int r10) {
            r0 = 557836013(0x213fe6ed, float:6.5018945E-19)
            z0.q r9 = r9.i(r0)
            boolean r0 = r9.O(r8)
            r1 = 2
            if (r0 == 0) goto L10
            r0 = 4
            goto L11
        L10:
            r0 = r1
        L11:
            r0 = r0 | r10
            r0 = r0 & 3
            if (r0 != r1) goto L21
            boolean r0 = r9.j()
            if (r0 != 0) goto L1d
            goto L21
        L1d:
            r9.I()
            goto L77
        L21:
            r0 = 0
            java.lang.Float r2 = java.lang.Float.valueOf(r0)
            long r3 = V0.C2558y.f23310h
            V0.y r5 = new V0.y
            r5.<init>(r3)
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r2, r5)
            r2 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r4 = java.lang.Float.valueOf(r2)
            z0.E1 r5 = Rb.n.f17009d
            java.lang.Object r5 = r9.y(r5)
            bc.a r5 = (p036bc.a) r5
            long r5 = r5.f35640a
            r7 = 1053609165(0x3ecccccd, float:0.4)
            long r5 = V0.C2558y.b(r5, r7)
            V0.y r7 = new V0.y
            r7.<init>(r5)
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r4, r7)
            kotlin.Pair[] r3 = new kotlin.Pair[]{r3, r5}
            float r4 = Vb.r0.f24048d
            O0.i r4 = S.C2062f1.f(r8, r4)
            O0.i r2 = S.C2062f1.e(r4, r2)
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r3, r1)
            kotlin.Pair[] r1 = (kotlin.Pair[]) r1
            r3 = 14
            V0.S r0 = V0.AbstractC2555v.a.h(r1, r0, r0, r3)
            r1 = 6
            r3 = 0
            O0.i r0 = K.C1565w.a(r2, r0, r3, r1)
            r1 = 0
            S.C2076l.a(r0, r9, r1)
        L77:
            z0.S0 r9 = r9.a0()
            if (r9 == 0) goto L85
            F7.w r0 = new F7.w
            r1 = 2
            r0.<init>(r10, r1, r8)
            r9.f85921d = r0
        L85:
            return
    }

    public static final void b(O0.i r41, java.lang.String r42, java.lang.String r43, java.lang.String r44, java.lang.String r45, java.lang.String r46, V0.C2558y r47, java.lang.String r48, V0.C2558y r49, p199j7.a r50, int r51, p506z0.InterfaceC6988n r52, int r53) {
            r0 = r42
            r1 = r43
            r2 = r44
            r3 = -898439019(0xffffffffca72e895, float:-3979813.2)
            r4 = r52
            z0.q r14 = r4.i(r3)
            r3 = r41
            boolean r4 = r14.O(r3)
            if (r4 == 0) goto L19
            r4 = 4
            goto L1a
        L19:
            r4 = 2
        L1a:
            r4 = r53 | r4
            boolean r5 = r14.O(r0)
            r6 = 16
            r7 = 32
            if (r5 == 0) goto L28
            r5 = r7
            goto L29
        L28:
            r5 = r6
        L29:
            r4 = r4 | r5
            boolean r5 = r14.O(r1)
            if (r5 == 0) goto L33
            r5 = 256(0x100, float:3.59E-43)
            goto L35
        L33:
            r5 = 128(0x80, float:1.8E-43)
        L35:
            r4 = r4 | r5
            boolean r5 = r14.O(r2)
            if (r5 == 0) goto L3f
            r5 = 2048(0x800, float:2.87E-42)
            goto L41
        L3f:
            r5 = 1024(0x400, float:1.435E-42)
        L41:
            r4 = r4 | r5
            r10 = r45
            boolean r5 = r14.O(r10)
            if (r5 == 0) goto L4d
            r5 = 16384(0x4000, float:2.2959E-41)
            goto L4f
        L4d:
            r5 = 8192(0x2000, float:1.148E-41)
        L4f:
            r4 = r4 | r5
            r11 = r46
            boolean r5 = r14.O(r11)
            if (r5 == 0) goto L5b
            r5 = 131072(0x20000, float:1.83671E-40)
            goto L5d
        L5b:
            r5 = 65536(0x10000, float:9.1835E-41)
        L5d:
            r4 = r4 | r5
            r5 = 1572864(0x180000, float:2.204052E-39)
            r4 = r4 | r5
            r12 = r47
            boolean r5 = r14.O(r12)
            if (r5 == 0) goto L6c
            r5 = 8388608(0x800000, float:1.1754944E-38)
            goto L6e
        L6c:
            r5 = 4194304(0x400000, float:5.877472E-39)
        L6e:
            r4 = r4 | r5
            r13 = r48
            boolean r5 = r14.O(r13)
            if (r5 == 0) goto L7a
            r5 = 67108864(0x4000000, float:1.5046328E-36)
            goto L7c
        L7a:
            r5 = 33554432(0x2000000, float:9.403955E-38)
        L7c:
            r4 = r4 | r5
            r15 = r49
            boolean r5 = r14.O(r15)
            if (r5 == 0) goto L88
            r5 = 536870912(0x20000000, float:1.0842022E-19)
            goto L8a
        L88:
            r5 = 268435456(0x10000000, float:2.524355E-29)
        L8a:
            r25 = r4 | r5
            r4 = r51
            boolean r5 = r14.e(r4)
            if (r5 == 0) goto L95
            r6 = r7
        L95:
            r5 = 6
            r5 = r5 | r6
            r6 = 306783379(0x12492493, float:6.34695E-28)
            r6 = r25 & r6
            r7 = 306783378(0x12492492, float:6.3469493E-28)
            if (r6 != r7) goto Lb5
            r5 = r5 & 19
            r6 = 18
            if (r5 != r6) goto Lb5
            boolean r5 = r14.j()
            if (r5 != 0) goto Lae
            goto Lb5
        Lae:
            r14.I()
            r10 = r50
            goto L335
        Lb5:
            j7.a r26 = p199j7.a.SPECIFIC_RECTANGLE
            float r5 = Vb.r0.f24045a
            r6 = 0
            r7 = 0
            r4 = 0
            r8 = 13
            O0.i r4 = S.O0.j(r3, r4, r5, r6, r7, r8)
            S.e$l r3 = S.C2057e.f18733c
            O0.e$a r5 = O0.c.a.f14350m
            r6 = 0
            S.z r3 = S.C2099x.a(r3, r5, r14, r6)
            long r7 = r14.f86140T
            int r5 = java.lang.Long.hashCode(r7)
            z0.J0 r7 = r14.T()
            O0.i r4 = O0.h.c(r4, r14)
            o1.g$a r8 = p291o1.InterfaceC5563g.f66765I
            r8.getClass()
            o1.E$a r8 = p291o1.InterfaceC5563g.a.f66767b
            r14.G()
            boolean r9 = r14.f86139S
            if (r9 == 0) goto Leb
            r14.H(r8)
            goto Lee
        Leb:
            r14.r()
        Lee:
            o1.g$a$c r8 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r8, r14)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r7, r3, r14)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r14, r3, r5)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r14, r3)
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r3, r14)
            r3 = -812681575(0xffffffffcf8f7699, float:-4.8138286E9)
            r14.P(r3)
            java.lang.Object r3 = r14.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r4) goto L121
            z0.A0 r3 = new z0.A0
            r3.<init>(r6)
            r14.t(r3)
        L121:
            z0.r0 r3 = (p506z0.InterfaceC6996r0) r3
            r14.Y(r6)
            r5 = -812679407(0xffffffffcf8f7f11, float:-4.8149386E9)
            r14.P(r5)
            z0.E1 r5 = p312p1.C5675o0.f67966h
            java.lang.Object r5 = r14.y(r5)
            O1.c r5 = (O1.c) r5
            z0.E1 r7 = Rb.n.f17010e
            java.lang.Object r8 = r14.y(r7)
            bc.g r8 = (p036bc.g) r8
            g8.a r8 = r8.f35705h
            z1.X r8 = r8.d(r14)
            z1.y r8 = r8.f86332b
            long r8 = r8.f86422c
            float r5 = r5.K(r8)
            r14.Y(r6)
            if (r2 != 0) goto L152
            r27 = 2
            goto L154
        L152:
            r27 = 1
        L154:
            r9 = -812672957(0xffffffffcf8f9843, float:-4.818241E9)
            r14.P(r9)
            O0.i$a r16 = O0.i.a.f14365a
            if (r0 == 0) goto L1d0
            float r20 = Vb.r0.f24046b
            r18 = 0
            r19 = 0
            r17 = 0
            r21 = 7
            O0.i r9 = S.O0.j(r16, r17, r18, r19, r20, r21)
            r28 = r16
            java.lang.Object r16 = r14.y(r7)
            r6 = r16
            bc.g r6 = (p036bc.g) r6
            g8.a r6 = r6.f35690C
            z1.X r20 = r6.d(r14)
            z0.E1 r6 = Rb.n.f17009d
            java.lang.Object r6 = r14.y(r6)
            bc.a r6 = (p036bc.a) r6
            r16 = r9
            long r8 = r6.f35614A
            int r6 = r25 >> 3
            r6 = r6 & 14
            r22 = r6 | 48
            r18 = 0
            r19 = 0
            r6 = r4
            r17 = r5
            r4 = 0
            r21 = r6
            r6 = 0
            r23 = r7
            r7 = 0
            r39 = r8
            r9 = r3
            r2 = r39
            r8 = 0
            r24 = r9
            r9 = 0
            r11 = 0
            r12 = 0
            r29 = r21
            r21 = r14
            r13 = 0
            r15 = 2
            r1 = r16
            r16 = 0
            r30 = r17
            r17 = 1
            r31 = r23
            r23 = 24960(0x6180, float:3.4976E-41)
            r32 = r24
            r24 = 110584(0x1aff8, float:1.54961E-40)
            r33 = r29
            r36 = r30
            r35 = r31
            r34 = r32
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r14 = r21
            r0 = 0
            goto L1db
        L1d0:
            r34 = r3
            r33 = r4
            r36 = r5
            r35 = r7
            r28 = r16
            r0 = r6
        L1db:
            r14.Y(r0)
            if (r43 == 0) goto L257
            r1 = 577454479(0x226b418f, float:3.1883145E-18)
            r14.P(r1)
            r1 = r35
            java.lang.Object r2 = r14.y(r1)
            bc.g r2 = (p036bc.g) r2
            g8.a r2 = r2.f35705h
            z1.X r20 = r2.d(r14)
            z0.E1 r2 = Rb.n.f17009d
            java.lang.Object r2 = r14.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r2 = r2.f35667z
            r4 = -812648393(0xffffffffcf8ff837, float:-4.830818E9)
            r14.P(r4)
            java.lang.Object r4 = r14.A()
            r6 = r33
            if (r4 != r6) goto L218
            Aa.a r4 = new Aa.a
            r5 = 3
            r6 = r34
            r4.<init>(r6, r5)
            r14.t(r4)
            goto L21a
        L218:
            r6 = r34
        L21a:
            r19 = r4
            oi.l r19 = (p308oi.l) r19
            r14.Y(r0)
            int r4 = r25 >> 6
            r22 = r4 & 14
            r16 = 0
            r18 = 0
            r35 = r1
            r1 = 0
            r4 = 0
            r34 = r6
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r21 = r14
            r13 = 0
            r15 = 0
            r23 = 1572864(0x180000, float:2.204052E-39)
            r24 = 49146(0xbffa, float:6.8868E-41)
            r0 = r43
            r17 = r27
            r37 = r35
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r8 = r17
            r14 = r21
            r0 = 0
            r14.Y(r0)
            r2 = r28
            r1 = r36
            goto L26f
        L257:
            r8 = r27
            r37 = r35
            r1 = 577827006(0x2270f0be, float:3.2653513E-18)
            r14.P(r1)
            r2 = r28
            r1 = r36
            O0.i r3 = S.C2062f1.f(r2, r1)
            E1.M.c(r3, r14)
            r14.Y(r0)
        L26f:
            if (r44 == 0) goto L2c2
            r1 = 577941148(0x2272ae9c, float:3.2889553E-18)
            r14.P(r1)
            r1 = r37
            java.lang.Object r1 = r14.y(r1)
            bc.g r1 = (p036bc.g) r1
            g8.a r1 = r1.f35705h
            z1.X r20 = r1.d(r14)
            z0.E1 r1 = Rb.n.f17009d
            java.lang.Object r1 = r14.y(r1)
            bc.a r1 = (p036bc.a) r1
            long r3 = r1.f35614A
            int r1 = r25 >> 9
            r22 = r1 & 14
            r18 = 0
            r19 = 0
            r1 = 0
            r28 = r2
            r2 = r3
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r21 = r14
            r13 = 0
            r15 = 2
            r16 = 0
            r17 = 1
            r23 = 24960(0x6180, float:3.4976E-41)
            r24 = 110586(0x1affa, float:1.54964E-40)
            r0 = r44
            r38 = r28
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r14 = r21
            r0 = 0
            r14.Y(r0)
            r15 = r38
            goto L2e8
        L2c2:
            r38 = r2
            int r2 = r34.p()
            if (r2 >= r8) goto L2dd
            r2 = 578275390(0x2277c83e, float:3.358075E-18)
            r14.P(r2)
            r15 = r38
            O0.i r1 = S.C2062f1.f(r15, r1)
            E1.M.c(r1, r14)
            r14.Y(r0)
            goto L2e8
        L2dd:
            r15 = r38
            r1 = 578348426(0x2278e58a, float:3.3731784E-18)
            r14.P(r1)
            r14.Y(r0)
        L2e8:
            float r17 = Vb.r0.f24047c
            r18 = 0
            r19 = 0
            r16 = 0
            r20 = 13
            O0.i r0 = S.O0.j(r15, r16, r17, r18, r19, r20)
            z0.E1 r1 = Rb.n.f17011f
            java.lang.Object r1 = r14.y(r1)
            bc.f r1 = (p036bc.f) r1
            a0.g r1 = r1.f35684i
            O0.i r4 = Kf.f.f(r0, r1)
            long r6 = V0.C2558y.f23310h
            Vb.p0 r15 = new Vb.p0
            r20 = r45
            r17 = r46
            r18 = r47
            r21 = r48
            r22 = r49
            r19 = r51
            r16 = r26
            r15.<init>(r16, r17, r18, r19, r20, r21, r22)
            r0 = r16
            r1 = -1979610970(0xffffffff8a0188a6, float:-6.236825E-33)
            r2 = 1
            H0.h r13 = H0.i.c(r1, r2, r15, r14)
            r11 = 0
            r12 = 0
            r5 = 0
            r8 = 0
            r10 = 0
            r15 = 12583296(0xc00180, float:1.7632953E-38)
            r16 = 122(0x7a, float:1.71E-43)
            p446w0.C6455m5.a(r4, r5, r6, r8, r10, r11, r12, r13, r14, r15, r16)
            r14.Y(r2)
            r10 = r0
        L335:
            z0.S0 r13 = r14.a0()
            if (r13 == 0) goto L358
            Vb.o0 r0 = new Vb.o0
            r1 = r41
            r2 = r42
            r3 = r43
            r4 = r44
            r5 = r45
            r6 = r46
            r7 = r47
            r8 = r48
            r9 = r49
            r11 = r51
            r12 = r53
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13.f85921d = r0
        L358:
            return
    }
}
