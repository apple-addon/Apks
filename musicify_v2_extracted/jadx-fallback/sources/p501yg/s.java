package p501yg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s extends yg.F.e.d.a.b.AbstractC0901d.AbstractC0902a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f85580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f85581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f85582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f85583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f85584e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends yg.F.e.d.a.b.AbstractC0901d.AbstractC0902a.AbstractC0903a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f85585a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f85586b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.String f85587c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f85588d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f85589e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public byte f85590f;

        public final p501yg.s a() {
                r10 = this;
                byte r0 = r10.f85590f
                r1 = 7
                if (r0 != r1) goto L18
                java.lang.String r5 = r10.f85586b
                if (r5 != 0) goto La
                goto L18
            La:
                yg.s r2 = new yg.s
                long r3 = r10.f85585a
                java.lang.String r6 = r10.f85587c
                long r7 = r10.f85588d
                int r9 = r10.f85589e
                r2.<init>(r3, r5, r6, r7, r9)
                return r2
            L18:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                byte r1 = r10.f85590f
                r1 = r1 & 1
                if (r1 != 0) goto L28
                java.lang.String r1 = " pc"
                r0.append(r1)
            L28:
                java.lang.String r1 = r10.f85586b
                if (r1 != 0) goto L31
                java.lang.String r1 = " symbol"
                r0.append(r1)
            L31:
                byte r1 = r10.f85590f
                r1 = r1 & 2
                if (r1 != 0) goto L3c
                java.lang.String r1 = " offset"
                r0.append(r1)
            L3c:
                byte r10 = r10.f85590f
                r10 = r10 & 4
                if (r10 != 0) goto L47
                java.lang.String r10 = " importance"
                r0.append(r10)
            L47:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r1 = "Missing required properties:"
                java.lang.String r0 = A3.f.d(r1, r0)
                r10.<init>(r0)
                throw r10
        }
    }

    public s(long r1, java.lang.String r3, java.lang.String r4, long r5, int r7) {
            r0 = this;
            r0.<init>()
            r0.f85580a = r1
            r0.f85581b = r3
            r0.f85582c = r4
            r0.f85583d = r5
            r0.f85584e = r7
            return
    }

    @Override // yg.F.e.d.a.b.AbstractC0901d.AbstractC0902a
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.f85582c
            return r0
    }

    @Override // yg.F.e.d.a.b.AbstractC0901d.AbstractC0902a
    public final int b() {
            r0 = this;
            int r0 = r0.f85584e
            return r0
    }

    @Override // yg.F.e.d.a.b.AbstractC0901d.AbstractC0902a
    public final long c() {
            r2 = this;
            long r0 = r2.f85583d
            return r0
    }

    @Override // yg.F.e.d.a.b.AbstractC0901d.AbstractC0902a
    public final long d() {
            r2 = this;
            long r0 = r2.f85580a
            return r0
    }

    @Override // yg.F.e.d.a.b.AbstractC0901d.AbstractC0902a
    public final java.lang.String e() {
            r0 = this;
            java.lang.String r0 = r0.f85581b
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r5 != r4) goto L3
            goto L46
        L3:
            boolean r0 = r5 instanceof yg.F.e.d.a.b.AbstractC0901d.AbstractC0902a
            if (r0 == 0) goto L48
            yg.F$e$d$a$b$d$a r5 = (yg.F.e.d.a.b.AbstractC0901d.AbstractC0902a) r5
            long r0 = r5.d()
            long r2 = r4.f85580a
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L48
            java.lang.String r0 = r4.f85581b
            java.lang.String r1 = r5.e()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L48
            java.lang.String r0 = r4.f85582c
            if (r0 != 0) goto L2a
            java.lang.String r0 = r5.a()
            if (r0 != 0) goto L48
            goto L34
        L2a:
            java.lang.String r1 = r5.a()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L48
        L34:
            long r0 = r4.f85583d
            long r2 = r5.c()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L48
            int r4 = r4.f85584e
            int r5 = r5.b()
            if (r4 != r5) goto L48
        L46:
            r4 = 1
            return r4
        L48:
            r4 = 0
            return r4
    }

    public final int hashCode() {
            r7 = this;
            long r0 = r7.f85580a
            r2 = 32
            long r3 = r0 >>> r2
            long r0 = r0 ^ r3
            int r0 = (int) r0
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            java.lang.String r3 = r7.f85581b
            int r3 = r3.hashCode()
            r0 = r0 ^ r3
            int r0 = r0 * r1
            java.lang.String r3 = r7.f85582c
            if (r3 != 0) goto L1b
            r3 = 0
            goto L1f
        L1b:
            int r3 = r3.hashCode()
        L1f:
            r0 = r0 ^ r3
            int r0 = r0 * r1
            long r3 = r7.f85583d
            long r5 = r3 >>> r2
            long r2 = r5 ^ r3
            int r2 = (int) r2
            r0 = r0 ^ r2
            int r0 = r0 * r1
            int r7 = r7.f85584e
            r7 = r7 ^ r0
            return r7
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Frame{pc="
            r0.<init>(r1)
            long r1 = r3.f85580a
            r0.append(r1)
            java.lang.String r1 = ", symbol="
            r0.append(r1)
            java.lang.String r1 = r3.f85581b
            r0.append(r1)
            java.lang.String r1 = ", file="
            r0.append(r1)
            java.lang.String r1 = r3.f85582c
            r0.append(r1)
            java.lang.String r1 = ", offset="
            r0.append(r1)
            long r1 = r3.f85583d
            r0.append(r1)
            java.lang.String r1 = ", importance="
            r0.append(r1)
            int r3 = r3.f85584e
            java.lang.String r1 = "}"
            java.lang.String r3 = G8.m.b(r3, r1, r0)
            return r3
    }
}
