package V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C implements W.V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V.Z f22975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ S.T0 f22976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p445vi.m f22977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ V.Q f22978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S.C2057e.m f22979e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Nj.G f22980f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ V0.I f22981g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ W.K0.a f22982h;

    public C(V.Z r1, S.T0 r2, p445vi.m r3, V.Q r4, S.C2057e.m r5, S.C2057e.InterfaceC0196e r6, Nj.G r7, V0.I r8, W.K0.a r9) {
            r0 = this;
            r0.<init>()
            r0.f22975a = r1
            r0.f22976b = r2
            r0.f22977c = r3
            r0.f22978d = r4
            r0.f22979e = r5
            r0.f22980f = r7
            r0.f22981g = r8
            r0.f22982h = r9
            return
    }

    @Override // W.V
    public final p252m1.InterfaceC5436b0 a(W.X r67, long r68) {
            r66 = this;
            r0 = r66
            r9 = r67
            r10 = r68
            V.Z r1 = r0.f22975a
            z0.t0<kotlin.Unit> r2 = r1.f23097s
            r2.getValue()
            boolean r2 = r1.f23081b
            m1.N0 r3 = r9.f24445b
            if (r2 != 0) goto L1d
            boolean r2 = r3.k0()
            if (r2 == 0) goto L1a
            goto L1d
        L1a:
            r26 = 0
            goto L1f
        L1d:
            r26 = 1
        L1f:
            O.D0 r2 = O.D0.Vertical
            p378s7.x.c(r10, r2)
            S.T0 r4 = r0.f22976b
            O1.n r5 = r3.getLayoutDirection()
            float r5 = r4.c(r5)
            int r5 = r3.x0(r5)
            O1.n r6 = r3.getLayoutDirection()
            float r6 = r4.b(r6)
            int r6 = r3.x0(r6)
            float r7 = r4.f18671c
            int r7 = r3.x0(r7)
            float r4 = r4.f18673e
            int r4 = r3.x0(r4)
            int r4 = r4 + r7
            int r6 = r6 + r5
            int r18 = r4 - r7
            int r8 = -r6
            r31 = 1
            int r15 = -r4
            long r12 = O1.b.i(r8, r15, r10)
            vi.m r8 = r0.f22977c
            java.lang.Object r8 = r8.invoke()
            V.o r8 = (V.InterfaceC2524o) r8
            V.S r15 = r8.g()
            V.Q r14 = r0.f22978d
            V.P r14 = r14.a(r9, r12)
            r17 = r1
            java.lang.Object r1 = r14.f23050a
            int[] r1 = (int[]) r1
            int r1 = r1.length
            r19 = r2
            int r2 = r15.f23060i
            if (r1 == r2) goto L98
            r15.f23060i = r1
            java.util.ArrayList<V.S$a> r2 = r15.f23053b
            r2.clear()
            r25 = r1
            V.S$a r1 = new V.S$a
            r20 = r4
            r4 = 0
            r1.<init>(r4, r4)
            r2.add(r1)
            r15.f23054c = r4
            r15.f23055d = r4
            r15.f23056e = r4
            r1 = -1
            r15.f23057f = r1
            java.util.ArrayList r1 = r15.f23058g
            r1.clear()
            goto L9c
        L98:
            r25 = r1
            r20 = r4
        L9c:
            S.e$m r1 = r0.f22979e
            if (r1 == 0) goto L82f
            float r2 = r1.a()
            int r4 = r3.x0(r2)
            int r21 = r8.getItemCount()
            int r2 = O1.a.g(r10)
            int r2 = r2 - r20
            r22 = r1
            r23 = r2
            long r1 = (long) r5
            r34 = 32
            long r1 = r1 << r34
            r27 = r1
            long r1 = (long) r7
            r35 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r35
            long r1 = r27 | r1
            V.A r37 = new V.A
            V.Z r5 = r0.f22975a
            r45 = r3
            r47 = r6
            r6 = r7
            r3 = r9
            r24 = r15
            r44 = r17
            r7 = r18
            r46 = r20
            r15 = r23
            r20 = r14
            r14 = r22
            r64 = r1
            r2 = r8
            r8 = r64
            r1 = r37
            r37 = r19
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r22 = r1
            r19 = r4
            V.B r1 = new V.B
            r23 = r22
            r22 = r19
            r19 = r1
            r19.<init>(r20, r21, r22, r23, r24)
            r8 = r19
            r3 = r21
            r4 = r22
            r5 = r23
            r1 = r24
            V.z r9 = new V.z
            r38 = r4
            r4 = 0
            r9.<init>(r1, r4, r8)
            K.n1 r4 = new K.n1
            r39 = r7
            r7 = 2
            r4.<init>(r1, r7)
            M0.g r7 = M0.g.a.a()
            r17 = 0
            if (r7 == 0) goto L127
            oi.l r18 = r7.e()
            r40 = r4
            r4 = r18
        L124:
            r41 = r9
            goto L12c
        L127:
            r40 = r4
            r4 = r17
            goto L124
        L12c:
            M0.g r9 = M0.g.a.b(r7)
            r22 = r14
            int r14 = r44.g()     // Catch: java.lang.Throwable -> L15f
            r48 = r8
            r8 = r44
            r44 = r15
            V.N r15 = r8.f23083d     // Catch: java.lang.Throwable -> L15f
            r49 = r6
            java.lang.Object r6 = r15.f23046d     // Catch: java.lang.Throwable -> L15f
            int r6 = G.b.j(r14, r2, r6)     // Catch: java.lang.Throwable -> L15f
            if (r14 == r6) goto L152
            z0.A0 r10 = r15.f23043a     // Catch: java.lang.Throwable -> L15f
            r10.f(r6)     // Catch: java.lang.Throwable -> L15f
            W.a0 r10 = r15.f23047e     // Catch: java.lang.Throwable -> L15f
            r10.d(r14)     // Catch: java.lang.Throwable -> L15f
        L152:
            if (r6 < r3) goto L162
            if (r3 > 0) goto L157
            goto L162
        L157:
            int r6 = r3 + (-1)
            int r1 = r1.c(r6)     // Catch: java.lang.Throwable -> L15f
            r6 = 0
            goto L16a
        L15f:
            r0 = move-exception
            goto L82b
        L162:
            int r1 = r1.c(r6)     // Catch: java.lang.Throwable -> L15f
            int r6 = r8.h()     // Catch: java.lang.Throwable -> L15f
        L16a:
            kotlin.Unit r10 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L15f
            M0.g.a.d(r7, r9, r4)
            W.e0 r4 = r8.f23095q
            W.k r7 = r8.f23092n
            java.util.List r2 = W.C2658q.a(r2, r4, r7)
            boolean r4 = r45.k0()
            if (r4 != 0) goto L191
            if (r26 != 0) goto L180
            goto L191
        L180:
            W.h0 r4 = r8.f23100v
            I.n<java.lang.Float, I.o> r4 = r4.f24510b
            z0.C0 r4 = r4.f6803b
            java.lang.Object r4 = r4.getValue()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            goto L193
        L191:
            float r4 = r8.f23086g
        L193:
            boolean r24 = r45.k0()
            V.H r7 = r8.f23082c
            if (r49 < 0) goto L19c
            goto L1a1
        L19c:
            java.lang.String r9 = "negative beforeContentPadding"
            R.d.a(r9)
        L1a1:
            if (r39 < 0) goto L1a4
            goto L1a9
        L1a4:
            java.lang.String r9 = "negative afterContentPadding"
            R.d.a(r9)
        L1a9:
            bi.x r9 = p042bi.x.f36258a
            bi.y r10 = p042bi.y.f36259a
            W.A<V.I> r11 = r8.f23091m
            V.o r14 = r5.f22966b
            r23 = 1
            Nj.G r15 = r0.f22980f
            r18 = r1
            V0.I r1 = r0.f22981g
            r20 = r4
            r19 = r5
            r4 = 0
            if (r3 > 0) goto L246
            int r18 = O1.a.j(r12)
            r22 = r19
            int r19 = O1.a.i(r12)
            java.util.ArrayList r20 = new java.util.ArrayList
            r20.<init>()
            W.N r21 = r14.a()
            r17 = 0
            r27 = 0
            r28 = 0
            r30 = r1
            r16 = r11
            r29 = r15
            r16.d(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r1 = r16
            if (r24 != 0) goto L1ff
            long r0 = r1.b()
            boolean r2 = O1.l.b(r0, r4)
            if (r2 != 0) goto L1ff
            long r2 = r0 >> r34
            int r2 = (int) r2
            int r18 = O1.b.g(r2, r12)
            long r0 = r0 & r35
            int r0 = (int) r0
            int r19 = O1.b.f(r0, r12)
        L1ff:
            I.b1 r0 = new I.b1
            r7 = 2
            r0.<init>(r7)
            int r1 = r18 + r47
            r2 = r68
            int r1 = O1.b.g(r1, r2)
            int r4 = r19 + r46
            int r2 = O1.b.f(r4, r2)
            r3 = r45
            m1.b0 r5 = r3.G0(r1, r2, r10, r0)
            r11 = r49
            int r14 = -r11
            int r15 = r44 + r39
            V.H r0 = new V.H
            r7 = 0
            r16 = 0
            r1 = 0
            r2 = 0
            r45 = r3
            r3 = 0
            r4 = 0
            r6 = 0
            r50 = r8
            r13 = r9
            r10 = r25
            r8 = r29
            r17 = r37
            r19 = r38
            r18 = r39
            r12 = r40
            r11 = r41
            r51 = r45
            r9 = r67
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r63 = r50
            goto L81e
        L246:
            r30 = r1
            r50 = r8
            r1 = r11
            r29 = r15
            r4 = r19
            r8 = r38
            r32 = r39
            r33 = r40
            r5 = r41
            r51 = r45
            r11 = r49
            int r19 = java.lang.Math.round(r20)
            int r6 = r6 - r19
            if (r18 != 0) goto L268
            if (r6 >= 0) goto L268
            int r19 = r19 + r6
            r6 = 0
        L268:
            r21 = r1
            bi.l r1 = new bi.l
            r1.<init>()
            r45 = r14
            int r14 = -r11
            if (r8 >= 0) goto L279
            r27 = r8
        L276:
            r49 = r5
            goto L27c
        L279:
            r27 = 0
            goto L276
        L27c:
            int r5 = r14 + r27
            int r6 = r6 + r5
        L27f:
            if (r6 >= 0) goto L2a3
            if (r18 <= 0) goto L2a3
            r27 = r7
            int r7 = r18 + (-1)
            r52 = r8
            r28 = r9
            r8 = r48
            V.J r9 = r8.c(r7)
            r18 = r7
            r7 = 0
            r1.add(r7, r9)
            int r9 = r9.f23036g
            int r6 = r6 + r9
            r48 = r8
            r7 = r27
            r9 = r28
            r8 = r52
            goto L27f
        L2a3:
            r27 = r7
            r52 = r8
            r28 = r9
            r8 = r48
            r7 = 0
            if (r6 >= r5) goto L2b3
            int r6 = r5 - r6
            int r19 = r19 - r6
            r6 = r5
        L2b3:
            r9 = r19
            int r6 = r6 - r5
            int r48 = r44 + r32
            if (r48 >= 0) goto L2bd
        L2ba:
            r53 = r14
            goto L2c0
        L2bd:
            r7 = r48
            goto L2ba
        L2c0:
            int r14 = -r6
            r19 = r6
            r54 = r10
            r6 = r14
            r38 = r18
            r14 = 0
            r37 = 0
        L2cb:
            int r10 = r1.f36250c
            if (r14 >= r10) goto L2e7
            if (r6 < r7) goto L2d9
            r1.e(r14)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            r37 = r31
            goto L2cb
        L2d9:
            int r38 = r38 + 1
            java.lang.Object r10 = r1.get(r14)
            V.J r10 = (V.J) r10
            int r10 = r10.f23036g
            int r6 = r6 + r10
            int r14 = r14 + 1
            goto L2cb
        L2e7:
            r14 = r19
            r55 = r37
            r10 = r38
        L2ed:
            if (r10 >= r3) goto L2fc
            if (r6 < r7) goto L2f9
            if (r6 <= 0) goto L2f9
            boolean r19 = r1.isEmpty()
            if (r19 == 0) goto L2fc
        L2f9:
            r19 = r7
            goto L301
        L2fc:
            r38 = r14
        L2fe:
            r5 = r44
            goto L33b
        L301:
            V.J r7 = r8.c(r10)
            r37 = r10
            V.I[] r10 = r7.f23031b
            r38 = r14
            int r14 = r10.length
            if (r14 != 0) goto L30f
            goto L2fe
        L30f:
            int r14 = r7.f23036g
            int r6 = r6 + r14
            if (r6 > r5) goto L32d
            java.lang.Object r10 = p042bi.n.c0(r10)
            V.I r10 = (V.I) r10
            int r10 = r10.f23008a
            r39 = r5
            int r5 = r3 + (-1)
            if (r10 == r5) goto L32f
            int r10 = r37 + 1
            int r14 = r38 - r14
            kotlin.Unit r5 = kotlin.Unit.f62964a
            r18 = r10
            r55 = r31
            goto L334
        L32d:
            r39 = r5
        L32f:
            r1.addLast(r7)
            r14 = r38
        L334:
            int r10 = r37 + 1
            r7 = r19
            r5 = r39
            goto L2ed
        L33b:
            if (r6 >= r5) goto L36e
            int r7 = r5 - r6
            int r14 = r38 - r7
            int r6 = r6 + r7
        L342:
            if (r14 >= r11) goto L35e
            if (r18 <= 0) goto L35e
            int r10 = r18 + (-1)
            r18 = r6
            V.J r6 = r8.c(r10)
            r19 = r7
            r7 = 0
            r1.add(r7, r6)
            int r6 = r6.f23036g
            int r14 = r14 + r6
            r6 = r18
            r7 = r19
            r18 = r10
            goto L342
        L35e:
            r18 = r6
            r19 = r7
            int r7 = r9 + r19
            if (r14 >= 0) goto L36b
            int r7 = r7 + r14
            int r6 = r18 + r14
            r14 = 0
            goto L371
        L36b:
            r6 = r18
            goto L371
        L36e:
            r7 = r9
            r14 = r38
        L371:
            int r10 = java.lang.Math.round(r20)
            int r10 = java.lang.Integer.signum(r10)
            r44 = r11
            int r11 = java.lang.Integer.signum(r7)
            if (r10 != r11) goto L391
            int r10 = java.lang.Math.round(r20)
            int r10 = java.lang.Math.abs(r10)
            int r11 = java.lang.Math.abs(r7)
            if (r10 < r11) goto L391
            float r10 = (float) r7
            goto L393
        L391:
            r10 = r20
        L393:
            float r11 = r20 - r10
            r18 = 0
            if (r24 == 0) goto L3a3
            if (r7 <= r9) goto L3a3
            int r19 = (r11 > r18 ? 1 : (r11 == r18 ? 0 : -1))
            if (r19 > 0) goto L3a3
            int r7 = r7 - r9
            float r7 = (float) r7
            float r18 = r7 + r11
        L3a3:
            r7 = r18
            if (r14 < 0) goto L3a8
            goto L3ad
        L3a8:
            java.lang.String r9 = "negative initial offset"
            R.d.a(r9)
        L3ad:
            int r9 = -r14
            java.lang.Object r11 = r1.q()
            V.J r11 = (V.J) r11
            r56 = r7
            if (r11 == 0) goto L3c5
            V.I[] r7 = r11.f23031b
            java.lang.Object r7 = p042bi.n.S(r7)
            V.I r7 = (V.I) r7
            if (r7 == 0) goto L3c5
            int r7 = r7.f23008a
            goto L3c6
        L3c5:
            r7 = 0
        L3c6:
            java.lang.Object r18 = r1.u()
            r19 = r9
            r9 = r18
            V.J r9 = (V.J) r9
            if (r9 == 0) goto L3e6
            V.I[] r9 = r9.f23031b
            r18 = r11
            int r11 = r9.length
            if (r11 != 0) goto L3dc
            r9 = r17
            goto L3e1
        L3dc:
            int r11 = r9.length
            int r11 = r11 + (-1)
            r9 = r9[r11]
        L3e1:
            if (r9 == 0) goto L3e8
            int r9 = r9.f23008a
            goto L3e9
        L3e6:
            r18 = r11
        L3e8:
            r9 = 0
        L3e9:
            r11 = r2
            java.util.Collection r11 = (java.util.Collection) r11
            r20 = r11
            int r11 = r20.size()
            r58 = r14
            r57 = r17
            r14 = 0
        L3f7:
            V.S r0 = r8.f23041e
            if (r14 >= r11) goto L43e
            java.lang.Object r37 = r2.get(r14)
            java.lang.Number r37 = (java.lang.Number) r37
            r59 = r11
            int r11 = r37.intValue()
            if (r11 < 0) goto L435
            if (r11 >= r7) goto L435
            int r0 = r0.e(r11)
            r60 = r7
            r7 = 0
            long r42 = r8.a(r7, r0)
            int r7 = r4.f22968d
            r39 = 0
            r40 = r0
            r37 = r4
            r41 = r7
            r38 = r11
            V.I r0 = r37.C(r38, r39, r40, r41, r42)
            if (r57 != 0) goto L42d
            java.util.ArrayList r57 = new java.util.ArrayList
            r57.<init>()
        L42d:
            r7 = r57
            r7.add(r0)
            r57 = r7
            goto L437
        L435:
            r60 = r7
        L437:
            int r14 = r14 + 1
            r11 = r59
            r7 = r60
            goto L3f7
        L43e:
            r60 = r7
            if (r57 != 0) goto L445
            r7 = r28
            goto L447
        L445:
            r7 = r57
        L447:
            if (r24 == 0) goto L51a
            if (r27 == 0) goto L51a
            java.util.List r11 = r27.h()
            java.util.Collection r11 = (java.util.Collection) r11
            boolean r11 = r11.isEmpty()
            if (r11 != 0) goto L51a
            java.util.List r11 = r27.h()
            int r14 = r11.size()
            int r14 = r14 + (-1)
            r57 = r10
        L463:
            r10 = -1
            if (r10 >= r14) goto L490
            java.lang.Object r10 = r11.get(r14)
            V.n r10 = (V.InterfaceC2523n) r10
            int r10 = r10.getIndex()
            if (r10 <= r9) goto L483
            if (r14 == 0) goto L486
            int r10 = r14 + (-1)
            java.lang.Object r10 = r11.get(r10)
            V.n r10 = (V.InterfaceC2523n) r10
            int r10 = r10.getIndex()
            if (r10 > r9) goto L483
            goto L486
        L483:
            r16 = -1
            goto L48d
        L486:
            java.lang.Object r10 = r11.get(r14)
            V.n r10 = (V.InterfaceC2523n) r10
            goto L492
        L48d:
            int r14 = r14 + (-1)
            goto L463
        L490:
            r10 = r17
        L492:
            java.util.List r11 = r27.h()
            java.lang.Object r11 = p042bi.v.l0(r11)
            V.n r11 = (V.InterfaceC2523n) r11
            java.lang.Object r14 = p042bi.v.m0(r1)
            V.J r14 = (V.J) r14
            if (r14 == 0) goto L4a9
            int r14 = r14.f23030a
            int r14 = r14 + 1
            goto L4aa
        L4a9:
            r14 = 0
        L4aa:
            if (r10 == 0) goto L515
            int r10 = r10.getIndex()
            int r11 = r11.getIndex()
            r59 = r9
            int r9 = r3 + (-1)
            int r9 = java.lang.Math.min(r11, r9)
            if (r10 > r9) goto L512
            r11 = r17
        L4c0:
            r27 = r7
            if (r11 == 0) goto L4f4
            int r7 = r11.size()
            r15 = 0
        L4c9:
            if (r15 >= r7) goto L4f4
            java.lang.Object r37 = r11.get(r15)
            r38 = r7
            r7 = r37
            V.J r7 = (V.J) r7
            V.I[] r7 = r7.f23031b
            r37 = r11
            int r11 = r7.length
            r39 = r7
            r7 = 0
        L4dd:
            if (r7 >= r11) goto L4ed
            r40 = r7
            r7 = r39[r40]
            int r7 = r7.f23008a
            if (r7 != r10) goto L4ea
            r11 = r37
            goto L509
        L4ea:
            int r7 = r40 + 1
            goto L4dd
        L4ed:
            int r15 = r15 + 1
            r11 = r37
            r7 = r38
            goto L4c9
        L4f4:
            r37 = r11
            if (r37 != 0) goto L4fe
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            goto L500
        L4fe:
            r11 = r37
        L500:
            V.J r7 = r8.c(r14)
            int r14 = r14 + 1
            r11.add(r7)
        L509:
            if (r10 == r9) goto L510
            int r10 = r10 + 1
            r7 = r27
            goto L4c0
        L510:
            r9 = r11
            goto L522
        L512:
            r27 = r7
            goto L520
        L515:
            r27 = r7
            r59 = r9
            goto L520
        L51a:
            r27 = r7
            r59 = r9
            r57 = r10
        L520:
            r9 = r17
        L522:
            if (r9 != 0) goto L526
            r9 = r28
        L526:
            int r7 = r20.size()
            r14 = 0
        L52b:
            if (r14 >= r7) goto L5a7
            java.lang.Object r10 = r2.get(r14)
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            int r11 = r59 + 1
            if (r11 > r10) goto L59c
            if (r10 >= r3) goto L59c
            if (r24 == 0) goto L570
            r11 = r9
            java.util.Collection r11 = (java.util.Collection) r11
            int r11 = r11.size()
            r15 = 0
        L547:
            if (r15 >= r11) goto L570
            java.lang.Object r20 = r9.get(r15)
            r61 = r2
            r2 = r20
            V.J r2 = (V.J) r2
            V.I[] r2 = r2.f23031b
            r62 = r3
            int r3 = r2.length
            r20 = r2
            r2 = 0
        L55b:
            if (r2 >= r3) goto L569
            r37 = r2
            r2 = r20[r37]
            int r2 = r2.f23008a
            if (r2 != r10) goto L566
            goto L5a0
        L566:
            int r2 = r37 + 1
            goto L55b
        L569:
            int r15 = r15 + 1
            r2 = r61
            r3 = r62
            goto L547
        L570:
            r61 = r2
            r62 = r3
            int r2 = r0.e(r10)
            r3 = 0
            long r42 = r8.a(r3, r2)
            int r3 = r4.f22968d
            r39 = 0
            r40 = r2
            r41 = r3
            r37 = r4
            r38 = r10
            V.I r2 = r37.C(r38, r39, r40, r41, r42)
            if (r17 != 0) goto L594
            java.util.ArrayList r17 = new java.util.ArrayList
            r17.<init>()
        L594:
            r3 = r17
            r3.add(r2)
            r17 = r3
            goto L5a0
        L59c:
            r61 = r2
            r62 = r3
        L5a0:
            int r14 = r14 + 1
            r2 = r61
            r3 = r62
            goto L52b
        L5a7:
            r62 = r3
            if (r17 != 0) goto L5ae
            r0 = r28
            goto L5b0
        L5ae:
            r0 = r17
        L5b0:
            if (r44 > 0) goto L5ba
            if (r52 >= 0) goto L5b5
            goto L5ba
        L5b5:
            r11 = r18
            r2 = r58
            goto L5e3
        L5ba:
            int r2 = r1.d()
            r11 = r18
            r3 = r58
            r14 = 0
        L5c3:
            if (r14 >= r2) goto L5e2
            java.lang.Object r7 = r1.get(r14)
            V.J r7 = (V.J) r7
            int r7 = r7.f23036g
            if (r3 == 0) goto L5e2
            if (r7 > r3) goto L5e2
            int r10 = p042bi.o.s(r1)
            if (r14 == r10) goto L5e2
            int r3 = r3 - r7
            int r14 = r14 + 1
            java.lang.Object r7 = r1.get(r14)
            r11 = r7
            V.J r11 = (V.J) r11
            goto L5c3
        L5e2:
            r2 = r3
        L5e3:
            int r3 = O1.a.h(r12)
            int r7 = O1.b.f(r6, r12)
            boolean r10 = r9.isEmpty()
            if (r10 == 0) goto L5f2
            goto L5f8
        L5f2:
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r1 = p042bi.v.u0(r9, r1)
        L5f8:
            int r9 = java.lang.Math.min(r7, r5)
            if (r6 >= r9) goto L601
            r14 = r31
            goto L602
        L601:
            r14 = 0
        L602:
            if (r14 == 0) goto L60c
            if (r19 != 0) goto L607
            goto L60c
        L607:
            java.lang.String r9 = "non-zero firstLineScrollOffset"
            R.d.c(r9)
        L60c:
            int r9 = r1.size()
            r10 = 0
            r15 = 0
        L612:
            if (r10 >= r9) goto L627
            java.lang.Object r17 = r1.get(r10)
            r18 = r2
            r2 = r17
            V.J r2 = (V.J) r2
            V.I[] r2 = r2.f23031b
            int r2 = r2.length
            int r15 = r15 + r2
            int r10 = r10 + 1
            r2 = r18
            goto L612
        L627:
            r18 = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>(r15)
            if (r14 == 0) goto L6b1
            boolean r9 = r27.isEmpty()
            if (r9 == 0) goto L63d
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L63d
            goto L642
        L63d:
            java.lang.String r0 = "no items"
            R.d.a(r0)
        L642:
            int r0 = r1.size()
            int[] r9 = new int[r0]
            r14 = 0
        L649:
            if (r14 >= r0) goto L658
            java.lang.Object r10 = r1.get(r14)
            V.J r10 = (V.J) r10
            int r10 = r10.f23035f
            r9[r14] = r10
            int r14 = r14 + 1
            goto L649
        L658:
            int[] r0 = new int[r0]
            if (r22 == 0) goto L6a6
            r15 = r67
            r14 = r22
            r14.b(r15, r7, r9, r0)
            ui.f r9 = p042bi.n.T(r0)
            int r10 = r9.f76976a
            int r14 = r9.f76977b
            int r9 = r9.f76978c
            if (r9 <= 0) goto L671
            if (r10 <= r14) goto L675
        L671:
            if (r9 >= 0) goto L6a3
            if (r14 > r10) goto L6a3
        L675:
            r16 = r0
        L677:
            r0 = r16[r10]
            java.lang.Object r17 = r1.get(r10)
            r22 = r4
            r4 = r17
            V.J r4 = (V.J) r4
            V.I[] r0 = r4.a(r0, r3, r7)
            int r4 = r0.length
            r17 = r0
            r0 = 0
        L68b:
            if (r0 >= r4) goto L697
            r19 = r0
            r0 = r17[r19]
            r2.add(r0)
            int r0 = r19 + 1
            goto L68b
        L697:
            if (r10 == r14) goto L69d
            int r10 = r10 + r9
            r4 = r22
            goto L677
        L69d:
            r28 = r6
        L69f:
            r4 = r57
            goto L734
        L6a3:
            r22 = r4
            goto L69d
        L6a6:
            java.lang.String r0 = "null verticalArrangement"
            R.d.b(r0)
            ai.h r0 = new ai.h
            r0.<init>()
            throw r0
        L6b1:
            r15 = r67
            r22 = r4
            r4 = r27
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            r16 = -1
            int r4 = r4 + (-1)
            if (r4 < 0) goto L6e4
            r9 = r19
        L6c5:
            int r10 = r4 + (-1)
            r14 = r27
            java.lang.Object r4 = r14.get(r4)
            V.I r4 = (V.I) r4
            r28 = r6
            int r6 = r4.f23022p
            int r9 = r9 - r6
            r6 = 0
            r4.i(r9, r6, r3, r7)
            r2.add(r4)
            if (r10 >= 0) goto L6de
            goto L6e6
        L6de:
            r4 = r10
            r27 = r14
            r6 = r28
            goto L6c5
        L6e4:
            r28 = r6
        L6e6:
            int r4 = r1.size()
            r9 = r19
            r14 = 0
        L6ed:
            if (r14 >= r4) goto L717
            java.lang.Object r6 = r1.get(r14)
            V.J r6 = (V.J) r6
            V.I[] r10 = r6.a(r9, r3, r7)
            r16 = r1
            int r1 = r10.length
            r17 = r4
            r4 = 0
        L6ff:
            if (r4 >= r1) goto L70d
            r19 = r1
            r1 = r10[r4]
            r2.add(r1)
            int r4 = r4 + 1
            r1 = r19
            goto L6ff
        L70d:
            int r1 = r6.f23036g
            int r9 = r9 + r1
            int r14 = r14 + 1
            r1 = r16
            r4 = r17
            goto L6ed
        L717:
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r14 = 0
        L71f:
            if (r14 >= r1) goto L69f
            java.lang.Object r4 = r0.get(r14)
            V.I r4 = (V.I) r4
            r6 = 0
            r4.i(r9, r6, r3, r7)
            r2.add(r4)
            int r4 = r4.f23022p
            int r9 = r9 + r4
            int r14 = r14 + 1
            goto L71f
        L734:
            int r0 = (int) r4
            r16 = r21
            W.N r21 = r45.a()
            r17 = r0
            r20 = r2
            r19 = r7
            r27 = r18
            r18 = r3
            r16.d(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r3 = r18
            r7 = r19
            r9 = r20
            r1 = r22
            r0 = r24
            r10 = r25
            r2 = r27
            r6 = r28
            r26 = r10
            if (r0 != 0) goto L79f
            r14 = r11
            long r10 = r16.b()
            r27 = r14
            r14 = 0
            boolean r14 = O1.l.b(r10, r14)
            if (r14 != 0) goto L7a1
            long r14 = r10 >> r34
            int r14 = (int) r14
            int r3 = java.lang.Math.max(r3, r14)
            int r3 = O1.b.g(r3, r12)
            long r10 = r10 & r35
            int r10 = (int) r10
            int r10 = java.lang.Math.max(r7, r10)
            int r10 = O1.b.f(r10, r12)
            if (r10 == r7) goto L79a
            int r7 = r9.size()
            r14 = 0
        L788:
            if (r14 >= r7) goto L79a
            java.lang.Object r11 = r9.get(r14)
            V.I r11 = (V.I) r11
            r11.f23023q = r10
            int r12 = r11.f23014g
            int r12 = r12 + r10
            r11.f23025s = r12
            int r14 = r14 + 1
            goto L788
        L79a:
            r24 = r10
        L79c:
            r23 = r3
            goto L7a4
        L79f:
            r27 = r11
        L7a1:
            r24 = r7
            goto L79c
        L7a4:
            F.A r20 = r45.c()
            V.F r3 = new V.F
            r7 = 0
            r3.<init>(r8, r7, r1)
            r1 = r66
            W.K0$a r1 = r1.f22982h
            r16 = r1
            r25 = r3
            r19 = r9
            r22 = r32
            r21 = r44
            r18 = r59
            r17 = r60
            java.util.List r1 = E1.C1059s.d(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r3 = r17
            r9 = r18
            r8 = r19
            r18 = r22
            int r10 = r62 + (-1)
            if (r9 != r10) goto L7d5
            if (r6 <= r5) goto L7d3
            goto L7d5
        L7d3:
            r14 = r7
            goto L7d7
        L7d5:
            r14 = r31
        L7d7:
            V.G r5 = new V.G
            r6 = r50
            z0.t0<kotlin.Unit> r10 = r6.f23096r
            r5.<init>(r10, r8, r1, r0)
            int r0 = r23 + r47
            r10 = r68
            int r0 = O1.b.g(r0, r10)
            int r12 = r24 + r46
            int r10 = O1.b.f(r12, r10)
            r11 = r51
            r12 = r54
            m1.b0 r5 = r11.G0(r0, r10, r12, r5)
            java.util.List r13 = W.Z.a(r3, r9, r8, r1)
            O.D0 r17 = O.D0.Vertical
            V.H r0 = new V.H
            r9 = r67
            r63 = r6
            r45 = r11
            r3 = r14
            r10 = r26
            r1 = r27
            r8 = r29
            r12 = r33
            r15 = r48
            r11 = r49
            r19 = r52
            r14 = r53
            r7 = r55
            r6 = r56
            r16 = r62
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
        L81e:
            boolean r1 = r45.k0()
            r6 = r63
            r7 = 0
            r6.f(r0, r1, r7)
            V.a r1 = r6.f23080a
            return r0
        L82b:
            M0.g.a.d(r7, r9, r4)
            throw r0
        L82f:
            java.lang.String r0 = "null verticalArrangement when isVertical == true"
            R.d.b(r0)
            ai.h r0 = new ai.h
            r0.<init>()
            throw r0
    }
}
