package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final W8.c f63944a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p242la.l2 f63945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ float f63946b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ X.C2677d f63947c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ la.f2.b f63948d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ float f63949e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ O.v1 f63950f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.Relationship f63951g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ int f63952h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ int f63953j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f63954k;
        public final /* synthetic */ Rb.A l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ p242la.k2 f63955x;

        public a(p242la.l2 r1, float r2, X.C2677d r3, la.f2.b r4, float r5, O.v1 r6, com.apple.android.music.mediaapi.models.internals.Relationship r7, int r8, int r9, java.util.List r10, Rb.A r11, p242la.k2 r12) {
                r0 = this;
                r0.<init>()
                r0.f63945a = r1
                r0.f63946b = r2
                r0.f63947c = r3
                r0.f63948d = r4
                r0.f63949e = r5
                r0.f63950f = r6
                r0.f63951g = r7
                r0.f63952h = r8
                r0.f63953j = r9
                r0.f63954k = r10
                r0.l = r11
                r0.f63955x = r12
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r24, java.lang.Integer r25) {
                r23 = this;
                r0 = r23
                r14 = r24
                z0.n r14 = (p506z0.InterfaceC6988n) r14
                r1 = r25
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                r1 = r1 & 3
                r2 = 2
                if (r1 != r2) goto L1f
                boolean r1 = r14.j()
                if (r1 != 0) goto L1a
                goto L1f
            L1a:
                r14.I()
                goto Lc9
            L1f:
                O0.i$a r1 = O0.i.a.f14365a
                r2 = 1558508311(0x5ce4f317, float:5.155486E17)
                r14.P(r2)
                la.l2 r2 = r0.f63945a
                boolean r3 = r14.C(r2)
                java.lang.Object r4 = r14.A()
                z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
                if (r3 != 0) goto L37
                if (r4 != r5) goto L3f
            L37:
                la.c2 r4 = new la.c2
                r4.<init>(r2)
                r14.t(r4)
            L3f:
                oi.q r4 = (p308oi.q) r4
                r14.J()
                O0.i r1 = p252m1.O.a(r1, r4)
                O0.e$b r6 = O0.c.a.f14348j
                float r2 = r0.f63946b
                r3 = 11
                r4 = 0
                S.T0 r2 = S.O0.b(r4, r4, r2, r4, r3)
                r3 = 1558535252(0x5ce55c54, float:5.164743E17)
                r14.P(r3)
                com.apple.android.music.mediaapi.models.internals.Relationship r3 = r0.f63951g
                boolean r4 = r14.C(r3)
                int r7 = r0.f63952h
                boolean r8 = r14.e(r7)
                r4 = r4 | r8
                int r8 = r0.f63953j
                boolean r9 = r14.e(r8)
                r4 = r4 | r9
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r9 = r0.f63954k
                boolean r10 = r14.C(r9)
                r4 = r4 | r10
                java.lang.Object r10 = r14.A()
                if (r4 != 0) goto L7c
                if (r10 != r5) goto L84
            L7c:
                la.d2 r10 = new la.d2
                r10.<init>(r3, r7, r8, r9)
                r14.t(r10)
            L84:
                oi.l r10 = (p308oi.l) r10
                r14.J()
                la.e2 r15 = new la.e2
                int r3 = r0.f63952h
                int r4 = r0.f63953j
                com.apple.android.music.mediaapi.models.internals.Relationship r5 = r0.f63951g
                Rb.A r7 = r0.l
                la.k2 r8 = r0.f63955x
                r20 = r3
                r21 = r4
                r16 = r5
                r17 = r7
                r18 = r8
                r19 = r9
                r15.<init>(r16, r17, r18, r19, r20, r21)
                r3 = -263836380(0xfffffffff0462d24, float:-2.4533041E29)
                r4 = 1
                H0.h r13 = H0.i.c(r3, r4, r15, r14)
                r11 = 0
                r16 = 15120(0x3b10, float:2.1188E-41)
                X.d r3 = r0.f63947c
                r4 = r3
                la.f2$b r3 = r0.f63948d
                r5 = r4
                r4 = 0
                r7 = r5
                float r5 = r0.f63949e
                O.v1 r0 = r0.f63950f
                r8 = 0
                r9 = r10
                r10 = 0
                r12 = 0
                r15 = 1572864(0x180000, float:2.204052E-39)
                r22 = r7
                r7 = r0
                r0 = r22
                X.A.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            Lc9:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements X.InterfaceC2687n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f63956a;

        public b(float r1) {
                r0 = this;
                r0.<init>()
                r0.f63956a = r1
                return
        }

        @Override // X.InterfaceC2687n
        public final int a(W.W r1, int r2) {
                r0 = this;
                float r0 = r0.f63956a
                float r0 = r1.A1(r0)
                int r0 = (int) r0
                return r0
        }
    }

    static {
            W8.c r0 = W8.c.f24804a
            p242la.f2.f63944a = r0
            return
    }

    public static final void a(com.apple.android.music.mediaapi.models.Concert r11, O0.i r12, p506z0.InterfaceC6988n r13, int r14) {
            r0 = 1595022219(0x5f121b8b, float:1.0528161E19)
            z0.q r9 = r13.i(r0)
            boolean r13 = r9.C(r11)
            if (r13 == 0) goto Lf
            r13 = 4
            goto L10
        Lf:
            r13 = 2
        L10:
            r13 = r13 | r14
            boolean r0 = r9.O(r12)
            if (r0 == 0) goto L1a
            r0 = 32
            goto L1c
        L1a:
            r0 = 16
        L1c:
            r13 = r13 | r0
            r0 = r13 & 19
            r1 = 18
            if (r0 != r1) goto L30
            boolean r0 = r9.j()
            if (r0 != 0) goto L2a
            goto L30
        L2a:
            r9.I()
            r1 = r12
            goto Lb7
        L30:
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r0 = r9.y(r0)
            android.content.Context r0 = (android.content.Context) r0
            java.time.LocalDateTime r5 = r11.getStartLocalDateTime()
            if (r5 != 0) goto L4d
            z0.S0 r13 = r9.a0()
            if (r13 == 0) goto Lc5
            i0.b r0 = new i0.b
            r1 = 1
            r0.<init>(r14, r1, r11, r12)
            r13.f85921d = r0
            return
        L4d:
            java.time.ZoneId r1 = r11.getZoneId()
            if (r1 != 0) goto L61
            z0.S0 r13 = r9.a0()
            if (r13 == 0) goto Lc5
            la.Y1 r0 = new la.Y1
            r0.<init>(r11, r12, r14)
            r13.f85921d = r0
            return
        L61:
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r11.getVenue()
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r11.getArtist()
            r4 = 0
            if (r3 == 0) goto L81
            java.lang.String r6 = r3.getArtworkBGColor()
            if (r6 == 0) goto L81
            int r6 = com.apple.android.music.utils.F.o(r6)
            long r6 = F3.m.c(r6)
            V0.y r8 = new V0.y
            r8.<init>(r6)
            r7 = r8
            goto L82
        L81:
            r7 = r4
        L82:
            java.time.ZonedDateTime r6 = r5.atZone(r1)
            java.time.Instant r6 = r6.toInstant()
            java.util.Date r6 = java.util.Date.from(r6)
            r8 = r2
            java.lang.String r2 = com.google.android.gms.internal.measurement.C4609h0.f(r11)
            if (r8 == 0) goto L9a
            java.lang.String r8 = r8.getTitle()
            goto L9b
        L9a:
            r8 = r4
        L9b:
            kotlin.jvm.internal.l.d(r6)
            java.lang.String r0 = com.apple.android.music.utils.J.t(r0, r6, r1)
            if (r3 == 0) goto La8
            java.lang.String r4 = r3.getImageUrl()
        La8:
            r6 = r4
            r3 = r8
            int r8 = com.apple.android.music.utils.C4170q0.c(r11)
            int r13 = r13 >> 3
            r10 = r13 & 14
            r1 = r12
            r4 = r0
            b(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
        Lb7:
            z0.S0 r12 = r9.a0()
            if (r12 == 0) goto Lc5
            O9.l r13 = new O9.l
            r0 = 1
            r13.<init>(r14, r0, r11, r1)
            r12.f85921d = r13
        Lc5:
            return
    }

    public static final void b(O0.i r40, java.lang.String r41, java.lang.String r42, java.lang.String r43, java.time.LocalDateTime r44, java.lang.String r45, V0.C2558y r46, int r47, p506z0.InterfaceC6988n r48, int r49) {
            r1 = r40
            r2 = r41
            r0 = r42
            r3 = r43
            r4 = r49
            r5 = -54808104(0xfffffffffcbbb1d8, float:-7.796533E36)
            r6 = r48
            z0.q r10 = r6.i(r5)
            r5 = r4 & 6
            if (r5 != 0) goto L22
            boolean r5 = r10.O(r1)
            if (r5 == 0) goto L1f
            r5 = 4
            goto L20
        L1f:
            r5 = 2
        L20:
            r5 = r5 | r4
            goto L23
        L22:
            r5 = r4
        L23:
            r6 = r4 & 48
            if (r6 != 0) goto L33
            boolean r6 = r10.O(r2)
            if (r6 == 0) goto L30
            r6 = 32
            goto L32
        L30:
            r6 = 16
        L32:
            r5 = r5 | r6
        L33:
            r6 = r4 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L43
            boolean r6 = r10.O(r0)
            if (r6 == 0) goto L40
            r6 = 256(0x100, float:3.59E-43)
            goto L42
        L40:
            r6 = 128(0x80, float:1.8E-43)
        L42:
            r5 = r5 | r6
        L43:
            r6 = r4 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L53
            boolean r6 = r10.O(r3)
            if (r6 == 0) goto L50
            r6 = 2048(0x800, float:2.87E-42)
            goto L52
        L50:
            r6 = 1024(0x400, float:1.435E-42)
        L52:
            r5 = r5 | r6
        L53:
            r6 = r4 & 24576(0x6000, float:3.4438E-41)
            if (r6 != 0) goto L66
            r6 = r44
            boolean r7 = r10.C(r6)
            if (r7 == 0) goto L62
            r7 = 16384(0x4000, float:2.2959E-41)
            goto L64
        L62:
            r7 = 8192(0x2000, float:1.148E-41)
        L64:
            r5 = r5 | r7
            goto L68
        L66:
            r6 = r44
        L68:
            r7 = 196608(0x30000, float:2.75506E-40)
            r7 = r7 & r4
            if (r7 != 0) goto L7c
            r7 = r45
            boolean r8 = r10.O(r7)
            if (r8 == 0) goto L78
            r8 = 131072(0x20000, float:1.83671E-40)
            goto L7a
        L78:
            r8 = 65536(0x10000, float:9.1835E-41)
        L7a:
            r5 = r5 | r8
            goto L7e
        L7c:
            r7 = r45
        L7e:
            r8 = 1572864(0x180000, float:2.204052E-39)
            r8 = r8 & r4
            r13 = r46
            if (r8 != 0) goto L91
            boolean r8 = r10.O(r13)
            if (r8 == 0) goto L8e
            r8 = 1048576(0x100000, float:1.469368E-39)
            goto L90
        L8e:
            r8 = 524288(0x80000, float:7.34684E-40)
        L90:
            r5 = r5 | r8
        L91:
            r8 = 12582912(0xc00000, float:1.7632415E-38)
            r8 = r8 & r4
            if (r8 != 0) goto La7
            r8 = r47
            boolean r9 = r10.e(r8)
            if (r9 == 0) goto La1
            r9 = 8388608(0x800000, float:1.1754944E-38)
            goto La3
        La1:
            r9 = 4194304(0x400000, float:5.877472E-39)
        La3:
            r5 = r5 | r9
        La4:
            r27 = r5
            goto Laa
        La7:
            r8 = r47
            goto La4
        Laa:
            r5 = 4793491(0x492493, float:6.717112E-39)
            r5 = r27 & r5
            r9 = 4793490(0x492492, float:6.71711E-39)
            if (r5 != r9) goto Lc0
            boolean r5 = r10.j()
            if (r5 != 0) goto Lbb
            goto Lc0
        Lbb:
            r10.I()
            goto L300
        Lc0:
            z0.E1 r5 = Rb.n.f17010e
            java.lang.Object r9 = r10.y(r5)
            bc.g r9 = (p036bc.g) r9
            g8.a r9 = r9.f35717u
            z1.X r22 = r9.d(r10)
            java.lang.Object r5 = r10.y(r5)
            bc.g r5 = (p036bc.g) r5
            g8.a r5 = r5.w
            z1.X r28 = r5.d(r10)
            long r4 = Rb.C1872a.f(r10)
            r11 = 0
            r9 = 1
            long r29 = Rb.C1872a.g(r11, r10, r9)
            Sb.V$a r23 = Sb.V.a(r10)
            r11 = 1065353216(0x3f800000, float:1.0)
            O0.i r12 = S.C2062f1.e(r1, r11)
            O0.e$b r14 = O0.c.a.f14349k
            S.e$k r15 = S.C2057e.f18731a
            r9 = 48
            S.a1 r9 = S.Y0.a(r15, r14, r10, r9)
            long r14 = r10.f86140T
            int r14 = java.lang.Long.hashCode(r14)
            z0.J0 r15 = r10.T()
            O0.i r12 = O0.h.c(r12, r10)
            o1.g$a r16 = p291o1.InterfaceC5563g.f66765I
            r16.getClass()
            o1.E$a r8 = p291o1.InterfaceC5563g.a.f66767b
            r10.G()
            boolean r11 = r10.f86139S
            if (r11 == 0) goto L119
            r10.H(r8)
            goto L11c
        L119:
            r10.r()
        L11c:
            o1.g$a$c r11 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r9, r11, r10)
            o1.g$a$e r9 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r15, r9, r10)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            o1.g$a$b r15 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r10, r14, r15)
            o1.g$a$a r14 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r10, r14)
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r12, r0, r10)
            O0.i$a r12 = O0.i.a.f14365a
            z0.E1 r1 = Rb.n.f17008c
            java.lang.Object r1 = r10.y(r1)
            bc.l r1 = (p036bc.l) r1
            float r1 = r1.f35817b
            O0.i r1 = S.C2062f1.s(r12, r1)
            E1.M.c(r1, r10)
            O0.e r1 = O0.c.a.f14339a
            r3 = 0
            m1.a0 r1 = S.C2076l.d(r1, r3)
            r24 = r4
            long r3 = r10.f86140T
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r10.T()
            O0.i r5 = O0.h.c(r12, r10)
            r10.G()
            boolean r2 = r10.f86139S
            if (r2 == 0) goto L16e
            r10.H(r8)
            goto L171
        L16e:
            r10.r()
        L171:
            p506z0.H1.c(r1, r11, r10)
            p506z0.H1.c(r4, r9, r10)
            J3.C1366x.f(r3, r10, r15, r10, r14)
            p506z0.H1.c(r5, r0, r10)
            S.q r1 = S.C2086q.f18836a
            float r2 = p242la.I1.f63585a
            O0.i r2 = S.C2062f1.n(r12, r2)
            r18 = r10
            a0.g r10 = p003a0.h.f28635a
            int r3 = r27 >> 12
            r3 = r3 & 112(0x70, float:1.57E-43)
            r3 = r3 | 3078(0xc06, float:4.313E-42)
            int r4 = r27 << 3
            r5 = 29360128(0x1c00000, float:7.052966E-38)
            r4 = r4 & r5
            r19 = r3 | r4
            int r3 = r27 >> 21
            r20 = r3 & 14
            r3 = r15
            r15 = 0
            r17 = 0
            r4 = r8
            r8 = 0
            r5 = r9
            r9 = 1065353216(0x3f800000, float:1.0)
            r21 = r11
            r11 = 0
            r31 = r12
            r12 = 0
            r32 = r14
            r14 = 0
            r33 = r21
            r21 = 2916(0xb64, float:4.086E-42)
            r16 = r47
            r6 = r2
            r35 = r3
            r34 = r5
            r3 = r31
            r36 = r32
            r5 = r33
            r2 = 1
            Sb.G1.a(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            O0.e r6 = O0.c.a.f14347i
            O0.i r1 = r1.a(r3, r6)
            float r6 = p242la.I1.f63586b
            O0.i r6 = S.D0.b(r1, r6, r6)
            int r1 = r27 >> 9
            r7 = r1 & 112(0x70, float:1.57E-43)
            r11 = r7 | 3072(0xc00, float:4.305E-42)
            r12 = 0
            r9 = 1
            r7 = r44
            r10 = r18
            r8 = r23
            Sb.U.a(r6, r7, r8, r9, r10, r11, r12)
            r10.Y(r2)
            float r6 = p242la.I1.f63587c
            O0.i r6 = S.C2062f1.s(r3, r6)
            E1.M.c(r6, r10)
            r6 = 1065353216(0x3f800000, float:1.0)
            double r7 = (double) r6
            r11 = 0
            int r7 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r7 <= 0) goto L1f4
            goto L1f9
        L1f4:
            java.lang.String r7 = "invalid weight; must be greater than zero"
            T.a.a(r7)
        L1f9:
            S.x0 r7 = new S.x0
            r7.<init>(r6, r2)
            S.e$c r6 = S.C2057e.f18735e
            O0.e$a r8 = O0.c.a.f14350m
            r9 = 6
            S.z r6 = S.C2099x.a(r6, r8, r10, r9)
            long r11 = r10.f86140T
            int r8 = java.lang.Long.hashCode(r11)
            z0.J0 r11 = r10.T()
            O0.i r7 = O0.h.c(r7, r10)
            r10.G()
            boolean r12 = r10.f86139S
            if (r12 == 0) goto L220
            r10.H(r4)
            goto L223
        L220:
            r10.r()
        L223:
            p506z0.H1.c(r6, r5, r10)
            r5 = r34
            p506z0.H1.c(r11, r5, r10)
            r4 = r35
            r5 = r36
            J3.C1366x.f(r8, r10, r4, r10, r5)
            p506z0.H1.c(r7, r0, r10)
            r0 = -695801797(0xffffffffd686e83b, float:-7.416599E13)
            r10.P(r0)
            if (r41 == 0) goto L279
            int r0 = r27 >> 3
            r0 = r0 & 14
            r20 = 0
            r21 = 0
            r31 = r3
            r3 = 0
            r6 = 0
            r8 = 0
            r4 = r9
            r9 = 0
            r23 = r10
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 2
            r18 = 0
            r19 = 2
            r38 = r24
            r24 = r4
            r4 = r38
            r25 = 24960(0x6180, float:3.4976E-41)
            r32 = 0
            r26 = 110586(0x1affa, float:1.54964E-40)
            r2 = r41
            r37 = r31
            r31 = r24
            r24 = r0
            r0 = r32
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r10 = r23
            goto L27e
        L279:
            r37 = r3
            r31 = r9
            r0 = 0
        L27e:
            r10.Y(r0)
            r2 = -695792501(0xffffffffd6870c8b, float:-7.424397E13)
            r10.P(r2)
            if (r42 == 0) goto L2b6
            int r2 = r27 >> 6
            r24 = r2 & 14
            r20 = 0
            r21 = 0
            r3 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r23 = r10
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 2
            r18 = 0
            r19 = 1
            r25 = 24960(0x6180, float:3.4976E-41)
            r26 = 110586(0x1affa, float:1.54964E-40)
            r2 = r42
            r22 = r28
            r4 = r29
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r10 = r23
            goto L2ba
        L2b6:
            r22 = r28
            r4 = r29
        L2ba:
            r10.Y(r0)
            r2 = -695782709(0xffffffffd68732cb, float:-7.432611E13)
            r10.P(r2)
            if (r43 == 0) goto L2eb
            r24 = r1 & 14
            r20 = 0
            r21 = 0
            r3 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r23 = r10
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 2
            r18 = 0
            r19 = 1
            r25 = 24960(0x6180, float:3.4976E-41)
            r26 = 110586(0x1affa, float:1.54964E-40)
            r2 = r43
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r10 = r23
        L2eb:
            r10.Y(r0)
            r2 = 1
            r10.Y(r2)
            float r0 = p242la.I1.f63588d
            r3 = r37
            O0.i r0 = S.C2062f1.s(r3, r0)
            E1.M.c(r0, r10)
            r10.Y(r2)
        L300:
            z0.S0 r10 = r10.a0()
            if (r10 == 0) goto L31f
            la.b2 r0 = new la.b2
            r1 = r40
            r2 = r41
            r3 = r42
            r4 = r43
            r5 = r44
            r6 = r45
            r7 = r46
            r8 = r47
            r9 = r49
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r10.f85921d = r0
        L31f:
            return
    }

    public static final void c(com.apple.android.music.mediaapi.models.MediaEntity r17, O0.i r18, Rb.A r19, p308oi.l r20, p308oi.a r21, p506z0.InterfaceC6988n r22, int r23) {
            r1 = r17
            r3 = r19
            r4 = r20
            r6 = r23
            r0 = -1588635261(0xffffffffa14f5983, float:-7.0252796E-19)
            r2 = r22
            z0.q r14 = r2.i(r0)
            r0 = r6 & 6
            if (r0 != 0) goto L20
            boolean r0 = r14.C(r1)
            if (r0 == 0) goto L1d
            r0 = 4
            goto L1e
        L1d:
            r0 = 2
        L1e:
            r0 = r0 | r6
            goto L21
        L20:
            r0 = r6
        L21:
            r2 = r6 & 48
            if (r2 != 0) goto L34
            r2 = r18
            boolean r5 = r14.O(r2)
            if (r5 == 0) goto L30
            r5 = 32
            goto L32
        L30:
            r5 = 16
        L32:
            r0 = r0 | r5
            goto L36
        L34:
            r2 = r18
        L36:
            r5 = r6 & 384(0x180, float:5.38E-43)
            r7 = 0
            if (r5 != 0) goto L47
            boolean r5 = r14.O(r7)
            if (r5 == 0) goto L44
            r5 = 256(0x100, float:3.59E-43)
            goto L46
        L44:
            r5 = 128(0x80, float:1.8E-43)
        L46:
            r0 = r0 | r5
        L47:
            r5 = r6 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L57
            boolean r5 = r14.O(r3)
            if (r5 == 0) goto L54
            r5 = 2048(0x800, float:2.87E-42)
            goto L56
        L54:
            r5 = 1024(0x400, float:1.435E-42)
        L56:
            r0 = r0 | r5
        L57:
            r5 = r6 & 24576(0x6000, float:3.4438E-41)
            r8 = 16384(0x4000, float:2.2959E-41)
            if (r5 != 0) goto L68
            boolean r5 = r14.C(r4)
            if (r5 == 0) goto L65
            r5 = r8
            goto L67
        L65:
            r5 = 8192(0x2000, float:1.148E-41)
        L67:
            r0 = r0 | r5
        L68:
            r5 = 196608(0x30000, float:2.75506E-40)
            r5 = r5 & r6
            if (r5 != 0) goto L7c
            r5 = r21
            boolean r9 = r14.C(r5)
            if (r9 == 0) goto L78
            r9 = 131072(0x20000, float:1.83671E-40)
            goto L7a
        L78:
            r9 = 65536(0x10000, float:9.1835E-41)
        L7a:
            r0 = r0 | r9
            goto L7e
        L7c:
            r5 = r21
        L7e:
            r9 = 74899(0x12493, float:1.04956E-40)
            r9 = r9 & r0
            r10 = 74898(0x12492, float:1.04954E-40)
            if (r9 != r10) goto L93
            boolean r9 = r14.j()
            if (r9 != 0) goto L8e
            goto L93
        L8e:
            r14.I()
            goto L136
        L93:
            z0.E1 r9 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r9 = r14.y(r9)
            android.content.Context r9 = (android.content.Context) r9
            java.lang.String r1 = r17.getTitle()
            if (r1 != 0) goto Lb1
            z0.S0 r7 = r14.a0()
            if (r7 == 0) goto L14f
            la.P1 r0 = new la.P1
            r1 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
            return
        Lb1:
            r2 = r17
            boolean r5 = Rb.I.a(r14)
            java.lang.String r5 = p242la.B1.d(r9, r2, r7, r3, r5)
            java.lang.String r10 = p242la.B1.e(r9, r2, r3)
            java.lang.String r6 = r2.getArtworkBGColor()
            if (r6 == 0) goto Ld3
            int r6 = com.apple.android.music.utils.F.o(r6)
            long r6 = F3.m.c(r6)
            V0.y r9 = new V0.y
            r9.<init>(r6)
            r7 = r9
        Ld3:
            r6 = r0 & 14
            Sb.i5 r11 = p242la.B1.g(r2, r14, r6)
            java.lang.String r3 = r2.getImageUrl()
            float r6 = r2.getImageAspectRatio()
            r9 = r5
            boolean r5 = r2.isFavorite()
            r12 = r6
            boolean r6 = r2.isExplicit()
            r13 = r7
            int r7 = com.apple.android.music.utils.C4170q0.c(r2)
            r15 = 1836085206(0x6d706fd6, float:4.6507252E27)
            r14.P(r15)
            r15 = 57344(0xe000, float:8.0356E-41)
            r15 = r15 & r0
            r22 = r0
            r0 = 0
            if (r15 != r8) goto L101
            r8 = 1
            goto L102
        L101:
            r8 = r0
        L102:
            boolean r15 = r14.O(r11)
            r8 = r8 | r15
            boolean r15 = r14.C(r2)
            r8 = r8 | r15
            java.lang.Object r15 = r14.A()
            if (r8 != 0) goto L116
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r15 != r8) goto L11f
        L116:
            com.apple.android.music.player2.x r15 = new com.apple.android.music.player2.x
            r8 = 1
            r15.<init>(r4, r11, r2, r8)
            r14.t(r15)
        L11f:
            oi.a r15 = (p308oi.a) r15
            r14.Y(r0)
            r4 = r12
            r12 = r15
            r15 = r22 & 112(0x70, float:1.57E-43)
            int r0 = r22 >> 9
            r0 = r0 & 896(0x380, float:1.256E-42)
            r2 = r18
            r16 = r0
            r8 = r13
            r13 = r21
            Vb.C2587o.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        L136:
            z0.S0 r7 = r14.a0()
            if (r7 == 0) goto L14f
            la.X1 r0 = new la.X1
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L14f:
            return
    }

    public static final void d(com.apple.android.music.mediaapi.models.internals.Relationship r19, Rb.A r20, p308oi.p r21, p308oi.p r22, p308oi.l r23, p308oi.a r24, p506z0.InterfaceC6988n r25, int r26) {
            r3 = r21
            r4 = r22
            r0 = 2019061128(0x78586d88, float:1.7558714E34)
            r1 = r25
            z0.q r6 = r1.i(r0)
            r1 = r19
            boolean r0 = r6.C(r1)
            if (r0 == 0) goto L17
            r0 = 4
            goto L18
        L17:
            r0 = 2
        L18:
            r0 = r26 | r0
            r2 = r20
            boolean r5 = r6.O(r2)
            if (r5 == 0) goto L25
            r5 = 32
            goto L27
        L25:
            r5 = 16
        L27:
            r0 = r0 | r5
            boolean r5 = r6.C(r3)
            r7 = 256(0x100, float:3.59E-43)
            if (r5 == 0) goto L32
            r5 = r7
            goto L34
        L32:
            r5 = 128(0x80, float:1.8E-43)
        L34:
            r0 = r0 | r5
            boolean r5 = r6.C(r4)
            r8 = 2048(0x800, float:2.87E-42)
            if (r5 == 0) goto L3f
            r5 = r8
            goto L41
        L3f:
            r5 = 1024(0x400, float:1.435E-42)
        L41:
            r0 = r0 | r5
            r5 = r23
            boolean r9 = r6.C(r5)
            if (r9 == 0) goto L4d
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L4f
        L4d:
            r9 = 8192(0x2000, float:1.148E-41)
        L4f:
            r0 = r0 | r9
            r9 = r24
            boolean r10 = r6.C(r9)
            if (r10 == 0) goto L5b
            r10 = 131072(0x20000, float:1.83671E-40)
            goto L5d
        L5b:
            r10 = 65536(0x10000, float:9.1835E-41)
        L5d:
            r0 = r0 | r10
            r10 = 74899(0x12493, float:1.04956E-40)
            r10 = r10 & r0
            r11 = 74898(0x12492, float:1.04954E-40)
            if (r10 != r11) goto L75
            boolean r10 = r6.j()
            if (r10 != 0) goto L6e
            goto L75
        L6e:
            r6.I()
            r9 = r3
            r11 = r4
            goto L18b
        L75:
            com.apple.android.music.mediaapi.models.MediaEntity[] r10 = r1.getEntities()
            if (r10 != 0) goto L8c
            z0.S0 r8 = r6.a0()
            if (r8 == 0) goto L1a4
            la.U1 r0 = new la.U1
            r7 = r26
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
            return
        L8c:
            java.lang.Object r1 = p042bi.n.S(r10)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            if (r1 != 0) goto Lb0
            z0.S0 r8 = r6.a0()
            if (r8 == 0) goto L1a4
            la.V1 r0 = new la.V1
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r24
            r7 = r26
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
            return
        Lb0:
            r9 = r21
            r11 = r22
            r2 = -1966587689(0xffffffff8ac840d7, float:-1.928369E-32)
            r6.P(r2)
            boolean r2 = r6.O(r10)
            java.lang.Object r3 = r6.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != 0) goto Lc8
            if (r3 != r4) goto Lcf
        Lc8:
            java.util.List r3 = p042bi.n.m0(r10)
            r6.t(r3)
        Lcf:
            java.util.List r3 = (java.util.List) r3
            r10 = 0
            r6.Y(r10)
            z0.E1 r2 = p312p1.C5675o0.l
            java.lang.Object r2 = r6.y(r2)
            d1.a r2 = (p069d1.a) r2
            O0.i$a r12 = O0.i.a.f14365a
            r5 = -1966574858(0xffffffff8ac872f6, float:-1.9302543E-32)
            r6.P(r5)
            java.lang.Object r5 = r6.A()
            if (r5 != r4) goto Lef
            Q.l r5 = J3.C1344j.c(r6)
        Lef:
            r13 = r5
            Q.k r13 = (Q.k) r13
            r6.Y(r10)
            r5 = -1966580201(0xffffffff8ac85e17, float:-1.9294692E-32)
            r6.P(r5)
            boolean r5 = r6.C(r2)
            r14 = r0 & 7168(0x1c00, float:1.0045E-41)
            r15 = 1
            if (r14 != r8) goto L106
            r8 = r15
            goto L107
        L106:
            r8 = r10
        L107:
            r5 = r5 | r8
            boolean r8 = r6.C(r3)
            r5 = r5 | r8
            java.lang.Object r8 = r6.A()
            if (r5 != 0) goto L115
            if (r8 != r4) goto L11e
        L115:
            com.apple.android.music.player.K0 r8 = new com.apple.android.music.player.K0
            r5 = 1
            r8.<init>(r2, r11, r3, r5)
            r6.t(r8)
        L11e:
            r16 = r8
            oi.a r16 = (p308oi.a) r16
            r6.Y(r10)
            r2 = -1966582101(0xffffffff8ac856ab, float:-1.92919E-32)
            r6.P(r2)
            r2 = r0 & 896(0x380, float:1.256E-42)
            if (r2 != r7) goto L130
            goto L131
        L130:
            r15 = r10
        L131:
            boolean r2 = r6.C(r3)
            r2 = r2 | r15
            java.lang.Object r5 = r6.A()
            if (r2 != 0) goto L13e
            if (r5 != r4) goto L147
        L13e:
            L1.i r5 = new L1.i
            r2 = 6
            r5.<init>(r9, r2, r3)
            r6.t(r5)
        L147:
            r17 = r5
            oi.a r17 = (p308oi.a) r17
            r6.Y(r10)
            r14 = 0
            r15 = 0
            r18 = 444(0x1bc, float:6.22E-43)
            O0.i r2 = K.U.d(r12, r13, r14, r15, r16, r17, r18)
            boolean r3 = r1 instanceof com.apple.android.music.mediaapi.models.Concert
            if (r3 == 0) goto L169
            r0 = -834168774(0xffffffffce47983a, float:-8.371606E8)
            r6.P(r0)
            com.apple.android.music.mediaapi.models.Concert r1 = (com.apple.android.music.mediaapi.models.Concert) r1
            a(r1, r2, r6, r10)
            r6.Y(r10)
            goto L18b
        L169:
            r3 = -834099334(0xffffffffce48a77a, float:-8.4160474E8)
            r6.P(r3)
            int r3 = r0 << 6
            r3 = r3 & 7168(0x1c00, float:1.0045E-41)
            r3 = r3 | 384(0x180, float:5.38E-43)
            r4 = 57344(0xe000, float:8.0356E-41)
            r4 = r4 & r0
            r3 = r3 | r4
            r4 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r4
            r7 = r3 | r0
            r3 = r20
            r4 = r23
            r5 = r24
            c(r1, r2, r3, r4, r5, r6, r7)
            r6.Y(r10)
        L18b:
            z0.S0 r8 = r6.a0()
            if (r8 == 0) goto L1a4
            la.W1 r0 = new la.W1
            r1 = r19
            r2 = r20
            r5 = r23
            r6 = r24
            r7 = r26
            r3 = r9
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L1a4:
            return
    }

    public static final void e(p242la.k2 r34, p506z0.InterfaceC6988n r35, int r36) {
            r12 = r34
            r13 = r36
            java.lang.String r0 = "callbacks"
            kotlin.jvm.internal.l.g(r12, r0)
            r0 = -1399593107(0xffffffffac93e76d, float:-4.2036847E-12)
            r1 = r35
            z0.q r6 = r1.i(r0)
            boolean r0 = r6.C(r12)
            r1 = 2
            if (r0 == 0) goto L1b
            r0 = 4
            goto L1c
        L1b:
            r0 = r1
        L1c:
            r0 = r0 | r13
            r7 = 3
            r0 = r0 & r7
            if (r0 != r1) goto L2e
            boolean r0 = r6.j()
            if (r0 != 0) goto L28
            goto L2e
        L28:
            r6.I()
            r14 = r6
            goto L4a8
        L2e:
            java.lang.String r0 = "contents"
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r12.f64038a
            if (r1 == 0) goto L6c
            java.util.Map r2 = r1.getRelationships()
            if (r2 == 0) goto L6c
            java.lang.Object r2 = r2.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L6c
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r2.getEntities()
            if (r3 == 0) goto L4f
            java.lang.Object r3 = p042bi.n.S(r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            goto L50
        L4f:
            r3 = 0
        L50:
            if (r3 == 0) goto L53
            goto L54
        L53:
            r2 = 0
        L54:
            if (r2 == 0) goto L6c
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r2.getEntities()
            if (r3 == 0) goto L63
            java.lang.Object r3 = p042bi.n.S(r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            goto L64
        L63:
            r3 = 0
        L64:
            boolean r3 = Hj.d.c(r3)
            if (r3 == 0) goto L6c
            r10 = r2
            goto L6d
        L6c:
            r10 = 0
        L6d:
            r2 = -1857510722(0xffffffff9148a2be, float:-1.5827367E-28)
            r6.P(r2)
            com.apple.android.music.mediaapi.models.MediaEntity r11 = r12.f64039b
            boolean r2 = r6.O(r11)
            java.lang.Object r3 = r6.A()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != 0) goto L83
            if (r3 != r14) goto L9a
        L83:
            if (r11 == 0) goto L92
            java.util.Map r2 = r11.getRelationships()
            if (r2 == 0) goto L92
            java.lang.Object r0 = r2.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            goto L93
        L92:
            r0 = 0
        L93:
            java.util.List r3 = p242la.I.k(r0)
            r6.t(r3)
        L9a:
            r0 = r3
            java.util.List r0 = (java.util.List) r0
            r15 = 0
            r6.Y(r15)
            z0.E1 r8 = Rb.n.f17008c
            java.lang.Object r2 = r6.y(r8)
            bc.l r2 = (p036bc.l) r2
            float r2 = r2.f35817b
            if (r1 == 0) goto Lc3
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r1.getAttributes()
            if (r3 == 0) goto Lc3
            com.apple.android.music.mediaapi.models.internals.Title r3 = r3.getTitle()
            if (r3 == 0) goto Lc3
            java.lang.String r3 = r3.getStringForDisplay()
            if (r3 != 0) goto Lc0
            goto Lc3
        Lc0:
            r22 = r3
            goto Lc6
        Lc3:
            java.lang.String r3 = ""
            goto Lc0
        Lc6:
            r3 = -1857493490(0xffffffff9148e60e, float:-1.5848109E-28)
            r6.P(r3)
            boolean r3 = r6.O(r1)
            java.lang.Object r4 = r6.A()
            if (r3 != 0) goto Ld8
            if (r4 != r14) goto L106
        Ld8:
            Rb.A r4 = new Rb.A
            if (r1 == 0) goto Le7
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r1.getAttributes()
            if (r3 == 0) goto Le7
            java.lang.String r3 = r3.getKind()
            goto Le8
        Le7:
            r3 = 0
        Le8:
            if (r1 == 0) goto Lfb
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r1.getAttributes()
            if (r1 == 0) goto Lfb
            com.apple.android.music.mediaapi.models.internals.Display r1 = r1.getDisplay()
            if (r1 == 0) goto Lfb
            java.util.Map r1 = r1.getVariants()
            goto Lfc
        Lfb:
            r1 = 0
        Lfc:
            if (r1 != 0) goto L100
            bi.y r1 = p042bi.y.f36259a
        L100:
            r4.<init>(r3, r1)
            r6.t(r4)
        L106:
            r23 = r4
            Rb.A r23 = (Rb.A) r23
            r6.Y(r15)
            W8.e r1 = W8.e.f24820a
            r17 = r2
            W8.d r2 = W8.d.Swiping
            r1.getClass()
            W8.c r1 = p242la.f2.f63944a
            r3 = 0
            r5 = 3126(0xc36, float:4.38E-42)
            r4 = r6
            r6 = 4
            float r2 = W8.e.b(r1, r2, r3, r4, r5, r6)
            r6 = r4
            r3 = -1857478208(0xffffffff914921c0, float:-1.5866504E-28)
            r6.P(r3)
            boolean r3 = r0.isEmpty()
            O0.e$a r4 = O0.c.a.f14350m
            O0.i$a r5 = O0.i.a.f14365a
            r9 = 1
            if (r3 == 0) goto L1c0
            if (r10 == 0) goto L1ae
            O0.i r0 = S.C2062f1.s(r5, r2)
            S.e$l r1 = S.C2057e.f18733c
            S.z r1 = S.C2099x.a(r1, r4, r6, r15)
            long r2 = r6.f86140T
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r6.T()
            O0.i r0 = O0.h.c(r0, r6)
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            r6.G()
            boolean r7 = r6.f86139S
            if (r7 == 0) goto L15f
            r6.H(r4)
            goto L162
        L15f:
            r6.r()
        L162:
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
            r19 = 0
            r20 = 0
            r18 = 0
            r21 = 14
            r16 = r5
            O0.i r1 = S.O0.j(r16, r17, r18, r19, r20, r21)
            r4 = 0
            r5 = 0
            r3 = 0
            r7 = 221184(0x36000, float:3.09945E-40)
            r8 = 12
            r2 = r22
            Sb.Z3.a(r1, r2, r3, r4, r5, r6, r7, r8)
            a9.q r3 = r12.f64040c
            cb.b1 r4 = r12.f64041d
            U5.G r5 = r12.f64042e
            r7 = r6
            F7.m r6 = r12.f64043f
            r8 = 0
            r1 = r10
            r2 = r23
            d(r1, r2, r3, r4, r5, r6, r7, r8)
            r6 = r7
            r6.Y(r9)
        L1ae:
            r6.Y(r15)
            z0.S0 r0 = r6.a0()
            if (r0 == 0) goto L4b8
            com.apple.android.music.collection2.fragment.i r1 = new com.apple.android.music.collection2.fragment.i
            r2 = 1
            r1.<init>(r13, r2, r12)
            r0.f85921d = r1
            return
        L1c0:
            r16 = r11
            r3 = r17
            r17 = r22
            r11 = r23
            r6.Y(r15)
            java.lang.Object r18 = r6.y(r8)
            r9 = r18
            bc.l r9 = (p036bc.l) r9
            float r9 = r9.f35820e
            java.lang.Object r8 = r6.y(r8)
            bc.l r8 = (p036bc.l) r8
            bc.z r8 = r8.f35812D
            int r8 = r8.f35868a
            if (r10 == 0) goto L1e3
            r7 = 1
            goto L1e4
        L1e3:
            r7 = r15
        L1e4:
            int r15 = r0.size()
            float r15 = (float) r15
            r24 = r0
            float r0 = (float) r8
            float r15 = r15 / r0
            r0 = r10
            r25 = r11
            double r10 = (double) r15
            double r10 = java.lang.Math.ceil(r10)
            float r10 = (float) r10
            int r10 = (int) r10
            r11 = -1857438615(0xffffffff9149bc69, float:-1.5914163E-28)
            r6.P(r11)
            boolean r11 = r6.e(r7)
            boolean r15 = r6.e(r10)
            r11 = r11 | r15
            java.lang.Object r15 = r6.A()
            if (r11 != 0) goto L20e
            if (r15 != r14) goto L216
        L20e:
            la.Q1 r15 = new la.Q1
            r15.<init>(r7, r10)
            r6.t(r15)
        L216:
            oi.a r15 = (p308oi.a) r15
            r10 = 0
            r6.Y(r10)
            r11 = 6
            X.d r15 = X.X.b(r15, r10, r6, r11)
            z0.E1 r10 = p312p1.C5675o0.f67966h
            java.lang.Object r10 = r6.y(r10)
            O1.c r10 = (O1.c) r10
            int r11 = r10.x0(r3)
            r26 = r0
            float r0 = r10.A1(r2)
            int r0 = (int) r0
            int r10 = r10.x0(r9)
            int r10 = r10 + r0
            float r0 = (float) r10
            r10 = -1857420207(0xffffffff914a0451, float:-1.593632E-28)
            r6.P(r10)
            boolean r10 = r6.O(r15)
            boolean r20 = r6.d(r0)
            r10 = r10 | r20
            r20 = r3
            java.lang.Object r3 = r6.A()
            if (r10 != 0) goto L254
            if (r3 != r14) goto L25c
        L254:
            la.R1 r3 = new la.R1
            r3.<init>(r15, r0)
            r6.t(r3)
        L25c:
            r0 = r3
            oi.l r0 = (p308oi.l) r0
            r10 = 0
            r6.Y(r10)
            r3 = -1857417061(0xffffffff914a109b, float:-1.5940107E-28)
            r6.P(r3)
            boolean r3 = r6.d(r2)
            java.lang.Object r10 = r6.A()
            if (r3 != 0) goto L275
            if (r10 != r14) goto L27d
        L275:
            la.f2$b r10 = new la.f2$b
            r10.<init>(r2)
            r6.t(r10)
        L27d:
            la.f2$b r10 = (la.f2.b) r10
            r3 = 0
            r6.Y(r3)
            r3 = 54
            int r1 = W8.e.c(r1, r6, r3)
            if (r1 < 0) goto L28e
            r27 = r9
            goto L2a6
        L28e:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r27 = r9
            java.lang.String r9 = "pages should be greater than or equal to 0. You have used "
            r3.<init>(r9)
            r3.append(r1)
            r9 = 46
            r3.append(r9)
            java.lang.String r3 = r3.toString()
            R.d.a(r3)
        L2a6:
            X.O r3 = new X.O
            r3.<init>(r1)
            r1 = 28
            r9 = 0
            O.v1 r28 = Eg.b.c(r15, r3, r6, r9, r1)
            r1 = -1857385177(0xffffffff914a8d27, float:-1.5978486E-28)
            r6.P(r1)
            boolean r1 = r6.d(r2)
            boolean r3 = r6.e(r8)
            r1 = r1 | r3
            boolean r3 = r6.e(r7)
            r1 = r1 | r3
            java.lang.Object r3 = r6.A()
            if (r1 != 0) goto L2ce
            if (r3 != r14) goto L2d6
        L2ce:
            la.l2 r3 = new la.l2
            r3.<init>()
            r6.t(r3)
        L2d6:
            r9 = r3
            la.l2 r9 = (p242la.l2) r9
            r1 = -1857377308(0xffffffff914aabe4, float:-1.5987958E-28)
            r3 = 0
            java.lang.Object r1 = J3.C.d(r1, r6, r3)
            if (r1 != r14) goto L2f0
            Rb.A r1 = new Rb.A
            r18 = r7
            r3 = 3
            r7 = 0
            r1.<init>(r7, r3)
            r6.t(r1)
            goto L2f3
        L2f0:
            r18 = r7
            r7 = 0
        L2f3:
            Rb.A r1 = (Rb.A) r1
            r3 = 0
            r6.Y(r3)
            S.e$l r7 = S.C2057e.f18733c
            S.z r4 = S.C2099x.a(r7, r4, r6, r3)
            r7 = r1
            r3 = r2
            long r1 = r6.f86140T
            int r1 = java.lang.Long.hashCode(r1)
            z0.J0 r2 = r6.T()
            r21 = r1
            O0.i r1 = O0.h.c(r5, r6)
            o1.g$a r29 = p291o1.InterfaceC5563g.f66765I
            r29.getClass()
            r29 = r3
            o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
            r6.G()
            r30 = r7
            boolean r7 = r6.f86139S
            if (r7 == 0) goto L327
            r6.H(r3)
            goto L32a
        L327:
            r6.r()
        L32a:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r4, r7, r6)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r2, r4, r6)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r21)
            r21 = r8
            o1.g$a$b r8 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r6, r2, r8)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r6, r2)
            r31 = r9
            o1.g$a$d r9 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r9, r6)
            r1 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.C2062f1.e(r5, r1)
            O0.i r1 = Kf.f.g(r1)
            r32 = r10
            O0.e r10 = O0.c.a.f14339a
            r33 = r15
            r15 = 0
            m1.a0 r10 = S.C2076l.d(r10, r15)
            long r12 = r6.f86140T
            int r12 = java.lang.Long.hashCode(r12)
            z0.J0 r13 = r6.T()
            O0.i r1 = O0.h.c(r1, r6)
            r6.G()
            boolean r15 = r6.f86139S
            if (r15 == 0) goto L379
            r6.H(r3)
            goto L37c
        L379:
            r6.r()
        L37c:
            p506z0.H1.c(r10, r7, r6)
            p506z0.H1.c(r13, r4, r6)
            J3.C1366x.f(r12, r6, r8, r6, r2)
            p506z0.H1.c(r1, r9, r6)
            r1 = 1558451864(0x5ce41698, float:5.136091E17)
            r6.P(r1)
            if (r26 == 0) goto L3dc
            float r2 = r29 - r20
            r1 = 0
            r3 = 1
            O0.i r1 = S.C2062f1.t(r5, r1, r2, r3)
            r2 = 1558463454(0x5ce443de, float:5.1400732E17)
            r6.P(r2)
            boolean r2 = r6.e(r11)
            boolean r3 = r6.O(r0)
            r2 = r2 | r3
            java.lang.Object r3 = r6.A()
            if (r2 != 0) goto L3af
            if (r3 != r14) goto L3b7
        L3af:
            la.S1 r3 = new la.S1
            r3.<init>(r0, r11)
            r6.t(r3)
        L3b7:
            oi.l r3 = (p308oi.l) r3
            r10 = 0
            r6.Y(r10)
            O0.i r1 = S.D0.a(r1, r3)
            r4 = 0
            r2 = r5
            r5 = 0
            r3 = 0
            r7 = 221184(0x36000, float:3.09945E-40)
            r8 = 12
            r12 = r16
            r15 = r18
            r13 = r21
            r9 = r30
            r16 = r2
            r2 = r17
            r17 = r20
            Sb.Z3.a(r1, r2, r3, r4, r5, r6, r7, r8)
            goto L3e9
        L3dc:
            r12 = r16
            r15 = r18
            r17 = r20
            r13 = r21
            r9 = r30
            r10 = 0
            r16 = r5
        L3e9:
            r6.Y(r10)
            if (r12 == 0) goto L400
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r12.getAttributes()
            if (r1 == 0) goto L400
            com.apple.android.music.mediaapi.models.internals.Title r1 = r1.getTitle()
            if (r1 == 0) goto L400
            java.lang.String r7 = r1.getStringForDisplay()
            r2 = r7
            goto L401
        L400:
            r2 = 0
        L401:
            r1 = 1558474603(0x5ce46f6b, float:5.143904E17)
            r6.P(r1)
            if (r2 == 0) goto L46d
            int r1 = r24.size()
            r3 = 6
            if (r1 < r3) goto L412
            r10 = 1
            goto L413
        L412:
            r10 = 0
        L413:
            r18 = 0
            r20 = 0
            r3 = r17
            r17 = 0
            r21 = 11
            r19 = r3
            O0.i r1 = S.O0.j(r16, r17, r18, r19, r20, r21)
            r17 = r19
            r3 = 1558488539(0x5ce4a5db, float:5.1486924E17)
            r6.P(r3)
            boolean r3 = r6.O(r0)
            boolean r4 = r6.e(r15)
            r3 = r3 | r4
            boolean r4 = r6.e(r11)
            r3 = r3 | r4
            java.lang.Object r4 = r6.A()
            if (r3 != 0) goto L441
            if (r4 != r14) goto L449
        L441:
            la.T1 r4 = new la.T1
            r4.<init>(r0, r15, r11)
            r6.t(r4)
        L449:
            oi.l r4 = (p308oi.l) r4
            r3 = 0
            r6.Y(r3)
            O0.i r1 = S.D0.a(r1, r4)
            r12 = r34
            la.J r0 = r12.f64046i
            if (r10 == 0) goto L45d
            if (r0 == 0) goto L45d
            r4 = 1
            goto L45e
        L45d:
            r4 = 0
        L45e:
            if (r10 == 0) goto L462
            r5 = r0
            goto L463
        L462:
            r5 = 0
        L463:
            r8 = 12
            r3 = 0
            r7 = 0
            Sb.Z3.a(r1, r2, r3, r4, r5, r6, r7, r8)
        L46a:
            r14 = r6
            r3 = 0
            goto L470
        L46d:
            r12 = r34
            goto L46a
        L470:
            r14.Y(r3)
            r3 = 1
            r14.Y(r3)
            z0.E1 r0 = Rb.n.f17019o
            z0.P0 r0 = r0.b(r9)
            r1 = r0
            la.f2$a r0 = new la.f2$a
            r9 = r13
            r8 = r15
            r2 = r17
            r10 = r24
            r11 = r25
            r7 = r26
            r5 = r27
            r6 = r28
            r4 = r32
            r15 = r1
            r13 = r3
            r1 = r31
            r3 = r33
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r1 = -1791611613(0xffffffff95362d23, float:-3.6790214E-26)
            H0.h r0 = H0.i.c(r1, r13, r0, r14)
            r1 = 56
            p506z0.F.a(r15, r0, r14, r1)
            r14.Y(r13)
        L4a8:
            z0.S0 r0 = r14.a0()
            if (r0 == 0) goto L4b8
            com.apple.android.music.library3.O r1 = new com.apple.android.music.library3.O
            r2 = 1
            r13 = r36
            r1.<init>(r13, r2, r12)
            r0.f85921d = r1
        L4b8:
            return
    }

    public static final void f(java.util.List r17, int r18, int r19, java.lang.String r20, Z2.C2746c r21, p242la.K r22, p506z0.InterfaceC6988n r23, int r24) {
            r2 = r18
            r3 = r19
            r5 = r21
            r0 = 1099918492(0x418f6c9c, float:17.928032)
            r1 = r23
            z0.q r11 = r1.i(r0)
            r1 = r17
            boolean r0 = r11.C(r1)
            if (r0 == 0) goto L19
            r0 = 4
            goto L1a
        L19:
            r0 = 2
        L1a:
            r0 = r24 | r0
            boolean r4 = r11.e(r2)
            if (r4 == 0) goto L25
            r4 = 32
            goto L27
        L25:
            r4 = 16
        L27:
            r0 = r0 | r4
            boolean r4 = r11.e(r3)
            if (r4 == 0) goto L31
            r4 = 256(0x100, float:3.59E-43)
            goto L33
        L31:
            r4 = 128(0x80, float:1.8E-43)
        L33:
            r0 = r0 | r4
            r4 = r20
            boolean r6 = r11.O(r4)
            if (r6 == 0) goto L3f
            r6 = 2048(0x800, float:2.87E-42)
            goto L41
        L3f:
            r6 = 1024(0x400, float:1.435E-42)
        L41:
            r0 = r0 | r6
            boolean r6 = r11.C(r5)
            r13 = 16384(0x4000, float:2.2959E-41)
            if (r6 == 0) goto L4c
            r6 = r13
            goto L4e
        L4c:
            r6 = 8192(0x2000, float:1.148E-41)
        L4e:
            r0 = r0 | r6
            r6 = r22
            boolean r7 = r11.C(r6)
            if (r7 == 0) goto L5a
            r7 = 131072(0x20000, float:1.83671E-40)
            goto L5c
        L5a:
            r7 = 65536(0x10000, float:9.1835E-41)
        L5c:
            r0 = r0 | r7
            r7 = 74899(0x12493, float:1.04956E-40)
            r7 = r7 & r0
            r8 = 74898(0x12492, float:1.04954E-40)
            if (r7 != r8) goto L72
            boolean r7 = r11.j()
            if (r7 != 0) goto L6d
            goto L72
        L6d:
            r11.I()
            goto L156
        L72:
            int r7 = r2 + r3
            r14 = 1
            int r7 = r7 - r14
            int r8 = p042bi.o.s(r1)
            if (r7 <= r8) goto L7e
            r15 = r8
            goto L7f
        L7e:
            r15 = r7
        L7f:
            if (r2 <= r15) goto L91
            z0.S0 r8 = r11.a0()
            if (r8 == 0) goto L171
            Sb.T2 r0 = new Sb.T2
            r7 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
            return
        L91:
            r1 = r2
            r2 = r5
            O0.i$a r3 = O0.i.a.f14365a
            S.e$l r4 = S.C2057e.f18733c
            O0.e$a r5 = O0.c.a.f14350m
            r6 = 0
            S.z r4 = S.C2099x.a(r4, r5, r11, r6)
            long r7 = r11.f86140T
            int r5 = java.lang.Long.hashCode(r7)
            z0.J0 r7 = r11.T()
            O0.i r8 = O0.h.c(r3, r11)
            o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
            r9.getClass()
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            r11.G()
            boolean r10 = r11.f86139S
            if (r10 == 0) goto Lbe
            r11.H(r9)
            goto Lc1
        Lbe:
            r11.r()
        Lc1:
            o1.g$a$c r9 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r4, r9, r11)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r7, r4, r11)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r4, r5)
            o1.g$a$a r4 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r4)
            o1.g$a$d r4 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r4, r11)
            r4 = -58844672(0xfffffffffc7e1a00, float:-5.277483E36)
            r11.P(r4)
            if (r1 > r15) goto L14f
            r4 = r3
            r3 = r1
        Le8:
            z0.E1 r5 = Rb.n.f17013h
            java.lang.Object r5 = r11.y(r5)
            Zb.g r5 = (Zb.g) r5
            r7 = r5
            W8.d r5 = W8.d.Swiping
            if (r3 <= r1) goto Lf7
            r8 = r14
            goto Lf8
        Lf7:
            r8 = r6
        Lf8:
            r9 = -58833384(0xfffffffffc7e4618, float:-5.2810603E36)
            r11.P(r9)
            r9 = 57344(0xe000, float:8.0356E-41)
            r9 = r9 & r0
            if (r9 != r13) goto L106
            r9 = r14
            goto L107
        L106:
            r9 = r6
        L107:
            java.lang.Object r10 = r11.A()
            if (r9 != 0) goto L111
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r10 != r9) goto L119
        L111:
            la.Z1 r10 = new la.Z1
            r10.<init>(r2)
            r11.t(r10)
        L119:
            oi.q r10 = (p308oi.q) r10
            r11.Y(r6)
            int r9 = r0 << 6
            r12 = r9 & 896(0x380, float:1.256E-42)
            r16 = 100666374(0x6000c06, float:2.4082958E-35)
            r12 = r12 | r16
            r16 = 458752(0x70000, float:6.42848E-40)
            r16 = r9 & r16
            r12 = r12 | r16
            r16 = 29360128(0x1c00000, float:7.052966E-38)
            r9 = r9 & r16
            r12 = r12 | r9
            r9 = r6
            r6 = r8
            r8 = r10
            r10 = 0
            r2 = r4
            r1 = r7
            r13 = r9
            r4 = r17
            r7 = r20
            r9 = r22
            r1.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            if (r3 == r15) goto L150
            int r3 = r3 + 1
            r1 = r18
            r4 = r2
            r6 = r13
            r13 = 16384(0x4000, float:2.2959E-41)
            r2 = r21
            goto Le8
        L14f:
            r13 = r6
        L150:
            r11.Y(r13)
            r11.Y(r14)
        L156:
            z0.S0 r8 = r11.a0()
            if (r8 == 0) goto L171
            la.a2 r0 = new la.a2
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r22
            r7 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L171:
            return
    }
}
