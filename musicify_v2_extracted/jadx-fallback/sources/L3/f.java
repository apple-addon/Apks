package L3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L3.d f11395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F3.f f11396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F3.f f11397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final L3.p f11398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final M3.m[] f11399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p509z3.r[] f11400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M3.b f11401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p509z3.N f11402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.util.List<p509z3.r> f11403i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Ak.s f11404j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final J3.R0 f11405k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f11406m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public R3.C1852b f11407n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public android.net.Uri f11408o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public android.net.Uri f11409p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f11410q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public U3.q f11411r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f11412s;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends S3.c {
        public byte[] l;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public S3.b f11413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f11414b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public android.net.Uri f11415c;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends S3.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.List<M3.d.f> f11416d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f11417e;

        public c(long r3, java.util.List r5) {
                r2 = this;
                int r0 = r5.size()
                int r0 = r0 + (-1)
                long r0 = (long) r0
                r2.<init>(r0)
                r2.f11417e = r3
                r2.f11416d = r5
                return
        }

        @Override // S3.e
        public final long getChunkEndTimeUs() {
                r5 = this;
                long r0 = r5.f19103c
                r2 = 0
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 < 0) goto L20
                long r2 = r5.f19102b
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 > 0) goto L20
                int r0 = (int) r0
                java.util.List<M3.d$f> r1 = r5.f11416d
                java.lang.Object r0 = r1.get(r0)
                M3.d$f r0 = (M3.d.f) r0
                long r1 = r0.f12088e
                long r3 = r5.f11417e
                long r3 = r3 + r1
                long r0 = r0.f12086c
                long r3 = r3 + r0
                return r3
            L20:
                java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
                r5.<init>()
                throw r5
        }

        @Override // S3.e
        public final long getChunkStartTimeUs() {
                r4 = this;
                long r0 = r4.f19103c
                r2 = 0
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 < 0) goto L1d
                long r2 = r4.f19102b
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 > 0) goto L1d
                int r0 = (int) r0
                java.util.List<M3.d$f> r1 = r4.f11416d
                java.lang.Object r0 = r1.get(r0)
                M3.d$f r0 = (M3.d.f) r0
                long r0 = r0.f12088e
                long r2 = r4.f11417e
                long r2 = r2 + r0
                return r2
            L1d:
                java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
                r4.<init>()
                throw r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends U3.c {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f11418g;

        @Override // U3.q
        public final void b(long r1, long r3, long r5, java.util.List<? extends S3.d> r7, S3.e[] r8) {
                r0 = this;
                long r1 = android.os.SystemClock.elapsedRealtime()
                int r3 = r0.f11418g
                boolean r3 = r0.a(r3, r1)
                if (r3 != 0) goto Ld
                return
            Ld:
                int r3 = r0.f21910b
                int r3 = r3 + (-1)
            L11:
                if (r3 < 0) goto L1f
                boolean r4 = r0.a(r3, r1)
                if (r4 != 0) goto L1c
                r0.f11418g = r3
                return
            L1c:
                int r3 = r3 + (-1)
                goto L11
            L1f:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                r0.<init>()
                throw r0
        }

        @Override // U3.q
        public final int getSelectedIndex() {
                r0 = this;
                int r0 = r0.f11418g
                return r0
        }

        @Override // U3.q
        public final java.lang.Object getSelectionData() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // U3.q
        public final int getSelectionReason() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final M3.d.f f11419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f11420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11421c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f11422d;

        public e(M3.d.f r1, long r2, int r4) {
                r0 = this;
                r0.<init>()
                r0.f11419a = r1
                r0.f11420b = r2
                r0.f11421c = r4
                boolean r2 = r1 instanceof M3.d.c
                if (r2 == 0) goto L15
                M3.d$c r1 = (M3.d.c) r1
                boolean r1 = r1.f12078y
                if (r1 == 0) goto L15
                r1 = 1
                goto L16
            L15:
                r1 = 0
            L16:
                r0.f11422d = r1
                return
        }
    }

    public f(L3.d r1, M3.b r2, M3.m[] r3, p509z3.r[] r4, L3.c r5, F3.C r6, L3.p r7, java.util.List r8, J3.R0 r9) {
            r0 = this;
            r0.<init>()
            r0.f11395a = r1
            r0.f11401g = r2
            r0.f11399e = r3
            r0.f11400f = r4
            r0.f11398d = r7
            r0.f11403i = r8
            r0.f11405k = r9
            Ak.s r1 = new Ak.s
            r1.<init>()
            r0.f11404j = r1
            byte[] r1 = C3.d0.f1725f
            r0.f11406m = r1
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.f11412s = r1
            F3.f$a r1 = r5.f11390a
            F3.f r1 = r1.createDataSource()
            r0.f11396b = r1
            if (r6 == 0) goto L30
            r1.a(r6)
        L30:
            F3.f$a r1 = r5.f11390a
            F3.f r1 = r1.createDataSource()
            r0.f11397c = r1
            z3.N r1 = new z3.N
            java.lang.String r2 = ""
            r1.<init>(r2, r4)
            r0.f11402h = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 0
            r5 = r2
        L48:
            int r6 = r3.length
            if (r5 >= r6) goto L5d
            r6 = r4[r5]
            int r6 = r6.f86907f
            r6 = r6 & 16384(0x4000, float:2.2959E-41)
            if (r6 != 0) goto L5a
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            r1.add(r6)
        L5a:
            int r5 = r5 + 1
            goto L48
        L5d:
            L3.f$d r3 = new L3.f$d
            z3.N r4 = r0.f11402h
            int[] r1 = Yf.b.n1(r1)
            r3.<init>(r4, r1)
            r1 = r1[r2]
            z3.r[] r4 = r4.f86553d
            r1 = r4[r1]
        L6e:
            int r4 = r3.f21910b
            if (r2 >= r4) goto L7c
            z3.r[] r4 = r3.f21912d
            r4 = r4[r2]
            if (r4 != r1) goto L79
            goto L7d
        L79:
            int r2 = r2 + 1
            goto L6e
        L7c:
            r2 = -1
        L7d:
            r3.f11418g = r2
            r0.f11411r = r3
            return
    }

    public static L3.f.e f(M3.d r7, long r8, int r10) {
            long r0 = r7.f12022k
            long r0 = r8 - r0
            int r0 = (int) r0
            Uf.E r1 = r7.f12028r
            int r2 = r1.size()
            r3 = 0
            r4 = -1
            Uf.E r7 = r7.f12029s
            if (r0 != r2) goto L27
            if (r10 == r4) goto L14
            goto L15
        L14:
            r10 = r3
        L15:
            int r0 = r7.size()
            if (r10 >= r0) goto L75
            L3.f$e r0 = new L3.f$e
            java.lang.Object r7 = r7.get(r10)
            M3.d$f r7 = (M3.d.f) r7
            r0.<init>(r7, r8, r10)
            return r0
        L27:
            java.lang.Object r2 = r1.get(r0)
            M3.d$e r2 = (M3.d.e) r2
            if (r10 != r4) goto L35
            L3.f$e r7 = new L3.f$e
            r7.<init>(r2, r8, r4)
            return r7
        L35:
            Uf.E r5 = r2.f12083y
            int r5 = r5.size()
            if (r10 >= r5) goto L4b
            L3.f$e r7 = new L3.f$e
            Uf.E r0 = r2.f12083y
            java.lang.Object r0 = r0.get(r10)
            M3.d$f r0 = (M3.d.f) r0
            r7.<init>(r0, r8, r10)
            return r7
        L4b:
            int r0 = r0 + 1
            int r10 = r1.size()
            r5 = 1
            if (r0 >= r10) goto L62
            L3.f$e r7 = new L3.f$e
            java.lang.Object r10 = r1.get(r0)
            M3.d$f r10 = (M3.d.f) r10
            long r8 = r8 + r5
            r7.<init>(r10, r8, r4)
            return r7
        L62:
            boolean r10 = r7.isEmpty()
            if (r10 != 0) goto L75
            L3.f$e r10 = new L3.f$e
            java.lang.Object r7 = r7.get(r3)
            M3.d$f r7 = (M3.d.f) r7
            long r8 = r8 + r5
            r10.<init>(r7, r8, r3)
            return r10
        L75:
            r7 = 0
            return r7
    }

    public final V3.i.a a(android.net.Uri r7) {
            r6 = this;
            long r0 = android.os.SystemClock.elapsedRealtime()
            M3.b r2 = r6.f11401g
            M3.m r7 = r2.h(r7)
            r7.getClass()
            java.util.HashMap<java.lang.String, android.net.Uri> r7 = r7.f12219b
            int r3 = r7.size()
            java.util.Collection r7 = r7.values()
            Uf.L r7 = Uf.L.y(r7)
            Uf.z0 r7 = r7.r()
            r4 = 0
        L20:
            boolean r5 = r7.hasNext()
            if (r5 == 0) goto L35
            java.lang.Object r5 = r7.next()
            android.net.Uri r5 = (android.net.Uri) r5
            boolean r5 = r2.m(r5, r0)
            if (r5 == 0) goto L20
            int r4 = r4 + 1
            goto L20
        L35:
            U3.q r7 = r6.f11411r
            int r7 = r7.length()
            V3.i$a r2 = new V3.i$a
            int r6 = r6.d(r0)
            r2.<init>(r3, r4, r7, r6)
            return r2
    }

    public final S3.e[] b(L3.g r19, long r20) {
            r18 = this;
            r0 = r18
            r1 = r19
            r8 = 1
            r9 = -1
            if (r1 != 0) goto La
            r10 = r9
            goto L13
        La:
            z3.N r2 = r0.f11402h
            z3.r r3 = r1.f19107d
            int r2 = r2.b(r3)
            r10 = r2
        L13:
            U3.q r2 = r0.f11411r
            int r11 = r2.length()
            S3.e[] r12 = new S3.e[r11]
            r13 = 0
            r14 = r13
        L1d:
            if (r14 >= r11) goto Lea
            U3.q r2 = r0.f11411r
            int r2 = r2.getIndexInTrackGroup(r14)
            M3.m[] r3 = r0.f11399e
            r3 = r3[r2]
            android.net.Uri r3 = r3.c()
            M3.b r4 = r0.f11401g
            boolean r5 = r4.n(r3)
            if (r5 != 0) goto L3c
            S3.e$a r2 = S3.e.f19116a
            r12[r14] = r2
            r15 = r14
            goto Le1
        L3c:
            M3.d r3 = r4.g(r3, r13)
            r3.getClass()
            long r4 = r4.f11984U
            long r6 = r3.f12019h
            long r4 = r6 - r4
            if (r2 == r10) goto L4f
            r2 = r8
        L4c:
            r6 = r20
            goto L51
        L4f:
            r2 = r13
            goto L4c
        L51:
            android.util.Pair r2 = r0.e(r1, r2, r3, r4, r6)
            java.lang.Object r0 = r2.first
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            java.lang.Object r2 = r2.second
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            L3.f$c r6 = new L3.f$c
            r15 = r14
            long r13 = r3.f12022k
            long r0 = r0 - r13
            int r0 = (int) r0
            if (r0 < 0) goto Ld8
            Uf.E r1 = r3.f12028r
            int r13 = r1.size()
            if (r13 >= r0) goto L77
            goto Ld8
        L77:
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            int r14 = r1.size()
            if (r0 >= r14) goto Lb2
            if (r2 == r9) goto La6
            java.lang.Object r14 = r1.get(r0)
            M3.d$e r14 = (M3.d.e) r14
            if (r2 != 0) goto L90
            r13.add(r14)
            goto La5
        L90:
            Uf.E r7 = r14.f12083y
            int r7 = r7.size()
            if (r2 >= r7) goto La5
            Uf.E r7 = r14.f12083y
            int r14 = r7.size()
            java.util.List r2 = r7.subList(r2, r14)
            r13.addAll(r2)
        La5:
            int r0 = r0 + r8
        La6:
            int r2 = r1.size()
            java.util.List r0 = r1.subList(r0, r2)
            r13.addAll(r0)
            r2 = 0
        Lb2:
            long r0 = r3.f12024n
            r16 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            if (r0 == 0) goto Ld3
            if (r2 != r9) goto Lc0
            r2 = 0
        Lc0:
            Uf.E r0 = r3.f12029s
            int r1 = r0.size()
            if (r2 >= r1) goto Ld3
            int r1 = r0.size()
            java.util.List r0 = r0.subList(r2, r1)
            r13.addAll(r0)
        Ld3:
            java.util.List r0 = java.util.Collections.unmodifiableList(r13)
            goto Ldc
        Ld8:
            Uf.E$b r0 = Uf.E.f22670b
            Uf.l0 r0 = Uf.l0.f22820e
        Ldc:
            r6.<init>(r4, r0)
            r12[r15] = r6
        Le1:
            int r14 = r15 + 1
            r0 = r18
            r1 = r19
            r13 = 0
            goto L1d
        Lea:
            return r12
    }

    public final int c(L3.g r7) {
            r6 = this;
            int r0 = r7.f11439o
            r1 = -1
            if (r0 != r1) goto L6
            goto L58
        L6:
            M3.b r6 = r6.f11401g
            android.net.Uri r0 = r7.f11437m
            r1 = 0
            M3.d r6 = r6.g(r0, r1)
            r6.getClass()
            long r2 = r7.f19115j
            long r4 = r6.f12022k
            long r2 = r2 - r4
            int r0 = (int) r2
            if (r0 >= 0) goto L1b
            goto L58
        L1b:
            Uf.E r2 = r6.f12028r
            int r3 = r2.size()
            if (r0 >= r3) goto L2c
            java.lang.Object r0 = r2.get(r0)
            M3.d$e r0 = (M3.d.e) r0
            Uf.E r0 = r0.f12083y
            goto L2e
        L2c:
            Uf.E r0 = r6.f12029s
        L2e:
            int r2 = r0.size()
            int r3 = r7.f11439o
            if (r3 < r2) goto L37
            goto L5a
        L37:
            java.lang.Object r0 = r0.get(r3)
            M3.d$c r0 = (M3.d.c) r0
            boolean r2 = r0.f12078y
            if (r2 == 0) goto L42
            return r1
        L42:
            java.lang.String r6 = r6.f12128a
            java.lang.String r0 = r0.f12084a
            java.lang.String r6 = C3.V.c(r6, r0)
            android.net.Uri r6 = android.net.Uri.parse(r6)
            F3.n r7 = r7.f19105b
            android.net.Uri r7 = r7.f3759a
            boolean r6 = java.util.Objects.equals(r6, r7)
            if (r6 == 0) goto L5a
        L58:
            r6 = 1
            return r6
        L5a:
            r6 = 2
            return r6
    }

    public final int d(long r7) {
            r6 = this;
            U3.q r0 = r6.f11411r
            int r1 = r0.length()
            r2 = 0
            r3 = r2
        L8:
            if (r2 >= r1) goto L25
            int r4 = r0.getIndexInTrackGroup(r2)
            boolean r5 = r0.a(r2, r7)
            if (r5 != 0) goto L20
            M3.m[] r5 = r6.f11399e
            r4 = r5[r4]
            M3.b r5 = r6.f11401g
            boolean r4 = r5.l(r4, r7)
            if (r4 == 0) goto L22
        L20:
            int r3 = r3 + 1
        L22:
            int r2 = r2 + 1
            goto L8
        L25:
            return r3
    }

    public final android.util.Pair<java.lang.Long, java.lang.Integer> e(L3.g r17, boolean r18, M3.d r19, long r20, long r22) {
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r19
            r3 = -1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r5 = 1
            r7 = 1
            if (r1 == 0) goto L47
            if (r18 == 0) goto L13
            goto L47
        L13:
            boolean r0 = r1.f11431H
            long r8 = r1.f19115j
            int r1 = r1.f11439o
            if (r0 == 0) goto L39
            android.util.Pair r0 = new android.util.Pair
            if (r1 != r3) goto L28
            r10 = -1
            int r2 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r2 == 0) goto L27
            long r8 = r8 + r5
            goto L28
        L27:
            r8 = r10
        L28:
            java.lang.Long r2 = java.lang.Long.valueOf(r8)
            if (r1 != r3) goto L2f
            goto L31
        L2f:
            int r3 = r1 + 1
        L31:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            r0.<init>(r2, r1)
            return r0
        L39:
            android.util.Pair r0 = new android.util.Pair
            java.lang.Long r2 = java.lang.Long.valueOf(r8)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.<init>(r2, r1)
            return r0
        L47:
            long r8 = r2.f12031u
            long r8 = r20 + r8
            if (r1 == 0) goto L55
            boolean r10 = r0.f11410q
            if (r10 == 0) goto L52
            goto L55
        L52:
            long r10 = r1.f19110g
            goto L57
        L55:
            r10 = r22
        L57:
            boolean r12 = r2.f12025o
            long r13 = r2.f12022k
            Uf.E r15 = r2.f12028r
            if (r12 != 0) goto L73
            int r8 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r8 < 0) goto L73
            android.util.Pair r0 = new android.util.Pair
            int r1 = r15.size()
            long r1 = (long) r1
            long r13 = r13 + r1
            java.lang.Long r1 = java.lang.Long.valueOf(r13)
            r0.<init>(r1, r4)
            return r0
        L73:
            long r10 = r10 - r20
            java.lang.Long r8 = java.lang.Long.valueOf(r10)
            M3.b r0 = r0.f11401g
            boolean r9 = r0.f11983T
            r12 = 0
            if (r9 == 0) goto L84
            if (r1 != 0) goto L83
            goto L84
        L83:
            r7 = r12
        L84:
            int r1 = C3.d0.d(r15, r8, r7)
            long r7 = (long) r1
            long r7 = r7 + r13
            boolean r0 = r0.f11983T
            if (r0 != 0) goto L98
            android.util.Pair r0 = new android.util.Pair
            java.lang.Long r1 = java.lang.Long.valueOf(r7)
            r0.<init>(r1, r4)
            return r0
        L98:
            if (r1 < 0) goto Le3
            boolean r0 = r15.isEmpty()
            Uf.E r2 = r2.f12029s
            if (r0 != 0) goto Lb4
            java.lang.Object r0 = r15.get(r1)
            M3.d$e r0 = (M3.d.e) r0
            long r13 = r0.f12088e
            long r3 = r0.f12086c
            long r13 = r13 + r3
            int r3 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r3 >= 0) goto Lb4
            Uf.E r0 = r0.f12083y
            goto Lb5
        Lb4:
            r0 = r2
        Lb5:
            int r3 = r0.size()
            if (r12 >= r3) goto Le3
            java.lang.Object r3 = r0.get(r12)
            M3.d$c r3 = (M3.d.c) r3
            long r13 = r3.f12088e
            long r5 = r3.f12086c
            long r13 = r13 + r5
            int r4 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r4 >= 0) goto Lde
            boolean r3 = r3.f12077x
            if (r3 == 0) goto Le3
            if (r0 != r2) goto Ld9
            boolean r0 = r15.isEmpty()
            if (r0 != 0) goto Ld9
            r5 = 1
            goto Ldb
        Ld9:
            r5 = 0
        Ldb:
            long r7 = r7 + r5
            r3 = r12
            goto Le4
        Lde:
            int r12 = r12 + 1
            r5 = 1
            goto Lb5
        Le3:
            r3 = -1
        Le4:
            android.util.Pair r0 = new android.util.Pair
            java.lang.Long r1 = java.lang.Long.valueOf(r7)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            r0.<init>(r1, r2)
            return r0
    }

    public final L3.f.a g(android.net.Uri r14, int r15, boolean r16) {
            r13 = this;
            r0 = 0
            if (r14 != 0) goto L4
            return r0
        L4:
            Ak.s r2 = r13.f11404j
            java.lang.Object r3 = r2.f685a
            L3.e r3 = (L3.e) r3
            java.lang.Object r3 = r3.remove(r14)
            byte[] r3 = (byte[]) r3
            if (r3 == 0) goto L1d
            java.lang.Object r13 = r2.f685a
            L3.e r13 = (L3.e) r13
            java.lang.Object r13 = r13.put(r14, r3)
            byte[] r13 = (byte[]) r13
            return r0
        L1d:
            java.util.Map r12 = java.util.Collections.EMPTY_MAP
            F3.n r0 = new F3.n
            r10 = 0
            r11 = 1
            r4 = 0
            r2 = 1
            r3 = 0
            r6 = 0
            r8 = -1
            r1 = r14
            r0.<init>(r1, r2, r3, r4, r6, r8, r10, r11, r12)
            r2 = r0
            L3.f$a r0 = new L3.f$a
            z3.r[] r1 = r13.f11400f
            r4 = r1[r15]
            U3.q r1 = r13.f11411r
            int r5 = r1.getSelectionReason()
            U3.q r1 = r13.f11411r
            java.lang.Object r6 = r1.getSelectionData()
            byte[] r11 = r13.f11406m
            F3.f r1 = r13.f11397c
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3 = 3
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r9)
            if (r11 != 0) goto L58
            byte[] r11 = C3.d0.f1725f
        L58:
            r0.f19113j = r11
            return r0
    }
}
