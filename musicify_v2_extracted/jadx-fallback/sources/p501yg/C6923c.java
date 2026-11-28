package p501yg;

/* JADX INFO: renamed from: yg.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6923c extends yg.F.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f85456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f85457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f85458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f85459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f85460e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f85461f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f85462g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f85463h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.util.List<yg.F.a.AbstractC0896a> f85464i;

    /* JADX INFO: renamed from: yg.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends yg.F.a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f85465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f85466b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f85467c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f85468d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f85469e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f85470f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f85471g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public java.lang.String f85472h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public java.util.List<yg.F.a.AbstractC0896a> f85473i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public byte f85474j;

        public final p501yg.C6923c a() {
                r15 = this;
                byte r0 = r15.f85474j
                r1 = 63
                if (r0 != r1) goto L21
                java.lang.String r4 = r15.f85466b
                if (r4 != 0) goto Lb
                goto L21
            Lb:
                yg.c r2 = new yg.c
                int r3 = r15.f85465a
                int r5 = r15.f85467c
                int r6 = r15.f85468d
                long r7 = r15.f85469e
                long r9 = r15.f85470f
                long r11 = r15.f85471g
                java.lang.String r13 = r15.f85472h
                java.util.List<yg.F$a$a> r14 = r15.f85473i
                r2.<init>(r3, r4, r5, r6, r7, r9, r11, r13, r14)
                return r2
            L21:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                byte r1 = r15.f85474j
                r1 = r1 & 1
                if (r1 != 0) goto L31
                java.lang.String r1 = " pid"
                r0.append(r1)
            L31:
                java.lang.String r1 = r15.f85466b
                if (r1 != 0) goto L3a
                java.lang.String r1 = " processName"
                r0.append(r1)
            L3a:
                byte r1 = r15.f85474j
                r1 = r1 & 2
                if (r1 != 0) goto L45
                java.lang.String r1 = " reasonCode"
                r0.append(r1)
            L45:
                byte r1 = r15.f85474j
                r1 = r1 & 4
                if (r1 != 0) goto L50
                java.lang.String r1 = " importance"
                r0.append(r1)
            L50:
                byte r1 = r15.f85474j
                r1 = r1 & 8
                if (r1 != 0) goto L5b
                java.lang.String r1 = " pss"
                r0.append(r1)
            L5b:
                byte r1 = r15.f85474j
                r1 = r1 & 16
                if (r1 != 0) goto L66
                java.lang.String r1 = " rss"
                r0.append(r1)
            L66:
                byte r15 = r15.f85474j
                r15 = r15 & 32
                if (r15 != 0) goto L71
                java.lang.String r15 = " timestamp"
                r0.append(r15)
            L71:
                java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
                java.lang.String r1 = "Missing required properties:"
                java.lang.String r0 = A3.f.d(r1, r0)
                r15.<init>(r0)
                throw r15
        }
    }

    public C6923c() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public C6923c(int r1, java.lang.String r2, int r3, int r4, long r5, long r7, long r9, java.lang.String r11, java.util.List r12) {
            r0 = this;
            r0.<init>()
            r0.f85456a = r1
            r0.f85457b = r2
            r0.f85458c = r3
            r0.f85459d = r4
            r0.f85460e = r5
            r0.f85461f = r7
            r0.f85462g = r9
            r0.f85463h = r11
            r0.f85464i = r12
            return
    }

    @Override // yg.F.a
    public final java.util.List<yg.F.a.AbstractC0896a> a() {
            r0 = this;
            java.util.List<yg.F$a$a> r0 = r0.f85464i
            return r0
    }

    @Override // yg.F.a
    public final int b() {
            r0 = this;
            int r0 = r0.f85459d
            return r0
    }

    @Override // yg.F.a
    public final int c() {
            r0 = this;
            int r0 = r0.f85456a
            return r0
    }

    @Override // yg.F.a
    public final java.lang.String d() {
            r0 = this;
            java.lang.String r0 = r0.f85457b
            return r0
    }

    @Override // yg.F.a
    public final long e() {
            r2 = this;
            long r0 = r2.f85460e
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r5 != r4) goto L4
            goto L76
        L4:
            boolean r0 = r5 instanceof yg.F.a
            if (r0 == 0) goto L78
            yg.F$a r5 = (yg.F.a) r5
            int r0 = r5.c()
            int r1 = r4.f85456a
            if (r1 != r0) goto L78
            java.lang.String r0 = r4.f85457b
            java.lang.String r1 = r5.d()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L78
            int r0 = r4.f85458c
            int r1 = r5.f()
            if (r0 != r1) goto L78
            int r0 = r4.f85459d
            int r1 = r5.b()
            if (r0 != r1) goto L78
            long r0 = r4.f85460e
            long r2 = r5.e()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L78
            long r0 = r4.f85461f
            long r2 = r5.g()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L78
            long r0 = r4.f85462g
            long r2 = r5.h()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L78
            java.lang.String r0 = r4.f85463h
            if (r0 != 0) goto L57
            java.lang.String r0 = r5.i()
            if (r0 != 0) goto L78
            goto L61
        L57:
            java.lang.String r1 = r5.i()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L78
        L61:
            java.util.List<yg.F$a$a> r4 = r4.f85464i
            if (r4 != 0) goto L6c
            java.util.List r4 = r5.a()
            if (r4 != 0) goto L78
            goto L76
        L6c:
            java.util.List r5 = r5.a()
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L78
        L76:
            r4 = 1
            return r4
        L78:
            r4 = 0
            return r4
    }

    @Override // yg.F.a
    public final int f() {
            r0 = this;
            int r0 = r0.f85458c
            return r0
    }

    @Override // yg.F.a
    public final long g() {
            r2 = this;
            long r0 = r2.f85461f
            return r0
    }

    @Override // yg.F.a
    public final long h() {
            r2 = this;
            long r0 = r2.f85462g
            return r0
    }

    public final int hashCode() {
            r7 = this;
            int r0 = r7.f85456a
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            java.lang.String r2 = r7.f85457b
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            int r2 = r7.f85458c
            r0 = r0 ^ r2
            int r0 = r0 * r1
            int r2 = r7.f85459d
            r0 = r0 ^ r2
            int r0 = r0 * r1
            long r2 = r7.f85460e
            r4 = 32
            long r5 = r2 >>> r4
            long r2 = r2 ^ r5
            int r2 = (int) r2
            r0 = r0 ^ r2
            int r0 = r0 * r1
            long r2 = r7.f85461f
            long r5 = r2 >>> r4
            long r2 = r2 ^ r5
            int r2 = (int) r2
            r0 = r0 ^ r2
            int r0 = r0 * r1
            long r2 = r7.f85462g
            long r4 = r2 >>> r4
            long r2 = r2 ^ r4
            int r2 = (int) r2
            r0 = r0 ^ r2
            int r0 = r0 * r1
            r2 = 0
            java.lang.String r3 = r7.f85463h
            if (r3 != 0) goto L38
            r3 = r2
            goto L3c
        L38:
            int r3 = r3.hashCode()
        L3c:
            r0 = r0 ^ r3
            int r0 = r0 * r1
            java.util.List<yg.F$a$a> r7 = r7.f85464i
            if (r7 != 0) goto L43
            goto L47
        L43:
            int r2 = r7.hashCode()
        L47:
            r7 = r0 ^ r2
            return r7
    }

    @Override // yg.F.a
    public final java.lang.String i() {
            r0 = this;
            java.lang.String r0 = r0.f85463h
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ApplicationExitInfo{pid="
            r0.<init>(r1)
            int r1 = r3.f85456a
            r0.append(r1)
            java.lang.String r1 = ", processName="
            r0.append(r1)
            java.lang.String r1 = r3.f85457b
            r0.append(r1)
            java.lang.String r1 = ", reasonCode="
            r0.append(r1)
            int r1 = r3.f85458c
            r0.append(r1)
            java.lang.String r1 = ", importance="
            r0.append(r1)
            int r1 = r3.f85459d
            r0.append(r1)
            java.lang.String r1 = ", pss="
            r0.append(r1)
            long r1 = r3.f85460e
            r0.append(r1)
            java.lang.String r1 = ", rss="
            r0.append(r1)
            long r1 = r3.f85461f
            r0.append(r1)
            java.lang.String r1 = ", timestamp="
            r0.append(r1)
            long r1 = r3.f85462g
            r0.append(r1)
            java.lang.String r1 = ", traceFile="
            r0.append(r1)
            java.lang.String r1 = r3.f85463h
            r0.append(r1)
            java.lang.String r1 = ", buildIdMappingForArch="
            r0.append(r1)
            java.util.List<yg.F$a$a> r3 = r3.f85464i
            r0.append(r3)
            java.lang.String r3 = "}"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
