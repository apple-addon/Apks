package p501yg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends yg.F.e.d.a.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f85591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f85592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f85593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f85594d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends yg.F.e.d.a.c.AbstractC0904a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f85595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f85596b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f85597c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f85598d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte f85599e;

        public final p501yg.t a() {
                r4 = this;
                byte r0 = r4.f85599e
                r1 = 7
                if (r0 != r1) goto L16
                java.lang.String r0 = r4.f85595a
                if (r0 != 0) goto La
                goto L16
            La:
                yg.t r1 = new yg.t
                int r2 = r4.f85596b
                int r3 = r4.f85597c
                boolean r4 = r4.f85598d
                r1.<init>(r0, r2, r3, r4)
                return r1
            L16:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = r4.f85595a
                if (r1 != 0) goto L24
                java.lang.String r1 = " processName"
                r0.append(r1)
            L24:
                byte r1 = r4.f85599e
                r1 = r1 & 1
                if (r1 != 0) goto L2f
                java.lang.String r1 = " pid"
                r0.append(r1)
            L2f:
                byte r1 = r4.f85599e
                r1 = r1 & 2
                if (r1 != 0) goto L3a
                java.lang.String r1 = " importance"
                r0.append(r1)
            L3a:
                byte r4 = r4.f85599e
                r4 = r4 & 4
                if (r4 != 0) goto L45
                java.lang.String r4 = " defaultProcess"
                r0.append(r4)
            L45:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r1 = "Missing required properties:"
                java.lang.String r0 = A3.f.d(r1, r0)
                r4.<init>(r0)
                throw r4
        }
    }

    public t(java.lang.String r1, int r2, int r3, boolean r4) {
            r0 = this;
            r0.<init>()
            r0.f85591a = r1
            r0.f85592b = r2
            r0.f85593c = r3
            r0.f85594d = r4
            return
    }

    @Override // yg.F.e.d.a.c
    public final int a() {
            r0 = this;
            int r0 = r0.f85593c
            return r0
    }

    @Override // yg.F.e.d.a.c
    public final int b() {
            r0 = this;
            int r0 = r0.f85592b
            return r0
    }

    @Override // yg.F.e.d.a.c
    public final java.lang.String c() {
            r0 = this;
            java.lang.String r0 = r0.f85591a
            return r0
    }

    @Override // yg.F.e.d.a.c
    public final boolean d() {
            r0 = this;
            boolean r0 = r0.f85594d
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L2d
        L3:
            boolean r0 = r3 instanceof yg.F.e.d.a.c
            if (r0 == 0) goto L2f
            yg.F$e$d$a$c r3 = (yg.F.e.d.a.c) r3
            java.lang.String r0 = r3.c()
            java.lang.String r1 = r2.f85591a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2f
            int r0 = r2.f85592b
            int r1 = r3.b()
            if (r0 != r1) goto L2f
            int r0 = r2.f85593c
            int r1 = r3.a()
            if (r0 != r1) goto L2f
            boolean r2 = r2.f85594d
            boolean r3 = r3.d()
            if (r2 != r3) goto L2f
        L2d:
            r2 = 1
            return r2
        L2f:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f85591a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            int r2 = r3.f85592b
            r0 = r0 ^ r2
            int r0 = r0 * r1
            int r2 = r3.f85593c
            r0 = r0 ^ r2
            int r0 = r0 * r1
            boolean r3 = r3.f85594d
            if (r3 == 0) goto L1a
            r3 = 1231(0x4cf, float:1.725E-42)
            goto L1c
        L1a:
            r3 = 1237(0x4d5, float:1.733E-42)
        L1c:
            r3 = r3 ^ r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ProcessDetails{processName="
            r0.<init>(r1)
            java.lang.String r1 = r2.f85591a
            r0.append(r1)
            java.lang.String r1 = ", pid="
            r0.append(r1)
            int r1 = r2.f85592b
            r0.append(r1)
            java.lang.String r1 = ", importance="
            r0.append(r1)
            int r1 = r2.f85593c
            r0.append(r1)
            java.lang.String r1 = ", defaultProcess="
            r0.append(r1)
            boolean r2 = r2.f85594d
            java.lang.String r1 = "}"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }
}
