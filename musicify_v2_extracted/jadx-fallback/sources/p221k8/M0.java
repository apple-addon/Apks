package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f62074a;

        public a(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f62074a = r1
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
                java.lang.String r1 = r1.f62074a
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.s<S.A, O1.f, p308oi.a<? extends kotlin.Unit>, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.Set<p200j8.A> f62075a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity[] f62076b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ N8.q f62077c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<java.util.Set<p200j8.A>, kotlin.Unit> f62078d;

        public b(N8.q r1, java.util.Set r2, p308oi.l r3, com.apple.android.music.mediaapi.models.MediaEntity[] r4) {
                r0 = this;
                r0.<init>()
                r0.f62075a = r2
                r0.f62076b = r4
                r0.f62077c = r1
                r0.f62078d = r3
                return
        }

        @Override // p308oi.s
        public final kotlin.Unit k(S.A r11, O1.f r12, p308oi.a<? extends kotlin.Unit> r13, p506z0.InterfaceC6988n r14, java.lang.Integer r15) {
                r10 = this;
                r0 = r11
                S.A r0 = (S.A) r0
                O1.f r12 = (O1.f) r12
                float r11 = r12.f14397a
                r5 = r13
                oi.a r5 = (p308oi.a) r5
                r7 = r14
                z0.n r7 = (p506z0.InterfaceC6988n) r7
                java.lang.Number r15 = (java.lang.Number) r15
                int r12 = r15.intValue()
                java.lang.String r13 = "$this$ModalBottomSheetDialog"
                kotlin.jvm.internal.l.g(r0, r13)
                java.lang.String r13 = "requestDismiss"
                kotlin.jvm.internal.l.g(r5, r13)
                r13 = r12 & 6
                if (r13 != 0) goto L2c
                boolean r13 = r7.O(r0)
                if (r13 == 0) goto L29
                r13 = 4
                goto L2a
            L29:
                r13 = 2
            L2a:
                r13 = r13 | r12
                goto L2d
            L2c:
                r13 = r12
            L2d:
                r14 = r12 & 48
                if (r14 != 0) goto L3d
                boolean r14 = r7.d(r11)
                if (r14 == 0) goto L3a
                r14 = 32
                goto L3c
            L3a:
                r14 = 16
            L3c:
                r13 = r13 | r14
            L3d:
                r12 = r12 & 384(0x180, float:5.38E-43)
                if (r12 != 0) goto L4d
                boolean r12 = r7.C(r5)
                if (r12 == 0) goto L4a
                r12 = 256(0x100, float:3.59E-43)
                goto L4c
            L4a:
                r12 = 128(0x80, float:1.8E-43)
            L4c:
                r13 = r13 | r12
            L4d:
                r12 = r13 & 1171(0x493, float:1.641E-42)
                r14 = 1170(0x492, float:1.64E-42)
                if (r12 != r14) goto L5e
                boolean r12 = r7.j()
                if (r12 != 0) goto L5a
                goto L5e
            L5a:
                r7.I()
                goto L7e
            L5e:
                O1.f r6 = new O1.f
                r6.<init>(r11)
                r11 = r13 & 14
                int r12 = r13 << 9
                r14 = 458752(0x70000, float:6.42848E-40)
                r12 = r12 & r14
                r11 = r11 | r12
                int r12 = r13 << 15
                r13 = 3670016(0x380000, float:5.142788E-39)
                r12 = r12 & r13
                r8 = r11 | r12
                com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r10.f62076b
                N8.q r3 = r10.f62077c
                java.util.Set<j8.A> r1 = r10.f62075a
                oi.l<java.util.Set<j8.A>, kotlin.Unit> r4 = r10.f62078d
                r9 = 0
                p221k8.M0.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            L7e:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<p200j8.A, kotlin.Unit> f62079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity[] f62080b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.util.Set<p200j8.A>> f62081c;

        public c(p308oi.l<? super p200j8.A, kotlin.Unit> r1, com.apple.android.music.mediaapi.models.MediaEntity[] r2, p506z0.InterfaceC7000t0<java.util.Set<p200j8.A>> r3) {
                r0 = this;
                r0.<init>()
                r0.f62079a = r1
                r0.f62080b = r2
                r0.f62081c = r3
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r2 = this;
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                r4 = r4 & 3
                r0 = 2
                if (r4 != r0) goto L18
                boolean r4 = r3.j()
                if (r4 != 0) goto L14
                goto L18
            L14:
                r3.I()
                goto L29
            L18:
                z0.t0<java.util.Set<j8.A>> r4 = r2.f62081c
                java.lang.Object r4 = r4.getValue()
                java.util.Set r4 = (java.util.Set) r4
                oi.l<j8.A, kotlin.Unit> r0 = r2.f62079a
                com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.f62080b
                r1 = 48
                p221k8.D0.a(r4, r0, r2, r3, r1)
            L29:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.Set<p200j8.A> f62082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity[] f62083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ N8.q f62084c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<java.util.Set<p200j8.A>, kotlin.Unit> f62085d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f62086e;

        public d(java.util.Set<p200j8.A> r1, com.apple.android.music.mediaapi.models.MediaEntity[] r2, N8.q r3, p308oi.l<? super java.util.Set<p200j8.A>, kotlin.Unit> r4, p308oi.a<kotlin.Unit> r5) {
                r0 = this;
                r0.<init>()
                r0.f62082a = r1
                r0.f62083b = r2
                r0.f62084c = r3
                r0.f62085d = r4
                r0.f62086e = r5
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r11, java.lang.Integer r12) {
                r10 = this;
                r7 = r11
                z0.n r7 = (p506z0.InterfaceC6988n) r7
                java.lang.Number r12 = (java.lang.Number) r12
                int r11 = r12.intValue()
                r11 = r11 & 3
                r12 = 2
                if (r11 != r12) goto L1a
                boolean r11 = r7.j()
                if (r11 != 0) goto L15
                goto L1a
            L15:
                r7.I()
                goto Lae
            L1a:
                O0.i$a r11 = O0.i.a.f14365a
                float r12 = p221k8.H0.f61981a
                float r0 = p221k8.H0.f61982b
                O0.i r12 = S.C2062f1.a(r11, r12, r0)
                z0.E1 r0 = Rb.n.f17009d
                java.lang.Object r0 = r7.y(r0)
                bc.a r0 = (p036bc.a) r0
                long r0 = r0.f35659q
                z0.E1 r2 = Rb.n.f17011f
                java.lang.Object r2 = r7.y(r2)
                bc.f r2 = (p036bc.f) r2
                a0.g r2 = r2.f35676a
                O0.i r12 = K.C1565w.b(r12, r0, r2)
                S.e$l r0 = S.C2057e.f18733c
                O0.e$a r1 = O0.c.a.f14350m
                r2 = 0
                S.z r0 = S.C2099x.a(r0, r1, r7, r2)
                long r1 = r7.m()
                int r1 = java.lang.Long.hashCode(r1)
                z0.J0 r2 = r7.q()
                O0.i r12 = O0.h.c(r12, r7)
                o1.g$a r3 = p291o1.InterfaceC5563g.f66765I
                r3.getClass()
                o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r4 = r7.k()
                if (r4 == 0) goto Lb1
                r7.G()
                boolean r4 = r7.g()
                if (r4 == 0) goto L6f
                r7.H(r3)
                goto L72
            L6f:
                r7.r()
            L72:
                o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r0, r3, r7)
                o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r2, r0, r7)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
                o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r7, r0, r1)
                o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r7, r0)
                o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r12, r0, r7)
                S.B r0 = S.B.f18549a
                float r12 = p014ac.c.f28974a
                O0.i r11 = S.C2062f1.f(r11, r12)
                E1.M.c(r11, r7)
                oi.a<kotlin.Unit> r5 = r10.f62086e
                r6 = 0
                java.util.Set<j8.A> r1 = r10.f62082a
                com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r10.f62083b
                N8.q r3 = r10.f62084c
                oi.l<java.util.Set<j8.A>, kotlin.Unit> r4 = r10.f62085d
                r8 = 6
                r9 = 32
                p221k8.M0.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
                r7.u()
            Lae:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
            Lb1:
                Nj.K.g()
                r10 = 0
                throw r10
        }
    }

    public static final void a(java.lang.String r31, boolean r32, java.util.Set<p200j8.A> r33, p308oi.l<? super java.util.Set<p200j8.A>, kotlin.Unit> r34, com.apple.android.music.mediaapi.models.MediaEntity[] r35, p308oi.a<kotlin.Unit> r36, p308oi.a<kotlin.Unit> r37, p506z0.InterfaceC6988n r38, int r39) {
            r1 = r31
            r3 = r33
            r5 = r34
            r4 = r35
            r0 = r36
            r6 = r37
            r10 = r39
            r7 = 3
            java.lang.String r8 = "filterLabel"
            kotlin.jvm.internal.l.g(r1, r8)
            java.lang.String r8 = "genreFilterState"
            kotlin.jvm.internal.l.g(r3, r8)
            java.lang.String r8 = "onUpdateSelection"
            kotlin.jvm.internal.l.g(r5, r8)
            java.lang.String r8 = "showGenresBottomSheet"
            kotlin.jvm.internal.l.g(r0, r8)
            java.lang.String r8 = "dismissGenresBottomSheet"
            kotlin.jvm.internal.l.g(r6, r8)
            r8 = 661233397(0x27699ef5, float:3.2421416E-15)
            r9 = r38
            z0.q r8 = r9.i(r8)
            r9 = r10 & 6
            if (r9 != 0) goto L40
            boolean r9 = r8.O(r1)
            if (r9 == 0) goto L3d
            r9 = 4
            goto L3e
        L3d:
            r9 = 2
        L3e:
            r9 = r9 | r10
            goto L41
        L40:
            r9 = r10
        L41:
            r11 = r10 & 48
            if (r11 != 0) goto L54
            r11 = r32
            boolean r12 = r8.c(r11)
            if (r12 == 0) goto L50
            r12 = 32
            goto L52
        L50:
            r12 = 16
        L52:
            r9 = r9 | r12
            goto L56
        L54:
            r11 = r32
        L56:
            r12 = r10 & 384(0x180, float:5.38E-43)
            if (r12 != 0) goto L66
            boolean r12 = r8.C(r3)
            if (r12 == 0) goto L63
            r12 = 256(0x100, float:3.59E-43)
            goto L65
        L63:
            r12 = 128(0x80, float:1.8E-43)
        L65:
            r9 = r9 | r12
        L66:
            r12 = r10 & 3072(0xc00, float:4.305E-42)
            if (r12 != 0) goto L76
            boolean r12 = r8.C(r5)
            if (r12 == 0) goto L73
            r12 = 2048(0x800, float:2.87E-42)
            goto L75
        L73:
            r12 = 1024(0x400, float:1.435E-42)
        L75:
            r9 = r9 | r12
        L76:
            r12 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L86
            boolean r12 = r8.C(r4)
            if (r12 == 0) goto L83
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L85
        L83:
            r12 = 8192(0x2000, float:1.148E-41)
        L85:
            r9 = r9 | r12
        L86:
            r12 = 196608(0x30000, float:2.75506E-40)
            r12 = r12 & r10
            if (r12 != 0) goto L97
            boolean r12 = r8.C(r0)
            if (r12 == 0) goto L94
            r12 = 131072(0x20000, float:1.83671E-40)
            goto L96
        L94:
            r12 = 65536(0x10000, float:9.1835E-41)
        L96:
            r9 = r9 | r12
        L97:
            r12 = 1572864(0x180000, float:2.204052E-39)
            r12 = r12 & r10
            if (r12 != 0) goto La8
            boolean r12 = r8.C(r6)
            if (r12 == 0) goto La5
            r12 = 1048576(0x100000, float:1.469368E-39)
            goto La7
        La5:
            r12 = 524288(0x80000, float:7.34684E-40)
        La7:
            r9 = r9 | r12
        La8:
            r12 = 599187(0x92493, float:8.3964E-40)
            r12 = r12 & r9
            r15 = 599186(0x92492, float:8.39638E-40)
            if (r12 != r15) goto Lbd
            boolean r12 = r8.j()
            if (r12 != 0) goto Lb8
            goto Lbd
        Lb8:
            r8.I()
            goto L236
        Lbd:
            z0.E1 r12 = Rb.n.f17014i
            java.lang.Object r12 = r8.y(r12)
            N8.q r12 = (N8.q) r12
            O0.i$a r15 = O0.i.a.f14365a
            java.lang.String r13 = "concert_hub_genre_filter_chip"
            O0.i r25 = com.apple.android.music.utils.ExtensionsKt.b(r15, r13, r8)
            r13 = r3
            java.util.Collection r13 = (java.util.Collection) r13
            boolean r13 = r13.isEmpty()
            r15 = 1
            r26 = r13 ^ 1
            float r13 = p446w0.G1.f78194a
            z0.E1 r13 = Rb.n.f17009d
            java.lang.Object r16 = r8.y(r13)
            r14 = r16
            bc.a r14 = (p036bc.a) r14
            long r2 = r14.l
            java.lang.Object r14 = r8.y(r13)
            bc.a r14 = (p036bc.a) r14
            r19 = r2
            long r2 = r14.l
            java.lang.Object r14 = r8.y(r13)
            bc.a r14 = (p036bc.a) r14
            r21 = r2
            long r2 = r14.f35623J
            java.lang.Object r14 = r8.y(r13)
            bc.a r14 = (p036bc.a) r14
            r23 = r2
            long r2 = r14.f35658p
            java.lang.Object r14 = r8.y(r13)
            bc.a r14 = (p036bc.a) r14
            r27 = r2
            long r2 = r14.f35616C
            java.lang.Object r13 = r8.y(r13)
            bc.a r13 = (p036bc.a) r13
            long r13 = r13.f35667z
            r17 = r23
            r16 = 1048576(0x100000, float:1.469368E-39)
            r24 = 2412(0x96c, float:3.38E-42)
            r29 = r2
            r2 = r15
            r15 = r29
            r23 = r8
            r8 = r12
            r11 = r27
            r3 = 131072(0x20000, float:1.83671E-40)
            w0.V3 r18 = p446w0.G1.a(r11, r13, r15, r17, r19, r21, r23, r24)
            r11 = r23
            z0.E1 r12 = Rb.n.f17011f
            java.lang.Object r12 = r11.y(r12)
            bc.f r12 = (p036bc.f) r12
            a0.g r12 = r12.f35686k
            r13 = 663290395(0x2789021b, float:3.802742E-15)
            r11.P(r13)
            r13 = 458752(0x70000, float:6.42848E-40)
            r13 = r13 & r9
            r14 = 0
            if (r13 != r3) goto L145
            r15 = r2
            goto L146
        L145:
            r15 = r14
        L146:
            boolean r3 = r11.C(r8)
            r3 = r3 | r15
            java.lang.Object r13 = r11.A()
            z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != 0) goto L155
            if (r13 != r15) goto L15d
        L155:
            Rb.F r13 = new Rb.F
            r13.<init>(r0, r7, r8)
            r11.t(r13)
        L15d:
            oi.a r13 = (p308oi.a) r13
            r11.Y(r14)
            k8.M0$a r3 = new k8.M0$a
            r3.<init>(r1)
            r24 = r7
            r7 = 47076706(0x2ce5562, float:3.0317987E-37)
            H0.h r3 = H0.i.c(r7, r2, r3, r11)
            int r7 = r9 << 9
            r28 = 57344(0xe000, float:8.0356E-41)
            r7 = r7 & r28
            r7 = r7 | 384(0x180, float:5.38E-43)
            r19 = 0
            r20 = 0
            r16 = 0
            r23 = 3680(0xe60, float:5.157E-42)
            r22 = r7
            r21 = r11
            r17 = r12
            r12 = r13
            r7 = r15
            r11 = r26
            r15 = r32
            r13 = r3
            r3 = r14
            r14 = r25
            p446w0.C6443l0.b(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            r11 = r21
            if (r4 == 0) goto L235
            r12 = 663325775(0x27898c4f, float:3.817726E-15)
            r11.P(r12)
            boolean r12 = r11.C(r8)
            java.lang.Object r13 = r11.A()
            if (r12 != 0) goto L1aa
            if (r13 != r7) goto L1b4
        L1aa:
            O4.u r13 = new O4.u
            r12 = 8
            r13.<init>(r8, r12)
            r11.t(r13)
        L1b4:
            oi.a r13 = (p308oi.a) r13
            r11.Y(r3)
            boolean r12 = Rb.I.a(r11)
            if (r12 == 0) goto L20c
            r12 = -911439760(0xffffffffc9ac8870, float:-1413390.0)
            r11.P(r12)
            r12 = 663345646(0x2789d9ee, float:3.826142E-15)
            r11.P(r12)
            r12 = 3670016(0x380000, float:5.142788E-39)
            r12 = r12 & r9
            r14 = 1048576(0x100000, float:1.469368E-39)
            if (r12 != r14) goto L1d4
            r15 = r2
            goto L1d5
        L1d4:
            r15 = r3
        L1d5:
            boolean r2 = r11.O(r13)
            r2 = r2 | r15
            java.lang.Object r12 = r11.A()
            if (r2 != 0) goto L1e2
            if (r12 != r7) goto L1eb
        L1e2:
            com.apple.android.music.library.fragments.N r12 = new com.apple.android.music.library.fragments.N
            r2 = 2
            r12.<init>(r6, r2, r13)
            r11.t(r12)
        L1eb:
            r7 = r12
            oi.a r7 = (p308oi.a) r7
            r11.Y(r3)
            int r2 = r9 >> 3
            r2 = r2 & 112(0x70, float:1.57E-43)
            int r12 = r9 >> 6
            r13 = r12 & 896(0x380, float:1.256E-42)
            r2 = r2 | r13
            r9 = r9 & 7168(0x1c00, float:1.0045E-41)
            r2 = r2 | r9
            r9 = r12 & r28
            r9 = r9 | r2
            r2 = r8
            r8 = r11
            r11 = r3
            r3 = r33
            d(r2, r3, r4, r5, r6, r7, r8, r9)
            r8.Y(r11)
            goto L236
        L20c:
            r2 = r8
            r8 = r11
            r11 = r3
            r3 = -910981921(0xffffffffc9b384df, float:-1470619.9)
            r8.P(r3)
            int r3 = r9 >> 3
            r3 = r3 & 112(0x70, float:1.57E-43)
            int r4 = r9 >> 6
            r5 = r4 & 896(0x380, float:1.256E-42)
            r3 = r3 | r5
            r5 = r9 & 7168(0x1c00, float:1.0045E-41)
            r3 = r3 | r5
            r4 = r4 & r28
            r9 = r3 | r4
            r3 = r33
            r5 = r34
            r4 = r35
            r6 = r37
            r7 = r13
            b(r2, r3, r4, r5, r6, r7, r8, r9)
            r8.Y(r11)
            goto L236
        L235:
            r8 = r11
        L236:
            z0.S0 r9 = r8.a0()
            if (r9 == 0) goto L250
            b0.l0 r0 = new b0.l0
            r2 = r32
            r3 = r33
            r4 = r34
            r5 = r35
            r6 = r36
            r7 = r37
            r8 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L250:
            return
    }

    public static final void b(N8.q r8, java.util.Set<p200j8.A> r9, com.apple.android.music.mediaapi.models.MediaEntity[] r10, p308oi.l<? super java.util.Set<p200j8.A>, kotlin.Unit> r11, p308oi.a<kotlin.Unit> r12, p308oi.a<kotlin.Unit> r13, p506z0.InterfaceC6988n r14, int r15) {
            r0 = -2125521739(0xffffffff814f1cb5, float:-3.8040492E-38)
            z0.q r6 = r14.i(r0)
            r14 = r15 & 6
            if (r14 != 0) goto L16
            boolean r14 = r6.C(r8)
            if (r14 == 0) goto L13
            r14 = 4
            goto L14
        L13:
            r14 = 2
        L14:
            r14 = r14 | r15
            goto L17
        L16:
            r14 = r15
        L17:
            r0 = r15 & 48
            if (r0 != 0) goto L27
            boolean r0 = r6.C(r9)
            if (r0 == 0) goto L24
            r0 = 32
            goto L26
        L24:
            r0 = 16
        L26:
            r14 = r14 | r0
        L27:
            r0 = r15 & 384(0x180, float:5.38E-43)
            if (r0 != 0) goto L37
            boolean r0 = r6.C(r10)
            if (r0 == 0) goto L34
            r0 = 256(0x100, float:3.59E-43)
            goto L36
        L34:
            r0 = 128(0x80, float:1.8E-43)
        L36:
            r14 = r14 | r0
        L37:
            r0 = r15 & 3072(0xc00, float:4.305E-42)
            if (r0 != 0) goto L47
            boolean r0 = r6.C(r11)
            if (r0 == 0) goto L44
            r0 = 2048(0x800, float:2.87E-42)
            goto L46
        L44:
            r0 = 1024(0x400, float:1.435E-42)
        L46:
            r14 = r14 | r0
        L47:
            r0 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r0 != 0) goto L57
            boolean r0 = r6.C(r12)
            if (r0 == 0) goto L54
            r0 = 16384(0x4000, float:2.2959E-41)
            goto L56
        L54:
            r0 = 8192(0x2000, float:1.148E-41)
        L56:
            r14 = r14 | r0
        L57:
            r0 = 196608(0x30000, float:2.75506E-40)
            r0 = r0 & r15
            if (r0 != 0) goto L68
            boolean r0 = r6.C(r13)
            if (r0 == 0) goto L65
            r0 = 131072(0x20000, float:1.83671E-40)
            goto L67
        L65:
            r0 = 65536(0x10000, float:9.1835E-41)
        L67:
            r14 = r14 | r0
        L68:
            r0 = 74899(0x12493, float:1.04956E-40)
            r0 = r0 & r14
            r1 = 74898(0x12492, float:1.04954E-40)
            if (r0 != r1) goto L7e
            boolean r0 = r6.j()
            if (r0 != 0) goto L78
            goto L7e
        L78:
            r6.I()
            r14 = r13
            r13 = r12
            goto L9e
        L7e:
            k8.M0$b r0 = new k8.M0$b
            r0.<init>(r8, r9, r11, r10)
            r1 = 1907511692(0x71b2518c, float:1.7659813E30)
            r2 = 1
            H0.h r5 = H0.i.c(r1, r2, r0, r6)
            int r14 = r14 >> 12
            r0 = r14 & 14
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            r14 = r14 & 112(0x70, float:1.57E-43)
            r7 = r0 | r14
            r3 = 0
            r1 = r12
            r2 = r13
            Ei.k0.c(r1, r2, r3, r5, r6, r7)
            r13 = r1
            r14 = r2
        L9e:
            z0.S0 r0 = r6.a0()
            if (r0 == 0) goto Laf
            r12 = r11
            r11 = r10
            r10 = r9
            r9 = r8
            k8.K0 r8 = new k8.K0
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            r0.f85921d = r8
        Laf:
            return
    }

    public static final void c(S.A r18, java.util.Set<p200j8.A> r19, com.apple.android.music.mediaapi.models.MediaEntity[] r20, N8.q r21, p308oi.l<? super java.util.Set<p200j8.A>, kotlin.Unit> r22, p308oi.a<kotlin.Unit> r23, O1.f r24, p506z0.InterfaceC6988n r25, int r26, int r27) {
            r3 = r20
            r4 = r21
            r5 = r22
            r6 = r23
            r8 = r26
            r0 = 1991079054(0x76ad748e, float:1.7590456E33)
            r1 = r25
            z0.q r14 = r1.i(r0)
            r0 = r8 & 48
            r2 = r19
            if (r0 != 0) goto L26
            boolean r0 = r14.C(r2)
            if (r0 == 0) goto L22
            r0 = 32
            goto L24
        L22:
            r0 = 16
        L24:
            r0 = r0 | r8
            goto L27
        L26:
            r0 = r8
        L27:
            r1 = r8 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L37
            boolean r1 = r14.C(r3)
            if (r1 == 0) goto L34
            r1 = 256(0x100, float:3.59E-43)
            goto L36
        L34:
            r1 = 128(0x80, float:1.8E-43)
        L36:
            r0 = r0 | r1
        L37:
            r1 = r8 & 3072(0xc00, float:4.305E-42)
            if (r1 != 0) goto L47
            boolean r1 = r14.C(r4)
            if (r1 == 0) goto L44
            r1 = 2048(0x800, float:2.87E-42)
            goto L46
        L44:
            r1 = 1024(0x400, float:1.435E-42)
        L46:
            r0 = r0 | r1
        L47:
            r1 = r8 & 24576(0x6000, float:3.4438E-41)
            r7 = 16384(0x4000, float:2.2959E-41)
            if (r1 != 0) goto L58
            boolean r1 = r14.C(r5)
            if (r1 == 0) goto L55
            r1 = r7
            goto L57
        L55:
            r1 = 8192(0x2000, float:1.148E-41)
        L57:
            r0 = r0 | r1
        L58:
            r1 = 196608(0x30000, float:2.75506E-40)
            r1 = r1 & r8
            if (r1 != 0) goto L69
            boolean r1 = r14.C(r6)
            if (r1 == 0) goto L66
            r1 = 131072(0x20000, float:1.83671E-40)
            goto L68
        L66:
            r1 = 65536(0x10000, float:9.1835E-41)
        L68:
            r0 = r0 | r1
        L69:
            r1 = r27 & 32
            r10 = 1572864(0x180000, float:2.204052E-39)
            if (r1 == 0) goto L73
            r0 = r0 | r10
        L70:
            r10 = r24
            goto L84
        L73:
            r10 = r10 & r8
            if (r10 != 0) goto L70
            r10 = r24
            boolean r11 = r14.O(r10)
            if (r11 == 0) goto L81
            r11 = 1048576(0x100000, float:1.469368E-39)
            goto L83
        L81:
            r11 = 524288(0x80000, float:7.34684E-40)
        L83:
            r0 = r0 | r11
        L84:
            r11 = 599185(0x92491, float:8.39637E-40)
            r11 = r11 & r0
            r12 = 599184(0x92490, float:8.39636E-40)
            if (r11 != r12) goto L9a
            boolean r11 = r14.j()
            if (r11 != 0) goto L94
            goto L9a
        L94:
            r14.I()
            r7 = r10
            goto L152
        L9a:
            if (r1 == 0) goto L9f
            r1 = 0
            r13 = r1
            goto La0
        L9f:
            r13 = r10
        La0:
            r1 = 1007483090(0x3c0cf8d2, float:0.008604245)
            r14.P(r1)
            java.lang.Object r1 = r14.A()
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r10) goto Lb5
            z0.C0 r1 = C4.f.h(r2)
            r14.t(r1)
        Lb5:
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            r11 = 0
            r12 = 1007485322(0x3c0d018a, float:0.008606324)
            java.lang.Object r12 = J3.C.d(r12, r14, r11)
            if (r12 != r10) goto Lca
            O.f1 r12 = new O.f1
            r15 = 2
            r12.<init>(r1, r15)
            r14.t(r12)
        Lca:
            oi.l r12 = (p308oi.l) r12
            r14.Y(r11)
            java.lang.Object r15 = r1.getValue()
            java.util.Set r15 = (java.util.Set) r15
            java.util.Collection r15 = (java.util.Collection) r15
            boolean r15 = r15.isEmpty()
            r11 = 1
            r15 = r15 ^ r11
            k8.M0$c r9 = new k8.M0$c
            r9.<init>(r12, r3, r1)
            r12 = 1073698720(0x3fff57a0, float:1.9948616)
            H0.h r9 = H0.i.c(r12, r11, r9, r14)
            r12 = 1007500473(0x3c0d3cb9, float:0.008620434)
            r14.P(r12)
            r12 = 57344(0xe000, float:8.0356E-41)
            r11 = r0 & r12
            if (r11 != r7) goto Lf8
            r7 = 1
            goto Lf9
        Lf8:
            r7 = 0
        Lf9:
            r11 = 458752(0x70000, float:6.42848E-40)
            r11 = r11 & r0
            r17 = r12
            r12 = 131072(0x20000, float:1.83671E-40)
            if (r11 != r12) goto L105
            r16 = 1
            goto L107
        L105:
            r16 = 0
        L107:
            r7 = r7 | r16
            boolean r11 = r14.C(r4)
            r7 = r7 | r11
            java.lang.Object r11 = r14.A()
            if (r7 != 0) goto L116
            if (r11 != r10) goto L11e
        L116:
            k8.L0 r11 = new k8.L0
            r11.<init>(r5, r6, r4, r1)
            r14.t(r11)
        L11e:
            oi.a r11 = (p308oi.a) r11
            r7 = 0
            r14.Y(r7)
            r7 = 1007513898(0x3c0d712a, float:0.008632937)
            r14.P(r7)
            boolean r7 = r14.C(r4)
            java.lang.Object r12 = r14.A()
            if (r7 != 0) goto L136
            if (r12 != r10) goto L13f
        L136:
            V.t r12 = new V.t
            r7 = 1
            r12.<init>(r4, r7, r1)
            r14.t(r12)
        L13f:
            oi.a r12 = (p308oi.a) r12
            r7 = 0
            r14.Y(r7)
            int r0 = r0 >> 6
            r0 = r0 & r17
            r0 = r0 | 6
            r10 = r11
            r11 = r15
            r15 = r0
            p221k8.G0.a(r9, r10, r11, r12, r13, r14, r15)
            r7 = r13
        L152:
            z0.S0 r10 = r14.a0()
            if (r10 == 0) goto L163
            k8.I0 r0 = new k8.I0
            r1 = r18
            r9 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r10.f85921d = r0
        L163:
            return
    }

    public static final void d(N8.q r19, java.util.Set<p200j8.A> r20, com.apple.android.music.mediaapi.models.MediaEntity[] r21, p308oi.l<? super java.util.Set<p200j8.A>, kotlin.Unit> r22, p308oi.a<kotlin.Unit> r23, p308oi.a<kotlin.Unit> r24, p506z0.InterfaceC6988n r25, int r26) {
            r6 = r24
            r7 = r26
            r0 = 1782032917(0x6a37aa15, float:5.5509154E25)
            r1 = r25
            z0.q r12 = r1.i(r0)
            r0 = r7 & 6
            r1 = r19
            if (r0 != 0) goto L1e
            boolean r0 = r12.C(r1)
            if (r0 == 0) goto L1b
            r0 = 4
            goto L1c
        L1b:
            r0 = 2
        L1c:
            r0 = r0 | r7
            goto L1f
        L1e:
            r0 = r7
        L1f:
            r2 = r7 & 48
            r14 = r20
            if (r2 != 0) goto L31
            boolean r2 = r12.C(r14)
            if (r2 == 0) goto L2e
            r2 = 32
            goto L30
        L2e:
            r2 = 16
        L30:
            r0 = r0 | r2
        L31:
            r2 = r7 & 384(0x180, float:5.38E-43)
            r15 = r21
            if (r2 != 0) goto L43
            boolean r2 = r12.C(r15)
            if (r2 == 0) goto L40
            r2 = 256(0x100, float:3.59E-43)
            goto L42
        L40:
            r2 = 128(0x80, float:1.8E-43)
        L42:
            r0 = r0 | r2
        L43:
            r2 = r7 & 3072(0xc00, float:4.305E-42)
            r4 = r22
            if (r2 != 0) goto L55
            boolean r2 = r12.C(r4)
            if (r2 == 0) goto L52
            r2 = 2048(0x800, float:2.87E-42)
            goto L54
        L52:
            r2 = 1024(0x400, float:1.435E-42)
        L54:
            r0 = r0 | r2
        L55:
            r2 = r7 & 24576(0x6000, float:3.4438E-41)
            r5 = r23
            if (r2 != 0) goto L67
            boolean r2 = r12.C(r5)
            if (r2 == 0) goto L64
            r2 = 16384(0x4000, float:2.2959E-41)
            goto L66
        L64:
            r2 = 8192(0x2000, float:1.148E-41)
        L66:
            r0 = r0 | r2
        L67:
            r2 = 196608(0x30000, float:2.75506E-40)
            r2 = r2 & r7
            r3 = 131072(0x20000, float:1.83671E-40)
            if (r2 != 0) goto L79
            boolean r2 = r12.C(r6)
            if (r2 == 0) goto L76
            r2 = r3
            goto L78
        L76:
            r2 = 65536(0x10000, float:9.1835E-41)
        L78:
            r0 = r0 | r2
        L79:
            r2 = 74899(0x12493, float:1.04956E-40)
            r2 = r2 & r0
            r8 = 74898(0x12492, float:1.04954E-40)
            if (r2 != r8) goto L8d
            boolean r2 = r12.j()
            if (r2 != 0) goto L89
            goto L8d
        L89:
            r12.I()
            goto Ld1
        L8d:
            r2 = -188062037(0xfffffffff4ca66ab, float:-1.282869E32)
            r12.P(r2)
            r2 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r2
            r2 = 0
            r8 = 1
            if (r0 != r3) goto L9c
            r0 = r8
            goto L9d
        L9c:
            r0 = r2
        L9d:
            java.lang.Object r3 = r12.A()
            if (r0 != 0) goto La7
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r0) goto Lb1
        La7:
            F7.n r3 = new F7.n
            r0 = 8
            r3.<init>(r6, r0)
            r12.t(r3)
        Lb1:
            oi.a r3 = (p308oi.a) r3
            r12.Y(r2)
            k8.M0$d r13 = new k8.M0$d
            r16 = r1
            r17 = r4
            r18 = r5
            r13.<init>(r14, r15, r16, r17, r18)
            r0 = -1320944945(0xffffffffb143facf, float:-2.8518803E-9)
            H0.h r11 = H0.i.c(r0, r8, r13, r12)
            r9 = 0
            r10 = 0
            r13 = 3072(0xc00, float:4.305E-42)
            r14 = 6
            r8 = r3
            p446w0.C6442l.d(r8, r9, r10, r11, r12, r13, r14)
        Ld1:
            z0.S0 r8 = r12.a0()
            if (r8 == 0) goto Le8
            k8.J0 r0 = new k8.J0
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        Le8:
            return
    }
}
