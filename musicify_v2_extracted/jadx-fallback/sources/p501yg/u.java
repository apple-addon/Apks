package p501yg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends yg.F.e.d.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Double f85600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f85601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f85602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f85603d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f85604e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f85605f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends yg.F.e.d.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Double f85606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f85607b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f85608c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f85609d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f85610e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f85611f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public byte f85612g;

        public final p501yg.u a() {
                r10 = this;
                byte r0 = r10.f85612g
                r1 = 31
                if (r0 == r1) goto L4e
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                byte r1 = r10.f85612g
                r1 = r1 & 1
                if (r1 != 0) goto L16
                java.lang.String r1 = " batteryVelocity"
                r0.append(r1)
            L16:
                byte r1 = r10.f85612g
                r1 = r1 & 2
                if (r1 != 0) goto L21
                java.lang.String r1 = " proximityOn"
                r0.append(r1)
            L21:
                byte r1 = r10.f85612g
                r1 = r1 & 4
                if (r1 != 0) goto L2c
                java.lang.String r1 = " orientation"
                r0.append(r1)
            L2c:
                byte r1 = r10.f85612g
                r1 = r1 & 8
                if (r1 != 0) goto L37
                java.lang.String r1 = " ramUsed"
                r0.append(r1)
            L37:
                byte r10 = r10.f85612g
                r10 = r10 & 16
                if (r10 != 0) goto L42
                java.lang.String r10 = " diskUsed"
                r0.append(r10)
            L42:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r1 = "Missing required properties:"
                java.lang.String r0 = A3.f.d(r1, r0)
                r10.<init>(r0)
                throw r10
            L4e:
                yg.u r1 = new yg.u
                java.lang.Double r2 = r10.f85606a
                int r3 = r10.f85607b
                boolean r4 = r10.f85608c
                int r5 = r10.f85609d
                long r6 = r10.f85610e
                long r8 = r10.f85611f
                r1.<init>(r2, r3, r4, r5, r6, r8)
                return r1
        }
    }

    public u(java.lang.Double r1, int r2, boolean r3, int r4, long r5, long r7) {
            r0 = this;
            r0.<init>()
            r0.f85600a = r1
            r0.f85601b = r2
            r0.f85602c = r3
            r0.f85603d = r4
            r0.f85604e = r5
            r0.f85605f = r7
            return
    }

    @Override // yg.F.e.d.c
    public final java.lang.Double a() {
            r0 = this;
            java.lang.Double r0 = r0.f85600a
            return r0
    }

    @Override // yg.F.e.d.c
    public final int b() {
            r0 = this;
            int r0 = r0.f85601b
            return r0
    }

    @Override // yg.F.e.d.c
    public final long c() {
            r2 = this;
            long r0 = r2.f85605f
            return r0
    }

    @Override // yg.F.e.d.c
    public final int d() {
            r0 = this;
            int r0 = r0.f85603d
            return r0
    }

    @Override // yg.F.e.d.c
    public final long e() {
            r2 = this;
            long r0 = r2.f85604e
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r5 != r4) goto L3
            goto L4a
        L3:
            boolean r0 = r5 instanceof yg.F.e.d.c
            if (r0 == 0) goto L4c
            yg.F$e$d$c r5 = (yg.F.e.d.c) r5
            java.lang.Double r0 = r4.f85600a
            if (r0 != 0) goto L14
            java.lang.Double r0 = r5.a()
            if (r0 != 0) goto L4c
            goto L1e
        L14:
            java.lang.Double r1 = r5.a()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L4c
        L1e:
            int r0 = r5.b()
            int r1 = r4.f85601b
            if (r1 != r0) goto L4c
            boolean r0 = r4.f85602c
            boolean r1 = r5.f()
            if (r0 != r1) goto L4c
            int r0 = r4.f85603d
            int r1 = r5.d()
            if (r0 != r1) goto L4c
            long r0 = r4.f85604e
            long r2 = r5.e()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L4c
            long r0 = r4.f85605f
            long r4 = r5.c()
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 != 0) goto L4c
        L4a:
            r4 = 1
            return r4
        L4c:
            r4 = 0
            return r4
    }

    @Override // yg.F.e.d.c
    public final boolean f() {
            r0 = this;
            boolean r0 = r0.f85602c
            return r0
    }

    public final int hashCode() {
            r7 = this;
            java.lang.Double r0 = r7.f85600a
            if (r0 != 0) goto L6
            r0 = 0
            goto La
        L6:
            int r0 = r0.hashCode()
        La:
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            int r2 = r7.f85601b
            r0 = r0 ^ r2
            int r0 = r0 * r1
            boolean r2 = r7.f85602c
            if (r2 == 0) goto L1a
            r2 = 1231(0x4cf, float:1.725E-42)
            goto L1c
        L1a:
            r2 = 1237(0x4d5, float:1.733E-42)
        L1c:
            r0 = r0 ^ r2
            int r0 = r0 * r1
            int r2 = r7.f85603d
            r0 = r0 ^ r2
            int r0 = r0 * r1
            long r2 = r7.f85604e
            r4 = 32
            long r5 = r2 >>> r4
            long r2 = r2 ^ r5
            int r2 = (int) r2
            r0 = r0 ^ r2
            int r0 = r0 * r1
            long r1 = r7.f85605f
            long r3 = r1 >>> r4
            long r1 = r1 ^ r3
            int r7 = (int) r1
            r7 = r7 ^ r0
            return r7
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Device{batteryLevel="
            r0.<init>(r1)
            java.lang.Double r1 = r3.f85600a
            r0.append(r1)
            java.lang.String r1 = ", batteryVelocity="
            r0.append(r1)
            int r1 = r3.f85601b
            r0.append(r1)
            java.lang.String r1 = ", proximityOn="
            r0.append(r1)
            boolean r1 = r3.f85602c
            r0.append(r1)
            java.lang.String r1 = ", orientation="
            r0.append(r1)
            int r1 = r3.f85603d
            r0.append(r1)
            java.lang.String r1 = ", ramUsed="
            r0.append(r1)
            long r1 = r3.f85604e
            r0.append(r1)
            java.lang.String r1 = ", diskUsed="
            r0.append(r1)
            long r1 = r3.f85605f
            java.lang.String r3 = "}"
            java.lang.String r3 = F9.k.b(r1, r3, r0)
            return r3
    }
}
