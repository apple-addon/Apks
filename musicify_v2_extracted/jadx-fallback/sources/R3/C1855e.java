package R3;

/* JADX INFO: renamed from: R3.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1855e extends R3.V {
    public final long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f16722m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f16723n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f16724o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f16725p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f16726q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final java.util.ArrayList<R3.C1854d> f16727r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final z3.M.d f16728s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public R3.C1855e.b f16729t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public R3.C1855e.c f16730u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f16731v;
    public long w;

    /* JADX INFO: renamed from: R3.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final R3.InterfaceC1871v f16732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f16733b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f16734c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f16735d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f16736e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f16737f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f16738g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f16739h;

        public a(R3.InterfaceC1871v r3) {
                r2 = this;
                r2.<init>()
                r3.getClass()
                r2.f16732a = r3
                r3 = 1
                r2.f16735d = r3
                r0 = -9223372036854775808
                r2.f16734c = r0
                return
        }
    }

    /* JADX INFO: renamed from: R3.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends R3.AbstractC1865o {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f16740f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f16741g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f16742h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f16743i;

        public b(p509z3.M r8, long r9, long r11, boolean r13) throws R3.C1855e.c {
                r7 = this;
                r7.<init>(r8)
                r0 = -9223372036854775808
                int r0 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
                if (r0 == 0) goto L15
                int r1 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
                if (r1 < 0) goto Le
                goto L15
            Le:
                R3.e$c r7 = new R3.e$c
                r8 = 2
                r7.<init>(r8, r9, r11)
                throw r7
            L15:
                int r1 = r8.h()
                r2 = 0
                r3 = 1
                if (r1 != r3) goto L7c
                z3.M$d r1 = new z3.M$d
                r1.<init>()
                r4 = 0
                z3.M$d r8 = r8.m(r2, r1, r4)
                long r9 = java.lang.Math.max(r4, r9)
                if (r13 != 0) goto L41
                boolean r13 = r8.l
                if (r13 != 0) goto L41
                int r13 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
                if (r13 == 0) goto L41
                boolean r13 = r8.f86540i
                if (r13 == 0) goto L3b
                goto L41
            L3b:
                R3.e$c r7 = new R3.e$c
                r7.<init>(r3)
                throw r7
            L41:
                if (r0 != 0) goto L46
                long r11 = r8.f86544n
                goto L4a
            L46:
                long r11 = java.lang.Math.max(r4, r11)
            L4a:
                long r0 = r8.f86544n
                r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r13 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                if (r13 == 0) goto L5f
                int r6 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
                if (r6 <= 0) goto L5a
                r11 = r0
            L5a:
                int r6 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
                if (r6 <= 0) goto L5f
                r9 = r11
            L5f:
                r7.f16740f = r9
                r7.f16741g = r11
                int r6 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
                if (r6 != 0) goto L68
                goto L6a
            L68:
                long r4 = r11 - r9
            L6a:
                r7.f16742h = r4
                boolean r8 = r8.f86541j
                if (r8 == 0) goto L79
                if (r6 == 0) goto L78
                if (r13 == 0) goto L79
                int r8 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
                if (r8 != 0) goto L79
            L78:
                r2 = r3
            L79:
                r7.f16743i = r2
                return
            L7c:
                R3.e$c r7 = new R3.e$c
                r7.<init>(r2)
                throw r7
        }

        @Override // R3.AbstractC1865o, p509z3.M
        public final z3.M.b f(int r11, z3.M.b r12, boolean r13) {
                r10 = this;
                z3.M r2 = r10.f16786e
                r3 = 0
                r2.f(r3, r12, r13)
                long r2 = r12.f86508e
                long r4 = r10.f16740f
                long r6 = r2 - r4
                long r2 = r10.f16742h
                r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r0 != 0) goto L18
                goto L1a
            L18:
                long r4 = r2 - r6
            L1a:
                java.lang.Object r0 = r12.f86504a
                java.lang.Object r2 = r12.f86505b
                z3.a r8 = p509z3.C7038a.f86695f
                r9 = 0
                r3 = 0
                r1 = r0
                r0 = r12
                r0.i(r1, r2, r3, r4, r6, r8, r9)
                return r12
        }

        @Override // R3.AbstractC1865o, p509z3.M
        public final z3.M.d m(int r6, z3.M.d r7, long r8) {
                r5 = this;
                r6 = 0
                r8 = 0
                z3.M r0 = r5.f16786e
                r0.m(r6, r7, r8)
                long r8 = r7.f86547q
                long r0 = r5.f16740f
                long r8 = r8 + r0
                r7.f86547q = r8
                long r8 = r5.f16742h
                r7.f86544n = r8
                boolean r6 = r5.f16743i
                r7.f86541j = r6
                long r8 = r7.f86543m
                r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r6 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
                if (r6 == 0) goto L36
                long r8 = java.lang.Math.max(r8, r0)
                r7.f86543m = r8
                long r5 = r5.f16741g
                int r4 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
                if (r4 != 0) goto L2f
                goto L33
            L2f:
                long r8 = java.lang.Math.min(r8, r5)
            L33:
                long r8 = r8 - r0
                r7.f86543m = r8
            L36:
                long r5 = C3.d0.e0(r0)
                long r8 = r7.f86537f
                int r0 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
                if (r0 == 0) goto L43
                long r8 = r8 + r5
                r7.f86537f = r8
            L43:
                long r8 = r7.f86538g
                int r0 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
                if (r0 == 0) goto L4c
                long r8 = r8 + r5
                r7.f86538g = r8
            L4c:
                return r7
        }
    }

    /* JADX INFO: renamed from: R3.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends java.io.IOException {
        public c(int r7) {
                r6 = this;
                r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r0 = r6
                r1 = r7
                r0.<init>(r1, r2, r4)
                return
        }

        public c(int r5, long r6, long r8) {
                r4 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Illegal clipping: "
                r0.<init>(r1)
                if (r5 == 0) goto L3e
                r1 = 1
                if (r5 == r1) goto L3b
                r2 = 2
                if (r5 == r2) goto L12
                java.lang.String r5 = "unknown"
                goto L40
            L12:
                r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r5 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
                if (r5 == 0) goto L20
                int r5 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
                if (r5 == 0) goto L20
                goto L21
            L20:
                r1 = 0
            L21:
                F3.m.y(r1)
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r1 = "start exceeds end. Start time: "
                r5.<init>(r1)
                r5.append(r6)
                java.lang.String r6 = ", End time: "
                r5.append(r6)
                r5.append(r8)
                java.lang.String r5 = r5.toString()
                goto L40
            L3b:
                java.lang.String r5 = "not seekable to start"
                goto L40
            L3e:
                java.lang.String r5 = "invalid period count"
            L40:
                r0.append(r5)
                java.lang.String r5 = r0.toString()
                r4.<init>(r5)
                return
        }
    }

    public C1855e(R3.C1855e.a r3) {
            r2 = this;
            R3.v r0 = r3.f16732a
            r2.<init>(r0)
            long r0 = r3.f16733b
            r2.l = r0
            long r0 = r3.f16734c
            r2.f16722m = r0
            boolean r0 = r3.f16735d
            r2.f16723n = r0
            boolean r0 = r3.f16736e
            r2.f16724o = r0
            boolean r0 = r3.f16737f
            r2.f16725p = r0
            boolean r3 = r3.f16738g
            r2.f16726q = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.f16727r = r3
            z3.M$d r3 = new z3.M$d
            r3.<init>()
            r2.f16728s = r3
            return
    }

    @Override // R3.V
    public final void A(p509z3.M r2) {
            r1 = this;
            R3.e$c r0 = r1.f16730u
            if (r0 == 0) goto L5
            return
        L5:
            r1.D(r2)
            return
    }

    public final void D(p509z3.M r18) {
            r17 = this;
            r1 = r17
            r2 = 0
            z3.M$d r0 = r1.f16728s
            r4 = r18
            r4.n(r2, r0)
            long r5 = r0.f86547q
            R3.e$b r3 = r1.f16729t
            java.util.ArrayList<R3.d> r10 = r1.f16727r
            long r7 = r1.f16722m
            r11 = -9223372036854775808
            if (r3 == 0) goto L30
            boolean r3 = r10.isEmpty()
            if (r3 != 0) goto L30
            boolean r3 = r1.f16724o
            if (r3 == 0) goto L21
            goto L30
        L21:
            long r13 = r1.f16731v
            long r13 = r13 - r5
            int r0 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r0 != 0) goto L29
            goto L2d
        L29:
            long r7 = r1.w
            long r11 = r7 - r5
        L2d:
            r7 = r11
        L2e:
            r5 = r13
            goto L66
        L30:
            boolean r3 = r1.f16725p
            long r13 = r1.l
            if (r3 == 0) goto L3c
            long r2 = r0.f86543m
            long r13 = r13 + r2
            long r2 = r2 + r7
        L3a:
            r15 = r11
            goto L3e
        L3c:
            r2 = r7
            goto L3a
        L3e:
            long r11 = r5 + r13
            r1.f16731v = r11
            int r0 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            if (r0 != 0) goto L48
            r11 = r15
            goto L4a
        L48:
            long r11 = r5 + r2
        L4a:
            r1.w = r11
            int r0 = r10.size()
            r5 = 0
        L51:
            if (r5 >= r0) goto L64
            java.lang.Object r6 = r10.get(r5)
            R3.d r6 = (R3.C1854d) r6
            long r7 = r1.f16731v
            long r11 = r1.w
            r6.f16716f = r7
            r6.f16717g = r11
            int r5 = r5 + 1
            goto L51
        L64:
            r7 = r2
            goto L2e
        L66:
            R3.e$b r3 = new R3.e$b     // Catch: R3.C1855e.c -> L73
            boolean r9 = r1.f16726q     // Catch: R3.C1855e.c -> L73
            r3.<init>(r4, r5, r7, r9)     // Catch: R3.C1855e.c -> L73
            r1.f16729t = r3     // Catch: R3.C1855e.c -> L73
            r1.s(r3)
            return
        L73:
            r0 = move-exception
            r1.f16730u = r0
            r2 = 0
        L77:
            int r0 = r10.size()
            if (r2 >= r0) goto L8a
            java.lang.Object r0 = r10.get(r2)
            R3.d r0 = (R3.C1854d) r0
            R3.e$c r3 = r1.f16730u
            r0.f16718h = r3
            int r2 = r2 + 1
            goto L77
        L8a:
            return
    }

    @Override // R3.InterfaceC1871v
    public final boolean g(p509z3.C7059w r3) {
            r2 = this;
            R3.v r2 = r2.f16700k
            z3.w r0 = r2.b()
            z3.w$d r0 = r0.f86993e
            z3.w$d r1 = r3.f86993e
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L18
            boolean r2 = r2.g(r3)
            if (r2 == 0) goto L18
            r2 = 1
            return r2
        L18:
            r2 = 0
            return r2
    }

    @Override // R3.InterfaceC1871v
    public final R3.InterfaceC1870u h(R3.InterfaceC1871v.b r8, V3.b r9, long r10) {
            r7 = this;
            R3.d r0 = new R3.d
            R3.v r1 = r7.f16700k
            R3.u r1 = r1.h(r8, r9, r10)
            long r3 = r7.f16731v
            long r5 = r7.w
            boolean r2 = r7.f16723n
            r0.<init>(r1, r2, r3, r5)
            java.util.ArrayList<R3.d> r7 = r7.f16727r
            r7.add(r0)
            return r0
    }

    @Override // R3.InterfaceC1871v
    public final void j(R3.InterfaceC1870u r3) {
            r2 = this;
            java.util.ArrayList<R3.d> r0 = r2.f16727r
            boolean r1 = r0.remove(r3)
            F3.m.y(r1)
            R3.d r3 = (R3.C1854d) r3
            R3.u r3 = r3.f16711a
            R3.v r1 = r2.f16700k
            r1.j(r3)
            boolean r3 = r0.isEmpty()
            if (r3 == 0) goto L26
            boolean r3 = r2.f16724o
            if (r3 != 0) goto L26
            R3.e$b r3 = r2.f16729t
            r3.getClass()
            z3.M r3 = r3.f16786e
            r2.D(r3)
        L26:
            return
    }

    @Override // R3.AbstractC1857g, R3.InterfaceC1871v
    public final void maybeThrowSourceInfoRefreshError() throws java.io.IOException {
            r1 = this;
            R3.e$c r0 = r1.f16730u
            if (r0 != 0) goto L8
            super.maybeThrowSourceInfoRefreshError()
            return
        L8:
            throw r0
    }

    @Override // R3.AbstractC1857g, R3.AbstractC1851a
    public final void t() {
            r1 = this;
            super.t()
            r0 = 0
            r1.f16730u = r0
            r1.f16729t = r0
            return
    }
}
