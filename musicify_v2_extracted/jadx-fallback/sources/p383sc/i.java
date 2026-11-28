package p383sc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f75612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p383sc.q f75613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f75614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f75615d;

    public i(java.lang.String r1, p383sc.q r2, java.lang.String r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.f75612a = r1
            r0.f75613b = r2
            r0.f75614c = r3
            r0.f75615d = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r55, java.lang.Integer r56) {
            r54 = this;
            r0 = r54
            r5 = r55
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            r1 = r56
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r1 = r1 & 3
            r2 = 2
            if (r1 != r2) goto L1f
            boolean r1 = r5.j()
            if (r1 != 0) goto L1a
            goto L1f
        L1a:
            r5.I()
            goto L30e
        L1f:
            O0.i$a r1 = O0.i.a.f14365a
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r6 = S.C2062f1.e(r1, r3)
            float r7 = p302oc.b.f67311G
            r9 = 0
            r11 = 4
            r8 = r7
            r10 = r7
            O0.i r4 = S.O0.j(r6, r7, r8, r9, r10, r11)
            O0.e$b r6 = O0.c.a.f14349k
            S.e$k r8 = S.C2057e.f18731a
            r9 = 48
            S.a1 r8 = S.Y0.a(r8, r6, r5, r9)
            long r10 = r5.m()
            int r10 = java.lang.Long.hashCode(r10)
            z0.J0 r11 = r5.q()
            O0.i r4 = O0.h.c(r4, r5)
            o1.g$a r12 = p291o1.InterfaceC5563g.f66765I
            r12.getClass()
            o1.E$a r12 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r13 = r5.k()
            r26 = 0
            if (r13 == 0) goto L321
            r5.G()
            boolean r13 = r5.g()
            if (r13 == 0) goto L67
            r5.H(r12)
            goto L6a
        L67:
            r5.r()
        L6a:
            o1.g$a$c r13 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r8, r13, r5)
            o1.g$a$e r8 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r11, r8, r5)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            o1.g$a$b r11 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r5, r10, r11)
            o1.g$a$a r10 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r5, r10)
            o1.g$a$d r14 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r14, r5)
            S.c1 r4 = S.C2053c1.f18727a
            float r15 = p302oc.b.f67334c
            float r2 = (float) r2
            float r7 = r7 * r2
            float r15 = r15 - r7
            float r2 = p302oc.b.f67312H
            float r7 = p302oc.b.f67306B
            float r2 = r2 + r7
            a0.g r2 = p003a0.h.a(r2)
            O0.i r2 = p383sc.y.i(r15, r2, r5)
            java.lang.String r7 = r0.f75612a
            r3 = 2131232650(0x7f08078a, float:1.8081415E38)
            p383sc.y.a(r7, r2, r3, r5, r9)
            r2 = 1
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r7 = r4.a(r1, r3, r2)
            O0.i r3 = S.C2062f1.f(r7, r15)
            S.e$l r7 = S.C2057e.f18733c
            O0.e$a r9 = O0.c.a.f14350m
            r15 = 0
            S.z r7 = S.C2099x.a(r7, r9, r5, r15)
            long r16 = r5.m()
            int r15 = java.lang.Long.hashCode(r16)
            z0.J0 r2 = r5.q()
            O0.i r3 = O0.h.c(r3, r5)
            z0.c r17 = r5.k()
            if (r17 == 0) goto L31d
            r5.G()
            boolean r17 = r5.g()
            if (r17 == 0) goto Lda
            r5.H(r12)
            goto Ldd
        Lda:
            r5.r()
        Ldd:
            p506z0.H1.c(r7, r13, r5)
            p506z0.H1.c(r2, r8, r5)
            F9.k.e(r15, r5, r11, r5, r10)
            p506z0.H1.c(r3, r14, r5)
            r55 = r1
            r3 = 1065353216(0x3f800000, float:1.0)
            double r1 = (double) r3
            r17 = 0
            int r1 = (r1 > r17 ? 1 : (r1 == r17 ? 0 : -1))
            if (r1 <= 0) goto Lf5
            goto Lfa
        Lf5:
            java.lang.String r1 = "invalid weight; must be greater than zero"
            T.a.a(r1)
        Lfa:
            S.x0 r1 = new S.x0
            r2 = 1
            r1.<init>(r3, r2)
            O0.i r15 = S.C2062f1.e(r1, r3)
            float r16 = p302oc.b.f67313I
            float r1 = p302oc.b.f67348r
            float r18 = r16 + r1
            r19 = 0
            r20 = 10
            r17 = 0
            O0.i r1 = S.O0.j(r15, r16, r17, r18, r19, r20)
            S.e$c r7 = S.C2057e.f18735e
            r15 = 6
            S.z r9 = S.C2099x.a(r7, r9, r5, r15)
            long r16 = r5.m()
            int r2 = java.lang.Long.hashCode(r16)
            z0.J0 r3 = r5.q()
            O0.i r1 = O0.h.c(r1, r5)
            z0.c r17 = r5.k()
            if (r17 == 0) goto L319
            r5.G()
            boolean r17 = r5.g()
            if (r17 == 0) goto L13e
            r5.H(r12)
            goto L141
        L13e:
            r5.r()
        L141:
            p506z0.H1.c(r9, r13, r5)
            p506z0.H1.c(r3, r8, r5)
            F9.k.e(r2, r5, r11, r5, r10)
            p506z0.H1.c(r1, r14, r5)
            sc.q r1 = r0.f75613b
            r2 = r4
            long r3 = r1.f75642a
            r27 = 4622663542519103488(0x4027000000000000, double:11.5)
            r21 = r5
            r9 = r6
            long r5 = O1.q.j(r27)
            r24 = 24960(0x6180, float:3.4976E-41)
            r25 = 241642(0x3afea, float:3.38613E-40)
            r17 = r1
            java.lang.String r1 = r0.f75614c
            r19 = r2
            r2 = 0
            r20 = r7
            r7 = 0
            r22 = r8
            r8 = 0
            r23 = r9
            r9 = 0
            r30 = r10
            r29 = r11
            r10 = 0
            r31 = r12
            r12 = 0
            r32 = r13
            r13 = 0
            r33 = r14
            r34 = r15
            r14 = 0
            r35 = 1065353216(0x3f800000, float:1.0)
            r16 = 2
            r36 = r17
            r17 = 0
            r37 = 1
            r18 = 1
            r38 = r19
            r19 = 0
            r39 = r20
            r20 = 0
            r40 = r22
            r22 = r21
            r21 = 0
            r41 = r23
            r23 = 24576(0x6000, float:3.4438E-41)
            r42 = r55
            r47 = r29
            r48 = r30
            r44 = r31
            r45 = r32
            r49 = r33
            r52 = r36
            r50 = r38
            r51 = r39
            r46 = r40
            r43 = r41
            p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r5 = r22
            r1 = 1945746925(0x73f9bded, float:3.9573183E31)
            r5.P(r1)
            java.lang.String r0 = r0.f75615d
            if (r0 == 0) goto L1cb
            boolean r1 = Gj.A.Q(r0)
            if (r1 == 0) goto L1ce
        L1cb:
            r53 = r52
            goto L201
        L1ce:
            long r1 = O1.q.j(r27)
            r23 = 24960(0x6180, float:3.4976E-41)
            r24 = 241642(0x3afea, float:3.38613E-40)
            r21 = r5
            r4 = r1
            r1 = 0
            r2 = r52
            long r6 = r2.f75643b
            r17 = r2
            r2 = r6
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 2
            r16 = 0
            r36 = r17
            r17 = 1
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 24576(0x6000, float:3.4438E-41)
            r53 = r36
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r5 = r21
        L201:
            r5.J()
            r5.u()
            r6 = r42
            r7 = 1065353216(0x3f800000, float:1.0)
            O0.i r0 = S.C2062f1.e(r6, r7)
            O0.e r1 = O0.c.a.f14339a
            r2 = 0
            m1.a0 r1 = S.C2076l.d(r1, r2)
            long r2 = r5.m()
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r5.q()
            O0.i r0 = O0.h.c(r0, r5)
            z0.c r4 = r5.k()
            if (r4 == 0) goto L315
            r5.G()
            boolean r4 = r5.g()
            if (r4 == 0) goto L23d
            r4 = r44
            r5.H(r4)
        L23a:
            r8 = r45
            goto L243
        L23d:
            r4 = r44
            r5.r()
            goto L23a
        L243:
            p506z0.H1.c(r1, r8, r5)
            r1 = r46
            p506z0.H1.c(r3, r1, r5)
            r3 = r47
            r9 = r48
            F9.k.e(r2, r5, r3, r5, r9)
            r2 = r49
            p506z0.H1.c(r0, r2, r5)
            S.q r0 = S.C2086q.f18836a
            O0.i r0 = r0.b()
            r10 = 2131232890(0x7f08087a, float:1.8081902E38)
            r11 = r53
            V0.y r12 = r11.f75646e
            r13 = 6
            p383sc.y.e(r10, r12, r0, r5, r13)
            O0.i r14 = S.C2062f1.e(r6, r7)
            float r16 = p302oc.b.f67316L
            r15 = 0
            r19 = 13
            r17 = 0
            r18 = 0
            O0.i r0 = S.O0.j(r14, r15, r16, r17, r18, r19)
            r10 = 54
            r12 = r43
            r13 = r51
            S.a1 r10 = S.Y0.a(r13, r12, r5, r10)
            long r12 = r5.m()
            int r12 = java.lang.Long.hashCode(r12)
            z0.J0 r13 = r5.q()
            O0.i r0 = O0.h.c(r0, r5)
            z0.c r14 = r5.k()
            if (r14 == 0) goto L311
            r5.G()
            boolean r14 = r5.g()
            if (r14 == 0) goto L2a6
            r5.H(r4)
            goto L2a9
        L2a6:
            r5.r()
        L2a9:
            p506z0.H1.c(r10, r8, r5)
            p506z0.H1.c(r13, r1, r5)
            F9.k.e(r12, r5, r3, r5, r9)
            p506z0.H1.c(r0, r2, r5)
            r8 = r50
            r9 = 1
            O0.i r0 = r8.a(r6, r7, r9)
            E1.M.c(r0, r5)
            float r10 = p302oc.b.f67314J
            O0.i r4 = S.C2062f1.n(r6, r10)
            long r2 = r11.f75643b
            r1 = 390(0x186, float:5.47E-43)
            r0 = 2131232273(0x7f080611, float:1.808065E38)
            p383sc.y.f(r0, r1, r2, r4, r5)
            O0.i r0 = r8.a(r6, r7, r9)
            E1.M.c(r0, r5)
            float r0 = p302oc.b.f67315K
            O0.i r4 = S.C2062f1.n(r6, r0)
            long r2 = r11.f75643b
            r1 = 390(0x186, float:5.47E-43)
            r0 = 2131232267(0x7f08060b, float:1.8080638E38)
            p383sc.y.f(r0, r1, r2, r4, r5)
            O0.i r0 = r8.a(r6, r7, r9)
            E1.M.c(r0, r5)
            O0.i r4 = S.C2062f1.n(r6, r10)
            long r2 = r11.f75643b
            r1 = 390(0x186, float:5.47E-43)
            r0 = 2131232263(0x7f080607, float:1.808063E38)
            p383sc.y.f(r0, r1, r2, r4, r5)
            O0.i r0 = r8.a(r6, r7, r9)
            E1.M.c(r0, r5)
            r5.u()
            r5.u()
            r5.u()
            r5.u()
        L30e:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L311:
            Nj.K.g()
            throw r26
        L315:
            Nj.K.g()
            throw r26
        L319:
            Nj.K.g()
            throw r26
        L31d:
            Nj.K.g()
            throw r26
        L321:
            Nj.K.g()
            throw r26
    }
}
