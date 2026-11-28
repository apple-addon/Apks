package p252m1;

/* JADX INFO: renamed from: m1.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5452j0 implements p252m1.InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S.C2046a0 f64978a;

    public C5452j0(S.C2046a0 r1) {
            r0 = this;
            r0.<init>()
            r0.f64978a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L3
            goto L16
        L3:
            boolean r0 = r2 instanceof p252m1.C5452j0
            if (r0 != 0) goto L8
            goto L14
        L8:
            m1.j0 r2 = (p252m1.C5452j0) r2
            S.a0 r1 = r1.f64978a
            S.a0 r2 = r2.f64978a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L16
        L14:
            r1 = 0
            return r1
        L16:
            r1 = 1
            return r1
    }

    @Override // p252m1.InterfaceC5434a0
    public final int g(p252m1.InterfaceC5474v r38, java.util.List<? extends p252m1.InterfaceC5472u> r39, int r40) {
            r37 = this;
            r0 = r38
            r1 = r40
            r2 = 0
            r4 = 2
            r5 = 1
            java.util.ArrayList r6 = p291o1.X.a(r0)
            r7 = r37
            S.a0 r7 = r7.f64978a
            r7.getClass()
            java.lang.Object r8 = p042bi.v.e0(r5, r6)
            java.util.List r8 = (java.util.List) r8
            if (r8 == 0) goto L21
            java.lang.Object r8 = p042bi.v.d0(r8)
            m1.u r8 = (p252m1.InterfaceC5472u) r8
            goto L22
        L21:
            r8 = 0
        L22:
            java.lang.Object r9 = p042bi.v.e0(r4, r6)
            java.util.List r9 = (java.util.List) r9
            if (r9 == 0) goto L31
            java.lang.Object r9 = p042bi.v.d0(r9)
            m1.u r9 = (p252m1.InterfaceC5472u) r9
            goto L32
        L31:
            r9 = 0
        L32:
            r10 = 7
            long r10 = O1.b.b(r2, r1, r10)
            S.W r12 = r7.f18718g
            r12.b(r8, r9, r10)
            bi.x r8 = p042bi.x.f36258a
            java.lang.Object r6 = p042bi.v.d0(r6)
            java.util.List r6 = (java.util.List) r6
            if (r6 != 0) goto L47
            goto L48
        L47:
            r8 = r6
        L48:
            float r6 = r7.f18714c
            int r14 = r0.x0(r6)
            float r6 = r7.f18716e
            int r15 = r0.x0(r6)
            S.W r10 = r7.f18718g
            int r13 = r7.f18717f
            r7.getClass()
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto L63
            goto L2a0
        L63:
            int r0 = r8.size()
            int[] r6 = new int[r0]
            int r7 = r8.size()
            int[] r9 = new int[r7]
            r16 = r8
            java.util.Collection r16 = (java.util.Collection) r16
            int r11 = r16.size()
            r12 = r2
        L78:
            if (r12 >= r11) goto L94
            java.lang.Object r17 = r8.get(r12)
            r3 = r17
            m1.u r3 = (p252m1.InterfaceC5472u) r3
            r17 = r4
            int r4 = r3.v(r1)
            r6[r12] = r4
            int r3 = r3.o(r4)
            r9[r12] = r3
            int r12 = r12 + r5
            r4 = r17
            goto L78
        L94:
            r17 = r4
            int r3 = r8.size()
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r4 >= r3) goto Lab
            S.T$a r3 = r10.f18683a
            S.T$a r11 = S.T.a.ExpandIndicator
            if (r3 == r11) goto La9
            S.T$a r11 = S.T.a.ExpandOrCollapseIndicator
            if (r3 != r11) goto Lab
        La9:
            r3 = r5
            goto Lbe
        Lab:
            int r3 = r8.size()
            if (r4 < r3) goto Lbd
            r10.getClass()
            if (r13 < 0) goto Lbd
            S.T$a r3 = S.T.a.ExpandOrCollapseIndicator
            S.T$a r11 = r10.f18683a
            if (r11 != r3) goto Lbd
            goto La9
        Lbd:
            r3 = r2
        Lbe:
            int r3 = r4 - r3
            int r11 = r8.size()
            int r3 = java.lang.Math.min(r3, r11)
            r11 = r2
            r12 = r11
        Lca:
            if (r11 >= r0) goto Ld2
            r18 = r6[r11]
            int r12 = r12 + r18
            int r11 = r11 + r5
            goto Lca
        Ld2:
            int r11 = r8.size()
            int r11 = r11 - r5
            int r11 = r11 * r14
            int r11 = r11 + r12
            if (r7 == 0) goto L2a7
            r12 = r9[r2]
            int r7 = r7 - r5
            r18 = r2
            if (r5 > r7) goto Lec
            r4 = r5
        Le3:
            r2 = r9[r4]
            if (r12 >= r2) goto Le8
            r12 = r2
        Le8:
            if (r4 == r7) goto Lec
            int r4 = r4 + r5
            goto Le3
        Lec:
            if (r0 == 0) goto L2a1
            r2 = r6[r18]
            int r0 = r0 - r5
            if (r5 > r0) goto Lfd
            r4 = r5
        Lf4:
            r7 = r6[r4]
            if (r2 >= r7) goto Lf9
            r2 = r7
        Lf9:
            if (r4 == r0) goto Lfd
            int r4 = r4 + r5
            goto Lf4
        Lfd:
            r0 = r11
        Lfe:
            if (r2 > r0) goto L29f
            if (r12 != r1) goto L104
            goto L29f
        L104:
            int r4 = r2 + r0
            int r4 = r4 / 2
            int r7 = S.S.f18666a
            boolean r7 = r8.isEmpty()
            r19 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r7 == 0) goto L127
            r7 = r18
            long r11 = F.C1100h.a(r7, r7)
            r34 = r2
            r36 = r4
            r38 = r5
            r22 = r6
            r21 = r9
            goto L26d
        L127:
            r7 = r18
            r11 = 2147483647(0x7fffffff, float:NaN)
            long r21 = O1.b.a(r7, r4, r7, r11)
            S.M r23 = new S.M
            r11 = r21
            r21 = r9
            r9 = r23
            r9.<init>(r10, r11, r13, r14, r15)
            java.lang.Object r9 = p042bi.v.e0(r7, r8)
            m1.u r9 = (p252m1.InterfaceC5472u) r9
            if (r9 == 0) goto L148
            r18 = r21[r7]
            r11 = r18
            goto L149
        L148:
            r11 = r7
        L149:
            if (r9 == 0) goto L14f
            r12 = r6[r7]
            r7 = r12
            goto L150
        L14f:
            r7 = 0
        L150:
            int r12 = r8.size()
            if (r12 <= r5) goto L15c
            r24 = r5
        L158:
            r12 = 2147483647(0x7fffffff, float:NaN)
            goto L15f
        L15c:
            r24 = 0
            goto L158
        L15f:
            long r26 = F.C1100h.a(r4, r12)
            if (r9 != 0) goto L16c
            r38 = r5
            r22 = r6
            r28 = 0
            goto L17c
        L16c:
            r12 = r5
            r22 = r6
            long r5 = F.C1100h.a(r7, r11)
            r38 = r12
            F.h r12 = new F.h
            r12.<init>(r5)
            r28 = r12
        L17c:
            r25 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            S.M$b r5 = r23.b(r24, r25, r26, r28, r29, r30, r31, r32, r33)
            boolean r5 = r5.f18625b
            if (r5 == 0) goto L1af
            if (r9 == 0) goto L196
            r7 = r38
        L194:
            r5 = 0
            goto L198
        L196:
            r7 = 0
            goto L194
        L198:
            F.h r6 = r10.a(r5, r5, r7)
            if (r6 == 0) goto L1a4
            long r6 = r6.f3635a
            long r6 = r6 & r19
            int r7 = (int) r6
            goto L1a5
        L1a4:
            r7 = r5
        L1a5:
            long r11 = F.C1100h.a(r7, r5)
            r34 = r2
            r36 = r4
            goto L26d
        L1af:
            r5 = 0
            int r6 = r16.size()
            r34 = r2
            r24 = r4
            r12 = r5
            r9 = r7
            r2 = r31
            r7 = r12
            r5 = r11
            r11 = r7
        L1bf:
            if (r7 >= r6) goto L265
            int r9 = r24 - r9
            int r12 = r7 + 1
            int r31 = java.lang.Math.max(r2, r5)
            java.lang.Object r2 = p042bi.v.e0(r12, r8)
            m1.u r2 = (p252m1.InterfaceC5472u) r2
            if (r2 == 0) goto L1d4
            r5 = r21[r12]
            goto L1d5
        L1d4:
            r5 = 0
        L1d5:
            if (r2 == 0) goto L1e0
            r24 = r22[r12]
            int r24 = r24 + r14
            r35 = r2
            r2 = r24
            goto L1e3
        L1e0:
            r35 = r2
            r2 = 0
        L1e3:
            int r7 = r7 + 2
            r36 = r4
            int r4 = r8.size()
            if (r7 >= r4) goto L1f0
            r24 = r38
            goto L1f2
        L1f0:
            r24 = 0
        L1f2:
            int r25 = r12 - r11
            r4 = 2147483647(0x7fffffff, float:NaN)
            long r26 = F.C1100h.a(r9, r4)
            if (r35 != 0) goto L202
            r37 = r6
            r28 = 0
            goto L20f
        L202:
            r37 = r6
            long r6 = F.C1100h.a(r2, r5)
            F.h r4 = new F.h
            r4.<init>(r6)
            r28 = r4
        L20f:
            r32 = 0
            r33 = 0
            S.M$b r4 = r23.b(r24, r25, r26, r28, r29, r30, r31, r32, r33)
            boolean r6 = r4.f18624a
            if (r6 == 0) goto L257
            int r31 = r31 + r15
            int r27 = r31 + r30
            r26 = r29
            r29 = r25
            if (r35 == 0) goto L22c
            r25 = r38
        L227:
            r24 = r4
            r28 = r9
            goto L22f
        L22c:
            r25 = 0
            goto L227
        L22f:
            S.M$a r4 = r23.a(r24, r25, r26, r27, r28, r29)
            r6 = r24
            r29 = r26
            int r2 = r2 - r14
            int r29 = r29 + 1
            boolean r6 = r6.f18625b
            if (r6 == 0) goto L24f
            if (r4 == 0) goto L24c
            boolean r2 = r4.f18623d
            if (r2 != 0) goto L24c
            long r4 = r4.f18622c
            long r4 = r4 & r19
            int r2 = (int) r4
            int r2 = r2 + r15
            int r27 = r2 + r27
        L24c:
            r30 = r27
            goto L267
        L24f:
            r9 = r2
            r11 = r12
            r30 = r27
            r24 = r36
            r2 = 0
            goto L25e
        L257:
            r28 = r9
            r9 = r2
            r24 = r28
            r2 = r31
        L25e:
            r6 = r37
            r7 = r12
            r4 = r36
            goto L1bf
        L265:
            r36 = r4
        L267:
            int r2 = r30 - r15
            long r11 = F.C1100h.a(r2, r12)
        L26d:
            r2 = 32
            long r4 = r11 >> r2
            int r2 = (int) r4
            long r4 = r11 & r19
            int r4 = (int) r4
            if (r2 > r1) goto L290
            if (r4 >= r3) goto L27a
            goto L290
        L27a:
            if (r2 >= r1) goto L28d
            int r0 = r36 + (-1)
            r5 = r38
            r12 = r2
            r9 = r21
            r6 = r22
            r2 = r34
        L287:
            r11 = r36
            r18 = 0
            goto Lfe
        L28d:
            r2 = r36
            goto L2a0
        L290:
            int r4 = r36 + 1
            if (r4 <= r0) goto L296
            r2 = r4
            goto L2a0
        L296:
            r5 = r38
            r12 = r2
            r2 = r4
            r9 = r21
            r6 = r22
            goto L287
        L29f:
            r2 = r11
        L2a0:
            return r2
        L2a1:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L2a7:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
    }

    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r59, java.util.List<? extends p252m1.Z> r60, long r61) {
            r58 = this;
            r6 = r59
            r0 = r61
            r13 = 0
            r14 = 1
            java.util.ArrayList r2 = p291o1.X.a(r6)
            r3 = r58
            S.a0 r3 = r3.f64978a
            int r4 = r3.f18717f
            bi.y r15 = p042bi.y.f36259a
            if (r4 == 0) goto L28
            boolean r4 = r2.isEmpty()
            if (r4 != 0) goto L28
            int r4 = O1.a.g(r0)
            S.W r5 = r3.f18718g
            if (r4 != 0) goto L2e
            S.T$a r4 = r5.f18683a
            S.T$a r7 = S.T.a.Visible
            if (r4 == r7) goto L2e
        L28:
            r1 = r13
            r60 = r14
            r3 = r15
            goto L4b2
        L2e:
            java.lang.Object r4 = p042bi.v.b0(r2)
            java.util.List r4 = (java.util.List) r4
            boolean r7 = r4.isEmpty()
            if (r7 == 0) goto L45
            S.Z r0 = new S.Z
            r0.<init>(r13)
            m1.b0 r0 = r6.G0(r13, r13, r15, r0)
            goto L4bd
        L45:
            java.lang.Object r7 = p042bi.v.e0(r14, r2)
            java.util.List r7 = (java.util.List) r7
            if (r7 == 0) goto L54
            java.lang.Object r7 = p042bi.v.d0(r7)
            m1.Z r7 = (p252m1.Z) r7
            goto L55
        L54:
            r7 = 0
        L55:
            r9 = 2
            java.lang.Object r2 = p042bi.v.e0(r9, r2)
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L65
            java.lang.Object r2 = p042bi.v.d0(r2)
            m1.Z r2 = (p252m1.Z) r2
            goto L66
        L65:
            r2 = 0
        L66:
            r4.size()
            r5.getClass()
            S.w0 r9 = S.EnumC2098w0.Horizontal
            long r10 = S.J0.b(r0, r9)
            r12 = 10
            long r10 = S.J0.c(r12, r10)
            long r10 = S.J0.e(r10, r9)
            if (r7 == 0) goto L88
            S.U r12 = new S.U
            r12.<init>(r5, r3)
            S.S.c(r7, r3, r10, r12)
            r5.f18684b = r7
        L88:
            if (r2 == 0) goto L94
            S.V r7 = new S.V
            r7.<init>(r5, r13, r3)
            S.S.c(r2, r3, r10, r7)
            r5.f18686d = r2
        L94:
            java.util.Iterator r2 = r4.iterator()
            long r18 = S.J0.b(r0, r9)
            int r0 = S.S.f18666a
            B0.c r0 = new B0.c
            r1 = 16
            m1.b0[] r1 = new p252m1.InterfaceC5436b0[r1]
            r0.<init>(r13, r1)
            int r1 = O1.a.h(r18)
            int r4 = O1.a.j(r18)
            int r5 = O1.a.g(r18)
            F.B r7 = F.C1104l.f3644a
            F.B r7 = new F.B
            r7.<init>()
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            float r11 = r3.f18714c
            float r11 = r6.A1(r11)
            double r11 = (double) r11
            double r11 = java.lang.Math.ceil(r11)
            float r11 = (float) r11
            int r11 = (int) r11
            float r12 = r3.f18716e
            float r12 = r6.A1(r12)
            r60 = r14
            r58 = r15
            double r14 = (double) r12
            double r14 = java.lang.Math.ceil(r14)
            float r12 = (float) r14
            int r12 = (int) r12
            long r14 = O1.b.a(r13, r1, r13, r5)
            r13 = 14
            r21 = r11
            r22 = r12
            long r11 = S.J0.c(r13, r14)
            long r11 = S.J0.e(r11, r9)
            kotlin.jvm.internal.F r9 = new kotlin.jvm.internal.F
            r9.<init>()
            boolean r13 = r2 instanceof S.E
            if (r13 == 0) goto L105
            D0.n r13 = new D0.n
            r6.q1(r1)
            r6.q1(r5)
            r8 = 4
            r13.<init>(r8)
            goto L106
        L105:
            r13 = 0
        L106:
            boolean r8 = r2.hasNext()
            if (r8 != 0) goto L110
            r8 = 0
        L10d:
            r61 = r14
            goto L115
        L110:
            m1.Z r8 = S.S.d(r2, r13)
            goto L10d
        L115:
            r15 = 0
            if (r8 == 0) goto L158
            S.X0 r16 = com.apple.android.music.library3.X0.d(r8)
            float r16 = com.apple.android.music.library3.X0.e(r16)
            int r16 = (r16 > r15 ? 1 : (r16 == r15 ? 0 : -1))
            if (r16 != 0) goto L140
            com.apple.android.music.library3.X0.d(r8)
            r27 = r15
            m1.y0 r15 = r8.z(r11)
            r9.f62969a = r15
            kotlin.Unit r16 = kotlin.Unit.f62964a
            int r14 = r3.d(r15)
            int r15 = r3.a(r15)
            long r14 = F.C1100h.a(r14, r15)
        L13d:
            r29 = r0
            goto L152
        L140:
            r27 = r15
            r14 = 2147483647(0x7fffffff, float:NaN)
            int r15 = r8.v(r14)
            int r14 = r8.o(r15)
            long r14 = F.C1100h.a(r15, r14)
            goto L13d
        L152:
            F.h r0 = new F.h
            r0.<init>(r14)
            goto L15d
        L158:
            r29 = r0
            r27 = r15
            r0 = 0
        L15d:
            r41 = 32
            if (r0 == 0) goto L16b
            long r14 = r0.f3635a
            long r14 = r14 >> r41
            int r14 = (int) r14
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            goto L16c
        L16b:
            r14 = 0
        L16c:
            r42 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r44 = r14
            if (r0 == 0) goto L17f
            long r14 = r0.f3635a
            long r14 = r14 & r42
            int r14 = (int) r14
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            goto L180
        L17f:
            r14 = 0
        L180:
            F.A r15 = new F.A
            r15.<init>()
            r45 = r14
            F.A r14 = new F.A
            r14.<init>()
            int[] r16 = F.C1106n.f3649a
            r35 = r0
            F.C r0 = new F.C
            r46 = r4
            r4 = 0
            r0.<init>(r4)
            S.M r47 = new S.M
            int r4 = r3.f18717f
            r20 = r4
            S.W r4 = r3.f18718g
            r17 = r4
            r16 = r47
            r16.<init>(r17, r18, r20, r21, r22)
            r4 = r21
            r16 = r22
            boolean r31 = r2.hasNext()
            long r33 = F.C1100h.a(r1, r5)
            r39 = 0
            r40 = 0
            r32 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r25 = r1
            r30 = r47
            S.M$b r1 = r30.b(r31, r32, r33, r35, r36, r37, r38, r39, r40)
            r30 = r4
            boolean r4 = r1.f18625b
            if (r4 == 0) goto L1e5
            if (r35 == 0) goto L1d2
            r22 = r60
            goto L1d4
        L1d2:
            r22 = 0
        L1d4:
            r23 = -1
            r24 = 0
            r26 = 0
            r21 = r1
            r20 = r47
            S.M$a r4 = r20.a(r21, r22, r23, r24, r25, r26)
        L1e2:
            r1 = r25
            goto L1e9
        L1e5:
            r21 = r1
            r4 = 0
            goto L1e2
        L1e9:
            r22 = r0
            r24 = r4
            r20 = r5
            r0 = r8
            r31 = r14
            r25 = r15
            r4 = r21
            r8 = r46
            r15 = 0
            r23 = 0
            r26 = 0
            r50 = 0
            r54 = 0
            r21 = r1
            r14 = r20
            r5 = 0
        L206:
            boolean r4 = r4.f18625b
            if (r4 != 0) goto L396
            if (r0 == 0) goto L396
            kotlin.jvm.internal.l.d(r44)
            int r4 = r44.intValue()
            kotlin.jvm.internal.l.d(r45)
            r32 = r4
            int r4 = r45.intValue()
            r33 = r1
            int r1 = r23 + r32
            int r55 = java.lang.Math.max(r5, r4)
            int r4 = r21 - r32
            int r5 = r15 + 1
            r17.getClass()
            r10.add(r0)
            r21 = r0
            T r0 = r9.f62969a
            r7.i(r15, r0)
            java.lang.Object r0 = r21.d()
            boolean r0 = r0 instanceof S.X0
            int r0 = r5 - r26
            r15 = 2147483647(0x7fffffff, float:NaN)
            if (r0 >= r15) goto L245
            r15 = r60
            goto L246
        L245:
            r15 = 0
        L246:
            if (r13 == 0) goto L26d
            if (r15 == 0) goto L255
            int r21 = r4 - r30
            r49 = r0
            if (r21 >= 0) goto L252
            r0 = 0
            goto L259
        L252:
            r0 = r21
            goto L259
        L255:
            r49 = r0
            r0 = r33
        L259:
            r6.q1(r0)
            if (r15 == 0) goto L260
            r0 = r14
            goto L267
        L260:
            int r0 = r14 - r55
            int r0 = r0 - r16
            if (r0 >= 0) goto L267
            r0 = 0
        L267:
            r6.q1(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            goto L26f
        L26d:
            r49 = r0
        L26f:
            boolean r0 = r2.hasNext()
            if (r0 != 0) goto L278
            r0 = 0
        L276:
            r15 = 0
            goto L27d
        L278:
            m1.Z r0 = S.S.d(r2, r13)
            goto L276
        L27d:
            r9.f62969a = r15
            if (r0 == 0) goto L2c4
            S.X0 r21 = com.apple.android.music.library3.X0.d(r0)
            float r21 = com.apple.android.music.library3.X0.e(r21)
            int r21 = (r21 > r27 ? 1 : (r21 == r27 ? 0 : -1))
            if (r21 != 0) goto L2ac
            com.apple.android.music.library3.X0.d(r0)
            m1.y0 r15 = r0.z(r11)
            r9.f62969a = r15
            kotlin.Unit r21 = kotlin.Unit.f62964a
            r21 = r2
            int r2 = r3.d(r15)
            int r15 = r3.a(r15)
            long r34 = F.C1100h.a(r2, r15)
        L2a6:
            r23 = r0
            r15 = r3
            r2 = r34
            goto L2be
        L2ac:
            r21 = r2
            r15 = 2147483647(0x7fffffff, float:NaN)
            int r2 = r0.v(r15)
            int r15 = r0.o(r2)
            long r34 = F.C1100h.a(r2, r15)
            goto L2a6
        L2be:
            F.h r0 = new F.h
            r0.<init>(r2)
            goto L2ca
        L2c4:
            r23 = r0
            r21 = r2
            r15 = r3
            r0 = 0
        L2ca:
            if (r0 == 0) goto L2d8
            long r2 = r0.f3635a
            long r2 = r2 >> r41
            int r2 = (int) r2
            int r2 = r2 + r30
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L2d9
        L2d8:
            r2 = 0
        L2d9:
            r32 = r2
            if (r0 == 0) goto L2e9
            long r2 = r0.f3635a
            long r2 = r2 & r42
            int r2 = (int) r2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r45 = r2
            goto L2eb
        L2e9:
            r45 = 0
        L2eb:
            boolean r48 = r21.hasNext()
            r53 = r50
            long r50 = F.C1100h.a(r4, r14)
            if (r0 != 0) goto L2fc
            r34 = r0
            r52 = 0
            goto L317
        L2fc:
            kotlin.jvm.internal.l.d(r32)
            int r2 = r32.intValue()
            kotlin.jvm.internal.l.d(r45)
            int r3 = r45.intValue()
            long r2 = F.C1100h.a(r2, r3)
            r34 = r0
            F.h r0 = new F.h
            r0.<init>(r2)
            r52 = r0
        L317:
            r56 = 0
            r57 = 0
            S.M$b r0 = r47.b(r48, r49, r50, r52, r53, r54, r55, r56, r57)
            r2 = r55
            boolean r3 = r0.f18624a
            if (r3 == 0) goto L374
            int r1 = java.lang.Math.max(r8, r1)
            r3 = r33
            int r1 = java.lang.Math.min(r1, r3)
            int r51 = r54 + r2
            r50 = r53
            r53 = r49
            if (r34 == 0) goto L33e
            r49 = r60
        L339:
            r48 = r0
            r52 = r4
            goto L341
        L33e:
            r49 = 0
            goto L339
        L341:
            S.M$a r0 = r47.a(r48, r49, r50, r51, r52, r53)
            r4 = r31
            r53 = r50
            r4.e(r2)
            int r2 = r20 - r51
            int r14 = r2 - r16
            r2 = r25
            r2.e(r5)
            if (r32 == 0) goto L362
            int r8 = r32.intValue()
            int r8 = r8 - r30
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            goto L363
        L362:
            r8 = 0
        L363:
            int r50 = r53 + 1
            int r54 = r51 + r16
            r24 = r0
            r0 = r2
            r52 = r3
            r26 = r5
            r44 = r8
            r2 = 0
            r8 = r1
            r1 = 0
            goto L382
        L374:
            r48 = r0
            r52 = r4
            r0 = r25
            r4 = r31
            r3 = r33
            r44 = r32
            r50 = r53
        L382:
            r25 = r0
            r31 = r4
            r0 = r23
            r4 = r48
            r23 = r1
            r1 = r3
            r3 = r15
            r15 = r5
            r5 = r2
            r2 = r21
            r21 = r52
            goto L206
        L396:
            r15 = r3
            r0 = r25
            r4 = r31
            if (r24 == 0) goto L3e2
            r1 = r24
            m1.Z r2 = r1.f18620a
            r10.add(r2)
            int r2 = r10.size()
            int r2 = r2 + (-1)
            m1.y0 r3 = r1.f18621b
            r7.i(r2, r3)
            int r2 = r0.f3637b
            int r2 = r2 + (-1)
            boolean r3 = r1.f18623d
            long r11 = r1.f18622c
            if (r3 == 0) goto L3d3
            int r1 = r4.b(r2)
            long r11 = r11 & r42
            int r3 = (int) r11
            int r1 = java.lang.Math.max(r1, r3)
            r4.i(r2, r1)
            int r1 = r0.c()
            int r1 = r1 + 1
            r0.i(r2, r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            goto L3e2
        L3d3:
            long r1 = r11 & r42
            int r1 = (int) r1
            r4.e(r1)
            int r1 = r0.c()
            int r1 = r1 + 1
            r0.e(r1)
        L3e2:
            int r1 = r10.size()
            r46 = r8
            m1.y0[] r8 = new p252m1.y0[r1]
            r2 = 0
        L3eb:
            if (r2 >= r1) goto L3f6
            java.lang.Object r3 = r7.b(r2)
            r8[r2] = r3
            int r2 = r2 + 1
            goto L3eb
        L3f6:
            int r13 = r0.f3637b
            int[] r11 = new int[r13]
            int[] r14 = new int[r13]
            int[] r0 = r0.f3636a
            r1 = r46
            r9 = 0
            r12 = 0
            r16 = 0
        L404:
            if (r12 >= r13) goto L469
            r7 = r10
            r10 = r0[r12]
            int r2 = r4.b(r12)
            r3 = r22
            boolean r5 = r3.a(r12)
            if (r5 == 0) goto L419
            r5 = 2147483647(0x7fffffff, float:NaN)
            goto L42a
        L419:
            int r2 = O1.a.g(r61)
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r2 != r5) goto L424
            r2 = r5
            goto L42a
        L424:
            int r2 = O1.a.g(r61)
            int r2 = r2 - r16
        L42a:
            int r17 = O1.a.i(r61)
            r22 = r3
            int r3 = O1.a.h(r61)
            r31 = r4
            r28 = r5
            r5 = r30
            r4 = r2
            r2 = r17
            r17 = r0
            r0 = r15
            r15 = r29
            m1.b0 r2 = Nj.C1727u0.n(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r21 = r5
            int r3 = r2.g()
            int r4 = r2.e()
            r14[r12] = r4
            int r16 = r16 + r4
            int r1 = java.lang.Math.max(r1, r3)
            r15.e(r2)
            int r12 = r12 + 1
            r9 = r10
            r29 = r15
            r30 = r21
            r4 = r31
            r15 = r0
            r10 = r7
            r0 = r17
            goto L404
        L469:
            r0 = r15
            r15 = r29
            int r2 = r15.f757c
            if (r2 != 0) goto L473
            r1 = 0
            r16 = 0
        L473:
            S.e$m r0 = r0.f18713b
            float r2 = r0.a()
            int r2 = r6.x0(r2)
            int r3 = r15.f757c
            int r3 = r3 + (-1)
            int r3 = r3 * r2
            int r3 = r3 + r16
            int r2 = O1.a.i(r18)
            int r4 = O1.a.g(r18)
            if (r3 >= r2) goto L48f
            r3 = r2
        L48f:
            if (r3 <= r4) goto L492
            goto L493
        L492:
            r4 = r3
        L493:
            r0.b(r6, r4, r14, r11)
            int r0 = O1.a.j(r18)
            int r2 = O1.a.h(r18)
            if (r1 >= r0) goto L4a1
            r1 = r0
        L4a1:
            if (r1 <= r2) goto L4a4
            goto L4a5
        L4a4:
            r2 = r1
        L4a5:
            S.Q r0 = new S.Q
            r1 = 0
            r0.<init>(r15, r1)
            r3 = r58
            m1.b0 r0 = r6.G0(r2, r4, r3, r0)
            goto L4bd
        L4b2:
            I.H0 r0 = new I.H0
            r2 = r60
            r0.<init>(r2)
            m1.b0 r0 = r6.G0(r1, r1, r3, r0)
        L4bd:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            S.a0 r0 = r0.f64978a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // p252m1.InterfaceC5434a0
    public final int j(p252m1.InterfaceC5474v r8, java.util.List<? extends p252m1.InterfaceC5472u> r9, int r10) {
            r7 = this;
            java.util.ArrayList r9 = p291o1.X.a(r8)
            S.a0 r0 = r7.f64978a
            r0.getClass()
            r7 = 1
            java.lang.Object r7 = p042bi.v.e0(r7, r9)
            java.util.List r7 = (java.util.List) r7
            r1 = 0
            if (r7 == 0) goto L1a
            java.lang.Object r7 = p042bi.v.d0(r7)
            m1.u r7 = (p252m1.InterfaceC5472u) r7
            goto L1b
        L1a:
            r7 = r1
        L1b:
            r2 = 2
            java.lang.Object r2 = p042bi.v.e0(r2, r9)
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L2a
            java.lang.Object r1 = p042bi.v.d0(r2)
            m1.u r1 = (p252m1.InterfaceC5472u) r1
        L2a:
            r2 = 13
            r3 = 0
            long r2 = O1.b.b(r10, r3, r2)
            S.W r4 = r0.f18718g
            r4.b(r7, r1, r2)
            bi.x r7 = p042bi.x.f36258a
            java.lang.Object r9 = p042bi.v.d0(r9)
            java.util.List r9 = (java.util.List) r9
            if (r9 != 0) goto L42
            r1 = r7
            goto L43
        L42:
            r1 = r9
        L43:
            float r7 = r0.f18714c
            int r3 = r8.x0(r7)
            float r7 = r0.f18716e
            int r4 = r8.x0(r7)
            S.W r6 = r0.f18718g
            int r5 = r0.f18717f
            r2 = r10
            int r7 = r0.g(r1, r2, r3, r4, r5, r6)
            return r7
    }

    @Override // p252m1.InterfaceC5434a0
    public final int k(p252m1.InterfaceC5474v r8, java.util.List<? extends p252m1.InterfaceC5472u> r9, int r10) {
            r7 = this;
            java.util.ArrayList r9 = p291o1.X.a(r8)
            S.a0 r0 = r7.f64978a
            r0.getClass()
            r7 = 1
            java.lang.Object r7 = p042bi.v.e0(r7, r9)
            java.util.List r7 = (java.util.List) r7
            r1 = 0
            if (r7 == 0) goto L1a
            java.lang.Object r7 = p042bi.v.d0(r7)
            m1.u r7 = (p252m1.InterfaceC5472u) r7
            goto L1b
        L1a:
            r7 = r1
        L1b:
            r2 = 2
            java.lang.Object r2 = p042bi.v.e0(r2, r9)
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L2a
            java.lang.Object r1 = p042bi.v.d0(r2)
            m1.u r1 = (p252m1.InterfaceC5472u) r1
        L2a:
            r2 = 13
            r3 = 0
            long r2 = O1.b.b(r10, r3, r2)
            S.W r4 = r0.f18718g
            r4.b(r7, r1, r2)
            bi.x r7 = p042bi.x.f36258a
            java.lang.Object r9 = p042bi.v.d0(r9)
            java.util.List r9 = (java.util.List) r9
            if (r9 != 0) goto L42
            r1 = r7
            goto L43
        L42:
            r1 = r9
        L43:
            float r7 = r0.f18714c
            int r3 = r8.x0(r7)
            float r7 = r0.f18716e
            int r4 = r8.x0(r7)
            S.W r6 = r0.f18718g
            int r5 = r0.f18717f
            r2 = r10
            int r7 = r0.g(r1, r2, r3, r4, r5, r6)
            return r7
    }

    @Override // p252m1.InterfaceC5434a0
    public final int l(p252m1.InterfaceC5474v r10, java.util.List<? extends p252m1.InterfaceC5472u> r11, int r12) {
            r9 = this;
            java.util.ArrayList r11 = p291o1.X.a(r10)
            S.a0 r9 = r9.f64978a
            r9.getClass()
            r0 = 1
            java.lang.Object r0 = p042bi.v.e0(r0, r11)
            java.util.List r0 = (java.util.List) r0
            r1 = 0
            if (r0 == 0) goto L1a
            java.lang.Object r0 = p042bi.v.d0(r0)
            m1.u r0 = (p252m1.InterfaceC5472u) r0
            goto L1b
        L1a:
            r0 = r1
        L1b:
            r2 = 2
            java.lang.Object r2 = p042bi.v.e0(r2, r11)
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L2a
            java.lang.Object r1 = p042bi.v.d0(r2)
            m1.u r1 = (p252m1.InterfaceC5472u) r1
        L2a:
            r2 = 7
            r3 = 0
            long r2 = O1.b.b(r3, r12, r2)
            S.W r4 = r9.f18718g
            r4.b(r0, r1, r2)
            bi.x r0 = p042bi.x.f36258a
            java.lang.Object r11 = p042bi.v.d0(r11)
            java.util.List r11 = (java.util.List) r11
            if (r11 != 0) goto L40
            goto L41
        L40:
            r0 = r11
        L41:
            float r11 = r9.f18714c
            int r10 = r10.x0(r11)
            r9.getClass()
            r9 = r0
            java.util.Collection r9 = (java.util.Collection) r9
            int r9 = r9.size()
            r11 = 0
            r1 = r11
            r2 = r1
            r3 = r2
            r4 = r3
        L56:
            if (r1 >= r9) goto L7f
            java.lang.Object r5 = r0.get(r1)
            m1.u r5 = (p252m1.InterfaceC5472u) r5
            int r5 = r5.x(r12)
            int r5 = r5 + r10
            int r6 = r1 + 1
            int r7 = r6 - r3
            r8 = 2147483647(0x7fffffff, float:NaN)
            if (r7 == r8) goto L75
            int r7 = r0.size()
            if (r6 != r7) goto L73
            goto L75
        L73:
            int r4 = r4 + r5
            goto L7d
        L75:
            int r4 = r4 + r5
            int r4 = r4 - r10
            int r2 = java.lang.Math.max(r2, r4)
            r4 = r11
            r3 = r1
        L7d:
            r1 = r6
            goto L56
        L7f:
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MultiContentMeasurePolicyImpl(measurePolicy="
            r0.<init>(r1)
            S.a0 r2 = r2.f64978a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
