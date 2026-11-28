package p501yg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends yg.F.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f85484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f85485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f85486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f85487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.Long f85488e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f85489f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final yg.F.e.a f85490g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final yg.F.e.f f85491h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final yg.F.e.AbstractC0907e f85492i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final yg.F.e.c f85493j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.List<yg.F.e.d> f85494k;
    public final int l;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends yg.F.e.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f85495a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f85496b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.String f85497c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f85498d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public java.lang.Long f85499e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f85500f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public yg.F.e.a f85501g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public yg.F.e.f f85502h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public yg.F.e.AbstractC0907e f85503i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public yg.F.e.c f85504j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public java.util.List<yg.F.e.d> f85505k;
        public int l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public byte f85506m;

        public final p501yg.h a() {
                r17 = this;
                r0 = r17
                byte r1 = r0.f85506m
                r2 = 7
                if (r1 != r2) goto L2e
                java.lang.String r4 = r0.f85495a
                if (r4 == 0) goto L2e
                java.lang.String r5 = r0.f85496b
                if (r5 == 0) goto L2e
                yg.F$e$a r11 = r0.f85501g
                if (r11 != 0) goto L14
                goto L2e
            L14:
                yg.h r3 = new yg.h
                java.lang.String r6 = r0.f85497c
                long r7 = r0.f85498d
                java.lang.Long r9 = r0.f85499e
                boolean r10 = r0.f85500f
                yg.F$e$f r12 = r0.f85502h
                yg.F$e$e r13 = r0.f85503i
                yg.F$e$c r14 = r0.f85504j
                java.util.List<yg.F$e$d> r15 = r0.f85505k
                int r0 = r0.l
                r16 = r0
                r3.<init>(r4, r5, r6, r7, r9, r10, r11, r12, r13, r14, r15, r16)
                return r3
            L2e:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = r0.f85495a
                if (r2 != 0) goto L3c
                java.lang.String r2 = " generator"
                r1.append(r2)
            L3c:
                java.lang.String r2 = r0.f85496b
                if (r2 != 0) goto L45
                java.lang.String r2 = " identifier"
                r1.append(r2)
            L45:
                byte r2 = r0.f85506m
                r2 = r2 & 1
                if (r2 != 0) goto L50
                java.lang.String r2 = " startedAt"
                r1.append(r2)
            L50:
                byte r2 = r0.f85506m
                r2 = r2 & 2
                if (r2 != 0) goto L5b
                java.lang.String r2 = " crashed"
                r1.append(r2)
            L5b:
                yg.F$e$a r2 = r0.f85501g
                if (r2 != 0) goto L64
                java.lang.String r2 = " app"
                r1.append(r2)
            L64:
                byte r0 = r0.f85506m
                r0 = r0 & 4
                if (r0 != 0) goto L6f
                java.lang.String r0 = " generatorType"
                r1.append(r0)
            L6f:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r2 = "Missing required properties:"
                java.lang.String r1 = A3.f.d(r2, r1)
                r0.<init>(r1)
                throw r0
        }
    }

    public h() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public h(java.lang.String r1, java.lang.String r2, java.lang.String r3, long r4, java.lang.Long r6, boolean r7, yg.F.e.a r8, yg.F.e.f r9, yg.F.e.AbstractC0907e r10, yg.F.e.c r11, java.util.List r12, int r13) {
            r0 = this;
            r0.<init>()
            r0.f85484a = r1
            r0.f85485b = r2
            r0.f85486c = r3
            r0.f85487d = r4
            r0.f85488e = r6
            r0.f85489f = r7
            r0.f85490g = r8
            r0.f85491h = r9
            r0.f85492i = r10
            r0.f85493j = r11
            r0.f85494k = r12
            r0.l = r13
            return
    }

    @Override // yg.F.e
    public final yg.F.e.a a() {
            r0 = this;
            yg.F$e$a r0 = r0.f85490g
            return r0
    }

    @Override // yg.F.e
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = r0.f85486c
            return r0
    }

    @Override // yg.F.e
    public final yg.F.e.c c() {
            r0 = this;
            yg.F$e$c r0 = r0.f85493j
            return r0
    }

    @Override // yg.F.e
    public final java.lang.Long d() {
            r0 = this;
            java.lang.Long r0 = r0.f85488e
            return r0
    }

    @Override // yg.F.e
    public final java.util.List<yg.F.e.d> e() {
            r0 = this;
            java.util.List<yg.F$e$d> r0 = r0.f85494k
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r5 != r4) goto L4
            goto Lc6
        L4:
            boolean r0 = r5 instanceof yg.F.e
            if (r0 == 0) goto Lc8
            yg.F$e r5 = (yg.F.e) r5
            java.lang.String r0 = r5.f()
            java.lang.String r1 = r4.f85484a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lc8
            java.lang.String r0 = r4.f85485b
            java.lang.String r1 = r5.h()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lc8
            java.lang.String r0 = r4.f85486c
            if (r0 != 0) goto L2d
            java.lang.String r0 = r5.b()
            if (r0 != 0) goto Lc8
            goto L37
        L2d:
            java.lang.String r1 = r5.b()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lc8
        L37:
            long r0 = r4.f85487d
            long r2 = r5.j()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Lc8
            java.lang.Long r0 = r4.f85488e
            if (r0 != 0) goto L4c
            java.lang.Long r0 = r5.d()
            if (r0 != 0) goto Lc8
            goto L56
        L4c:
            java.lang.Long r1 = r5.d()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lc8
        L56:
            boolean r0 = r4.f85489f
            boolean r1 = r5.l()
            if (r0 != r1) goto Lc8
            yg.F$e$a r0 = r4.f85490g
            yg.F$e$a r1 = r5.a()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lc8
            yg.F$e$f r0 = r4.f85491h
            if (r0 != 0) goto L75
            yg.F$e$f r0 = r5.k()
            if (r0 != 0) goto Lc8
            goto L7f
        L75:
            yg.F$e$f r1 = r5.k()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lc8
        L7f:
            yg.F$e$e r0 = r4.f85492i
            if (r0 != 0) goto L8a
            yg.F$e$e r0 = r5.i()
            if (r0 != 0) goto Lc8
            goto L94
        L8a:
            yg.F$e$e r1 = r5.i()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lc8
        L94:
            yg.F$e$c r0 = r4.f85493j
            if (r0 != 0) goto L9f
            yg.F$e$c r0 = r5.c()
            if (r0 != 0) goto Lc8
            goto La9
        L9f:
            yg.F$e$c r1 = r5.c()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lc8
        La9:
            java.util.List<yg.F$e$d> r0 = r4.f85494k
            if (r0 != 0) goto Lb4
            java.util.List r0 = r5.e()
            if (r0 != 0) goto Lc8
            goto Lbe
        Lb4:
            java.util.List r1 = r5.e()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lc8
        Lbe:
            int r4 = r4.l
            int r5 = r5.g()
            if (r4 != r5) goto Lc8
        Lc6:
            r4 = 1
            return r4
        Lc8:
            r4 = 0
            return r4
    }

    @Override // yg.F.e
    public final java.lang.String f() {
            r0 = this;
            java.lang.String r0 = r0.f85484a
            return r0
    }

    @Override // yg.F.e
    public final int g() {
            r0 = this;
            int r0 = r0.l
            return r0
    }

    @Override // yg.F.e
    public final java.lang.String h() {
            r0 = this;
            java.lang.String r0 = r0.f85485b
            return r0
    }

    public final int hashCode() {
            r8 = this;
            java.lang.String r0 = r8.f85484a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            java.lang.String r2 = r8.f85485b
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            r2 = 0
            java.lang.String r3 = r8.f85486c
            if (r3 != 0) goto L1a
            r3 = r2
            goto L1e
        L1a:
            int r3 = r3.hashCode()
        L1e:
            r0 = r0 ^ r3
            int r0 = r0 * r1
            r3 = 32
            long r4 = r8.f85487d
            long r6 = r4 >>> r3
            long r3 = r6 ^ r4
            int r3 = (int) r3
            r0 = r0 ^ r3
            int r0 = r0 * r1
            java.lang.Long r3 = r8.f85488e
            if (r3 != 0) goto L31
            r3 = r2
            goto L35
        L31:
            int r3 = r3.hashCode()
        L35:
            r0 = r0 ^ r3
            int r0 = r0 * r1
            boolean r3 = r8.f85489f
            if (r3 == 0) goto L3e
            r3 = 1231(0x4cf, float:1.725E-42)
            goto L40
        L3e:
            r3 = 1237(0x4d5, float:1.733E-42)
        L40:
            r0 = r0 ^ r3
            int r0 = r0 * r1
            yg.F$e$a r3 = r8.f85490g
            int r3 = r3.hashCode()
            r0 = r0 ^ r3
            int r0 = r0 * r1
            yg.F$e$f r3 = r8.f85491h
            if (r3 != 0) goto L50
            r3 = r2
            goto L54
        L50:
            int r3 = r3.hashCode()
        L54:
            r0 = r0 ^ r3
            int r0 = r0 * r1
            yg.F$e$e r3 = r8.f85492i
            if (r3 != 0) goto L5c
            r3 = r2
            goto L60
        L5c:
            int r3 = r3.hashCode()
        L60:
            r0 = r0 ^ r3
            int r0 = r0 * r1
            yg.F$e$c r3 = r8.f85493j
            if (r3 != 0) goto L68
            r3 = r2
            goto L6c
        L68:
            int r3 = r3.hashCode()
        L6c:
            r0 = r0 ^ r3
            int r0 = r0 * r1
            java.util.List<yg.F$e$d> r3 = r8.f85494k
            if (r3 != 0) goto L73
            goto L77
        L73:
            int r2 = r3.hashCode()
        L77:
            r0 = r0 ^ r2
            int r0 = r0 * r1
            int r8 = r8.l
            r8 = r8 ^ r0
            return r8
    }

    @Override // yg.F.e
    public final yg.F.e.AbstractC0907e i() {
            r0 = this;
            yg.F$e$e r0 = r0.f85492i
            return r0
    }

    @Override // yg.F.e
    public final long j() {
            r2 = this;
            long r0 = r2.f85487d
            return r0
    }

    @Override // yg.F.e
    public final yg.F.e.f k() {
            r0 = this;
            yg.F$e$f r0 = r0.f85491h
            return r0
    }

    @Override // yg.F.e
    public final boolean l() {
            r0 = this;
            boolean r0 = r0.f85489f
            return r0
    }

    @Override // yg.F.e
    public final yg.h.a m() {
            r3 = this;
            yg.h$a r0 = new yg.h$a
            r0.<init>()
            java.lang.String r1 = r3.f85484a
            r0.f85495a = r1
            java.lang.String r1 = r3.f85485b
            r0.f85496b = r1
            java.lang.String r1 = r3.f85486c
            r0.f85497c = r1
            long r1 = r3.f85487d
            r0.f85498d = r1
            java.lang.Long r1 = r3.f85488e
            r0.f85499e = r1
            boolean r1 = r3.f85489f
            r0.f85500f = r1
            yg.F$e$a r1 = r3.f85490g
            r0.f85501g = r1
            yg.F$e$f r1 = r3.f85491h
            r0.f85502h = r1
            yg.F$e$e r1 = r3.f85492i
            r0.f85503i = r1
            yg.F$e$c r1 = r3.f85493j
            r0.f85504j = r1
            java.util.List<yg.F$e$d> r1 = r3.f85494k
            r0.f85505k = r1
            int r3 = r3.l
            r0.l = r3
            r3 = 7
            r0.f85506m = r3
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Session{generator="
            r0.<init>(r1)
            java.lang.String r1 = r3.f85484a
            r0.append(r1)
            java.lang.String r1 = ", identifier="
            r0.append(r1)
            java.lang.String r1 = r3.f85485b
            r0.append(r1)
            java.lang.String r1 = ", appQualitySessionId="
            r0.append(r1)
            java.lang.String r1 = r3.f85486c
            r0.append(r1)
            java.lang.String r1 = ", startedAt="
            r0.append(r1)
            long r1 = r3.f85487d
            r0.append(r1)
            java.lang.String r1 = ", endedAt="
            r0.append(r1)
            java.lang.Long r1 = r3.f85488e
            r0.append(r1)
            java.lang.String r1 = ", crashed="
            r0.append(r1)
            boolean r1 = r3.f85489f
            r0.append(r1)
            java.lang.String r1 = ", app="
            r0.append(r1)
            yg.F$e$a r1 = r3.f85490g
            r0.append(r1)
            java.lang.String r1 = ", user="
            r0.append(r1)
            yg.F$e$f r1 = r3.f85491h
            r0.append(r1)
            java.lang.String r1 = ", os="
            r0.append(r1)
            yg.F$e$e r1 = r3.f85492i
            r0.append(r1)
            java.lang.String r1 = ", device="
            r0.append(r1)
            yg.F$e$c r1 = r3.f85493j
            r0.append(r1)
            java.lang.String r1 = ", events="
            r0.append(r1)
            java.util.List<yg.F$e$d> r1 = r3.f85494k
            r0.append(r1)
            java.lang.String r1 = ", generatorType="
            r0.append(r1)
            int r3 = r3.l
            java.lang.String r1 = "}"
            java.lang.String r3 = G8.m.b(r3, r1, r0)
            return r3
    }
}
