package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class X implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F7.C1124c f44533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library2.C3643a f44534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I.A0 f44535c;

    public X(F7.C1124c r1, I.A0 r2, com.apple.android.music.library2.C3643a r3) {
            r0 = this;
            r0.<init>()
            r0.f44533a = r1
            r0.f44534b = r3
            r0.f44535c = r2
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.A r55, p506z0.InterfaceC6988n r56, java.lang.Integer r57) {
            r54 = this;
            r0 = r54
            r1 = r55
            S.A r1 = (S.A) r1
            r9 = r56
            z0.n r9 = (p506z0.InterfaceC6988n) r9
            r2 = r57
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "$this$Card"
            kotlin.jvm.internal.l.g(r1, r3)
            r1 = r2 & 17
            r2 = 16
            if (r1 != r2) goto L29
            boolean r1 = r9.j()
            if (r1 != 0) goto L24
            goto L29
        L24:
            r9.I()
            goto L40e
        L29:
            O0.i$a r1 = O0.i.a.f14365a
            r12 = 2131166635(0x7f0705ab, float:1.794752E38)
            float r2 = E1.M.f(r9, r12)
            r13 = 0
            r3 = 2
            O0.i r2 = S.O0.h(r1, r2, r13, r3)
            S.e$l r14 = S.C2057e.f18733c
            O0.e$a r15 = O0.c.a.f14350m
            r3 = 0
            S.z r4 = S.C2099x.a(r14, r15, r9, r3)
            long r5 = r9.m()
            int r5 = java.lang.Long.hashCode(r5)
            z0.J0 r6 = r9.q()
            O0.i r2 = O0.h.c(r2, r9)
            o1.g$a r7 = p291o1.InterfaceC5563g.f66765I
            r7.getClass()
            o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r8 = r9.k()
            r10 = 0
            if (r8 == 0) goto L41b
            r9.G()
            boolean r8 = r9.g()
            if (r8 == 0) goto L6c
            r9.H(r7)
            goto L6f
        L6c:
            r9.r()
        L6f:
            o1.g$a$c r8 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r4, r8, r9)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r6, r4, r9)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r9, r5, r6)
            o1.g$a$a r5 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r9, r5)
            o1.g$a$d r11 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r11, r9)
            r2 = 3
            O0.i r13 = S.C2062f1.v(r1, r10, r2)
            r2 = 1065353216(0x3f800000, float:1.0)
            O0.i r13 = S.C2062f1.e(r13, r2)
            S.e$k r10 = S.C2057e.f18731a
            O0.e$b r12 = O0.c.a.f14348j
            S.a1 r10 = S.Y0.a(r10, r12, r9, r3)
            long r17 = r9.m()
            int r12 = java.lang.Long.hashCode(r17)
            z0.J0 r3 = r9.q()
            O0.i r13 = O0.h.c(r13, r9)
            z0.c r18 = r9.k()
            if (r18 == 0) goto L416
            r9.G()
            boolean r18 = r9.g()
            if (r18 == 0) goto Lc2
            r9.H(r7)
            goto Lc5
        Lc2:
            r9.r()
        Lc5:
            p506z0.H1.c(r10, r8, r9)
            p506z0.H1.c(r3, r4, r9)
            F9.k.e(r12, r9, r6, r9, r5)
            p506z0.H1.c(r13, r11, r9)
            double r12 = (double) r2
            r18 = 0
            int r3 = (r12 > r18 ? 1 : (r12 == r18 ? 0 : -1))
            if (r3 <= 0) goto Ld9
            goto Lde
        Ld9:
            java.lang.String r3 = "invalid weight; must be greater than zero"
            T.a.a(r3)
        Lde:
            S.x0 r3 = new S.x0
            r12 = 1
            r3.<init>(r2, r12)
            E1.M.c(r3, r9)
            r3 = 2131232311(0x7f080637, float:1.8080728E38)
            r10 = 6
            Z0.c r3 = p411u1.c.a(r3, r9, r10)
            r10 = 2131100658(0x7f0603f2, float:1.7813704E38)
            r18 = r3
            long r2 = p411u1.a.a(r9, r10)
            r10 = r8
            V0.r r8 = new V0.r
            r12 = 5
            r8.<init>(r2, r12)
            r12 = 2131166635(0x7f0705ab, float:1.794752E38)
            float r2 = E1.M.f(r9, r12)
            O0.i r2 = S.O0.f(r1, r2)
            r3 = 0
            r12 = 3
            O0.i r20 = S.C2062f1.w(r2, r3, r12)
            r2 = -264761859(0xfffffffff0380dfd, float:-2.2784861E29)
            r9.P(r2)
            F7.c r2 = r0.f44533a
            boolean r21 = r9.O(r2)
            java.lang.Object r3 = r9.A()
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            if (r21 != 0) goto L126
            if (r3 != r12) goto L12f
        L126:
            F5.j r3 = new F5.j
            r13 = 4
            r3.<init>(r2, r13)
            r9.t(r3)
        L12f:
            r24 = r3
            oi.a r24 = (p308oi.a) r24
            r9.J()
            r22 = 0
            r25 = 15
            r21 = 0
            r23 = 0
            O0.i r2 = K.U.c(r20, r21, r22, r23, r24, r25)
            r3 = r10
            r10 = 56
            r13 = r11
            r11 = 56
            r20 = r3
            java.lang.String r3 = ""
            r21 = r5
            r5 = 0
            r22 = r6
            r6 = 0
            r23 = r7
            r7 = 0
            r28 = r4
            r56 = r12
            r31 = r13
            r27 = r20
            r30 = r21
            r29 = r22
            r12 = r23
            r0 = 3
            r13 = 0
            r4 = r2
            r2 = r18
            K.A0.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r9.u()
            O0.i r2 = S.C2062f1.v(r1, r13, r0)
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r2 = S.C2062f1.e(r2, r3)
            r4 = 0
            S.z r5 = S.C2099x.a(r14, r15, r9, r4)
            long r6 = r9.m()
            int r6 = java.lang.Long.hashCode(r6)
            z0.J0 r7 = r9.q()
            O0.i r2 = O0.h.c(r2, r9)
            z0.c r8 = r9.k()
            if (r8 == 0) goto L411
            r9.G()
            boolean r8 = r9.g()
            if (r8 == 0) goto L1a2
            r9.H(r12)
        L19f:
            r8 = r27
            goto L1a6
        L1a2:
            r9.r()
            goto L19f
        L1a6:
            p506z0.H1.c(r5, r8, r9)
            r5 = r28
            p506z0.H1.c(r7, r5, r9)
            r7 = r29
            r10 = r30
            F9.k.e(r6, r9, r7, r9, r10)
            r6 = r31
            p506z0.H1.c(r2, r6, r9)
            r2 = r54
            com.apple.android.music.library2.a r11 = r2.f44534b
            java.lang.String r2 = r11.f44234a
            O0.e$a r15 = O0.c.a.f14351n
            r32 = r3
            S.e0 r3 = new S.e0
            r3.<init>(r15)
            r31 = r6
            z0.E1 r6 = Rb.n.f17010e
            java.lang.Object r17 = r9.y(r6)
            r4 = r17
            bc.g r4 = (p036bc.g) r4
            g8.a r4 = r4.f35713q
            z1.X r22 = r4.d(r9)
            z0.E1 r4 = Rb.n.f17009d
            java.lang.Object r4 = r9.y(r4)
            bc.a r4 = (p036bc.a) r4
            r57 = r14
            long r13 = r4.f35667z
            r28 = r5
            r4 = r13
            K1.h r14 = new K1.h
            r14.<init>(r0)
            r25 = 0
            r26 = 130040(0x1fbf8, float:1.82225E-40)
            r13 = r6
            r29 = r7
            r6 = 0
            r20 = r8
            r8 = 0
            r23 = r9
            r9 = 0
            r30 = r10
            r10 = 0
            r24 = r11
            r21 = r12
            r11 = 0
            r27 = r13
            r13 = 0
            r34 = r15
            r33 = 2131166635(0x7f0705ab, float:1.794752E38)
            r15 = 0
            r35 = 0
            r17 = 0
            r36 = 0
            r18 = 0
            r37 = 1
            r19 = 0
            r38 = r20
            r20 = 0
            r39 = r21
            r21 = 0
            r40 = r24
            r24 = 0
            r48 = r56
            r41 = r57
            r50 = r27
            r44 = r28
            r45 = r29
            r46 = r30
            r47 = r31
            r49 = r34
            r43 = r38
            r42 = r39
            r0 = r40
            r55 = 0
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r9 = r23
            r2 = -264734702(0xfffffffff0387812, float:-2.283616E29)
            r9.P(r2)
            java.lang.Float r2 = r0.f44235b
            if (r2 == 0) goto L31d
            float r3 = r2.floatValue()
            int r3 = (r3 > r55 ? 1 : (r3 == r55 ? 0 : -1))
            r4 = 2131100636(0x7f0603dc, float:1.781366E38)
            r5 = 2131099919(0x7f06010f, float:1.7812205E38)
            if (r3 <= 0) goto L2db
            r3 = 383218197(0x16d77215, float:3.480712E-25)
            r9.P(r3)
            r12 = 2131166635(0x7f0705ab, float:1.794752E38)
            float r3 = E1.M.f(r9, r12)
            O0.i r3 = S.O0.f(r1, r3)
            r13 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.e(r3, r13)
            z0.E1 r6 = Rb.n.f17011f
            java.lang.Object r6 = r9.y(r6)
            bc.f r6 = (p036bc.f) r6
            a0.g r6 = r6.f35681f
            O0.i r3 = Kf.f.f(r3, r6)
            long r5 = p411u1.a.a(r9, r5)
            r10 = r5
            long r6 = p411u1.a.a(r9, r4)
            r4 = 0
            float r4 = (float) r4
            r5 = -264714610(0xfffffffff038c68e, float:-2.2874112E29)
            r9.P(r5)
            boolean r5 = r9.O(r2)
            java.lang.Object r8 = r9.A()
            r13 = r48
            if (r5 != 0) goto L2a3
            if (r8 != r13) goto L2ac
        L2a3:
            Sb.w1 r8 = new Sb.w1
            r5 = 4
            r8.<init>(r2, r5)
            r9.t(r8)
        L2ac:
            r2 = r8
            oi.a r2 = (p308oi.a) r2
            r5 = -264710280(0xfffffffff038d778, float:-2.2882291E29)
            java.lang.Object r5 = A.b.c(r9, r5)
            if (r5 != r13) goto L2c1
            Fj.q r5 = new Fj.q
            r8 = 2
            r5.<init>(r8)
            r9.t(r5)
        L2c1:
            oi.l r5 = (p308oi.l) r5
            r9.J()
            r8 = 0
            r12 = 1769472(0x1b0000, float:2.479558E-39)
            r51 = r9
            r9 = r4
            r52 = r10
            r10 = r5
            r11 = r51
            r4 = r52
            p446w0.C6522w3.c(r2, r3, r4, r6, r8, r9, r10, r11, r12)
            r9 = r11
            r9.J()
            goto L31f
        L2db:
            r13 = r48
            r2 = 384032784(0x16e3e010, float:3.6815231E-25)
            r9.P(r2)
            r12 = 2131166635(0x7f0705ab, float:1.794752E38)
            float r2 = E1.M.f(r9, r12)
            O0.i r2 = S.O0.f(r1, r2)
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r2 = S.C2062f1.e(r2, r3)
            z0.E1 r3 = Rb.n.f17011f
            java.lang.Object r3 = r9.y(r3)
            bc.f r3 = (p036bc.f) r3
            a0.g r3 = r3.f35681f
            O0.i r2 = Kf.f.f(r2, r3)
            long r5 = p411u1.a.a(r9, r5)
            long r3 = p411u1.a.a(r9, r4)
            r7 = 0
            float r8 = (float) r7
            r7 = 0
            r10 = 24576(0x6000, float:3.4438E-41)
            r11 = 8
            r51 = r5
            r5 = r3
            r3 = r51
            p446w0.C6522w3.d(r2, r3, r5, r7, r8, r9, r10, r11)
            r9.J()
            goto L31f
        L31d:
            r13 = r48
        L31f:
            r9.J()
            r2 = -264683222(0xfffffffff039412a, float:-2.2933402E29)
            r9.P(r2)
            java.lang.String r2 = r0.f44236c
            if (r2 == 0) goto L405
            r3 = 0
            r12 = 3
            O0.i r0 = S.C2062f1.v(r1, r3, r12)
            r4 = 1065353216(0x3f800000, float:1.0)
            O0.i r0 = S.C2062f1.e(r0, r4)
            r4 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r4 = E1.M.f(r9, r4)
            r5 = r55
            r6 = 1
            O0.i r0 = S.O0.h(r0, r5, r4, r6)
            r4 = 48
            r5 = r41
            r6 = r49
            S.z r4 = S.C2099x.a(r5, r6, r9, r4)
            long r5 = r9.m()
            int r5 = java.lang.Long.hashCode(r5)
            z0.J0 r6 = r9.q()
            O0.i r0 = O0.h.c(r0, r9)
            z0.c r7 = r9.k()
            if (r7 == 0) goto L401
            r9.G()
            boolean r7 = r9.g()
            if (r7 == 0) goto L377
            r12 = r42
            r9.H(r12)
        L374:
            r8 = r43
            goto L37b
        L377:
            r9.r()
            goto L374
        L37b:
            p506z0.H1.c(r4, r8, r9)
            r4 = r44
            p506z0.H1.c(r6, r4, r9)
            r7 = r45
            r10 = r46
            F9.k.e(r5, r9, r7, r9, r10)
            r6 = r47
            p506z0.H1.c(r0, r6, r9)
            r12 = 3
            O0.i r14 = S.C2062f1.w(r1, r3, r12)
            r0 = -1920909135(0xffffffff8d8140b1, float:-7.965813E-31)
            r9.P(r0)
            r0 = r54
            I.A0 r0 = r0.f44535c
            boolean r1 = r9.O(r0)
            java.lang.Object r3 = r9.A()
            if (r1 != 0) goto L3aa
            if (r3 != r13) goto L3b3
        L3aa:
            N5.Y r3 = new N5.Y
            r1 = 2
            r3.<init>(r0, r1)
            r9.t(r3)
        L3b3:
            r18 = r3
            oi.a r18 = (p308oi.a) r18
            r9.J()
            r16 = 0
            r19 = 15
            r15 = 0
            r17 = 0
            O0.i r3 = K.U.c(r14, r15, r16, r17, r18, r19)
            r13 = r50
            java.lang.Object r0 = r9.y(r13)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.f35710n
            z1.X r22 = r0.d(r9)
            r0 = 2131099777(0x7f060081, float:1.7811917E38)
            long r4 = p411u1.a.a(r9, r0)
            r25 = 0
            r26 = 131064(0x1fff8, float:1.8366E-40)
            r6 = 0
            r8 = 0
            r23 = r9
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r24 = 0
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r9 = r23
            r9.u()
            goto L405
        L401:
            Nj.K.g()
            throw r3
        L405:
            r9.J()
            r9.u()
            r9.u()
        L40e:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L411:
            r3 = r13
            Nj.K.g()
            throw r3
        L416:
            r3 = 0
            Nj.K.g()
            throw r3
        L41b:
            r3 = r10
            Nj.K.g()
            throw r3
    }
}
