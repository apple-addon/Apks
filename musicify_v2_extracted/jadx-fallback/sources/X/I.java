package X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I implements W.V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X.C2677d f25168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O.D0 f25169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S.T0 f25170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f25171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ X.InterfaceC2687n f25172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p445vi.m f25173f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<java.lang.Integer> f25174g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ O0.e.b f25175h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f25176i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ P.o.a f25177j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Nj.G f25178k;

    public I(X.C2677d r1, O.D0 r2, S.T0 r3, float r4, X.InterfaceC2687n r5, p445vi.m r6, p308oi.a r7, O0.e.b r8, int r9, P.o.a r10, Nj.G r11) {
            r0 = this;
            r0.<init>()
            r0.f25168a = r1
            r0.f25169b = r2
            r0.f25170c = r3
            r0.f25171d = r4
            r0.f25172e = r5
            r0.f25173f = r6
            r0.f25174g = r7
            r0.f25175h = r8
            r0.f25176i = r9
            r0.f25177j = r10
            r0.f25178k = r11
            return
    }

    @Override // W.V
    public final p252m1.InterfaceC5436b0 a(W.X r53, long r54) {
            r52 = this;
            r0 = r52
            r1 = r53
            r13 = r54
            X.d r3 = r0.f25168a
            z0.t0<kotlin.Unit> r4 = r3.f25227E
            r4.getValue()
            O.D0 r4 = O.D0.Vertical
            O.D0 r5 = r0.f25169b
            if (r5 != r4) goto L15
            r6 = 1
            goto L16
        L15:
            r6 = 0
        L16:
            if (r6 == 0) goto L1a
            r7 = r4
            goto L1c
        L1a:
            O.D0 r7 = O.D0.Horizontal
        L1c:
            p378s7.x.c(r13, r7)
            S.T0 r7 = r0.f25170c
            m1.N0 r8 = r1.f24445b
            if (r6 == 0) goto L32
            O1.n r9 = r8.getLayoutDirection()
            float r9 = r7.c(r9)
            int r9 = r8.x0(r9)
            goto L3e
        L32:
            O1.n r9 = r8.getLayoutDirection()
            float r9 = S.O0.d(r7, r9)
            int r9 = r8.x0(r9)
        L3e:
            if (r6 == 0) goto L4d
            O1.n r10 = r8.getLayoutDirection()
            float r10 = r7.b(r10)
            int r10 = r8.x0(r10)
            goto L59
        L4d:
            O1.n r10 = r8.getLayoutDirection()
            float r10 = S.O0.c(r7, r10)
            int r10 = r8.x0(r10)
        L59:
            float r11 = r7.f18671c
            int r11 = r8.x0(r11)
            float r7 = r7.f18673e
            int r7 = r8.x0(r7)
            int r7 = r7 + r11
            int r12 = r9 + r10
            if (r6 == 0) goto L6d
            r16 = r7
            goto L6f
        L6d:
            r16 = r12
        L6f:
            if (r6 == 0) goto L73
            r10 = r11
            goto L76
        L73:
            if (r6 != 0) goto L76
            r10 = r9
        L76:
            int r16 = r16 - r10
            int r2 = -r12
            int r15 = -r7
            r19 = r6
            r20 = r7
            long r6 = O1.b.i(r2, r15, r13)
            r3.f25247q = r1
            float r2 = r0.f25171d
            int r2 = r8.x0(r2)
            if (r19 == 0) goto L95
            int r15 = O1.a.g(r13)
            int r15 = r15 - r20
        L92:
            r21 = r6
            goto L9b
        L95:
            int r15 = O1.a.h(r13)
            int r15 = r15 - r12
            goto L92
        L9b:
            long r6 = (long) r9
            r9 = 32
            long r6 = r6 << r9
            r23 = r6
            long r6 = (long) r11
            r25 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r25
            long r6 = r23 | r6
            X.n r9 = r0.f25172e
            int r9 = r9.a(r1, r15)
            if (r9 >= 0) goto Lb5
            r11 = 0
            goto Lb6
        Lb5:
            r11 = r9
        Lb6:
            if (r5 != r4) goto Lbd
            int r9 = O1.a.h(r21)
            goto Lbe
        Lbd:
            r9 = r11
        Lbe:
            if (r5 == r4) goto Lc5
            int r5 = O1.a.g(r21)
            goto Lc6
        Lc5:
            r5 = r11
        Lc6:
            r1 = 5
            r23 = r6
            long r5 = O1.b.b(r9, r5, r1)
            r3.f25224B = r5
            vi.m r5 = r0.f25173f
            java.lang.Object r5 = r5.invoke()
            X.F r5 = (X.F) r5
            P.o$a r6 = r0.f25177j
            M0.g r7 = M0.g.a.a()
            if (r7 == 0) goto Le6
            oi.l r19 = r7.e()
            r9 = r19
            goto Le7
        Le6:
            r9 = 0
        Le7:
            M0.g r1 = M0.g.a.b(r7)
            r26 = r2
            int r2 = r3.l()     // Catch: java.lang.Throwable -> L904
            r27 = r6
            X.M r6 = r3.f25235d     // Catch: java.lang.Throwable -> L904
            r28 = r11
            java.lang.Object r11 = r6.f25204e     // Catch: java.lang.Throwable -> L904
            int r11 = G.b.j(r2, r5, r11)     // Catch: java.lang.Throwable -> L904
            if (r2 == r11) goto L10c
            r29 = r12
            z0.A0 r12 = r6.f25201b     // Catch: java.lang.Throwable -> L904
            r12.f(r11)     // Catch: java.lang.Throwable -> L904
            W.a0 r6 = r6.f25205f     // Catch: java.lang.Throwable -> L904
            r6.d(r2)     // Catch: java.lang.Throwable -> L904
            goto L10e
        L10c:
            r29 = r12
        L10e:
            r3.l()     // Catch: java.lang.Throwable -> L904
            float r2 = r3.m()     // Catch: java.lang.Throwable -> L904
            r3.o()     // Catch: java.lang.Throwable -> L904
            r27.getClass()     // Catch: java.lang.Throwable -> L904
            r6 = 0
            float r12 = (float) r6     // Catch: java.lang.Throwable -> L904
            int r6 = r28 + r26
            r27 = r2
            float r2 = (float) r6     // Catch: java.lang.Throwable -> L904
            float r2 = r2 * r27
            float r2 = r12 - r2
            int r2 = p347qi.a.b(r2)     // Catch: java.lang.Throwable -> L904
            kotlin.Unit r27 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L904
            M0.g.a.d(r7, r1, r9)
            W.e0 r1 = r3.f25225C
            W.k r7 = r3.f25253x
            java.util.List r1 = W.C2658q.a(r5, r1, r7)
            F.B r7 = F.C1104l.f3644a
            r7 = r12
            F.B r12 = new F.B
            r12.<init>()
            oi.a<java.lang.Integer> r9 = r0.f25174g
            java.lang.Object r9 = r9.invoke()
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            if (r10 < 0) goto L14e
            goto L153
        L14e:
            java.lang.String r27 = "negative beforeContentPadding"
            R.d.a(r27)
        L153:
            if (r16 < 0) goto L156
            goto L15b
        L156:
            java.lang.String r27 = "negative afterContentPadding"
            R.d.a(r27)
        L15b:
            r27 = r15
            if (r6 >= 0) goto L163
            r15 = 0
        L160:
            r30 = r1
            goto L165
        L163:
            r15 = r6
            goto L160
        L165:
            int r1 = r0.f25176i
            if (r1 <= r9) goto L16c
            r31 = r9
            goto L16e
        L16c:
            r31 = r1
        L16e:
            O.D0 r1 = r0.f25169b
            if (r1 != r4) goto L17d
            int r32 = O1.a.h(r21)
            r50 = r32
            r32 = r2
            r2 = r50
            goto L181
        L17d:
            r32 = r2
            r2 = r28
        L181:
            if (r1 == r4) goto L18b
            int r4 = O1.a.g(r21)
        L187:
            r25 = r1
            r1 = 5
            goto L18e
        L18b:
            r4 = r28
            goto L187
        L18e:
            long r1 = O1.b.b(r2, r4, r1)
            bi.x r33 = p042bi.x.f36258a
            bi.y r4 = p042bi.y.f36259a
            r34 = r1
            P.o$a r1 = r0.f25177j
            Nj.G r2 = r0.f25178k
            if (r9 > 0) goto L1e2
            int r5 = -r10
            int r6 = r27 + r16
            int r0 = O1.a.j(r21)
            int r7 = O1.a.i(r21)
            I.V0 r9 = new I.V0
            r10 = 3
            r9.<init>(r10)
            int r0 = r0 + r29
            int r0 = O1.b.g(r0, r13)
            int r7 = r7 + r20
            int r7 = O1.b.f(r7, r13)
            m1.b0 r9 = r8.G0(r0, r7, r4, r9)
            X.J r0 = new X.J
            r11 = r53
            r10 = r2
            r14 = r3
            r15 = r8
            r3 = r16
            r4 = r25
            r2 = r26
            r7 = r31
            r12 = r34
            r17 = 1
            r8 = r1
            r1 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r1 = r53
            r49 = r14
            r23 = r15
            r31 = r17
            goto L8ab
        L1e2:
            r17 = r1
            r19 = r2
            r1 = r3
            r2 = r8
            r3 = r26
            r8 = r31
            r13 = 1
            r26 = 0
        L1ef:
            if (r11 <= 0) goto L1f8
            if (r32 <= 0) goto L1f8
            int r11 = r11 + (-1)
            int r32 = r32 - r15
            goto L1ef
        L1f8:
            int r14 = r32 * (-1)
            if (r11 < r9) goto L1ff
            int r11 = r9 + (-1)
            r14 = 0
        L1ff:
            r31 = r13
            bi.l r13 = new bi.l
            r13.<init>()
            r32 = r14
            int r14 = -r10
            if (r3 >= 0) goto L210
            r36 = r3
        L20d:
            r37 = r14
            goto L213
        L210:
            r36 = 0
            goto L20d
        L213:
            int r14 = r37 + r36
            int r32 = r32 + r14
            r38 = r9
            r36 = r14
            r14 = r32
            r32 = r15
            r15 = 0
        L220:
            O0.e$b r9 = r0.f25175h
            if (r14 >= 0) goto L288
            if (r11 <= 0) goto L288
            int r11 = r11 + (-1)
            r39 = r10
            O1.n r10 = r2.getLayoutDirection()
            r40 = r1
            r44 = r3
            r47 = r4
            r46 = r8
            r42 = r21
            r8 = r25
            r45 = r30
            r3 = r34
            r0 = r38
            r41 = r39
            r1 = r53
            r22 = r6
            r21 = r7
            r6 = r23
            r23 = r2
            r2 = r11
            r11 = r28
            X.l r9 = X.H.a(r1, r2, r3, r5, r6, r8, r9, r10, r11, r12)
            r34 = r3
            r4 = r5
            r5 = r6
            r7 = r8
            r10 = r11
            r1 = 0
            r13.add(r1, r9)
            int r1 = r9.f25323i
            int r15 = java.lang.Math.max(r15, r1)
            int r14 = r14 + r32
            r38 = r0
            r11 = r2
            r25 = r7
            r28 = r10
            r7 = r21
            r2 = r23
            r1 = r40
            r10 = r41
            r3 = r44
            r30 = r45
            r8 = r46
            r26 = 0
            r0 = r52
            r23 = r5
            r6 = r22
            r21 = r42
            r5 = r4
            r4 = r47
            goto L220
        L288:
            r40 = r1
            r44 = r3
            r47 = r4
            r4 = r5
            r46 = r8
            r8 = r9
            r41 = r10
            r42 = r21
            r10 = r28
            r45 = r30
            r0 = r38
            r22 = r6
            r21 = r7
            r5 = r23
            r7 = r25
            r23 = r2
            r1 = r36
            if (r14 >= r1) goto L2ab
            r14 = r1
        L2ab:
            int r14 = r14 - r1
            int r24 = r27 + r16
            if (r24 >= 0) goto L2b2
            r2 = 0
            goto L2b4
        L2b2:
            r2 = r24
        L2b4:
            int r3 = -r14
            r36 = r1
            r9 = r3
            r25 = r11
            r52 = 0
            r1 = 0
        L2bd:
            int r3 = r13.f36250c
            if (r1 >= r3) goto L2d9
            if (r9 < r2) goto L2cc
            r13.e(r1)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            r3 = r1
            r1 = r31
            goto L2d5
        L2cc:
            int r25 = r25 + 1
            int r9 = r9 + r32
            int r1 = r1 + 1
            r3 = r1
            r1 = r52
        L2d5:
            r52 = r1
            r1 = r3
            goto L2bd
        L2d9:
            r26 = r14
            r1 = r15
            r3 = r25
            r14 = r52
            r15 = r9
            r25 = r11
        L2e3:
            if (r3 >= r0) goto L349
            if (r15 < r2) goto L2fd
            if (r15 <= 0) goto L2fd
            boolean r9 = r13.isEmpty()
            if (r9 == 0) goto L2f0
            goto L2fd
        L2f0:
            r38 = r0
            r0 = r3
            r11 = r12
            r52 = r14
            r14 = r27
            r2 = r34
            r12 = r1
            goto L354
        L2fd:
            O1.n r9 = r23.getLayoutDirection()
            r38 = r0
            r28 = r2
            r11 = r12
            r52 = r14
            r14 = r36
            r0 = r53
            r12 = r1
            r1 = r3
            r2 = r34
            X.l r9 = X.H.a(r0, r1, r2, r4, r5, r7, r8, r9, r10, r11)
            r0 = r1
            int r1 = r38 + (-1)
            if (r0 != r1) goto L31c
            r30 = r10
            goto L31e
        L31c:
            r30 = r32
        L31e:
            int r15 = r15 + r30
            if (r15 > r14) goto L330
            if (r0 == r1) goto L330
            int r1 = r0 + 1
            int r26 = r26 - r32
            kotlin.Unit r9 = kotlin.Unit.f62964a
            r25 = r1
            r1 = r12
            r9 = r31
            goto L33b
        L330:
            int r1 = r9.f25323i
            int r1 = java.lang.Math.max(r12, r1)
            r13.addLast(r9)
            r9 = r52
        L33b:
            int r0 = r0 + 1
            r34 = r2
            r12 = r11
            r36 = r14
            r2 = r28
            r3 = r0
            r14 = r9
            r0 = r38
            goto L2e3
        L349:
            r38 = r0
            r0 = r3
            r11 = r12
            r52 = r14
            r2 = r34
            r12 = r1
            r14 = r27
        L354:
            if (r15 >= r14) goto L39f
            int r1 = r14 - r15
            int r26 = r26 - r1
            int r15 = r15 + r1
            r1 = r26
            r9 = r41
        L35f:
            if (r1 >= r9) goto L38d
            if (r25 <= 0) goto L38d
            int r25 = r25 + (-1)
            r39 = r9
            O1.n r9 = r23.getLayoutDirection()
            r27 = r1
            r26 = r15
            r1 = r25
            r15 = r0
            r0 = r53
            X.l r9 = X.H.a(r0, r1, r2, r4, r5, r7, r8, r9, r10, r11)
            r0 = 0
            r13.add(r0, r9)
            int r0 = r9.f25323i
            int r12 = java.lang.Math.max(r12, r0)
            int r0 = r27 + r32
            r25 = r1
            r9 = r39
            r1 = r0
            r0 = r15
            r15 = r26
            goto L35f
        L38d:
            r27 = r1
            r39 = r9
            r26 = r15
            r15 = r0
            if (r27 >= 0) goto L39a
            int r0 = r26 + r27
            r1 = 0
            goto L3a6
        L39a:
            r0 = r26
            r1 = r27
            goto L3a6
        L39f:
            r9 = r15
            r39 = r41
            r15 = r0
            r0 = r9
            r1 = r26
        L3a6:
            if (r1 < 0) goto L3a9
            goto L3ae
        L3a9:
            java.lang.String r9 = "invalid currentFirstPageScrollOffset"
            R.d.a(r9)
        L3ae:
            int r9 = -r1
            java.lang.Object r26 = r13.first()
            X.l r26 = (X.C2685l) r26
            r27 = r12
            r12 = r44
            r28 = r0
            if (r39 > 0) goto L3c9
            if (r12 >= 0) goto L3c0
            goto L3c9
        L3c0:
            r34 = r2
        L3c2:
            r3 = r32
        L3c4:
            r0 = r26
            r26 = r1
            goto L3f0
        L3c9:
            int r0 = r13.d()
            r34 = r2
            r2 = 0
        L3d0:
            if (r2 >= r0) goto L3c2
            if (r1 == 0) goto L3c2
            r3 = r32
            if (r3 > r1) goto L3c4
            r30 = r0
            int r0 = p042bi.o.s(r13)
            if (r2 == r0) goto L3c4
            int r1 = r1 - r3
            int r2 = r2 + 1
            java.lang.Object r0 = r13.get(r2)
            r26 = r0
            X.l r26 = (X.C2685l) r26
            r32 = r3
            r0 = r30
            goto L3d0
        L3f0:
            int r1 = r25 - r46
            r2 = 0
            int r1 = java.lang.Math.max(r2, r1)
            int r2 = r25 + (-1)
            if (r1 > r2) goto L446
            r25 = 0
        L3fd:
            if (r25 != 0) goto L404
            java.util.ArrayList r25 = new java.util.ArrayList
            r25.<init>()
        L404:
            r30 = r15
            r15 = r25
            r25 = r9
            O1.n r9 = r23.getLayoutDirection()
            r48 = r3
            r44 = r12
            r32 = r13
            r12 = r46
            r13 = r0
            r0 = r53
            r50 = r14
            r14 = r1
            r1 = r2
            r2 = r34
            r34 = r50
            X.l r9 = X.H.a(r0, r1, r2, r4, r5, r7, r8, r9, r10, r11)
            r15.add(r9)
            if (r1 == r14) goto L442
            int r0 = r1 + (-1)
            r46 = r12
            r1 = r14
            r9 = r25
            r14 = r34
            r12 = r44
            r34 = r2
            r25 = r15
            r15 = r30
            r3 = r48
            r2 = r0
            r0 = r13
            r13 = r32
            goto L3fd
        L442:
            r9 = r15
        L443:
            r15 = r45
            goto L45a
        L446:
            r48 = r3
            r25 = r9
            r44 = r12
            r32 = r13
            r30 = r15
            r2 = r34
            r12 = r46
            r13 = r0
            r34 = r14
            r14 = r1
            r9 = 0
            goto L443
        L45a:
            r35 = r15
            java.util.Collection r35 = (java.util.Collection) r35
            int r0 = r35.size()
            r1 = 0
        L463:
            if (r1 >= r0) goto L49c
            java.lang.Object r36 = r15.get(r1)
            java.lang.Number r36 = (java.lang.Number) r36
            r39 = r0
            int r0 = r36.intValue()
            if (r0 >= r14) goto L491
            if (r9 != 0) goto L47a
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
        L47a:
            O1.n r36 = r23.getLayoutDirection()
            r41 = r14
            r14 = r9
            r9 = r36
            r36 = r1
            r1 = r0
            r0 = r53
            X.l r1 = X.H.a(r0, r1, r2, r4, r5, r7, r8, r9, r10, r11)
            r14.add(r1)
            r9 = r14
            goto L495
        L491:
            r36 = r1
            r41 = r14
        L495:
            int r1 = r36 + 1
            r0 = r39
            r14 = r41
            goto L463
        L49c:
            if (r9 != 0) goto L4a1
            r14 = r33
            goto L4a2
        L4a1:
            r14 = r9
        L4a2:
            r36 = r14
            java.util.Collection r36 = (java.util.Collection) r36
            int r0 = r36.size()
            r1 = r27
            r9 = 0
        L4ad:
            if (r9 >= r0) goto L4c4
            java.lang.Object r27 = r14.get(r9)
            r39 = r0
            r0 = r27
            X.l r0 = (X.C2685l) r0
            int r0 = r0.f25323i
            int r1 = java.lang.Math.max(r1, r0)
            int r9 = r9 + 1
            r0 = r39
            goto L4ad
        L4c4:
            java.lang.Object r0 = r32.last()
            X.l r0 = (X.C2685l) r0
            int r0 = r0.f25315a
            int r9 = r38 - r0
            int r9 = r9 + (-1)
            int r9 = java.lang.Math.min(r12, r9)
            int r9 = r9 + r0
            int r0 = r0 + 1
            if (r0 > r9) goto L50c
            r27 = 0
        L4db:
            if (r27 != 0) goto L4e2
            java.util.ArrayList r27 = new java.util.ArrayList
            r27.<init>()
        L4e2:
            r46 = r12
            r12 = r27
            r27 = r9
            O1.n r9 = r23.getLayoutDirection()
            r39 = r14
            r14 = r27
            r27 = r1
            r1 = r0
            r0 = r53
            X.l r9 = X.H.a(r0, r1, r2, r4, r5, r7, r8, r9, r10, r11)
            r12.add(r9)
            if (r1 == r14) goto L50a
            int r0 = r1 + 1
            r9 = r14
            r1 = r27
            r14 = r39
            r27 = r12
            r12 = r46
            goto L4db
        L50a:
            r9 = r12
            goto L514
        L50c:
            r27 = r1
            r46 = r12
            r39 = r14
            r14 = r9
            r9 = 0
        L514:
            int r12 = r35.size()
            r0 = 0
        L519:
            if (r0 >= r12) goto L585
            java.lang.Object r1 = r15.get(r0)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r35 = r0
            int r0 = r14 + 1
            if (r0 > r1) goto L569
            r0 = r38
            if (r1 >= r0) goto L558
            if (r9 != 0) goto L536
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
        L536:
            O1.n r38 = r23.getLayoutDirection()
            r41 = r14
            r14 = r9
            r9 = r38
            r38 = r41
            r41 = r12
            r12 = r0
            r0 = r53
            X.l r1 = X.H.a(r0, r1, r2, r4, r5, r7, r8, r9, r10, r11)
            r50 = r2
            r3 = r8
            r8 = r21
            r2 = r22
            r21 = r50
            r14.add(r1)
            r9 = r14
            goto L572
        L558:
            r41 = r12
            r12 = r0
            r38 = r14
            r0 = r53
        L55f:
            r50 = r2
            r3 = r8
            r8 = r21
            r2 = r22
            r21 = r50
            goto L572
        L569:
            r41 = r12
            r12 = r38
            r0 = r53
            r38 = r14
            goto L55f
        L572:
            int r1 = r35 + 1
            r0 = r1
            r14 = r38
            r38 = r12
            r12 = r41
            r50 = r21
            r22 = r2
            r21 = r8
            r8 = r3
            r2 = r50
            goto L519
        L585:
            r0 = r53
            r8 = r21
            r12 = r38
            r50 = r2
            r2 = r22
            r21 = r50
            if (r9 != 0) goto L595
            r9 = r33
        L595:
            r1 = r9
            java.util.Collection r1 = (java.util.Collection) r1
            int r3 = r1.size()
            r4 = r27
            r5 = 0
        L59f:
            if (r5 >= r3) goto L5b0
            java.lang.Object r6 = r9.get(r5)
            X.l r6 = (X.C2685l) r6
            int r6 = r6.f25323i
            int r4 = java.lang.Math.max(r4, r6)
            int r5 = r5 + 1
            goto L59f
        L5b0:
            java.lang.Object r3 = r32.first()
            boolean r3 = kotlin.jvm.internal.l.c(r13, r3)
            if (r3 == 0) goto L5c9
            boolean r3 = r39.isEmpty()
            if (r3 == 0) goto L5c9
            boolean r3 = r9.isEmpty()
            if (r3 == 0) goto L5c9
            r6 = r31
            goto L5ca
        L5c9:
            r6 = 0
        L5ca:
            O.D0 r3 = O.D0.Vertical
            if (r7 != r3) goto L5d2
            r5 = r4
        L5cf:
            r14 = r42
            goto L5d5
        L5d2:
            r5 = r28
            goto L5cf
        L5d5:
            int r11 = O1.b.g(r5, r14)
            if (r7 != r3) goto L5dd
            r4 = r28
        L5dd:
            int r14 = O1.b.f(r4, r14)
            if (r7 != r3) goto L5e8
            r3 = r2
            r2 = r14
        L5e5:
            r15 = r34
            goto L5eb
        L5e8:
            r3 = r2
            r2 = r11
            goto L5e5
        L5eb:
            int r4 = java.lang.Math.min(r2, r15)
            r5 = r28
            if (r5 >= r4) goto L5f6
            r4 = r31
            goto L5f7
        L5f6:
            r4 = 0
        L5f7:
            if (r4 == 0) goto L614
            if (r25 != 0) goto L5fc
            goto L614
        L5fc:
            r27 = r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r28 = r3
            java.lang.String r3 = "non-zero pagesScrollOffset="
            r1.<init>(r3)
            r3 = r25
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            R.d.c(r1)
            goto L61a
        L614:
            r27 = r1
            r28 = r3
            r3 = r25
        L61a:
            java.util.ArrayList r1 = new java.util.ArrayList
            int r25 = r32.d()
            int r34 = r39.size()
            int r34 = r34 + r25
            int r25 = r9.size()
            r35 = r3
            int r3 = r25 + r34
            r1.<init>(r3)
            if (r4 == 0) goto L6c8
            boolean r3 = r39.isEmpty()
            if (r3 == 0) goto L640
            boolean r3 = r9.isEmpty()
            if (r3 == 0) goto L640
            goto L645
        L640:
            java.lang.String r3 = "No extra pages"
            R.d.a(r3)
        L645:
            int r3 = r32.d()
            int[] r4 = new int[r3]
            r25 = r1
            r1 = 0
        L64e:
            if (r1 >= r3) goto L655
            r4[r1] = r10
            int r1 = r1 + 1
            goto L64e
        L655:
            int[] r1 = new int[r3]
            r34 = r5
            r3 = r23
            r23 = r6
            r6 = r44
            float r5 = r3.q1(r6)
            r27 = r3
            S.e$j r3 = new S.e$j
            r44 = r6
            r38 = r8
            r6 = 0
            r8 = 0
            r3.<init>(r5, r8, r6)
            O.D0 r5 = O.D0.Vertical
            if (r7 != r5) goto L681
            r3.b(r0, r2, r4, r1)
            r5 = r1
            r8 = r25
            r6 = r27
            r25 = r7
            r7 = r34
            goto L693
        L681:
            r0 = r3
            r3 = r4
            O1.n r4 = O1.n.Ltr
            r5 = r1
            r8 = r25
            r6 = r27
            r1 = r53
            r25 = r7
            r7 = r34
            r0.c(r1, r2, r3, r4, r5)
        L693:
            ui.f r0 = p042bi.n.T(r5)
            int r1 = r0.f76976a
            int r2 = r0.f76977b
            int r0 = r0.f76978c
            if (r0 <= 0) goto L6a1
            if (r1 <= r2) goto L6a5
        L6a1:
            if (r0 >= 0) goto L6c5
            if (r2 > r1) goto L6c5
        L6a5:
            r3 = r5[r1]
            r4 = r32
            java.lang.Object r27 = r4.get(r1)
            r28 = r0
            r0 = r27
            X.l r0 = (X.C2685l) r0
            r0.c(r3, r11, r14)
            r8.add(r0)
            if (r1 == r2) goto L6c2
            int r1 = r1 + r28
            r32 = r4
            r0 = r28
            goto L6a5
        L6c2:
            r3 = r39
            goto L725
        L6c5:
            r4 = r32
            goto L6c2
        L6c8:
            r4 = r23
            r23 = r6
            r6 = r4
            r25 = r7
            r38 = r8
            r4 = r32
            r8 = r1
            r7 = r5
            int r0 = r36.size()
            r1 = r35
            r2 = 0
        L6dc:
            if (r2 >= r0) goto L6f1
            r3 = r39
            java.lang.Object r5 = r3.get(r2)
            X.l r5 = (X.C2685l) r5
            int r1 = r1 - r28
            r5.c(r1, r11, r14)
            r8.add(r5)
            int r2 = r2 + 1
            goto L6dc
        L6f1:
            r3 = r39
            int r0 = r4.d()
            r1 = r35
            r2 = 0
        L6fa:
            if (r2 >= r0) goto L70d
            java.lang.Object r5 = r4.get(r2)
            X.l r5 = (X.C2685l) r5
            r5.c(r1, r11, r14)
            r8.add(r5)
            int r1 = r1 + r28
            int r2 = r2 + 1
            goto L6fa
        L70d:
            int r0 = r27.size()
            r2 = 0
        L712:
            if (r2 >= r0) goto L725
            java.lang.Object r5 = r9.get(r2)
            X.l r5 = (X.C2685l) r5
            r5.c(r1, r11, r14)
            r8.add(r5)
            int r1 = r1 + r28
            int r2 = r2 + 1
            goto L712
        L725:
            if (r23 == 0) goto L72b
            r1 = r8
        L728:
            r39 = r3
            goto L76c
        L72b:
            java.util.ArrayList r1 = new java.util.ArrayList
            int r0 = r8.size()
            r1.<init>(r0)
            int r0 = r8.size()
            r2 = 0
        L739:
            if (r2 >= r0) goto L728
            java.lang.Object r5 = r8.get(r2)
            r23 = r0
            r0 = r5
            X.l r0 = (X.C2685l) r0
            r27 = r2
            int r2 = r0.f25315a
            java.lang.Object r28 = r4.first()
            r39 = r3
            r3 = r28
            X.l r3 = (X.C2685l) r3
            int r3 = r3.f25315a
            if (r2 < r3) goto L765
            java.lang.Object r2 = r4.last()
            X.l r2 = (X.C2685l) r2
            int r2 = r2.f25315a
            int r0 = r0.f25315a
            if (r0 > r2) goto L765
            r1.add(r5)
        L765:
            int r2 = r27 + 1
            r0 = r23
            r3 = r39
            goto L739
        L76c:
            boolean r0 = r39.isEmpty()
            if (r0 == 0) goto L775
            r0 = r33
            goto L7a6
        L775:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r2 = r8.size()
            r0.<init>(r2)
            int r2 = r8.size()
            r3 = 0
        L783:
            if (r3 >= r2) goto L7a6
            java.lang.Object r5 = r8.get(r3)
            r23 = r2
            r2 = r5
            X.l r2 = (X.C2685l) r2
            int r2 = r2.f25315a
            java.lang.Object r27 = r4.first()
            r28 = r3
            r3 = r27
            X.l r3 = (X.C2685l) r3
            int r3 = r3.f25315a
            if (r2 >= r3) goto L7a1
            r0.add(r5)
        L7a1:
            int r3 = r28 + 1
            r2 = r23
            goto L783
        L7a6:
            boolean r2 = r9.isEmpty()
            if (r2 == 0) goto L7af
        L7ac:
            r23 = r0
            goto L7e5
        L7af:
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r8.size()
            r2.<init>(r3)
            int r3 = r8.size()
            r5 = 0
        L7bd:
            if (r5 >= r3) goto L7e2
            java.lang.Object r9 = r8.get(r5)
            r23 = r0
            r0 = r9
            X.l r0 = (X.C2685l) r0
            int r0 = r0.f25315a
            java.lang.Object r27 = r4.last()
            r28 = r3
            r3 = r27
            X.l r3 = (X.C2685l) r3
            int r3 = r3.f25315a
            if (r0 <= r3) goto L7db
            r2.add(r9)
        L7db:
            int r5 = r5 + 1
            r0 = r23
            r3 = r28
            goto L7bd
        L7e2:
            r33 = r2
            goto L7ac
        L7e5:
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L7ed
            r9 = 0
            goto L831
        L7ed:
            r0 = 0
            java.lang.Object r2 = r1.get(r0)
            r0 = r2
            X.l r0 = (X.C2685l) r0
            int r0 = r0.f25325k
            r17.getClass()
            float r0 = (float) r0
            float r0 = r0 - r38
            float r0 = java.lang.Math.abs(r0)
            float r0 = -r0
            int r3 = p042bi.o.s(r1)
            r4 = r31
            if (r4 > r3) goto L82e
            r4 = r2
            r2 = 1
        L80c:
            java.lang.Object r5 = r1.get(r2)
            r9 = r5
            X.l r9 = (X.C2685l) r9
            int r9 = r9.f25325k
            float r9 = (float) r9
            float r9 = r9 - r38
            float r9 = java.lang.Math.abs(r9)
            float r9 = -r9
            int r27 = java.lang.Float.compare(r0, r9)
            if (r27 >= 0) goto L825
            r4 = r5
            r0 = r9
        L825:
            r31 = 1
            if (r2 == r3) goto L82c
            int r2 = r2 + 1
            goto L80c
        L82c:
            r9 = r4
            goto L831
        L82e:
            r31 = r4
            r9 = r2
        L831:
            X.l r9 = (X.C2685l) r9
            r17.getClass()
            if (r9 == 0) goto L83d
            int r0 = r9.f25325k
        L83a:
            r3 = r48
            goto L83f
        L83d:
            r0 = 0
            goto L83a
        L83f:
            if (r3 != 0) goto L844
            r0 = 0
            r2 = 0
            goto L852
        L844:
            r2 = 0
            int r0 = 0 - r0
            float r0 = (float) r0
            float r3 = (float) r3
            float r0 = r0 / r3
            r3 = -1090519040(0xffffffffbf000000, float:-0.5)
            r4 = 1056964608(0x3f000000, float:0.5)
            float r0 = p425ui.j.g(r0, r3, r4)
        L852:
            X.G r3 = new X.G
            r4 = r40
            z0.t0<kotlin.Unit> r5 = r4.f25226D
            r3.<init>(r5, r2, r8)
            int r11 = r11 + r29
            r5 = r3
            r2 = r54
            int r8 = O1.b.g(r11, r2)
            int r14 = r14 + r20
            int r2 = O1.b.f(r14, r2)
            r3 = r47
            m1.b0 r2 = r6.G0(r8, r2, r3, r5)
            r3 = r30
            if (r3 < r12) goto L87e
            if (r7 <= r15) goto L877
            goto L87e
        L877:
            r28 = r10
            r10 = r9
            r9 = r13
            r13 = 0
        L87c:
            r11 = r0
            goto L885
        L87e:
            r28 = r10
            r10 = r9
            r9 = r13
            r13 = r31
            goto L87c
        L885:
            X.J r0 = new X.J
            r20 = r53
            r15 = r2
            r49 = r4
            r4 = r16
            r14 = r17
            r17 = r23
            r7 = r24
            r5 = r25
            r12 = r26
            r2 = r28
            r18 = r33
            r3 = r44
            r8 = r46
            r16 = r52
            r23 = r6
            r6 = r37
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r1 = r20
        L8ab:
            boolean r2 = r23.k0()
            r14 = r49
            r6 = 0
            r14.h(r0, r2, r6)
            X.q r2 = r14.w
            java.lang.Object r3 = r0.f25179a
            java.lang.String r4 = "compose:pager:cache_window:keepAroundItems"
            android.os.Trace.beginSection(r4)
            boolean r4 = r2.a()     // Catch: java.lang.Throwable -> L8ff
            if (r4 == 0) goto L8f9
            r4 = r3
            java.util.Collection r4 = (java.util.Collection) r4     // Catch: java.lang.Throwable -> L8ff
            boolean r4 = r4.isEmpty()     // Catch: java.lang.Throwable -> L8ff
            if (r4 != 0) goto L8f9
            java.lang.Object r4 = p042bi.v.b0(r3)     // Catch: java.lang.Throwable -> L8ff
            X.m r4 = (X.InterfaceC2686m) r4     // Catch: java.lang.Throwable -> L8ff
            int r4 = r4.getIndex()     // Catch: java.lang.Throwable -> L8ff
            java.lang.Object r3 = p042bi.v.l0(r3)     // Catch: java.lang.Throwable -> L8ff
            X.m r3 = (X.InterfaceC2686m) r3     // Catch: java.lang.Throwable -> L8ff
            int r3 = r3.getIndex()     // Catch: java.lang.Throwable -> L8ff
            int r5 = r2.f24486c     // Catch: java.lang.Throwable -> L8ff
        L8e3:
            if (r5 >= r4) goto L8eb
            r1.b(r5)     // Catch: java.lang.Throwable -> L8ff
            int r5 = r5 + 1
            goto L8e3
        L8eb:
            int r3 = r3 + 1
            int r2 = r2.f24487d     // Catch: java.lang.Throwable -> L8ff
            if (r3 > r2) goto L8f9
        L8f1:
            r1.b(r3)     // Catch: java.lang.Throwable -> L8ff
            if (r3 == r2) goto L8f9
            int r3 = r3 + 1
            goto L8f1
        L8f9:
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L8ff
            android.os.Trace.endSection()
            return r0
        L8ff:
            r0 = move-exception
            android.os.Trace.endSection()
            throw r0
        L904:
            r0 = move-exception
            M0.g.a.d(r7, r1, r9)
            throw r0
    }
}
