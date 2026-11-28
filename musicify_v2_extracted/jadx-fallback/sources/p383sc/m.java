package p383sc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class m implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f75633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f75634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f75635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p383sc.q f75636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f75637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f75638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.util.List<p383sc.k> f75639g;

    public m(java.lang.String r1, int r2, java.lang.String r3, p383sc.q r4, java.lang.String r5, java.lang.String r6, java.util.List<p383sc.k> r7) {
            r0 = this;
            r0.<init>()
            r0.f75633a = r1
            r0.f75634b = r2
            r0.f75635c = r3
            r0.f75636d = r4
            r0.f75637e = r5
            r0.f75638f = r6
            r0.f75639g = r7
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r59, java.lang.Integer r60) {
            r58 = this;
            r0 = r58
            r4 = r59
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            r1 = r60
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r1 = r1 & 3
            r2 = 2
            if (r1 != r2) goto L1f
            boolean r1 = r4.j()
            if (r1 != 0) goto L1a
            goto L1f
        L1a:
            r4.I()
            goto L3c2
        L1f:
            O0.i$a r5 = O0.i.a.f14365a
            r1 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.e(r5, r1)
            float r6 = p302oc.b.f67341j
            O0.i r3 = S.O0.f(r3, r6)
            O0.e$b r7 = O0.c.a.l
            S.e$k r11 = S.C2057e.f18731a
            r12 = 48
            S.a1 r7 = S.Y0.a(r11, r7, r4, r12)
            long r8 = r4.m()
            int r8 = java.lang.Long.hashCode(r8)
            z0.J0 r9 = r4.q()
            O0.i r3 = O0.h.c(r3, r4)
            o1.g$a r10 = p291o1.InterfaceC5563g.f66765I
            r10.getClass()
            o1.E$a r13 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r10 = r4.k()
            r26 = 0
            if (r10 == 0) goto L3d5
            r4.G()
            boolean r10 = r4.g()
            if (r10 == 0) goto L63
            r4.H(r13)
            goto L66
        L63:
            r4.r()
        L66:
            o1.g$a$c r14 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r7, r14, r4)
            o1.g$a$e r15 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r9, r15, r4)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r8)
            o1.g$a$b r8 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r4, r7, r8)
            o1.g$a$a r7 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r4, r7)
            o1.g$a$d r9 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r9, r4)
            float r3 = p302oc.b.f67323S
            float r10 = p302oc.b.a(r3)
            float r16 = p302oc.b.f67306B
            float r10 = r10 + r16
            a0.g r10 = p003a0.h.a(r10)
            O0.i r3 = p383sc.y.i(r3, r10, r4)
            java.lang.String r10 = r0.f75633a
            int r2 = r0.f75634b
            r60 = r11
            r11 = 0
            p383sc.y.a(r10, r3, r2, r4, r11)
            r2 = r7
            r7 = 0
            r10 = 14
            r3 = r8
            r8 = 0
            r16 = r9
            r9 = 0
            r11 = r3
            r3 = r2
            r2 = r11
            r11 = r16
            O0.i r7 = S.O0.j(r5, r6, r7, r8, r9, r10)
            double r8 = (double) r1
            r17 = 0
            int r8 = (r8 > r17 ? 1 : (r8 == r17 ? 0 : -1))
            if (r8 <= 0) goto Lb9
            goto Lbe
        Lb9:
            java.lang.String r8 = "invalid weight; must be greater than zero"
            T.a.a(r8)
        Lbe:
            S.x0 r8 = new S.x0
            r9 = 1
            r8.<init>(r1, r9)
            O0.i r7 = r7.d1(r8)
            S.e$b r8 = S.C2057e.f18734d
            O0.e$a r10 = O0.c.a.f14350m
            r9 = 6
            S.z r8 = S.C2099x.a(r8, r10, r4, r9)
            long r18 = r4.m()
            int r1 = java.lang.Long.hashCode(r18)
            z0.J0 r9 = r4.q()
            O0.i r7 = O0.h.c(r7, r4)
            z0.c r19 = r4.k()
            if (r19 == 0) goto L3d1
            r4.G()
            boolean r19 = r4.g()
            if (r19 == 0) goto Lf4
            r4.H(r13)
            goto Lf7
        Lf4:
            r4.r()
        Lf7:
            p506z0.H1.c(r8, r14, r4)
            p506z0.H1.c(r9, r15, r4)
            F9.k.e(r1, r4, r2, r4, r3)
            p506z0.H1.c(r7, r11, r4)
            java.lang.String r1 = r0.f75635c
            if (r1 != 0) goto L109
            java.lang.String r1 = ""
        L109:
            sc.q r7 = r0.f75636d
            r8 = r3
            r22 = r4
            long r3 = r7.f75642a
            r27 = 17
            r9 = r5
            r19 = r6
            long r5 = O1.q.k(r27)
            r21 = r8
            D1.p r8 = D1.p.f2518e
            r23 = r2
            java.lang.String r2 = r0.f75637e
            if (r2 == 0) goto L12d
            boolean r24 = Gj.A.Q(r2)
            if (r24 == 0) goto L12a
            goto L12d
        L12a:
            r17 = 1
            goto L12f
        L12d:
            r17 = 2
        L12f:
            r24 = 384(0x180, float:5.38E-43)
            r25 = 241578(0x3afaa, float:3.38523E-40)
            r28 = r2
            r2 = 0
            r29 = r7
            r7 = 0
            r30 = r9
            r9 = 0
            r32 = r10
            r31 = r11
            r10 = 0
            r33 = r12
            r12 = 0
            r34 = r13
            r13 = 0
            r35 = r14
            r36 = r15
            r14 = 0
            r37 = 0
            r16 = 2
            r18 = r17
            r38 = 6
            r17 = 0
            r39 = r19
            r19 = 0
            r40 = 1065353216(0x3f800000, float:1.0)
            r20 = 0
            r41 = r21
            r21 = 0
            r42 = r23
            r23 = 1597440(0x186000, float:2.23849E-39)
            r44 = r60
            r0 = r29
            r50 = r31
            r51 = r32
            r45 = r34
            r46 = r35
            r47 = r36
            r43 = r39
            r49 = r41
            r48 = r42
            p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r29 = r8
            r4 = r22
            r1 = 825901229(0x313a40ad, float:2.7103326E-9)
            r4.P(r1)
            if (r28 == 0) goto L1c2
            boolean r1 = Gj.A.Q(r28)
            if (r1 == 0) goto L194
            goto L1c2
        L194:
            long r5 = O1.q.k(r27)
            D1.p r8 = D1.p.f2517d
            r24 = 24960(0x6180, float:3.4976E-41)
            r25 = 241578(0x3afaa, float:3.38523E-40)
            r2 = 0
            r22 = r4
            long r3 = r0.f75643b
            r7 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 2
            r17 = 0
            r18 = 1
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 1597440(0x186000, float:2.23849E-39)
            r1 = r28
            p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r4 = r22
        L1c2:
            r4.J()
            r1 = 8
            float r1 = (float) r1
            r7 = r30
            O0.i r1 = S.C2062f1.f(r7, r1)
            E1.M.c(r1, r4)
            float r1 = p302oc.b.f67321Q
            a0.g r1 = p003a0.h.a(r1)
            O0.i r1 = Kf.f.f(r7, r1)
            long r2 = r0.f75643b
            r5 = 1045220557(0x3e4ccccd, float:0.2)
            long r2 = V0.C2558y.b(r2, r5)
            V0.a0$a r5 = V0.a0.f23213a
            O0.i r8 = K.C1565w.b(r1, r2, r5)
            float r9 = p302oc.b.f67319O
            float r11 = p302oc.b.f67320P
            r12 = 0
            r13 = 10
            r10 = 0
            O0.i r1 = S.O0.j(r8, r9, r10, r11, r12, r13)
            O0.e$b r2 = O0.c.a.f14349k
            r3 = r44
            r5 = 48
            S.a1 r2 = S.Y0.a(r3, r2, r4, r5)
            long r5 = r4.m()
            int r3 = java.lang.Long.hashCode(r5)
            z0.J0 r5 = r4.q()
            O0.i r1 = O0.h.c(r1, r4)
            z0.c r6 = r4.k()
            if (r6 == 0) goto L3cd
            r4.G()
            boolean r6 = r4.g()
            if (r6 == 0) goto L227
            r8 = r45
            r4.H(r8)
        L224:
            r9 = r46
            goto L22d
        L227:
            r8 = r45
            r4.r()
            goto L224
        L22d:
            p506z0.H1.c(r2, r9, r4)
            r10 = r47
            p506z0.H1.c(r5, r10, r4)
            r11 = r48
            r12 = r49
            F9.k.e(r3, r4, r11, r4, r12)
            r13 = r50
            p506z0.H1.c(r1, r13, r4)
            float r1 = p302oc.b.f67317M
            O0.i r5 = S.C2062f1.n(r7, r1)
            r22 = r4
            long r3 = r0.f75643b
            r2 = 390(0x186, float:5.47E-43)
            r1 = 2131231582(0x7f08035e, float:1.807925E38)
            r6 = r22
            p383sc.y.f(r1, r2, r3, r5, r6)
            r1 = 13
            long r5 = O1.q.k(r1)
            r24 = 0
            r25 = 262058(0x3ffaa, float:3.67221E-40)
            java.lang.String r1 = "Play"
            r2 = 0
            long r3 = r0.f75643b
            r30 = r7
            r7 = 0
            r46 = r9
            r9 = 0
            r47 = r10
            r48 = r11
            r10 = 0
            r49 = r12
            r12 = 0
            r31 = r13
            r13 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 1597446(0x186006, float:2.238499E-39)
            r27 = r0
            r52 = r8
            r8 = r29
            r0 = r30
            r57 = r31
            r53 = r46
            r54 = r47
            r55 = r48
            r56 = r49
            p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r4 = r22
            r4.u()
            r4.u()
            r4.u()
            r1 = 1065353216(0x3f800000, float:1.0)
            O0.i r2 = S.C2062f1.e(r0, r1)
            O0.e r3 = O0.c.a.f14339a
            r5 = 0
            m1.a0 r3 = S.C2076l.d(r3, r5)
            long r6 = r4.m()
            int r6 = java.lang.Long.hashCode(r6)
            z0.J0 r7 = r4.q()
            O0.i r2 = O0.h.c(r2, r4)
            z0.c r9 = r4.k()
            if (r9 == 0) goto L3c9
            r4.G()
            boolean r9 = r4.g()
            if (r9 == 0) goto L2dc
            r9 = r52
            r4.H(r9)
        L2d9:
            r10 = r53
            goto L2e2
        L2dc:
            r9 = r52
            r4.r()
            goto L2d9
        L2e2:
            p506z0.H1.c(r3, r10, r4)
            r3 = r54
            p506z0.H1.c(r7, r3, r4)
            r11 = r55
            r12 = r56
            F9.k.e(r6, r4, r11, r4, r12)
            r13 = r57
            p506z0.H1.c(r2, r13, r4)
            S.q r2 = S.C2086q.f18836a
            O0.i r2 = r2.b()
            r6 = 2131231590(0x7f080366, float:1.8079265E38)
            r7 = r27
            V0.y r14 = r7.f75646e
            r15 = 6
            p383sc.y.e(r6, r14, r2, r4, r15)
            O0.i r16 = S.C2062f1.e(r0, r1)
            float r1 = p302oc.b.f67343m
            r6 = r43
            float r20 = r6 - r1
            r17 = 0
            r21 = 7
            r18 = 0
            r19 = 0
            O0.i r1 = S.O0.j(r16, r17, r18, r19, r20, r21)
            S.e$l r2 = S.C2057e.f18733c
            r14 = r51
            S.z r2 = S.C2099x.a(r2, r14, r4, r5)
            long r14 = r4.m()
            int r5 = java.lang.Long.hashCode(r14)
            z0.J0 r14 = r4.q()
            O0.i r1 = O0.h.c(r1, r4)
            z0.c r15 = r4.k()
            if (r15 == 0) goto L3c5
            r4.G()
            boolean r15 = r4.g()
            if (r15 == 0) goto L348
            r4.H(r9)
            goto L34b
        L348:
            r4.r()
        L34b:
            p506z0.H1.c(r2, r10, r4)
            p506z0.H1.c(r14, r3, r4)
            F9.k.e(r5, r4, r11, r4, r12)
            p506z0.H1.c(r1, r13, r4)
            r1 = 11
            long r1 = O1.q.k(r1)
            float r3 = p302oc.b.f67329Y
            float r5 = p302oc.b.f67330Z
            O0.i r0 = S.O0.i(r0, r6, r3, r6, r5)
            r24 = 0
            r25 = 262056(0x3ffa8, float:3.67219E-40)
            r3 = r58
            r5 = r1
            java.lang.String r1 = r3.f75638f
            long r9 = r7.f75643b
            r7 = 0
            r22 = r4
            r3 = r9
            r9 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 1597440(0x186000, float:2.23849E-39)
            r2 = r0
            r0 = r58
            p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r4 = r22
            r1 = 825995379(0x313bb073, float:2.7312381E-9)
            r4.P(r1)
            java.util.List<sc.k> r0 = r0.f75639g
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r7 = r0.iterator()
        L3a1:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L3b7
            java.lang.Object r0 = r7.next()
            sc.k r0 = (p383sc.k) r0
            r5 = 0
            r6 = 14
            r1 = 0
            r2 = 0
            r3 = 0
            p383sc.y.d(r0, r1, r2, r3, r4, r5, r6)
            goto L3a1
        L3b7:
            r22 = r4
            r22.J()
            r22.u()
            r22.u()
        L3c2:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L3c5:
            Nj.K.g()
            throw r26
        L3c9:
            Nj.K.g()
            throw r26
        L3cd:
            Nj.K.g()
            throw r26
        L3d1:
            Nj.K.g()
            throw r26
        L3d5:
            Nj.K.g()
            throw r26
    }
}
