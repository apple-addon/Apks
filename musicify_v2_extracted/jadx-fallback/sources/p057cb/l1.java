package p057cb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l1 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f37064a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f37065b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f37066c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f37067d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f37068e;

        public a(java.lang.String r1, java.lang.String r2, java.lang.String r3, p308oi.a<kotlin.Unit> r4, p308oi.a<kotlin.Unit> r5) {
                r0 = this;
                r0.<init>()
                r0.f37064a = r1
                r0.f37065b = r2
                r0.f37066c = r3
                r0.f37067d = r4
                r0.f37068e = r5
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.A r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
                r6 = this;
                S.A r7 = (S.A) r7
                r4 = r8
                z0.n r4 = (p506z0.InterfaceC6988n) r4
                java.lang.Number r9 = (java.lang.Number) r9
                int r8 = r9.intValue()
                java.lang.String r9 = "$this$ModalBottomSheet"
                kotlin.jvm.internal.l.g(r7, r9)
                r7 = r8 & 17
                r8 = 16
                if (r7 != r8) goto L22
                boolean r7 = r4.j()
                if (r7 != 0) goto L1d
                goto L22
            L1d:
                r4.I()
                goto Lbf
            L22:
                O0.i$a r7 = O0.i.a.f14365a
                r8 = 1065353216(0x3f800000, float:1.0)
                O0.i r9 = S.C2062f1.e(r7, r8)
                p1.G0$a r0 = p312p1.G0.f67799a
                S.z1 r1 = new S.z1
                r2 = 0
                r1.<init>(r2)
                O0.i r9 = S.A1.a(r9, r0, r1)
                r0 = 2131165647(0x7f0701cf, float:1.7945517E38)
                float r0 = E1.M.f(r4, r0)
                r1 = 2131165414(0x7f0700e6, float:1.7945044E38)
                float r1 = E1.M.f(r4, r1)
                O0.i r9 = S.O0.g(r9, r0, r1)
                O0.e$a r0 = O0.c.a.f14351n
                S.e$l r1 = S.C2057e.f18733c
                r2 = 48
                S.z r0 = S.C2099x.a(r1, r0, r4, r2)
                long r1 = r4.m()
                int r1 = java.lang.Long.hashCode(r1)
                z0.J0 r2 = r4.q()
                O0.i r9 = O0.h.c(r9, r4)
                o1.g$a r3 = p291o1.InterfaceC5563g.f66765I
                r3.getClass()
                o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r5 = r4.k()
                if (r5 == 0) goto Lc2
                r4.G()
                boolean r5 = r4.g()
                if (r5 == 0) goto L7c
                r4.H(r3)
                goto L7f
            L7c:
                r4.r()
            L7f:
                o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r0, r3, r4)
                o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r2, r0, r4)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
                o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r4, r0, r1)
                o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r4, r0)
                o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r9, r0, r4)
                r9 = 0
                java.lang.String r0 = r6.f37064a
                java.lang.String r1 = r6.f37065b
                p057cb.l1.f(r0, r1, r4, r9)
                float r9 = p057cb.m1.f37077e
                O0.i r9 = S.C2062f1.f(r7, r9)
                E1.M.c(r9, r4)
                O0.i r3 = S.C2062f1.e(r7, r8)
                oi.a<kotlin.Unit> r1 = r6.f37067d
                oi.a<kotlin.Unit> r2 = r6.f37068e
                java.lang.String r0 = r6.f37066c
                r5 = 3072(0xc00, float:4.305E-42)
                p057cb.l1.e(r0, r1, r2, r3, r4, r5)
                r4.u()
            Lbf:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            Lc2:
                Nj.K.g()
                r6 = 0
                throw r6
        }
    }

    public static final void a(java.lang.String r21, java.lang.String r22, java.lang.String r23, p308oi.a<kotlin.Unit> r24, p308oi.a<kotlin.Unit> r25, p506z0.InterfaceC6988n r26, int r27) {
            r3 = r23
            r4 = r24
            r5 = r25
            java.lang.String r0 = "ctaText"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "onTryClick"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "onDismiss"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = -1681817992(0xffffffff9bc17e78, float:-3.20109E-22)
            r1 = r26
            z0.q r6 = r1.i(r0)
            r1 = r21
            boolean r0 = r6.O(r1)
            r2 = 2
            if (r0 == 0) goto L29
            r0 = 4
            goto L2a
        L29:
            r0 = r2
        L2a:
            r0 = r27 | r0
            r7 = r22
            boolean r8 = r6.O(r7)
            if (r8 == 0) goto L37
            r8 = 32
            goto L39
        L37:
            r8 = 16
        L39:
            r0 = r0 | r8
            boolean r8 = r6.O(r3)
            if (r8 == 0) goto L43
            r8 = 256(0x100, float:3.59E-43)
            goto L45
        L43:
            r8 = 128(0x80, float:1.8E-43)
        L45:
            r0 = r0 | r8
            boolean r8 = r6.C(r4)
            if (r8 == 0) goto L4f
            r8 = 2048(0x800, float:2.87E-42)
            goto L51
        L4f:
            r8 = 1024(0x400, float:1.435E-42)
        L51:
            r0 = r0 | r8
            boolean r8 = r6.C(r5)
            if (r8 == 0) goto L5b
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L5d
        L5b:
            r8 = 8192(0x2000, float:1.148E-41)
        L5d:
            r8 = r8 | r0
            r0 = r8 & 9363(0x2493, float:1.312E-41)
            r9 = 9362(0x2492, float:1.3119E-41)
            if (r0 != r9) goto L71
            boolean r0 = r6.j()
            if (r0 != 0) goto L6b
            goto L71
        L6b:
            r6.I()
            r17 = r6
            goto La8
        L71:
            r0 = 6
            r9 = 1
            w0.n4 r10 = p446w0.N2.f(r9, r6, r0, r2)
            r0 = 2131099698(0x7f060032, float:1.7811757E38)
            long r11 = p411u1.a.a(r6, r0)
            cb.l1$a r0 = new cb.l1$a
            r2 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r1 = -1510447530(0xffffffffa5f86656, float:-4.3090488E-16)
            H0.h r16 = H0.i.c(r1, r9, r0, r6)
            int r0 = r8 >> 12
            r18 = r0 & 14
            r14 = 0
            r15 = 0
            r1 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r8 = 0
            r2 = r10
            r10 = 0
            r17 = r6
            r6 = r11
            r11 = 0
            r13 = 0
            r19 = 3072(0xc00, float:4.305E-42)
            r20 = 8122(0x1fba, float:1.1381E-41)
            r0 = r25
            p446w0.N2.a(r0, r1, r2, r3, r4, r5, r6, r8, r10, r11, r13, r14, r15, r16, r17, r18, r19, r20)
        La8:
            z0.S0 r7 = r17.a0()
            if (r7 == 0) goto Lc1
            cb.e1 r0 = new cb.e1
            r1 = r21
            r2 = r22
            r3 = r23
            r4 = r24
            r5 = r25
            r6 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        Lc1:
            return
    }

    public static final void b(java.lang.String r22, java.lang.String r23, java.lang.String r24, p308oi.a<kotlin.Unit> r25, p308oi.a<kotlin.Unit> r26, p506z0.InterfaceC6988n r27, int r28) {
            r1 = r22
            r2 = r23
            r3 = r24
            r4 = r25
            r5 = r26
            r0 = 0
            java.lang.String r6 = "ctaText"
            kotlin.jvm.internal.l.g(r3, r6)
            java.lang.String r6 = "onTryClick"
            kotlin.jvm.internal.l.g(r4, r6)
            java.lang.String r6 = "onNotNowClick"
            kotlin.jvm.internal.l.g(r5, r6)
            r6 = 44686336(0x2a9dc00, float:2.4958592E-37)
            r7 = r27
            z0.q r7 = r7.i(r6)
            boolean r6 = r7.O(r1)
            if (r6 == 0) goto L2b
            r6 = 4
            goto L2c
        L2b:
            r6 = 2
        L2c:
            r6 = r28 | r6
            boolean r9 = r7.O(r2)
            if (r9 == 0) goto L37
            r9 = 32
            goto L39
        L37:
            r9 = 16
        L39:
            r6 = r6 | r9
            boolean r9 = r7.O(r3)
            if (r9 == 0) goto L43
            r9 = 256(0x100, float:3.59E-43)
            goto L45
        L43:
            r9 = 128(0x80, float:1.8E-43)
        L45:
            r6 = r6 | r9
            boolean r9 = r7.C(r4)
            if (r9 == 0) goto L4f
            r9 = 2048(0x800, float:2.87E-42)
            goto L51
        L4f:
            r9 = 1024(0x400, float:1.435E-42)
        L51:
            r6 = r6 | r9
            boolean r9 = r7.C(r5)
            if (r9 == 0) goto L5b
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L5d
        L5b:
            r9 = 8192(0x2000, float:1.148E-41)
        L5d:
            r6 = r6 | r9
            r9 = r6 & 9363(0x2493, float:1.312E-41)
            r10 = 9362(0x2492, float:1.3119E-41)
            if (r9 != r10) goto L70
            boolean r9 = r7.j()
            if (r9 != 0) goto L6b
            goto L70
        L6b:
            r7.I()
            goto L1b0
        L70:
            O0.i$a r9 = O0.i.a.f14365a
            r10 = 1065353216(0x3f800000, float:1.0)
            O0.i r11 = S.C2062f1.d(r9, r10)
            O0.e r12 = O0.c.a.f14339a
            m1.a0 r12 = S.C2076l.d(r12, r0)
            long r13 = r7.f86140T
            int r13 = java.lang.Long.hashCode(r13)
            z0.J0 r14 = r7.T()
            O0.i r11 = O0.h.c(r11, r7)
            o1.g$a r15 = p291o1.InterfaceC5563g.f66765I
            r15.getClass()
            o1.E$a r15 = p291o1.InterfaceC5563g.a.f66767b
            r7.G()
            boolean r8 = r7.f86139S
            if (r8 == 0) goto L9e
            r7.H(r15)
            goto La1
        L9e:
            r7.r()
        La1:
            o1.g$a$c r8 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r12, r8, r7)
            o1.g$a$e r12 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r14, r12, r7)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            o1.g$a$b r14 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r7, r13, r14)
            o1.g$a$a r13 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r7, r13)
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r11, r0, r7)
            O0.i r16 = S.C2062f1.d(r9, r10)
            java.util.WeakHashMap<android.view.View, S.w1> r11 = S.w1.f18866x
            S.w1 r11 = S.w1.a.c(r7)
            S.b r11 = r11.f18873g
            S.m0 r11 = S.x1.b(r11, r7)
            float r20 = r11.a()
            r18 = 0
            r19 = 0
            r17 = 0
            r21 = 7
            O0.i r11 = S.O0.j(r16, r17, r18, r19, r20, r21)
            S.e$l r10 = S.C2057e.f18733c
            O0.e$a r3 = O0.c.a.f14350m
            r4 = 0
            S.z r3 = S.C2099x.a(r10, r3, r7, r4)
            r4 = r9
            long r9 = r7.f86140T
            int r9 = java.lang.Long.hashCode(r9)
            z0.J0 r10 = r7.T()
            O0.i r11 = O0.h.c(r11, r7)
            r7.G()
            r17 = r4
            boolean r4 = r7.f86139S
            if (r4 == 0) goto L103
            r7.H(r15)
            goto L106
        L103:
            r7.r()
        L106:
            p506z0.H1.c(r3, r8, r7)
            p506z0.H1.c(r10, r12, r7)
            J3.C1366x.f(r9, r7, r14, r7, r13)
            p506z0.H1.c(r11, r0, r7)
            int r3 = r6 >> 12
            r3 = r3 & 14
            d(r5, r7, r3)
            r3 = 1065353216(0x3f800000, float:1.0)
            double r9 = (double) r3
            r18 = 0
            int r4 = (r9 > r18 ? 1 : (r9 == r18 ? 0 : -1))
            if (r4 <= 0) goto L123
            goto L128
        L123:
            java.lang.String r4 = "invalid weight; must be greater than zero"
            T.a.a(r4)
        L128:
            S.x0 r4 = new S.x0
            r9 = 1
            r4.<init>(r3, r9)
            O0.i r4 = S.C2062f1.e(r4, r3)
            r3 = 2131165647(0x7f0701cf, float:1.7945517E38)
            float r10 = E1.M.f(r7, r3)
            r11 = 0
            r3 = 2
            O0.i r3 = S.O0.h(r4, r10, r11, r3)
            O0.e r4 = O0.c.a.f14343e
            r10 = 0
            m1.a0 r4 = S.C2076l.d(r4, r10)
            long r10 = r7.f86140T
            int r10 = java.lang.Long.hashCode(r10)
            z0.J0 r11 = r7.T()
            O0.i r3 = O0.h.c(r3, r7)
            r7.G()
            boolean r9 = r7.f86139S
            if (r9 == 0) goto L15f
            r7.H(r15)
            goto L162
        L15f:
            r7.r()
        L162:
            p506z0.H1.c(r4, r8, r7)
            p506z0.H1.c(r11, r12, r7)
            J3.C1366x.f(r10, r7, r14, r7, r13)
            p506z0.H1.c(r3, r0, r7)
            r0 = r6 & 126(0x7e, float:1.77E-43)
            f(r1, r2, r7, r0)
            r0 = 1
            r7.Y(r0)
            r4 = r17
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r0 = S.C2062f1.e(r4, r3)
            p1.G0$a r3 = p312p1.G0.f67799a
            S.z1 r4 = new S.z1
            r10 = 0
            r4.<init>(r10)
            O0.i r0 = S.A1.a(r0, r3, r4)
            r3 = 2131165647(0x7f0701cf, float:1.7945517E38)
            float r3 = E1.M.f(r7, r3)
            r4 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r4 = E1.M.f(r7, r4)
            O0.i r0 = S.O0.g(r0, r3, r4)
            int r3 = r6 >> 6
            r8 = r3 & 1022(0x3fe, float:1.432E-42)
            r3 = r24
            r4 = r25
            r6 = r0
            e(r3, r4, r5, r6, r7, r8)
            r0 = 1
            r7.Y(r0)
            r7.Y(r0)
        L1b0:
            z0.S0 r7 = r7.a0()
            if (r7 == 0) goto L1c5
            cb.f1 r0 = new cb.f1
            r3 = r24
            r4 = r25
            r5 = r26
            r6 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L1c5:
            return
    }

    public static final void c(java.lang.String r36, java.lang.String r37, p506z0.InterfaceC6988n r38, int r39) {
            r0 = r36
            r8 = r37
            r9 = r39
            r1 = -1437596923(0xffffffffaa500305, float:-1.8475159E-13)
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
            goto L1c4
        L38:
            O0.i$a r3 = O0.i.a.f14365a
            float r4 = p057cb.m1.f37074b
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
            if (r11 == 0) goto L9c
            r5.H(r10)
            goto L9f
        L9c:
            r5.r()
        L9f:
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
            if (r0 == 0) goto Lf1
            int r4 = r0.length()
            if (r4 != 0) goto Lc6
            goto Lf1
        Lc6:
            r2 = 1832007296(0x6d323680, float:3.4471386E27)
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
            goto L1c1
        Lf1:
            r1 = 1832294604(0x6d3698cc, float:3.531937E27)
            r5.P(r1)
            if (r8 == 0) goto L12f
            java.lang.CharSequence r1 = Gj.A.k0(r8)
            java.lang.String r1 = r1.toString()
            if (r1 == 0) goto L12f
            java.lang.String r3 = " "
            java.lang.String[] r3 = new java.lang.String[]{r3}
            java.util.List r1 = Gj.A.a0(r1, r3, r12)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r1 = r1.iterator()
        L118:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L130
            java.lang.Object r4 = r1.next()
            r6 = r4
            java.lang.String r6 = (java.lang.String) r6
            int r6 = r6.length()
            if (r6 <= 0) goto L118
            r3.add(r4)
            goto L118
        L12f:
            r3 = 0
        L130:
            if (r3 != 0) goto L134
            bi.x r3 = p042bi.x.f36258a
        L134:
            int r1 = r3.size()
            if (r1 < r2) goto L166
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
            goto L181
        L166:
            int r1 = r3.size()
            if (r1 != r10) goto L17f
            java.lang.Object r1 = r3.get(r13)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            char r1 = Gj.B.n0(r1)
            char r1 = java.lang.Character.toUpperCase(r1)
            java.lang.String r1 = java.lang.String.valueOf(r1)
            goto L181
        L17f:
            java.lang.String r1 = ""
        L181:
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
        L1c1:
            r5.Y(r1)
        L1c4:
            z0.S0 r1 = r5.a0()
            if (r1 == 0) goto L1d2
            cb.k1 r2 = new cb.k1
            r3 = 0
            r2.<init>(r9, r3, r0, r8)
            r1.f85921d = r2
        L1d2:
            return
    }

    public static final void d(p308oi.a<kotlin.Unit> r36, p506z0.InterfaceC6988n r37, int r38) {
            r0 = r36
            r1 = r38
            r2 = 17900646(0x1112466, float:2.6658408E-38)
            r3 = r37
            z0.q r10 = r3.i(r2)
            r2 = r1 & 6
            r13 = 4
            r3 = 2
            if (r2 != 0) goto L1e
            boolean r2 = r10.C(r0)
            if (r2 == 0) goto L1b
            r2 = r13
            goto L1c
        L1b:
            r2 = r3
        L1c:
            r2 = r2 | r1
            goto L1f
        L1e:
            r2 = r1
        L1f:
            r4 = r2 & 3
            if (r4 != r3) goto L2f
            boolean r4 = r10.j()
            if (r4 != 0) goto L2a
            goto L2f
        L2a:
            r10.I()
            goto L18d
        L2f:
            O0.i$a r4 = O0.i.a.f14365a
            r14 = 1065353216(0x3f800000, float:1.0)
            O0.i r5 = S.C2062f1.e(r4, r14)
            float r6 = p057cb.m1.f37073a
            O0.i r5 = S.C2062f1.f(r5, r6)
            r6 = 2131100751(0x7f06044f, float:1.7813892E38)
            long r6 = p411u1.a.a(r10, r6)
            V0.y r8 = new V0.y
            r8.<init>(r6)
            r6 = 2131100750(0x7f06044e, float:1.781389E38)
            long r6 = p411u1.a.a(r10, r6)
            V0.y r9 = new V0.y
            r9.<init>(r6)
            V0.y[] r6 = new V0.C2558y[]{r8, r9}
            java.util.List r6 = p042bi.o.t(r6)
            r7 = 0
            r15 = 14
            V0.S r6 = V0.AbstractC2555v.a.a(r6, r7, r7, r15)
            r8 = 0
            r9 = 6
            O0.i r5 = K.C1565w.a(r5, r6, r8, r9)
            r6 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r8 = E1.M.f(r10, r6)
            O0.i r3 = S.O0.h(r5, r8, r7, r3)
            O0.e$b r5 = O0.c.a.f14349k
            S.e$k r7 = S.C2057e.f18731a
            r8 = 48
            S.a1 r5 = S.Y0.a(r7, r5, r10, r8)
            long r7 = r10.f86140T
            int r7 = java.lang.Long.hashCode(r7)
            z0.J0 r8 = r10.T()
            O0.i r3 = O0.h.c(r3, r10)
            o1.g$a r11 = p291o1.InterfaceC5563g.f66765I
            r11.getClass()
            o1.E$a r11 = p291o1.InterfaceC5563g.a.f66767b
            r10.G()
            boolean r12 = r10.f86139S
            if (r12 == 0) goto L9f
            r10.H(r11)
            goto La2
        L9f:
            r10.r()
        La2:
            o1.g$a$c r11 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r11, r10)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r8, r5, r10)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r7)
            o1.g$a$b r7 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r10, r5, r7)
            o1.g$a$a r5 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r10, r5)
            o1.g$a$d r5 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r5, r10)
            r3 = 2131166779(0x7f07063b, float:1.7947813E38)
            float r3 = E1.M.f(r10, r3)
            O0.i r5 = S.C2062f1.f(r4, r3)
            r3 = 2131231568(0x7f080350, float:1.807922E38)
            Z0.c r3 = p411u1.c.a(r3, r10, r9)
            long r7 = V0.C2558y.f23307e
            r4 = r9
            V0.r r9 = new V0.r
            r11 = 5
            r9.<init>(r7, r11)
            r11 = r7
            r7 = 0
            r8 = 0
            r16 = r4
            r4 = 0
            r17 = r6
            r6 = 0
            r18 = r11
            r11 = 1572920(0x180038, float:2.20413E-39)
            r12 = 56
            r37 = r15
            r15 = r17
            K.A0.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r3 = 2132020192(0x7f140be0, float:1.967874E38)
            java.lang.String r3 = O1.q.s(r10, r3)
            z0.E1 r4 = Rb.n.f17010e
            java.lang.Object r4 = r10.y(r4)
            bc.g r4 = (p036bc.g) r4
            g8.a r4 = r4.l
            z1.X r23 = r4.d(r10)
            double r4 = (double) r14
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 <= 0) goto L10e
            goto L113
        L10e:
            java.lang.String r4 = "invalid weight; must be greater than zero"
            T.a.a(r4)
        L113:
            S.x0 r4 = new S.x0
            r5 = 1
            r4.<init>(r14, r5)
            r6 = -890619254(0xffffffffcaea3a8a, float:-7675205.0)
            r10.P(r6)
            r2 = r2 & 14
            r6 = 0
            if (r2 != r13) goto L126
            r2 = r5
            goto L127
        L126:
            r2 = r6
        L127:
            java.lang.Object r7 = r10.A()
            if (r2 != 0) goto L131
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r2) goto L13a
        L131:
            cb.i1 r7 = new cb.i1
            r2 = 0
            r7.<init>(r2, r0)
            r10.t(r7)
        L13a:
            r28 = r7
            oi.a r28 = (p308oi.a) r28
            r10.Y(r6)
            r26 = 0
            r27 = 0
            r25 = 0
            r29 = 15
            r24 = r4
            O0.i r30 = K.U.c(r24, r25, r26, r27, r28, r29)
            float r31 = E1.M.f(r10, r15)
            r33 = 0
            r34 = 0
            r32 = 0
            r35 = 14
            O0.i r4 = S.O0.j(r30, r31, r32, r33, r34, r35)
            K1.h r15 = new K1.h
            r2 = 6
            r15.<init>(r2)
            r22 = 0
            r25 = 384(0x180, float:5.38E-43)
            r7 = 0
            r9 = 0
            r24 = r10
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r16 = 0
            r2 = r5
            r5 = r18
            r18 = 2
            r19 = 0
            r20 = 2
            r21 = 0
            r26 = 24960(0x6180, float:3.4976E-41)
            r27 = 109560(0x1abf8, float:1.53526E-40)
            p446w0.S5.b(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r10 = r24
            r10.Y(r2)
        L18d:
            z0.S0 r2 = r10.a0()
            if (r2 == 0) goto L19a
            cb.j1 r3 = new cb.j1
            r3.<init>(r1, r0)
            r2.f85921d = r3
        L19a:
            return
    }

    public static final void e(java.lang.String r20, p308oi.a r21, p308oi.a r22, O0.i r23, p506z0.InterfaceC6988n r24, int r25) {
            r4 = r23
            r5 = r25
            r0 = -435006203(0xffffffffe6125505, float:-1.7275846E23)
            r1 = r24
            z0.q r0 = r1.i(r0)
            r1 = r5 & 6
            if (r1 != 0) goto L1e
            r1 = r20
            boolean r2 = r0.O(r1)
            if (r2 == 0) goto L1b
            r2 = 4
            goto L1c
        L1b:
            r2 = 2
        L1c:
            r2 = r2 | r5
            goto L21
        L1e:
            r1 = r20
            r2 = r5
        L21:
            r3 = r5 & 48
            r7 = r21
            if (r3 != 0) goto L33
            boolean r3 = r0.C(r7)
            if (r3 == 0) goto L30
            r3 = 32
            goto L32
        L30:
            r3 = 16
        L32:
            r2 = r2 | r3
        L33:
            r3 = r5 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L46
            r3 = r22
            boolean r6 = r0.C(r3)
            if (r6 == 0) goto L42
            r6 = 256(0x100, float:3.59E-43)
            goto L44
        L42:
            r6 = 128(0x80, float:1.8E-43)
        L44:
            r2 = r2 | r6
            goto L48
        L46:
            r3 = r22
        L48:
            r6 = r5 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L58
            boolean r6 = r0.O(r4)
            if (r6 == 0) goto L55
            r6 = 2048(0x800, float:2.87E-42)
            goto L57
        L55:
            r6 = 1024(0x400, float:1.435E-42)
        L57:
            r2 = r2 | r6
        L58:
            r6 = r2 & 1171(0x493, float:1.641E-42)
            r8 = 1170(0x492, float:1.64E-42)
            if (r6 != r8) goto L6b
            boolean r6 = r0.j()
            if (r6 != 0) goto L65
            goto L6b
        L65:
            r0.I()
            r6 = r0
            goto L113
        L6b:
            O0.e$a r6 = O0.c.a.f14351n
            S.e$l r8 = S.C2057e.f18733c
            r9 = 48
            S.z r6 = S.C2099x.a(r8, r6, r0, r9)
            long r8 = r0.f86140T
            int r8 = java.lang.Long.hashCode(r8)
            z0.J0 r9 = r0.T()
            O0.i r10 = O0.h.c(r4, r0)
            o1.g$a r11 = p291o1.InterfaceC5563g.f66765I
            r11.getClass()
            o1.E$a r11 = p291o1.InterfaceC5563g.a.f66767b
            r0.G()
            boolean r12 = r0.f86139S
            if (r12 == 0) goto L95
            r0.H(r11)
            goto L98
        L95:
            r0.r()
        L98:
            o1.g$a$c r11 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r6, r11, r0)
            o1.g$a$e r6 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r9, r6, r0)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r8)
            o1.g$a$b r8 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r0, r6, r8)
            o1.g$a$a r6 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r0, r6)
            o1.g$a$d r6 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r10, r6, r0)
            O0.i$a r6 = O0.i.a.f14365a
            r8 = 1065353216(0x3f800000, float:1.0)
            r9 = r8
            O0.i r8 = S.C2062f1.e(r6, r9)
            r10 = r2 & 14
            r10 = r10 | 384(0x180, float:5.38E-43)
            r11 = r2 & 112(0x70, float:1.57E-43)
            r17 = r10 | r11
            r14 = 0
            r15 = 0
            r10 = r9
            r9 = 0
            r12 = r10
            r10 = 0
            r16 = r12
            r12 = 0
            r18 = 248(0xf8, float:3.48E-43)
            r19 = r16
            r16 = r0
            r0 = r6
            r6 = r1
            r1 = r19
            Sb.C2293u1.a(r6, r7, r8, r9, r10, r12, r14, r15, r16, r17, r18)
            r6 = r16
            float r7 = p057cb.m1.f37076d
            O0.i r7 = S.C2062f1.f(r0, r7)
            E1.M.c(r7, r6)
            r7 = 2132020192(0x7f140be0, float:1.967874E38)
            java.lang.String r7 = O1.q.s(r6, r7)
            long r12 = V0.C2558y.f23310h
            O0.i r8 = S.C2062f1.e(r0, r1)
            int r0 = r2 >> 3
            r0 = r0 & 112(0x70, float:1.57E-43)
            r1 = 196992(0x30180, float:2.76045E-40)
            r17 = r0 | r1
            r14 = 0
            r15 = 0
            r9 = 0
            r10 = 0
            r18 = 216(0xd8, float:3.03E-43)
            r16 = r6
            r6 = r7
            r7 = r3
            Sb.C2293u1.a(r6, r7, r8, r9, r10, r12, r14, r15, r16, r17, r18)
            r6 = r16
            r0 = 1
            r6.Y(r0)
        L113:
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto L126
            cb.h1 r0 = new cb.h1
            r1 = r20
            r2 = r21
            r3 = r22
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L126:
            return
    }

    public static final void f(java.lang.String r33, java.lang.String r34, p506z0.InterfaceC6988n r35, int r36) {
            r0 = r33
            r1 = r34
            r3 = 1991338900(0x76b16b94, float:1.7992549E33)
            r4 = r35
            z0.q r3 = r4.i(r3)
            boolean r4 = r3.O(r0)
            if (r4 == 0) goto L15
            r4 = 4
            goto L16
        L15:
            r4 = 2
        L16:
            r4 = r36 | r4
            boolean r5 = r3.O(r1)
            if (r5 == 0) goto L21
            r5 = 32
            goto L23
        L21:
            r5 = 16
        L23:
            r4 = r4 | r5
            r5 = r4 & 19
            r6 = 18
            if (r5 != r6) goto L37
            boolean r5 = r3.j()
            if (r5 != 0) goto L31
            goto L37
        L31:
            r3.I()
            r4 = r3
            goto L16d
        L37:
            O0.i$a r5 = O0.i.a.f14365a
            r6 = 1065353216(0x3f800000, float:1.0)
            O0.i r7 = S.C2062f1.e(r5, r6)
            O0.e$a r8 = O0.c.a.f14351n
            S.e$c r9 = S.C2057e.f18735e
            r10 = 54
            S.z r8 = S.C2099x.a(r9, r8, r3, r10)
            long r9 = r3.f86140T
            int r9 = java.lang.Long.hashCode(r9)
            z0.J0 r10 = r3.T()
            O0.i r7 = O0.h.c(r7, r3)
            o1.g$a r11 = p291o1.InterfaceC5563g.f66765I
            r11.getClass()
            o1.E$a r11 = p291o1.InterfaceC5563g.a.f66767b
            r3.G()
            boolean r12 = r3.f86139S
            if (r12 == 0) goto L69
            r3.H(r11)
            goto L6c
        L69:
            r3.r()
        L6c:
            o1.g$a$c r11 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r8, r11, r3)
            o1.g$a$e r8 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r10, r8, r3)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r9)
            o1.g$a$b r9 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r3, r8, r9)
            o1.g$a$a r8 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r3, r8)
            o1.g$a$d r8 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r7, r8, r3)
            r4 = r4 & 126(0x7e, float:1.77E-43)
            c(r0, r1, r3, r4)
            float r4 = p057cb.m1.f37075c
            O0.i r4 = S.C2062f1.f(r5, r4)
            E1.M.c(r4, r3)
            r4 = 2132020136(0x7f140ba8, float:1.9678627E38)
            java.lang.String r4 = O1.q.s(r3, r4)
            z0.E1 r7 = Rb.n.f17010e
            java.lang.Object r8 = r3.y(r7)
            bc.g r8 = (p036bc.g) r8
            g8.a r8 = r8.f35706i
            z1.X r24 = r8.d(r3)
            z0.E1 r8 = Rb.n.f17009d
            java.lang.Object r9 = r3.y(r8)
            bc.a r9 = (p036bc.a) r9
            long r9 = r9.f35667z
            O0.i r11 = S.C2062f1.e(r5, r6)
            r12 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r15 = E1.M.f(r3, r12)
            r13 = 0
            r14 = 0
            r12 = 0
            r16 = 7
            O0.i r11 = S.O0.j(r11, r12, r13, r14, r15, r16)
            K1.h r12 = new K1.h
            r13 = 3
            r12.<init>(r13)
            r23 = 0
            r26 = 0
            r14 = r6
            r15 = r7
            r6 = r9
            r10 = r8
            r8 = 0
            r16 = r10
            r10 = 0
            r17 = r5
            r5 = r11
            r11 = 0
            r18 = r16
            r16 = r12
            r12 = 0
            r20 = r13
            r19 = r14
            r13 = 0
            r21 = r15
            r15 = 0
            r22 = r17
            r25 = r18
            r17 = 0
            r27 = r19
            r19 = 0
            r28 = r20
            r20 = 0
            r29 = r21
            r21 = 0
            r30 = r22
            r22 = 0
            r31 = r27
            r27 = 0
            r32 = r28
            r28 = 130040(0x1fbf8, float:1.82225E-40)
            r1 = r25
            r0 = r29
            r2 = r32
            r25 = r3
            r3 = r30
            p446w0.S5.b(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r4 = r25
            r5 = 2132020135(0x7f140ba7, float:1.9678625E38)
            java.lang.String r5 = O1.q.s(r4, r5)
            java.lang.Object r0 = r4.y(r0)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.f35716t
            z1.X r24 = r0.d(r4)
            java.lang.Object r0 = r4.y(r1)
            bc.a r0 = (p036bc.a) r0
            long r6 = r0.f35614A
            r14 = 1065353216(0x3f800000, float:1.0)
            O0.i r0 = S.C2062f1.e(r3, r14)
            K1.h r1 = new K1.h
            r1.<init>(r2)
            r23 = 0
            r26 = 48
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r27 = 0
            r28 = 130040(0x1fbf8, float:1.82225E-40)
            r16 = r1
            r25 = r4
            r4 = r5
            r5 = r0
            p446w0.S5.b(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r4 = r25
            r0 = 1
            r4.Y(r0)
        L16d:
            z0.S0 r0 = r4.a0()
            if (r0 == 0) goto L180
            cb.g1 r1 = new cb.g1
            r2 = r33
            r3 = r34
            r4 = r36
            r1.<init>(r2, r3, r4)
            r0.f85921d = r1
        L180:
            return
    }

    public static final java.lang.String g(android.content.Context r2) {
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            java.lang.String r0 = "FUSE.UpsellBanner.Subscribe.Short"
            java.lang.String r0 = Qb.a.f(r0)
            int r1 = r0.length()
            if (r1 <= 0) goto L12
            return r0
        L12:
            boolean r0 = p202ja.a1.d()
            if (r0 == 0) goto L23
            r0 = 2132018189(0x7f14040d, float:1.9674678E38)
            java.lang.String r2 = r2.getString(r0)
            kotlin.jvm.internal.l.d(r2)
            return r2
        L23:
            Qj.y0 r0 = p202ja.a1.f60657H
            java.lang.Object r0 = r0.getValue()
            O2.e r0 = (O2.e) r0
            if (r0 == 0) goto L37
            O2.e$a<java.lang.String> r1 = p202ja.a1.f60675r
            java.lang.Object r0 = r0.c(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L39
        L37:
            java.lang.String r0 = ""
        L39:
            int r1 = r0.length()
            if (r1 != 0) goto L4c
            r0 = 2132018190(0x7f14040e, float:1.967468E38)
            java.lang.String r2 = r2.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
        L4c:
            return r0
    }
}
