package p024b0;

/* JADX INFO: renamed from: b0.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3053w1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34734d;

    public /* synthetic */ C3053w1(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f34731a = r4
            r0.f34732b = r1
            r0.f34733c = r2
            r0.f34734d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r8) {
            r7 = this;
            r0 = 3
            r1 = 0
            r2 = 0
            java.lang.Object r3 = r7.f34734d
            java.lang.Object r4 = r7.f34733c
            java.lang.Object r5 = r7.f34732b
            r6 = 1
            int r7 = r7.f34731a
            switch(r7) {
                case 0: goto L7a;
                case 1: goto L5a;
                default: goto Lf;
            }
        Lf:
            m1.y0$a r8 = (m1.y0.a) r8
            m1.d0 r5 = (p252m1.InterfaceC5440d0) r5
            boolean r7 = r5.k0()
            x0.X r4 = (p466x0.X) r4
            if (r7 == 0) goto L2e
            x0.v<T> r7 = r4.f82567L
            x0.V r7 = r7.e()
            x0.v<T> r0 = r4.f82567L
            z0.M r0 = r0.f82716h
            java.lang.Object r0 = r0.getValue()
            float r7 = r7.c(r0)
            goto L34
        L2e:
            x0.v<T> r7 = r4.f82567L
            float r7 = r7.g()
        L34:
            O.D0 r0 = r4.f82569Q
            O.D0 r1 = O.D0.Horizontal
            r4 = 0
            if (r0 != r1) goto L3d
            r1 = r7
            goto L3e
        L3d:
            r1 = r4
        L3e:
            O.D0 r5 = O.D0.Vertical
            if (r0 != r5) goto L43
            goto L44
        L43:
            r7 = r4
        L44:
            r8.f65024a = r6
            int r0 = p347qi.a.b(r1)
            int r7 = p347qi.a.b(r7)
            m1.y0 r3 = (p252m1.y0) r3
            r8.h(r3, r0, r7, r4)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            r8.f65024a = r2
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L5a:
            java.lang.Float r8 = (java.lang.Float) r8
            float r7 = r8.floatValue()
            w0.E2 r8 = new w0.E2
            w0.n4 r4 = (p446w0.C6461n4) r4
            r8.<init>(r4, r7, r1)
            Nj.G r5 = (Nj.G) r5
            Nj.J0 r7 = Nj.C1699g.c(r5, r1, r1, r8, r0)
            com.apple.android.music.social.fragments.onboarding.r r8 = new com.apple.android.music.social.fragments.onboarding.r
            oi.a r3 = (p308oi.a) r3
            r8.<init>(r4, r6, r3)
            r7.G(r8)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L7a:
            p0.g0 r8 = (p311p0.g0) r8
            int[] r7 = p024b0.C3059y1.a.f34783a
            b0.N0 r5 = (p024b0.N0) r5
            int r5 = r5.ordinal()
            r7 = r7[r5]
            kotlin.jvm.internal.B r3 = (kotlin.jvm.internal.B) r3
            r5 = -1
            b0.y1 r4 = (p024b0.C3059y1) r4
            switch(r7) {
                case 1: goto L580;
                case 2: goto L57a;
                case 3: goto L574;
                case 4: goto L53e;
                case 5: goto L508;
                case 6: goto L4be;
                case 7: goto L474;
                case 8: goto L46f;
                case 9: goto L46a;
                case 10: goto L453;
                case 11: goto L43c;
                case 12: goto L425;
                case 13: goto L40e;
                case 14: goto L409;
                case 15: goto L404;
                case 16: goto L3e6;
                case 17: goto L3c8;
                case 18: goto L3b5;
                case 19: goto L39c;
                case 20: goto L38a;
                case 21: goto L378;
                case 22: goto L366;
                case 23: goto L353;
                case 24: goto L340;
                case 25: goto L32e;
                case 26: goto L302;
                case 27: goto L2e9;
                case 28: goto L2d0;
                case 29: goto L2c8;
                case 30: goto L2c0;
                case 31: goto L274;
                case 32: goto L228;
                case 33: goto L220;
                case 34: goto L218;
                case 35: goto L210;
                case 36: goto L208;
                case 37: goto L1e8;
                case 38: goto L1c8;
                case 39: goto L1ae;
                case 40: goto L194;
                case 41: goto L17a;
                case 42: goto L160;
                case 43: goto L14a;
                case 44: goto L12e;
                case 45: goto L110;
                case 46: goto Lc9;
                case 47: goto L98;
                case 48: goto L94;
                case 49: goto L94;
                default: goto L8e;
            }
        L8e:
            ai.n r7 = new ai.n
            r7.<init>()
            throw r7
        L94:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            goto L585
        L98:
            b0.Z1 r7 = r4.f34779h
            if (r7 == 0) goto L585
            b0.Z1$a r8 = r7.f34453c
            if (r8 == 0) goto Lbe
            b0.Z1$a r0 = r8.f34457a
            r7.f34453c = r0
            E1.L r0 = r8.f34458b
            b0.Z1$a r1 = r7.f34452b
            b0.Z1$a r2 = new b0.Z1$a
            r2.<init>(r1, r0)
            r7.f34452b = r2
            int r1 = r7.f34454d
            z1.c r0 = r0.f3071a
            java.lang.String r0 = r0.f86347b
            int r0 = r0.length()
            int r0 = r0 + r1
            r7.f34454d = r0
            E1.L r1 = r8.f34458b
        Lbe:
            if (r1 == 0) goto L585
            U5.V r7 = r4.f34782k
            r7.invoke(r1)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            goto L585
        Lc9:
            b0.Z1 r7 = r4.f34779h
            if (r7 == 0) goto Ldb
            long r2 = r8.f67632f
            z1.c r0 = r8.f67633g
            r5 = 4
            E1.L r8 = r8.f67611h
            E1.L r8 = E1.L.a(r8, r0, r2, r5)
            r7.a(r8)
        Ldb:
            b0.Z1 r7 = r4.f34779h
            if (r7 == 0) goto L585
            b0.Z1$a r8 = r7.f34452b
            if (r8 == 0) goto L105
            b0.Z1$a r0 = r8.f34457a
            if (r0 == 0) goto L105
            r7.f34452b = r0
            int r1 = r7.f34454d
            E1.L r2 = r8.f34458b
            z1.c r2 = r2.f3071a
            java.lang.String r2 = r2.f86347b
            int r2 = r2.length()
            int r1 = r1 - r2
            r7.f34454d = r1
            E1.L r8 = r8.f34458b
            b0.Z1$a r1 = r7.f34453c
            b0.Z1$a r2 = new b0.Z1$a
            r2.<init>(r1, r8)
            r7.f34453c = r2
            E1.L r1 = r0.f34458b
        L105:
            if (r1 == 0) goto L585
            U5.V r7 = r4.f34782k
            r7.invoke(r1)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            goto L585
        L110:
            p0.z0 r7 = r8.f67631e
            r7.f67745a = r1
            z1.c r7 = r8.f67633g
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            if (r7 <= 0) goto L585
            long r0 = r8.f67632f
            int r7 = p507z1.W.f86328c
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r7 = (int) r0
            r8.o(r7, r7)
            goto L585
        L12e:
            p0.z0 r7 = r8.f67631e
            r7.f67745a = r1
            z1.c r7 = r8.f67633g
            java.lang.String r0 = r7.f86347b
            int r0 = r0.length()
            if (r0 <= 0) goto L145
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            r8.o(r7, r7)
        L145:
            r8.n()
            goto L585
        L14a:
            p0.z0 r7 = r8.f67631e
            r7.f67745a = r1
            z1.c r7 = r8.f67633g
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            if (r7 <= 0) goto L15b
            r8.o(r2, r2)
        L15b:
            r8.n()
            goto L585
        L160:
            z1.c r7 = r8.f67633g
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            if (r7 <= 0) goto L175
            b0.O1 r7 = r8.f67612i
            if (r7 == 0) goto L175
            int r7 = r8.r(r7, r6)
            r8.o(r7, r7)
        L175:
            r8.n()
            goto L585
        L17a:
            z1.c r7 = r8.f67633g
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            if (r7 <= 0) goto L18f
            b0.O1 r7 = r8.f67612i
            if (r7 == 0) goto L18f
            int r7 = r8.r(r7, r5)
            r8.o(r7, r7)
        L18f:
            r8.n()
            goto L585
        L194:
            z1.c r7 = r8.f67633g
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            if (r7 <= 0) goto L1a9
            z1.Q r7 = r8.f67629c
            if (r7 == 0) goto L1a9
            int r7 = r8.f(r7, r6)
            r8.o(r7, r7)
        L1a9:
            r8.n()
            goto L585
        L1ae:
            z1.c r7 = r8.f67633g
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            if (r7 <= 0) goto L1c3
            z1.Q r7 = r8.f67629c
            if (r7 == 0) goto L1c3
            int r7 = r8.f(r7, r5)
            r8.o(r7, r7)
        L1c3:
            r8.n()
            goto L585
        L1c8:
            p0.z0 r7 = r8.f67631e
            r7.f67745a = r1
            z1.c r7 = r8.f67633g
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            if (r7 <= 0) goto L1e3
            boolean r7 = r8.e()
            if (r7 == 0) goto L1e0
            r8.l()
            goto L1e3
        L1e0:
            r8.m()
        L1e3:
            r8.n()
            goto L585
        L1e8:
            p0.z0 r7 = r8.f67631e
            r7.f67745a = r1
            z1.c r7 = r8.f67633g
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            if (r7 <= 0) goto L203
            boolean r7 = r8.e()
            if (r7 == 0) goto L200
            r8.m()
            goto L203
        L200:
            r8.l()
        L203:
            r8.n()
            goto L585
        L208:
            r8.l()
            r8.n()
            goto L585
        L210:
            r8.m()
            r8.n()
            goto L585
        L218:
            r8.h()
            r8.n()
            goto L585
        L220:
            r8.j()
            r8.n()
            goto L585
        L228:
            p0.z0 r7 = r8.f67631e
            r7.f67745a = r1
            z1.c r0 = r8.f67633g
            java.lang.String r0 = r0.f86347b
            int r0 = r0.length()
            if (r0 <= 0) goto L26f
            boolean r0 = r8.e()
            if (r0 == 0) goto L256
            r7.f67745a = r1
            z1.c r7 = r8.f67633g
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            if (r7 <= 0) goto L26f
            java.lang.Integer r7 = r8.c()
            if (r7 == 0) goto L26f
            int r7 = r7.intValue()
            r8.o(r7, r7)
            goto L26f
        L256:
            r7.f67745a = r1
            z1.c r7 = r8.f67633g
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            if (r7 <= 0) goto L26f
            java.lang.Integer r7 = r8.d()
            if (r7 == 0) goto L26f
            int r7 = r7.intValue()
            r8.o(r7, r7)
        L26f:
            r8.n()
            goto L585
        L274:
            p0.z0 r7 = r8.f67631e
            r7.f67745a = r1
            z1.c r0 = r8.f67633g
            java.lang.String r0 = r0.f86347b
            int r0 = r0.length()
            if (r0 <= 0) goto L2bb
            boolean r0 = r8.e()
            if (r0 == 0) goto L2a2
            r7.f67745a = r1
            z1.c r7 = r8.f67633g
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            if (r7 <= 0) goto L2bb
            java.lang.Integer r7 = r8.d()
            if (r7 == 0) goto L2bb
            int r7 = r7.intValue()
            r8.o(r7, r7)
            goto L2bb
        L2a2:
            r7.f67745a = r1
            z1.c r7 = r8.f67633g
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            if (r7 <= 0) goto L2bb
            java.lang.Integer r7 = r8.c()
            if (r7 == 0) goto L2bb
            int r7 = r7.intValue()
            r8.o(r7, r7)
        L2bb:
            r8.n()
            goto L585
        L2c0:
            r8.k()
            r8.n()
            goto L585
        L2c8:
            r8.g()
            r8.n()
            goto L585
        L2d0:
            p0.z0 r7 = r8.f67631e
            r7.f67745a = r1
            z1.c r7 = r8.f67633g
            java.lang.String r0 = r7.f86347b
            int r0 = r0.length()
            if (r0 <= 0) goto L585
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            r8.o(r2, r7)
            goto L585
        L2e9:
            boolean r7 = r4.f34776e
            if (r7 != 0) goto L2fc
            E1.b r7 = new E1.b
            java.lang.String r8 = "\t"
            r7.<init>(r8, r6)
            java.util.List r7 = Bd.c.l(r7)
            r4.a(r7)
            goto L2fe
        L2fc:
            r3.f62965a = r2
        L2fe:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            goto L585
        L302:
            boolean r7 = r4.f34776e
            if (r7 != 0) goto L315
            E1.b r7 = new E1.b
            java.lang.String r8 = "\n"
            r7.<init>(r8, r6)
            java.util.List r7 = Bd.c.l(r7)
            r4.a(r7)
            goto L32a
        L315:
            b0.U0 r7 = r4.f34772a
            Ck.H r7 = r7.f34411x
            r7.getClass()
            java.lang.Object r7 = r7.f2213b
            b0.U0 r7 = (p024b0.U0) r7
            b0.Q0 r7 = r7.f34406r
            int r8 = r4.l
            boolean r7 = r7.b(r8)
            r3.f62965a = r7
        L32a:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            goto L585
        L32e:
            Fj.q r7 = new Fj.q
            r7.<init>(r6)
            java.util.List r7 = r8.q(r7)
            if (r7 == 0) goto L585
            r4.a(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            goto L585
        L340:
            Fj.o r7 = new Fj.o
            r0 = 5
            r7.<init>(r0)
            java.util.List r7 = r8.q(r7)
            if (r7 == 0) goto L585
            r4.a(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            goto L585
        L353:
            Ec.a r7 = new Ec.a
            r0 = 2
            r7.<init>(r0)
            java.util.List r7 = r8.q(r7)
            if (r7 == 0) goto L585
            r4.a(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            goto L585
        L366:
            K.a0 r7 = new K.a0
            r7.<init>(r0)
            java.util.List r7 = r8.q(r7)
            if (r7 == 0) goto L585
            r4.a(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            goto L585
        L378:
            O4.a r7 = new O4.a
            r7.<init>(r6)
            java.util.List r7 = r8.q(r7)
            if (r7 == 0) goto L585
            r4.a(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            goto L585
        L38a:
            b0.x1 r7 = new b0.x1
            r7.<init>(r2)
            java.util.List r7 = r8.q(r7)
            if (r7 == 0) goto L585
            r4.a(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            goto L585
        L39c:
            p0.z0 r7 = r8.f67631e
            r7.f67745a = r1
            z1.c r7 = r8.f67633g
            java.lang.String r0 = r7.f86347b
            int r0 = r0.length()
            if (r0 <= 0) goto L585
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            r8.o(r7, r7)
            goto L585
        L3b5:
            p0.z0 r7 = r8.f67631e
            r7.f67745a = r1
            z1.c r7 = r8.f67633g
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            if (r7 <= 0) goto L585
            r8.o(r2, r2)
            goto L585
        L3c8:
            p0.z0 r7 = r8.f67631e
            r7.f67745a = r1
            z1.c r7 = r8.f67633g
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            if (r7 <= 0) goto L585
            boolean r7 = r8.e()
            if (r7 == 0) goto L3e1
            r8.l()
            goto L585
        L3e1:
            r8.m()
            goto L585
        L3e6:
            p0.z0 r7 = r8.f67631e
            r7.f67745a = r1
            z1.c r7 = r8.f67633g
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            if (r7 <= 0) goto L585
            boolean r7 = r8.e()
            if (r7 == 0) goto L3ff
            r8.m()
            goto L585
        L3ff:
            r8.l()
            goto L585
        L404:
            r8.l()
            goto L585
        L409:
            r8.m()
            goto L585
        L40e:
            z1.c r7 = r8.f67633g
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            if (r7 <= 0) goto L585
            b0.O1 r7 = r8.f67612i
            if (r7 == 0) goto L585
            int r7 = r8.r(r7, r6)
            r8.o(r7, r7)
            goto L585
        L425:
            z1.c r7 = r8.f67633g
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            if (r7 <= 0) goto L585
            b0.O1 r7 = r8.f67612i
            if (r7 == 0) goto L585
            int r7 = r8.r(r7, r5)
            r8.o(r7, r7)
            goto L585
        L43c:
            z1.c r7 = r8.f67633g
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            if (r7 <= 0) goto L585
            z1.Q r7 = r8.f67629c
            if (r7 == 0) goto L585
            int r7 = r8.f(r7, r6)
            r8.o(r7, r7)
            goto L585
        L453:
            z1.c r7 = r8.f67633g
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            if (r7 <= 0) goto L585
            z1.Q r7 = r8.f67629c
            if (r7 == 0) goto L585
            int r7 = r8.f(r7, r5)
            r8.o(r7, r7)
            goto L585
        L46a:
            r8.h()
            goto L585
        L46f:
            r8.j()
            goto L585
        L474:
            p0.z0 r7 = r8.f67631e
            r7.f67745a = r1
            z1.c r0 = r8.f67633g
            java.lang.String r0 = r0.f86347b
            int r0 = r0.length()
            if (r0 <= 0) goto L585
            boolean r0 = r8.e()
            if (r0 == 0) goto L4a3
            r7.f67745a = r1
            z1.c r7 = r8.f67633g
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            if (r7 <= 0) goto L585
            java.lang.Integer r7 = r8.c()
            if (r7 == 0) goto L585
            int r7 = r7.intValue()
            r8.o(r7, r7)
            goto L585
        L4a3:
            r7.f67745a = r1
            z1.c r7 = r8.f67633g
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            if (r7 <= 0) goto L585
            java.lang.Integer r7 = r8.d()
            if (r7 == 0) goto L585
            int r7 = r7.intValue()
            r8.o(r7, r7)
            goto L585
        L4be:
            p0.z0 r7 = r8.f67631e
            r7.f67745a = r1
            z1.c r0 = r8.f67633g
            java.lang.String r0 = r0.f86347b
            int r0 = r0.length()
            if (r0 <= 0) goto L585
            boolean r0 = r8.e()
            if (r0 == 0) goto L4ed
            r7.f67745a = r1
            z1.c r7 = r8.f67633g
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            if (r7 <= 0) goto L585
            java.lang.Integer r7 = r8.d()
            if (r7 == 0) goto L585
            int r7 = r7.intValue()
            r8.o(r7, r7)
            goto L585
        L4ed:
            r7.f67745a = r1
            z1.c r7 = r8.f67633g
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            if (r7 <= 0) goto L585
            java.lang.Integer r7 = r8.c()
            if (r7 == 0) goto L585
            int r7 = r7.intValue()
            r8.o(r7, r7)
            goto L585
        L508:
            p0.z0 r7 = r8.f67631e
            r7.f67745a = r1
            z1.c r7 = r8.f67633g
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            if (r7 <= 0) goto L585
            long r0 = r8.f67632f
            boolean r7 = p507z1.W.d(r0)
            if (r7 == 0) goto L524
            r8.k()
            kotlin.Unit r7 = kotlin.Unit.f62964a
            goto L585
        L524:
            boolean r7 = r8.e()
            if (r7 == 0) goto L534
            long r0 = r8.f67632f
            int r7 = p507z1.W.f(r0)
            r8.o(r7, r7)
            goto L585
        L534:
            long r0 = r8.f67632f
            int r7 = p507z1.W.g(r0)
            r8.o(r7, r7)
            goto L585
        L53e:
            p0.z0 r7 = r8.f67631e
            r7.f67745a = r1
            z1.c r7 = r8.f67633g
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            if (r7 <= 0) goto L585
            long r0 = r8.f67632f
            boolean r7 = p507z1.W.d(r0)
            if (r7 == 0) goto L55a
            r8.g()
            kotlin.Unit r7 = kotlin.Unit.f62964a
            goto L585
        L55a:
            boolean r7 = r8.e()
            if (r7 == 0) goto L56a
            long r0 = r8.f67632f
            int r7 = p507z1.W.g(r0)
            r8.o(r7, r7)
            goto L585
        L56a:
            long r0 = r8.f67632f
            int r7 = p507z1.W.f(r0)
            r8.o(r7, r7)
            goto L585
        L574:
            p0.p0 r7 = r4.f34773b
            r7.f()
            goto L585
        L57a:
            p0.p0 r7 = r4.f34773b
            r7.p()
            goto L585
        L580:
            p0.p0 r7 = r4.f34773b
            r7.d(r2)
        L585:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
