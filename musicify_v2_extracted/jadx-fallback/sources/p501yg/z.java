package p501yg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z extends yg.F.e.AbstractC0907e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f85626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f85627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f85628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f85629d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends yg.F.e.AbstractC0907e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f85630a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f85631b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.String f85632c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f85633d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte f85634e;

        public final p501yg.z a() {
                r4 = this;
                byte r0 = r4.f85634e
                r1 = 3
                if (r0 != r1) goto L18
                java.lang.String r0 = r4.f85631b
                if (r0 == 0) goto L18
                java.lang.String r1 = r4.f85632c
                if (r1 != 0) goto Le
                goto L18
            Le:
                yg.z r2 = new yg.z
                int r3 = r4.f85630a
                boolean r4 = r4.f85633d
                r2.<init>(r0, r1, r3, r4)
                return r2
            L18:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                byte r1 = r4.f85634e
                r1 = r1 & 1
                if (r1 != 0) goto L28
                java.lang.String r1 = " platform"
                r0.append(r1)
            L28:
                java.lang.String r1 = r4.f85631b
                if (r1 != 0) goto L31
                java.lang.String r1 = " version"
                r0.append(r1)
            L31:
                java.lang.String r1 = r4.f85632c
                if (r1 != 0) goto L3a
                java.lang.String r1 = " buildVersion"
                r0.append(r1)
            L3a:
                byte r4 = r4.f85634e
                r4 = r4 & 2
                if (r4 != 0) goto L45
                java.lang.String r4 = " jailbroken"
                r0.append(r4)
            L45:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r1 = "Missing required properties:"
                java.lang.String r0 = A3.f.d(r1, r0)
                r4.<init>(r0)
                throw r4
        }
    }

    public z(java.lang.String r1, java.lang.String r2, int r3, boolean r4) {
            r0 = this;
            r0.<init>()
            r0.f85626a = r3
            r0.f85627b = r1
            r0.f85628c = r2
            r0.f85629d = r4
            return
    }

    @Override // yg.F.e.AbstractC0907e
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.f85628c
            return r0
    }

    @Override // yg.F.e.AbstractC0907e
    public final int b() {
            r0 = this;
            int r0 = r0.f85626a
            return r0
    }

    @Override // yg.F.e.AbstractC0907e
    public final java.lang.String c() {
            r0 = this;
            java.lang.String r0 = r0.f85627b
            return r0
    }

    @Override // yg.F.e.AbstractC0907e
    public final boolean d() {
            r0 = this;
            boolean r0 = r0.f85629d
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L31
        L3:
            boolean r0 = r3 instanceof yg.F.e.AbstractC0907e
            if (r0 == 0) goto L33
            yg.F$e$e r3 = (yg.F.e.AbstractC0907e) r3
            int r0 = r3.b()
            int r1 = r2.f85626a
            if (r1 != r0) goto L33
            java.lang.String r0 = r2.f85627b
            java.lang.String r1 = r3.c()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L33
            java.lang.String r0 = r2.f85628c
            java.lang.String r1 = r3.a()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L33
            boolean r2 = r2.f85629d
            boolean r3 = r3.d()
            if (r2 != r3) goto L33
        L31:
            r2 = 1
            return r2
        L33:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            int r0 = r3.f85626a
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            java.lang.String r2 = r3.f85627b
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            java.lang.String r2 = r3.f85628c
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            boolean r3 = r3.f85629d
            if (r3 == 0) goto L1e
            r3 = 1231(0x4cf, float:1.725E-42)
            goto L20
        L1e:
            r3 = 1237(0x4d5, float:1.733E-42)
        L20:
            r3 = r3 ^ r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "OperatingSystem{platform="
            r0.<init>(r1)
            int r1 = r2.f85626a
            r0.append(r1)
            java.lang.String r1 = ", version="
            r0.append(r1)
            java.lang.String r1 = r2.f85627b
            r0.append(r1)
            java.lang.String r1 = ", buildVersion="
            r0.append(r1)
            java.lang.String r1 = r2.f85628c
            r0.append(r1)
            java.lang.String r1 = ", jailbroken="
            r0.append(r1)
            boolean r2 = r2.f85629d
            java.lang.String r1 = "}"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }
}
