package p501yg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w extends yg.F.e.d.AbstractC0906e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p501yg.x f85614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f85615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f85616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f85617d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends yg.F.e.d.AbstractC0906e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p501yg.x f85618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f85619b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.String f85620c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f85621d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte f85622e;

        public final p501yg.w a() {
                r8 = this;
                byte r0 = r8.f85622e
                r1 = 1
                if (r0 != r1) goto L1a
                yg.x r3 = r8.f85618a
                if (r3 == 0) goto L1a
                java.lang.String r4 = r8.f85619b
                if (r4 == 0) goto L1a
                java.lang.String r5 = r8.f85620c
                if (r5 != 0) goto L12
                goto L1a
            L12:
                yg.w r2 = new yg.w
                long r6 = r8.f85621d
                r2.<init>(r3, r4, r5, r6)
                return r2
            L1a:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                yg.x r2 = r8.f85618a
                if (r2 != 0) goto L28
                java.lang.String r2 = " rolloutVariant"
                r0.append(r2)
            L28:
                java.lang.String r2 = r8.f85619b
                if (r2 != 0) goto L31
                java.lang.String r2 = " parameterKey"
                r0.append(r2)
            L31:
                java.lang.String r2 = r8.f85620c
                if (r2 != 0) goto L3a
                java.lang.String r2 = " parameterValue"
                r0.append(r2)
            L3a:
                byte r8 = r8.f85622e
                r8 = r8 & r1
                if (r8 != 0) goto L44
                java.lang.String r8 = " templateVersion"
                r0.append(r8)
            L44:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r1 = "Missing required properties:"
                java.lang.String r0 = A3.f.d(r1, r0)
                r8.<init>(r0)
                throw r8
        }
    }

    public w(p501yg.x r1, java.lang.String r2, java.lang.String r3, long r4) {
            r0 = this;
            r0.<init>()
            r0.f85614a = r1
            r0.f85615b = r2
            r0.f85616c = r3
            r0.f85617d = r4
            return
    }

    @Override // yg.F.e.d.AbstractC0906e
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.f85615b
            return r0
    }

    @Override // yg.F.e.d.AbstractC0906e
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = r0.f85616c
            return r0
    }

    @Override // yg.F.e.d.AbstractC0906e
    public final yg.F.e.d.AbstractC0906e.b c() {
            r0 = this;
            yg.x r0 = r0.f85614a
            return r0
    }

    @Override // yg.F.e.d.AbstractC0906e
    public final long d() {
            r2 = this;
            long r0 = r2.f85617d
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L37
        L3:
            boolean r0 = r3 instanceof yg.F.e.d.AbstractC0906e
            if (r0 == 0) goto L39
            yg.F$e$d$e r3 = (yg.F.e.d.AbstractC0906e) r3
            yg.F$e$d$e$b r0 = r3.c()
            yg.x r1 = r2.f85614a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L39
            java.lang.String r0 = r2.f85615b
            java.lang.String r1 = r3.a()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L39
            java.lang.String r0 = r2.f85616c
            java.lang.String r1 = r3.b()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L39
            long r0 = r2.f85617d
            long r2 = r3.d()
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L39
        L37:
            r2 = 1
            return r2
        L39:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r5 = this;
            yg.x r0 = r5.f85614a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            java.lang.String r2 = r5.f85615b
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            java.lang.String r2 = r5.f85616c
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            long r1 = r5.f85617d
            r5 = 32
            long r3 = r1 >>> r5
            long r1 = r1 ^ r3
            int r5 = (int) r1
            r5 = r5 ^ r0
            return r5
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RolloutAssignment{rolloutVariant="
            r0.<init>(r1)
            yg.x r1 = r3.f85614a
            r0.append(r1)
            java.lang.String r1 = ", parameterKey="
            r0.append(r1)
            java.lang.String r1 = r3.f85615b
            r0.append(r1)
            java.lang.String r1 = ", parameterValue="
            r0.append(r1)
            java.lang.String r1 = r3.f85616c
            r0.append(r1)
            java.lang.String r1 = ", templateVersion="
            r0.append(r1)
            long r1 = r3.f85617d
            java.lang.String r3 = "}"
            java.lang.String r3 = F9.k.b(r1, r3, r0)
            return r3
    }
}
