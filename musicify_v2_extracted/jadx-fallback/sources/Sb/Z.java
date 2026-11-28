package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Z implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f19988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f19989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f19990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ O0.i f19991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Boolean, kotlin.Unit> f19992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ H0.h f19993f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ H0.h f19994g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f19995h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f19996j;

    public Z(boolean r1, boolean r2, boolean r3, O0.i r4, p308oi.l r5, H0.h r6, H0.h r7, java.lang.String r8, java.lang.String r9) {
            r0 = this;
            r0.<init>()
            r0.f19988a = r1
            r0.f19989b = r2
            r0.f19990c = r3
            r0.f19991d = r4
            r0.f19992e = r5
            r0.f19993f = r6
            r0.f19994g = r7
            r0.f19995h = r8
            r0.f19996j = r9
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r37, java.lang.Integer r38) {
            r36 = this;
            r0 = r36
            r1 = 0
            r6 = r37
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            r2 = r38
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r3 = 3
            r2 = r2 & r3
            r4 = 2
            if (r2 != r4) goto L20
            boolean r2 = r6.j()
            if (r2 != 0) goto L1b
            goto L20
        L1b:
            r6.I()
            goto L35c
        L20:
            r2 = -838770097(0xffffffffce01624f, float:-5.426759E8)
            r6.P(r2)
            boolean r2 = r0.f19988a
            boolean r5 = r6.c(r2)
            boolean r7 = r0.f19989b
            boolean r8 = r6.c(r7)
            r5 = r5 | r8
            java.lang.Object r8 = r6.A()
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != 0) goto L3d
            if (r8 != r9) goto L4c
        L3d:
            if (r2 == 0) goto L40
            goto L41
        L40:
            r7 = r1
        L41:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r7)
            z0.C0 r8 = C4.f.h(r5)
            r6.t(r8)
        L4c:
            r5 = r8
            z0.t0 r5 = (p506z0.InterfaceC7000t0) r5
            r6.J()
            java.lang.Object r7 = r5.getValue()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L69
            r7 = -231908835(0xfffffffff22d5a1d, float:-3.4335902E30)
            r8 = 2132019472(0x7f140910, float:1.967728E38)
            java.lang.String r7 = C3.C0993k.b(r6, r7, r8, r6)
            goto L73
        L69:
            r7 = -231833381(0xfffffffff22e80db, float:-3.4563948E30)
            r8 = 2132020095(0x7f140b7f, float:1.9678543E38)
            java.lang.String r7 = C3.C0993k.b(r6, r7, r8, r6)
        L73:
            r8 = 1
            boolean r10 = r0.f19990c
            if (r10 == 0) goto L7c
            if (r2 == 0) goto L7c
            r11 = r8
            goto L7d
        L7c:
            r11 = r1
        L7d:
            r12 = -838705757(0xffffffffce025da3, float:-5.4679366E8)
            r6.P(r12)
            r12 = -838729609(0xffffffffce020077, float:-5.4526714E8)
            r6.P(r12)
            O0.i r12 = r0.f19991d
            r13 = 1065353216(0x3f800000, float:1.0)
            O0.i r12 = S.C2062f1.e(r12, r13)
            r14 = -838744277(0xffffffffce01c72b, float:-5.443284E8)
            r6.P(r14)
            if (r10 == 0) goto L9a
            goto Lbc
        L9a:
            z0.T r14 = p331q0.C5792x.f69329a
            java.lang.Object r14 = r6.y(r14)
            V0.y r14 = (V0.C2558y) r14
            long r14 = r14.f23313a
            z0.E1 r13 = p331q0.C5777p.f69253a
            java.lang.Object r13 = r6.y(r13)
            q0.o r13 = (p331q0.C5775o) r13
            boolean r13 = r13.d()
            if (r13 == 0) goto Lb6
            F3.m.D(r14)
            goto Lb9
        Lb6:
            F3.m.D(r14)
        Lb9:
            r13 = 1052938076(0x3ec28f5c, float:0.38)
        Lbc:
            r6.J()
            O0.i r12 = R6.b.d(r12, r13)
            r13 = 0
            O0.i r3 = S.C2062f1.v(r12, r13, r3)
            r12 = 2131166531(0x7f070543, float:1.794731E38)
            float r12 = E1.M.f(r6, r12)
            r14 = 0
            O0.i r15 = S.C2062f1.h(r3, r12, r14, r4)
            r3 = -838728821(0xffffffffce02038b, float:-5.4531757E8)
            r6.P(r3)
            if (r11 == 0) goto L129
            r3 = 326638373(0x13781b25, float:3.1315384E-27)
            r6.P(r3)
            java.lang.Object r3 = r6.A()
            if (r3 != r9) goto Lec
            Q.l r3 = H4.b.b(r6)
        Lec:
            r16 = r3
            Q.k r16 = (Q.k) r16
            r6.J()
            q0.r0 r17 = p331q0.C5780q0.a()
            r3 = 326642231(0x13782a37, float:3.1322814E-27)
            r6.P(r3)
            boolean r3 = r6.O(r5)
            oi.l<java.lang.Boolean, kotlin.Unit> r4 = r0.f19992e
            boolean r11 = r6.O(r4)
            r3 = r3 | r11
            java.lang.Object r11 = r6.A()
            if (r3 != 0) goto L110
            if (r11 != r9) goto L118
        L110:
            Sb.X r11 = new Sb.X
            r11.<init>(r4, r1, r5)
            r6.t(r11)
        L118:
            r20 = r11
            oi.a r20 = (p308oi.a) r20
            r6.J()
            r18 = 0
            r21 = 28
            r19 = 0
            O0.i r15 = K.U.b(r15, r16, r17, r18, r19, r20, r21)
        L129:
            r6.J()
            r6.J()
            r3 = 2131166597(0x7f070585, float:1.7947444E38)
            float r3 = E1.M.f(r6, r3)
            r4 = 2131166598(0x7f070586, float:1.7947446E38)
            float r4 = E1.M.f(r6, r4)
            O0.i r3 = S.O0.g(r15, r3, r4)
            r4 = -838697002(0xffffffffce027fd6, float:-5.47354E8)
            r6.P(r4)
            if (r2 == 0) goto L171
            r4 = 326671322(0x13789bda, float:3.1378841E-27)
            r6.P(r4)
            boolean r4 = r6.O(r7)
            boolean r11 = r6.c(r10)
            r4 = r4 | r11
            java.lang.Object r11 = r6.A()
            if (r4 != 0) goto L160
            if (r11 != r9) goto L168
        L160:
            Sb.Y r11 = new Sb.Y
            r11.<init>(r7, r10)
            r6.t(r11)
        L168:
            oi.l r11 = (p308oi.l) r11
            r6.J()
            O0.i r3 = p447w1.v.b(r3, r8, r11)
        L171:
            r6.J()
            r6.J()
            java.lang.String r4 = "basic_preference"
            O0.i r3 = com.apple.android.music.utils.ExtensionsKt.b(r3, r4, r6)
            O0.e$b r4 = O0.c.a.f14349k
            S.e$k r7 = S.C2057e.f18731a
            r9 = 48
            S.a1 r4 = S.Y0.a(r7, r4, r6, r9)
            long r9 = r6.m()
            int r7 = java.lang.Long.hashCode(r9)
            z0.J0 r9 = r6.q()
            O0.i r3 = O0.h.c(r3, r6)
            o1.g$a r10 = p291o1.InterfaceC5563g.f66765I
            r10.getClass()
            o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r11 = r6.k()
            if (r11 == 0) goto L363
            r6.G()
            boolean r11 = r6.g()
            if (r11 == 0) goto L1b1
            r6.H(r10)
            goto L1b4
        L1b1:
            r6.r()
        L1b4:
            o1.g$a$c r11 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r4, r11, r6)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r9, r4, r6)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            o1.g$a$b r9 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r6, r7, r9)
            o1.g$a$a r7 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r6, r7)
            o1.g$a$d r12 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r12, r6)
            r3 = 326685578(0x1378d38a, float:3.1406298E-27)
            r6.P(r3)
            O0.i$a r3 = O0.i.a.f14365a
            r14 = 2131165414(0x7f0700e6, float:1.7945044E38)
            H0.h r15 = r0.f19993f
            r38 = r13
            if (r15 == 0) goto L1f4
            java.lang.Integer r13 = java.lang.Integer.valueOf(r1)
            r15.invoke(r6, r13)
            float r13 = E1.M.f(r6, r14)
            O0.i r13 = S.C2062f1.s(r3, r13)
            E1.M.c(r13, r6)
        L1f4:
            r6.J()
            r13 = 1065353216(0x3f800000, float:1.0)
            double r14 = (double) r13
            r16 = 0
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 <= 0) goto L201
            goto L206
        L201:
            java.lang.String r14 = "invalid weight; must be greater than zero"
            T.a.a(r14)
        L206:
            S.x0 r14 = new S.x0
            r14.<init>(r13, r8)
            S.e$l r8 = S.C2057e.f18733c
            O0.e$a r15 = O0.c.a.f14350m
            S.z r8 = S.C2099x.a(r8, r15, r6, r1)
            long r15 = r6.m()
            int r15 = java.lang.Long.hashCode(r15)
            r27 = r1
            z0.J0 r1 = r6.q()
            O0.i r14 = O0.h.c(r14, r6)
            z0.c r16 = r6.k()
            if (r16 == 0) goto L35f
            r6.G()
            boolean r16 = r6.g()
            if (r16 == 0) goto L238
            r6.H(r10)
            goto L23b
        L238:
            r6.r()
        L23b:
            p506z0.H1.c(r8, r11, r6)
            p506z0.H1.c(r1, r4, r6)
            F9.k.e(r15, r6, r9, r6, r7)
            p506z0.H1.c(r14, r12, r6)
            z0.E1 r1 = Rb.n.f17010e
            java.lang.Object r4 = r6.y(r1)
            bc.g r4 = (p036bc.g) r4
            g8.a r4 = r4.l
            z1.X r22 = r4.d(r6)
            z0.E1 r4 = Rb.n.f17009d
            java.lang.Object r7 = r6.y(r4)
            bc.a r7 = (p036bc.a) r7
            long r7 = r7.f35667z
            r25 = 0
            r26 = 131066(0x1fffa, float:1.83663E-40)
            r9 = r2
            java.lang.String r2 = r0.f19995h
            r10 = r3
            r3 = 0
            r11 = r4
            r23 = r6
            r34 = r7
            r8 = r5
            r4 = r34
            r6 = 0
            r12 = r8
            r8 = 0
            r14 = r9
            r9 = 0
            r15 = r10
            r10 = 0
            r17 = r11
            r16 = r12
            r11 = 0
            r18 = r13
            r13 = 0
            r19 = r14
            r14 = 0
            r21 = r15
            r20 = r16
            r15 = 0
            r24 = r17
            r17 = 0
            r28 = r18
            r18 = 0
            r29 = r19
            r19 = 0
            r30 = r20
            r20 = 0
            r31 = r21
            r21 = 0
            r32 = r24
            r24 = 0
            r37 = r1
            r1 = r31
            r33 = r32
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r6 = r23
            r2 = -868820999(0xffffffffcc36d7f9, float:-4.7931364E7)
            r6.P(r2)
            java.lang.String r2 = r0.f19996j
            if (r2 != 0) goto L2b9
            goto L305
        L2b9:
            r3 = 2131166632(0x7f0705a8, float:1.7947515E38)
            float r3 = E1.M.f(r6, r3)
            O0.i r3 = S.C2062f1.f(r1, r3)
            E1.M.c(r3, r6)
            r3 = r37
            java.lang.Object r3 = r6.y(r3)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.w
            z1.X r22 = r3.d(r6)
            r11 = r33
            java.lang.Object r3 = r6.y(r11)
            bc.a r3 = (p036bc.a) r3
            long r4 = r3.f35614A
            r25 = 0
            r26 = 131066(0x1fffa, float:1.83663E-40)
            r3 = 0
            r23 = r6
            r6 = 0
            r8 = 0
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
            r6 = r23
            kotlin.Unit r2 = kotlin.Unit.f62964a
        L305:
            r6.J()
            r6.u()
            r2 = 326714678(0x13794536, float:3.1462342E-27)
            r6.P(r2)
            H0.h r0 = r0.f19994g
            if (r0 == 0) goto L32a
            r2 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r2 = E1.M.f(r6, r2)
            O0.i r2 = S.C2062f1.s(r1, r2)
            E1.M.c(r2, r6)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r27)
            r0.invoke(r6, r2)
        L32a:
            r6.J()
            r0 = 326721106(0x13795e52, float:3.1474722E-27)
            r6.P(r0)
            if (r29 == 0) goto L354
            float r0 = Sb.C2160b0.f20045a
            O0.i r0 = S.C2062f1.s(r1, r0)
            E1.M.c(r0, r6)
            r13 = 1065353216(0x3f800000, float:1.0)
            O0.i r2 = S.C2062f1.c(r1, r13)
            java.lang.Object r0 = r30.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r3 = r0.booleanValue()
            r5 = 0
            r7 = 6
            r4 = 0
            Sb.I0.a(r2, r3, r4, r5, r6, r7)
        L354:
            r23 = r6
            r23.J()
            r23.u()
        L35c:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L35f:
            Nj.K.g()
            throw r38
        L363:
            r38 = r13
            Nj.K.g()
            throw r38
    }
}
