package J3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K implements J3.InterfaceC1326a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.InterfaceC0992j f7871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z3.M.b f7872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z3.M.d f7873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J3.K.a f7874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.util.SparseArray<J3.InterfaceC1328b.a> f7875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C3.C1004w<J3.InterfaceC1328b> f7876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.media3.exoplayer.c f7877g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C3.InterfaceC1001t f7878h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7879i;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final z3.M.b f7880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Uf.E<R3.InterfaceC1871v.b> f7881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Uf.m0 f7882c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public R3.InterfaceC1871v.b f7883d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public R3.InterfaceC1871v.b f7884e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public R3.InterfaceC1871v.b f7885f;

        public a(z3.M.b r1) {
                r0 = this;
                r0.<init>()
                r0.f7880a = r1
                Uf.E$b r1 = Uf.E.f22670b
                Uf.l0 r1 = Uf.l0.f22820e
                r0.f7881b = r1
                Uf.m0 r1 = Uf.m0.f22823g
                r0.f7882c = r1
                return
        }

        public static R3.InterfaceC1871v.b b(androidx.media3.exoplayer.c r10, Uf.E r11, R3.InterfaceC1871v.b r12, z3.M.b r13) {
                z3.M r0 = r10.getCurrentTimeline()
                int r1 = r10.getCurrentPeriodIndex()
                boolean r2 = r0.p()
                r3 = 0
                if (r2 == 0) goto L11
                r5 = r3
                goto L16
            L11:
                java.lang.Object r2 = r0.l(r1)
                r5 = r2
            L16:
                boolean r2 = r10.isPlayingAd()
                r4 = 0
                if (r2 != 0) goto L39
                boolean r2 = r0.p()
                if (r2 == 0) goto L24
                goto L39
            L24:
                z3.M$b r0 = r0.f(r1, r13, r4)
                long r1 = r10.getCurrentPosition()
                long r1 = C3.d0.N(r1)
                long r6 = r13.f86508e
                long r1 = r1 - r6
                int r13 = r0.b(r1)
            L37:
                r9 = r13
                goto L3b
            L39:
                r13 = -1
                goto L37
            L3b:
                r13 = r4
            L3c:
                int r0 = r11.size()
                if (r13 >= r0) goto L5f
                java.lang.Object r0 = r11.get(r13)
                r4 = r0
                R3.v$b r4 = (R3.InterfaceC1871v.b) r4
                boolean r6 = r10.isPlayingAd()
                int r7 = r10.getCurrentAdGroupIndex()
                int r8 = r10.getCurrentAdIndexInAdGroup()
                boolean r0 = c(r4, r5, r6, r7, r8, r9)
                if (r0 == 0) goto L5c
                return r4
            L5c:
                int r13 = r13 + 1
                goto L3c
            L5f:
                boolean r11 = r11.isEmpty()
                if (r11 == 0) goto L7b
                if (r12 == 0) goto L7b
                boolean r6 = r10.isPlayingAd()
                int r7 = r10.getCurrentAdGroupIndex()
                int r8 = r10.getCurrentAdIndexInAdGroup()
                r4 = r12
                boolean r10 = c(r4, r5, r6, r7, r8, r9)
                if (r10 == 0) goto L7b
                return r4
            L7b:
                return r3
        }

        public static boolean c(R3.InterfaceC1871v.b r1, java.lang.Object r2, boolean r3, int r4, int r5, int r6) {
                java.lang.Object r0 = r1.f16825a
                boolean r2 = r0.equals(r2)
                r0 = 0
                if (r2 != 0) goto La
                return r0
            La:
                int r2 = r1.f16826b
                if (r3 == 0) goto L14
                if (r2 != r4) goto L14
                int r4 = r1.f16827c
                if (r4 == r5) goto L1d
            L14:
                if (r3 != 0) goto L1f
                r3 = -1
                if (r2 != r3) goto L1f
                int r1 = r1.f16829e
                if (r1 != r6) goto L1f
            L1d:
                r1 = 1
                return r1
            L1f:
                return r0
        }

        public final void a(Uf.G.a<R3.InterfaceC1871v.b, p509z3.M> r3, R3.InterfaceC1871v.b r4, p509z3.M r5) {
                r2 = this;
                if (r4 != 0) goto L3
                goto L1d
            L3:
                java.lang.Object r0 = r4.f16825a
                int r0 = r5.b(r0)
                r1 = -1
                if (r0 == r1) goto L10
                r3.d(r4, r5)
                return
            L10:
                Uf.m0 r2 = r2.f7882c
                java.lang.Object r2 = r2.get(r4)
                z3.M r2 = (p509z3.M) r2
                if (r2 == 0) goto L1d
                r3.d(r4, r2)
            L1d:
                return
        }

        public final void d(p509z3.M r4) {
                r3 = this;
                Uf.G$a r0 = Uf.G.a()
                Uf.E<R3.v$b> r1 = r3.f7881b
                boolean r1 = r1.isEmpty()
                if (r1 == 0) goto L3a
                R3.v$b r1 = r3.f7884e
                r3.a(r0, r1, r4)
                R3.v$b r1 = r3.f7885f
                R3.v$b r2 = r3.f7884e
                boolean r1 = java.util.Objects.equals(r1, r2)
                if (r1 != 0) goto L20
                R3.v$b r1 = r3.f7885f
                r3.a(r0, r1, r4)
            L20:
                R3.v$b r1 = r3.f7883d
                R3.v$b r2 = r3.f7884e
                boolean r1 = java.util.Objects.equals(r1, r2)
                if (r1 != 0) goto L60
                R3.v$b r1 = r3.f7883d
                R3.v$b r2 = r3.f7885f
                boolean r1 = java.util.Objects.equals(r1, r2)
                if (r1 != 0) goto L60
                R3.v$b r1 = r3.f7883d
                r3.a(r0, r1, r4)
                goto L60
            L3a:
                r1 = 0
            L3b:
                Uf.E<R3.v$b> r2 = r3.f7881b
                int r2 = r2.size()
                if (r1 >= r2) goto L51
                Uf.E<R3.v$b> r2 = r3.f7881b
                java.lang.Object r2 = r2.get(r1)
                R3.v$b r2 = (R3.InterfaceC1871v.b) r2
                r3.a(r0, r2, r4)
                int r1 = r1 + 1
                goto L3b
            L51:
                Uf.E<R3.v$b> r1 = r3.f7881b
                R3.v$b r2 = r3.f7883d
                boolean r1 = r1.contains(r2)
                if (r1 != 0) goto L60
                R3.v$b r1 = r3.f7883d
                r3.a(r0, r1, r4)
            L60:
                r4 = 1
                Uf.m0 r4 = r0.a(r4)
                r3.f7882c = r4
                return
        }
    }

    public K(C3.InterfaceC0992j r2) {
            r1 = this;
            r1.<init>()
            r2.getClass()
            r1.f7871a = r2
            C3.w r2 = new C3.w
            int r0 = C3.d0.f1720a
            android.os.Looper r0 = android.os.Looper.myLooper()
            if (r0 == 0) goto L13
            goto L17
        L13:
            android.os.Looper r0 = android.os.Looper.getMainLooper()
        L17:
            java.lang.Thread r0 = r0.getThread()
            r2.<init>(r0)
            r1.f7876f = r2
            z3.M$b r2 = new z3.M$b
            r2.<init>()
            r1.f7872b = r2
            z3.M$d r0 = new z3.M$d
            r0.<init>()
            r1.f7873c = r0
            J3.K$a r0 = new J3.K$a
            r0.<init>(r2)
            r1.f7874d = r0
            android.util.SparseArray r2 = new android.util.SparseArray
            r2.<init>()
            r1.f7875e = r2
            return
    }

    @Override // J3.InterfaceC1326a
    public final void A(int r3, int r4, boolean r5) {
            r2 = this;
            J3.b$a r0 = r2.H()
            A.e r1 = new A.e
            r1.<init>(r0, r3, r4, r5)
            r3 = 1033(0x409, float:1.448E-42)
            r2.I(r0, r3, r1)
            return
    }

    @Override // J3.InterfaceC1326a
    public final void B(java.lang.Exception r3) {
            r2 = this;
            J3.b$a r3 = r2.H()
            J3.r r0 = new J3.r
            r0.<init>()
            r1 = 1029(0x405, float:1.442E-42)
            r2.I(r3, r1, r0)
            return
    }

    @Override // J3.InterfaceC1326a
    public final void C(int r8, long r9, long r11) {
            r7 = this;
            J3.b$a r1 = r7.H()
            J3.F r0 = new J3.F
            r2 = r8
            r3 = r9
            r5 = r11
            r0.<init>(r1, r2, r3, r5)
            r8 = 1011(0x3f3, float:1.417E-42)
            r7.I(r1, r8, r0)
            return
    }

    public final J3.InterfaceC1328b.a D() {
            r1 = this;
            J3.K$a r0 = r1.f7874d
            R3.v$b r0 = r0.f7883d
            J3.b$a r1 = r1.E(r0)
            return r1
    }

    public final J3.InterfaceC1328b.a E(R3.InterfaceC1871v.b r4) {
            r3 = this;
            androidx.media3.exoplayer.c r0 = r3.f7877g
            r0.getClass()
            r0 = 0
            if (r4 != 0) goto La
            r1 = r0
            goto L14
        La:
            J3.K$a r1 = r3.f7874d
            Uf.m0 r1 = r1.f7882c
            java.lang.Object r1 = r1.get(r4)
            z3.M r1 = (p509z3.M) r1
        L14:
            if (r4 == 0) goto L28
            if (r1 != 0) goto L19
            goto L28
        L19:
            java.lang.Object r0 = r4.f16825a
            z3.M$b r2 = r3.f7872b
            z3.M$b r0 = r1.g(r0, r2)
            int r0 = r0.f86506c
            J3.b$a r3 = r3.F(r1, r0, r4)
            return r3
        L28:
            androidx.media3.exoplayer.c r4 = r3.f7877g
            int r4 = r4.Z()
            androidx.media3.exoplayer.c r1 = r3.f7877g
            z3.M r1 = r1.getCurrentTimeline()
            int r2 = r1.o()
            if (r4 >= r2) goto L3b
            goto L3d
        L3b:
            z3.M$a r1 = p509z3.M.f86495a
        L3d:
            J3.b$a r3 = r3.F(r1, r4, r0)
            return r3
    }

    public final J3.InterfaceC1328b.a F(p509z3.M r17, int r18, R3.InterfaceC1871v.b r19) {
            r16 = this;
            r0 = r16
            r3 = r17
            r4 = r18
            boolean r1 = r3.p()
            if (r1 == 0) goto Lf
            r1 = 0
            r5 = r1
            goto L11
        Lf:
            r5 = r19
        L11:
            C3.j r1 = r0.f7871a
            long r1 = r1.elapsedRealtime()
            androidx.media3.exoplayer.c r6 = r0.f7877g
            z3.M r6 = r6.getCurrentTimeline()
            boolean r6 = r3.equals(r6)
            if (r6 == 0) goto L2d
            androidx.media3.exoplayer.c r6 = r0.f7877g
            int r6 = r6.Z()
            if (r4 != r6) goto L2d
            r6 = 1
            goto L2e
        L2d:
            r6 = 0
        L2e:
            r7 = 0
            if (r5 == 0) goto L56
            boolean r9 = r5.b()
            if (r9 == 0) goto L56
            if (r6 == 0) goto L54
            androidx.media3.exoplayer.c r6 = r0.f7877g
            int r6 = r6.getCurrentAdGroupIndex()
            int r9 = r5.f16826b
            if (r6 != r9) goto L54
            androidx.media3.exoplayer.c r6 = r0.f7877g
            int r6 = r6.getCurrentAdIndexInAdGroup()
            int r9 = r5.f16827c
            if (r6 != r9) goto L54
            androidx.media3.exoplayer.c r6 = r0.f7877g
            long r7 = r6.getCurrentPosition()
        L54:
            r6 = r7
            goto L73
        L56:
            if (r6 == 0) goto L5f
            androidx.media3.exoplayer.c r6 = r0.f7877g
            long r7 = r6.getContentPosition()
            goto L54
        L5f:
            boolean r6 = r3.p()
            if (r6 == 0) goto L66
            goto L54
        L66:
            z3.M$d r6 = r0.f7873c
            z3.M$d r6 = r3.m(r4, r6, r7)
            long r6 = r6.f86543m
            long r7 = C3.d0.e0(r6)
            goto L54
        L73:
            J3.K$a r8 = r0.f7874d
            R3.v$b r10 = r8.f7883d
            J3.b$a r8 = new J3.b$a
            androidx.media3.exoplayer.c r9 = r0.f7877g
            z3.M r9 = r9.getCurrentTimeline()
            androidx.media3.exoplayer.c r11 = r0.f7877g
            int r11 = r11.Z()
            androidx.media3.exoplayer.c r12 = r0.f7877g
            long r12 = r12.getCurrentPosition()
            androidx.media3.exoplayer.c r0 = r0.f7877g
            long r14 = r0.getTotalBufferedDuration()
            r0 = r8
            r8 = r9
            r9 = r11
            r11 = r12
            r13 = r14
            r0.<init>(r1, r3, r4, r5, r6, r8, r9, r10, r11, r13)
            return r0
    }

    public final J3.InterfaceC1328b.a G(int r2, R3.InterfaceC1871v.b r3) {
            r1 = this;
            androidx.media3.exoplayer.c r0 = r1.f7877g
            r0.getClass()
            if (r3 == 0) goto L1f
            J3.K$a r0 = r1.f7874d
            Uf.m0 r0 = r0.f7882c
            java.lang.Object r0 = r0.get(r3)
            z3.M r0 = (p509z3.M) r0
            if (r0 == 0) goto L18
            J3.b$a r1 = r1.E(r3)
            return r1
        L18:
            z3.M$a r0 = p509z3.M.f86495a
            J3.b$a r1 = r1.F(r0, r2, r3)
            return r1
        L1f:
            androidx.media3.exoplayer.c r3 = r1.f7877g
            z3.M r3 = r3.getCurrentTimeline()
            int r0 = r3.o()
            if (r2 >= r0) goto L2c
            goto L2e
        L2c:
            z3.M$a r3 = p509z3.M.f86495a
        L2e:
            r0 = 0
            J3.b$a r1 = r1.F(r3, r2, r0)
            return r1
    }

    public final J3.InterfaceC1328b.a H() {
            r1 = this;
            J3.K$a r0 = r1.f7874d
            R3.v$b r0 = r0.f7885f
            J3.b$a r1 = r1.E(r0)
            return r1
    }

    public final void I(J3.InterfaceC1328b.a r2, int r3, C3.C1004w.a<J3.InterfaceC1328b> r4) {
            r1 = this;
            android.util.SparseArray<J3.b$a> r0 = r1.f7875e
            r0.put(r3, r2)
            C3.w<J3.b> r1 = r1.f7876f
            r1.f(r3, r4)
            return
    }

    @Override // J3.InterfaceC1326a
    public final void a(I3.C1284e r3) {
            r2 = this;
            J3.K$a r0 = r2.f7874d
            R3.v$b r0 = r0.f7884e
            J3.b$a r0 = r2.E(r0)
            G8.r r1 = new G8.r
            r1.<init>(r0, r3)
            r3 = 1020(0x3fc, float:1.43E-42)
            r2.I(r0, r3, r1)
            return
    }

    @Override // J3.InterfaceC1326a
    public final void b(java.lang.String r3) {
            r2 = this;
            J3.b$a r0 = r2.H()
            F9.j r1 = new F9.j
            r1.<init>(r0, r3)
            r3 = 1019(0x3fb, float:1.428E-42)
            r2.I(r0, r3, r1)
            return
    }

    @Override // J3.InterfaceC1326a
    public final void c(androidx.media3.exoplayer.c r11, android.os.Looper r12) {
            r10 = this;
            androidx.media3.exoplayer.c r0 = r10.f7877g
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L13
            J3.K$a r0 = r10.f7874d
            Uf.E<R3.v$b> r0 = r0.f7881b
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L11
            goto L13
        L11:
            r0 = r2
            goto L14
        L13:
            r0 = r1
        L14:
            F3.m.y(r0)
            r11.getClass()
            r10.f7877g = r11
            C3.j r0 = r10.f7871a
            r3 = 0
            C3.S r0 = r0.createHandler(r12, r3)
            r10.f7878h = r0
            C3.w<J3.b> r0 = r10.f7876f
            J3.d r8 = new J3.d
            r8.<init>(r10, r11)
            r0.getClass()
            C3.j r7 = r10.f7871a
            if (r7 != 0) goto L34
            r1 = r2
        L34:
            F3.m.y(r1)
            C3.w r3 = new C3.w
            java.lang.Thread r6 = r12.getThread()
            boolean r9 = r0.f1827j
            java.util.concurrent.CopyOnWriteArraySet<C3.w$c<T>> r4 = r0.f1822e
            r5 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10.f7876f = r3
            return
    }

    @Override // J3.InterfaceC1326a
    public final void d(J3.O0 r1) {
            r0 = this;
            C3.w<J3.b> r0 = r0.f7876f
            r0.a(r1)
            return
    }

    @Override // J3.InterfaceC1326a
    public final void e() {
            r3 = this;
            boolean r0 = r3.f7879i
            if (r0 != 0) goto L14
            J3.b$a r0 = r3.D()
            r1 = 1
            r3.f7879i = r1
            I3.d r1 = new I3.d
            r1.<init>()
            r2 = -1
            r3.I(r0, r2, r1)
        L14:
            return
    }

    @Override // J3.InterfaceC1326a
    public final void f(java.lang.String r3) {
            r2 = this;
            J3.b$a r3 = r2.H()
            J3.H r0 = new J3.H
            r0.<init>()
            r1 = 1012(0x3f4, float:1.418E-42)
            r2.I(r3, r1, r0)
            return
    }

    @Override // J3.InterfaceC1326a
    public final void g(I3.C1284e r3) {
            r2 = this;
            J3.b$a r3 = r2.H()
            B3.b r0 = new B3.b
            r0.<init>()
            r1 = 1007(0x3ef, float:1.411E-42)
            r2.I(r3, r1, r0)
            return
    }

    @Override // J3.InterfaceC1326a
    public final void h(p509z3.r r3, I3.C1285f r4) {
            r2 = this;
            J3.b$a r0 = r2.H()
            Hd.b r1 = new Hd.b
            r1.<init>(r0, r3, r4)
            r3 = 1017(0x3f9, float:1.425E-42)
            r2.I(r0, r3, r1)
            return
    }

    @Override // R3.z
    public final void i(int r1, R3.InterfaceC1871v.b r2, R3.C1867q r3, R3.C1869t r4) {
            r0 = this;
            J3.b$a r1 = r0.G(r1, r2)
            I.B0 r2 = new I.B0
            r2.<init>()
            r3 = 1002(0x3ea, float:1.404E-42)
            r0.I(r1, r3, r2)
            return
    }

    @Override // R3.z
    public final void j(int r1, R3.InterfaceC1871v.b r2, R3.C1869t r3) {
            r0 = this;
            J3.b$a r1 = r0.G(r1, r2)
            G4.f r2 = new G4.f
            r2.<init>(r1, r3)
            r3 = 1005(0x3ed, float:1.408E-42)
            r0.I(r1, r3, r2)
            return
    }

    @Override // J3.InterfaceC1326a
    public final void k(Uf.l0 r3, R3.InterfaceC1871v.b r4) {
            r2 = this;
            androidx.media3.exoplayer.c r0 = r2.f7877g
            r0.getClass()
            J3.K$a r2 = r2.f7874d
            r2.getClass()
            Uf.E r1 = Uf.E.y(r3)
            r2.f7881b = r1
            boolean r1 = r3.isEmpty()
            if (r1 != 0) goto L24
            r1 = 0
            java.lang.Object r3 = r3.get(r1)
            R3.v$b r3 = (R3.InterfaceC1871v.b) r3
            r2.f7884e = r3
            r4.getClass()
            r2.f7885f = r4
        L24:
            R3.v$b r3 = r2.f7883d
            if (r3 != 0) goto L34
            Uf.E<R3.v$b> r3 = r2.f7881b
            R3.v$b r4 = r2.f7884e
            z3.M$b r1 = r2.f7880a
            R3.v$b r3 = J3.K.a.b(r0, r3, r4, r1)
            r2.f7883d = r3
        L34:
            z3.M r3 = r0.getCurrentTimeline()
            r2.d(r3)
            return
    }

    @Override // R3.z
    public final void l(int r1, R3.InterfaceC1871v.b r2, R3.C1869t r3) {
            r0 = this;
            J3.b$a r1 = r0.G(r1, r2)
            J3.u r2 = new J3.u
            r2.<init>(r1, r3)
            r3 = 1004(0x3ec, float:1.407E-42)
            r0.I(r1, r3, r2)
            return
    }

    @Override // R3.z
    public final void m(int r1, R3.InterfaceC1871v.b r2, R3.C1867q r3, R3.C1869t r4) {
            r0 = this;
            J3.b$a r1 = r0.G(r1, r2)
            Hd.a r2 = new Hd.a
            r2.<init>(r1, r3, r4)
            r3 = 1001(0x3e9, float:1.403E-42)
            r0.I(r1, r3, r2)
            return
    }

    @Override // J3.InterfaceC1326a
    public final void n(java.lang.Exception r3) {
            r2 = this;
            J3.b$a r3 = r2.H()
            J3.C r0 = new J3.C
            r0.<init>()
            r1 = 1014(0x3f6, float:1.421E-42)
            r2.I(r3, r1, r0)
            return
    }

    @Override // J3.InterfaceC1326a
    public final void o(long r3) {
            r2 = this;
            J3.b$a r0 = r2.H()
            J3.G r1 = new J3.G
            r1.<init>(r0, r3)
            r3 = 1010(0x3f2, float:1.415E-42)
            r2.I(r0, r3, r1)
            return
    }

    @Override // z3.F.c
    public final void onAudioAttributesChanged(p509z3.C7043f r3) {
            r2 = this;
            J3.b$a r3 = r2.H()
            I6.P r0 = new I6.P
            r0.<init>()
            r1 = 20
            r2.I(r3, r1, r0)
            return
    }

    @Override // J3.InterfaceC1326a
    public final void onAudioDecoderInitialized(java.lang.String r8, long r9, long r11) {
            r7 = this;
            J3.b$a r1 = r7.H()
            F9.h r0 = new F9.h
            r2 = r8
            r5 = r9
            r3 = r11
            r0.<init>(r1, r2, r3, r5)
            r8 = 1008(0x3f0, float:1.413E-42)
            r7.I(r1, r8, r0)
            return
    }

    @Override // z3.F.c
    public final void onAudioSessionIdChanged(int r3) {
            r2 = this;
            J3.b$a r3 = r2.H()
            G3.f r0 = new G3.f
            r0.<init>()
            r1 = 21
            r2.I(r3, r1, r0)
            return
    }

    @Override // z3.F.c
    public final void onAvailableCommandsChanged(z3.F.a r3) {
            r2 = this;
            J3.b$a r0 = r2.D()
            J3.J r1 = new J3.J
            r1.<init>(r0, r3)
            r3 = 13
            r2.I(r0, r3, r1)
            return
    }

    @Override // V3.d.a
    public final void onBandwidthSample(int r9, long r10, long r12) {
            r8 = this;
            J3.K$a r0 = r8.f7874d
            Uf.E<R3.v$b> r1 = r0.f7881b
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto Lc
            r0 = 0
            goto L14
        Lc:
            Uf.E<R3.v$b> r0 = r0.f7881b
            java.lang.Object r0 = Re.M.d(r0)
            R3.v$b r0 = (R3.InterfaceC1871v.b) r0
        L14:
            J3.b$a r2 = r8.E(r0)
            J3.D r1 = new J3.D
            r3 = r9
            r4 = r10
            r6 = r12
            r1.<init>(r2, r3, r4, r6)
            r9 = 1006(0x3ee, float:1.41E-42)
            r8.I(r2, r9, r1)
            return
    }

    @Override // z3.F.c
    public final void onCues(B3.c r3) {
            r2 = this;
            J3.b$a r3 = r2.D()
            J3.l r0 = new J3.l
            r0.<init>()
            r1 = 27
            r2.I(r3, r1, r0)
            return
    }

    @Override // z3.F.c
    public final void onCues(java.util.List<B3.a> r3) {
            r2 = this;
            J3.b$a r3 = r2.D()
            J3.e r0 = new J3.e
            r0.<init>()
            r1 = 27
            r2.I(r3, r1, r0)
            return
    }

    @Override // z3.F.c
    public final void onDeviceInfoChanged(p509z3.C7052o r3) {
            r2 = this;
            J3.b$a r3 = r2.D()
            J3.j r0 = new J3.j
            r0.<init>()
            r1 = 29
            r2.I(r3, r1, r0)
            return
    }

    @Override // z3.F.c
    public final void onDeviceVolumeChanged(int r2, boolean r3) {
            r1 = this;
            J3.b$a r2 = r1.D()
            A.b r3 = new A.b
            r3.<init>()
            r0 = 30
            r1.I(r2, r0, r3)
            return
    }

    @Override // androidx.media3.exoplayer.drm.j
    public final void onDrmKeysLoaded(int r1, R3.InterfaceC1871v.b r2, androidx.media3.exoplayer.drm.v r3) {
            r0 = this;
            J3.b$a r1 = r0.G(r1, r2)
            F9.g r2 = new F9.g
            r2.<init>(r1, r3)
            r3 = 1023(0x3ff, float:1.434E-42)
            r0.I(r1, r3, r2)
            return
    }

    @Override // androidx.media3.exoplayer.drm.j
    public final void onDrmKeysRestored(int r2, R3.InterfaceC1871v.b r3) {
            r1 = this;
            J3.b$a r2 = r1.G(r2, r3)
            J3.m r3 = new J3.m
            r3.<init>(r2)
            r0 = 1025(0x401, float:1.436E-42)
            r1.I(r2, r0, r3)
            return
    }

    @Override // androidx.media3.exoplayer.drm.j
    public final void onDrmSessionAcquired(int r1, R3.InterfaceC1871v.b r2, int r3) {
            r0 = this;
            J3.b$a r1 = r0.G(r1, r2)
            J3.i r2 = new J3.i
            r2.<init>()
            r3 = 1022(0x3fe, float:1.432E-42)
            r0.I(r1, r3, r2)
            return
    }

    @Override // androidx.media3.exoplayer.drm.j
    public final void onDrmSessionManagerError(int r1, R3.InterfaceC1871v.b r2, java.lang.Exception r3) {
            r0 = this;
            J3.b$a r1 = r0.G(r1, r2)
            J3.k r2 = new J3.k
            r2.<init>()
            r3 = 1024(0x400, float:1.435E-42)
            r0.I(r1, r3, r2)
            return
    }

    @Override // androidx.media3.exoplayer.drm.j
    public final void onDrmSessionReleased(int r2, R3.InterfaceC1871v.b r3) {
            r1 = this;
            J3.b$a r2 = r1.G(r2, r3)
            G8.m r3 = new G8.m
            r3.<init>()
            r0 = 1027(0x403, float:1.439E-42)
            r1.I(r2, r0, r3)
            return
    }

    @Override // J3.InterfaceC1326a
    public final void onDroppedFrames(int r1, long r2) {
            r0 = this;
            J3.K$a r1 = r0.f7874d
            R3.v$b r1 = r1.f7884e
            J3.b$a r1 = r0.E(r1)
            J3.x r2 = new J3.x
            r2.<init>()
            r3 = 1018(0x3fa, float:1.427E-42)
            r0.I(r1, r3, r2)
            return
    }

    @Override // z3.F.c
    public final void onEvents(p509z3.F r1, z3.F.b r2) {
            r0 = this;
            return
    }

    @Override // z3.F.c
    public final void onIsLoadingChanged(boolean r3) {
            r2 = this;
            J3.b$a r0 = r2.D()
            A6.f r1 = new A6.f
            r1.<init>(r0, r3)
            r3 = 3
            r2.I(r0, r3, r1)
            return
    }

    @Override // z3.F.c
    public final void onIsPlayingChanged(boolean r3) {
            r2 = this;
            J3.b$a r3 = r2.D()
            F9.f r0 = new F9.f
            r0.<init>()
            r1 = 7
            r2.I(r3, r1, r0)
            return
    }

    @Override // z3.F.c
    public final void onLoadingChanged(boolean r1) {
            r0 = this;
            return
    }

    @Override // z3.F.c
    public final void onMaxSeekToPreviousPositionChanged(long r3) {
            r2 = this;
            J3.b$a r0 = r2.D()
            J3.E r1 = new J3.E
            r1.<init>(r0, r3)
            r3 = 18
            r2.I(r0, r3, r1)
            return
    }

    @Override // z3.F.c
    public final void onMediaItemTransition(p509z3.C7059w r3, int r4) {
            r2 = this;
            J3.b$a r0 = r2.D()
            F9.b r1 = new F9.b
            r1.<init>(r0, r3, r4)
            r3 = 1
            r2.I(r0, r3, r1)
            return
    }

    @Override // z3.F.c
    public final void onMediaMetadataChanged(p509z3.y r3) {
            r2 = this;
            J3.b$a r3 = r2.D()
            J3.t r0 = new J3.t
            r0.<init>()
            r1 = 14
            r2.I(r3, r1, r0)
            return
    }

    @Override // z3.F.c
    public final void onMetadata(p509z3.z r3) {
            r2 = this;
            J3.b$a r0 = r2.D()
            F9.e r1 = new F9.e
            r1.<init>(r0, r3)
            r3 = 28
            r2.I(r0, r3, r1)
            return
    }

    @Override // z3.F.c
    public final void onPlayWhenReadyChanged(boolean r2, int r3) {
            r1 = this;
            J3.b$a r2 = r1.D()
            A.c r3 = new A.c
            r3.<init>()
            r0 = 5
            r1.I(r2, r0, r3)
            return
    }

    @Override // z3.F.c
    public final void onPlaybackParametersChanged(p509z3.E r3) {
            r2 = this;
            J3.b$a r0 = r2.D()
            J3.c r1 = new J3.c
            r1.<init>(r0, r3)
            r3 = 12
            r2.I(r0, r3, r1)
            return
    }

    @Override // z3.F.c
    public final void onPlaybackStateChanged(int r3) {
            r2 = this;
            J3.b$a r3 = r2.D()
            J3.h r0 = new J3.h
            r0.<init>()
            r1 = 4
            r2.I(r3, r1, r0)
            return
    }

    @Override // z3.F.c
    public final void onPlaybackSuppressionReasonChanged(int r3) {
            r2 = this;
            J3.b$a r3 = r2.D()
            F9.i r0 = new F9.i
            r0.<init>()
            r1 = 6
            r2.I(r3, r1, r0)
            return
    }

    @Override // z3.F.c
    public final void onPlayerError(p509z3.D r3) {
            r2 = this;
            boolean r0 = r3 instanceof I3.C1290k
            if (r0 == 0) goto L10
            r0 = r3
            I3.k r0 = (I3.C1290k) r0
            R3.v$b r0 = r0.f7093L
            if (r0 == 0) goto L10
            J3.b$a r0 = r2.E(r0)
            goto L14
        L10:
            J3.b$a r0 = r2.D()
        L14:
            J3.g r1 = new J3.g
            r1.<init>(r0, r3)
            r3 = 10
            r2.I(r0, r3, r1)
            return
    }

    @Override // z3.F.c
    public final void onPlayerErrorChanged(p509z3.D r3) {
            r2 = this;
            boolean r0 = r3 instanceof I3.C1290k
            if (r0 == 0) goto L10
            r0 = r3
            I3.k r0 = (I3.C1290k) r0
            R3.v$b r0 = r0.f7093L
            if (r0 == 0) goto L10
            J3.b$a r0 = r2.E(r0)
            goto L14
        L10:
            J3.b$a r0 = r2.D()
        L14:
            F9.k r1 = new F9.k
            r1.<init>(r0, r3)
            r3 = 10
            r2.I(r0, r3, r1)
            return
    }

    @Override // z3.F.c
    public final void onPlayerStateChanged(boolean r3, int r4) {
            r2 = this;
            J3.b$a r0 = r2.D()
            F9.d r1 = new F9.d
            r1.<init>(r0, r3, r4)
            r3 = -1
            r2.I(r0, r3, r1)
            return
    }

    @Override // z3.F.c
    public final void onPlaylistMetadataChanged(p509z3.y r3) {
            r2 = this;
            J3.b$a r0 = r2.D()
            J3.A r1 = new J3.A
            r1.<init>(r0, r3)
            r3 = 15
            r2.I(r0, r3, r1)
            return
    }

    @Override // z3.F.c
    public final void onPositionDiscontinuity(int r1) {
            r0 = this;
            return
    }

    @Override // z3.F.c
    public final void onPositionDiscontinuity(z3.F.d r6, z3.F.d r7, int r8) {
            r5 = this;
            r0 = 1
            if (r8 != r0) goto L6
            r0 = 0
            r5.f7879i = r0
        L6:
            androidx.media3.exoplayer.c r0 = r5.f7877g
            r0.getClass()
            J3.K$a r1 = r5.f7874d
            Uf.E<R3.v$b> r2 = r1.f7881b
            R3.v$b r3 = r1.f7884e
            z3.M$b r4 = r1.f7880a
            R3.v$b r0 = J3.K.a.b(r0, r2, r3, r4)
            r1.f7883d = r0
            J3.b$a r0 = r5.D()
            J3.o r1 = new J3.o
            r1.<init>(r0, r8, r6, r7)
            r6 = 11
            r5.I(r0, r6, r1)
            return
    }

    @Override // z3.F.c
    public final void onRenderedFirstFrame() {
            r0 = this;
            return
    }

    @Override // z3.F.c
    public final void onRepeatModeChanged(int r3) {
            r2 = this;
            J3.b$a r3 = r2.D()
            J3.q r0 = new J3.q
            r0.<init>()
            r1 = 8
            r2.I(r3, r1, r0)
            return
    }

    @Override // z3.F.c
    public final void onSeekBackIncrementChanged(long r3) {
            r2 = this;
            J3.b$a r0 = r2.D()
            G4.A r1 = new G4.A
            r1.<init>(r0, r3)
            r3 = 16
            r2.I(r0, r3, r1)
            return
    }

    @Override // z3.F.c
    public final void onSeekForwardIncrementChanged(long r2) {
            r1 = this;
            J3.b$a r2 = r1.D()
            A6.m r3 = new A6.m
            r3.<init>()
            r0 = 17
            r1.I(r2, r0, r3)
            return
    }

    @Override // z3.F.c
    public final void onShuffleModeEnabledChanged(boolean r3) {
            r2 = this;
            J3.b$a r3 = r2.D()
            J3.s r0 = new J3.s
            r0.<init>()
            r1 = 9
            r2.I(r3, r1, r0)
            return
    }

    @Override // z3.F.c
    public final void onSkipSilenceEnabledChanged(boolean r3) {
            r2 = this;
            J3.b$a r0 = r2.H()
            G4.I r1 = new G4.I
            r1.<init>(r0, r3)
            r3 = 23
            r2.I(r0, r3, r1)
            return
    }

    @Override // z3.F.c
    public final void onSurfaceSizeChanged(int r2, int r3) {
            r1 = this;
            J3.b$a r2 = r1.H()
            H4.a r3 = new H4.a
            r3.<init>()
            r0 = 24
            r1.I(r2, r0, r3)
            return
    }

    @Override // z3.F.c
    public final void onTimelineChanged(p509z3.M r5, int r6) {
            r4 = this;
            androidx.media3.exoplayer.c r5 = r4.f7877g
            r5.getClass()
            J3.K$a r0 = r4.f7874d
            Uf.E<R3.v$b> r1 = r0.f7881b
            R3.v$b r2 = r0.f7884e
            z3.M$b r3 = r0.f7880a
            R3.v$b r1 = J3.K.a.b(r5, r1, r2, r3)
            r0.f7883d = r1
            z3.M r5 = r5.getCurrentTimeline()
            r0.d(r5)
            J3.b$a r5 = r4.D()
            J3.c r0 = new J3.c
            r0.<init>(r5, r6)
            r6 = 0
            r4.I(r5, r6, r0)
            return
    }

    @Override // z3.F.c
    public final void onTrackSelectionParametersChanged(p509z3.P r3) {
            r2 = this;
            J3.b$a r3 = r2.D()
            J3.y r0 = new J3.y
            r0.<init>()
            r1 = 19
            r2.I(r3, r1, r0)
            return
    }

    @Override // z3.F.c
    public final void onTracksChanged(p509z3.Q r3) {
            r2 = this;
            J3.b$a r3 = r2.D()
            C3.k r0 = new C3.k
            r0.<init>()
            r1 = 2
            r2.I(r3, r1, r0)
            return
    }

    @Override // J3.InterfaceC1326a
    public final void onVideoDecoderInitialized(java.lang.String r8, long r9, long r11) {
            r7 = this;
            J3.b$a r1 = r7.H()
            I.W r0 = new I.W
            r2 = r8
            r5 = r9
            r3 = r11
            r0.<init>(r1, r2, r3, r5)
            r8 = 1016(0x3f8, float:1.424E-42)
            r7.I(r1, r8, r0)
            return
    }

    @Override // z3.F.c
    public final void onVideoSizeChanged(p509z3.W r3) {
            r2 = this;
            J3.b$a r0 = r2.H()
            J3.n r1 = new J3.n
            r1.<init>(r0, r3)
            r3 = 25
            r2.I(r0, r3, r1)
            return
    }

    @Override // z3.F.c
    public final void onVolumeChanged(float r3) {
            r2 = this;
            J3.b$a r3 = r2.H()
            H6.c r0 = new H6.c
            r0.<init>()
            r1 = 22
            r2.I(r3, r1, r0)
            return
    }

    @Override // J3.InterfaceC1326a
    public final void p(C4.f r3) {
            r2 = this;
            J3.b$a r0 = r2.H()
            J3.z r1 = new J3.z
            r1.<init>(r0, r3)
            r3 = 1031(0x407, float:1.445E-42)
            r2.I(r0, r3, r1)
            return
    }

    @Override // J3.InterfaceC1326a
    public final void q(java.lang.Exception r3) {
            r2 = this;
            J3.b$a r0 = r2.H()
            F9.b r1 = new F9.b
            r1.<init>(r0, r3)
            r3 = 1030(0x406, float:1.443E-42)
            r2.I(r0, r3, r1)
            return
    }

    @Override // J3.InterfaceC1326a
    public final void r(I3.C1284e r3) {
            r2 = this;
            J3.K$a r0 = r2.f7874d
            R3.v$b r0 = r0.f7884e
            J3.b$a r0 = r2.E(r0)
            A3.f r1 = new A3.f
            r1.<init>(r0, r3)
            r3 = 1013(0x3f5, float:1.42E-42)
            r2.I(r0, r3, r1)
            return
    }

    @Override // J3.InterfaceC1326a
    public final void release() {
            r3 = this;
            C3.t r0 = r3.f7878h
            r0.getClass()
            J3.p r1 = new J3.p
            r2 = 0
            r1.<init>(r3, r2)
            r0.post(r1)
            return
    }

    @Override // J3.InterfaceC1326a
    public final void s(long r3, java.lang.Object r5) {
            r2 = this;
            J3.b$a r0 = r2.H()
            A6.g r1 = new A6.g
            r1.<init>(r0, r5, r3)
            r3 = 26
            r2.I(r0, r3, r1)
            return
    }

    @Override // J3.InterfaceC1326a
    public final void t(int r3) {
            r2 = this;
            J3.b$a r3 = r2.D()
            J3.f r0 = new J3.f
            r0.<init>()
            r1 = 1034(0x40a, float:1.449E-42)
            r2.I(r3, r1, r0)
            return
    }

    @Override // R3.z
    public final void u(int r1, R3.InterfaceC1871v.b r2, R3.C1867q r3, R3.C1869t r4, java.io.IOException r5, boolean r6) {
            r0 = this;
            J3.b$a r2 = r0.G(r1, r2)
            G8.v r1 = new G8.v
            r1.<init>(r2, r3, r4, r5, r6)
            r3 = 1003(0x3eb, float:1.406E-42)
            r0.I(r2, r3, r1)
            return
    }

    @Override // J3.InterfaceC1326a
    public final void v(C4.f r3) {
            r2 = this;
            J3.b$a r0 = r2.H()
            J3.I r1 = new J3.I
            r1.<init>(r0, r3)
            r3 = 1032(0x408, float:1.446E-42)
            r2.I(r0, r3, r1)
            return
    }

    @Override // J3.InterfaceC1326a
    public final void w(int r1, long r2) {
            r0 = this;
            J3.K$a r1 = r0.f7874d
            R3.v$b r1 = r1.f7884e
            J3.b$a r1 = r0.E(r1)
            I8.a r2 = new I8.a
            r2.<init>()
            r3 = 1021(0x3fd, float:1.431E-42)
            r0.I(r1, r3, r2)
            return
    }

    @Override // J3.InterfaceC1326a
    public final void x(I3.C1284e r3) {
            r2 = this;
            J3.b$a r0 = r2.H()
            Hd.w r1 = new Hd.w
            r1.<init>(r0, r3)
            r3 = 1015(0x3f7, float:1.422E-42)
            r2.I(r0, r3, r1)
            return
    }

    @Override // R3.z
    public final void y(int r1, R3.InterfaceC1871v.b r2, R3.C1867q r3, R3.C1869t r4, int r5) {
            r0 = this;
            J3.b$a r1 = r0.G(r1, r2)
            J3.v r2 = new J3.v
            r2.<init>(r1, r3, r4, r5)
            r3 = 1000(0x3e8, float:1.401E-42)
            r0.I(r1, r3, r2)
            return
    }

    @Override // J3.InterfaceC1326a
    public final void z(p509z3.r r2, I3.C1285f r3) {
            r1 = this;
            J3.b$a r2 = r1.H()
            J3.B r3 = new J3.B
            r3.<init>()
            r0 = 1009(0x3f1, float:1.414E-42)
            r1.I(r2, r0, r3)
            return
    }
}
