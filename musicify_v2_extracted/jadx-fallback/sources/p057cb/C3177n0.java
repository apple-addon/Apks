package p057cb;

/* JADX INFO: renamed from: cb.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3177n0 {

    /* JADX INFO: renamed from: cb.n0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<java.lang.String, kotlin.Unit> f37081a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p079db.d f37082b;

        public a(p308oi.l<? super java.lang.String, kotlin.Unit> r1, p079db.d r2) {
                r0 = this;
                r0.<init>()
                r0.f37081a = r1
                r0.f37082b = r2
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r1 = this;
                db.d r0 = r1.f37082b
                java.lang.String r0 = r0.f56706a
                oi.l<java.lang.String, kotlin.Unit> r1 = r1.f37081a
                r1.invoke(r0)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: renamed from: cb.n0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<java.lang.String, kotlin.Unit> f37083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p079db.d f37084b;

        public b(p308oi.l<? super java.lang.String, kotlin.Unit> r1, p079db.d r2) {
                r0 = this;
                r0.<init>()
                r0.f37083a = r1
                r0.f37084b = r2
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r1 = this;
                db.d r0 = r1.f37084b
                java.lang.String r0 = r0.f56706a
                oi.l<java.lang.String, kotlin.Unit> r1 = r1.f37083a
                r1.invoke(r0)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: renamed from: cb.n0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.l<java.lang.Integer, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ I.b1 f37085a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.util.List f37086b;

        public c(I.b1 r1, java.util.List r2) {
                r0 = this;
                r0.<init>()
                r0.f37085a = r1
                r0.f37086b = r2
                return
        }

        @Override // p308oi.l
        public final java.lang.Object invoke(java.lang.Integer r2) {
                r1 = this;
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.util.List r0 = r1.f37086b
                java.lang.Object r2 = r0.get(r2)
                I.b1 r1 = r1.f37085a
                java.lang.Object r1 = r1.invoke(r2)
                return r1
        }
    }

    /* JADX INFO: renamed from: cb.n0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.l<java.lang.Integer, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.List f37087a;

        public d(java.util.List r1) {
                r0 = this;
                r0.<init>()
                r0.f37087a = r1
                return
        }

        @Override // p308oi.l
        public final java.lang.Object invoke(java.lang.Integer r1) {
                r0 = this;
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                java.util.List r0 = r0.f37087a
                r0.get(r1)
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: renamed from: cb.n0$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.List f37088a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.l f37089b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.l f37090c;

        public e(java.util.List r1, p308oi.l r2, p308oi.l r3) {
                r0 = this;
                r0.<init>()
                r0.f37088a = r1
                r0.f37089b = r2
                r0.f37090c = r3
                return
        }

        @Override // p308oi.r
        public final kotlin.Unit invoke(U.InterfaceC2404d r4, java.lang.Integer r5, p506z0.InterfaceC6988n r6, java.lang.Integer r7) {
                r3 = this;
                U.d r4 = (U.InterfaceC2404d) r4
                java.lang.Number r5 = (java.lang.Number) r5
                int r5 = r5.intValue()
                z0.n r6 = (p506z0.InterfaceC6988n) r6
                java.lang.Number r7 = (java.lang.Number) r7
                int r7 = r7.intValue()
                r0 = r7 & 6
                if (r0 != 0) goto L1f
                boolean r4 = r6.O(r4)
                if (r4 == 0) goto L1c
                r4 = 4
                goto L1d
            L1c:
                r4 = 2
            L1d:
                r4 = r4 | r7
                goto L20
            L1f:
                r4 = r7
            L20:
                r7 = r7 & 48
                if (r7 != 0) goto L30
                boolean r7 = r6.e(r5)
                if (r7 == 0) goto L2d
                r7 = 32
                goto L2f
            L2d:
                r7 = 16
            L2f:
                r4 = r4 | r7
            L30:
                r7 = r4 & 147(0x93, float:2.06E-43)
                r0 = 146(0x92, float:2.05E-43)
                r1 = 0
                r2 = 1
                if (r7 == r0) goto L3a
                r7 = r2
                goto L3b
            L3a:
                r7 = r1
            L3b:
                r4 = r4 & r2
                boolean r4 = r6.s(r4, r7)
                if (r4 == 0) goto La5
                java.util.List r4 = r3.f37088a
                java.lang.Object r4 = r4.get(r5)
                db.d r4 = (p079db.d) r4
                r5 = 1686782058(0x648a406a, float:2.0402338E22)
                r6.P(r5)
                r5 = 747152147(0x2c88a313, float:3.8834574E-12)
                r6.P(r5)
                oi.l r5 = r3.f37089b
                boolean r7 = r6.O(r5)
                boolean r0 = r6.O(r4)
                r7 = r7 | r0
                java.lang.Object r0 = r6.A()
                z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
                if (r7 != 0) goto L6b
                if (r0 != r2) goto L73
            L6b:
                cb.n0$a r0 = new cb.n0$a
                r0.<init>(r5, r4)
                r6.t(r0)
            L73:
                oi.a r0 = (p308oi.a) r0
                r6.J()
                r5 = 747154291(0x2c88ab73, float:3.884387E-12)
                r6.P(r5)
                oi.l r3 = r3.f37090c
                boolean r5 = r6.O(r3)
                boolean r7 = r6.O(r4)
                r5 = r5 | r7
                java.lang.Object r7 = r6.A()
                if (r5 != 0) goto L91
                if (r7 != r2) goto L99
            L91:
                cb.n0$b r7 = new cb.n0$b
                r7.<init>(r3, r4)
                r6.t(r7)
            L99:
                oi.a r7 = (p308oi.a) r7
                r6.J()
                p057cb.C3177n0.c(r4, r0, r7, r6, r1)
                r6.J()
                goto La8
            La5:
                r6.I()
            La8:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public static final void a(int r20, float r21, long r22, java.lang.String r24, p308oi.a<kotlin.Unit> r25, p506z0.InterfaceC6988n r26, int r27) {
            r1 = r20
            r2 = r21
            r3 = r22
            r7 = r27
            r0 = -1874992537(0xffffffff903de267, float:-3.7448092E-29)
            r5 = r26
            z0.q r13 = r5.i(r0)
            r0 = r7 & 6
            if (r0 != 0) goto L20
            boolean r0 = r13.e(r1)
            if (r0 == 0) goto L1d
            r0 = 4
            goto L1e
        L1d:
            r0 = 2
        L1e:
            r0 = r0 | r7
            goto L21
        L20:
            r0 = r7
        L21:
            r5 = r7 & 48
            if (r5 != 0) goto L31
            boolean r5 = r13.d(r2)
            if (r5 == 0) goto L2e
            r5 = 32
            goto L30
        L2e:
            r5 = 16
        L30:
            r0 = r0 | r5
        L31:
            r5 = r7 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L41
            boolean r5 = r13.f(r3)
            if (r5 == 0) goto L3e
            r5 = 256(0x100, float:3.59E-43)
            goto L40
        L3e:
            r5 = 128(0x80, float:1.8E-43)
        L40:
            r0 = r0 | r5
        L41:
            r5 = r7 & 3072(0xc00, float:4.305E-42)
            r9 = r24
            if (r5 != 0) goto L53
            boolean r5 = r13.O(r9)
            if (r5 == 0) goto L50
            r5 = 2048(0x800, float:2.87E-42)
            goto L52
        L50:
            r5 = 1024(0x400, float:1.435E-42)
        L52:
            r0 = r0 | r5
        L53:
            r5 = r7 & 24576(0x6000, float:3.4438E-41)
            r6 = r25
            if (r5 != 0) goto L65
            boolean r5 = r13.C(r6)
            if (r5 == 0) goto L62
            r5 = 16384(0x4000, float:2.2959E-41)
            goto L64
        L62:
            r5 = 8192(0x2000, float:1.148E-41)
        L64:
            r0 = r0 | r5
        L65:
            r5 = r0 & 9363(0x2493, float:1.312E-41)
            r8 = 9362(0x2492, float:1.3119E-41)
            if (r5 != r8) goto L77
            boolean r5 = r13.j()
            if (r5 != 0) goto L72
            goto L77
        L72:
            r13.I()
            goto Lfb
        L77:
            O0.i$a r5 = O0.i.a.f14365a
            float r8 = p057cb.C3172l.f37055h
            O0.i r8 = S.C2062f1.n(r5, r8)
            a0.g r10 = p003a0.h.f28635a
            O0.i r8 = Kf.f.f(r8, r10)
            V0.a0$a r10 = V0.a0.f23213a
            O0.i r14 = K.C1565w.b(r8, r3, r10)
            r16 = 0
            r17 = 0
            r15 = 0
            r19 = 15
            r18 = r6
            O0.i r6 = K.U.c(r14, r15, r16, r17, r18, r19)
            O0.e r8 = O0.c.a.f14343e
            r10 = 0
            m1.a0 r8 = S.C2076l.d(r8, r10)
            long r10 = r13.f86140T
            int r10 = java.lang.Long.hashCode(r10)
            z0.J0 r11 = r13.T()
            O0.i r6 = O0.h.c(r6, r13)
            o1.g$a r12 = p291o1.InterfaceC5563g.f66765I
            r12.getClass()
            o1.E$a r12 = p291o1.InterfaceC5563g.a.f66767b
            r13.G()
            boolean r14 = r13.f86139S
            if (r14 == 0) goto Lbf
            r13.H(r12)
            goto Lc2
        Lbf:
            r13.r()
        Lc2:
            o1.g$a$c r12 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r8, r12, r13)
            o1.g$a$e r8 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r11, r8, r13)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r10)
            o1.g$a$b r10 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r13, r8, r10)
            o1.g$a$a r8 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r13, r8)
            o1.g$a$d r8 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r6, r8, r13)
            r6 = r0 & 14
            Z0.c r8 = p411u1.c.a(r1, r13, r6)
            long r11 = V0.C2558y.f23307e
            O0.i r10 = S.C2062f1.n(r5, r2)
            int r0 = r0 >> 6
            r0 = r0 & 112(0x70, float:1.57E-43)
            r5 = 3080(0xc08, float:4.316E-42)
            r14 = r5 | r0
            r15 = 0
            p446w0.R1.b(r8, r9, r10, r11, r13, r14, r15)
            r0 = 1
            r13.Y(r0)
        Lfb:
            z0.S0 r8 = r13.a0()
            if (r8 == 0) goto L10c
            cb.l0 r0 = new cb.l0
            r5 = r24
            r6 = r25
            r0.<init>(r1, r2, r3, r5, r6, r7)
            r8.f85921d = r0
        L10c:
            return
    }

    public static final void b(java.lang.String r36, java.lang.String r37, p506z0.InterfaceC6988n r38, int r39) {
            r0 = r36
            r1 = r37
            r9 = r39
            r2 = -503163429(0xffffffffe20255db, float:-6.010658E20)
            r3 = r38
            z0.q r6 = r3.i(r2)
            boolean r2 = r6.O(r0)
            r3 = 2
            if (r2 == 0) goto L18
            r2 = 4
            goto L19
        L18:
            r2 = r3
        L19:
            r2 = r2 | r9
            boolean r4 = r6.O(r1)
            if (r4 == 0) goto L23
            r4 = 32
            goto L25
        L23:
            r4 = 16
        L25:
            r2 = r2 | r4
            r4 = r2 & 19
            r5 = 18
            if (r4 != r5) goto L38
            boolean r4 = r6.j()
            if (r4 != 0) goto L33
            goto L38
        L33:
            r6.I()
            goto L1b6
        L38:
            O0.i$a r4 = O0.i.a.f14365a
            float r5 = p057cb.C3172l.f37052e
            O0.i r5 = S.C2062f1.n(r4, r5)
            a0.g r7 = p003a0.h.f28635a
            O0.i r5 = Kf.f.f(r5, r7)
            r8 = 2131100528(0x7f060370, float:1.781344E38)
            long r10 = p411u1.a.a(r6, r8)
            V0.y r8 = new V0.y
            r8.<init>(r10)
            r10 = 2131100529(0x7f060371, float:1.7813442E38)
            long r10 = p411u1.a.a(r6, r10)
            V0.y r12 = new V0.y
            r12.<init>(r10)
            V0.y[] r8 = new V0.C2558y[]{r8, r12}
            java.util.List r8 = p042bi.o.t(r8)
            r10 = 0
            r11 = 14
            V0.S r8 = V0.AbstractC2555v.a.g(r8, r10, r10, r11)
            r10 = 0
            r12 = 6
            O0.i r5 = K.C1565w.a(r5, r8, r10, r12)
            O0.e r8 = O0.c.a.f14343e
            r10 = 0
            m1.a0 r8 = S.C2076l.d(r8, r10)
            long r13 = r6.f86140T
            int r13 = java.lang.Long.hashCode(r13)
            z0.J0 r14 = r6.T()
            O0.i r5 = O0.h.c(r5, r6)
            o1.g$a r15 = p291o1.InterfaceC5563g.f66765I
            r15.getClass()
            o1.E$a r15 = p291o1.InterfaceC5563g.a.f66767b
            r6.G()
            r38 = r11
            boolean r11 = r6.f86139S
            if (r11 == 0) goto L9c
            r6.H(r15)
            goto L9f
        L9c:
            r6.r()
        L9f:
            o1.g$a$c r11 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r8, r11, r6)
            o1.g$a$e r8 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r14, r8, r6)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r13)
            o1.g$a$b r11 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r6, r8, r11)
            o1.g$a$a r8 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r6, r8)
            o1.g$a$d r8 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r5, r8, r6)
            r11 = 1
            if (r1 == 0) goto Lec
            r3 = 637580237(0x2600b3cd, float:4.4652596E-16)
            r6.P(r3)
            m1.k$a$a r3 = p252m1.InterfaceC5453k.a.f64979a
            r5 = 1065353216(0x3f800000, float:1.0)
            O0.i r4 = S.C2062f1.d(r4, r5)
            O0.i r4 = Kf.f.f(r4, r7)
            int r2 = r2 >> 3
            r2 = r2 & 14
            r5 = 1572912(0x180030, float:2.204119E-39)
            r7 = r2 | r5
            r2 = 0
            r5 = 0
            r8 = 4024(0xfb8, float:5.639E-42)
            r35 = r4
            r4 = r3
            r3 = r35
            Y5.r.b(r1, r2, r3, r4, r5, r6, r7, r8)
            r6.Y(r10)
            r3 = r11
            goto L1b3
        Lec:
            r2 = 637867638(0x26051676, float:4.6174085E-16)
            r6.P(r2)
            java.lang.CharSequence r2 = Gj.A.k0(r0)
            java.lang.String r2 = r2.toString()
            java.lang.String r4 = " "
            java.lang.String[] r4 = new java.lang.String[]{r4}
            java.util.List r2 = Gj.A.a0(r2, r4, r12)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r2 = r2.iterator()
        L10f:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L126
            java.lang.Object r5 = r2.next()
            r7 = r5
            java.lang.String r7 = (java.lang.String) r7
            int r7 = r7.length()
            if (r7 <= 0) goto L10f
            r4.add(r5)
            goto L10f
        L126:
            int r2 = r4.size()
            if (r2 < r3) goto L158
            java.lang.Object r2 = r4.get(r10)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            char r2 = Gj.B.n0(r2)
            char r2 = java.lang.Character.toUpperCase(r2)
            java.lang.Object r3 = r4.get(r11)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            char r3 = Gj.B.n0(r3)
            char r3 = java.lang.Character.toUpperCase(r3)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r2)
            r4.append(r3)
            java.lang.String r2 = r4.toString()
            goto L173
        L158:
            int r2 = r4.size()
            if (r2 != r11) goto L171
            java.lang.Object r2 = r4.get(r10)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            char r2 = Gj.B.n0(r2)
            char r2 = java.lang.Character.toUpperCase(r2)
            java.lang.String r2 = java.lang.String.valueOf(r2)
            goto L173
        L171:
            java.lang.String r2 = ""
        L173:
            z0.E1 r3 = Rb.n.f17010e
            java.lang.Object r3 = r6.y(r3)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.f35706i
            z1.X r30 = r3.d(r6)
            long r12 = V0.C2558y.f23307e
            r29 = 0
            r32 = 384(0x180, float:5.38E-43)
            r3 = r11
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
            r10 = r2
            r2 = r31
            r31 = r6
            p446w0.S5.b(r10, r11, r12, r14, r16, r17, r18, r19, r21, r22, r23, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            r6.Y(r2)
        L1b3:
            r6.Y(r3)
        L1b6:
            z0.S0 r2 = r6.a0()
            if (r2 == 0) goto L1c4
            cb.m0 r3 = new cb.m0
            r4 = 0
            r3.<init>(r9, r4, r0, r1)
            r2.f85921d = r3
        L1c4:
            return
    }

    public static final void c(p079db.d r37, p308oi.a<kotlin.Unit> r38, p308oi.a<kotlin.Unit> r39, p506z0.InterfaceC6988n r40, int r41) {
            r0 = r37
            r6 = r38
            r9 = r39
            r1 = 1736195769(0x677c3eb9, float:1.1911934E24)
            r2 = r40
            z0.q r7 = r2.i(r1)
            boolean r1 = r7.O(r0)
            if (r1 == 0) goto L17
            r1 = 4
            goto L18
        L17:
            r1 = 2
        L18:
            r1 = r41 | r1
            boolean r2 = r7.C(r6)
            if (r2 == 0) goto L23
            r2 = 32
            goto L25
        L23:
            r2 = 16
        L25:
            r1 = r1 | r2
            boolean r2 = r7.C(r9)
            if (r2 == 0) goto L2f
            r2 = 256(0x100, float:3.59E-43)
            goto L31
        L2f:
            r2 = 128(0x80, float:1.8E-43)
        L31:
            r1 = r1 | r2
            r2 = r1 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            if (r2 != r3) goto L46
            boolean r2 = r7.j()
            if (r2 != 0) goto L3f
            goto L46
        L3f:
            r7.I()
            r14 = r6
            r6 = r9
            goto L1ef
        L46:
            O0.i$a r2 = O0.i.a.f14365a
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r4 = S.C2062f1.e(r2, r3)
            float r5 = p057cb.C3172l.f37049b
            float r8 = p057cb.C3172l.f37051d
            O0.i r4 = S.O0.g(r4, r5, r8)
            O0.e$b r5 = O0.c.a.f14349k
            S.e$k r8 = S.C2057e.f18731a
            r11 = 48
            S.a1 r5 = S.Y0.a(r8, r5, r7, r11)
            long r11 = r7.f86140T
            int r8 = java.lang.Long.hashCode(r11)
            z0.J0 r11 = r7.T()
            O0.i r4 = O0.h.c(r4, r7)
            o1.g$a r12 = p291o1.InterfaceC5563g.f66765I
            r12.getClass()
            o1.E$a r12 = p291o1.InterfaceC5563g.a.f66767b
            r7.G()
            boolean r13 = r7.f86139S
            if (r13 == 0) goto L80
            r7.H(r12)
            goto L83
        L80:
            r7.r()
        L83:
            o1.g$a$c r13 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r13, r7)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r11, r5, r7)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            o1.g$a$b r11 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r7, r8, r11)
            o1.g$a$a r8 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r7, r8)
            o1.g$a$d r14 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r14, r7)
            java.lang.String r4 = r0.f56707b
            java.lang.String r15 = r0.f56709d
            r3 = 0
            b(r4, r15, r7, r3)
            float r4 = p057cb.C3172l.f37053f
            O0.i r4 = S.C2062f1.s(r2, r4)
            E1.M.c(r4, r7)
            r4 = 1065353216(0x3f800000, float:1.0)
            double r9 = (double) r4
            r15 = 0
            int r9 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r9 <= 0) goto Lbb
            goto Lc0
        Lbb:
            java.lang.String r9 = "invalid weight; must be greater than zero"
            T.a.a(r9)
        Lc0:
            S.x0 r9 = new S.x0
            r10 = 1
            r9.<init>(r4, r10)
            S.e$l r4 = S.C2057e.f18733c
            O0.e$a r15 = O0.c.a.f14350m
            S.z r4 = S.C2099x.a(r4, r15, r7, r3)
            r40 = r11
            long r10 = r7.f86140T
            int r10 = java.lang.Long.hashCode(r10)
            z0.J0 r11 = r7.T()
            O0.i r9 = O0.h.c(r9, r7)
            r7.G()
            boolean r15 = r7.f86139S
            if (r15 == 0) goto Le9
            r7.H(r12)
            goto Lec
        Le9:
            r7.r()
        Lec:
            p506z0.H1.c(r4, r13, r7)
            p506z0.H1.c(r11, r5, r7)
            r4 = r40
            J3.C1366x.f(r10, r7, r4, r7, r8)
            p506z0.H1.c(r9, r14, r7)
            z0.E1 r4 = Rb.n.f17010e
            java.lang.Object r5 = r7.y(r4)
            bc.g r5 = (p036bc.g) r5
            g8.a r5 = r5.f35710n
            z1.X r31 = r5.d(r7)
            z0.E1 r9 = Rb.n.f17009d
            java.lang.Object r5 = r7.y(r9)
            bc.a r5 = (p036bc.a) r5
            long r13 = r5.f35667z
            java.lang.String r11 = r0.f56707b
            r30 = 0
            r33 = 0
            r12 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r26 = 2
            r27 = 0
            r28 = 1
            r29 = 0
            r34 = 24960(0x6180, float:3.4976E-41)
            r35 = 110586(0x1affa, float:1.54964E-40)
            r32 = r7
            p446w0.S5.b(r11, r12, r13, r15, r17, r18, r19, r20, r22, r23, r24, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
            r5 = 1007845048(0x3c127eb8, float:0.008941345)
            r7.P(r5)
            java.lang.String r5 = r0.f56708c
            if (r5 == 0) goto L18d
            int r8 = r5.length()
            if (r8 != 0) goto L14c
            goto L18d
        L14c:
            java.lang.String r8 = "@"
            java.lang.String r11 = r8.concat(r5)
            java.lang.Object r4 = r7.y(r4)
            bc.g r4 = (p036bc.g) r4
            g8.a r4 = r4.f35716t
            z1.X r31 = r4.d(r7)
            java.lang.Object r4 = r7.y(r9)
            bc.a r4 = (p036bc.a) r4
            long r13 = r4.f35614A
            r30 = 0
            r33 = 0
            r12 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r26 = 2
            r27 = 0
            r28 = 1
            r29 = 0
            r34 = 24960(0x6180, float:3.4976E-41)
            r35 = 110586(0x1affa, float:1.54964E-40)
            r32 = r7
            p446w0.S5.b(r11, r12, r13, r15, r17, r18, r19, r20, r22, r23, r24, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
        L18d:
            r7.Y(r3)
            r3 = 1
            r7.Y(r3)
            float r10 = p057cb.C3172l.f37054g
            O0.i r3 = S.C2062f1.s(r2, r10)
            E1.M.c(r3, r7)
            r3 = r2
            float r2 = p057cb.C3172l.f37056i
            java.lang.Object r4 = r7.y(r9)
            bc.a r4 = (p036bc.a) r4
            long r4 = r4.f35652i
            r8 = 2132019856(0x7f140a90, float:1.9678059E38)
            java.lang.String r8 = O1.q.s(r7, r8)
            int r11 = r1 << 9
            r12 = 57344(0xe000, float:8.0356E-41)
            r11 = r11 & r12
            r11 = r11 | 54
            r13 = r1
            r1 = 2131231945(0x7f0804c9, float:1.8079985E38)
            r36 = r11
            r11 = r3
            r3 = r4
            r5 = r8
            r8 = r36
            a(r1, r2, r3, r5, r6, r7, r8)
            r14 = r6
            O0.i r1 = S.C2062f1.s(r11, r10)
            E1.M.c(r1, r7)
            float r2 = p057cb.C3172l.f37057j
            java.lang.Object r1 = r7.y(r9)
            bc.a r1 = (p036bc.a) r1
            long r3 = r1.f35651h
            r1 = 2132019859(0x7f140a93, float:1.9678065E38)
            java.lang.String r5 = O1.q.s(r7, r1)
            int r1 = r13 << 6
            r1 = r1 & r12
            r8 = r1 | 54
            r1 = 2131232311(0x7f080637, float:1.8080728E38)
            r6 = r39
            a(r1, r2, r3, r5, r6, r7, r8)
            r3 = 1
            r7.Y(r3)
        L1ef:
            z0.S0 r1 = r7.a0()
            if (r1 == 0) goto L1fe
            cb.k0 r2 = new cb.k0
            r10 = r41
            r2.<init>(r0, r14, r6, r10)
            r1.f85921d = r2
        L1fe:
            return
    }

    public static final void d(boolean r11, p308oi.a<kotlin.Unit> r12, p308oi.a<kotlin.Unit> r13, p506z0.InterfaceC6988n r14, int r15) {
            r0 = -1133916377(0xffffffffbc69cf27, float:-0.01427058)
            z0.q r6 = r14.i(r0)
            boolean r14 = r6.c(r11)
            r0 = 2
            if (r14 == 0) goto L10
            r14 = 4
            goto L11
        L10:
            r14 = r0
        L11:
            r14 = r14 | r15
            boolean r1 = r6.C(r12)
            if (r1 == 0) goto L1b
            r1 = 32
            goto L1d
        L1b:
            r1 = 16
        L1d:
            r14 = r14 | r1
            r1 = r15 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L2e
            boolean r1 = r6.C(r13)
            if (r1 == 0) goto L2b
            r1 = 256(0x100, float:3.59E-43)
            goto L2d
        L2b:
            r1 = 128(0x80, float:1.8E-43)
        L2d:
            r14 = r14 | r1
        L2e:
            r1 = r14 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r1 != r2) goto L41
            boolean r1 = r6.j()
            if (r1 != 0) goto L3b
            goto L41
        L3b:
            r6.I()
            r2 = r13
            goto L101
        L41:
            O0.i$a r1 = O0.i.a.f14365a
            r9 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.C2062f1.e(r1, r9)
            java.util.WeakHashMap<android.view.View, S.w1> r2 = S.w1.f18866x
            S.w1 r2 = S.w1.a.c(r6)
            S.b r2 = r2.f18872f
            O0.i r1 = S.y1.c(r1, r2)
            float r2 = p057cb.C3172l.f37048a
            O0.i r1 = S.C2062f1.f(r1, r2)
            float r2 = p057cb.C3172l.f37049b
            r3 = 0
            O0.i r0 = S.O0.h(r1, r2, r3, r0)
            O0.e$b r1 = O0.c.a.f14349k
            S.e$k r2 = S.C2057e.f18731a
            r3 = 48
            S.a1 r1 = S.Y0.a(r2, r1, r6, r3)
            long r2 = r6.f86140T
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r6.T()
            O0.i r0 = O0.h.c(r0, r6)
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            r6.G()
            boolean r5 = r6.f86139S
            if (r5 == 0) goto L8c
            r6.H(r4)
            goto L8f
        L8c:
            r6.r()
        L8f:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r4, r6)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r1, r6)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r6, r1, r2)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r6, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r1, r6)
            H0.h r1 = p057cb.C3158e.f36970a
            r0 = r14 & 112(0x70, float:1.57E-43)
            r7 = r0 | 6
            r3 = 0
            r4 = 0
            r8 = 12
            r2 = r12
            Sb.C2208i.a(r1, r2, r3, r4, r6, r7, r8)
            r0 = 1477080664(0x580a7658, float:6.0896355E14)
            r6.P(r0)
            r0 = 1
            r10 = 0
            if (r11 == 0) goto Lfa
            double r1 = (double) r9
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto Lcd
            goto Ld2
        Lcd:
            java.lang.String r1 = "invalid weight; must be greater than zero"
            T.a.a(r1)
        Ld2:
            S.x0 r1 = new S.x0
            r1.<init>(r9, r0)
            S.C2076l.a(r1, r6, r10)
            r1 = 2132019857(0x7f140a91, float:1.967806E38)
            java.lang.String r1 = O1.q.s(r6, r1)
            z0.E1 r2 = Rb.n.f17009d
            java.lang.Object r2 = r6.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r2 = r2.f35623J
            int r14 = r14 >> 3
            r9 = r14 & 112(0x70, float:1.57E-43)
            r4 = 0
            r7 = 0
            r8 = r6
            r5 = r2
            r3 = 0
            r2 = r13
            Sb.C2229l.a(r1, r2, r3, r4, r5, r7, r8, r9)
            r6 = r8
            goto Lfb
        Lfa:
            r2 = r13
        Lfb:
            r6.Y(r10)
            r6.Y(r0)
        L101:
            z0.S0 r13 = r6.a0()
            if (r13 == 0) goto L10e
            cb.j0 r14 = new cb.j0
            r14.<init>(r11, r12, r2, r15)
            r13.f85921d = r14
        L10e:
            return
    }

    public static final void e(com.apple.android.music.social.viewmodel.b r21, p308oi.a<kotlin.Unit> r22, p308oi.l<? super java.lang.String, kotlin.Unit> r23, p308oi.l<? super java.lang.String, kotlin.Unit> r24, p308oi.a<kotlin.Unit> r25, p506z0.InterfaceC6988n r26, int r27) {
            r1 = r21
            r2 = r22
            r3 = r23
            r4 = r24
            r5 = r25
            java.lang.String r6 = "uiState"
            kotlin.jvm.internal.l.g(r1, r6)
            java.lang.String r6 = "onBack"
            kotlin.jvm.internal.l.g(r2, r6)
            java.lang.String r6 = "onApprove"
            kotlin.jvm.internal.l.g(r3, r6)
            java.lang.String r6 = "onDecline"
            kotlin.jvm.internal.l.g(r4, r6)
            java.lang.String r6 = "onApproveAll"
            kotlin.jvm.internal.l.g(r5, r6)
            r6 = 978117519(0x3a4ce38f, float:7.8158913E-4)
            r7 = r26
            z0.q r15 = r7.i(r6)
            boolean r6 = r15.O(r1)
            if (r6 == 0) goto L34
            r6 = 4
            goto L35
        L34:
            r6 = 2
        L35:
            r6 = r27 | r6
            boolean r8 = r15.C(r2)
            if (r8 == 0) goto L40
            r8 = 32
            goto L42
        L40:
            r8 = 16
        L42:
            r6 = r6 | r8
            boolean r8 = r15.C(r3)
            if (r8 == 0) goto L4c
            r8 = 256(0x100, float:3.59E-43)
            goto L4e
        L4c:
            r8 = 128(0x80, float:1.8E-43)
        L4e:
            r6 = r6 | r8
            boolean r8 = r15.C(r4)
            if (r8 == 0) goto L58
            r8 = 2048(0x800, float:2.87E-42)
            goto L5a
        L58:
            r8 = 1024(0x400, float:1.435E-42)
        L5a:
            r6 = r6 | r8
            boolean r8 = r15.C(r5)
            if (r8 == 0) goto L64
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L66
        L64:
            r8 = 8192(0x2000, float:1.148E-41)
        L66:
            r6 = r6 | r8
            r8 = r6 & 9363(0x2493, float:1.312E-41)
            r11 = 9362(0x2492, float:1.3119E-41)
            if (r8 != r11) goto L79
            boolean r8 = r15.j()
            if (r8 != 0) goto L74
            goto L79
        L74:
            r15.I()
            goto L1e8
        L79:
            O0.i$a r8 = O0.i.a.f14365a
            r11 = 1065353216(0x3f800000, float:1.0)
            O0.i r12 = S.C2062f1.d(r8, r11)
            r13 = 2131099697(0x7f060031, float:1.7811755E38)
            long r13 = p411u1.a.a(r15, r13)
            r16 = 6
            V0.a0$a r0 = V0.a0.f23213a
            O0.i r0 = K.C1565w.b(r12, r13, r0)
            S.e$l r12 = S.C2057e.f18733c
            O0.e$a r13 = O0.c.a.f14350m
            r14 = 0
            S.z r12 = S.C2099x.a(r12, r13, r15, r14)
            long r9 = r15.f86140T
            int r9 = java.lang.Long.hashCode(r9)
            z0.J0 r10 = r15.T()
            O0.i r0 = O0.h.c(r0, r15)
            o1.g$a r17 = p291o1.InterfaceC5563g.f66765I
            r17.getClass()
            o1.E$a r13 = p291o1.InterfaceC5563g.a.f66767b
            r15.G()
            boolean r7 = r15.f86139S
            if (r7 == 0) goto Lb9
            r15.H(r13)
            goto Lbc
        Lb9:
            r15.r()
        Lbc:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r12, r7, r15)
            o1.g$a$e r12 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r10, r12, r15)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            o1.g$a$b r10 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r15, r9, r10)
            o1.g$a$a r9 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r15, r9)
            o1.g$a$d r14 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r14, r15)
            boolean r0 = r1 instanceof com.apple.android.music.social.viewmodel.b.d
            r20 = r6 & 112(0x70, float:1.57E-43)
            int r11 = r6 >> 6
            r11 = r11 & 896(0x380, float:1.256E-42)
            r11 = r20 | r11
            d(r0, r2, r5, r15, r11)
            boolean r11 = r1 instanceof com.apple.android.music.social.viewmodel.b.c
            r20 = r11
            if (r20 == 0) goto L14f
            r0 = -1519414230(0xffffffffa56f942a, float:-2.0780145E-16)
            r15.P(r0)
            r0 = 1065353216(0x3f800000, float:1.0)
            O0.i r0 = S.C2062f1.d(r8, r0)
            O0.e r6 = O0.c.a.f14343e
            r8 = 0
            m1.a0 r6 = S.C2076l.d(r6, r8)
            r19 = r9
            long r8 = r15.f86140T
            int r8 = java.lang.Long.hashCode(r8)
            z0.J0 r9 = r15.T()
            O0.i r0 = O0.h.c(r0, r15)
            r15.G()
            boolean r11 = r15.f86139S
            if (r11 == 0) goto L11a
            r15.H(r13)
            goto L11d
        L11a:
            r15.r()
        L11d:
            p506z0.H1.c(r6, r7, r15)
            p506z0.H1.c(r9, r12, r15)
            r6 = r19
            J3.C1366x.f(r8, r15, r10, r15, r6)
            p506z0.H1.c(r0, r14, r15)
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r0 = r15.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r8 = r0.f35623J
            r13 = 0
            r14 = 0
            r7 = 0
            r10 = 0
            r11 = 0
            r19 = 0
            r16 = 0
            r17 = 61
            r0 = r19
            r6 = 1
            p446w0.C6522w3.a(r7, r8, r10, r11, r13, r14, r15, r16, r17)
            r15.Y(r6)
            r15.Y(r0)
            goto L1e5
        L14f:
            r7 = 0
            r9 = 1
            if (r0 == 0) goto L1be
            r0 = -1519136098(0xffffffffa573d29e, float:-2.114825E-16)
            r15.P(r0)
            r0 = 1065353216(0x3f800000, float:1.0)
            O0.i r0 = S.C2062f1.d(r8, r0)
            float r8 = p057cb.C3172l.f37048a
            r8 = 0
            S.T0 r8 = S.O0.a(r8, r9)
            r10 = -1850113336(0xffffffff91b982c8, float:-2.9268454E-28)
            r15.P(r10)
            r10 = r6 & 14
            r11 = 4
            if (r10 != r11) goto L173
            r14 = r9
            goto L174
        L173:
            r14 = r7
        L174:
            r10 = r6 & 896(0x380, float:1.256E-42)
            r11 = 256(0x100, float:3.59E-43)
            if (r10 != r11) goto L17c
            r10 = r9
            goto L17d
        L17c:
            r10 = r7
        L17d:
            r10 = r10 | r14
            r6 = r6 & 7168(0x1c00, float:1.0045E-41)
            r13 = 2048(0x800, float:2.87E-42)
            if (r6 != r13) goto L186
            r14 = r9
            goto L187
        L186:
            r14 = r7
        L187:
            r6 = r10 | r14
            java.lang.Object r10 = r15.A()
            if (r6 != 0) goto L193
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r10 != r6) goto L19b
        L193:
            cb.h0 r10 = new cb.h0
            r10.<init>(r1, r3, r4)
            r15.t(r10)
        L19b:
            oi.l r10 = (p308oi.l) r10
            r15.Y(r7)
            r13 = 0
            r14 = 0
            r20 = r9
            r9 = r8
            r8 = 0
            r16 = r15
            r15 = r10
            r10 = 0
            r11 = 0
            r12 = 0
            r17 = 390(0x186, float:5.47E-43)
            r18 = 506(0x1fa, float:7.09E-43)
            r6 = r7
            r7 = r0
            r0 = r6
            r6 = r20
            U.C2403c.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r15 = r16
            r15.Y(r0)
            goto L1e5
        L1be:
            r0 = r7
            r6 = r9
            boolean r7 = r1 instanceof com.apple.android.music.social.viewmodel.b.a
            if (r7 != 0) goto L1d1
            boolean r7 = r1 instanceof com.apple.android.music.social.viewmodel.b.C0609b
            if (r7 == 0) goto L1c9
            goto L1d1
        L1c9:
            r1 = -1850129798(0xffffffff91b9427a, float:-2.9228823E-28)
            ai.n r0 = J3.A.a(r1, r15, r0)
            throw r0
        L1d1:
            r7 = -1518479549(0xffffffffa57dd743, float:-2.2017185E-16)
            r15.P(r7)
            r7 = 1065353216(0x3f800000, float:1.0)
            O0.i r7 = S.C2062f1.d(r8, r7)
            r8 = r16
            S.C2076l.a(r7, r15, r8)
            r15.Y(r0)
        L1e5:
            r15.Y(r6)
        L1e8:
            z0.S0 r7 = r15.a0()
            if (r7 == 0) goto L1f7
            cb.i0 r0 = new cb.i0
            r6 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L1f7:
            return
    }
}
