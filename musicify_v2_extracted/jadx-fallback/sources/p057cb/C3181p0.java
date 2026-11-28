package p057cb;

/* JADX INFO: renamed from: cb.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3181p0 {
    public static final void a(java.lang.String r36, java.lang.String r37, p506z0.InterfaceC6988n r38, int r39) {
            r0 = r36
            r8 = r37
            r9 = r39
            r1 = 894198794(0x354c640a, float:7.61415E-7)
            r2 = r38
            z0.q r5 = r2.i(r1)
            boolean r1 = r5.O(r0)
            r2 = 2
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = r2
        L19:
            r1 = r1 | r9
            boolean r3 = r5.O(r8)
            if (r3 == 0) goto L23
            r3 = 32
            goto L25
        L23:
            r3 = 16
        L25:
            r1 = r1 | r3
            r3 = r1 & 19
            r4 = 18
            if (r3 != r4) goto L38
            boolean r3 = r5.j()
            if (r3 != 0) goto L33
            goto L38
        L33:
            r5.I()
            goto L1c9
        L38:
            O0.i$a r3 = O0.i.a.f14365a
            r4 = 2131166652(0x7f0705bc, float:1.7947555E38)
            float r4 = E1.M.f(r5, r4)
            O0.i r4 = S.C2062f1.n(r3, r4)
            a0.g r6 = p003a0.h.f28635a
            O0.i r4 = Kf.f.f(r4, r6)
            r7 = 2131100528(0x7f060370, float:1.781344E38)
            long r10 = p411u1.a.a(r5, r7)
            V0.y r7 = new V0.y
            r7.<init>(r10)
            r10 = 2131100529(0x7f060371, float:1.7813442E38)
            long r10 = p411u1.a.a(r5, r10)
            V0.y r12 = new V0.y
            r12.<init>(r10)
            V0.y[] r7 = new V0.C2558y[]{r7, r12}
            java.util.List r7 = p042bi.o.t(r7)
            r10 = 0
            r11 = 14
            V0.S r7 = V0.AbstractC2555v.a.g(r7, r10, r10, r11)
            r10 = 0
            r12 = 6
            O0.i r4 = K.C1565w.a(r4, r7, r10, r12)
            O0.e r7 = O0.c.a.f14343e
            r13 = 0
            m1.a0 r7 = S.C2076l.d(r7, r13)
            long r14 = r5.f86140T
            int r14 = java.lang.Long.hashCode(r14)
            z0.J0 r15 = r5.T()
            O0.i r4 = O0.h.c(r4, r5)
            o1.g$a r16 = p291o1.InterfaceC5563g.f66765I
            r16.getClass()
            o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
            r5.G()
            r16 = r11
            boolean r11 = r5.f86139S
            if (r11 == 0) goto La1
            r5.H(r10)
            goto La4
        La1:
            r5.r()
        La4:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r7, r10, r5)
            o1.g$a$e r7 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r15, r7, r5)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r14)
            o1.g$a$b r10 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r5, r7, r10)
            o1.g$a$a r7 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r5, r7)
            o1.g$a$d r7 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r7, r5)
            r10 = 1
            if (r0 == 0) goto Lf6
            int r4 = r0.length()
            if (r4 != 0) goto Lcb
            goto Lf6
        Lcb:
            r2 = 1881363694(0x702354ee, float:2.0219492E29)
            r5.P(r2)
            m1.k$a$a r2 = p252m1.InterfaceC5453k.a.f64979a
            r4 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.d(r3, r4)
            O0.i r3 = Kf.f.f(r3, r6)
            r1 = r1 & 14
            r4 = 1572912(0x180030, float:2.204119E-39)
            r6 = r1 | r4
            r1 = 0
            r4 = 0
            r7 = 4024(0xfb8, float:5.639E-42)
            r35 = r3
            r3 = r2
            r2 = r35
            Y5.r.b(r0, r1, r2, r3, r4, r5, r6, r7)
            r5.Y(r13)
            r1 = r10
            goto L1c6
        Lf6:
            r1 = 1881651405(0x7027b8cd, float:2.0762963E29)
            r5.P(r1)
            if (r8 == 0) goto L134
            java.lang.CharSequence r1 = Gj.A.k0(r8)
            java.lang.String r1 = r1.toString()
            if (r1 == 0) goto L134
            java.lang.String r3 = " "
            java.lang.String[] r3 = new java.lang.String[]{r3}
            java.util.List r1 = Gj.A.a0(r1, r3, r12)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r1 = r1.iterator()
        L11d:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L135
            java.lang.Object r4 = r1.next()
            r6 = r4
            java.lang.String r6 = (java.lang.String) r6
            int r6 = r6.length()
            if (r6 <= 0) goto L11d
            r3.add(r4)
            goto L11d
        L134:
            r3 = 0
        L135:
            if (r3 != 0) goto L139
            bi.x r3 = p042bi.x.f36258a
        L139:
            int r1 = r3.size()
            if (r1 < r2) goto L16b
            java.lang.Object r1 = r3.get(r13)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            char r1 = Gj.B.n0(r1)
            char r1 = java.lang.Character.toUpperCase(r1)
            java.lang.Object r2 = r3.get(r10)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            char r2 = Gj.B.n0(r2)
            char r2 = java.lang.Character.toUpperCase(r2)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            r3.append(r2)
            java.lang.String r1 = r3.toString()
            goto L186
        L16b:
            int r1 = r3.size()
            if (r1 != r10) goto L184
            java.lang.Object r1 = r3.get(r13)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            char r1 = Gj.B.n0(r1)
            char r1 = java.lang.Character.toUpperCase(r1)
            java.lang.String r1 = java.lang.String.valueOf(r1)
            goto L186
        L184:
            java.lang.String r1 = ""
        L186:
            z0.E1 r2 = Rb.n.f17010e
            java.lang.Object r2 = r5.y(r2)
            bc.g r2 = (p036bc.g) r2
            g8.a r2 = r2.f35699b
            z1.X r30 = r2.d(r5)
            r2 = r13
            long r12 = V0.C2558y.f23307e
            r29 = 0
            r32 = 384(0x180, float:5.38E-43)
            r11 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r33 = 0
            r34 = 131066(0x1fffa, float:1.83663E-40)
            r31 = r10
            r10 = r1
            r1 = r31
            r31 = r5
            p446w0.S5.b(r10, r11, r12, r14, r16, r17, r18, r19, r21, r22, r23, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            r5.Y(r2)
        L1c6:
            r5.Y(r1)
        L1c9:
            z0.S0 r1 = r5.a0()
            if (r1 == 0) goto L1d7
            Ta.b0 r2 = new Ta.b0
            r3 = 1
            r2.<init>(r9, r3, r0, r8)
            r1.f85921d = r2
        L1d7:
            return
    }

    public static final void b(java.lang.String r36, java.lang.String r37, p308oi.a<kotlin.Unit> r38, p308oi.a<kotlin.Unit> r39, p506z0.InterfaceC6988n r40, int r41) {
            r1 = r36
            r2 = r37
            r3 = r38
            r4 = r39
            java.lang.String r0 = "onAllowClick"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "onDismissClick"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = -1973582017(0xffffffff8a5d873f, float:-1.06662E-32)
            r5 = r40
            z0.q r10 = r5.i(r0)
            boolean r0 = r10.O(r1)
            if (r0 == 0) goto L23
            r0 = 4
            goto L24
        L23:
            r0 = 2
        L24:
            r0 = r41 | r0
            boolean r5 = r10.O(r2)
            if (r5 == 0) goto L2f
            r5 = 32
            goto L31
        L2f:
            r5 = 16
        L31:
            r0 = r0 | r5
            boolean r5 = r10.C(r3)
            if (r5 == 0) goto L3b
            r5 = 256(0x100, float:3.59E-43)
            goto L3d
        L3b:
            r5 = 128(0x80, float:1.8E-43)
        L3d:
            r0 = r0 | r5
            boolean r5 = r10.C(r4)
            if (r5 == 0) goto L47
            r5 = 2048(0x800, float:2.87E-42)
            goto L49
        L47:
            r5 = 1024(0x400, float:1.435E-42)
        L49:
            r0 = r0 | r5
            r5 = r0 & 1171(0x493, float:1.641E-42)
            r6 = 1170(0x492, float:1.64E-42)
            if (r5 != r6) goto L5c
            boolean r5 = r10.j()
            if (r5 != 0) goto L57
            goto L5c
        L57:
            r10.I()
            goto L3c9
        L5c:
            O0.i$a r14 = O0.i.a.f14365a
            r5 = 1065353216(0x3f800000, float:1.0)
            O0.i r6 = S.C2062f1.d(r14, r5)
            O0.e r7 = O0.c.a.f14339a
            r8 = 0
            m1.a0 r7 = S.C2076l.d(r7, r8)
            long r11 = r10.f86140T
            int r9 = java.lang.Long.hashCode(r11)
            z0.J0 r11 = r10.T()
            O0.i r6 = O0.h.c(r6, r10)
            o1.g$a r12 = p291o1.InterfaceC5563g.f66765I
            r12.getClass()
            o1.E$a r12 = p291o1.InterfaceC5563g.a.f66767b
            r10.G()
            boolean r15 = r10.f86139S
            if (r15 == 0) goto L8b
            r10.H(r12)
            goto L8e
        L8b:
            r10.r()
        L8e:
            o1.g$a$c r15 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r7, r15, r10)
            o1.g$a$e r7 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r11, r7, r10)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            o1.g$a$b r11 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r10, r9, r11)
            o1.g$a$a r9 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r10, r9)
            o1.g$a$d r13 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r6, r13, r10)
            O0.i r6 = S.C2062f1.d(r14, r5)
            r29 = r0
            S.e$l r0 = S.C2057e.f18733c
            O0.e$a r5 = O0.c.a.f14350m
            S.z r5 = S.C2099x.a(r0, r5, r10, r8)
            long r3 = r10.f86140T
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r10.T()
            O0.i r6 = O0.h.c(r6, r10)
            r10.G()
            boolean r8 = r10.f86139S
            if (r8 == 0) goto Ld2
            r10.H(r12)
            goto Ld5
        Ld2:
            r10.r()
        Ld5:
            p506z0.H1.c(r5, r15, r10)
            p506z0.H1.c(r4, r7, r10)
            J3.C1366x.f(r3, r10, r11, r10, r9)
            p506z0.H1.c(r6, r13, r10)
            r3 = 2131165414(0x7f0700e6, float:1.7945044E38)
            r4 = r15
            float r15 = E1.M.f(r10, r3)
            float r16 = E1.M.f(r10, r3)
            r17 = 0
            r18 = 0
            r19 = 12
            O0.i r5 = S.O0.j(r14, r15, r16, r17, r18, r19)
            r6 = r9
            H0.h r9 = p057cb.C3160f.f36979a
            int r8 = r29 >> 9
            r8 = r8 & 14
            r15 = 1572864(0x180000, float:2.204052E-39)
            r8 = r8 | r15
            r15 = r7
            r7 = 0
            r16 = r11
            r11 = r8
            r8 = 0
            r17 = r6
            r6 = 0
            r18 = r12
            r12 = 60
            r30 = r4
            r31 = r15
            r32 = r16
            r33 = r17
            r3 = r18
            r15 = 1065353216(0x3f800000, float:1.0)
            r4 = r39
            p446w0.N1.b(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            double r4 = (double) r15
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 <= 0) goto L127
            goto L12c
        L127:
            java.lang.String r4 = "invalid weight; must be greater than zero"
            T.a.a(r4)
        L12c:
            S.x0 r4 = new S.x0
            r5 = 1
            r4.<init>(r15, r5)
            O0.i r4 = S.C2062f1.e(r4, r15)
            K.p1 r6 = K.i1.b(r10)
            O0.i r4 = K.i1.c(r4, r6, r5, r5)
            r6 = 2131166147(0x7f0703c3, float:1.7946531E38)
            float r6 = E1.M.f(r10, r6)
            r7 = 0
            r8 = 2
            O0.i r4 = S.O0.h(r4, r6, r7, r8)
            O0.e$a r6 = O0.c.a.f14351n
            r7 = 48
            S.z r0 = S.C2099x.a(r0, r6, r10, r7)
            long r6 = r10.f86140T
            int r6 = java.lang.Long.hashCode(r6)
            z0.J0 r7 = r10.T()
            O0.i r4 = O0.h.c(r4, r10)
            r10.G()
            boolean r8 = r10.f86139S
            if (r8 == 0) goto L16e
            r10.H(r3)
        L16b:
            r3 = r30
            goto L172
        L16e:
            r10.r()
            goto L16b
        L172:
            p506z0.H1.c(r0, r3, r10)
            r0 = r31
            p506z0.H1.c(r7, r0, r10)
            r0 = r32
            r3 = r33
            J3.C1366x.f(r6, r10, r0, r10, r3)
            p506z0.H1.c(r4, r13, r10)
            r0 = r29 & 126(0x7e, float:1.77E-43)
            a(r1, r2, r10, r0)
            r0 = 2132019876(0x7f140aa4, float:1.96781E38)
            java.lang.String r4 = O1.q.s(r10, r0)
            bc.g r0 = E0.x.n(r10)
            g8.a r0 = r0.f35699b
            z1.X r24 = r0.d(r10)
            bc.a r0 = E0.x.m(r10)
            long r6 = r0.f35667z
            O0.i r16 = S.C2062f1.e(r14, r15)
            r0 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r18 = E1.M.f(r10, r0)
            r19 = 0
            r20 = 0
            r17 = 0
            r21 = 13
            O0.i r0 = S.O0.j(r16, r17, r18, r19, r20, r21)
            K1.h r3 = new K1.h
            r8 = 3
            r3.<init>(r8)
            r23 = 0
            r26 = 0
            r11 = r8
            r8 = 0
            r25 = r10
            r10 = 0
            r12 = r11
            r11 = 0
            r13 = r12
            r12 = 0
            r17 = r13
            r16 = r14
            r13 = 0
            r20 = r15
            r15 = 0
            r19 = r17
            r17 = 0
            r21 = r19
            r19 = 0
            r22 = r20
            r20 = 0
            r27 = r21
            r21 = 0
            r28 = r22
            r22 = 0
            r30 = r27
            r27 = 0
            r31 = r28
            r28 = 130040(0x1fbf8, float:1.82225E-40)
            r5 = r0
            r0 = r16
            r16 = r3
            r3 = r31
            p446w0.S5.b(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r10 = r25
            r4 = 2132019874(0x7f140aa2, float:1.9678095E38)
            java.lang.String r4 = O1.q.s(r10, r4)
            bc.g r5 = E0.x.n(r10)
            g8.a r5 = r5.f35707j
            z1.X r24 = r5.d(r10)
            bc.a r5 = E0.x.m(r10)
            long r6 = r5.f35667z
            O0.i r11 = S.C2062f1.e(r0, r3)
            float r13 = p057cb.C3176n.f37078a
            float r15 = p057cb.C3176n.f37079b
            r12 = 0
            r14 = 0
            r16 = 5
            O0.i r5 = S.O0.j(r11, r12, r13, r14, r15, r16)
            r31 = r15
            r23 = 0
            r26 = 48
            r8 = 0
            r25 = r10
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
            r28 = 131064(0x1fff8, float:1.8366E-40)
            p446w0.S5.b(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r10 = r25
            r4 = 2132019873(0x7f140aa1, float:1.9678093E38)
            java.lang.String r4 = O1.q.s(r10, r4)
            bc.g r5 = E0.x.n(r10)
            g8.a r5 = r5.f35716t
            z1.X r24 = r5.d(r10)
            bc.a r5 = E0.x.m(r10)
            long r6 = r5.f35614A
            O0.i r11 = S.C2062f1.e(r0, r3)
            float r15 = p057cb.C3176n.f37080c
            r13 = 0
            r14 = 0
            r12 = 0
            r16 = 7
            O0.i r5 = S.O0.j(r11, r12, r13, r14, r15, r16)
            r23 = 0
            r26 = 48
            r8 = 0
            r25 = r10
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
            r28 = 131064(0x1fff8, float:1.8366E-40)
            p446w0.S5.b(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r10 = r25
            r4 = 2132019875(0x7f140aa3, float:1.9678097E38)
            java.lang.String r4 = O1.q.s(r10, r4)
            bc.g r5 = E0.x.n(r10)
            g8.a r5 = r5.f35707j
            z1.X r24 = r5.d(r10)
            bc.a r5 = E0.x.m(r10)
            long r6 = r5.f35667z
            O0.i r14 = S.C2062f1.e(r0, r3)
            r16 = 0
            r17 = 0
            r15 = 0
            r19 = 7
            r18 = r31
            O0.i r5 = S.O0.j(r14, r15, r16, r17, r18, r19)
            r23 = 0
            r26 = 48
            r8 = 0
            r25 = r10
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
            r28 = 131064(0x1fff8, float:1.8366E-40)
            p446w0.S5.b(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r10 = r25
            r4 = 2132017574(0x7f1401a6, float:1.967343E38)
            java.lang.String r4 = O1.q.s(r10, r4)
            bc.g r5 = E0.x.n(r10)
            g8.a r5 = r5.f35716t
            z1.X r24 = r5.d(r10)
            bc.a r5 = E0.x.m(r10)
            long r6 = r5.f35614A
            O0.i r5 = S.C2062f1.e(r0, r3)
            r23 = 0
            r26 = 48
            r8 = 0
            r25 = r10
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
            r28 = 131064(0x1fff8, float:1.8366E-40)
            p446w0.S5.b(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r10 = r25
            r4 = 2132019872(0x7f140aa0, float:1.9678091E38)
            java.lang.String r4 = O1.q.s(r10, r4)
            bc.g r5 = E0.x.n(r10)
            g8.a r5 = r5.f35720y
            z1.X r24 = r5.d(r10)
            r5 = 2131100716(0x7f06042c, float:1.7813821E38)
            long r6 = p411u1.a.a(r10, r5)
            O0.i r11 = S.C2062f1.e(r0, r3)
            r5 = 2131165647(0x7f0701cf, float:1.7945517E38)
            float r13 = E1.M.f(r10, r5)
            r14 = 0
            r15 = 0
            r12 = 0
            r16 = 13
            O0.i r5 = S.O0.j(r11, r12, r13, r14, r15, r16)
            r23 = 0
            r26 = 0
            r8 = 0
            r25 = r10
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
            r28 = 131064(0x1fff8, float:1.8366E-40)
            p446w0.S5.b(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r10 = r25
            r4 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r5 = E1.M.f(r10, r4)
            O0.i r4 = S.C2062f1.f(r0, r5)
            E1.M.c(r4, r10)
            r4 = 1
            r10.Y(r4)
            r5 = 2132018468(0x7f140524, float:1.9675244E38)
            java.lang.String r5 = O1.q.s(r10, r5)
            bc.a r6 = E0.x.m(r10)
            long r6 = r6.f35623J
            bc.g r8 = E0.x.n(r10)
            g8.a r11 = r8.l
            bc.a r8 = E0.x.m(r10)
            long r8 = r8.l
            r12 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r12 = E1.M.f(r10, r12)
            O0.i r0 = S.O0.f(r0, r12)
            O0.i r0 = S.C2062f1.e(r0, r3)
            int r3 = r29 >> 3
            r14 = r3 & 112(0x70, float:1.57E-43)
            r25 = r10
            r34 = r8
            r9 = r6
            r7 = r34
            r6 = 0
            r12 = 0
            r15 = 136(0x88, float:1.9E-43)
            r3 = r5
            r13 = r25
            r5 = r0
            r0 = r4
            r4 = r38
            Sb.C2293u1.a(r3, r4, r5, r6, r7, r9, r11, r12, r13, r14, r15)
            r10 = r13
            r10.Y(r0)
            r10.Y(r0)
        L3c9:
            z0.S0 r6 = r10.a0()
            if (r6 == 0) goto L3dc
            cb.o0 r0 = new cb.o0
            r3 = r38
            r4 = r39
            r5 = r41
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L3dc:
            return
    }
}
