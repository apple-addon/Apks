package p057cb;

/* JADX INFO: renamed from: cb.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3194w0 {
    public static final void a(boolean r37, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r38, p506z0.InterfaceC6988n r39, int r40) {
            r0 = r37
            r1 = r38
            r8 = r40
            r2 = 48
            r3 = -49165184(0xfffffffffd11cc80, float:-1.2112493E37)
            r4 = r39
            z0.q r5 = r4.i(r3)
            r3 = 6
            r4 = r8 & 6
            if (r4 != 0) goto L21
            boolean r4 = r5.c(r0)
            if (r4 == 0) goto L1e
            r4 = 4
            goto L1f
        L1e:
            r4 = 2
        L1f:
            r4 = r4 | r8
            goto L22
        L21:
            r4 = r8
        L22:
            r6 = r8 & 48
            if (r6 != 0) goto L32
            boolean r6 = r5.C(r1)
            if (r6 == 0) goto L2f
            r6 = 32
            goto L31
        L2f:
            r6 = 16
        L31:
            r4 = r4 | r6
        L32:
            r6 = r4 & 19
            r7 = 18
            if (r6 != r7) goto L44
            boolean r6 = r5.j()
            if (r6 != 0) goto L3f
            goto L44
        L3f:
            r5.I()
            goto L253
        L44:
            z0.E1 r6 = Rb.n.f17010e
            java.lang.Object r7 = r5.y(r6)
            bc.g r7 = (p036bc.g) r7
            g8.a r7 = r7.f35716t
            z1.X r7 = r7.d(r5)
            r9 = 2132017571(0x7f1401a3, float:1.9673424E38)
            java.lang.String r9 = O1.q.s(r5, r9)
            r10 = -452093525(0xffffffffe50d99ab, float:-4.179302E22)
            r5.P(r10)
            z1.c$b r10 = new z1.c$b
            r10.<init>()
            java.lang.String r11 = "Apple Account"
            r12 = 0
            int r13 = Gj.A.O(r9, r11, r12, r12, r3)
            r14 = -452089966(0xffffffffe50da792, float:-4.180905E22)
            r5.P(r14)
            if (r13 < 0) goto Le3
            java.lang.String r14 = r9.substring(r12, r13)
            java.lang.String r15 = "substring(...)"
            kotlin.jvm.internal.l.f(r14, r15)
            r10.c(r14)
            z1.o$b r14 = new z1.o$b
            java.lang.String r2 = "https://appleid.apple.com/account/manage"
            r12 = 0
            r14.<init>(r2, r12, r3)
            int r2 = r10.g(r14)
            z1.L r17 = new z1.L     // Catch: java.lang.Throwable -> Ld8
            z0.E1 r3 = Rb.n.f17009d     // Catch: java.lang.Throwable -> Ld8
            java.lang.Object r3 = r5.y(r3)     // Catch: java.lang.Throwable -> Ld8
            bc.a r3 = (p036bc.a) r3     // Catch: java.lang.Throwable -> Ld8
            long r0 = r3.f35623J     // Catch: java.lang.Throwable -> Ld8
            r34 = 0
            r35 = 0
            r36 = 65534(0xfffe, float:9.1833E-41)
            r20 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r18 = r0
            r17.<init>(r18, r20, r22, r23, r24, r25, r26, r27, r29, r30, r31, r32, r34, r35, r36)     // Catch: java.lang.Throwable -> Ld8
            r0 = r17
            int r1 = r10.h(r0)     // Catch: java.lang.Throwable -> Ld8
            r10.c(r11)     // Catch: java.lang.Throwable -> Lda
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lda
            r10.f(r1)     // Catch: java.lang.Throwable -> Ld8
            r10.f(r2)
            int r13 = r13 + 13
            java.lang.String r0 = r9.substring(r13)
            kotlin.jvm.internal.l.f(r0, r15)
            r10.c(r0)
        Ld6:
            r0 = 0
            goto Le7
        Ld8:
            r0 = move-exception
            goto Ldf
        Lda:
            r0 = move-exception
            r10.f(r1)     // Catch: java.lang.Throwable -> Ld8
            throw r0     // Catch: java.lang.Throwable -> Ld8
        Ldf:
            r10.f(r2)
            throw r0
        Le3:
            r10.c(r9)
            goto Ld6
        Le7:
            r5.Y(r0)
            z1.c r1 = r10.i()
            r5.Y(r0)
            O0.i$a r0 = O0.i.a.f14365a
            r2 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.e(r0, r2)
            float r9 = p057cb.C3178o.f37093c
            r10 = 0
            r11 = 1
            O0.i r3 = S.O0.h(r3, r10, r9, r11)
            O0.e$b r9 = O0.c.a.f14349k
            S.e$k r10 = S.C2057e.f18731a
            r12 = 48
            S.a1 r9 = S.Y0.a(r10, r9, r5, r12)
            long r12 = r5.f86140T
            int r10 = java.lang.Long.hashCode(r12)
            z0.J0 r12 = r5.T()
            O0.i r3 = O0.h.c(r3, r5)
            o1.g$a r13 = p291o1.InterfaceC5563g.f66765I
            r13.getClass()
            o1.E$a r13 = p291o1.InterfaceC5563g.a.f66767b
            r5.G()
            boolean r14 = r5.f86139S
            if (r14 == 0) goto L12b
            r5.H(r13)
            goto L12e
        L12b:
            r5.r()
        L12e:
            o1.g$a$c r14 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r9, r14, r5)
            o1.g$a$e r9 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r12, r9, r5)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            o1.g$a$b r12 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r5, r10, r12)
            o1.g$a$a r10 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r5, r10)
            o1.g$a$d r15 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r15, r5)
            r16 = r12
            double r11 = (double) r2
            r17 = 0
            int r11 = (r11 > r17 ? 1 : (r11 == r17 ? 0 : -1))
            if (r11 <= 0) goto L155
            goto L15a
        L155:
            java.lang.String r11 = "invalid weight; must be greater than zero"
            T.a.a(r11)
        L15a:
            S.x0 r11 = new S.x0
            r3 = 1
            r11.<init>(r2, r3)
            S.e$l r2 = S.C2057e.f18733c
            O0.e$a r12 = O0.c.a.f14350m
            r3 = 0
            S.z r2 = S.C2099x.a(r2, r12, r5, r3)
            r3 = r0
            r39 = r1
            long r0 = r5.f86140T
            int r0 = java.lang.Long.hashCode(r0)
            z0.J0 r1 = r5.T()
            O0.i r11 = O0.h.c(r11, r5)
            r5.G()
            boolean r12 = r5.f86139S
            if (r12 == 0) goto L185
            r5.H(r13)
            goto L188
        L185:
            r5.r()
        L188:
            p506z0.H1.c(r2, r14, r5)
            p506z0.H1.c(r1, r9, r5)
            r1 = r16
            J3.C1366x.f(r0, r5, r1, r5, r10)
            p506z0.H1.c(r11, r15, r5)
            r0 = 2132017572(0x7f1401a4, float:1.9673426E38)
            java.lang.String r9 = O1.q.s(r5, r0)
            java.lang.Object r0 = r5.y(r6)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.f35710n
            z1.X r29 = r0.d(r5)
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r1 = r5.y(r0)
            bc.a r1 = (p036bc.a) r1
            long r11 = r1.f35667z
            r28 = 0
            r31 = 0
            r10 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r1 = 1
            r17 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r32 = 0
            r33 = 131066(0x1fffa, float:1.83663E-40)
            r30 = r5
            p446w0.S5.b(r9, r10, r11, r13, r15, r16, r17, r18, r20, r21, r22, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            java.lang.Object r2 = r5.y(r0)
            bc.a r2 = (p036bc.a) r2
            long r9 = r2.f35614A
            float r11 = p057cb.C3178o.f37094d
            r12 = 0
            r13 = 0
            r14 = r9
            r10 = 0
            r15 = r14
            r14 = 13
            r9 = r3
            O0.i r10 = S.O0.j(r9, r10, r11, r12, r13, r14)
            r25 = 0
            r28 = 48
            r13 = 0
            r11 = r15
            r15 = 0
            r17 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r29 = 0
            r30 = 262136(0x3fff8, float:3.67331E-40)
            r9 = r39
            r27 = r5
            r26 = r7
            p446w0.S5.c(r9, r10, r11, r13, r15, r17, r18, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r5.Y(r1)
            r2 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r10 = E1.M.f(r5, r2)
            r12 = 0
            r13 = 0
            r11 = 0
            r14 = 14
            r9 = r3
            O0.i r2 = S.O0.j(r9, r10, r11, r12, r13, r14)
            long r9 = V0.C2558y.f23307e
            java.lang.Object r0 = r5.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r11 = r0.f35623J
            r15 = 0
            r17 = 0
            r13 = 0
            r20 = 65532(0xfffc, float:9.183E-41)
            r19 = r5
            w0.p5 r0 = p446w0.C6483q5.a(r9, r11, r13, r15, r17, r19, r20)
            r6 = r4 & 126(0x7e, float:1.77E-43)
            r7 = 88
            r3 = 0
            r4 = r0
            r9 = r1
            r0 = r37
            r1 = r38
            p446w0.C6503t5.a(r0, r1, r2, r3, r4, r5, r6, r7)
            r5.Y(r9)
        L253:
            z0.S0 r2 = r5.a0()
            if (r2 == 0) goto L260
            cb.s0 r3 = new cb.s0
            r3.<init>(r8, r1, r0)
            r2.f85921d = r3
        L260:
            return
    }

    public static final void b(java.lang.String r44, boolean r45, p308oi.a<kotlin.Unit> r46, p506z0.InterfaceC6988n r47, int r48) {
            r0 = r44
            r1 = r45
            r2 = r46
            r3 = r48
            r4 = -1789239488(0xffffffff955a5f40, float:-4.4099888E-26)
            r5 = r47
            z0.q r10 = r5.i(r4)
            r4 = r3 & 6
            if (r4 != 0) goto L20
            boolean r4 = r10.O(r0)
            if (r4 == 0) goto L1d
            r4 = 4
            goto L1e
        L1d:
            r4 = 2
        L1e:
            r4 = r4 | r3
            goto L21
        L20:
            r4 = r3
        L21:
            r5 = r3 & 48
            if (r5 != 0) goto L31
            boolean r5 = r10.c(r1)
            if (r5 == 0) goto L2e
            r5 = 32
            goto L30
        L2e:
            r5 = 16
        L30:
            r4 = r4 | r5
        L31:
            r5 = r3 & 384(0x180, float:5.38E-43)
            r6 = 256(0x100, float:3.59E-43)
            if (r5 != 0) goto L42
            boolean r5 = r10.C(r2)
            if (r5 == 0) goto L3f
            r5 = r6
            goto L41
        L3f:
            r5 = 128(0x80, float:1.8E-43)
        L41:
            r4 = r4 | r5
        L42:
            r5 = r4 & 147(0x93, float:2.06E-43)
            r7 = 146(0x92, float:2.05E-43)
            if (r5 != r7) goto L55
            boolean r5 = r10.j()
            if (r5 != 0) goto L4f
            goto L55
        L4f:
            r10.I()
            r3 = r1
            goto L1ef
        L55:
            z0.E1 r5 = Rb.n.f17009d
            java.lang.Object r7 = r10.y(r5)
            bc.a r7 = (p036bc.a) r7
            long r7 = r7.f35623J
            O0.i$a r9 = O0.i.a.f14365a
            r11 = 1065353216(0x3f800000, float:1.0)
            O0.i r12 = S.C2062f1.e(r9, r11)
            r13 = 499937259(0x1dcc6feb, float:5.411407E-21)
            r10.P(r13)
            r13 = r4 & 896(0x380, float:1.256E-42)
            r14 = 0
            r15 = 1
            if (r13 != r6) goto L75
            r6 = r15
            goto L76
        L75:
            r6 = r14
        L76:
            java.lang.Object r13 = r10.A()
            if (r6 != 0) goto L80
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r13 != r6) goto L89
        L80:
            cb.t0 r13 = new cb.t0
            r6 = 0
            r13.<init>(r6, r2)
            r10.t(r13)
        L89:
            r16 = r13
            oi.a r16 = (p308oi.a) r16
            r10.Y(r14)
            r6 = r14
            r14 = 0
            r13 = r15
            r15 = 0
            r17 = r13
            r13 = 0
            r18 = r17
            r17 = 15
            r43 = r18
            r18 = r4
            r4 = r43
            O0.i r12 = K.U.c(r12, r13, r14, r15, r16, r17)
            float r13 = p057cb.C3178o.f37093c
            r14 = 0
            O0.i r12 = S.O0.h(r12, r14, r13, r4)
            O0.e$b r13 = O0.c.a.f14349k
            S.e$k r14 = S.C2057e.f18731a
            r15 = 48
            S.a1 r13 = S.Y0.a(r14, r13, r10, r15)
            long r14 = r10.f86140T
            int r14 = java.lang.Long.hashCode(r14)
            z0.J0 r15 = r10.T()
            O0.i r12 = O0.h.c(r12, r10)
            o1.g$a r16 = p291o1.InterfaceC5563g.f66765I
            r16.getClass()
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            r10.G()
            boolean r4 = r10.f86139S
            if (r4 == 0) goto Ld6
            r10.H(r6)
            goto Ld9
        Ld6:
            r10.r()
        Ld9:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r13, r4, r10)
            o1.g$a$e r13 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r15, r13, r10)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            o1.g$a$b r15 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r10, r14, r15)
            o1.g$a$a r14 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r10, r14)
            r16 = r4
            o1.g$a$d r4 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r12, r4, r10)
            z0.E1 r12 = Rb.n.f17010e
            java.lang.Object r12 = r10.y(r12)
            bc.g r12 = (p036bc.g) r12
            g8.a r12 = r12.l
            z1.X r20 = r12.d(r10)
            java.lang.Object r5 = r10.y(r5)
            bc.a r5 = (p036bc.a) r5
            long r0 = r5.f35667z
            r21 = r0
            double r0 = (double) r11
            r23 = 0
            int r0 = (r0 > r23 ? 1 : (r0 == r23 ? 0 : -1))
            if (r0 <= 0) goto L118
            goto L11d
        L118:
            java.lang.String r0 = "invalid weight; must be greater than zero"
            T.a.a(r0)
        L11d:
            S.x0 r1 = new S.x0
            r0 = 1
            r1.<init>(r11, r0)
            r5 = r18 & 14
            r18 = 0
            r19 = 0
            r11 = r4
            r2 = r21
            r22 = r5
            r4 = 0
            r12 = r6
            r6 = 0
            r23 = r7
            r7 = 0
            r8 = 0
            r17 = r9
            r21 = r10
            r9 = 0
            r25 = r11
            r11 = 0
            r26 = r12
            r12 = 0
            r27 = r13
            r28 = r14
            r13 = 0
            r29 = r15
            r15 = 0
            r30 = r16
            r16 = 0
            r31 = r17
            r17 = 0
            r32 = r23
            r23 = 0
            r24 = 131064(0x1fff8, float:1.8366E-40)
            r0 = r44
            r42 = r25
            r37 = r26
            r39 = r27
            r41 = r28
            r40 = r29
            r38 = r30
            r36 = r31
            r34 = r32
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r10 = r21
            float r1 = p057cb.C3178o.f37095e
            r2 = r36
            O0.i r1 = S.C2062f1.n(r2, r1)
            r3 = r45
            if (r3 == 0) goto L186
            a0.g r4 = p003a0.h.f28635a
            r5 = r34
            O0.i r4 = K.C1565w.b(r2, r5, r4)
            goto L190
        L186:
            r5 = r34
            float r4 = p057cb.C3178o.f37097g
            a0.g r7 = p003a0.h.f28635a
            O0.i r4 = K.E.a(r4, r5, r2, r7)
        L190:
            O0.i r1 = r1.d1(r4)
            O0.e r4 = O0.c.a.f14343e
            r13 = 0
            m1.a0 r4 = S.C2076l.d(r4, r13)
            long r5 = r10.f86140T
            int r5 = java.lang.Long.hashCode(r5)
            z0.J0 r6 = r10.T()
            O0.i r1 = O0.h.c(r1, r10)
            r10.G()
            boolean r7 = r10.f86139S
            if (r7 == 0) goto L1b8
            r12 = r37
            r10.H(r12)
        L1b5:
            r7 = r38
            goto L1bc
        L1b8:
            r10.r()
            goto L1b5
        L1bc:
            p506z0.H1.c(r4, r7, r10)
            r4 = r39
            p506z0.H1.c(r6, r4, r10)
            r4 = r40
            r6 = r41
            J3.C1366x.f(r5, r10, r4, r10, r6)
            r11 = r42
            p506z0.H1.c(r1, r11, r10)
            r1 = 802435964(0x2fd4337c, float:3.8599157E-10)
            r10.P(r1)
            if (r3 == 0) goto L1eb
            b1.d r5 = p371s0.a.a()
            long r8 = V0.C2558y.f23307e
            float r1 = p057cb.C3178o.f37096f
            O0.i r7 = S.C2062f1.n(r2, r1)
            r12 = 0
            r6 = 0
            r11 = 3504(0xdb0, float:4.91E-42)
            p446w0.R1.c(r5, r6, r7, r8, r10, r11, r12)
        L1eb:
            r4 = 1
            F9.k.g(r10, r13, r4, r4)
        L1ef:
            z0.S0 r1 = r10.a0()
            if (r1 == 0) goto L200
            cb.u0 r2 = new cb.u0
            r4 = r46
            r5 = r48
            r2.<init>(r0, r3, r4, r5)
            r1.f85921d = r2
        L200:
            return
    }

    public static final void c(int r41, O0.i r42, p308oi.a r43, p506z0.InterfaceC6988n r44) {
            r1 = r42
            r2 = r43
            r3 = -1902755369(0xffffffff8e9641d7, float:-3.7041256E-30)
            r4 = r44
            z0.q r3 = r4.i(r3)
            r4 = r41 & 6
            r5 = 4
            if (r4 != 0) goto L1e
            boolean r4 = r3.C(r2)
            if (r4 == 0) goto L1a
            r4 = r5
            goto L1b
        L1a:
            r4 = 2
        L1b:
            r4 = r41 | r4
            goto L20
        L1e:
            r4 = r41
        L20:
            r6 = r41 & 48
            if (r6 != 0) goto L30
            boolean r6 = r3.O(r1)
            if (r6 == 0) goto L2d
            r6 = 32
            goto L2f
        L2d:
            r6 = 16
        L2f:
            r4 = r4 | r6
        L30:
            r29 = r4
            r4 = r29 & 19
            r6 = 18
            if (r4 != r6) goto L45
            boolean r4 = r3.j()
            if (r4 != 0) goto L3f
            goto L45
        L3f:
            r3.I()
            r4 = r3
            goto L229
        L45:
            r4 = 2131099697(0x7f060031, float:1.7811755E38)
            long r6 = p411u1.a.a(r3, r4)
            V0.a0$a r4 = V0.a0.f23213a
            O0.i r4 = K.C1565w.b(r1, r6, r4)
            r6 = 2131165647(0x7f0701cf, float:1.7945517E38)
            float r6 = E1.M.f(r3, r6)
            O0.i r4 = S.O0.f(r4, r6)
            O0.e$a r6 = O0.c.a.f14351n
            S.e$l r7 = S.C2057e.f18733c
            r8 = 48
            S.z r6 = S.C2099x.a(r7, r6, r3, r8)
            long r7 = r3.f86140T
            int r7 = java.lang.Long.hashCode(r7)
            z0.J0 r8 = r3.T()
            O0.i r4 = O0.h.c(r4, r3)
            o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
            r9.getClass()
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            r3.G()
            boolean r10 = r3.f86139S
            if (r10 == 0) goto L87
            r3.H(r9)
            goto L8a
        L87:
            r3.r()
        L8a:
            o1.g$a$c r9 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r6, r9, r3)
            o1.g$a$e r6 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r8, r6, r3)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r7)
            o1.g$a$b r7 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r3, r6, r7)
            o1.g$a$a r6 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r3, r6)
            o1.g$a$d r6 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r6, r3)
            O0.i$a r7 = O0.i.a.f14365a
            r4 = 1065353216(0x3f800000, float:1.0)
            double r8 = (double) r4
            r30 = 0
            int r6 = (r8 > r30 ? 1 : (r8 == r30 ? 0 : -1))
            java.lang.String r32 = "invalid weight; must be greater than zero"
            if (r6 <= 0) goto Lb5
            goto Lb8
        Lb5:
            T.a.a(r32)
        Lb8:
            S.x0 r6 = new S.x0
            r33 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r8 = (r4 > r33 ? 1 : (r4 == r33 ? 0 : -1))
            if (r8 <= 0) goto Lc4
            r8 = r33
            goto Lc5
        Lc4:
            r8 = r4
        Lc5:
            r9 = 1
            r6.<init>(r8, r9)
            E1.M.c(r6, r3)
            r6 = 2132020157(0x7f140bbd, float:1.967867E38)
            java.lang.String r6 = O1.q.s(r3, r6)
            z0.E1 r8 = Rb.n.f17010e
            java.lang.Object r10 = r3.y(r8)
            bc.g r10 = (p036bc.g) r10
            g8.a r10 = r10.f35703f
            z1.X r24 = r10.d(r3)
            z0.E1 r10 = Rb.n.f17009d
            java.lang.Object r11 = r3.y(r10)
            bc.a r11 = (p036bc.a) r11
            long r11 = r11.f35667z
            r23 = 0
            r26 = 0
            r13 = r5
            r5 = 0
            r15 = r8
            r14 = r9
            r8 = 0
            r16 = r10
            r10 = 0
            r17 = r4
            r4 = r6
            r39 = r11
            r12 = r7
            r6 = r39
            r11 = 0
            r18 = r12
            r12 = 0
            r19 = r13
            r20 = r14
            r13 = 0
            r21 = r15
            r15 = 0
            r22 = r16
            r16 = 0
            r27 = r17
            r25 = r18
            r17 = 0
            r28 = r19
            r19 = 0
            r34 = r20
            r20 = 0
            r35 = r21
            r21 = 0
            r36 = r22
            r22 = 0
            r37 = r27
            r27 = 0
            r38 = r28
            r28 = 131066(0x1fffa, float:1.83663E-40)
            r0 = r25
            r25 = r3
            r3 = r0
            r0 = r35
            r1 = r36
            p446w0.S5.b(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r4 = r25
            r5 = 2131165684(0x7f0701f4, float:1.7945592E38)
            float r6 = E1.M.f(r4, r5)
            O0.i r6 = S.C2062f1.f(r3, r6)
            E1.M.c(r6, r4)
            r6 = 2132020156(0x7f140bbc, float:1.9678667E38)
            java.lang.String r6 = O1.q.s(r4, r6)
            java.lang.Object r7 = r4.y(r0)
            bc.g r7 = (p036bc.g) r7
            g8.a r7 = r7.f35716t
            z1.X r24 = r7.d(r4)
            java.lang.Object r1 = r4.y(r1)
            bc.a r1 = (p036bc.a) r1
            long r7 = r1.f35614A
            r23 = 0
            r26 = 0
            r1 = r5
            r5 = 0
            r25 = r4
            r4 = r6
            r6 = r7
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
            r22 = 0
            r27 = 0
            r28 = 131066(0x1fffa, float:1.83663E-40)
            p446w0.S5.b(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r4 = r25
            float r1 = E1.M.f(r4, r1)
            O0.i r1 = S.C2062f1.f(r3, r1)
            E1.M.c(r1, r4)
            r1 = 2132018053(0x7f140385, float:1.9674402E38)
            java.lang.String r1 = O1.q.s(r4, r1)
            java.lang.Object r0 = r4.y(r0)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.f35716t
            z1.X r24 = r0.d(r4)
            r0 = 2131099777(0x7f060081, float:1.7811917E38)
            long r5 = p411u1.a.a(r4, r0)
            r0 = 879084293(0x3465c305, float:2.1398235E-7)
            r4.P(r0)
            r0 = r29 & 14
            r9 = 0
            r13 = 4
            if (r0 != r13) goto L1c2
            r0 = 1
            goto L1c3
        L1c2:
            r0 = r9
        L1c3:
            java.lang.Object r7 = r4.A()
            if (r0 != 0) goto L1cd
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r0) goto L1d6
        L1cd:
            cb.v0 r7 = new cb.v0
            r0 = 0
            r7.<init>(r0, r2)
            r4.t(r7)
        L1d6:
            r11 = r7
            oi.a r11 = (p308oi.a) r11
            r4.Y(r9)
            r9 = 0
            r10 = 0
            r8 = 0
            r12 = 15
            r7 = r3
            O0.i r0 = K.U.c(r7, r8, r9, r10, r11, r12)
            r23 = 0
            r26 = 0
            r8 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r27 = 0
            r28 = 131064(0x1fff8, float:1.8366E-40)
            r25 = r4
            r6 = r5
            r5 = r0
            r4 = r1
            p446w0.S5.b(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r4 = r25
            r0 = 1065353216(0x3f800000, float:1.0)
            double r5 = (double) r0
            int r1 = (r5 > r30 ? 1 : (r5 == r30 ? 0 : -1))
            if (r1 <= 0) goto L214
            goto L217
        L214:
            T.a.a(r32)
        L217:
            S.x0 r1 = new S.x0
            int r3 = (r0 > r33 ? 1 : (r0 == r33 ? 0 : -1))
            if (r3 <= 0) goto L21f
            r0 = r33
        L21f:
            r14 = 1
            r1.<init>(r0, r14)
            E1.M.c(r1, r4)
            r4.Y(r14)
        L229:
            z0.S0 r0 = r4.a0()
            if (r0 == 0) goto L23a
            cb.D r1 = new cb.D
            r3 = r41
            r4 = r42
            r1.<init>(r2, r4, r3)
            r0.f85921d = r1
        L23a:
            return
    }

    public static final void d(java.lang.String r33, java.lang.String r34, boolean r35, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r36, p506z0.InterfaceC6988n r37, int r38) {
            r5 = r38
            r0 = -1682036921(0xffffffff9bbe2747, float:-3.1458246E-22)
            r1 = r37
            z0.q r11 = r1.i(r0)
            r1 = r33
            boolean r0 = r11.O(r1)
            if (r0 == 0) goto L15
            r0 = 4
            goto L16
        L15:
            r0 = 2
        L16:
            r0 = r0 | r5
            r2 = r34
            boolean r3 = r11.O(r2)
            if (r3 == 0) goto L22
            r3 = 32
            goto L24
        L22:
            r3 = 16
        L24:
            r0 = r0 | r3
            r3 = r35
            boolean r4 = r11.c(r3)
            if (r4 == 0) goto L30
            r4 = 256(0x100, float:3.59E-43)
            goto L32
        L30:
            r4 = 128(0x80, float:1.8E-43)
        L32:
            r0 = r0 | r4
            r4 = r5 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L46
            r4 = r36
            boolean r6 = r11.C(r4)
            if (r6 == 0) goto L42
            r6 = 2048(0x800, float:2.87E-42)
            goto L44
        L42:
            r6 = 1024(0x400, float:1.435E-42)
        L44:
            r0 = r0 | r6
            goto L48
        L46:
            r4 = r36
        L48:
            r6 = r0 & 1171(0x493, float:1.641E-42)
            r7 = 1170(0x492, float:1.64E-42)
            if (r6 != r7) goto L5a
            boolean r6 = r11.j()
            if (r6 != 0) goto L55
            goto L5a
        L55:
            r11.I()
            goto L1cf
        L5a:
            O0.i$a r6 = O0.i.a.f14365a
            r7 = 1065353216(0x3f800000, float:1.0)
            O0.i r8 = S.C2062f1.e(r6, r7)
            float r9 = p057cb.C3178o.f37093c
            r10 = 0
            r12 = 1
            O0.i r8 = S.O0.h(r8, r10, r9, r12)
            O0.e$b r9 = O0.c.a.f14349k
            S.e$k r10 = S.C2057e.f18731a
            r13 = 48
            S.a1 r9 = S.Y0.a(r10, r9, r11, r13)
            long r14 = r11.f86140T
            int r10 = java.lang.Long.hashCode(r14)
            z0.J0 r14 = r11.T()
            O0.i r8 = O0.h.c(r8, r11)
            o1.g$a r15 = p291o1.InterfaceC5563g.f66765I
            r15.getClass()
            o1.E$a r15 = p291o1.InterfaceC5563g.a.f66767b
            r11.G()
            boolean r13 = r11.f86139S
            if (r13 == 0) goto L94
            r11.H(r15)
            goto L97
        L94:
            r11.r()
        L97:
            o1.g$a$c r13 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r9, r13, r11)
            o1.g$a$e r9 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r14, r9, r11)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            o1.g$a$b r14 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r10, r14)
            o1.g$a$a r10 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r10)
            o1.g$a$d r12 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r12, r11)
            r31 = r0
            double r0 = (double) r7
            r17 = 0
            int r0 = (r0 > r17 ? 1 : (r0 == r17 ? 0 : -1))
            if (r0 <= 0) goto Lbe
            goto Lc3
        Lbe:
            java.lang.String r0 = "invalid weight; must be greater than zero"
            T.a.a(r0)
        Lc3:
            S.x0 r0 = new S.x0
            r1 = 1
            r0.<init>(r7, r1)
            S.e$l r7 = S.C2057e.f18733c
            O0.e$a r8 = O0.c.a.f14350m
            r1 = 0
            S.z r1 = S.C2099x.a(r7, r8, r11, r1)
            long r7 = r11.f86140T
            int r7 = java.lang.Long.hashCode(r7)
            z0.J0 r8 = r11.T()
            O0.i r0 = O0.h.c(r0, r11)
            r11.G()
            boolean r2 = r11.f86139S
            if (r2 == 0) goto Leb
            r11.H(r15)
            goto Lee
        Leb:
            r11.r()
        Lee:
            p506z0.H1.c(r1, r13, r11)
            p506z0.H1.c(r8, r9, r11)
            J3.C1366x.f(r7, r11, r14, r11, r10)
            p506z0.H1.c(r0, r12, r11)
            z0.E1 r0 = Rb.n.f17010e
            java.lang.Object r1 = r11.y(r0)
            bc.g r1 = (p036bc.g) r1
            g8.a r1 = r1.f35710n
            z1.X r26 = r1.d(r11)
            z0.E1 r1 = Rb.n.f17009d
            java.lang.Object r2 = r11.y(r1)
            bc.a r2 = (p036bc.a) r2
            long r8 = r2.f35667z
            r28 = r31 & 14
            r24 = 0
            r25 = 0
            r7 = 0
            r27 = r11
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r2 = 1
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r29 = 0
            r30 = 131066(0x1fffa, float:1.83663E-40)
            r32 = 48
            r37 = r6
            r6 = r33
            p446w0.S5.b(r6, r7, r8, r10, r12, r13, r14, r15, r17, r18, r19, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r11 = r27
            java.lang.Object r0 = r11.y(r0)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.f35716t
            z1.X r26 = r0.d(r11)
            java.lang.Object r0 = r11.y(r1)
            bc.a r0 = (p036bc.a) r0
            long r8 = r0.f35614A
            float r14 = p057cb.C3178o.f37094d
            r15 = 0
            r16 = 0
            r13 = 0
            r17 = 13
            r12 = r37
            O0.i r7 = S.O0.j(r12, r13, r14, r15, r16, r17)
            r0 = r12
            int r6 = r31 >> 3
            r6 = r6 & 14
            r28 = r6 | 48
            r24 = 0
            r25 = 0
            r27 = r11
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r29 = 0
            r30 = 131064(0x1fff8, float:1.8366E-40)
            r6 = r34
            p446w0.S5.b(r6, r7, r8, r10, r12, r13, r14, r15, r17, r18, r19, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r11 = r27
            r11.Y(r2)
            r6 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r13 = E1.M.f(r11, r6)
            r15 = 0
            r16 = 0
            r14 = 0
            r17 = 14
            r12 = r0
            O0.i r0 = S.O0.j(r12, r13, r14, r15, r16, r17)
            long r6 = V0.C2558y.f23307e
            java.lang.Object r1 = r11.y(r1)
            bc.a r1 = (p036bc.a) r1
            long r8 = r1.f35623J
            r12 = 0
            r14 = 0
            r27 = r11
            r10 = 0
            r17 = 65532(0xfffc, float:9.183E-41)
            r16 = r27
            w0.p5 r10 = p446w0.C6483q5.a(r6, r8, r10, r12, r14, r16, r17)
            int r1 = r31 >> 6
            r12 = r1 & 126(0x7e, float:1.77E-43)
            r13 = 88
            r9 = 0
            r8 = r0
            r6 = r3
            r7 = r4
            r11 = r27
            p446w0.C6503t5.a(r6, r7, r8, r9, r10, r11, r12, r13)
            r11.Y(r2)
        L1cf:
            z0.S0 r6 = r11.a0()
            if (r6 == 0) goto L1e4
            cb.r0 r0 = new cb.r0
            r1 = r33
            r2 = r34
            r3 = r35
            r4 = r36
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L1e4:
            return
    }

    public static final void e(boolean r51, boolean r52, boolean r53, boolean r54, boolean r55, p308oi.a r56, p308oi.l r57, p308oi.l r58, p308oi.l r59, p308oi.a r60, p308oi.a r61, p506z0.InterfaceC6988n r62, int r63) {
            r1 = r51
            r2 = r52
            r4 = r54
            r5 = r55
            r6 = r56
            r0 = r57
            r3 = r58
            r7 = r59
            r8 = r60
            r9 = r61
            r11 = 2
            java.lang.String r13 = "onBackClick"
            kotlin.jvm.internal.l.g(r6, r13)
            java.lang.String r13 = "onIsPrivateChanged"
            kotlin.jvm.internal.l.g(r0, r13)
            java.lang.String r13 = "onDiscoverableByContactChanged"
            kotlin.jvm.internal.l.g(r3, r13)
            java.lang.String r13 = "onContactsCheckAllowedChanged"
            kotlin.jvm.internal.l.g(r7, r13)
            java.lang.String r13 = "onRetry"
            kotlin.jvm.internal.l.g(r8, r13)
            java.lang.String r13 = "onNextClick"
            kotlin.jvm.internal.l.g(r9, r13)
            r13 = -679949512(0xffffffffd778cb38, float:-2.735517E14)
            r14 = r62
            z0.q r13 = r14.i(r13)
            boolean r14 = r13.c(r1)
            if (r14 == 0) goto L44
            r14 = 4
            goto L45
        L44:
            r14 = r11
        L45:
            r14 = r63 | r14
            boolean r16 = r13.c(r2)
            if (r16 == 0) goto L50
            r16 = 32
            goto L52
        L50:
            r16 = 16
        L52:
            r14 = r14 | r16
            r15 = r53
            boolean r16 = r13.c(r15)
            if (r16 == 0) goto L5f
            r16 = 256(0x100, float:3.59E-43)
            goto L61
        L5f:
            r16 = 128(0x80, float:1.8E-43)
        L61:
            r14 = r14 | r16
            boolean r16 = r13.c(r4)
            if (r16 == 0) goto L6c
            r16 = 2048(0x800, float:2.87E-42)
            goto L6e
        L6c:
            r16 = 1024(0x400, float:1.435E-42)
        L6e:
            r14 = r14 | r16
            boolean r16 = r13.c(r5)
            if (r16 == 0) goto L79
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L7b
        L79:
            r16 = 8192(0x2000, float:1.148E-41)
        L7b:
            r14 = r14 | r16
            boolean r16 = r13.C(r6)
            if (r16 == 0) goto L86
            r16 = 131072(0x20000, float:1.83671E-40)
            goto L88
        L86:
            r16 = 65536(0x10000, float:9.1835E-41)
        L88:
            r14 = r14 | r16
            boolean r16 = r13.C(r0)
            if (r16 == 0) goto L93
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto L95
        L93:
            r16 = 524288(0x80000, float:7.34684E-40)
        L95:
            r14 = r14 | r16
            boolean r16 = r13.C(r3)
            if (r16 == 0) goto La0
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto La2
        La0:
            r16 = 4194304(0x400000, float:5.877472E-39)
        La2:
            r14 = r14 | r16
            boolean r16 = r13.C(r7)
            if (r16 == 0) goto Lad
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto Laf
        Lad:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        Laf:
            r14 = r14 | r16
            boolean r16 = r13.C(r8)
            if (r16 == 0) goto Lba
            r16 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lbc
        Lba:
            r16 = 268435456(0x10000000, float:2.524355E-29)
        Lbc:
            r14 = r14 | r16
            boolean r16 = r13.C(r9)
            if (r16 == 0) goto Lc7
            r39 = 4
            goto Lc9
        Lc7:
            r39 = r11
        Lc9:
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r18 = 3
            r12 = r14 & r16
            r15 = 306783378(0x12492492, float:6.3469493E-28)
            if (r12 != r15) goto Le6
            r12 = r39 & 3
            if (r12 != r11) goto Le6
            boolean r12 = r13.j()
            if (r12 != 0) goto Le0
            goto Le6
        Le0:
            r13.I()
            r10 = r13
            goto L5a3
        Le6:
            O0.i$a r12 = O0.i.a.f14365a
            r15 = 1065353216(0x3f800000, float:1.0)
            O0.i r11 = S.C2062f1.d(r12, r15)
            O0.e r10 = O0.c.a.f14339a
            r15 = 0
            m1.a0 r10 = S.C2076l.d(r10, r15)
            long r4 = r13.f86140T
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r13.T()
            O0.i r11 = O0.h.c(r11, r13)
            o1.g$a r21 = p291o1.InterfaceC5563g.f66765I
            r21.getClass()
            o1.E$a r15 = p291o1.InterfaceC5563g.a.f66767b
            r13.G()
            r22 = r4
            boolean r4 = r13.f86139S
            if (r4 == 0) goto L117
            r13.H(r15)
            goto L11a
        L117:
            r13.r()
        L11a:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r10, r4, r13)
            o1.g$a$e r10 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r10, r13)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r22)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r13, r5, r2)
            o1.g$a$a r5 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r13, r5)
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r11, r3, r13)
            r11 = 1065353216(0x3f800000, float:1.0)
            O0.i r22 = S.C2062f1.d(r12, r11)
            java.util.WeakHashMap<android.view.View, S.w1> r20 = S.w1.f18866x
            S.w1 r11 = S.w1.a.c(r13)
            S.b r11 = r11.f18873g
            S.m0 r11 = S.x1.b(r11, r13)
            float r26 = r11.a()
            r24 = 0
            r25 = 0
            r23 = 0
            r27 = 7
            O0.i r11 = S.O0.j(r22, r23, r24, r25, r26, r27)
            S.e$l r1 = S.C2057e.f18733c
            O0.e$a r0 = O0.c.a.f14350m
            r6 = 0
            S.z r7 = S.C2099x.a(r1, r0, r13, r6)
            r22 = r7
            long r6 = r13.f86140T
            int r6 = java.lang.Long.hashCode(r6)
            z0.J0 r7 = r13.T()
            O0.i r11 = O0.h.c(r11, r13)
            r13.G()
            boolean r8 = r13.f86139S
            if (r8 == 0) goto L17f
            r13.H(r15)
        L17c:
            r8 = r22
            goto L183
        L17f:
            r13.r()
            goto L17c
        L183:
            p506z0.H1.c(r8, r4, r13)
            p506z0.H1.c(r7, r10, r13)
            J3.C1366x.f(r6, r13, r2, r13, r5)
            p506z0.H1.c(r11, r3, r13)
            Ba.C r6 = Ba.C.f988a
            r7 = 16
            float r7 = (float) r7
            S.T0 r8 = new S.T0
            r8.<init>(r7, r7, r7, r7)
            z0.E1 r7 = Rb.n.f17008c
            java.lang.Object r7 = r13.y(r7)
            bc.l r7 = (p036bc.l) r7
            float r7 = r7.f35834t
            O0.i r7 = S.C2062f1.n(r12, r7)
            r11 = 2132019064(0x7f140778, float:1.9676452E38)
            java.lang.String r11 = O1.q.s(r13, r11)
            r19 = r10
            b1.d r10 = p350r0.a.a()
            r22 = 458752(0x70000, float:6.42848E-40)
            r22 = r14 & r22
            r23 = 1572912(0x180030, float:2.204119E-39)
            r22 = r22 | r23
            r23 = r15
            r15 = 16
            r9 = r11
            r11 = 0
            r40 = r3
            r42 = r12
            r41 = r14
            r45 = r19
            r14 = r22
            r44 = r23
            r3 = 1065353216(0x3f800000, float:1.0)
            r12 = r56
            r6.f(r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r10 = r13
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            r15 = 2139095039(0x7f7fffff, float:3.4028235E38)
            java.lang.String r6 = "invalid weight; must be greater than zero"
            r7 = 0
            if (r55 == 0) goto L226
            r0 = 1301807011(0x4d97ffa3, float:3.1876413E8)
            r10.P(r0)
            double r0 = (double) r3
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 <= 0) goto L1ee
            goto L1f1
        L1ee:
            T.a.a(r6)
        L1f1:
            S.x0 r0 = new S.x0
            int r1 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            if (r1 <= 0) goto L1f9
        L1f7:
            r1 = 1
            goto L1fb
        L1f9:
            r15 = r3
            goto L1f7
        L1fb:
            r0.<init>(r15, r1)
            O0.i r0 = S.C2062f1.e(r0, r3)
            r9 = r41
            int r1 = r9 >> 27
            r1 = r1 & 14
            r11 = r60
            c(r1, r0, r11, r10)
            r14 = 0
            r10.Y(r14)
            r6 = r52
            r7 = r58
            r13 = r14
            r1 = r40
            r23 = r44
            r0 = r45
            r46 = 3
            r47 = 2
            r40 = r4
            r4 = r42
            goto L4b7
        L226:
            r11 = r60
            r16 = r7
            r9 = r41
            r14 = 0
            r7 = 1302145190(0x4d9d28a6, float:3.2958586E8)
            r10.P(r7)
            double r7 = (double) r3
            int r7 = (r7 > r16 ? 1 : (r7 == r16 ? 0 : -1))
            if (r7 <= 0) goto L239
            goto L23c
        L239:
            T.a.a(r6)
        L23c:
            S.x0 r6 = new S.x0
            int r7 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            if (r7 <= 0) goto L244
        L242:
            r7 = 1
            goto L246
        L244:
            r15 = r3
            goto L242
        L246:
            r6.<init>(r15, r7)
            K.p1 r8 = K.i1.b(r10)
            O0.i r6 = K.i1.c(r6, r8, r7, r7)
            r7 = 2131166147(0x7f0703c3, float:1.7946531E38)
            float r7 = E1.M.f(r10, r7)
            r8 = 0
            r15 = 2
            O0.i r6 = S.O0.h(r6, r7, r8, r15)
            S.z r0 = S.C2099x.a(r1, r0, r10, r14)
            long r7 = r10.f86140T
            int r1 = java.lang.Long.hashCode(r7)
            z0.J0 r7 = r10.T()
            O0.i r6 = O0.h.c(r6, r10)
            r10.G()
            boolean r8 = r10.f86139S
            if (r8 == 0) goto L27d
            r8 = r44
            r10.H(r8)
            goto L282
        L27d:
            r8 = r44
            r10.r()
        L282:
            p506z0.H1.c(r0, r4, r10)
            r0 = r45
            p506z0.H1.c(r7, r0, r10)
            J3.C1366x.f(r1, r10, r2, r10, r5)
            r1 = r40
            p506z0.H1.c(r6, r1, r10)
            r6 = 2132017577(0x7f1401a9, float:1.9673436E38)
            java.lang.String r6 = O1.q.s(r10, r6)
            bc.g r7 = E0.x.n(r10)
            g8.a r7 = r7.f35699b
            z1.X r34 = r7.d(r10)
            bc.a r7 = E0.x.m(r10)
            long r14 = r7.f35667z
            r7 = r42
            O0.i r22 = S.C2062f1.e(r7, r3)
            float r26 = p057cb.C3178o.f37091a
            r24 = 0
            r25 = 0
            r23 = 0
            r27 = 7
            O0.i r17 = S.O0.j(r22, r23, r24, r25, r26, r27)
            r33 = 0
            r36 = 48
            r18 = 0
            r20 = 0
            r43 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r37 = 0
            r38 = 131064(0x1fff8, float:1.8366E-40)
            r49 = r14
            r15 = r17
            r16 = r49
            r14 = r6
            r35 = r10
            r6 = r43
            r10 = 2
            p446w0.S5.b(r14, r15, r16, r18, r20, r21, r22, r23, r25, r26, r27, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38)
            r14 = r35
            bc.a r15 = E0.x.m(r14)
            r40 = r4
            long r3 = r15.f35620G
            r15 = 2131165680(0x7f0701f0, float:1.7945584E38)
            float r13 = E1.M.f(r14, r15)
            O0.i r13 = S.C2062f1.f(r7, r13)
            r20 = 2
            r16 = r15
            r15 = 0
            r19 = 0
            r49 = r3
            r3 = r16
            r16 = r49
            r18 = r14
            r14 = r13
            p446w0.C1.a(r14, r15, r16, r18, r19, r20)
            r13 = r18
            r4 = 2132019877(0x7f140aa5, float:1.9678101E38)
            java.lang.String r4 = O1.q.s(r13, r4)
            r17 = 1
            r14 = r51 ^ 1
            r15 = 860098456(0x33440f98, float:4.564899E-8)
            r13.P(r15)
            r15 = 3670016(0x380000, float:5.142788E-39)
            r15 = r15 & r9
            r3 = 1048576(0x100000, float:1.469368E-39)
            if (r15 != r3) goto L334
            r16 = 1
            goto L336
        L334:
            r16 = r6
        L336:
            java.lang.Object r3 = r13.A()
            if (r16 != 0) goto L344
            if (r3 != r12) goto L33f
            goto L344
        L33f:
            r16 = r15
            r15 = r57
            goto L350
        L344:
            Ba.O r3 = new Ba.O
            r16 = r15
            r15 = r57
            r3.<init>(r15, r10)
            r13.t(r3)
        L350:
            oi.a r3 = (p308oi.a) r3
            r13.Y(r6)
            b(r4, r14, r3, r13, r6)
            bc.a r3 = E0.x.m(r13)
            long r3 = r3.f35620G
            r14 = 2131165680(0x7f0701f0, float:1.7945584E38)
            float r10 = E1.M.f(r13, r14)
            O0.i r14 = S.C2062f1.f(r7, r10)
            r20 = 2
            r15 = 0
            r19 = 0
            r49 = r3
            r4 = r16
            r16 = r49
            r3 = r57
            r18 = r13
            p446w0.C1.a(r14, r15, r16, r18, r19, r20)
            r10 = r18
            r13 = 2132019879(0x7f140aa7, float:1.9678105E38)
            java.lang.String r13 = O1.q.s(r10, r13)
            r14 = 860114327(0x33444d97, float:4.5705374E-8)
            r10.P(r14)
            r14 = 1048576(0x100000, float:1.469368E-39)
            if (r4 != r14) goto L390
            r4 = 1
            goto L391
        L390:
            r4 = r6
        L391:
            java.lang.Object r14 = r10.A()
            if (r4 != 0) goto L39c
            if (r14 != r12) goto L39a
            goto L39c
        L39a:
            r4 = 3
            goto L3a5
        L39c:
            Ba.P r14 = new Ba.P
            r4 = 3
            r14.<init>(r3, r4)
            r10.t(r14)
        L3a5:
            oi.a r14 = (p308oi.a) r14
            r10.Y(r6)
            int r15 = r9 << 3
            r15 = r15 & 112(0x70, float:1.57E-43)
            r46 = r4
            r4 = r51
            b(r13, r4, r14, r10, r15)
            bc.a r13 = E0.x.m(r10)
            long r13 = r13.f35620G
            r15 = 2131165680(0x7f0701f0, float:1.7945584E38)
            float r6 = E1.M.f(r10, r15)
            O0.i r6 = S.C2062f1.f(r7, r6)
            r20 = 2
            r15 = 0
            r19 = 0
            r18 = r10
            r16 = r13
            r14 = r6
            p446w0.C1.a(r14, r15, r16, r18, r19, r20)
            r6 = 2132017573(0x7f1401a5, float:1.9673428E38)
            java.lang.String r6 = O1.q.s(r10, r6)
            java.util.Locale r13 = java.util.Locale.ROOT
            java.lang.String r14 = r6.toUpperCase(r13)
            java.lang.String r6 = "toUpperCase(...)"
            kotlin.jvm.internal.l.f(r14, r6)
            bc.g r6 = E0.x.n(r10)
            g8.a r6 = r6.f35716t
            z1.X r34 = r6.d(r10)
            bc.a r6 = E0.x.m(r10)
            long r3 = r6.f35614A
            r6 = 1065353216(0x3f800000, float:1.0)
            O0.i r15 = S.C2062f1.e(r7, r6)
            float r17 = p057cb.C3178o.f37092b
            r18 = 0
            r19 = 0
            r16 = 0
            r20 = 13
            O0.i r15 = S.O0.j(r15, r16, r17, r18, r19, r20)
            r33 = 0
            r36 = 48
            r18 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r37 = 0
            r38 = 131064(0x1fff8, float:1.8366E-40)
            r16 = r3
            r35 = r10
            p446w0.S5.b(r14, r15, r16, r18, r20, r21, r22, r23, r25, r26, r27, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38)
            r3 = 2132017575(0x7f1401a7, float:1.9673432E38)
            java.lang.String r6 = O1.q.s(r10, r3)
            r3 = 2132017574(0x7f1401a6, float:1.967343E38)
            java.lang.String r3 = O1.q.s(r10, r3)
            r4 = r9 & 896(0x380, float:1.256E-42)
            int r13 = r9 >> 15
            r13 = r13 & 7168(0x1c00, float:1.0045E-41)
            r4 = r4 | r13
            r11 = r4
            r4 = r7
            r23 = r8
            r13 = 0
            r16 = 2
            r8 = r53
            r7 = r3
            r3 = r9
            r9 = r59
            d(r6, r7, r8, r9, r10, r11)
            bc.a r6 = E0.x.m(r10)
            long r6 = r6.f35620G
            r14 = 2131165680(0x7f0701f0, float:1.7945584E38)
            float r8 = E1.M.f(r10, r14)
            O0.i r14 = S.C2062f1.f(r4, r8)
            r20 = 2
            r15 = 0
            r19 = 0
            r18 = r10
            r47 = r16
            r16 = r6
            p446w0.C1.a(r14, r15, r16, r18, r19, r20)
            int r6 = r3 >> 3
            r6 = r6 & 14
            int r3 = r3 >> 18
            r3 = r3 & 112(0x70, float:1.57E-43)
            r3 = r3 | r6
            r6 = r52
            r7 = r58
            a(r6, r7, r10, r3)
            bc.a r3 = E0.x.m(r10)
            long r8 = r3.f35620G
            r14 = 2131165680(0x7f0701f0, float:1.7945584E38)
            float r3 = E1.M.f(r10, r14)
            O0.i r14 = S.C2062f1.f(r4, r3)
            r20 = 2
            r15 = 0
            r19 = 0
            r16 = r8
            r18 = r10
            p446w0.C1.a(r14, r15, r16, r18, r19, r20)
            r3 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r8 = E1.M.f(r10, r3)
            O0.i r3 = S.C2062f1.f(r4, r8)
            E1.M.c(r3, r10)
            r3 = 1
            r10.Y(r3)
            r10.Y(r13)
        L4b7:
            r3 = 2132019079(0x7f140787, float:1.9676483E38)
            java.lang.String r3 = O1.q.s(r10, r3)
            bc.a r8 = E0.x.m(r10)
            long r8 = r8.f35623J
            bc.g r11 = E0.x.n(r10)
            g8.a r14 = r11.l
            bc.a r11 = E0.x.m(r10)
            r15 = r14
            long r13 = r11.l
            r11 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r11 = E1.M.f(r10, r11)
            O0.i r11 = S.O0.f(r4, r11)
            r16 = r3
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r11 = S.C2062f1.e(r11, r3)
            int r3 = r39 << 3
            r17 = r3 & 112(0x70, float:1.57E-43)
            r18 = r10
            r3 = r12
            r49 = r8
            r8 = r11
            r10 = r13
            r12 = r49
            r9 = 0
            r14 = r15
            r15 = 0
            r35 = r18
            r18 = 136(0x88, float:1.9E-43)
            r7 = r61
            r19 = r1
            r6 = r16
            r48 = r23
            r16 = r35
            r1 = r47
            Sb.C2293u1.a(r6, r7, r8, r9, r10, r12, r14, r15, r16, r17, r18)
            r10 = r16
            r7 = 1
            r10.Y(r7)
            r6 = -954985440(0xffffffffc7141420, float:-37908.125)
            r10.P(r6)
            if (r54 == 0) goto L59b
            r6 = 1065353216(0x3f800000, float:1.0)
            O0.i r4 = S.C2062f1.d(r4, r6)
            r6 = 2131100746(0x7f06044a, float:1.7813882E38)
            long r6 = p411u1.a.a(r10, r6)
            V0.a0$a r8 = V0.a0.f23213a
            O0.i r11 = K.C1565w.b(r4, r6, r8)
            r4 = -954978497(0xffffffffc7142f3f, float:-37935.246)
            r10.P(r4)
            java.lang.Object r4 = r10.A()
            if (r4 != r3) goto L53c
            L0.p r4 = new L0.p
            r4.<init>(r1)
            r10.t(r4)
        L53c:
            r15 = r4
            oi.a r15 = (p308oi.a) r15
            r6 = 0
            r10.Y(r6)
            r13 = 0
            r14 = 0
            r12 = 0
            r16 = 14
            O0.i r1 = K.U.c(r11, r12, r13, r14, r15, r16)
            O0.e r3 = O0.c.a.f14343e
            m1.a0 r3 = S.C2076l.d(r3, r6)
            long r6 = r10.f86140T
            int r4 = java.lang.Long.hashCode(r6)
            z0.J0 r6 = r10.T()
            O0.i r1 = O0.h.c(r1, r10)
            r10.G()
            boolean r7 = r10.f86139S
            if (r7 == 0) goto L56f
            r8 = r48
            r10.H(r8)
        L56c:
            r7 = r40
            goto L573
        L56f:
            r10.r()
            goto L56c
        L573:
            p506z0.H1.c(r3, r7, r10)
            p506z0.H1.c(r6, r0, r10)
            J3.C1366x.f(r4, r10, r2, r10, r5)
            r0 = r19
            p506z0.H1.c(r1, r0, r10)
            long r15 = V0.C2558y.f23307e
            r20 = 0
            r21 = 0
            r14 = 0
            r17 = 0
            r18 = 0
            r23 = 48
            r24 = 61
            r22 = r10
            p446w0.C6522w3.a(r14, r15, r17, r18, r20, r21, r22, r23, r24)
            r7 = 1
            r10.Y(r7)
        L599:
            r6 = 0
            goto L59d
        L59b:
            r7 = 1
            goto L599
        L59d:
            r10.Y(r6)
            r10.Y(r7)
        L5a3:
            z0.S0 r13 = r10.a0()
            if (r13 == 0) goto L5c8
            cb.q0 r0 = new cb.q0
            r1 = r51
            r2 = r52
            r3 = r53
            r4 = r54
            r5 = r55
            r6 = r56
            r7 = r57
            r8 = r58
            r9 = r59
            r10 = r60
            r11 = r61
            r12 = r63
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13.f85921d = r0
        L5c8:
            return
    }
}
