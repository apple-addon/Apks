package p221k8;

/* JADX INFO: renamed from: k8.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5216p0 {

    /* JADX INFO: renamed from: k8.p0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.s<S.A, O1.f, p308oi.a<? extends kotlin.Unit>, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p200j8.x f62475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ N8.q f62476b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<p200j8.x, kotlin.Unit> f62477c;

        public a(p200j8.x r1, N8.q r2, p308oi.l<? super p200j8.x, kotlin.Unit> r3) {
                r0 = this;
                r0.<init>()
                r0.f62475a = r1
                r0.f62476b = r2
                r0.f62477c = r3
                return
        }

        @Override // p308oi.s
        public final kotlin.Unit k(S.A r10, O1.f r11, p308oi.a<? extends kotlin.Unit> r12, p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
                r9 = this;
                r0 = r10
                S.A r0 = (S.A) r0
                O1.f r11 = (O1.f) r11
                float r10 = r11.f14397a
                r4 = r12
                oi.a r4 = (p308oi.a) r4
                r6 = r13
                z0.n r6 = (p506z0.InterfaceC6988n) r6
                java.lang.Number r14 = (java.lang.Number) r14
                int r11 = r14.intValue()
                java.lang.String r12 = "$this$ModalBottomSheetDialog"
                kotlin.jvm.internal.l.g(r0, r12)
                java.lang.String r12 = "requestDismiss"
                kotlin.jvm.internal.l.g(r4, r12)
                r12 = r11 & 6
                if (r12 != 0) goto L2c
                boolean r12 = r6.O(r0)
                if (r12 == 0) goto L29
                r12 = 4
                goto L2a
            L29:
                r12 = 2
            L2a:
                r12 = r12 | r11
                goto L2d
            L2c:
                r12 = r11
            L2d:
                r13 = r11 & 48
                if (r13 != 0) goto L3d
                boolean r13 = r6.d(r10)
                if (r13 == 0) goto L3a
                r13 = 32
                goto L3c
            L3a:
                r13 = 16
            L3c:
                r12 = r12 | r13
            L3d:
                r11 = r11 & 384(0x180, float:5.38E-43)
                if (r11 != 0) goto L4d
                boolean r11 = r6.C(r4)
                if (r11 == 0) goto L4a
                r11 = 256(0x100, float:3.59E-43)
                goto L4c
            L4a:
                r11 = 128(0x80, float:1.8E-43)
            L4c:
                r12 = r12 | r11
            L4d:
                r11 = r12 & 1171(0x493, float:1.641E-42)
                r13 = 1170(0x492, float:1.64E-42)
                if (r11 != r13) goto L5e
                boolean r11 = r6.j()
                if (r11 != 0) goto L5a
                goto L5e
            L5a:
                r6.I()
                goto L7d
            L5e:
                O1.f r5 = new O1.f
                r5.<init>(r10)
                r10 = r12 & 14
                r11 = 57344(0xe000, float:8.0356E-41)
                int r13 = r12 << 6
                r11 = r11 & r13
                r10 = r10 | r11
                int r11 = r12 << 12
                r12 = 458752(0x70000, float:6.42848E-40)
                r11 = r11 & r12
                r7 = r10 | r11
                j8.x r1 = r9.f62475a
                N8.q r2 = r9.f62476b
                oi.l<j8.x, kotlin.Unit> r3 = r9.f62477c
                r8 = 0
                p221k8.C5216p0.b(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            L7d:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: renamed from: k8.p0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ S.A f62478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<p200j8.x> f62479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p446w0.C6472p1 f62480c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ U.L f62481d;

        public b(S.A r1, p506z0.InterfaceC7000t0 r2, p446w0.C6472p1 r3, U.L r4) {
                r0 = this;
                r0.<init>()
                r0.f62478a = r1
                r0.f62479b = r2
                r0.f62480c = r3
                r0.f62481d = r4
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r7, java.lang.Integer r8) {
                r6 = this;
                r4 = r7
                z0.n r4 = (p506z0.InterfaceC6988n) r4
                java.lang.Number r8 = (java.lang.Number) r8
                int r7 = r8.intValue()
                r7 = r7 & 3
                r8 = 2
                if (r7 != r8) goto L19
                boolean r7 = r4.j()
                if (r7 != 0) goto L15
                goto L19
            L15:
                r4.I()
                goto L26
            L19:
                z0.t0<j8.x> r1 = r6.f62479b
                w0.p1 r2 = r6.f62480c
                U.L r3 = r6.f62481d
                r5 = 48
                S.A r0 = r6.f62478a
                p221k8.C5180d0.a(r0, r1, r2, r3, r4, r5)
            L26:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: renamed from: k8.p0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p446w0.Z3 {
        @Override // p446w0.Z3
        public final boolean a(long r4) {
                r3 = this;
                java.time.ZoneId r3 = java.time.ZoneId.systemDefault()
                java.time.LocalDate r3 = java.time.LocalDate.now(r3)
                java.time.ZoneId r0 = java.time.ZoneId.systemDefault()
                java.time.ZonedDateTime r3 = r3.atStartOfDay(r0)
                java.time.ZoneOffset r0 = java.time.ZoneOffset.UTC
                java.time.ZonedDateTime r3 = r3.withZoneSameLocal(r0)
                java.time.Instant r3 = r3.toInstant()
                long r0 = r3.toEpochMilli()
                kotlin.Pair r3 = new kotlin.Pair
                java.lang.Long r2 = java.lang.Long.valueOf(r0)
                java.lang.Long r0 = java.lang.Long.valueOf(r0)
                r3.<init>(r2, r0)
                j8.x r0 = new j8.x
                j8.y r1 = p200j8.y.Today
                int r1 = r1.e()
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                r0.<init>(r3, r1)
                kotlin.Pair<java.lang.Long, java.lang.Long> r3 = r0.f60354a
                java.lang.Object r3 = r3.getFirst()
                java.lang.Number r3 = (java.lang.Number) r3
                long r0 = r3.longValue()
                int r3 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r3 < 0) goto L4c
                r3 = 1
                return r3
            L4c:
                r3 = 0
                return r3
        }
    }

    /* JADX INFO: renamed from: k8.p0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p200j8.x f62482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ N8.q f62483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<p200j8.x, kotlin.Unit> f62484c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f62485d;

        public d(p200j8.x r1, N8.q r2, p308oi.l<? super p200j8.x, kotlin.Unit> r3, p506z0.InterfaceC7000t0<java.lang.Boolean> r4) {
                r0 = this;
                r0.<init>()
                r0.f62482a = r1
                r0.f62483b = r2
                r0.f62484c = r3
                r0.f62485d = r4
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
                r9 = this;
                r6 = r10
                z0.n r6 = (p506z0.InterfaceC6988n) r6
                java.lang.Number r11 = (java.lang.Number) r11
                int r10 = r11.intValue()
                r10 = r10 & 3
                r11 = 2
                if (r10 != r11) goto L1a
                boolean r10 = r6.j()
                if (r10 != 0) goto L15
                goto L1a
            L15:
                r6.I()
                goto Lcf
            L1a:
                O0.i$a r10 = O0.i.a.f14365a
                float r11 = p221k8.C5192h0.f62366a
                float r0 = p221k8.C5192h0.f62367b
                O0.i r11 = S.C2062f1.a(r10, r11, r0)
                z0.E1 r0 = Rb.n.f17009d
                java.lang.Object r0 = r6.y(r0)
                bc.a r0 = (p036bc.a) r0
                long r0 = r0.f35659q
                z0.E1 r2 = Rb.n.f17011f
                java.lang.Object r2 = r6.y(r2)
                bc.f r2 = (p036bc.f) r2
                a0.g r2 = r2.f35676a
                O0.i r11 = K.C1565w.b(r11, r0, r2)
                S.e$l r0 = S.C2057e.f18733c
                O0.e$a r1 = O0.c.a.f14350m
                r2 = 0
                S.z r0 = S.C2099x.a(r0, r1, r6, r2)
                long r1 = r6.m()
                int r1 = java.lang.Long.hashCode(r1)
                z0.J0 r2 = r6.q()
                O0.i r11 = O0.h.c(r11, r6)
                o1.g$a r3 = p291o1.InterfaceC5563g.f66765I
                r3.getClass()
                o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r4 = r6.k()
                if (r4 == 0) goto Ld2
                r6.G()
                boolean r4 = r6.g()
                if (r4 == 0) goto L6f
                r6.H(r3)
                goto L72
            L6f:
                r6.r()
            L72:
                o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r0, r3, r6)
                o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r2, r0, r6)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
                o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r6, r0, r1)
                o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r6, r0)
                o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r11, r0, r6)
                S.B r0 = S.B.f18549a
                float r11 = p014ac.c.f28974a
                O0.i r10 = S.C2062f1.f(r10, r11)
                E1.M.c(r10, r6)
                r10 = -702778594(0xffffffffd61c731e, float:-4.300456E13)
                r6.P(r10)
                z0.t0<java.lang.Boolean> r10 = r9.f62485d
                boolean r11 = r6.O(r10)
                java.lang.Object r1 = r6.A()
                if (r11 != 0) goto Lb0
                z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
                if (r1 != r11) goto Lb9
            Lb0:
                Sb.x1 r1 = new Sb.x1
                r11 = 2
                r1.<init>(r10, r11)
                r6.t(r1)
            Lb9:
                r4 = r1
                oi.a r4 = (p308oi.a) r4
                r6.J()
                oi.l<j8.x, kotlin.Unit> r3 = r9.f62484c
                r5 = 0
                j8.x r1 = r9.f62482a
                N8.q r2 = r9.f62483b
                r7 = 6
                r8 = 16
                p221k8.C5216p0.b(r0, r1, r2, r3, r4, r5, r6, r7, r8)
                r6.u()
            Lcf:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
            Ld2:
                Nj.K.g()
                r9 = 0
                throw r9
        }
    }

    /* JADX INFO: renamed from: k8.p0$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f62486a;

        public e(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f62486a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
                r25 = this;
                r0 = r26
                z0.n r0 = (p506z0.InterfaceC6988n) r0
                r1 = r27
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                r1 = r1 & 3
                r2 = 2
                if (r1 != r2) goto L1c
                boolean r1 = r0.j()
                if (r1 != 0) goto L18
                goto L1c
            L18:
                r0.I()
                goto L52
            L1c:
                z0.E1 r1 = Rb.n.f17010e
                java.lang.Object r1 = r0.y(r1)
                bc.g r1 = (p036bc.g) r1
                g8.a r1 = r1.f35711o
                z1.X r20 = r1.d(r0)
                r23 = 0
                r24 = 131070(0x1fffe, float:1.83668E-40)
                r1 = r25
                java.lang.String r1 = r1.f62486a
                r21 = r0
                r0 = r1
                r1 = 0
                r2 = 0
                r4 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r15 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r22 = 0
                p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            L52:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public static final void a(p506z0.InterfaceC7000t0<java.lang.Boolean> r8, N8.q r9, p200j8.x r10, p308oi.l<? super p200j8.x, kotlin.Unit> r11, p308oi.a<kotlin.Unit> r12, p506z0.InterfaceC6988n r13, int r14) {
            r0 = 567825854(0x21d855be, float:1.4659425E-18)
            z0.q r6 = r13.i(r0)
            r13 = r14 & 6
            r0 = 4
            if (r13 != 0) goto L17
            boolean r13 = r6.O(r8)
            if (r13 == 0) goto L14
            r13 = r0
            goto L15
        L14:
            r13 = 2
        L15:
            r13 = r13 | r14
            goto L18
        L17:
            r13 = r14
        L18:
            r1 = r14 & 48
            if (r1 != 0) goto L28
            boolean r1 = r6.C(r9)
            if (r1 == 0) goto L25
            r1 = 32
            goto L27
        L25:
            r1 = 16
        L27:
            r13 = r13 | r1
        L28:
            r1 = r14 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L38
            boolean r1 = r6.O(r10)
            if (r1 == 0) goto L35
            r1 = 256(0x100, float:3.59E-43)
            goto L37
        L35:
            r1 = 128(0x80, float:1.8E-43)
        L37:
            r13 = r13 | r1
        L38:
            r1 = r14 & 3072(0xc00, float:4.305E-42)
            if (r1 != 0) goto L48
            boolean r1 = r6.C(r11)
            if (r1 == 0) goto L45
            r1 = 2048(0x800, float:2.87E-42)
            goto L47
        L45:
            r1 = 1024(0x400, float:1.435E-42)
        L47:
            r13 = r13 | r1
        L48:
            r1 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r1 != 0) goto L58
            boolean r1 = r6.C(r12)
            if (r1 == 0) goto L55
            r1 = 16384(0x4000, float:2.2959E-41)
            goto L57
        L55:
            r1 = 8192(0x2000, float:1.148E-41)
        L57:
            r13 = r13 | r1
        L58:
            r1 = r13 & 9363(0x2493, float:1.312E-41)
            r2 = 9362(0x2492, float:1.3119E-41)
            if (r1 != r2) goto L6a
            boolean r1 = r6.j()
            if (r1 != 0) goto L65
            goto L6a
        L65:
            r6.I()
            r13 = r12
            goto Lab
        L6a:
            r1 = -374577230(0xffffffffe9ac67b2, float:-2.6053116E25)
            r6.P(r1)
            r1 = r13 & 14
            r2 = 0
            r3 = 1
            if (r1 != r0) goto L78
            r0 = r3
            goto L79
        L78:
            r0 = r2
        L79:
            java.lang.Object r1 = r6.A()
            if (r0 != 0) goto L83
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r0) goto L8d
        L83:
            N5.S r1 = new N5.S
            r0 = 12
            r1.<init>(r8, r0)
            r6.t(r1)
        L8d:
            oi.a r1 = (p308oi.a) r1
            r6.Y(r2)
            k8.p0$a r0 = new k8.p0$a
            r0.<init>(r10, r9, r11)
            r2 = -2042515243(0xffffffff8641b0d5, float:-3.642918E-35)
            H0.h r5 = H0.i.c(r2, r3, r0, r6)
            int r13 = r13 >> 9
            r13 = r13 & 112(0x70, float:1.57E-43)
            r7 = r13 | 3072(0xc00, float:4.305E-42)
            r3 = 0
            r2 = r12
            Ei.k0.c(r1, r2, r3, r5, r6, r7)
            r13 = r2
        Lab:
            z0.S0 r0 = r6.a0()
            if (r0 == 0) goto Lbc
            r12 = r11
            r11 = r10
            r10 = r9
            r9 = r8
            k8.l0 r8 = new k8.l0
            r8.<init>(r9, r10, r11, r12, r13, r14)
            r0.f85921d = r8
        Lbc:
            return
    }

    public static final void b(S.A r23, p200j8.x r24, N8.q r25, p308oi.l<? super p200j8.x, kotlin.Unit> r26, p308oi.a<kotlin.Unit> r27, O1.f r28, p506z0.InterfaceC6988n r29, int r30, int r31) {
            r1 = r23
            r3 = r25
            r0 = r30
            r8 = 0
            r2 = 16
            r5 = -1869600764(0xffffffff90902804, float:-5.685964E-29)
            r6 = r29
            z0.q r15 = r6.i(r5)
            r5 = r0 & 6
            if (r5 != 0) goto L21
            boolean r5 = r15.O(r1)
            if (r5 == 0) goto L1e
            r5 = 4
            goto L1f
        L1e:
            r5 = 2
        L1f:
            r5 = r5 | r0
            goto L22
        L21:
            r5 = r0
        L22:
            r6 = r0 & 48
            r9 = r24
            if (r6 != 0) goto L33
            boolean r6 = r15.O(r9)
            if (r6 == 0) goto L31
            r6 = 32
            goto L32
        L31:
            r6 = r2
        L32:
            r5 = r5 | r6
        L33:
            r6 = r0 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L43
            boolean r6 = r15.C(r3)
            if (r6 == 0) goto L40
            r6 = 256(0x100, float:3.59E-43)
            goto L42
        L40:
            r6 = 128(0x80, float:1.8E-43)
        L42:
            r5 = r5 | r6
        L43:
            r6 = r0 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L56
            r6 = r26
            boolean r10 = r15.C(r6)
            if (r10 == 0) goto L52
            r10 = 2048(0x800, float:2.87E-42)
            goto L54
        L52:
            r10 = 1024(0x400, float:1.435E-42)
        L54:
            r5 = r5 | r10
            goto L58
        L56:
            r6 = r26
        L58:
            r10 = r0 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto L6b
            r10 = r27
            boolean r12 = r15.C(r10)
            if (r12 == 0) goto L67
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L69
        L67:
            r12 = 8192(0x2000, float:1.148E-41)
        L69:
            r5 = r5 | r12
            goto L6d
        L6b:
            r10 = r27
        L6d:
            r2 = r31 & 16
            r12 = 196608(0x30000, float:2.75506E-40)
            if (r2 == 0) goto L78
            r5 = r5 | r12
        L74:
            r12 = r28
        L76:
            r13 = r5
            goto L8a
        L78:
            r12 = r12 & r0
            if (r12 != 0) goto L74
            r12 = r28
            boolean r13 = r15.O(r12)
            if (r13 == 0) goto L86
            r13 = 131072(0x20000, float:1.83671E-40)
            goto L88
        L86:
            r13 = 65536(0x10000, float:9.1835E-41)
        L88:
            r5 = r5 | r13
            goto L76
        L8a:
            r5 = 74899(0x12493, float:1.04956E-40)
            r5 = r5 & r13
            r14 = 74898(0x12492, float:1.04954E-40)
            if (r5 != r14) goto La0
            boolean r5 = r15.j()
            if (r5 != 0) goto L9a
            goto La0
        L9a:
            r15.I()
            r6 = r12
            goto L292
        La0:
            if (r2 == 0) goto La4
            r14 = 0
            goto La5
        La4:
            r14 = r12
        La5:
            r2 = 174127176(0xa60f848, float:1.0831904E-32)
            r15.P(r2)
            java.lang.Object r2 = r15.A()
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r12) goto Lba
            z0.C0 r2 = C4.f.h(r9)
            r15.t(r2)
        Lba:
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            r15.Y(r8)
            k8.p0$c r11 = new k8.p0$c
            r11.<init>()
            java.lang.Object r16 = r2.getValue()
            r7 = r16
            j8.x r7 = (p200j8.x) r7
            if (r7 == 0) goto Ld7
            kotlin.Pair<java.lang.Long, java.lang.Long> r7 = r7.f60354a
            java.lang.Object r7 = r7.getFirst()
            java.lang.Long r7 = (java.lang.Long) r7
            goto Ld8
        Ld7:
            r7 = 0
        Ld8:
            java.lang.Object r16 = r2.getValue()
            r5 = r16
            j8.x r5 = (p200j8.x) r5
            if (r5 == 0) goto Leb
            kotlin.Pair<java.lang.Long, java.lang.Long> r5 = r5.f60354a
            java.lang.Object r5 = r5.getSecond()
            java.lang.Long r5 = (java.lang.Long) r5
            goto Lec
        Leb:
            r5 = 0
        Lec:
            S.T0 r16 = p446w0.C6416h1.f79178a
            ui.f r4 = p446w0.G0.f78193a
            r8 = 2088426481(0x7c7adbf1, float:5.2101406E36)
            r15.P(r8)
            z0.T r8 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
            java.lang.Object r8 = r15.y(r8)
            android.content.res.Configuration r8 = (android.content.res.Configuration) r8
            android.os.LocaleList r8 = r8.getLocales()
            r0 = 0
            java.util.Locale r8 = r8.get(r0)
            r15.J()
            java.lang.Object[] r6 = new java.lang.Object[r0]
            Uj.A r9 = new Uj.A
            r10 = 3
            r9.<init>(r10, r0)
            I.G0 r0 = new I.G0
            r0.<init>(r11, r10, r8)
            L0.u r0 = L0.a.q(r0, r9)
            boolean r9 = r15.O(r7)
            boolean r10 = r15.O(r5)
            r9 = r9 | r10
            boolean r10 = r15.O(r7)
            r9 = r9 | r10
            boolean r10 = r15.C(r4)
            r9 = r9 | r10
            r10 = 0
            boolean r16 = r15.e(r10)
            r9 = r9 | r16
            boolean r10 = r15.O(r11)
            r9 = r9 | r10
            boolean r10 = r15.C(r8)
            r9 = r9 | r10
            java.lang.Object r10 = r15.A()
            if (r9 != 0) goto L14a
            if (r10 != r12) goto L148
            goto L14a
        L148:
            r4 = r11
            goto L162
        L14a:
            w0.e1 r16 = new w0.e1
            r19 = r7
            r20 = r4
            r18 = r5
            r17 = r7
            r22 = r8
            r21 = r11
            r16.<init>(r17, r18, r19, r20, r21, r22)
            r10 = r16
            r4 = r21
            r15.t(r10)
        L162:
            oi.a r10 = (p308oi.a) r10
            r5 = 0
            java.lang.Object r0 = L0.d.b(r6, r0, r10, r15, r5)
            w0.p1 r0 = (p446w0.C6472p1) r0
            z0.C0 r5 = r0.f79584d
            r5.setValue(r4)
            java.lang.Long r4 = r0.d()
            if (r4 == 0) goto L205
            long r4 = r4.longValue()
            java.lang.Long r6 = r0.c()
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.Long r8 = java.lang.Long.valueOf(r4)
            if (r6 == 0) goto L18a
            long r4 = r6.longValue()
        L18a:
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r7.<init>(r8, r4)
            j8.x r4 = p200j8.z.e()
            j8.x r5 = p200j8.z.f()
            j8.x r6 = p200j8.z.d()
            j8.x r8 = p200j8.z.b()
            j8.x r9 = p200j8.z.c()
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.Object r11 = r7.getFirst()
            java.lang.Number r11 = (java.lang.Number) r11
            long r16 = r11.longValue()
            java.lang.String r11 = p200j8.z.a(r16)
            java.lang.Object r16 = r7.getSecond()
            java.lang.Number r16 = (java.lang.Number) r16
            long r16 = r16.longValue()
            r28 = r14
            java.lang.String r14 = p200j8.z.a(r16)
            r10.<init>(r11, r14)
            kotlin.Pair<java.lang.String, java.lang.String> r11 = r4.f60357d
            boolean r11 = r10.equals(r11)
            if (r11 == 0) goto L1d1
            goto L1ff
        L1d1:
            kotlin.Pair<java.lang.String, java.lang.String> r4 = r5.f60357d
            boolean r4 = r10.equals(r4)
            if (r4 == 0) goto L1db
            r4 = r5
            goto L1ff
        L1db:
            kotlin.Pair<java.lang.String, java.lang.String> r4 = r6.f60357d
            boolean r4 = r10.equals(r4)
            if (r4 == 0) goto L1e5
            r4 = r6
            goto L1ff
        L1e5:
            kotlin.Pair<java.lang.String, java.lang.String> r4 = r8.f60357d
            boolean r4 = r10.equals(r4)
            if (r4 == 0) goto L1ef
            r4 = r8
            goto L1ff
        L1ef:
            kotlin.Pair<java.lang.String, java.lang.String> r4 = r9.f60357d
            boolean r4 = r10.equals(r4)
            if (r4 == 0) goto L1f9
            r4 = r9
            goto L1ff
        L1f9:
            j8.x r4 = new j8.x
            r5 = 0
            r4.<init>(r7, r5)
        L1ff:
            r2.setValue(r4)
        L202:
            r5 = 0
            r10 = 3
            goto L208
        L205:
            r28 = r14
            goto L202
        L208:
            U.L r8 = U.O.a(r5, r15, r10)
            java.lang.Object r4 = r2.getValue()
            r5 = 1
            if (r4 == 0) goto L215
            r10 = r5
            goto L216
        L215:
            r10 = 0
        L216:
            k8.p0$b r4 = new k8.p0$b
            r4.<init>(r1, r2, r0, r8)
            r6 = 765833237(0x2da5b015, float:1.8836524E-11)
            H0.h r9 = H0.i.c(r6, r5, r4, r15)
            r4 = 174160912(0xa617c10, float:1.08566895E-32)
            r15.P(r4)
            boolean r4 = r15.O(r0)
            boolean r6 = r15.C(r3)
            r4 = r4 | r6
            java.lang.Object r6 = r15.A()
            if (r4 != 0) goto L239
            if (r6 != r12) goto L241
        L239:
            k8.n0 r6 = new k8.n0
            r6.<init>(r2, r0, r3)
            r15.t(r6)
        L241:
            r11 = r6
            oi.a r11 = (p308oi.a) r11
            r0 = 0
            r15.Y(r0)
            r0 = 174175817(0xa61b649, float:1.086764E-32)
            r15.P(r0)
            r0 = r13 & 7168(0x1c00, float:1.0045E-41)
            r4 = 2048(0x800, float:2.87E-42)
            if (r0 != r4) goto L256
            r0 = r5
            goto L257
        L256:
            r0 = 0
        L257:
            r4 = 57344(0xe000, float:8.0356E-41)
            r4 = r4 & r13
            r6 = 16384(0x4000, float:2.2959E-41)
            if (r4 != r6) goto L260
            goto L261
        L260:
            r5 = 0
        L261:
            r0 = r0 | r5
            boolean r4 = r15.C(r3)
            r0 = r0 | r4
            java.lang.Object r4 = r15.A()
            if (r0 != 0) goto L26f
            if (r4 != r12) goto L27f
        L26f:
            r4 = r2
            k8.o0 r2 = new k8.o0
            r7 = 0
            r5 = r27
            r6 = r3
            r3 = r26
            r2.<init>(r3, r4, r5, r6, r7)
            r15.t(r2)
            r4 = r2
        L27f:
            oi.a r4 = (p308oi.a) r4
            r0 = 0
            r15.Y(r0)
            r0 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r13
            r16 = r0 | 6
            r14 = r28
            r13 = r4
            r12 = r8
            p221k8.C5189g0.a(r9, r10, r11, r12, r13, r14, r15, r16)
            r6 = r14
        L292:
            z0.S0 r9 = r15.a0()
            if (r9 == 0) goto L2ab
            k8.i0 r0 = new k8.i0
            r2 = r24
            r3 = r25
            r4 = r26
            r5 = r27
            r7 = r30
            r8 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L2ab:
            return
    }

    public static final void c(p506z0.InterfaceC7000t0<java.lang.Boolean> r8, N8.q r9, p200j8.x r10, p308oi.l<? super p200j8.x, kotlin.Unit> r11, p308oi.a<kotlin.Unit> r12, p506z0.InterfaceC6988n r13, int r14) {
            r0 = 605590344(0x24189348, float:3.3084498E-17)
            z0.q r5 = r13.i(r0)
            r13 = r14 & 6
            if (r13 != 0) goto L16
            boolean r13 = r5.O(r8)
            if (r13 == 0) goto L13
            r13 = 4
            goto L14
        L13:
            r13 = 2
        L14:
            r13 = r13 | r14
            goto L17
        L16:
            r13 = r14
        L17:
            r0 = r14 & 48
            if (r0 != 0) goto L27
            boolean r0 = r5.C(r9)
            if (r0 == 0) goto L24
            r0 = 32
            goto L26
        L24:
            r0 = 16
        L26:
            r13 = r13 | r0
        L27:
            r0 = r14 & 384(0x180, float:5.38E-43)
            if (r0 != 0) goto L37
            boolean r0 = r5.O(r10)
            if (r0 == 0) goto L34
            r0 = 256(0x100, float:3.59E-43)
            goto L36
        L34:
            r0 = 128(0x80, float:1.8E-43)
        L36:
            r13 = r13 | r0
        L37:
            r0 = r14 & 3072(0xc00, float:4.305E-42)
            if (r0 != 0) goto L47
            boolean r0 = r5.C(r11)
            if (r0 == 0) goto L44
            r0 = 2048(0x800, float:2.87E-42)
            goto L46
        L44:
            r0 = 1024(0x400, float:1.435E-42)
        L46:
            r13 = r13 | r0
        L47:
            r0 = r14 & 24576(0x6000, float:3.4438E-41)
            r1 = 16384(0x4000, float:2.2959E-41)
            if (r0 != 0) goto L58
            boolean r0 = r5.C(r12)
            if (r0 == 0) goto L55
            r0 = r1
            goto L57
        L55:
            r0 = 8192(0x2000, float:1.148E-41)
        L57:
            r13 = r13 | r0
        L58:
            r0 = r13 & 9363(0x2493, float:1.312E-41)
            r2 = 9362(0x2492, float:1.3119E-41)
            if (r0 != r2) goto L69
            boolean r0 = r5.j()
            if (r0 != 0) goto L65
            goto L69
        L65:
            r5.I()
            goto La7
        L69:
            r0 = 754879732(0x2cfe8cf4, float:7.234763E-12)
            r5.P(r0)
            r0 = 57344(0xe000, float:8.0356E-41)
            r13 = r13 & r0
            r0 = 0
            r2 = 1
            if (r13 != r1) goto L79
            r13 = r2
            goto L7a
        L79:
            r13 = r0
        L7a:
            java.lang.Object r1 = r5.A()
            if (r13 != 0) goto L84
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r13) goto L8e
        L84:
            Fj.m r1 = new Fj.m
            r13 = 13
            r1.<init>(r12, r13)
            r5.t(r1)
        L8e:
            oi.a r1 = (p308oi.a) r1
            r5.Y(r0)
            k8.p0$d r13 = new k8.p0$d
            r13.<init>(r10, r9, r11, r8)
            r0 = -648831614(0xffffffffd9539d82, float:-3.722775E15)
            H0.h r4 = H0.i.c(r0, r2, r13, r5)
            r2 = 0
            r3 = 0
            r6 = 3072(0xc00, float:4.305E-42)
            r7 = 6
            p446w0.C6442l.d(r1, r2, r3, r4, r5, r6, r7)
        La7:
            z0.S0 r13 = r5.a0()
            if (r13 == 0) goto Lba
            k8.m0 r0 = new k8.m0
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r13.f85921d = r0
        Lba:
            return
    }

    public static final void d(p506z0.InterfaceC7000t0<java.lang.Boolean> r26, java.lang.String r27, boolean r28, p308oi.l<? super p200j8.x, kotlin.Unit> r29, p200j8.x r30, p506z0.InterfaceC6988n r31, int r32) {
            r0 = r26
            r7 = r27
            r3 = r29
            r2 = r30
            r8 = r32
            java.lang.String r4 = "showSheet"
            kotlin.jvm.internal.l.g(r0, r4)
            java.lang.String r4 = "filterLabel"
            kotlin.jvm.internal.l.g(r7, r4)
            java.lang.String r4 = "onUpdateSelection"
            kotlin.jvm.internal.l.g(r3, r4)
            r4 = 15756022(0xf06af6, float:2.207889E-38)
            r5 = r31
            z0.q r5 = r5.i(r4)
            r4 = r8 & 6
            if (r4 != 0) goto L31
            boolean r4 = r5.O(r0)
            if (r4 == 0) goto L2e
            r4 = 4
            goto L2f
        L2e:
            r4 = 2
        L2f:
            r4 = r4 | r8
            goto L32
        L31:
            r4 = r8
        L32:
            r10 = r8 & 48
            if (r10 != 0) goto L42
            boolean r10 = r5.O(r7)
            if (r10 == 0) goto L3f
            r10 = 32
            goto L41
        L3f:
            r10 = 16
        L41:
            r4 = r4 | r10
        L42:
            r10 = r8 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L55
            r10 = r28
            boolean r11 = r5.c(r10)
            if (r11 == 0) goto L51
            r11 = 256(0x100, float:3.59E-43)
            goto L53
        L51:
            r11 = 128(0x80, float:1.8E-43)
        L53:
            r4 = r4 | r11
            goto L57
        L55:
            r10 = r28
        L57:
            r11 = r8 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L67
            boolean r11 = r5.C(r3)
            if (r11 == 0) goto L64
            r11 = 2048(0x800, float:2.87E-42)
            goto L66
        L64:
            r11 = 1024(0x400, float:1.435E-42)
        L66:
            r4 = r4 | r11
        L67:
            r11 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L77
            boolean r11 = r5.O(r2)
            if (r11 == 0) goto L74
            r11 = 16384(0x4000, float:2.2959E-41)
            goto L76
        L74:
            r11 = 8192(0x2000, float:1.148E-41)
        L76:
            r4 = r4 | r11
        L77:
            r11 = r4 & 9363(0x2493, float:1.312E-41)
            r12 = 9362(0x2492, float:1.3119E-41)
            if (r11 != r12) goto L89
            boolean r11 = r5.j()
            if (r11 != 0) goto L84
            goto L89
        L84:
            r5.I()
            goto L1e1
        L89:
            z0.E1 r11 = Rb.n.f17014i
            java.lang.Object r11 = r5.y(r11)
            N8.q r11 = (N8.q) r11
            O0.i$a r12 = O0.i.a.f14365a
            java.lang.String r13 = "concert_hub_date_filter_chip"
            O0.i r24 = com.apple.android.music.utils.ExtensionsKt.b(r12, r13, r5)
            if (r2 == 0) goto L9e
            r25 = 1
            goto La0
        L9e:
            r25 = 0
        La0:
            float r13 = p446w0.G1.f78194a
            z0.E1 r13 = Rb.n.f17009d
            java.lang.Object r14 = r5.y(r13)
            bc.a r14 = (p036bc.a) r14
            long r14 = r14.l
            java.lang.Object r16 = r5.y(r13)
            r12 = r16
            bc.a r12 = (p036bc.a) r12
            long r9 = r12.l
            java.lang.Object r12 = r5.y(r13)
            bc.a r12 = (p036bc.a) r12
            long r1 = r12.f35623J
            java.lang.Object r12 = r5.y(r13)
            bc.a r12 = (p036bc.a) r12
            long r6 = r12.f35658p
            java.lang.Object r12 = r5.y(r13)
            bc.a r12 = (p036bc.a) r12
            long r12 = r12.f35667z
            r23 = 2428(0x97c, float:3.402E-42)
            r18 = r14
            r14 = 0
            r16 = r1
            r22 = r5
            r20 = r9
            r2 = r11
            r1 = 1
            r10 = r6
            w0.V3 r17 = p446w0.G1.a(r10, r12, r14, r16, r18, r20, r22, r23)
            z0.E1 r6 = Rb.n.f17011f
            java.lang.Object r6 = r5.y(r6)
            bc.f r6 = (p036bc.f) r6
            a0.g r6 = r6.f35686k
            r7 = -1698770895(0xffffffff9abed031, float:-7.891851E-23)
            r5.P(r7)
            r7 = r4 & 14
            r9 = 4
            if (r7 != r9) goto Lf8
            r12 = r1
            goto Lf9
        Lf8:
            r12 = 0
        Lf9:
            boolean r9 = r5.C(r2)
            r9 = r9 | r12
            java.lang.Object r10 = r5.A()
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            if (r9 != 0) goto L108
            if (r10 != r11) goto L111
        L108:
            Sa.a0 r10 = new Sa.a0
            r9 = 2
            r10.<init>(r0, r9, r2)
            r5.t(r10)
        L111:
            oi.a r10 = (p308oi.a) r10
            r9 = 0
            r5.Y(r9)
            k8.p0$e r9 = new k8.p0$e
            r12 = r27
            r9.<init>(r12)
            r13 = -1588273565(0xffffffffa154de63, float:-7.212272E-19)
            H0.h r9 = H0.i.c(r13, r1, r9, r5)
            int r13 = r4 << 6
            r14 = 57344(0xe000, float:8.0356E-41)
            r13 = r13 & r14
            r13 = r13 | 384(0x180, float:5.38E-43)
            r18 = 0
            r19 = 0
            r15 = 0
            r22 = 3680(0xe60, float:5.157E-42)
            r14 = r28
            r20 = r5
            r16 = r6
            r12 = r9
            r5 = r11
            r21 = r13
            r13 = r24
            r11 = r10
            r10 = r25
            p446w0.C6443l0.b(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r6 = r20
            java.lang.Object r9 = r0.getValue()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L1e0
            r9 = -1698737379(0xffffffff9abf531d, float:-7.9130025E-23)
            r6.P(r9)
            boolean r9 = r6.C(r2)
            java.lang.Object r10 = r6.A()
            if (r9 != 0) goto L166
            if (r10 != r5) goto L16f
        L166:
            Yb.a r10 = new Yb.a
            r9 = 4
            r10.<init>(r2, r9)
            r6.t(r10)
        L16f:
            oi.a r10 = (p308oi.a) r10
            r9 = 0
            r6.Y(r9)
            boolean r9 = Rb.I.a(r6)
            if (r9 == 0) goto L1c0
            r9 = -1120935708(0xffffffffbd2fe0e4, float:-0.04293908)
            r6.P(r9)
            r9 = -1698719228(0xffffffff9abf9a04, float:-7.9244574E-23)
            r6.P(r9)
            r9 = 4
            if (r7 != r9) goto L18c
            r12 = r1
            goto L18d
        L18c:
            r12 = 0
        L18d:
            boolean r1 = r6.O(r10)
            r1 = r1 | r12
            java.lang.Object r9 = r6.A()
            if (r1 != 0) goto L19d
            if (r9 != r5) goto L19b
            goto L19d
        L19b:
            r11 = 0
            goto L1a6
        L19d:
            k8.j0 r9 = new k8.j0
            r11 = 0
            r9.<init>(r0, r11, r10)
            r6.t(r9)
        L1a6:
            oi.a r9 = (p308oi.a) r9
            r6.Y(r11)
            int r1 = r4 >> 6
            r1 = r1 & 896(0x380, float:1.256E-42)
            r1 = r1 | r7
            r4 = r4 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r4
            r5 = r6
            r4 = r9
            r6 = r1
            r1 = r2
            r2 = r30
            c(r0, r1, r2, r3, r4, r5, r6)
            r5.Y(r11)
            goto L1e1
        L1c0:
            r1 = r2
            r5 = r6
            r0 = -1120554160(0xffffffffbd35b350, float:-0.04436046)
            r5.P(r0)
            int r0 = r4 >> 6
            r0 = r0 & 896(0x380, float:1.256E-42)
            r0 = r0 | r7
            r2 = r4 & 7168(0x1c00, float:1.0045E-41)
            r6 = r0 | r2
            r0 = r26
            r3 = r29
            r2 = r30
            r4 = r10
            a(r0, r1, r2, r3, r4, r5, r6)
            r9 = 0
            r5.Y(r9)
            goto L1e1
        L1e0:
            r5 = r6
        L1e1:
            z0.S0 r7 = r5.a0()
            if (r7 == 0) goto L1f9
            k8.k0 r0 = new k8.k0
            r1 = r26
            r2 = r27
            r3 = r28
            r4 = r29
            r5 = r30
            r6 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L1f9:
            return
    }
}
