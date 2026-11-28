package U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u implements W.V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U.L f21707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f21708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S.T0 f21709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p445vi.m f21710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S.C2057e.m f21711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S.C2057e.InterfaceC0196e f21712f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Nj.G f21713g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ V0.I f21714h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ W.K0.a f21715i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ O0.e.a f21716j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ O0.e.b f21717k;

    public u(U.L r1, boolean r2, S.T0 r3, p445vi.m r4, S.C2057e.m r5, S.C2057e.InterfaceC0196e r6, Nj.G r7, V0.I r8, W.K0.a r9, O0.e.a r10, O0.e.b r11) {
            r0 = this;
            r0.<init>()
            r0.f21707a = r1
            r0.f21708b = r2
            r0.f21709c = r3
            r0.f21710d = r4
            r0.f21711e = r5
            r0.f21712f = r6
            r0.f21713g = r7
            r0.f21714h = r8
            r0.f21715i = r9
            r0.f21716j = r10
            r0.f21717k = r11
            return
    }

    @Override // W.V
    public final p252m1.InterfaceC5436b0 a(W.X r59, long r60) {
            r58 = this;
            r0 = r58
            r9 = r59
            r1 = r60
            U.L r5 = r0.f21707a
            z0.t0<kotlin.Unit> r6 = r5.f21620s
            r6.getValue()
            boolean r6 = r5.f21604b
            m1.N0 r7 = r9.f24445b
            if (r6 != 0) goto L1d
            boolean r6 = r7.k0()
            if (r6 == 0) goto L1a
            goto L1d
        L1a:
            r18 = 0
            goto L1f
        L1d:
            r18 = 1
        L1f:
            boolean r6 = r0.f21708b
            if (r6 == 0) goto L26
            O.D0 r8 = O.D0.Vertical
            goto L28
        L26:
            O.D0 r8 = O.D0.Horizontal
        L28:
            p378s7.x.c(r1, r8)
            S.T0 r8 = r0.f21709c
            if (r6 == 0) goto L3c
            O1.n r10 = r7.getLayoutDirection()
            float r10 = r8.c(r10)
            int r10 = r7.x0(r10)
            goto L48
        L3c:
            O1.n r10 = r7.getLayoutDirection()
            float r10 = S.O0.d(r8, r10)
            int r10 = r7.x0(r10)
        L48:
            if (r6 == 0) goto L57
            O1.n r11 = r7.getLayoutDirection()
            float r11 = r8.b(r11)
            int r11 = r7.x0(r11)
            goto L63
        L57:
            O1.n r11 = r7.getLayoutDirection()
            float r11 = S.O0.c(r8, r11)
            int r11 = r7.x0(r11)
        L63:
            float r12 = r8.f18671c
            int r12 = r7.x0(r12)
            float r8 = r8.f18673e
            int r8 = r7.x0(r8)
            int r8 = r8 + r12
            int r13 = r10 + r11
            if (r6 == 0) goto L76
            r14 = r8
            goto L77
        L76:
            r14 = r13
        L77:
            if (r6 == 0) goto L7c
            r24 = r12
            goto L83
        L7c:
            if (r6 != 0) goto L81
            r24 = r10
            goto L83
        L81:
            r24 = r11
        L83:
            int r17 = r14 - r24
            int r11 = -r13
            int r14 = -r8
            long r14 = O1.b.i(r11, r14, r1)
            vi.m r11 = r0.f21710d
            java.lang.Object r11 = r11.invoke()
            U.m r11 = (U.InterfaceC2413m) r11
            U.e r3 = r11.e()
            int r4 = O1.a.h(r14)
            int r1 = O1.a.g(r14)
            z0.A0 r2 = r3.f21657a
            r2.f(r4)
            z0.A0 r2 = r3.f21658b
            r2.f(r1)
            S.e$e r1 = r0.f21712f
            java.lang.String r20 = "null verticalArrangement when isVertical == true"
            S.e$m r2 = r0.f21711e
            if (r6 == 0) goto Lc1
            if (r2 == 0) goto Lb8
            float r3 = r2.a()
            goto Lc7
        Lb8:
            R.d.b(r20)
            ai.h r0 = new ai.h
            r0.<init>()
            throw r0
        Lc1:
            if (r1 == 0) goto L7ec
            float r3 = r1.a()
        Lc7:
            int r3 = r7.x0(r3)
            r4 = r7
            int r7 = r11.getItemCount()
            if (r6 == 0) goto Ldc
            int r6 = O1.a.g(r60)
            int r6 = r6 - r8
        Ld7:
            r21 = r1
            r22 = r2
            goto Le2
        Ldc:
            int r6 = O1.a.h(r60)
            int r6 = r6 - r13
            goto Ld7
        Le2:
            long r1 = (long) r10
            r23 = 32
            long r1 = r1 << r23
            r25 = r1
            long r1 = (long) r12
            r27 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r27
            long r1 = r25 | r1
            r12 = r8
            r10 = r13
            r8 = r3
            r56 = r14
            r13 = r1
            r2 = r56
            U.t r1 = new U.t
            r15 = r4
            boolean r4 = r0.f21708b
            O0.e$a r9 = r0.f21716j
            r25 = r10
            O0.e$b r10 = r0.f21717k
            r26 = r15
            U.L r15 = r0.f21707a
            r31 = r5
            r36 = r6
            r5 = r11
            r33 = r12
            r12 = r17
            r35 = r22
            r11 = r24
            r34 = r25
            r32 = r26
            r6 = r59
            r1.<init>(r2, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15)
            r14 = r1
            r1 = r2
            r3 = r8
            r25 = r12
            r8 = r7
            r7 = r11
            M0.g r4 = M0.g.a.a()
            r37 = 0
            if (r4 == 0) goto L134
            oi.l r6 = r4.e()
            goto L136
        L134:
            r6 = r37
        L136:
            M0.g r9 = M0.g.a.b(r4)
            int r10 = r31.h()     // Catch: java.lang.Throwable -> L7e7
            r11 = r31
            U.F r12 = r11.f21607e     // Catch: java.lang.Throwable -> L7e7
            java.lang.Object r13 = r12.f21590d     // Catch: java.lang.Throwable -> L7e7
            int r13 = G.b.j(r10, r5, r13)     // Catch: java.lang.Throwable -> L7e7
            if (r10 == r13) goto L154
            z0.A0 r15 = r12.f21587a     // Catch: java.lang.Throwable -> L7e7
            r15.f(r13)     // Catch: java.lang.Throwable -> L7e7
            W.a0 r12 = r12.f21591e     // Catch: java.lang.Throwable -> L7e7
            r12.d(r10)     // Catch: java.lang.Throwable -> L7e7
        L154:
            int r10 = r11.i()     // Catch: java.lang.Throwable -> L7e7
            kotlin.Unit r12 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L7e7
            M0.g.a.d(r4, r9, r6)
            W.e0 r4 = r11.f21619r
            W.k r6 = r11.f21616o
            java.util.List r4 = W.C2658q.a(r5, r4, r6)
            boolean r5 = r32.k0()
            if (r5 != 0) goto L17f
            if (r18 != 0) goto L16e
            goto L17f
        L16e:
            W.h0 r5 = r11.w
            I.n<java.lang.Float, I.o> r5 = r5.f24510b
            z0.C0 r5 = r5.f6803b
            java.lang.Object r5 = r5.getValue()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            goto L181
        L17f:
            float r5 = r11.f21610h
        L181:
            boolean r16 = r32.k0()
            if (r7 < 0) goto L188
            goto L18d
        L188:
            java.lang.String r6 = "invalid beforeContentPadding"
            R.d.a(r6)
        L18d:
            if (r25 < 0) goto L190
            goto L195
        L190:
            java.lang.String r6 = "invalid afterContentPadding"
            R.d.a(r6)
        L195:
            bi.x r6 = p042bi.x.f36258a
            bi.y r9 = p042bi.y.f36259a
            r15 = r8
            W.A<U.A> r8 = r11.f21615n
            U.m r12 = r14.f21581b
            r17 = r8
            r8 = r15
            boolean r15 = r0.f21708b
            r24 = r3
            Nj.G r3 = r0.f21713g
            r19 = r3
            V0.I r3 = r0.f21714h
            r26 = r9
            r22 = r10
            r9 = 0
            if (r8 > 0) goto L24c
            r38 = r9
            int r10 = O1.a.j(r1)
            r31 = r11
            int r11 = O1.a.i(r1)
            r9 = r12
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            W.N r13 = r9.a()
            r21 = r19
            r19 = 0
            r20 = 0
            r9 = 0
            r8 = r17
            r17 = 1
            r22 = r3
            r3 = r26
            r4 = r38
            r8.d(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r17 = r8
            if (r16 != 0) goto L1f9
            long r8 = r17.b()
            boolean r0 = O1.l.b(r8, r4)
            if (r0 != 0) goto L1f9
            long r4 = r8 >> r23
            int r0 = (int) r4
            int r10 = O1.b.g(r0, r1)
            long r4 = r8 & r27
            int r0 = (int) r4
            int r11 = O1.b.f(r0, r1)
        L1f9:
            U.x r0 = new U.x
            r1 = 0
            r0.<init>(r1)
            int r10 = r10 + r34
            r4 = r60
            int r2 = O1.b.g(r10, r4)
            int r11 = r11 + r33
            int r4 = O1.b.f(r11, r4)
            r5 = r32
            m1.b0 r0 = r5.G0(r2, r4, r3, r0)
            int r13 = -r7
            r10 = r36
            int r2 = r10 + r25
            if (r15 == 0) goto L221
            O.D0 r3 = O.D0.Vertical
        L21c:
            r16 = r3
            r15 = r5
            r5 = r0
            goto L224
        L221:
            O.D0 r3 = O.D0.Horizontal
            goto L21c
        L224:
            U.z r0 = new U.z
            r12 = r6
            r6 = 0
            r32 = r15
            r15 = 0
            r29 = r1
            r1 = 0
            r3 = r2
            r2 = 0
            r4 = r3
            r3 = 0
            r7 = r4
            r4 = 0
            r8 = r7
            r7 = 0
            long r10 = r14.f21583d
            r9 = r59
            r14 = r8
            r8 = r21
            r18 = r24
            r17 = r25
            r40 = r31
            r41 = r32
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r16, r17, r18)
            r55 = r40
            goto L7da
        L24c:
            r40 = r11
            r9 = r12
            r11 = r22
            r29 = r24
            r41 = r32
            r10 = r36
            r22 = r3
            r12 = r6
            r3 = r26
            r6 = r59
            r0 = 1
            if (r13 < r8) goto L264
            int r13 = r8 + (-1)
            r11 = 0
        L264:
            int r24 = java.lang.Math.round(r5)
            int r11 = r11 - r24
            if (r13 != 0) goto L271
            if (r11 >= 0) goto L271
            int r24 = r24 + r11
            r11 = 0
        L271:
            r30 = r0
            bi.l r0 = new bi.l
            r0.<init>()
            r26 = r9
            int r9 = -r7
            if (r29 >= 0) goto L282
            r31 = r29
        L27f:
            r32 = r3
            goto L285
        L282:
            r31 = 0
            goto L27f
        L285:
            int r3 = r9 + r31
            int r11 = r11 + r3
            r31 = r13
            r13 = r11
            r11 = 0
        L28c:
            if (r13 >= 0) goto L2b2
            if (r31 <= 0) goto L2b2
            r36 = r5
            int r5 = r31 + (-1)
            r38 = r9
            U.A r9 = U.B.F(r14, r5)
            r39 = r12
            r12 = 0
            r0.add(r12, r9)
            int r12 = r9.f21576s
            int r11 = java.lang.Math.max(r11, r12)
            int r9 = r9.f21575r
            int r13 = r13 + r9
            r31 = r5
            r5 = r36
            r9 = r38
            r12 = r39
            goto L28c
        L2b2:
            r36 = r5
            r38 = r9
            r39 = r12
            if (r13 >= r3) goto L2bf
            int r5 = r3 - r13
            int r24 = r24 - r5
            r13 = r3
        L2bf:
            r5 = r24
            int r13 = r13 - r3
            int r43 = r10 + r25
            if (r43 >= 0) goto L2c8
            r9 = 0
            goto L2ca
        L2c8:
            r9 = r43
        L2ca:
            int r12 = -r13
            r44 = r11
            r11 = r12
            r46 = r13
            r45 = r31
            r12 = 0
            r24 = 0
        L2d5:
            int r13 = r0.f36250c
            if (r12 >= r13) goto L2f1
            if (r11 < r9) goto L2e3
            r0.e(r12)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            r24 = r30
            goto L2d5
        L2e3:
            int r45 = r45 + 1
            java.lang.Object r13 = r0.get(r12)
            U.A r13 = (U.A) r13
            int r13 = r13.f21575r
            int r11 = r11 + r13
            int r12 = r12 + 1
            goto L2d5
        L2f1:
            r12 = r31
            r31 = r24
            r24 = r12
            r12 = r44
            r13 = r45
        L2fb:
            if (r13 >= r8) goto L30a
            if (r11 < r9) goto L307
            if (r11 <= 0) goto L307
            boolean r44 = r0.isEmpty()
            if (r44 == 0) goto L30a
        L307:
            r44 = r8
            goto L30d
        L30a:
            r44 = r8
            goto L33c
        L30d:
            U.A r8 = U.B.F(r14, r13)
            r45 = r9
            int r9 = r8.f21575r
            int r11 = r11 + r9
            r47 = r3
            if (r11 > r3) goto L329
            int r3 = r44 + (-1)
            if (r13 == r3) goto L329
            int r3 = r13 + 1
            int r46 = r46 - r9
            kotlin.Unit r8 = kotlin.Unit.f62964a
            r24 = r3
            r31 = r30
            goto L333
        L329:
            int r3 = r8.f21576s
            int r3 = java.lang.Math.max(r12, r3)
            r0.addLast(r8)
            r12 = r3
        L333:
            int r13 = r13 + 1
            r8 = r44
            r9 = r45
            r3 = r47
            goto L2fb
        L33c:
            if (r11 >= r10) goto L378
            int r3 = r10 - r11
            int r46 = r46 - r3
            int r11 = r11 + r3
            r8 = r46
        L345:
            if (r8 >= r7) goto L367
            if (r24 <= 0) goto L367
            int r9 = r24 + (-1)
            r45 = r3
            U.A r3 = U.B.F(r14, r9)
            r47 = r7
            r7 = 0
            r0.add(r7, r3)
            int r7 = r3.f21576s
            int r12 = java.lang.Math.max(r12, r7)
            int r3 = r3.f21575r
            int r8 = r8 + r3
            r24 = r9
            r3 = r45
            r7 = r47
            goto L345
        L367:
            r45 = r3
            r47 = r7
            int r3 = r5 + r45
            if (r8 >= 0) goto L375
            int r3 = r3 + r8
            int r11 = r11 + r8
            r7 = r24
            r8 = 0
            goto L37f
        L375:
            r7 = r24
            goto L37f
        L378:
            r47 = r7
            r3 = r5
            r7 = r24
            r8 = r46
        L37f:
            int r9 = java.lang.Math.round(r36)
            int r9 = java.lang.Integer.signum(r9)
            r24 = r12
            int r12 = java.lang.Integer.signum(r3)
            if (r9 != r12) goto L39f
            int r9 = java.lang.Math.round(r36)
            int r9 = java.lang.Math.abs(r9)
            int r12 = java.lang.Math.abs(r3)
            if (r9 < r12) goto L39f
            float r9 = (float) r3
            goto L3a1
        L39f:
            r9 = r36
        L3a1:
            float r12 = r36 - r9
            r36 = 0
            if (r16 == 0) goto L3b1
            if (r3 <= r5) goto L3b1
            int r45 = (r12 > r36 ? 1 : (r12 == r36 ? 0 : -1))
            if (r45 > 0) goto L3b1
            int r3 = r3 - r5
            float r3 = (float) r3
            float r36 = r3 + r12
        L3b1:
            if (r8 < 0) goto L3b4
            goto L3b9
        L3b4:
            java.lang.String r3 = "negative currentFirstItemScrollOffset"
            R.d.a(r3)
        L3b9:
            int r3 = -r8
            java.lang.Object r5 = r0.first()
            U.A r5 = (U.A) r5
            if (r47 > 0) goto L3d0
            if (r29 >= 0) goto L3c5
            goto L3d0
        L3c5:
            r45 = r3
            r3 = r21
            r21 = r19
            r19 = r8
            r8 = r5
        L3ce:
            r12 = 0
            goto L40e
        L3d0:
            int r12 = r0.d()
            r45 = r3
            r3 = r8
            r8 = r5
            r5 = 0
        L3d9:
            if (r5 >= r12) goto L401
            java.lang.Object r46 = r0.get(r5)
            r48 = r8
            r8 = r46
            U.A r8 = (U.A) r8
            int r8 = r8.f21575r
            if (r3 == 0) goto L3fe
            if (r8 > r3) goto L3fe
            r46 = r3
            int r3 = p042bi.o.s(r0)
            if (r5 == r3) goto L405
            int r3 = r46 - r8
            int r5 = r5 + 1
            java.lang.Object r8 = r0.get(r5)
            U.A r8 = (U.A) r8
            goto L3d9
        L3fe:
            r46 = r3
            goto L405
        L401:
            r46 = r3
            r48 = r8
        L405:
            r3 = r21
            r8 = r48
            r21 = r19
            r19 = r46
            goto L3ce
        L40e:
            int r5 = java.lang.Math.max(r12, r7)
            int r7 = r7 + (-1)
            if (r5 > r7) goto L434
            r42 = r37
        L418:
            if (r42 != 0) goto L41f
            java.util.ArrayList r42 = new java.util.ArrayList
            r42.<init>()
        L41f:
            r12 = r42
            r42 = r3
            U.A r3 = U.B.F(r14, r7)
            r12.add(r3)
            if (r7 == r5) goto L438
            int r7 = r7 + (-1)
            r3 = r42
            r42 = r12
            r12 = 0
            goto L418
        L434:
            r42 = r3
            r12 = r37
        L438:
            r3 = r4
            java.util.Collection r3 = (java.util.Collection) r3
            int r7 = r3.size()
            int r7 = r7 + (-1)
            if (r7 < 0) goto L465
        L443:
            int r48 = r7 + (-1)
            java.lang.Object r7 = r4.get(r7)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            if (r7 >= r5) goto L45f
            if (r12 != 0) goto L458
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
        L458:
            U.A r7 = U.B.F(r14, r7)
            r12.add(r7)
        L45f:
            if (r48 >= 0) goto L462
            goto L465
        L462:
            r7 = r48
            goto L443
        L465:
            if (r12 != 0) goto L469
            r12 = r39
        L469:
            r5 = r12
            java.util.Collection r5 = (java.util.Collection) r5
            int r7 = r5.size()
            r48 = r24
            r24 = r5
            r5 = r48
            r48 = r3
            r3 = 0
        L479:
            if (r3 >= r7) goto L48e
            java.lang.Object r49 = r12.get(r3)
            r50 = r3
            r3 = r49
            U.A r3 = (U.A) r3
            int r3 = r3.f21576s
            int r5 = java.lang.Math.max(r5, r3)
            int r3 = r50 + 1
            goto L479
        L48e:
            java.lang.Object r3 = p042bi.v.l0(r0)
            U.A r3 = (U.A) r3
            int r3 = r3.f21559a
            int r7 = r44 + (-1)
            int r3 = java.lang.Math.min(r3, r7)
            java.lang.Object r7 = p042bi.v.l0(r0)
            U.A r7 = (U.A) r7
            int r7 = r7.f21559a
            int r7 = r7 + 1
            if (r7 > r3) goto L4c9
            r49 = r37
        L4aa:
            if (r49 != 0) goto L4b1
            java.util.ArrayList r49 = new java.util.ArrayList
            r49.<init>()
        L4b1:
            r50 = r5
            r5 = r49
            r49 = r13
            U.A r13 = U.B.F(r14, r7)
            r5.add(r13)
            if (r7 == r3) goto L4cf
            int r7 = r7 + 1
            r13 = r49
            r49 = r5
            r5 = r50
            goto L4aa
        L4c9:
            r50 = r5
            r49 = r13
            r5 = r37
        L4cf:
            if (r5 == 0) goto L4e3
            java.lang.Object r7 = p042bi.v.l0(r5)
            U.A r7 = (U.A) r7
            int r7 = r7.f21559a
            if (r7 <= r3) goto L4e3
            java.lang.Object r3 = p042bi.v.l0(r5)
            U.A r3 = (U.A) r3
            int r3 = r3.f21559a
        L4e3:
            int r7 = r48.size()
            r13 = r5
            r5 = 0
        L4e9:
            if (r5 >= r7) goto L50c
            java.lang.Object r48 = r4.get(r5)
            java.lang.Number r48 = (java.lang.Number) r48
            r51 = r4
            int r4 = r48.intValue()
            if (r4 <= r3) goto L507
            if (r13 != 0) goto L500
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
        L500:
            U.A r4 = U.B.F(r14, r4)
            r13.add(r4)
        L507:
            int r5 = r5 + 1
            r4 = r51
            goto L4e9
        L50c:
            if (r13 != 0) goto L510
            r13 = r39
        L510:
            r3 = r13
            java.util.Collection r3 = (java.util.Collection) r3
            int r4 = r3.size()
            r7 = r50
            r5 = 0
        L51a:
            if (r5 >= r4) goto L531
            java.lang.Object r39 = r13.get(r5)
            r48 = r3
            r3 = r39
            U.A r3 = (U.A) r3
            int r3 = r3.f21576s
            int r7 = java.lang.Math.max(r7, r3)
            int r5 = r5 + 1
            r3 = r48
            goto L51a
        L531:
            r48 = r3
            java.lang.Object r3 = r0.first()
            boolean r3 = kotlin.jvm.internal.l.c(r8, r3)
            if (r3 == 0) goto L54c
            boolean r3 = r12.isEmpty()
            if (r3 == 0) goto L54c
            boolean r3 = r13.isEmpty()
            if (r3 == 0) goto L54c
            r39 = r30
            goto L54e
        L54c:
            r39 = 0
        L54e:
            if (r15 == 0) goto L552
            r3 = r7
            goto L553
        L552:
            r3 = r11
        L553:
            int r3 = O1.b.g(r3, r1)
            if (r15 == 0) goto L55a
            r7 = r11
        L55a:
            int r7 = O1.b.f(r7, r1)
            r4 = r3
            if (r15 == 0) goto L562
            r3 = r7
        L562:
            int r5 = java.lang.Math.min(r3, r10)
            if (r11 >= r5) goto L56b
            r5 = r30
            goto L56c
        L56b:
            r5 = 0
        L56c:
            if (r5 == 0) goto L576
            if (r45 != 0) goto L571
            goto L576
        L571:
            java.lang.String r50 = "non-zero itemsScrollOffset"
            R.d.c(r50)
        L576:
            r50 = r8
            java.util.ArrayList r8 = new java.util.ArrayList
            int r51 = r0.d()
            int r52 = r12.size()
            int r52 = r52 + r51
            int r51 = r13.size()
            r53 = r1
            int r1 = r51 + r52
            r8.<init>(r1)
            if (r5 == 0) goto L617
            boolean r1 = r12.isEmpty()
            if (r1 == 0) goto L59e
            boolean r1 = r13.isEmpty()
            if (r1 == 0) goto L59e
            goto L5a3
        L59e:
            java.lang.String r1 = "no extra items"
            R.d.a(r1)
        L5a3:
            int r1 = r0.d()
            r2 = r4
            int[] r4 = new int[r1]
            r5 = 0
        L5ab:
            if (r5 >= r1) goto L5ba
            java.lang.Object r12 = r0.get(r5)
            U.A r12 = (U.A) r12
            int r12 = r12.f21573p
            r4[r5] = r12
            int r5 = r5 + 1
            goto L5ab
        L5ba:
            int[] r1 = new int[r1]
            if (r15 == 0) goto L5d3
            r5 = r35
            if (r5 == 0) goto L5ca
            r5.b(r6, r3, r4, r1)
            r6 = r1
            r20 = r10
            r10 = r2
            goto L5e1
        L5ca:
            R.d.b(r20)
            ai.h r0 = new ai.h
            r0.<init>()
            throw r0
        L5d3:
            if (r42 == 0) goto L60c
            O1.n r5 = O1.n.Ltr
            r20 = r10
            r10 = r2
            r2 = r6
            r6 = r1
            r1 = r42
            r1.c(r2, r3, r4, r5, r6)
        L5e1:
            ui.f r1 = p042bi.n.T(r6)
            int r2 = r1.f76976a
            int r3 = r1.f76977b
            int r1 = r1.f76978c
            if (r1 <= 0) goto L5ef
            if (r2 <= r3) goto L5f3
        L5ef:
            if (r1 >= 0) goto L605
            if (r3 > r2) goto L605
        L5f3:
            r4 = r6[r2]
            java.lang.Object r5 = r0.get(r2)
            U.A r5 = (U.A) r5
            r5.h(r4, r10, r7)
            r8.add(r5)
            if (r2 == r3) goto L605
            int r2 = r2 + r1
            goto L5f3
        L605:
            r4 = r9
            r1 = r32
            r2 = r53
            goto L676
        L60c:
            java.lang.String r0 = "null horizontalArrangement when isVertical == false"
            R.d.b(r0)
            ai.h r0 = new ai.h
            r0.<init>()
            throw r0
        L617:
            r20 = r10
            r1 = r32
            r2 = r53
            r10 = r4
            int r4 = r24.size()
            r6 = r45
            r5 = 0
        L625:
            if (r5 >= r4) goto L641
            java.lang.Object r24 = r12.get(r5)
            r32 = r4
            r4 = r24
            U.A r4 = (U.A) r4
            r24 = r5
            int r5 = r4.f21575r
            int r6 = r6 - r5
            r4.h(r6, r10, r7)
            r8.add(r4)
            int r5 = r24 + 1
            r4 = r32
            goto L625
        L641:
            int r4 = r0.d()
            r6 = r45
            r5 = 0
        L648:
            if (r5 >= r4) goto L65c
            java.lang.Object r12 = r0.get(r5)
            U.A r12 = (U.A) r12
            r12.h(r6, r10, r7)
            r8.add(r12)
            int r12 = r12.f21575r
            int r6 = r6 + r12
            int r5 = r5 + 1
            goto L648
        L65c:
            int r4 = r48.size()
            r5 = 0
        L661:
            if (r5 >= r4) goto L675
            java.lang.Object r12 = r13.get(r5)
            U.A r12 = (U.A) r12
            r12.h(r6, r10, r7)
            r8.add(r12)
            int r12 = r12.f21575r
            int r6 = r6 + r12
            int r5 = r5 + 1
            goto L661
        L675:
            r4 = r9
        L676:
            int r9 = (int) r4
            W.N r13 = r26.a()
            r12 = r8
            r8 = r17
            r17 = 1
            r5 = r4
            r6 = r20
            r4 = r49
            r20 = r11
            r11 = r7
            r7 = r44
            r8.d(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r17 = r8
            r13 = r12
            r8 = r16
            r46 = r19
            r12 = r20
            r9 = r21
            r16 = r0
            r32 = r1
            if (r8 != 0) goto L6ee
            long r0 = r17.b()
            r17 = r8
            r18 = r9
            r8 = 0
            boolean r8 = O1.l.b(r0, r8)
            if (r8 != 0) goto L6f2
            if (r15 == 0) goto L6b4
            r8 = r11
        L6b1:
            r19 = r0
            goto L6b6
        L6b4:
            r8 = r10
            goto L6b1
        L6b6:
            long r0 = r19 >> r23
            int r0 = (int) r0
            int r0 = java.lang.Math.max(r10, r0)
            int r0 = O1.b.g(r0, r2)
            long r9 = r19 & r27
            int r1 = (int) r9
            int r1 = java.lang.Math.max(r11, r1)
            int r1 = O1.b.f(r1, r2)
            if (r15 == 0) goto L6d0
            r2 = r1
            goto L6d1
        L6d0:
            r2 = r0
        L6d1:
            if (r2 == r8) goto L6ea
            int r3 = r13.size()
            r8 = 0
        L6d8:
            if (r8 >= r3) goto L6ea
            java.lang.Object r9 = r13.get(r8)
            U.A r9 = (U.A) r9
            r9.f21578u = r2
            int r10 = r9.f21566h
            int r10 = r10 + r2
            r9.w = r10
            int r8 = r8 + 1
            goto L6d8
        L6ea:
            r3 = r0
            r27 = r1
            goto L6f5
        L6ee:
            r17 = r8
            r18 = r9
        L6f2:
            r3 = r10
            r27 = r11
        L6f5:
            java.lang.Object r0 = r16.q()
            U.A r0 = (U.A) r0
            if (r0 == 0) goto L702
            int r0 = r0.f21559a
            r20 = r0
            goto L704
        L702:
            r20 = 0
        L704:
            java.lang.Object r0 = r16.u()
            U.A r0 = (U.A) r0
            if (r0 == 0) goto L711
            int r0 = r0.f21559a
            r21 = r0
            goto L713
        L711:
            r21 = 0
        L713:
            F.A r23 = r26.c()
            Sb.K1 r0 = new Sb.K1
            r1 = r30
            r0.<init>(r14, r1)
            r2 = r58
            W.K0$a r2 = r2.f21715i
            r28 = r0
            r19 = r2
            r26 = r3
            r22 = r13
            r24 = r47
            java.util.List r0 = E1.C1059s.d(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            if (r39 == 0) goto L744
            java.lang.Object r2 = p042bi.v.d0(r13)
            U.A r2 = (U.A) r2
            if (r2 == 0) goto L741
            int r2 = r2.f21559a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L752
        L741:
            r2 = r37
            goto L752
        L744:
            java.lang.Object r2 = r16.q()
            U.A r2 = (U.A) r2
            if (r2 == 0) goto L741
            int r2 = r2.f21559a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
        L752:
            if (r39 == 0) goto L763
            java.lang.Object r3 = p042bi.v.m0(r13)
            U.A r3 = (U.A) r3
            if (r3 == 0) goto L771
            int r3 = r3.f21559a
            java.lang.Integer r37 = java.lang.Integer.valueOf(r3)
            goto L771
        L763:
            java.lang.Object r3 = r16.u()
            U.A r3 = (U.A) r3
            if (r3 == 0) goto L771
            int r3 = r3.f21559a
            java.lang.Integer r37 = java.lang.Integer.valueOf(r3)
        L771:
            if (r4 < r7) goto L778
            if (r12 <= r6) goto L776
            goto L778
        L776:
            r3 = 0
            goto L779
        L778:
            r3 = r1
        L779:
            U.y r1 = new U.y
            r4 = r40
            z0.t0<kotlin.Unit> r6 = r4.f21623v
            r8 = r17
            r1.<init>(r6, r13, r0, r8)
            int r6 = r26 + r34
            r8 = r60
            int r6 = O1.b.g(r6, r8)
            int r10 = r27 + r33
            int r8 = O1.b.f(r10, r8)
            r10 = r32
            r9 = r41
            m1.b0 r1 = r9.G0(r6, r8, r10, r1)
            if (r2 == 0) goto L7a1
            int r2 = r2.intValue()
            goto L7a2
        L7a1:
            r2 = 0
        L7a2:
            if (r37 == 0) goto L7a9
            int r6 = r37.intValue()
            goto L7aa
        L7a9:
            r6 = 0
        L7aa:
            java.util.List r12 = W.Z.a(r2, r6, r13, r0)
            if (r15 == 0) goto L7b5
            O.D0 r0 = O.D0.Vertical
        L7b2:
            r16 = r0
            goto L7b8
        L7b5:
            O.D0 r0 = O.D0.Horizontal
            goto L7b2
        L7b8:
            U.z r0 = new U.z
            long r10 = r14.f21583d
            r55 = r4
            r4 = r5
            r15 = r7
            r32 = r9
            r8 = r18
            r17 = r25
            r18 = r29
            r7 = r31
            r6 = r36
            r13 = r38
            r14 = r43
            r2 = r46
            r9 = r59
            r5 = r1
            r1 = r50
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r16, r17, r18)
        L7da:
            boolean r1 = r32.k0()
            r4 = r55
            r12 = 0
            r4.g(r0, r1, r12)
            U.a r1 = r4.f21603a
            return r0
        L7e7:
            r0 = move-exception
            M0.g.a.d(r4, r9, r6)
            throw r0
        L7ec:
            java.lang.String r0 = "null horizontalAlignment when isVertical == false"
            R.d.b(r0)
            ai.h r0 = new ai.h
            r0.<init>()
            throw r0
    }
}
