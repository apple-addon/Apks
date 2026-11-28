package p501yg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends yg.F.e.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f85513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f85514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f85515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f85516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f85517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f85518f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f85519g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f85520h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.lang.String f85521i;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends yg.F.e.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f85522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f85523b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f85524c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f85525d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f85526e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f85527f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f85528g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public java.lang.String f85529h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public java.lang.String f85530i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public byte f85531j;

        public final p501yg.k a() {
                r14 = this;
                byte r0 = r14.f85531j
                r1 = 63
                if (r0 != r1) goto L25
                java.lang.String r4 = r14.f85523b
                if (r4 == 0) goto L25
                java.lang.String r12 = r14.f85529h
                if (r12 == 0) goto L25
                java.lang.String r13 = r14.f85530i
                if (r13 != 0) goto L13
                goto L25
            L13:
                yg.k r2 = new yg.k
                int r3 = r14.f85522a
                int r5 = r14.f85524c
                long r6 = r14.f85525d
                long r8 = r14.f85526e
                boolean r10 = r14.f85527f
                int r11 = r14.f85528g
                r2.<init>(r3, r4, r5, r6, r8, r10, r11, r12, r13)
                return r2
            L25:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                byte r1 = r14.f85531j
                r1 = r1 & 1
                if (r1 != 0) goto L35
                java.lang.String r1 = " arch"
                r0.append(r1)
            L35:
                java.lang.String r1 = r14.f85523b
                if (r1 != 0) goto L3e
                java.lang.String r1 = " model"
                r0.append(r1)
            L3e:
                byte r1 = r14.f85531j
                r1 = r1 & 2
                if (r1 != 0) goto L49
                java.lang.String r1 = " cores"
                r0.append(r1)
            L49:
                byte r1 = r14.f85531j
                r1 = r1 & 4
                if (r1 != 0) goto L54
                java.lang.String r1 = " ram"
                r0.append(r1)
            L54:
                byte r1 = r14.f85531j
                r1 = r1 & 8
                if (r1 != 0) goto L5f
                java.lang.String r1 = " diskSpace"
                r0.append(r1)
            L5f:
                byte r1 = r14.f85531j
                r1 = r1 & 16
                if (r1 != 0) goto L6a
                java.lang.String r1 = " simulator"
                r0.append(r1)
            L6a:
                byte r1 = r14.f85531j
                r1 = r1 & 32
                if (r1 != 0) goto L75
                java.lang.String r1 = " state"
                r0.append(r1)
            L75:
                java.lang.String r1 = r14.f85529h
                if (r1 != 0) goto L7e
                java.lang.String r1 = " manufacturer"
                r0.append(r1)
            L7e:
                java.lang.String r14 = r14.f85530i
                if (r14 != 0) goto L87
                java.lang.String r14 = " modelClass"
                r0.append(r14)
            L87:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r1 = "Missing required properties:"
                java.lang.String r0 = A3.f.d(r1, r0)
                r14.<init>(r0)
                throw r14
        }
    }

    public k(int r1, java.lang.String r2, int r3, long r4, long r6, boolean r8, int r9, java.lang.String r10, java.lang.String r11) {
            r0 = this;
            r0.<init>()
            r0.f85513a = r1
            r0.f85514b = r2
            r0.f85515c = r3
            r0.f85516d = r4
            r0.f85517e = r6
            r0.f85518f = r8
            r0.f85519g = r9
            r0.f85520h = r10
            r0.f85521i = r11
            return
    }

    @Override // yg.F.e.c
    public final int a() {
            r0 = this;
            int r0 = r0.f85513a
            return r0
    }

    @Override // yg.F.e.c
    public final int b() {
            r0 = this;
            int r0 = r0.f85515c
            return r0
    }

    @Override // yg.F.e.c
    public final long c() {
            r2 = this;
            long r0 = r2.f85517e
            return r0
    }

    @Override // yg.F.e.c
    public final java.lang.String d() {
            r0 = this;
            java.lang.String r0 = r0.f85520h
            return r0
    }

    @Override // yg.F.e.c
    public final java.lang.String e() {
            r0 = this;
            java.lang.String r0 = r0.f85514b
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r5 != r4) goto L3
            goto L61
        L3:
            boolean r0 = r5 instanceof yg.F.e.c
            if (r0 == 0) goto L63
            yg.F$e$c r5 = (yg.F.e.c) r5
            int r0 = r5.a()
            int r1 = r4.f85513a
            if (r1 != r0) goto L63
            java.lang.String r0 = r4.f85514b
            java.lang.String r1 = r5.e()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L63
            int r0 = r4.f85515c
            int r1 = r5.b()
            if (r0 != r1) goto L63
            long r0 = r4.f85516d
            long r2 = r5.g()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L63
            long r0 = r4.f85517e
            long r2 = r5.c()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L63
            boolean r0 = r4.f85518f
            boolean r1 = r5.i()
            if (r0 != r1) goto L63
            int r0 = r4.f85519g
            int r1 = r5.h()
            if (r0 != r1) goto L63
            java.lang.String r0 = r4.f85520h
            java.lang.String r1 = r5.d()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L63
            java.lang.String r4 = r4.f85521i
            java.lang.String r5 = r5.f()
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L63
        L61:
            r4 = 1
            return r4
        L63:
            r4 = 0
            return r4
    }

    @Override // yg.F.e.c
    public final java.lang.String f() {
            r0 = this;
            java.lang.String r0 = r0.f85521i
            return r0
    }

    @Override // yg.F.e.c
    public final long g() {
            r2 = this;
            long r0 = r2.f85516d
            return r0
    }

    @Override // yg.F.e.c
    public final int h() {
            r0 = this;
            int r0 = r0.f85519g
            return r0
    }

    public final int hashCode() {
            r7 = this;
            int r0 = r7.f85513a
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            java.lang.String r2 = r7.f85514b
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            int r2 = r7.f85515c
            r0 = r0 ^ r2
            int r0 = r0 * r1
            long r2 = r7.f85516d
            r4 = 32
            long r5 = r2 >>> r4
            long r2 = r2 ^ r5
            int r2 = (int) r2
            r0 = r0 ^ r2
            int r0 = r0 * r1
            long r2 = r7.f85517e
            long r4 = r2 >>> r4
            long r2 = r2 ^ r4
            int r2 = (int) r2
            r0 = r0 ^ r2
            int r0 = r0 * r1
            boolean r2 = r7.f85518f
            if (r2 == 0) goto L2c
            r2 = 1231(0x4cf, float:1.725E-42)
            goto L2e
        L2c:
            r2 = 1237(0x4d5, float:1.733E-42)
        L2e:
            r0 = r0 ^ r2
            int r0 = r0 * r1
            int r2 = r7.f85519g
            r0 = r0 ^ r2
            int r0 = r0 * r1
            java.lang.String r2 = r7.f85520h
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            java.lang.String r7 = r7.f85521i
            int r7 = r7.hashCode()
            r7 = r7 ^ r0
            return r7
    }

    @Override // yg.F.e.c
    public final boolean i() {
            r0 = this;
            boolean r0 = r0.f85518f
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Device{arch="
            r0.<init>(r1)
            int r1 = r3.f85513a
            r0.append(r1)
            java.lang.String r1 = ", model="
            r0.append(r1)
            java.lang.String r1 = r3.f85514b
            r0.append(r1)
            java.lang.String r1 = ", cores="
            r0.append(r1)
            int r1 = r3.f85515c
            r0.append(r1)
            java.lang.String r1 = ", ram="
            r0.append(r1)
            long r1 = r3.f85516d
            r0.append(r1)
            java.lang.String r1 = ", diskSpace="
            r0.append(r1)
            long r1 = r3.f85517e
            r0.append(r1)
            java.lang.String r1 = ", simulator="
            r0.append(r1)
            boolean r1 = r3.f85518f
            r0.append(r1)
            java.lang.String r1 = ", state="
            r0.append(r1)
            int r1 = r3.f85519g
            r0.append(r1)
            java.lang.String r1 = ", manufacturer="
            r0.append(r1)
            java.lang.String r1 = r3.f85520h
            r0.append(r1)
            java.lang.String r1 = ", modelClass="
            r0.append(r1)
            java.lang.String r3 = r3.f85521i
            java.lang.String r1 = "}"
            java.lang.String r3 = J3.B.a(r0, r3, r1)
            return r3
    }
}
