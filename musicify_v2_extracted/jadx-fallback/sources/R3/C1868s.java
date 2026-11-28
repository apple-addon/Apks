package R3;

/* JADX INFO: renamed from: R3.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1868s extends R3.V {
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final z3.M.d f16807m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final z3.M.b f16808n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public R3.C1868s.a f16809o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public R3.r f16810p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f16811q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f16812r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f16813s;

    /* JADX INFO: renamed from: R3.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends R3.AbstractC1865o {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final java.lang.Object f16814h = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.lang.Object f16815f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final java.lang.Object f16816g;

        static {
                java.lang.Object r0 = new java.lang.Object
                r0.<init>()
                R3.C1868s.a.f16814h = r0
                return
        }

        public a(p509z3.M r1, java.lang.Object r2, java.lang.Object r3) {
                r0 = this;
                r0.<init>(r1)
                r0.f16815f = r2
                r0.f16816g = r3
                return
        }

        @Override // R3.AbstractC1865o, p509z3.M
        public final int b(java.lang.Object r2) {
                r1 = this;
                java.lang.Object r0 = R3.C1868s.a.f16814h
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto Ld
                java.lang.Object r0 = r1.f16816g
                if (r0 == 0) goto Ld
                r2 = r0
            Ld:
                z3.M r1 = r1.f16786e
                int r1 = r1.b(r2)
                return r1
        }

        @Override // R3.AbstractC1865o, p509z3.M
        public final z3.M.b f(int r2, z3.M.b r3, boolean r4) {
                r1 = this;
                z3.M r0 = r1.f16786e
                r0.f(r2, r3, r4)
                java.lang.Object r2 = r3.f86505b
                java.lang.Object r1 = r1.f16816g
                boolean r1 = java.util.Objects.equals(r2, r1)
                if (r1 == 0) goto L15
                if (r4 == 0) goto L15
                java.lang.Object r1 = R3.C1868s.a.f16814h
                r3.f86505b = r1
            L15:
                return r3
        }

        @Override // R3.AbstractC1865o, p509z3.M
        public final java.lang.Object l(int r2) {
                r1 = this;
                z3.M r0 = r1.f16786e
                java.lang.Object r2 = r0.l(r2)
                java.lang.Object r1 = r1.f16816g
                boolean r1 = java.util.Objects.equals(r2, r1)
                if (r1 == 0) goto L11
                java.lang.Object r1 = R3.C1868s.a.f16814h
                return r1
            L11:
                return r2
        }

        @Override // R3.AbstractC1865o, p509z3.M
        public final z3.M.d m(int r2, z3.M.d r3, long r4) {
                r1 = this;
                z3.M r0 = r1.f16786e
                r0.m(r2, r3, r4)
                java.lang.Object r2 = r3.f86532a
                java.lang.Object r1 = r1.f16815f
                boolean r1 = java.util.Objects.equals(r2, r1)
                if (r1 == 0) goto L13
                java.lang.Object r1 = z3.M.d.f86524r
                r3.f86532a = r1
            L13:
                return r3
        }
    }

    /* JADX INFO: renamed from: R3.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p509z3.M {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final p509z3.C7059w f16817e;

        public b(p509z3.C7059w r1) {
                r0 = this;
                r0.<init>()
                r0.f16817e = r1
                return
        }

        @Override // p509z3.M
        public final int b(java.lang.Object r1) {
                r0 = this;
                java.lang.Object r0 = R3.C1868s.a.f16814h
                if (r1 != r0) goto L6
                r0 = 0
                return r0
            L6:
                r0 = -1
                return r0
        }

        @Override // p509z3.M
        public final z3.M.b f(int r11, z3.M.b r12, boolean r13) {
                r10 = this;
                r10 = 0
                if (r13 == 0) goto La
                r11 = 0
                java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
                r1 = r11
                goto Lb
            La:
                r1 = r10
            Lb:
                if (r13 == 0) goto Lf
                java.lang.Object r10 = R3.C1868s.a.f16814h
            Lf:
                r2 = r10
                z3.a r8 = p509z3.C7038a.f86695f
                r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r6 = 0
                r3 = 0
                r9 = 1
                r0 = r12
                r0.i(r1, r2, r3, r4, r6, r8, r9)
                return r0
        }

        @Override // p509z3.M
        public final int h() {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // p509z3.M
        public final java.lang.Object l(int r1) {
                r0 = this;
                java.lang.Object r0 = R3.C1868s.a.f16814h
                return r0
        }

        @Override // p509z3.M
        public final z3.M.d m(int r22, z3.M.d r23, long r24) {
                r21 = this;
                java.lang.Object r1 = z3.M.d.f86524r
                r15 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r17 = 0
                r0 = r21
                z3.w r2 = r0.f16817e
                r3 = 0
                r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r10 = 0
                r11 = 1
                r12 = 0
                r13 = 0
                r18 = 0
                r19 = 0
                r0 = r23
                r0.b(r1, r2, r3, r4, r6, r8, r10, r11, r12, r13, r15, r17, r18, r19)
                r1 = 1
                r0.l = r1
                return r0
        }

        @Override // p509z3.M
        public final int o() {
                r0 = this;
                r0 = 1
                return r0
        }
    }

    public C1868s(R3.InterfaceC1871v r3, boolean r4) {
            r2 = this;
            r2.<init>(r3)
            r0 = 1
            if (r4 == 0) goto Le
            boolean r4 = r3.k()
            if (r4 == 0) goto Le
            r4 = r0
            goto Lf
        Le:
            r4 = 0
        Lf:
            r2.l = r4
            z3.M$d r4 = new z3.M$d
            r4.<init>()
            r2.f16807m = r4
            z3.M$b r4 = new z3.M$b
            r4.<init>()
            r2.f16808n = r4
            z3.M r4 = r3.l()
            if (r4 == 0) goto L30
            R3.s$a r3 = new R3.s$a
            r1 = 0
            r3.<init>(r4, r1, r1)
            r2.f16809o = r3
            r2.f16813s = r0
            return
        L30:
            z3.w r3 = r3.b()
            R3.s$a r4 = new R3.s$a
            R3.s$b r0 = new R3.s$b
            r0.<init>(r3)
            java.lang.Object r3 = z3.M.d.f86524r
            java.lang.Object r1 = R3.C1868s.a.f16814h
            r4.<init>(r0, r3, r1)
            r2.f16809o = r4
            return
    }

    @Override // R3.V
    public final void A(p509z3.M r15) {
            r14 = this;
            boolean r0 = r14.f16812r
            if (r0 == 0) goto L1c
            R3.s$a r0 = r14.f16809o
            R3.s$a r1 = new R3.s$a
            java.lang.Object r2 = r0.f16815f
            java.lang.Object r0 = r0.f16816g
            r1.<init>(r15, r2, r0)
            r14.f16809o = r1
            R3.r r15 = r14.f16810p
            if (r15 == 0) goto Lbf
            long r0 = r15.f16806h
            r14.E(r0)
            goto Lbf
        L1c:
            boolean r0 = r15.p()
            if (r0 == 0) goto L40
            boolean r0 = r14.f16813s
            if (r0 == 0) goto L32
            R3.s$a r0 = r14.f16809o
            R3.s$a r1 = new R3.s$a
            java.lang.Object r2 = r0.f16815f
            java.lang.Object r0 = r0.f16816g
            r1.<init>(r15, r2, r0)
            goto L3c
        L32:
            java.lang.Object r0 = z3.M.d.f86524r
            java.lang.Object r1 = R3.C1868s.a.f16814h
            R3.s$a r2 = new R3.s$a
            r2.<init>(r15, r0, r1)
            r1 = r2
        L3c:
            r14.f16809o = r1
            goto Lbf
        L40:
            r0 = 0
            z3.M$d r1 = r14.f16807m
            r15.n(r0, r1)
            long r2 = r1.f86543m
            java.lang.Object r4 = r1.f86532a
            R3.r r5 = r14.f16810p
            if (r5 == 0) goto L6d
            R3.s$a r6 = r14.f16809o
            R3.v$b r7 = r5.f16799a
            java.lang.Object r7 = r7.f16825a
            z3.M$b r8 = r14.f16808n
            r6.g(r7, r8)
            long r6 = r8.f86508e
            long r8 = r5.f16800b
            long r6 = r6 + r8
            R3.s$a r5 = r14.f16809o
            r8 = 0
            r5.m(r0, r1, r8)
            long r0 = r1.f86543m
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 == 0) goto L6d
            r12 = r6
            goto L6e
        L6d:
            r12 = r2
        L6e:
            r11 = 0
            z3.M$d r9 = r14.f16807m
            z3.M$b r10 = r14.f16808n
            r8 = r15
            android.util.Pair r15 = r8.i(r9, r10, r11, r12)
            java.lang.Object r0 = r15.first
            java.lang.Object r15 = r15.second
            java.lang.Long r15 = (java.lang.Long) r15
            long r1 = r15.longValue()
            boolean r15 = r14.f16813s
            if (r15 == 0) goto L92
            R3.s$a r15 = r14.f16809o
            R3.s$a r0 = new R3.s$a
            java.lang.Object r3 = r15.f16815f
            java.lang.Object r15 = r15.f16816g
            r0.<init>(r8, r3, r15)
            goto L98
        L92:
            R3.s$a r15 = new R3.s$a
            r15.<init>(r8, r4, r0)
            r0 = r15
        L98:
            r14.f16809o = r0
            R3.r r15 = r14.f16810p
            if (r15 == 0) goto Lbf
            boolean r0 = r14.E(r1)
            if (r0 == 0) goto Lbf
            R3.v$b r15 = r15.f16799a
            R3.s$a r0 = r14.f16809o
            java.lang.Object r0 = r0.f16816g
            java.lang.Object r1 = r15.f16825a
            if (r0 == 0) goto Lba
            java.lang.Object r0 = R3.C1868s.a.f16814h
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lba
            R3.s$a r0 = r14.f16809o
            java.lang.Object r1 = r0.f16816g
        Lba:
            R3.v$b r15 = r15.a(r1)
            goto Lc0
        Lbf:
            r15 = 0
        Lc0:
            r0 = 1
            r14.f16813s = r0
            r14.f16812r = r0
            R3.s$a r0 = r14.f16809o
            r14.s(r0)
            if (r15 == 0) goto Ld4
            R3.r r14 = r14.f16810p
            r14.getClass()
            r14.e(r15)
        Ld4:
            return
    }

    @Override // R3.V
    public final void C() {
            r1 = this;
            boolean r0 = r1.l
            if (r0 != 0) goto La
            r0 = 1
            r1.f16811q = r0
            r1.B()
        La:
            return
    }

    public final R3.r D(R3.InterfaceC1871v.b r2, V3.b r3, long r4) {
            r1 = this;
            R3.r r0 = new R3.r
            r0.<init>(r2, r3, r4)
            R3.v r3 = r0.f16802d
            r4 = 1
            if (r3 != 0) goto Lc
            r3 = r4
            goto Ld
        Lc:
            r3 = 0
        Ld:
            F3.m.y(r3)
            R3.v r3 = r1.f16700k
            r0.f16802d = r3
            boolean r3 = r1.f16812r
            if (r3 == 0) goto L34
            R3.s$a r3 = r1.f16809o
            java.lang.Object r3 = r3.f16816g
            java.lang.Object r4 = r2.f16825a
            if (r3 == 0) goto L2c
            java.lang.Object r3 = R3.C1868s.a.f16814h
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L2c
            R3.s$a r1 = r1.f16809o
            java.lang.Object r4 = r1.f16816g
        L2c:
            R3.v$b r1 = r2.a(r4)
            r0.e(r1)
            return r0
        L34:
            r1.f16810p = r0
            boolean r2 = r1.f16811q
            if (r2 != 0) goto L3f
            r1.f16811q = r4
            r1.B()
        L3f:
            return r0
    }

    public final boolean E(long r6) {
            r5 = this;
            R3.r r0 = r5.f16810p
            R3.s$a r1 = r5.f16809o
            R3.v$b r2 = r0.f16799a
            java.lang.Object r2 = r2.f16825a
            int r1 = r1.b(r2)
            r2 = -1
            r3 = 0
            if (r1 != r2) goto L11
            return r3
        L11:
            R3.s$a r2 = r5.f16809o
            z3.M$b r5 = r5.f16808n
            r2.f(r1, r5, r3)
            long r1 = r5.f86507d
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L30
            int r5 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r5 < 0) goto L30
            r5 = 1
            long r1 = r1 - r5
            r5 = 0
            long r6 = java.lang.Math.max(r5, r1)
        L30:
            r0.f16806h = r6
            r5 = 1
            return r5
    }

    @Override // R3.InterfaceC1871v
    public final boolean g(p509z3.C7059w r1) {
            r0 = this;
            R3.v r0 = r0.f16700k
            boolean r0 = r0.g(r1)
            return r0
    }

    @Override // R3.InterfaceC1871v
    public final /* bridge */ /* synthetic */ R3.InterfaceC1870u h(R3.InterfaceC1871v.b r1, V3.b r2, long r3) {
            r0 = this;
            R3.r r0 = r0.D(r1, r2, r3)
            return r0
    }

    @Override // R3.V, R3.InterfaceC1871v
    public final void i(p509z3.C7059w r5) {
            r4 = this;
            boolean r0 = r4.f16813s
            if (r0 == 0) goto L29
            R3.s$a r0 = r4.f16809o
            z3.M r1 = r0.f16786e
            int r2 = R3.S.f16692g
            boolean r2 = r1 instanceof R3.S
            if (r2 == 0) goto L18
            R3.S r2 = new R3.S
            R3.S r1 = (R3.S) r1
            z3.M r1 = r1.f16786e
            r2.<init>(r1, r5)
            goto L1d
        L18:
            R3.S r2 = new R3.S
            r2.<init>(r1, r5)
        L1d:
            R3.s$a r1 = new R3.s$a
            java.lang.Object r3 = r0.f16815f
            java.lang.Object r0 = r0.f16816g
            r1.<init>(r2, r3, r0)
            r4.f16809o = r1
            goto L39
        L29:
            R3.s$a r0 = new R3.s$a
            R3.s$b r1 = new R3.s$b
            r1.<init>(r5)
            java.lang.Object r2 = z3.M.d.f86524r
            java.lang.Object r3 = R3.C1868s.a.f16814h
            r0.<init>(r1, r2, r3)
            r4.f16809o = r0
        L39:
            R3.v r4 = r4.f16700k
            r4.i(r5)
            return
    }

    @Override // R3.InterfaceC1871v
    public final void j(R3.InterfaceC1870u r3) {
            r2 = this;
            r0 = r3
            R3.r r0 = (R3.r) r0
            R3.u r1 = r0.f16803e
            if (r1 == 0) goto L11
            R3.v r1 = r0.f16802d
            r1.getClass()
            R3.u r0 = r0.f16803e
            r1.j(r0)
        L11:
            R3.r r0 = r2.f16810p
            if (r3 != r0) goto L18
            r3 = 0
            r2.f16810p = r3
        L18:
            return
    }

    @Override // R3.AbstractC1857g, R3.AbstractC1851a
    public final void t() {
            r1 = this;
            r0 = 0
            r1.f16812r = r0
            r1.f16811q = r0
            super.t()
            return
    }

    @Override // R3.V
    public final R3.InterfaceC1871v.b z(R3.InterfaceC1871v.b r2) {
            r1 = this;
            java.lang.Object r0 = r2.f16825a
            R3.s$a r1 = r1.f16809o
            java.lang.Object r1 = r1.f16816g
            if (r1 == 0) goto L10
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L10
            java.lang.Object r0 = R3.C1868s.a.f16814h
        L10:
            R3.v$b r1 = r2.a(r0)
            return r1
    }
}
