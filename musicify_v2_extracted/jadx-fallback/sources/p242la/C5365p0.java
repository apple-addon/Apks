package p242la;

/* JADX INFO: renamed from: la.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5365p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f64118a = 0.0f;

    /* JADX INFO: renamed from: la.p0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<S.InterfaceC2095v, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p242la.C5382v0 f64119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f64120b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f64121c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ float f64122d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ long f64123e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ boolean f64124f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p308oi.r<p268mh.C5525w, p242la.C5325c, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> f64125g;

        public a(p242la.C5382v0 r1, boolean r2, boolean r3, float r4, long r5, boolean r7, p308oi.r<? super p268mh.C5525w, ? super p242la.C5325c, ? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r8) {
                r0 = this;
                r0.<init>()
                r0.f64119a = r1
                r0.f64120b = r2
                r0.f64121c = r3
                r0.f64122d = r4
                r0.f64123e = r5
                r0.f64124f = r7
                r0.f64125g = r8
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.InterfaceC2095v r42, p506z0.InterfaceC6988n r43, java.lang.Integer r44) {
                r41 = this;
                r0 = r41
                r2 = 6
                r3 = r42
                S.v r3 = (S.InterfaceC2095v) r3
                r9 = r43
                z0.n r9 = (p506z0.InterfaceC6988n) r9
                r4 = r44
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                java.lang.String r5 = "$this$BoxWithConstraints"
                kotlin.jvm.internal.l.g(r3, r5)
                r5 = r4 & 6
                if (r5 != 0) goto L26
                boolean r5 = r9.O(r3)
                if (r5 == 0) goto L24
                r5 = 4
                goto L25
            L24:
                r5 = 2
            L25:
                r4 = r4 | r5
            L26:
                r4 = r4 & 19
                r5 = 18
                if (r4 != r5) goto L38
                boolean r4 = r9.j()
                if (r4 != 0) goto L33
                goto L38
            L33:
                r9.I()
                goto L408
            L38:
                float r13 = r3.d()
                r3 = 0
                float r4 = (float) r3
                int r5 = O1.f.a(r13, r4)
                if (r5 > 0) goto L46
                goto L408
            L46:
                boolean r11 = Rb.I.e(r9)
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r11)
                la.v0 r7 = r0.f64119a
                java.lang.String r8 = r7.f64193b
                r10 = -136792093(0xfffffffff7d8b7e3, float:-8.791139E33)
                r9.P(r10)
                boolean r10 = r9.c(r11)
                boolean r12 = r0.f64120b
                boolean r12 = r9.c(r12)
                r10 = r10 | r12
                boolean r12 = r0.f64121c
                boolean r12 = r9.c(r12)
                r10 = r10 | r12
                boolean r12 = r9.d(r13)
                r10 = r10 | r12
                java.lang.Object r12 = r9.A()
                z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
                if (r10 != 0) goto L7e
                if (r12 != r14) goto L7a
                goto L7e
            L7a:
                r15 = r11
                r2 = r14
                r14 = r13
                goto L93
            L7e:
                la.o0 r10 = new la.o0
                r12 = r14
                r14 = r13
                boolean r13 = r0.f64121c
                r15 = 0
                r16 = r12
                boolean r12 = r0.f64120b
                r2 = r16
                r10.<init>(r11, r12, r13, r14, r15)
                r15 = r11
                r9.t(r10)
                r12 = r10
            L93:
                oi.p r12 = (p308oi.p) r12
                r9.J()
                java.lang.String r10 = r7.f64195d
                p506z0.V.e(r5, r8, r10, r12, r9)
                r5 = -136771626(0xfffffffff7d907d6, float:-8.8038074E33)
                r9.P(r5)
                boolean r5 = r9.d(r14)
                java.lang.Object r8 = r9.A()
                r11 = 1065353216(0x3f800000, float:1.0)
                if (r5 != 0) goto Lb1
                if (r8 != r2) goto Lbb
            Lb1:
                float r13 = r14 * r11
                O1.f r8 = new O1.f
                r8.<init>(r13)
                r9.t(r8)
            Lbb:
                O1.f r8 = (O1.f) r8
                float r12 = r8.f14397a
                r9.J()
                r5 = -136754653(0xfffffffff7d94a23, float:-8.814313E33)
                r9.P(r5)
                r5 = 1073741824(0x40000000, float:2.0)
                float r8 = r0.f64122d
                if (r15 == 0) goto Ld4
                float r13 = r12 * r5
                float r8 = p242la.C5365p0.h(r8, r13, r9)
            Ld4:
                r16 = r8
                r9.J()
                float r13 = r14 * r11
                float r13 = r13 * r16
                float r5 = r5 * r13
                float r8 = r13 + r5
                r42 = r15
                mh.w r15 = Gj.f.m(r9)
                r43 = r14
                O0.i$a r14 = O0.i.a.f14365a
                O0.i r1 = S.C2062f1.e(r14, r11)
                O0.i r1 = S.C2062f1.i(r1, r8)
                r44 = r12
                O0.e r12 = O0.c.a.f14339a
                m1.a0 r11 = S.C2076l.d(r12, r3)
                long r18 = r9.m()
                int r18 = java.lang.Long.hashCode(r18)
                z0.J0 r3 = r9.q()
                O0.i r1 = O0.h.c(r1, r9)
                o1.g$a r20 = p291o1.InterfaceC5563g.f66765I
                r20.getClass()
                r20 = r12
                o1.E$a r12 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r21 = r9.k()
                r22 = 0
                if (r21 == 0) goto L413
                r9.G()
                boolean r21 = r9.g()
                if (r21 == 0) goto L12a
                r9.H(r12)
            L127:
                r21 = r12
                goto L12e
            L12a:
                r9.r()
                goto L127
            L12e:
                o1.g$a$c r12 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r11, r12, r9)
                o1.g$a$e r11 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r3, r11, r9)
                java.lang.Integer r3 = java.lang.Integer.valueOf(r18)
                r18 = r12
                o1.g$a$b r12 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r9, r3, r12)
                o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r9, r3)
                r23 = r12
                o1.g$a$d r12 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r1, r12, r9)
                if (r10 == 0) goto L159
                boolean r1 = Gj.A.Q(r10)
                if (r1 != 0) goto L159
                r1 = r10
                goto L15b
            L159:
                r1 = r22
            L15b:
                r10 = -624319972(0xffffffffdac9a21c, float:-2.8377356E16)
                r9.P(r10)
                boolean r10 = r9.O(r1)
                java.lang.Object r6 = r9.A()
                if (r10 != 0) goto L16d
                if (r6 != r2) goto L176
            L16d:
                java.lang.Boolean r6 = java.lang.Boolean.FALSE
                z0.C0 r6 = C4.f.h(r6)
                r9.t(r6)
            L176:
                r10 = r6
                z0.t0 r10 = (p506z0.InterfaceC7000t0) r10
                r9.J()
                Y0.e r6 = V0.N.a(r9)
                java.lang.Object r25 = r10.getValue()
                java.lang.Boolean r25 = (java.lang.Boolean) r25
                boolean r25 = r25.booleanValue()
                r26 = r12
                if (r25 == 0) goto L192
                r25 = r4
                r4 = 0
                goto L196
            L192:
                r25 = r4
                r4 = 1065353216(0x3f800000, float:1.0)
            L196:
                I.w r12 = I.D.f6594a
                r27 = r1
                r1 = 400(0x190, float:5.6E-43)
                r28 = r4
                r24 = r5
                r4 = 2
                r5 = 0
                I.R0 r1 = I.C1251m.f(r1, r5, r12, r4)
                r12 = r8
                r8 = 3072(0xc00, float:4.305E-42)
                r4 = r7
                r7 = r9
                r9 = 20
                r5 = r6
                java.lang.String r6 = "ArtistHeaderPosterAlpha"
                r31 = r5
                r30 = r12
                r29 = r24
                r5 = r1
                r12 = r4
                r1 = r25
                r4 = r28
                z0.D1 r4 = I.C1239g.b(r4, r5, r6, r7, r8, r9)
                j7.a r5 = p199j7.a.SPECIFIC_RECTANGLE
                java.lang.String r8 = r5.a()
                r9 = r7
                r7 = 1065353216(0x3f800000, float:1.0)
                r5 = r4
                java.lang.String r4 = r12.f64193b
                r6 = r44
                r24 = r10
                r10 = r5
                r5 = r43
                Sb.R2 r4 = Sb.V2.b(r4, r5, r6, r7, r8, r9)
                r25 = r5
                r7 = r9
                java.lang.String r5 = "ArtistHeaderStillReveal"
                z0.D1 r5 = Sb.V2.c(r4, r5, r7)
                r8 = -624233896(0xffffffffdacaf258, float:-2.8562203E16)
                r7.P(r8)
                boolean r8 = r7.O(r10)
                boolean r9 = r7.O(r5)
                r8 = r8 | r9
                java.lang.Object r9 = r7.A()
                if (r8 != 0) goto L1f7
                if (r9 != r2) goto L200
            L1f7:
                androidx.work.impl.utils.b r9 = new androidx.work.impl.utils.b
                r8 = 4
                r9.<init>(r10, r8, r5)
                r7.t(r9)
            L200:
                r17 = r9
                oi.a r17 = (p308oi.a) r17
                r7.J()
                z0.T r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
                java.lang.Object r5 = r7.y(r5)
                android.content.res.Configuration r5 = (android.content.res.Configuration) r5
                int r5 = r5.screenHeightDp
                float r5 = (float) r5
                r9 = r42 ^ 1
                r8 = r12
                r12 = 0
                r10 = r11
                r11 = r7
                r7 = r13
                r13 = 4
                r32 = r4
                r4 = r5
                r28 = r10
                r10 = r6
                long r5 = r0.f64123e
                r33 = r8
                boolean r8 = r0.f64124f
                r36 = r18
                r34 = r20
                r35 = r21
                r38 = r23
                r40 = r24
                r39 = r26
                r37 = r28
                r0 = 1065353216(0x3f800000, float:1.0)
                la.D1 r4 = p242la.C5365p0.j(r4, r5, r7, r8, r9, r10, r11, r12, r13)
                r5 = r7
                r6 = r10
                r7 = r11
                O0.i r8 = S.C2062f1.e(r14, r0)
                la.j2 r9 = p242la.T0.f63742a
                java.lang.String r9 = "$this$totalHeight"
                kotlin.jvm.internal.l.g(r8, r9)
                r9 = r30
                O0.i r8 = S.C2062f1.f(r8, r9)
                r10 = -624185912(0xffffffffdacbadc8, float:-2.8665247E16)
                r7.P(r10)
                boolean r10 = r7.O(r4)
                java.lang.Object r11 = r7.A()
                if (r10 != 0) goto L260
                if (r11 != r2) goto L26a
            L260:
                K.b0 r11 = new K.b0
                r10 = 9
                r11.<init>(r4, r10)
                r7.t(r11)
            L26a:
                oi.l r11 = (p308oi.l) r11
                r7.J()
                O0.i r8 = S0.l.c(r8, r11)
                r11 = r34
                r10 = 0
                m1.a0 r11 = S.C2076l.d(r11, r10)
                long r12 = r7.m()
                int r10 = java.lang.Long.hashCode(r12)
                z0.J0 r12 = r7.q()
                O0.i r8 = O0.h.c(r8, r7)
                z0.c r13 = r7.k()
                if (r13 == 0) goto L40f
                r7.G()
                boolean r13 = r7.g()
                if (r13 == 0) goto L2a1
                r13 = r35
                r7.H(r13)
            L29e:
                r0 = r36
                goto L2a7
            L2a1:
                r13 = r35
                r7.r()
                goto L29e
            L2a7:
                p506z0.H1.c(r11, r0, r7)
                r11 = r37
                p506z0.H1.c(r12, r11, r7)
                r12 = r38
                F9.k.e(r10, r7, r12, r7, r3)
                r10 = r39
                p506z0.H1.c(r8, r10, r7)
                r43 = r4
                r8 = 1065353216(0x3f800000, float:1.0)
                O0.i r4 = S.C2062f1.e(r14, r8)
                S.e$l r8 = S.C2057e.f18733c
                r44 = r6
                O0.e$a r6 = O0.c.a.f14350m
                r30 = r9
                r9 = 0
                S.z r6 = S.C2099x.a(r8, r6, r7, r9)
                long r8 = r7.m()
                int r8 = java.lang.Long.hashCode(r8)
                z0.J0 r9 = r7.q()
                O0.i r4 = O0.h.c(r4, r7)
                z0.c r18 = r7.k()
                if (r18 == 0) goto L40b
                r7.G()
                boolean r18 = r7.g()
                if (r18 == 0) goto L2f1
                r7.H(r13)
                goto L2f4
            L2f1:
                r7.r()
            L2f4:
                p506z0.H1.c(r6, r0, r7)
                p506z0.H1.c(r9, r11, r7)
                F9.k.e(r8, r7, r12, r7, r3)
                p506z0.H1.c(r4, r10, r7)
                r0 = 1661638214(0x630a9646, float:2.556479E21)
                r7.P(r0)
                r6 = r40
                boolean r0 = r7.O(r6)
                java.lang.Object r3 = r7.A()
                if (r0 != 0) goto L314
                if (r3 != r2) goto L31d
            L314:
                com.apple.android.music.collection.mediaapi.fragment.g r3 = new com.apple.android.music.collection.mediaapi.fragment.g
                r0 = 6
                r3.<init>(r6, r0)
                r7.t(r3)
            L31d:
                r8 = r3
                oi.l r8 = (p308oi.l) r8
                r7.J()
                r0 = 1065353216(0x3f800000, float:1.0)
                int r3 = (r16 > r0 ? 1 : (r16 == r0 ? 0 : -1))
                if (r3 <= 0) goto L32d
                m1.k$a$a r3 = p252m1.InterfaceC5453k.a.f64979a
            L32b:
                r11 = r3
                goto L330
            L32d:
                m1.k$a$d r3 = p252m1.InterfaceC5453k.a.f64982d
                goto L32b
            L330:
                O0.i r3 = S.C2062f1.e(r14, r0)
                O0.i r0 = S.C2062f1.f(r3, r5)
                r3 = 1661700673(0x630b8a41, float:2.5740597E21)
                r7.P(r3)
                if (r42 == 0) goto L36e
                r3 = 1661704241(0x630b9831, float:2.575064E21)
                r7.P(r3)
                r3 = r31
                boolean r4 = r7.C(r3)
                java.lang.Object r6 = r7.A()
                if (r4 != 0) goto L354
                if (r6 != r2) goto L35e
            L354:
                I.t0 r6 = new I.t0
                r2 = 8
                r6.<init>(r3, r2)
                r7.t(r6)
            L35e:
                oi.l r6 = (p308oi.l) r6
                r7.J()
                O0.i r2 = S0.l.b(r14, r6)
                r4 = 0
                r6 = 6
                O0.i r2 = Gj.f.k(r2, r15, r4, r6)
                goto L372
            L36e:
                r3 = r31
                r4 = 0
                r2 = r14
            L372:
                r7.J()
                O0.i r12 = r0.d1(r2)
                r0 = r14
                r14 = 0
                r9 = r44
                r2 = r0
                r13 = r7
                r10 = r16
                r7 = r17
                r6 = r32
                r4 = r33
                r0 = r43
                r43 = r5
                r5 = r27
                p242la.C5365p0.c(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
                r11 = r9
                r7 = r13
                r4 = 1661744755(0x630c3673, float:2.5864677E21)
                r7.P(r4)
                if (r42 == 0) goto L3db
                O1.f r4 = new O1.f
                r6 = r29
                r4.<init>(r6)
                float r5 = r0.f63514b
                float r8 = p242la.C5322b.f63859b
                float r5 = r5 + r8
                float r5 = r5 - r43
                O1.f r8 = new O1.f
                r8.<init>(r5)
                java.lang.Comparable r4 = com.apple.android.music.library3.librarypin.o.k(r4, r8)
                O1.f r5 = new O1.f
                r5.<init>(r1)
                int r1 = r4.compareTo(r5)
                if (r1 >= 0) goto L3bd
                r4 = r5
            L3bd:
                O1.f r4 = (O1.f) r4
                r8 = 1065353216(0x3f800000, float:1.0)
                O0.i r1 = S.C2062f1.e(r2, r8)
                r2 = 0
                r5 = 6
                O0.i r8 = Gj.f.k(r1, r15, r2, r5)
                Y0.i r1 = Y0.e.f26541y
                float r1 = r4.f14397a
                r10 = 8
                r5 = r43
                r4 = r3
                r9 = r7
                r7 = r1
                p242la.C5365p0.d(r4, r5, r6, r7, r8, r9, r10)
                r7 = r9
                goto L3dd
            L3db:
                r5 = r43
            L3dd:
                r7.J()
                r7.u()
                la.c r10 = new la.c
                float r11 = p242la.C5365p0.i(r11, r5)
                float r14 = r0.f63514b
                r0 = r15
                r15 = 2139095040(0x7f800000, float:Infinity)
                r13 = r25
                r12 = r30
                r10.<init>(r11, r12, r13, r14, r15)
                r19 = 0
                java.lang.Integer r1 = java.lang.Integer.valueOf(r19)
                r2 = r41
                oi.r<mh.w, la.c, z0.n, java.lang.Integer, kotlin.Unit> r2 = r2.f64125g
                r2.invoke(r0, r10, r7, r1)
                r7.u()
                r7.u()
            L408:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            L40b:
                Nj.K.g()
                throw r22
            L40f:
                Nj.K.g()
                throw r22
            L413:
                Nj.K.g()
                throw r22
        }
    }

    static {
            r0 = 4
            float r0 = (float) r0
            p242la.C5365p0.f64118a = r0
            return
    }

    public static final void a(p242la.C5382v0 r13, long r14, O0.i r16, boolean r17, float r18, p308oi.r<? super p268mh.C5525w, ? super p242la.C5325c, ? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r19, p506z0.InterfaceC6988n r20, int r21, int r22) {
            r4 = r16
            r8 = r21
            java.lang.String r0 = "headerInfo"
            kotlin.jvm.internal.l.g(r13, r0)
            r0 = -860708072(0xffffffffccb2a318, float:-9.365728E7)
            r2 = r20
            z0.q r9 = r2.i(r0)
            r0 = r8 & 6
            if (r0 != 0) goto L21
            boolean r0 = r9.O(r13)
            if (r0 == 0) goto L1e
            r0 = 4
            goto L1f
        L1e:
            r0 = 2
        L1f:
            r0 = r0 | r8
            goto L22
        L21:
            r0 = r8
        L22:
            r2 = r8 & 48
            if (r2 != 0) goto L32
            boolean r5 = r9.f(r14)
            if (r5 == 0) goto L2f
            r5 = 32
            goto L31
        L2f:
            r5 = 16
        L31:
            r0 = r0 | r5
        L32:
            r5 = r8 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L42
            boolean r5 = r9.O(r4)
            if (r5 == 0) goto L3f
            r5 = 256(0x100, float:3.59E-43)
            goto L41
        L3f:
            r5 = 128(0x80, float:1.8E-43)
        L41:
            r0 = r0 | r5
        L42:
            r5 = r22 & 8
            if (r5 == 0) goto L4b
            r0 = r0 | 3072(0xc00, float:4.305E-42)
        L48:
            r6 = r17
            goto L5d
        L4b:
            r6 = r8 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L48
            r6 = r17
            boolean r7 = r9.c(r6)
            if (r7 == 0) goto L5a
            r7 = 2048(0x800, float:2.87E-42)
            goto L5c
        L5a:
            r7 = 1024(0x400, float:1.435E-42)
        L5c:
            r0 = r0 | r7
        L5d:
            r7 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L70
            r7 = r18
            boolean r10 = r9.d(r7)
            if (r10 == 0) goto L6c
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L6e
        L6c:
            r10 = 8192(0x2000, float:1.148E-41)
        L6e:
            r0 = r0 | r10
            goto L72
        L70:
            r7 = r18
        L72:
            r10 = r22 & 32
            r11 = 196608(0x30000, float:2.75506E-40)
            if (r10 == 0) goto L7c
            r0 = r0 | r11
        L79:
            r11 = r19
            goto L8d
        L7c:
            r11 = r11 & r8
            if (r11 != 0) goto L79
            r11 = r19
            boolean r12 = r9.C(r11)
            if (r12 == 0) goto L8a
            r12 = 131072(0x20000, float:1.83671E-40)
            goto L8c
        L8a:
            r12 = 65536(0x10000, float:9.1835E-41)
        L8c:
            r0 = r0 | r12
        L8d:
            r12 = 74899(0x12493, float:1.04956E-40)
            r0 = r0 & r12
            r12 = 74898(0x12492, float:1.04954E-40)
            if (r0 != r12) goto La6
            boolean r0 = r9.j()
            if (r0 != 0) goto L9d
            goto La6
        L9d:
            r9.I()
            r5 = r6
            r7 = r11
            r11 = r4
            r4 = r9
            goto L113
        La6:
            r0 = 0
            if (r5 == 0) goto Lab
            r5 = r0
            goto Lac
        Lab:
            r5 = r6
        Lac:
            if (r10 == 0) goto Lb1
            H0.h r6 = p242la.H1.f63561a
            goto Lb2
        Lb1:
            r6 = r11
        Lb2:
            r10 = 1
            java.lang.String r11 = r13.f64193b
            if (r11 == 0) goto Lc0
            boolean r11 = Gj.A.Q(r11)
            if (r11 == 0) goto Lbe
            goto Lc0
        Lbe:
            r11 = r0
            goto Lc1
        Lc0:
            r11 = r10
        Lc1:
            r2 = r11 ^ 1
            java.lang.String r3 = r13.f64195d
            if (r3 == 0) goto Lcd
            boolean r3 = Gj.A.Q(r3)
            if (r3 == 0) goto Lce
        Lcd:
            r0 = r10
        Lce:
            r3 = r0 ^ 1
            if (r11 == 0) goto Le9
            if (r0 == 0) goto Le9
            z0.S0 r10 = r9.a0()
            if (r10 == 0) goto L129
            la.h0 r0 = new la.h0
            r1 = r7
            r7 = r6
            r6 = r1
            r1 = r13
            r2 = r14
            r9 = r22
            r0.<init>(r1, r2, r4, r5, r6, r7, r8, r9)
            r10.f85921d = r0
            return
        Le9:
            r11 = r4
            r7 = r5
            r8 = r6
            r0 = 1065353216(0x3f800000, float:1.0)
            O0.i r0 = S.C2062f1.e(r11, r0)
            O0.e$b r1 = O0.c.a.f14348j
            O0.i r12 = S.C2062f1.u(r0, r1, r10)
            la.p0$a r0 = new la.p0$a
            r1 = r13
            r5 = r14
            r4 = r18
            r0.<init>(r1, r2, r3, r4, r5, r7, r8)
            r1 = 490770158(0x1d408eee, float:2.5484881E-21)
            H0.h r3 = H0.i.c(r1, r10, r0, r9)
            r6 = 6
            r2 = 0
            r5 = 3072(0xc00, float:4.305E-42)
            r4 = r9
            r1 = r12
            S.C2093u.a(r1, r2, r3, r4, r5, r6)
            r5 = r7
            r7 = r8
        L113:
            z0.S0 r10 = r4.a0()
            if (r10 == 0) goto L129
            la.i0 r0 = new la.i0
            r1 = r13
            r2 = r14
            r6 = r18
            r8 = r21
            r9 = r22
            r4 = r11
            r0.<init>(r1, r2, r4, r5, r6, r7, r8, r9)
            r10.f85921d = r0
        L129:
            return
    }

    public static final void b(p268mh.C5525w r17, p242la.C5325c r18, p506z0.InterfaceC6988n r19, int r20) {
            r0 = r17
            r1 = r18
            r2 = r20
            java.lang.String r3 = "hazeState"
            kotlin.jvm.internal.l.g(r0, r3)
            java.lang.String r3 = "geometry"
            kotlin.jvm.internal.l.g(r1, r3)
            r3 = 2048026254(0x7a12668e, float:1.9003885E35)
            r4 = r19
            z0.q r3 = r4.i(r3)
            r4 = r2 & 6
            if (r4 != 0) goto L28
            boolean r4 = r3.O(r0)
            if (r4 == 0) goto L25
            r4 = 4
            goto L26
        L25:
            r4 = 2
        L26:
            r4 = r4 | r2
            goto L29
        L28:
            r4 = r2
        L29:
            r6 = r2 & 48
            if (r6 != 0) goto L39
            boolean r6 = r3.O(r1)
            if (r6 == 0) goto L36
            r6 = 32
            goto L38
        L36:
            r6 = 16
        L38:
            r4 = r4 | r6
        L39:
            r4 = r4 & 19
            r6 = 18
            if (r4 != r6) goto L4b
            boolean r4 = r3.j()
            if (r4 != 0) goto L46
            goto L4b
        L46:
            r3.I()
            goto L200
        L4b:
            boolean r4 = Rb.I.e(r3)
            if (r4 != 0) goto L5f
            z0.S0 r3 = r3.a0()
            if (r3 == 0) goto L20e
            la.g0 r4 = new la.g0
            r4.<init>(r0, r1, r2)
            r3.f85921d = r4
            return
        L5f:
            z0.E1 r4 = p312p1.C5675o0.f67966h
            java.lang.Object r4 = r3.y(r4)
            O1.c r4 = (O1.c) r4
            z0.T r6 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
            java.lang.Object r6 = r3.y(r6)
            android.content.res.Configuration r6 = (android.content.res.Configuration) r6
            int r6 = r6.screenHeightDp
            float r6 = (float) r6
            float r7 = r1.f63875a
            r8 = 1073741824(0x40000000, float:2.0)
            float r9 = r7 * r8
            float r10 = r4.A1(r9)
            float r11 = r1.f63877c
            float r12 = r4.A1(r11)
            r13 = 1053609165(0x3ecccccd, float:0.4)
            float r10 = r10 * r13
            float r12 = r12 / r8
            float r12 = r12 / r8
            float r10 = r10 * r10
            float r12 = r12 * r12
            float r10 = r10 - r12
            r12 = 0
            int r13 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r13 <= 0) goto L97
            double r13 = (double) r10
            double r13 = java.lang.Math.sqrt(r13)
            float r10 = (float) r13
            goto L98
        L97:
            r10 = r12
        L98:
            float r10 = r4.r1(r10)
            O1.f r13 = new O1.f
            r13.<init>(r6)
            float r14 = p242la.C5322b.f63859b
            float r15 = r1.f63878d
            float r14 = r14 + r15
            r19 = r8
            O1.f r8 = new O1.f
            r8.<init>(r14)
            java.lang.Comparable r8 = com.apple.android.music.library3.librarypin.o.k(r13, r8)
            O1.f r8 = (O1.f) r8
            float r8 = r8.f14397a
            float r8 = r8 - r10
            O1.f r13 = new O1.f
            r13.<init>(r8)
            r8 = 0
            float r14 = (float) r8
            O1.f r5 = new O1.f
            r5.<init>(r14)
            int r16 = r13.compareTo(r5)
            if (r16 >= 0) goto Lc9
            r13 = r5
        Lc9:
            float r5 = r13.f14397a
            int r13 = O1.f.a(r5, r14)
            if (r13 > 0) goto Le0
            z0.S0 r3 = r3.a0()
            if (r3 == 0) goto L20e
            la.r r4 = new la.r
            r5 = 1
            r4.<init>(r2, r5, r0, r1)
            r3.f85921d = r4
            return
        Le0:
            O1.f r13 = new O1.f
            r13.<init>(r15)
            O1.f r14 = new O1.f
            r14.<init>(r6)
            O1.f r6 = new O1.f
            float r15 = r1.f63879e
            r6.<init>(r15)
            java.lang.Comparable r6 = com.apple.android.music.library3.librarypin.o.k(r14, r6)
            java.lang.Comparable r6 = com.apple.android.music.library3.librarypin.o.k(r13, r6)
            O1.f r6 = (O1.f) r6
            r13 = 860739932(0x334dd95c, float:4.792797E-8)
            r3.P(r13)
            boolean r13 = r3.O(r4)
            boolean r14 = r3.d(r7)
            r13 = r13 | r14
            boolean r14 = r3.d(r10)
            r13 = r13 | r14
            boolean r14 = r3.d(r5)
            r13 = r13 | r14
            java.lang.Object r14 = r3.A()
            z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
            if (r13 != 0) goto L122
            if (r14 != r15) goto L11f
            goto L122
        L11f:
            r16 = r12
            goto L159
        L122:
            float r13 = r4.A1(r5)
            java.util.List<kotlin.Pair<java.lang.Float, V0.y>> r14 = p242la.C5322b.f63858a
            java.util.Collection r14 = (java.util.Collection) r14
            r16 = r12
            kotlin.Pair[] r12 = new kotlin.Pair[r8]
            java.lang.Object[] r12 = r14.toArray(r12)
            kotlin.Pair[] r12 = (kotlin.Pair[]) r12
            int r14 = r12.length
            java.lang.Object[] r12 = java.util.Arrays.copyOf(r12, r14)
            kotlin.Pair[] r12 = (kotlin.Pair[]) r12
            int r14 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r14 <= 0) goto L146
            float r8 = r4.A1(r10)
            float r8 = -r8
            float r8 = r8 / r13
            goto L148
        L146:
            r8 = r16
        L148:
            if (r14 <= 0) goto L150
            float r14 = r4.A1(r9)
            float r14 = r14 / r13
            goto L152
        L150:
            r14 = r16
        L152:
            la.q0 r14 = e(r12, r8, r14)
            r3.t(r14)
        L159:
            V0.d0 r14 = (V0.d0) r14
            r8 = 0
            r3.Y(r8)
            r8 = 860814107(0x334efb1b, float:4.819149E-8)
            r3.P(r8)
            boolean r8 = r3.O(r4)
            float r6 = r6.f14397a
            boolean r12 = r3.d(r6)
            r8 = r8 | r12
            boolean r7 = r3.d(r7)
            r7 = r7 | r8
            boolean r8 = r3.d(r11)
            r7 = r7 | r8
            java.lang.Object r8 = r3.A()
            if (r7 != 0) goto L182
            if (r8 != r15) goto L1b8
        L182:
            java.util.List<kotlin.Pair<java.lang.Float, V0.y>> r7 = p242la.C5322b.f63858a
            float r6 = r4.A1(r6)
            float r8 = r4.A1(r11)
            float r9 = r4.A1(r9)
            int r11 = (r9 > r16 ? 1 : (r9 == r16 ? 0 : -1))
            if (r11 > 0) goto L197
            r6 = r16
            goto L1a5
        L197:
            float r8 = r8 / r19
            float r8 = r8 / r19
            float r6 = r6 * r6
            float r8 = r8 * r8
            float r8 = r8 + r6
            double r11 = (double) r8
            double r11 = java.lang.Math.sqrt(r11)
            float r6 = (float) r11
            float r6 = r6 / r9
        L1a5:
            float r6 = f(r6, r7)
            r7 = 1135188377(0x43a99999, float:339.19998)
            float r6 = r6 * r7
            float r4 = r4.A1(r6)
            mh.p r8 = g(r4)
            r3.t(r8)
        L1b8:
            mh.p r8 = (p268mh.InterfaceC5519p) r8
            r4 = 0
            r3.Y(r4)
            O0.i$a r4 = O0.i.a.f14365a
            r6 = 1065353216(0x3f800000, float:1.0)
            O0.i r4 = S.C2062f1.e(r4, r6)
            r6 = 1
            r7 = r16
            O0.i r4 = S.D0.c(r4, r7, r10, r6)
            O0.i r4 = S.C2062f1.f(r4, r5)
            r5 = 860847712(0x334f7e60, float:4.831088E-8)
            r3.P(r5)
            boolean r5 = r3.C(r8)
            boolean r6 = r3.O(r14)
            r5 = r5 | r6
            java.lang.Object r6 = r3.A()
            if (r5 != 0) goto L1e8
            if (r6 != r15) goto L1f1
        L1e8:
            W.u r6 = new W.u
            r5 = 3
            r6.<init>(r8, r5, r14)
            r3.t(r6)
        L1f1:
            oi.l r6 = (p308oi.l) r6
            r8 = 0
            r3.Y(r8)
            r5 = 0
            r7 = 2
            O0.i r4 = p268mh.C5511h.b(r4, r0, r5, r6, r7)
            S.C2076l.a(r4, r3, r8)
        L200:
            z0.S0 r3 = r3.a0()
            if (r3 == 0) goto L20e
            com.apple.mediaservices.amsuikit.ui.components.a r4 = new com.apple.mediaservices.amsuikit.ui.components.a
            r5 = 1
            r4.<init>(r2, r5, r0, r1)
            r3.f85921d = r4
        L20e:
            return
    }

    public static final void c(p242la.C5382v0 r20, java.lang.String r21, Sb.R2 r22, p308oi.a r23, p308oi.l r24, float r25, float r26, p252m1.InterfaceC5453k r27, O0.i r28, p506z0.InterfaceC6988n r29, int r30) {
            r1 = r20
            r2 = r21
            r0 = r25
            r12 = r26
            r3 = -442533301(0xffffffffe59f7a4b, float:-9.413902E22)
            r4 = r29
            z0.q r9 = r4.i(r3)
            boolean r3 = r9.O(r1)
            if (r3 == 0) goto L19
            r3 = 4
            goto L1a
        L19:
            r3 = 2
        L1a:
            r3 = r30 | r3
            boolean r4 = r9.O(r2)
            if (r4 == 0) goto L25
            r4 = 32
            goto L27
        L25:
            r4 = 16
        L27:
            r3 = r3 | r4
            r13 = r22
            boolean r4 = r9.O(r13)
            if (r4 == 0) goto L33
            r4 = 256(0x100, float:3.59E-43)
            goto L35
        L33:
            r4 = 128(0x80, float:1.8E-43)
        L35:
            r3 = r3 | r4
            r14 = r23
            boolean r4 = r9.C(r14)
            if (r4 == 0) goto L41
            r4 = 2048(0x800, float:2.87E-42)
            goto L43
        L41:
            r4 = 1024(0x400, float:1.435E-42)
        L43:
            r3 = r3 | r4
            r5 = r24
            boolean r4 = r9.C(r5)
            if (r4 == 0) goto L4f
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L51
        L4f:
            r4 = 8192(0x2000, float:1.148E-41)
        L51:
            r3 = r3 | r4
            boolean r4 = r9.d(r0)
            if (r4 == 0) goto L5b
            r4 = 131072(0x20000, float:1.83671E-40)
            goto L5d
        L5b:
            r4 = 65536(0x10000, float:9.1835E-41)
        L5d:
            r3 = r3 | r4
            boolean r4 = r9.d(r12)
            if (r4 == 0) goto L67
            r4 = 1048576(0x100000, float:1.469368E-39)
            goto L69
        L67:
            r4 = 524288(0x80000, float:7.34684E-40)
        L69:
            r3 = r3 | r4
            r15 = r27
            boolean r4 = r9.O(r15)
            if (r4 == 0) goto L75
            r4 = 8388608(0x800000, float:1.1754944E-38)
            goto L77
        L75:
            r4 = 4194304(0x400000, float:5.877472E-39)
        L77:
            r3 = r3 | r4
            r4 = r28
            boolean r7 = r9.O(r4)
            if (r7 == 0) goto L83
            r7 = 67108864(0x4000000, float:1.5046328E-36)
            goto L85
        L83:
            r7 = 33554432(0x2000000, float:9.403955E-38)
        L85:
            r16 = r3 | r7
            r3 = 38347923(0x2492493, float:1.4777644E-37)
            r3 = r16 & r3
            r7 = 38347922(0x2492492, float:1.4777643E-37)
            if (r3 != r7) goto L9d
            boolean r3 = r9.j()
            if (r3 != 0) goto L98
            goto L9d
        L98:
            r9.I()
            goto L1a0
        L9d:
            r17 = 57344(0xe000, float:8.0356E-41)
            r3 = 0
            if (r2 == 0) goto L177
            r7 = -273798363(0xffffffffefae2b25, float:-1.078051E29)
            r9.P(r7)
            O0.i r7 = Kf.f.g(r4)
            O0.e r8 = O0.c.a.f14343e
            m1.a0 r8 = S.C2076l.d(r8, r3)
            long r10 = r9.f86140T
            int r10 = java.lang.Long.hashCode(r10)
            z0.J0 r11 = r9.T()
            O0.i r7 = O0.h.c(r7, r9)
            o1.g$a r18 = p291o1.InterfaceC5563g.f66765I
            r18.getClass()
            o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
            r9.G()
            boolean r6 = r9.f86139S
            if (r6 == 0) goto Ld3
            r9.H(r3)
            goto Ld6
        Ld3:
            r9.r()
        Ld6:
            o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r8, r3, r9)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r11, r3, r9)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r10)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r9, r3, r6)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r9, r3)
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r7, r3, r9)
            O0.i$a r3 = O0.i.a.f14365a
            O0.i r6 = S.C2062f1.f(r3, r0)
            r7 = 1065353216(0x3f800000, float:1.0)
            r8 = 1
            O0.i r6 = S.J0.a(r6, r7, r8)
            r10 = -1415887607(0xffffffffab9b4509, float:-1.1032574E-12)
            r9.P(r10)
            r10 = 3670016(0x380000, float:5.142788E-39)
            r11 = r16 & r10
            r7 = 1048576(0x100000, float:1.469368E-39)
            if (r11 != r7) goto L110
            r7 = r8
            goto L111
        L110:
            r7 = 0
        L111:
            java.lang.Object r11 = r9.A()
            if (r7 != 0) goto L11b
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r11 != r7) goto L123
        L11b:
            la.l0 r11 = new la.l0
            r11.<init>(r12)
            r9.t(r11)
        L123:
            oi.l r11 = (p308oi.l) r11
            r7 = 0
            r9.Y(r7)
            O0.i r6 = V0.L.a(r6, r11)
            java.lang.String r4 = r1.f64198g
            r11 = r7
            Sb.O1 r7 = Sb.O1.PlainTexture
            r18 = r16 & 112(0x70, float:1.57E-43)
            r19 = 221184(0x36000, float:3.09945E-40)
            r18 = r18 | r19
            int r19 = r16 << 6
            r10 = r19 & r10
            r10 = r18 | r10
            java.lang.String r5 = r1.f64192a
            r2 = r6
            java.lang.String r6 = "EditorialHero"
            r18 = r11
            r11 = 0
            r8 = r24
            r0 = r3
            r12 = 1065353216(0x3f800000, float:1.0)
            r3 = r21
            Sb.V1.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            O0.i r7 = S.C2062f1.d(r0, r12)
            int r0 = r16 >> 6
            r0 = r0 & 14
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            int r2 = r16 >> 15
            r2 = r2 & 896(0x380, float:1.256E-42)
            r0 = r0 | r2
            int r2 = r16 << 3
            r2 = r2 & r17
            r10 = r0 | r2
            int r5 = r1.f64197f
            r4 = r13
            r8 = r14
            r6 = r15
            Sb.V2.a(r4, r5, r6, r7, r8, r9, r10)
            r0 = 1
            r9.Y(r0)
            r7 = 0
            r9.Y(r7)
            goto L1a0
        L177:
            r0 = -270877481(0xffffffffefdabcd7, float:-1.3539205E29)
            r9.P(r0)
            int r5 = r1.f64197f
            int r0 = r16 >> 6
            r0 = r0 & 14
            int r2 = r16 >> 15
            r3 = r2 & 896(0x380, float:1.256E-42)
            r0 = r0 | r3
            r2 = r2 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r2
            int r2 = r16 << 3
            r2 = r2 & r17
            r10 = r0 | r2
            r4 = r22
            r8 = r23
            r6 = r27
            r7 = r28
            Sb.V2.a(r4, r5, r6, r7, r8, r9, r10)
            r7 = 0
            r9.Y(r7)
        L1a0:
            z0.S0 r11 = r9.a0()
            if (r11 == 0) goto L1bf
            la.m0 r0 = new la.m0
            r2 = r21
            r3 = r22
            r4 = r23
            r5 = r24
            r6 = r25
            r7 = r26
            r8 = r27
            r9 = r28
            r10 = r30
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.f85921d = r0
        L1bf:
            return
    }

    public static final void d(Y0.e r8, float r9, float r10, float r11, O0.i r12, p506z0.InterfaceC6988n r13, int r14) {
            java.lang.String r0 = "heroLayer"
            kotlin.jvm.internal.l.g(r8, r0)
            r0 = 1326701594(0x4f13dc1a, float:2.4806753E9)
            z0.q r13 = r13.i(r0)
            r0 = r14 & 6
            r1 = 4
            if (r0 != 0) goto L25
            r0 = r14 & 8
            if (r0 != 0) goto L1a
            boolean r0 = r13.O(r8)
            goto L1e
        L1a:
            boolean r0 = r13.C(r8)
        L1e:
            if (r0 == 0) goto L22
            r0 = r1
            goto L23
        L22:
            r0 = 2
        L23:
            r0 = r0 | r14
            goto L26
        L25:
            r0 = r14
        L26:
            r2 = r14 & 48
            r3 = 32
            if (r2 != 0) goto L37
            boolean r2 = r13.d(r9)
            if (r2 == 0) goto L34
            r2 = r3
            goto L36
        L34:
            r2 = 16
        L36:
            r0 = r0 | r2
        L37:
            r2 = r14 & 384(0x180, float:5.38E-43)
            r4 = 256(0x100, float:3.59E-43)
            if (r2 != 0) goto L48
            boolean r2 = r13.d(r10)
            if (r2 == 0) goto L45
            r2 = r4
            goto L47
        L45:
            r2 = 128(0x80, float:1.8E-43)
        L47:
            r0 = r0 | r2
        L48:
            r2 = r14 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L58
            boolean r2 = r13.d(r11)
            if (r2 == 0) goto L55
            r2 = 2048(0x800, float:2.87E-42)
            goto L57
        L55:
            r2 = 1024(0x400, float:1.435E-42)
        L57:
            r0 = r0 | r2
        L58:
            r2 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r2 != 0) goto L68
            boolean r2 = r13.O(r12)
            if (r2 == 0) goto L65
            r2 = 16384(0x4000, float:2.2959E-41)
            goto L67
        L65:
            r2 = 8192(0x2000, float:1.148E-41)
        L67:
            r0 = r0 | r2
        L68:
            r2 = r0 & 9363(0x2493, float:1.312E-41)
            r5 = 9362(0x2492, float:1.3119E-41)
            if (r2 != r5) goto L79
            boolean r2 = r13.j()
            if (r2 != 0) goto L75
            goto L79
        L75:
            r13.I()
            goto Ldd
        L79:
            z0.E1 r2 = p312p1.C5675o0.f67966h
            java.lang.Object r2 = r13.y(r2)
            O1.c r2 = (O1.c) r2
            r5 = 1065353216(0x3f800000, float:1.0)
            float r2 = r2.r1(r5)
            float r5 = -r2
            r6 = 0
            r7 = 1
            O0.i r5 = S.D0.c(r12, r6, r5, r7)
            float r2 = r2 + r11
            O0.i r2 = S.C2062f1.f(r5, r2)
            O0.i r2 = Kf.f.g(r2)
            r5 = -226459506(0xfffffffff280808e, float:-5.090495E30)
            r13.P(r5)
            r5 = r0 & 112(0x70, float:1.57E-43)
            r6 = 0
            if (r5 != r3) goto La4
            r3 = r7
            goto La5
        La4:
            r3 = r6
        La5:
            r5 = r0 & 896(0x380, float:1.256E-42)
            if (r5 != r4) goto Lab
            r4 = r7
            goto Lac
        Lab:
            r4 = r6
        Lac:
            r3 = r3 | r4
            r4 = r0 & 14
            if (r4 == r1) goto Lbd
            r0 = r0 & 8
            if (r0 == 0) goto Lbc
            boolean r0 = r13.C(r8)
            if (r0 == 0) goto Lbc
            goto Lbd
        Lbc:
            r7 = r6
        Lbd:
            r0 = r3 | r7
            java.lang.Object r1 = r13.A()
            if (r0 != 0) goto Lc9
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r0) goto Ld1
        Lc9:
            la.j0 r1 = new la.j0
            r1.<init>(r9, r10, r8)
            r13.t(r1)
        Ld1:
            oi.l r1 = (p308oi.l) r1
            r13.Y(r6)
            O0.i r0 = S0.l.c(r2, r1)
            S.C2076l.a(r0, r13, r6)
        Ldd:
            z0.S0 r13 = r13.a0()
            if (r13 == 0) goto Lf0
            la.k0 r0 = new la.k0
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r13.f85921d = r0
        Lf0:
            return
    }

    public static final p242la.C5368q0 e(kotlin.Pair[] r7, float r8, float r9) {
            java.lang.String r0 = "colorStops"
            kotlin.jvm.internal.l.g(r7, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r7.length
            r0.<init>(r1)
            int r1 = r7.length
            r2 = 0
            r3 = r2
        Le:
            if (r3 >= r1) goto L26
            r4 = r7[r3]
            java.lang.Object r4 = r4.getFirst()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            r0.add(r4)
            int r3 = r3 + 1
            goto Le
        L26:
            java.util.ArrayList r1 = new java.util.ArrayList
            int r3 = r7.length
            r1.<init>(r3)
            int r3 = r7.length
        L2d:
            if (r2 >= r3) goto L44
            r4 = r7[r2]
            java.lang.Object r4 = r4.getSecond()
            V0.y r4 = (V0.C2558y) r4
            long r4 = r4.f23313a
            V0.y r6 = new V0.y
            r6.<init>(r4)
            r1.add(r6)
            int r2 = r2 + 1
            goto L2d
        L44:
            la.q0 r7 = new la.q0
            r7.<init>(r8, r9, r1, r0)
            return r7
    }

    public static final float f(float r7, java.util.List r8) {
            java.lang.String r0 = "stops"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.Object r0 = p042bi.v.b0(r8)
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r1 = r0.getFirst()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 > 0) goto L26
            java.lang.Object r7 = r0.getSecond()
            V0.y r7 = (V0.C2558y) r7
            long r7 = r7.f23313a
            float r7 = V0.C2558y.d(r7)
            return r7
        L26:
            int r0 = r8.size()
            r1 = 1
            r2 = r1
        L2c:
            if (r2 >= r0) goto L83
            java.lang.Object r3 = r8.get(r2)
            kotlin.Pair r3 = (kotlin.Pair) r3
            java.lang.Object r4 = r3.component1()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            java.lang.Object r3 = r3.component2()
            V0.y r3 = (V0.C2558y) r3
            long r5 = r3.f23313a
            int r3 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r3 > 0) goto L80
            int r2 = r2 - r1
            java.lang.Object r8 = r8.get(r2)
            kotlin.Pair r8 = (kotlin.Pair) r8
            java.lang.Object r0 = r8.component1()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            java.lang.Object r8 = r8.component2()
            V0.y r8 = (V0.C2558y) r8
            long r1 = r8.f23313a
            float r4 = r4 - r0
            r8 = 0
            int r8 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r8 > 0) goto L6e
            float r7 = V0.C2558y.d(r5)
            return r7
        L6e:
            float r8 = V0.C2558y.d(r1)
            float r3 = V0.C2558y.d(r5)
            float r1 = V0.C2558y.d(r1)
            float r3 = r3 - r1
            float r7 = r7 - r0
            float r7 = r7 / r4
            float r7 = r7 * r3
            float r7 = r7 + r8
            return r7
        L80:
            int r2 = r2 + 1
            goto L2c
        L83:
            java.lang.Object r7 = p042bi.v.l0(r8)
            kotlin.Pair r7 = (kotlin.Pair) r7
            java.lang.Object r7 = r7.getSecond()
            V0.y r7 = (V0.C2558y) r7
            long r7 = r7.f23313a
            float r7 = V0.C2558y.d(r7)
            return r7
    }

    public static final p268mh.InterfaceC5519p g(float r2) {
            r0 = 1125515264(0x43160000, float:150.0)
            int r1 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r1 > 0) goto L9
            mh.p$c r2 = p268mh.InterfaceC5519p.c.f65595a
            return r2
        L9:
            float r0 = r0 / r2
            r2 = 1056964608(0x3f000000, float:0.5)
            int r1 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r1 >= 0) goto L11
            r0 = r2
        L11:
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 <= 0) goto L22
            r2 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 > 0) goto L22
            mh.p$b r2 = new mh.p$b
            r2.<init>(r0)
            return r2
        L22:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "scale needs to be in the range 0 < x <= 1f"
            r2.<init>(r0)
            throw r2
    }

    public static final float h(float r2, float r3, p506z0.InterfaceC6988n r4) {
            r0 = -820314541(0xffffffffcf1afe53, float:-2.6003587E9)
            r4.P(r0)
            r0 = 0
            float r0 = (float) r0
            int r0 = O1.f.a(r3, r0)
            if (r0 > 0) goto L12
            r4.J()
            return r2
        L12:
            z0.E1 r0 = p312p1.C5675o0.f67966h
            java.lang.Object r0 = r4.y(r0)
            O1.c r0 = (O1.c) r0
            r1 = 1166016512(0x45800000, float:4096.0)
            float r0 = r0.r1(r1)
            float r0 = r0 / r3
            r3 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r1 >= 0) goto L28
            r0 = r3
        L28:
            int r3 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r3 <= 0) goto L2d
            r2 = r0
        L2d:
            r4.J()
            return r2
    }

    public static final float i(float r2, float r3) {
            float r0 = r3 - r2
            r1 = 0
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 > 0) goto L8
            return r3
        L8:
            float r3 = p242la.C5365p0.f64118a
            float r0 = r0 / r3
            double r0 = (double) r0
            double r0 = java.lang.Math.rint(r0)
            float r0 = (float) r0
            float r0 = r0 * r3
            float r0 = r0 + r2
            return r0
    }

    public static final p242la.D1 j(float r28, long r29, float r31, boolean r32, boolean r33, float r34, p506z0.InterfaceC6988n r35, int r36, int r37) {
            r0 = r29
            r2 = r31
            r11 = r35
            r3 = -437523133(0xffffffffe5ebed43, float:-1.392666E23)
            r11.P(r3)
            r3 = r37 & 4
            r4 = 1
            if (r3 == 0) goto L13
            r6 = 0
            goto L14
        L13:
            r6 = r4
        L14:
            r3 = r37 & 16
            if (r3 == 0) goto L1c
            r8 = 0
        L19:
            r3 = r28
            goto L1f
        L1c:
            r8 = r32
            goto L19
        L1f:
            float r4 = com.apple.android.music.utils.ExtensionsKt.B(r3, r11)
            float r10 = com.apple.android.music.utils.ExtensionsKt.B(r2, r11)
            float r3 = com.apple.android.music.utils.ExtensionsKt.B(r34, r35)
            z0.E1 r5 = p312p1.C5675o0.f67966h
            java.lang.Object r5 = r11.y(r5)
            r13 = r5
            O1.c r13 = (O1.c) r13
            z0.J r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29973c
            java.lang.Object r5 = r11.y(r5)
            android.content.res.Resources r5 = (android.content.res.Resources) r5
            z0.T r7 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
            java.lang.Object r7 = r11.y(r7)
            android.content.res.Configuration r7 = (android.content.res.Configuration) r7
            r9 = 1386604492(0x52a5e7cc, float:3.5627926E11)
            r11.P(r9)
            boolean r9 = r11.O(r5)
            boolean r7 = r11.O(r7)
            r7 = r7 | r9
            java.lang.Object r9 = r11.A()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != 0) goto L5d
            if (r9 != r14) goto L6b
        L5d:
            r7 = 2131165620(0x7f0701b4, float:1.7945462E38)
            float r5 = r5.getDimension(r7)
            java.lang.Float r9 = java.lang.Float.valueOf(r5)
            r11.t(r9)
        L6b:
            java.lang.Number r9 = (java.lang.Number) r9
            float r5 = r9.floatValue()
            r11.J()
            r15 = 0
            int r7 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            r9 = 1065353216(0x3f800000, float:1.0)
            if (r7 <= 0) goto L83
            float r5 = r3 - r5
            float r5 = r5 / r3
            float r5 = p425ui.j.g(r5, r15, r9)
            goto L84
        L83:
            r5 = r15
        L84:
            float r7 = p242la.E1.f63531a
            float r7 = r13.A1(r7)
            r16 = r9
            r9 = r6
            r6 = r7
            r7 = r33
            la.C1 r10 = k(r3, r4, r5, r6, r7, r8, r9, r10)
            r27 = r9
            r9 = r6
            r6 = r27
            r28 = r15
            r15 = 1386694639(0x52a747ef, float:3.592332E11)
            r11.P(r15)
            boolean r15 = r11.c(r7)
            float r12 = r10.f63496a
            boolean r17 = r11.d(r12)
            r15 = r15 | r17
            r32 = r3
            float r3 = r10.f63497b
            boolean r17 = r11.d(r3)
            r15 = r15 | r17
            boolean r17 = r11.f(r0)
            r15 = r15 | r17
            r17 = r3
            java.lang.Object r3 = r11.A()
            if (r15 != 0) goto Ld0
            if (r3 != r14) goto Lc8
            goto Ld0
        Lc8:
            r37 = r4
            r18 = r5
            r20 = r6
            goto L195
        Ld0:
            if (r7 == 0) goto L14e
            r37 = r4
            long r3 = V0.C2558y.f23310h
            int r15 = F3.m.L(r3)
            r18 = r5
            int r5 = F3.m.L(r0)
            int[] r5 = p338q8.T1.d(r15, r5)
            float r15 = r17 - r12
            r19 = r5
            ci.b r5 = new ci.b
            r20 = r6
            r6 = 21
            r5.<init>(r6)
            java.lang.Float r6 = java.lang.Float.valueOf(r28)
            V0.y r7 = new V0.y
            r7.<init>(r3)
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r6, r7)
            r5.add(r3)
            r3 = 0
            r4 = 0
        L104:
            r6 = 20
            if (r3 >= r6) goto L140
            r6 = r19[r3]
            int r7 = r4 + 1
            long r21 = F3.m.c(r6)
            float r6 = V0.C2558y.d(r21)
            float r17 = V0.C2558y.d(r0)
            float r6 = r6 * r17
            float r4 = (float) r4
            r17 = r3
            r3 = 19
            float r3 = (float) r3
            float r4 = r4 / r3
            float r4 = r4 * r15
            float r4 = r4 + r12
            java.lang.Float r3 = java.lang.Float.valueOf(r4)
            r4 = r7
            long r6 = V0.C2558y.b(r0, r6)
            r21 = r4
            V0.y r4 = new V0.y
            r4.<init>(r6)
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r3, r4)
            r5.add(r6)
            int r3 = r17 + 1
            r4 = r21
            goto L104
        L140:
            ci.b r3 = Bd.c.d(r5)
            r4 = 0
            kotlin.Pair[] r4 = new kotlin.Pair[r4]
            java.lang.Object[] r3 = r3.toArray(r4)
            kotlin.Pair[] r3 = (kotlin.Pair[]) r3
            goto L192
        L14e:
            r37 = r4
            r18 = r5
            r20 = r6
            java.lang.Float r3 = java.lang.Float.valueOf(r28)
            long r4 = V0.C2558y.f23310h
            V0.y r6 = new V0.y
            r6.<init>(r4)
            kotlin.Pair r7 = new kotlin.Pair
            r7.<init>(r3, r6)
            java.lang.Float r3 = java.lang.Float.valueOf(r12)
            V0.y r6 = new V0.y
            r6.<init>(r4)
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r3, r6)
            java.lang.Float r3 = java.lang.Float.valueOf(r17)
            V0.y r5 = new V0.y
            r5.<init>(r0)
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r3, r5)
            java.lang.Float r3 = java.lang.Float.valueOf(r16)
            V0.y r5 = new V0.y
            r5.<init>(r0)
            kotlin.Pair r12 = new kotlin.Pair
            r12.<init>(r3, r5)
            kotlin.Pair[] r3 = new kotlin.Pair[]{r7, r4, r6, r12}
        L192:
            r11.t(r3)
        L195:
            kotlin.Pair[] r3 = (kotlin.Pair[]) r3
            r11.J()
            r4 = 1386713451(0x52a7916b, float:3.5984962E11)
            r11.P(r4)
            boolean r4 = r11.O(r3)
            float r5 = r10.f63498c
            boolean r6 = r11.d(r5)
            r4 = r4 | r6
            java.lang.Object r6 = r11.A()
            if (r4 != 0) goto L1b3
            if (r6 != r14) goto L1f0
        L1b3:
            int r4 = r3.length
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)
            r21 = r3
            kotlin.Pair[] r21 = (kotlin.Pair[]) r21
            int r3 = java.lang.Float.floatToRawIntBits(r28)
            long r3 = (long) r3
            int r6 = java.lang.Float.floatToRawIntBits(r28)
            long r6 = (long) r6
            r10 = 32
            long r3 = r3 << r10
            r22 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r22
            long r3 = r3 | r6
            int r6 = java.lang.Float.floatToRawIntBits(r28)
            long r6 = (long) r6
            int r5 = java.lang.Float.floatToRawIntBits(r5)
            r28 = r10
            long r10 = (long) r5
            long r5 = r6 << r28
            long r10 = r10 & r22
            long r24 = r5 | r10
            r26 = 8
            r22 = r3
            V0.S r6 = V0.AbstractC2555v.a.d(r21, r22, r24, r26)
            r11 = r35
            r11.t(r6)
        L1f0:
            r10 = r6
            V0.v r10 = (V0.AbstractC2555v) r10
            r11.J()
            float r0 = V0.C2558y.d(r0)
            int r0 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            if (r0 >= 0) goto L201
            r0 = 2139095040(0x7f800000, float:Infinity)
            goto L224
        L201:
            r0 = r34
            float r0 = i(r0, r2)
            float r7 = r13.A1(r0)
            r0 = r32
            r4 = r33
            r1 = r37
            r5 = r8
            r3 = r9
            r2 = r18
            r6 = r20
            la.C1 r0 = k(r0, r1, r2, r3, r4, r5, r6, r7)
            float r1 = r0.f63497b
            float r0 = r0.f63498c
            float r1 = r1 * r0
            float r0 = r13.r1(r1)
        L224:
            r1 = 1386752375(0x52a82977, float:3.611251E11)
            r11.P(r1)
            boolean r1 = r11.O(r10)
            boolean r2 = r11.d(r0)
            r1 = r1 | r2
            java.lang.Object r2 = r11.A()
            if (r1 != 0) goto L23b
            if (r2 != r14) goto L243
        L23b:
            la.D1 r2 = new la.D1
            r2.<init>(r10, r0)
            r11.t(r2)
        L243:
            la.D1 r2 = (p242la.D1) r2
            r11.J()
            r11.J()
            return r2
    }

    public static final p242la.C1 k(float r2, float r3, float r4, float r5, boolean r6, boolean r7, boolean r8, float r9) {
            r0 = 1065353216(0x3f800000, float:1.0)
            if (r6 == 0) goto La
            la.C1 r2 = new la.C1
            r2.<init>(r4, r0, r9)
            return r2
        La:
            r4 = 1059481190(0x3f266666, float:0.65)
            r6 = 1073741824(0x40000000, float:2.0)
            r1 = 1048576000(0x3e800000, float:0.25)
            if (r7 == 0) goto L1a
            la.C1 r2 = new la.C1
            float r9 = r9 * r6
            r2.<init>(r1, r4, r9)
            return r2
        L1a:
            r7 = 0
            if (r8 == 0) goto L35
            la.C1 r5 = new la.C1
            float r2 = r2 * r6
            int r8 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r8 <= 0) goto L30
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 > 0) goto L29
            goto L30
        L29:
            float r3 = r3 / r2
            r2 = 1056964608(0x3f000000, float:0.5)
            float r4 = p425ui.j.g(r3, r2, r4)
        L30:
            float r9 = r9 * r6
            r5.<init>(r1, r4, r9)
            return r5
        L35:
            int r4 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r4 <= 0) goto L3c
            float r2 = r9 / r2
            goto L3d
        L3c:
            r2 = r0
        L3d:
            float r5 = r5 * r2
            float r5 = r5 + r9
            la.C1 r2 = new la.C1
            int r4 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r4 <= 0) goto L4b
            float r5 = r5 / r3
            float r4 = p425ui.j.g(r5, r1, r0)
            goto L4c
        L4b:
            r4 = r1
        L4c:
            r2.<init>(r1, r4, r3)
            return r2
    }

    public static final void l(V0.M r6, float r7) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r6, r0)
            long r0 = r6.c()
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L33
            long r0 = r6.c()
            long r0 = r0 & r2
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r1 = 1098907648(0x41800000, float:16.0)
            float r0 = r0 + r1
            long r4 = r6.c()
            long r1 = r4 & r2
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            float r0 = r0 / r1
            goto L35
        L33:
            r0 = 1065353216(0x3f800000, float:1.0)
        L35:
            float r7 = r7 * r0
            r6.r0(r7)
            r6.f1(r7)
            return
    }
}
