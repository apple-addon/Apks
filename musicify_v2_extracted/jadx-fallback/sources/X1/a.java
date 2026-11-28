package X1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends X1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double[] f25387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X1.a.C0268a[] f25388b;

    /* JADX INFO: renamed from: X1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0268a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final double[] f25389s = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double[] f25390a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double f25391b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public double f25392c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public double f25393d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public double f25394e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public double f25395f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public double f25396g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public double f25397h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public double f25398i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public double f25399j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public double f25400k;
        public double l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public double f25401m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public double f25402n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public double f25403o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public double f25404p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f25405q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f25406r;

        static {
                r0 = 91
                double[] r0 = new double[r0]
                X1.a.C0268a.f25389s = r0
                return
        }

        public final double a() {
                r6 = this;
                double r0 = r6.f25399j
                double r2 = r6.f25404p
                double r0 = r0 * r2
                double r2 = r6.f25400k
                double r2 = -r2
                double r4 = r6.f25403o
                double r2 = r2 * r4
                double r4 = r6.f25402n
                double r2 = java.lang.Math.hypot(r0, r2)
                double r4 = r4 / r2
                boolean r6 = r6.f25405q
                if (r6 == 0) goto L19
                double r0 = -r0
                double r0 = r0 * r4
                return r0
            L19:
                double r0 = r0 * r4
                return r0
        }

        public final double b() {
                r6 = this;
                double r0 = r6.f25399j
                double r2 = r6.f25404p
                double r0 = r0 * r2
                double r2 = r6.f25400k
                double r2 = -r2
                double r4 = r6.f25403o
                double r2 = r2 * r4
                double r4 = r6.f25402n
                double r0 = java.lang.Math.hypot(r0, r2)
                double r4 = r4 / r0
                boolean r6 = r6.f25405q
                if (r6 == 0) goto L19
                double r0 = -r2
                double r0 = r0 * r4
                return r0
            L19:
                double r2 = r2 * r4
                return r2
        }

        public final double c(double r5) {
                r4 = this;
                double r0 = r4.f25392c
                double r5 = r5 - r0
                double r0 = r4.f25398i
                double r5 = r5 * r0
                double r0 = r4.f25395f
                double r2 = r4.f25394e
                double r0 = r0 - r2
                double r0 = r0 * r5
                double r0 = r0 + r2
                return r0
        }

        public final double d(double r5) {
                r4 = this;
                double r0 = r4.f25392c
                double r5 = r5 - r0
                double r0 = r4.f25398i
                double r5 = r5 * r0
                double r0 = r4.f25397h
                double r2 = r4.f25396g
                double r0 = r0 - r2
                double r0 = r0 * r5
                double r0 = r0 + r2
                return r0
        }

        public final double e() {
                r4 = this;
                double r0 = r4.f25399j
                double r2 = r4.f25403o
                double r0 = r0 * r2
                double r2 = r4.l
                double r0 = r0 + r2
                return r0
        }

        public final double f() {
                r4 = this;
                double r0 = r4.f25400k
                double r2 = r4.f25404p
                double r0 = r0 * r2
                double r2 = r4.f25401m
                double r0 = r0 + r2
                return r0
        }

        public final void g(double r5) {
                r4 = this;
                boolean r0 = r4.f25405q
                if (r0 == 0) goto L8
                double r0 = r4.f25393d
                double r0 = r0 - r5
                goto Lc
            L8:
                double r0 = r4.f25392c
                double r0 = r5 - r0
            Lc:
                double r5 = r4.f25398i
                double r0 = r0 * r5
                r5 = 0
                int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
                if (r2 > 0) goto L16
                goto L30
            L16:
                r5 = 4607182418800017408(0x3ff0000000000000, double:1.0)
                int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
                if (r2 < 0) goto L1d
                goto L30
            L1d:
                double[] r5 = r4.f25390a
                int r6 = r5.length
                int r6 = r6 + (-1)
                double r2 = (double) r6
                double r0 = r0 * r2
                int r6 = (int) r0
                double r2 = (double) r6
                double r0 = r0 - r2
                r2 = r5[r6]
                int r6 = r6 + 1
                r5 = r5[r6]
                double r5 = r5 - r2
                double r5 = r5 * r0
                double r5 = r5 + r2
            L30:
                r0 = 4609753056924675352(0x3ff921fb54442d18, double:1.5707963267948966)
                double r5 = r5 * r0
                double r0 = java.lang.Math.sin(r5)
                r4.f25403o = r0
                double r5 = java.lang.Math.cos(r5)
                r4.f25404p = r5
                return
        }
    }

    public a(int[] r32, double[] r33, double[][] r34) {
            r31 = this;
            r0 = r31
            r1 = r33
            r0.<init>()
            r0.f25387a = r1
            int r2 = r1.length
            r3 = 1
            int r2 = r2 - r3
            X1.a$a[] r2 = new X1.a.C0268a[r2]
            r0.f25388b = r2
            r2 = 0
            r4 = r2
            r5 = r3
            r6 = r5
        L14:
            X1.a$a[] r7 = r0.f25388b
            int r8 = r7.length
            if (r4 >= r8) goto L1ac
            r8 = r32[r4]
            r9 = 5
            r10 = 4
            r11 = 3
            if (r8 == 0) goto L39
            if (r8 == r3) goto L37
            r12 = 2
            if (r8 == r12) goto L35
            if (r8 == r11) goto L30
            if (r8 == r10) goto L2e
            if (r8 == r9) goto L2c
            goto L3a
        L2c:
            r6 = r9
            goto L3a
        L2e:
            r6 = r10
            goto L3a
        L30:
            if (r5 != r3) goto L37
            goto L35
        L33:
            r6 = r5
            goto L3a
        L35:
            r5 = r12
            goto L33
        L37:
            r5 = r3
            goto L33
        L39:
            r6 = r11
        L3a:
            X1.a$a r8 = new X1.a$a
            r12 = r1[r4]
            int r14 = r4 + 1
            r16 = r12
            r11 = r1[r14]
            r13 = r34[r4]
            r9 = r13[r2]
            r20 = r3
            r21 = r4
            r3 = r13[r20]
            r13 = r34[r14]
            r22 = r2
            r23 = r3
            r2 = r13[r22]
            r0 = r13[r20]
            r8.<init>()
            r4 = r22
            r8.f25406r = r4
            r13 = r5
            double r4 = r2 - r9
            r26 = r13
            r25 = r14
            double r13 = r0 - r23
            r27 = 0
            r15 = r20
            if (r6 == r15) goto L90
            r15 = 4
            if (r6 == r15) goto L86
            r15 = 5
            if (r6 == r15) goto L7d
            r15 = 0
            r8.f25405q = r15
        L77:
            r18 = r4
            r4 = r16
            r15 = 1
            goto L96
        L7d:
            r15 = 0
            int r18 = (r13 > r27 ? 1 : (r13 == r27 ? 0 : -1))
            if (r18 >= 0) goto L83
            r15 = 1
        L83:
            r8.f25405q = r15
            goto L77
        L86:
            int r15 = (r13 > r27 ? 1 : (r13 == r27 ? 0 : -1))
            if (r15 <= 0) goto L8c
            r15 = 1
            goto L8d
        L8c:
            r15 = 0
        L8d:
            r8.f25405q = r15
            goto L77
        L90:
            r8.f25405q = r15
            r18 = r4
            r4 = r16
        L96:
            r8.f25392c = r4
            r8.f25393d = r11
            double r11 = r11 - r4
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = r4 / r11
            r8.f25398i = r4
            r16 = r4
            r4 = 3
            if (r4 != r6) goto La7
            r8.f25406r = r15
        La7:
            boolean r4 = r8.f25406r
            if (r4 != 0) goto Lc0
            double r4 = java.lang.Math.abs(r18)
            r29 = 4562254508917369340(0x3f50624dd2f1a9fc, double:0.001)
            int r4 = (r4 > r29 ? 1 : (r4 == r29 ? 0 : -1))
            if (r4 < 0) goto Lc0
            double r4 = java.lang.Math.abs(r13)
            int r4 = (r4 > r29 ? 1 : (r4 == r29 ? 0 : -1))
            if (r4 >= 0) goto Lc5
        Lc0:
            r29 = r6
            r15 = 1
            goto L17d
        Lc5:
            r4 = 101(0x65, float:1.42E-43)
            double[] r4 = new double[r4]
            r8.f25390a = r4
            boolean r4 = r8.f25405q
            if (r4 == 0) goto Ld1
            r11 = -1
            goto Ld2
        Ld1:
            r11 = 1
        Ld2:
            double r11 = (double) r11
            double r11 = r11 * r18
            r8.f25399j = r11
            if (r4 == 0) goto Ldb
            r11 = 1
            goto Ldc
        Ldb:
            r11 = -1
        Ldc:
            double r11 = (double) r11
            double r13 = r13 * r11
            r8.f25400k = r13
            if (r4 == 0) goto Le3
            r9 = r2
        Le3:
            r8.l = r9
            if (r4 == 0) goto Lea
            r2 = r23
            goto Leb
        Lea:
            r2 = r0
        Leb:
            r8.f25401m = r2
            double r3 = r23 - r0
            r1 = r27
            r9 = r1
            r11 = r9
            r0 = 0
        Lf4:
            double[] r13 = X1.a.C0268a.f25389s
            r14 = 91
            r15 = 90
            if (r0 >= r14) goto L12b
            r16 = 4636033603912859648(0x4056800000000000, double:90.0)
            r29 = r6
            double r5 = (double) r0
            double r5 = r5 * r16
            double r14 = (double) r15
            double r5 = r5 / r14
            double r5 = java.lang.Math.toRadians(r5)
            double r14 = java.lang.Math.sin(r5)
            double r5 = java.lang.Math.cos(r5)
            double r14 = r14 * r18
            double r5 = r5 * r3
            if (r0 <= 0) goto L124
            double r9 = r14 - r9
            double r11 = r5 - r11
            double r9 = java.lang.Math.hypot(r9, r11)
            double r1 = r1 + r9
            r13[r0] = r1
        L124:
            int r0 = r0 + 1
            r11 = r5
            r9 = r14
            r6 = r29
            goto Lf4
        L12b:
            r29 = r6
            r8.f25391b = r1
            r0 = 0
        L130:
            if (r0 >= r14) goto L13a
            r3 = r13[r0]
            double r3 = r3 / r1
            r13[r0] = r3
            int r0 = r0 + 1
            goto L130
        L13a:
            r0 = 0
        L13b:
            double[] r1 = r8.f25390a
            int r2 = r1.length
            if (r0 >= r2) goto L174
            double r2 = (double) r0
            int r4 = r1.length
            r20 = 1
            int r4 = r4 + (-1)
            double r4 = (double) r4
            double r2 = r2 / r4
            int r4 = java.util.Arrays.binarySearch(r13, r2)
            if (r4 < 0) goto L155
            double r2 = (double) r4
            double r4 = (double) r15
            double r2 = r2 / r4
            r1[r0] = r2
            r5 = -1
            goto L171
        L155:
            r5 = -1
            if (r4 != r5) goto L15b
            r1[r0] = r27
            goto L171
        L15b:
            int r4 = -r4
            int r6 = r4 + (-2)
            r20 = 1
            int r4 = r4 + (-1)
            double r9 = (double) r6
            r11 = r13[r6]
            double r2 = r2 - r11
            r16 = r13[r4]
            double r16 = r16 - r11
            double r2 = r2 / r16
            double r2 = r2 + r9
            double r9 = (double) r15
            double r2 = r2 / r9
            r1[r0] = r2
        L171:
            int r0 = r0 + 1
            goto L13b
        L174:
            double r0 = r8.f25391b
            double r2 = r8.f25398i
            double r0 = r0 * r2
            r8.f25402n = r0
            r15 = 1
            goto L19c
        L17d:
            r8.f25406r = r15
            r8.f25394e = r9
            r8.f25395f = r2
            r2 = r23
            r8.f25396g = r2
            r8.f25397h = r0
            r2 = r18
            double r0 = java.lang.Math.hypot(r13, r2)
            r8.f25391b = r0
            double r0 = r0 * r16
            r8.f25402n = r0
            double r4 = r2 / r11
            r8.l = r4
            double r13 = r13 / r11
            r8.f25401m = r13
        L19c:
            r7[r21] = r8
            r0 = r31
            r1 = r33
            r3 = r15
            r4 = r25
            r5 = r26
            r6 = r29
            r2 = 0
            goto L14
        L1ac:
            return
    }

    @Override // X1.b
    public final double b(double r6) {
            r5 = this;
            X1.a$a[] r5 = r5.f25388b
            r0 = 0
            r1 = r5[r0]
            double r2 = r1.f25392c
            int r4 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r4 >= 0) goto L2d
            double r6 = r6 - r2
            boolean r4 = r1.f25406r
            if (r4 == 0) goto L1b
            double r1 = r1.c(r2)
            r5 = r5[r0]
            double r3 = r5.l
            double r6 = r6 * r3
            double r6 = r6 + r1
            return r6
        L1b:
            r1.g(r2)
            r1 = r5[r0]
            double r1 = r1.e()
            r5 = r5[r0]
            double r3 = r5.a()
            double r3 = r3 * r6
            double r3 = r3 + r1
            return r3
        L2d:
            int r1 = r5.length
            int r1 = r1 + (-1)
            r1 = r5[r1]
            double r1 = r1.f25393d
            int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r1 <= 0) goto L50
            int r0 = r5.length
            int r0 = r0 + (-1)
            r0 = r5[r0]
            double r0 = r0.f25393d
            double r6 = r6 - r0
            int r2 = r5.length
            int r2 = r2 + (-1)
            r3 = r5[r2]
            double r0 = r3.c(r0)
            r5 = r5[r2]
            double r2 = r5.l
            double r6 = r6 * r2
            double r6 = r6 + r0
            return r6
        L50:
            int r1 = r5.length
            if (r0 >= r1) goto L71
            r1 = r5[r0]
            double r2 = r1.f25393d
            int r2 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r2 > 0) goto L6e
            boolean r2 = r1.f25406r
            if (r2 == 0) goto L64
            double r5 = r1.c(r6)
            return r5
        L64:
            r1.g(r6)
            r5 = r5[r0]
            double r5 = r5.e()
            return r5
        L6e:
            int r0 = r0 + 1
            goto L50
        L71:
            r5 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            return r5
    }

    @Override // X1.b
    public final void c(double r11, double[] r13) {
            r10 = this;
            X1.a$a[] r10 = r10.f25388b
            r0 = 0
            r1 = r10[r0]
            double r2 = r1.f25392c
            int r4 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            r5 = 1
            if (r4 >= 0) goto L4e
            double r11 = r11 - r2
            boolean r4 = r1.f25406r
            if (r4 == 0) goto L2a
            double r6 = r1.c(r2)
            r1 = r10[r0]
            double r8 = r1.l
            double r8 = r8 * r11
            double r8 = r8 + r6
            r13[r0] = r8
            double r1 = r1.d(r2)
            r10 = r10[r0]
            double r3 = r10.f25401m
            double r11 = r11 * r3
            double r11 = r11 + r1
            r13[r5] = r11
            return
        L2a:
            r1.g(r2)
            r1 = r10[r0]
            double r1 = r1.e()
            r3 = r10[r0]
            double r3 = r3.a()
            double r3 = r3 * r11
            double r3 = r3 + r1
            r13[r0] = r3
            r1 = r10[r0]
            double r1 = r1.f()
            r10 = r10[r0]
            double r3 = r10.b()
            double r3 = r3 * r11
            double r3 = r3 + r1
            r13[r5] = r3
            return
        L4e:
            int r1 = r10.length
            int r1 = r1 - r5
            r1 = r10[r1]
            double r1 = r1.f25393d
            int r1 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r1 <= 0) goto La5
            int r1 = r10.length
            int r1 = r1 - r5
            r1 = r10[r1]
            double r1 = r1.f25393d
            double r3 = r11 - r1
            int r6 = r10.length
            int r6 = r6 - r5
            r7 = r10[r6]
            boolean r8 = r7.f25406r
            if (r8 == 0) goto L81
            double r11 = r7.c(r1)
            r7 = r10[r6]
            double r8 = r7.l
            double r8 = r8 * r3
            double r8 = r8 + r11
            r13[r0] = r8
            double r11 = r7.d(r1)
            r10 = r10[r6]
            double r0 = r10.f25401m
            double r3 = r3 * r0
            double r3 = r3 + r11
            r13[r5] = r3
            return
        L81:
            r7.g(r11)
            r11 = r10[r6]
            double r11 = r11.e()
            r1 = r10[r6]
            double r1 = r1.a()
            double r1 = r1 * r3
            double r1 = r1 + r11
            r13[r0] = r1
            r11 = r10[r6]
            double r11 = r11.f()
            r10 = r10[r6]
            double r0 = r10.b()
            double r0 = r0 * r3
            double r0 = r0 + r11
            r13[r5] = r0
            return
        La5:
            r1 = r0
        La6:
            int r2 = r10.length
            if (r1 >= r2) goto Ldb
            r2 = r10[r1]
            double r3 = r2.f25393d
            int r3 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r3 > 0) goto Ld8
            boolean r3 = r2.f25406r
            if (r3 == 0) goto Lc4
            double r2 = r2.c(r11)
            r13[r0] = r2
            r10 = r10[r1]
            double r10 = r10.d(r11)
            r13[r5] = r10
            return
        Lc4:
            r2.g(r11)
            r11 = r10[r1]
            double r11 = r11.e()
            r13[r0] = r11
            r10 = r10[r1]
            double r10 = r10.f()
            r13[r5] = r10
            return
        Ld8:
            int r1 = r1 + 1
            goto La6
        Ldb:
            return
    }

    @Override // X1.b
    public final void d(double r11, float[] r13) {
            r10 = this;
            X1.a$a[] r10 = r10.f25388b
            r0 = 0
            r1 = r10[r0]
            double r2 = r1.f25392c
            int r4 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            r5 = 1
            if (r4 >= 0) goto L52
            double r11 = r11 - r2
            boolean r4 = r1.f25406r
            if (r4 == 0) goto L2c
            double r6 = r1.c(r2)
            r1 = r10[r0]
            double r8 = r1.l
            double r8 = r8 * r11
            double r8 = r8 + r6
            float r4 = (float) r8
            r13[r0] = r4
            double r1 = r1.d(r2)
            r10 = r10[r0]
            double r3 = r10.f25401m
            double r11 = r11 * r3
            double r11 = r11 + r1
            float r10 = (float) r11
            r13[r5] = r10
            return
        L2c:
            r1.g(r2)
            r1 = r10[r0]
            double r1 = r1.e()
            r3 = r10[r0]
            double r3 = r3.a()
            double r3 = r3 * r11
            double r3 = r3 + r1
            float r1 = (float) r3
            r13[r0] = r1
            r1 = r10[r0]
            double r1 = r1.f()
            r10 = r10[r0]
            double r3 = r10.b()
            double r3 = r3 * r11
            double r3 = r3 + r1
            float r10 = (float) r3
            r13[r5] = r10
            return
        L52:
            int r1 = r10.length
            int r1 = r1 - r5
            r1 = r10[r1]
            double r1 = r1.f25393d
            int r1 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r1 <= 0) goto L9d
            int r1 = r10.length
            int r1 = r1 - r5
            r1 = r10[r1]
            double r1 = r1.f25393d
            double r3 = r11 - r1
            int r6 = r10.length
            int r6 = r6 - r5
            r7 = r10[r6]
            boolean r8 = r7.f25406r
            if (r8 == 0) goto L87
            double r11 = r7.c(r1)
            r7 = r10[r6]
            double r8 = r7.l
            double r8 = r8 * r3
            double r8 = r8 + r11
            float r11 = (float) r8
            r13[r0] = r11
            double r11 = r7.d(r1)
            r10 = r10[r6]
            double r0 = r10.f25401m
            double r3 = r3 * r0
            double r3 = r3 + r11
            float r10 = (float) r3
            r13[r5] = r10
            return
        L87:
            r7.g(r11)
            r11 = r10[r6]
            double r11 = r11.e()
            float r11 = (float) r11
            r13[r0] = r11
            r10 = r10[r6]
            double r10 = r10.f()
            float r10 = (float) r10
            r13[r5] = r10
            return
        L9d:
            r1 = r0
        L9e:
            int r2 = r10.length
            if (r1 >= r2) goto Ld7
            r2 = r10[r1]
            double r3 = r2.f25393d
            int r3 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r3 > 0) goto Ld4
            boolean r3 = r2.f25406r
            if (r3 == 0) goto Lbe
            double r2 = r2.c(r11)
            float r2 = (float) r2
            r13[r0] = r2
            r10 = r10[r1]
            double r10 = r10.d(r11)
            float r10 = (float) r10
            r13[r5] = r10
            return
        Lbe:
            r2.g(r11)
            r11 = r10[r1]
            double r11 = r11.e()
            float r11 = (float) r11
            r13[r0] = r11
            r10 = r10[r1]
            double r10 = r10.f()
            float r10 = (float) r10
            r13[r5] = r10
            return
        Ld4:
            int r1 = r1 + 1
            goto L9e
        Ld7:
            return
    }

    @Override // X1.b
    public final void e(double r8, double[] r10) {
            r7 = this;
            X1.a$a[] r7 = r7.f25388b
            r0 = 0
            r1 = r7[r0]
            double r1 = r1.f25392c
            int r3 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            r4 = 1
            if (r3 >= 0) goto Le
            r8 = r1
            goto L1e
        Le:
            int r1 = r7.length
            int r1 = r1 - r4
            r1 = r7[r1]
            double r1 = r1.f25393d
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r1 <= 0) goto L1e
            int r8 = r7.length
            int r8 = r8 - r4
            r8 = r7[r8]
            double r8 = r8.f25393d
        L1e:
            r1 = r0
        L1f:
            int r2 = r7.length
            if (r1 >= r2) goto L4e
            r2 = r7[r1]
            double r5 = r2.f25393d
            int r3 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r3 > 0) goto L4b
            boolean r3 = r2.f25406r
            if (r3 == 0) goto L37
            double r7 = r2.l
            r10[r0] = r7
            double r7 = r2.f25401m
            r10[r4] = r7
            return
        L37:
            r2.g(r8)
            r8 = r7[r1]
            double r8 = r8.a()
            r10[r0] = r8
            r7 = r7[r1]
            double r7 = r7.b()
            r10[r4] = r7
            return
        L4b:
            int r1 = r1 + 1
            goto L1f
        L4e:
            return
    }

    @Override // X1.b
    public final double[] f() {
            r0 = this;
            double[] r0 = r0.f25387a
            return r0
    }
}
