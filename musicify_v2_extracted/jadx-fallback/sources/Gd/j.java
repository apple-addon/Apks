package Gd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j extends Gd.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Integer f5369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Gd.f f5370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f5372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f5373f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f5374g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Gd.m f5375h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Gd.g f5376i;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Gd.t.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Long f5377a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.Integer f5378b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gd.f f5379c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.Long f5380d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f5381e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public java.lang.String f5382f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public java.lang.Long f5383g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Gd.m f5384h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Gd.g f5385i;
    }

    public j(long r1, java.lang.Integer r3, Gd.f r4, long r5, byte[] r7, java.lang.String r8, long r9, Gd.m r11, Gd.g r12) {
            r0 = this;
            r0.<init>()
            r0.f5368a = r1
            r0.f5369b = r3
            r0.f5370c = r4
            r0.f5371d = r5
            r0.f5372e = r7
            r0.f5373f = r8
            r0.f5374g = r9
            r0.f5375h = r11
            r0.f5376i = r12
            return
    }

    @Override // Gd.t
    public final Gd.p a() {
            r0 = this;
            Gd.f r0 = r0.f5370c
            return r0
    }

    @Override // Gd.t
    public final java.lang.Integer b() {
            r0 = this;
            java.lang.Integer r0 = r0.f5369b
            return r0
    }

    @Override // Gd.t
    public final long c() {
            r2 = this;
            long r0 = r2.f5368a
            return r0
    }

    @Override // Gd.t
    public final long d() {
            r2 = this;
            long r0 = r2.f5371d
            return r0
    }

    @Override // Gd.t
    public final Gd.q e() {
            r0 = this;
            Gd.g r0 = r0.f5376i
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r5 != r4) goto L4
            goto La7
        L4:
            boolean r0 = r5 instanceof Gd.t
            if (r0 == 0) goto La9
            Gd.t r5 = (Gd.t) r5
            long r0 = r5.c()
            long r2 = r4.f5368a
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto La9
            java.lang.Integer r0 = r4.f5369b
            if (r0 != 0) goto L1f
            java.lang.Integer r0 = r5.b()
            if (r0 != 0) goto La9
            goto L29
        L1f:
            java.lang.Integer r1 = r5.b()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto La9
        L29:
            Gd.f r0 = r4.f5370c
            if (r0 != 0) goto L34
            Gd.p r0 = r5.a()
            if (r0 != 0) goto La9
            goto L3e
        L34:
            Gd.p r1 = r5.a()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto La9
        L3e:
            long r0 = r4.f5371d
            long r2 = r5.d()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto La9
            boolean r0 = r5 instanceof Gd.j
            if (r0 == 0) goto L52
            r0 = r5
            Gd.j r0 = (Gd.j) r0
            byte[] r0 = r0.f5372e
            goto L56
        L52:
            byte[] r0 = r5.g()
        L56:
            byte[] r1 = r4.f5372e
            boolean r0 = java.util.Arrays.equals(r1, r0)
            if (r0 == 0) goto La9
            java.lang.String r0 = r4.f5373f
            if (r0 != 0) goto L69
            java.lang.String r0 = r5.h()
            if (r0 != 0) goto La9
            goto L73
        L69:
            java.lang.String r1 = r5.h()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto La9
        L73:
            long r0 = r4.f5374g
            long r2 = r5.i()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto La9
            Gd.m r0 = r4.f5375h
            if (r0 != 0) goto L88
            Gd.w r0 = r5.f()
            if (r0 != 0) goto La9
            goto L92
        L88:
            Gd.w r1 = r5.f()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto La9
        L92:
            Gd.g r4 = r4.f5376i
            if (r4 != 0) goto L9d
            Gd.q r4 = r5.e()
            if (r4 != 0) goto La9
            goto La7
        L9d:
            Gd.q r5 = r5.e()
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto La9
        La7:
            r4 = 1
            return r4
        La9:
            r4 = 0
            return r4
    }

    @Override // Gd.t
    public final Gd.w f() {
            r0 = this;
            Gd.m r0 = r0.f5375h
            return r0
    }

    @Override // Gd.t
    public final byte[] g() {
            r0 = this;
            byte[] r0 = r0.f5372e
            return r0
    }

    @Override // Gd.t
    public final java.lang.String h() {
            r0 = this;
            java.lang.String r0 = r0.f5373f
            return r0
    }

    public final int hashCode() {
            r8 = this;
            long r0 = r8.f5368a
            r2 = 32
            long r3 = r0 >>> r2
            long r0 = r0 ^ r3
            int r0 = (int) r0
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            r3 = 0
            java.lang.Integer r4 = r8.f5369b
            if (r4 != 0) goto L14
            r4 = r3
            goto L18
        L14:
            int r4 = r4.hashCode()
        L18:
            r0 = r0 ^ r4
            int r0 = r0 * r1
            Gd.f r4 = r8.f5370c
            if (r4 != 0) goto L20
            r4 = r3
            goto L24
        L20:
            int r4 = r4.hashCode()
        L24:
            r0 = r0 ^ r4
            int r0 = r0 * r1
            long r4 = r8.f5371d
            long r6 = r4 >>> r2
            long r4 = r4 ^ r6
            int r4 = (int) r4
            r0 = r0 ^ r4
            int r0 = r0 * r1
            byte[] r4 = r8.f5372e
            int r4 = java.util.Arrays.hashCode(r4)
            r0 = r0 ^ r4
            int r0 = r0 * r1
            java.lang.String r4 = r8.f5373f
            if (r4 != 0) goto L3c
            r4 = r3
            goto L40
        L3c:
            int r4 = r4.hashCode()
        L40:
            r0 = r0 ^ r4
            int r0 = r0 * r1
            long r4 = r8.f5374g
            long r6 = r4 >>> r2
            long r4 = r4 ^ r6
            int r2 = (int) r4
            r0 = r0 ^ r2
            int r0 = r0 * r1
            Gd.m r2 = r8.f5375h
            if (r2 != 0) goto L50
            r2 = r3
            goto L54
        L50:
            int r2 = r2.hashCode()
        L54:
            r0 = r0 ^ r2
            int r0 = r0 * r1
            Gd.g r8 = r8.f5376i
            if (r8 != 0) goto L5b
            goto L5f
        L5b:
            int r3 = r8.hashCode()
        L5f:
            r8 = r0 ^ r3
            return r8
    }

    @Override // Gd.t
    public final long i() {
            r2 = this;
            long r0 = r2.f5374g
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LogEvent{eventTimeMs="
            r0.<init>(r1)
            long r1 = r3.f5368a
            r0.append(r1)
            java.lang.String r1 = ", eventCode="
            r0.append(r1)
            java.lang.Integer r1 = r3.f5369b
            r0.append(r1)
            java.lang.String r1 = ", complianceData="
            r0.append(r1)
            Gd.f r1 = r3.f5370c
            r0.append(r1)
            java.lang.String r1 = ", eventUptimeMs="
            r0.append(r1)
            long r1 = r3.f5371d
            r0.append(r1)
            java.lang.String r1 = ", sourceExtension="
            r0.append(r1)
            byte[] r1 = r3.f5372e
            java.lang.String r1 = java.util.Arrays.toString(r1)
            r0.append(r1)
            java.lang.String r1 = ", sourceExtensionJsonProto3="
            r0.append(r1)
            java.lang.String r1 = r3.f5373f
            r0.append(r1)
            java.lang.String r1 = ", timezoneOffsetSeconds="
            r0.append(r1)
            long r1 = r3.f5374g
            r0.append(r1)
            java.lang.String r1 = ", networkConnectionInfo="
            r0.append(r1)
            Gd.m r1 = r3.f5375h
            r0.append(r1)
            java.lang.String r1 = ", experimentIds="
            r0.append(r1)
            Gd.g r3 = r3.f5376i
            r0.append(r3)
            java.lang.String r3 = "}"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
