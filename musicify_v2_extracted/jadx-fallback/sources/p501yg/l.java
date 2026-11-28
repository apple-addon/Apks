package p501yg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends yg.F.e.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f85532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f85533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final yg.F.e.d.a f85534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final yg.F.e.d.c f85535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final yg.F.e.d.AbstractC0905d f85536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final yg.F.e.d.f f85537f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends yg.F.e.d.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f85538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f85539b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public yg.F.e.d.a f85540c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public yg.F.e.d.c f85541d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public yg.F.e.d.AbstractC0905d f85542e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public yg.F.e.d.f f85543f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public byte f85544g;

        public final p501yg.l a() {
                r10 = this;
                byte r0 = r10.f85544g
                r1 = 1
                if (r0 != r1) goto L1e
                java.lang.String r5 = r10.f85539b
                if (r5 == 0) goto L1e
                yg.F$e$d$a r6 = r10.f85540c
                if (r6 == 0) goto L1e
                yg.F$e$d$c r7 = r10.f85541d
                if (r7 != 0) goto L12
                goto L1e
            L12:
                yg.l r2 = new yg.l
                long r3 = r10.f85538a
                yg.F$e$d$d r8 = r10.f85542e
                yg.F$e$d$f r9 = r10.f85543f
                r2.<init>(r3, r5, r6, r7, r8, r9)
                return r2
            L1e:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                byte r2 = r10.f85544g
                r1 = r1 & r2
                if (r1 != 0) goto L2d
                java.lang.String r1 = " timestamp"
                r0.append(r1)
            L2d:
                java.lang.String r1 = r10.f85539b
                if (r1 != 0) goto L36
                java.lang.String r1 = " type"
                r0.append(r1)
            L36:
                yg.F$e$d$a r1 = r10.f85540c
                if (r1 != 0) goto L3f
                java.lang.String r1 = " app"
                r0.append(r1)
            L3f:
                yg.F$e$d$c r10 = r10.f85541d
                if (r10 != 0) goto L48
                java.lang.String r10 = " device"
                r0.append(r10)
            L48:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r1 = "Missing required properties:"
                java.lang.String r0 = A3.f.d(r1, r0)
                r10.<init>(r0)
                throw r10
        }
    }

    public l(long r1, java.lang.String r3, yg.F.e.d.a r4, yg.F.e.d.c r5, yg.F.e.d.AbstractC0905d r6, yg.F.e.d.f r7) {
            r0 = this;
            r0.<init>()
            r0.f85532a = r1
            r0.f85533b = r3
            r0.f85534c = r4
            r0.f85535d = r5
            r0.f85536e = r6
            r0.f85537f = r7
            return
    }

    @Override // yg.F.e.d
    public final yg.F.e.d.a a() {
            r0 = this;
            yg.F$e$d$a r0 = r0.f85534c
            return r0
    }

    @Override // yg.F.e.d
    public final yg.F.e.d.c b() {
            r0 = this;
            yg.F$e$d$c r0 = r0.f85535d
            return r0
    }

    @Override // yg.F.e.d
    public final yg.F.e.d.AbstractC0905d c() {
            r0 = this;
            yg.F$e$d$d r0 = r0.f85536e
            return r0
    }

    @Override // yg.F.e.d
    public final yg.F.e.d.f d() {
            r0 = this;
            yg.F$e$d$f r0 = r0.f85537f
            return r0
    }

    @Override // yg.F.e.d
    public final long e() {
            r2 = this;
            long r0 = r2.f85532a
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r5 != r4) goto L3
            goto L61
        L3:
            boolean r0 = r5 instanceof yg.F.e.d
            if (r0 == 0) goto L63
            yg.F$e$d r5 = (yg.F.e.d) r5
            long r0 = r5.e()
            long r2 = r4.f85532a
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L63
            java.lang.String r0 = r4.f85533b
            java.lang.String r1 = r5.f()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L63
            yg.F$e$d$a r0 = r4.f85534c
            yg.F$e$d$a r1 = r5.a()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L63
            yg.F$e$d$c r0 = r4.f85535d
            yg.F$e$d$c r1 = r5.b()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L63
            yg.F$e$d$d r0 = r4.f85536e
            if (r0 != 0) goto L42
            yg.F$e$d$d r0 = r5.c()
            if (r0 != 0) goto L63
            goto L4c
        L42:
            yg.F$e$d$d r1 = r5.c()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L63
        L4c:
            yg.F$e$d$f r4 = r4.f85537f
            if (r4 != 0) goto L57
            yg.F$e$d$f r4 = r5.d()
            if (r4 != 0) goto L63
            goto L61
        L57:
            yg.F$e$d$f r5 = r5.d()
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L63
        L61:
            r4 = 1
            return r4
        L63:
            r4 = 0
            return r4
    }

    @Override // yg.F.e.d
    public final java.lang.String f() {
            r0 = this;
            java.lang.String r0 = r0.f85533b
            return r0
    }

    public final yg.l.a g() {
            r3 = this;
            yg.l$a r0 = new yg.l$a
            r0.<init>()
            long r1 = r3.f85532a
            r0.f85538a = r1
            java.lang.String r1 = r3.f85533b
            r0.f85539b = r1
            yg.F$e$d$a r1 = r3.f85534c
            r0.f85540c = r1
            yg.F$e$d$c r1 = r3.f85535d
            r0.f85541d = r1
            yg.F$e$d$d r1 = r3.f85536e
            r0.f85542e = r1
            yg.F$e$d$f r3 = r3.f85537f
            r0.f85543f = r3
            r3 = 1
            r0.f85544g = r3
            return r0
    }

    public final int hashCode() {
            r5 = this;
            r0 = 32
            long r1 = r5.f85532a
            long r3 = r1 >>> r0
            long r0 = r3 ^ r1
            int r0 = (int) r0
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            java.lang.String r2 = r5.f85533b
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            yg.F$e$d$a r2 = r5.f85534c
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            yg.F$e$d$c r2 = r5.f85535d
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            r2 = 0
            yg.F$e$d$d r3 = r5.f85536e
            if (r3 != 0) goto L2d
            r3 = r2
            goto L31
        L2d:
            int r3 = r3.hashCode()
        L31:
            r0 = r0 ^ r3
            int r0 = r0 * r1
            yg.F$e$d$f r5 = r5.f85537f
            if (r5 != 0) goto L38
            goto L3c
        L38:
            int r2 = r5.hashCode()
        L3c:
            r5 = r0 ^ r2
            return r5
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Event{timestamp="
            r0.<init>(r1)
            long r1 = r3.f85532a
            r0.append(r1)
            java.lang.String r1 = ", type="
            r0.append(r1)
            java.lang.String r1 = r3.f85533b
            r0.append(r1)
            java.lang.String r1 = ", app="
            r0.append(r1)
            yg.F$e$d$a r1 = r3.f85534c
            r0.append(r1)
            java.lang.String r1 = ", device="
            r0.append(r1)
            yg.F$e$d$c r1 = r3.f85535d
            r0.append(r1)
            java.lang.String r1 = ", log="
            r0.append(r1)
            yg.F$e$d$d r1 = r3.f85536e
            r0.append(r1)
            java.lang.String r1 = ", rollouts="
            r0.append(r1)
            yg.F$e$d$f r3 = r3.f85537f
            r0.append(r3)
            java.lang.String r3 = "}"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
