package W0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o extends W0.c {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final J3.C1348l f24704r = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final W0.q f24705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f24706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f24707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final W0.p f24708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f24709h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f24710i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f24711j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final W0.i f24712k;
    public final W0.o.c l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final J4.K0 f24713m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final W0.i f24714n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final W0.o.b f24715o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final J4.L0 f24716p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f24717q;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static float a(float[] r8) {
                int r0 = r8.length
                r1 = 6
                r2 = 0
                if (r0 >= r1) goto L6
                return r2
            L6:
                r0 = 0
                r0 = r8[r0]
                r1 = 1
                r1 = r8[r1]
                r3 = 2
                r3 = r8[r3]
                r4 = 3
                r4 = r8[r4]
                r5 = 4
                r5 = r8[r5]
                r6 = 5
                r8 = r8[r6]
                float r6 = r0 * r4
                float r7 = r1 * r5
                float r7 = r7 + r6
                float r6 = r3 * r8
                float r6 = r6 + r7
                float r4 = r4 * r5
                float r6 = r6 - r4
                float r1 = r1 * r3
                float r6 = r6 - r1
                float r0 = r0 * r8
                float r6 = r6 - r0
                r8 = 1056964608(0x3f000000, float:0.5)
                float r6 = r6 * r8
                int r8 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
                if (r8 >= 0) goto L2f
                float r8 = -r6
                return r8
            L2f:
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.l<java.lang.Double, java.lang.Double> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ W0.o f24718a;

        public b(W0.o r1) {
                r0 = this;
                r0.f24718a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final java.lang.Double invoke(java.lang.Double r7) {
                r6 = this;
                java.lang.Number r7 = (java.lang.Number) r7
                double r0 = r7.doubleValue()
                W0.o r6 = r6.f24718a
                W0.i r7 = r6.f24714n
                float r2 = r6.f24706e
                double r2 = (double) r2
                float r6 = r6.f24707f
                double r4 = (double) r6
                double r0 = p425ui.j.f(r0, r2, r4)
                double r6 = r7.h(r0)
                java.lang.Double r6 = java.lang.Double.valueOf(r6)
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.l<java.lang.Double, java.lang.Double> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ W0.o f24719a;

        public c(W0.o r1) {
                r0 = this;
                r0.f24719a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final java.lang.Double invoke(java.lang.Double r9) {
                r8 = this;
                java.lang.Number r9 = (java.lang.Number) r9
                double r0 = r9.doubleValue()
                W0.o r8 = r8.f24719a
                W0.i r9 = r8.f24712k
                double r2 = r9.h(r0)
                float r9 = r8.f24706e
                double r4 = (double) r9
                float r8 = r8.f24707f
                double r6 = (double) r8
                double r8 = p425ui.j.f(r2, r4, r6)
                java.lang.Double r8 = java.lang.Double.valueOf(r8)
                return r8
        }
    }

    static {
            J3.l r0 = new J3.l
            r0.<init>()
            W0.o.f24704r = r0
            return
    }

    public o(java.lang.String r17, float[] r18, W0.q r19, double r20, float r22, float r23, int r24) {
            r16 = this;
            r1 = r20
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            J3.l r3 = W0.o.f24704r
            if (r0 != 0) goto Lc
            r11 = r3
            goto L12
        Lc:
            W0.m r4 = new W0.m
            r4.<init>(r1)
            r11 = r4
        L12:
            if (r0 != 0) goto L16
        L14:
            r12 = r3
            goto L1c
        L16:
            W0.n r3 = new W0.n
            r3.<init>(r1)
            goto L14
        L1c:
            W0.p r14 = new W0.p
            r7 = 0
            r9 = 0
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r5 = 0
            r0 = r14
            r0.<init>(r1, r3, r5, r7, r9)
            r9 = 0
            r5 = r16
            r6 = r17
            r7 = r18
            r8 = r19
            r13 = r23
            r15 = r24
            r10 = r11
            r11 = r12
            r12 = r22
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
    }

    public o(java.lang.String r16, float[] r17, W0.q r18, W0.p r19, int r20) {
            r15 = this;
            r9 = r19
            double r0 = r9.f24720a
            r2 = -4609434218613702656(0xc008000000000000, double:-3.0)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto Lc
            r4 = 1
            goto Ld
        Lc:
            r4 = 0
        Ld:
            r5 = -4611686018427387904(0xc000000000000000, double:-2.0)
            r7 = 0
            double r10 = r9.f24726g
            double r12 = r9.f24725f
            if (r4 == 0) goto L1d
            G8.k r4 = new G8.k
            r4.<init>(r9)
            goto L3d
        L1d:
            int r4 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r4 != 0) goto L28
            G8.l r4 = new G8.l
            r14 = 2
            r4.<init>(r9, r14)
            goto L3d
        L28:
            int r4 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r4 != 0) goto L37
            int r4 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r4 != 0) goto L37
            J4.N0 r4 = new J4.N0
            r14 = 4
            r4.<init>(r9, r14)
            goto L3d
        L37:
            J4.Y r4 = new J4.Y
            r14 = 3
            r4.<init>(r9, r14)
        L3d:
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L49
            G8.g r0 = new G8.g
            r1 = 4
            r0.<init>(r9, r1)
        L47:
            r6 = r0
            goto L69
        L49:
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 != 0) goto L54
            J4.S r0 = new J4.S
            r1 = 4
            r0.<init>(r9, r1)
            goto L47
        L54:
            int r0 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r0 != 0) goto L63
            int r0 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r0 != 0) goto L63
            G8.i r0 = new G8.i
            r1 = 2
            r0.<init>(r9, r1)
            goto L47
        L63:
            J4.U r0 = new J4.U
            r0.<init>(r9)
            goto L47
        L69:
            r8 = 1065353216(0x3f800000, float:1.0)
            r5 = r4
            r4 = 0
            r7 = 0
            r0 = r15
            r1 = r16
            r2 = r17
            r3 = r18
            r10 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public o(java.lang.String r34, float[] r35, W0.q r36, float[] r37, W0.i r38, W0.i r39, float r40, float r41, W0.p r42, int r43) {
            r33 = this;
            r0 = r33
            r1 = r35
            r2 = r36
            r3 = r37
            r4 = r38
            r5 = r39
            r6 = r40
            r7 = r41
            r8 = r43
            r11 = 9
            r16 = 8
            r9 = 0
            r17 = 7
            r10 = 6
            r18 = 2
            r12 = 1
            r19 = 3
            r20 = 4
            long r13 = W0.b.f24654a
            r15 = r34
            r21 = 5
            r0.<init>(r8, r13, r15)
            r0.f24705d = r2
            r0.f24706e = r6
            r0.f24707f = r7
            r13 = r42
            r0.f24708g = r13
            r0.f24712k = r4
            W0.o$c r13 = new W0.o$c
            r13.<init>(r0)
            r0.l = r13
            J4.K0 r13 = new J4.K0
            r13.<init>(r0)
            r0.f24713m = r13
            r0.f24714n = r5
            W0.o$b r13 = new W0.o$b
            r13.<init>(r0)
            r0.f24715o = r13
            J4.L0 r13 = new J4.L0
            r13.<init>(r0)
            r0.f24716p = r13
            int r13 = r1.length
            if (r13 == r10) goto L63
            int r13 = r1.length
            if (r13 != r11) goto L5b
            goto L63
        L5b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ"
            r0.<init>(r1)
            throw r0
        L63:
            int r13 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r13 >= 0) goto L27c
            float[] r13 = new float[r10]
            int r14 = r1.length
            if (r14 != r11) goto La3
            r14 = r1[r9]
            r15 = r1[r12]
            float r22 = r14 + r15
            r23 = r1[r18]
            float r22 = r22 + r23
            float r14 = r14 / r22
            r13[r9] = r14
            float r15 = r15 / r22
            r13[r12] = r15
            r14 = r1[r19]
            r15 = r1[r20]
            float r22 = r14 + r15
            r23 = r1[r21]
            float r22 = r22 + r23
            float r14 = r14 / r22
            r13[r18] = r14
            float r15 = r15 / r22
            r13[r19] = r15
            r14 = r1[r10]
            r15 = r1[r17]
            float r22 = r14 + r15
            r1 = r1[r16]
            float r22 = r22 + r1
            float r14 = r14 / r22
            r13[r20] = r14
            float r15 = r15 / r22
            r13[r21] = r15
            goto La6
        La3:
            java.lang.System.arraycopy(r1, r9, r13, r9, r10)
        La6:
            r0.f24709h = r13
            if (r3 != 0) goto L12c
            r3 = r13[r9]
            r14 = r13[r12]
            r15 = r13[r18]
            r22 = r13[r19]
            r23 = r13[r20]
            r24 = r13[r21]
            r34 = 1065353216(0x3f800000, float:1.0)
            float r1 = (float) r12
            float r25 = r1 - r3
            float r25 = r25 / r14
            float r26 = r1 - r15
            float r26 = r26 / r22
            float r27 = r1 - r23
            float r27 = r27 / r24
            r28 = r9
            float r9 = r2.f24727a
            float r1 = r1 - r9
            r29 = r12
            float r12 = r2.f24728b
            float r1 = r1 / r12
            float r30 = r3 / r14
            float r31 = r15 / r22
            float r32 = r23 / r24
            float r9 = r9 / r12
            float r1 = r1 - r25
            float r31 = r31 - r30
            float r1 = r1 * r31
            float r9 = r9 - r30
            float r26 = r26 - r25
            float r12 = r9 * r26
            float r1 = r1 - r12
            float r27 = r27 - r25
            float r27 = r27 * r31
            float r32 = r32 - r30
            float r26 = r26 * r32
            float r27 = r27 - r26
            float r1 = r1 / r27
            float r32 = r32 * r1
            float r9 = r9 - r32
            float r9 = r9 / r31
            float r12 = r34 - r9
            float r12 = r12 - r1
            float r25 = r12 / r14
            float r26 = r9 / r22
            float r27 = r1 / r24
            float r30 = r25 * r3
            float r3 = r34 - r3
            float r3 = r3 - r14
            float r3 = r3 * r25
            float r14 = r26 * r15
            float r15 = r34 - r15
            float r15 = r15 - r22
            float r15 = r15 * r26
            float r22 = r27 * r23
            float r23 = r34 - r23
            float r23 = r23 - r24
            float r23 = r23 * r27
            float[] r11 = new float[r11]
            r11[r28] = r30
            r11[r29] = r12
            r11[r18] = r3
            r11[r19] = r14
            r11[r20] = r9
            r11[r21] = r15
            r11[r10] = r22
            r11[r17] = r1
            r11[r16] = r23
            r0.f24710i = r11
            goto L137
        L12c:
            r28 = r9
            r29 = r12
            r34 = 1065353216(0x3f800000, float:1.0)
            int r1 = r3.length
            if (r1 != r11) goto L267
            r0.f24710i = r3
        L137:
            float[] r1 = r0.f24710i
            float[] r1 = W0.d.e(r1)
            r0.f24711j = r1
            float r1 = W0.o.a.a(r13)
            float[] r3 = W0.e.f24662a
            float[] r3 = W0.e.f24663b
            float r3 = W0.o.a.a(r3)
            float r1 = r1 / r3
            r3 = 1063675494(0x3f666666, float:0.9)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L1e1
            float[] r1 = W0.e.f24662a
            r9 = r13[r28]
            r11 = r1[r28]
            float r9 = r9 - r11
            r12 = r13[r29]
            r14 = r1[r29]
            float r12 = r12 - r14
            r15 = r13[r18]
            r16 = r1[r18]
            float r15 = r15 - r16
            r17 = r13[r19]
            r22 = r1[r19]
            float r17 = r17 - r22
            r23 = r13[r20]
            r24 = r1[r20]
            float r23 = r23 - r24
            r25 = r13[r21]
            r1 = r1[r21]
            float r25 = r25 - r1
            r35 = 0
            float[] r3 = new float[r10]
            r3[r28] = r9
            r3[r29] = r12
            r3[r18] = r15
            r3[r19] = r17
            r3[r20] = r23
            r3[r21] = r25
            r9 = r3[r28]
            r12 = r3[r29]
            float r15 = r11 - r24
            float r17 = r14 - r1
            float r17 = r17 * r9
            float r15 = r15 * r12
            float r17 = r17 - r15
            int r15 = (r17 > r35 ? 1 : (r17 == r35 ? 0 : -1))
            if (r15 < 0) goto L1e3
            float r15 = r11 - r16
            float r17 = r14 - r22
            float r15 = r15 * r12
            float r17 = r17 * r9
            float r15 = r15 - r17
            int r9 = (r15 > r35 ? 1 : (r15 == r35 ? 0 : -1))
            if (r9 >= 0) goto L1a6
            goto L1e3
        L1a6:
            r9 = r3[r18]
            r12 = r3[r19]
            float r15 = r16 - r11
            float r17 = r22 - r14
            float r17 = r17 * r9
            float r15 = r15 * r12
            float r17 = r17 - r15
            int r15 = (r17 > r35 ? 1 : (r17 == r35 ? 0 : -1))
            if (r15 < 0) goto L1e3
            float r15 = r16 - r24
            float r17 = r22 - r1
            float r15 = r15 * r12
            float r17 = r17 * r9
            float r15 = r15 - r17
            int r9 = (r15 > r35 ? 1 : (r15 == r35 ? 0 : -1))
            if (r9 >= 0) goto L1c5
            goto L1e3
        L1c5:
            r9 = r3[r20]
            r3 = r3[r21]
            float r12 = r24 - r16
            float r15 = r1 - r22
            float r15 = r15 * r9
            float r12 = r12 * r3
            float r15 = r15 - r12
            int r12 = (r15 > r35 ? 1 : (r15 == r35 ? 0 : -1))
            if (r12 < 0) goto L1e3
            float r24 = r24 - r11
            float r1 = r1 - r14
            float r24 = r24 * r3
            float r1 = r1 * r9
            float r24 = r24 - r1
            int r1 = (r24 > r35 ? 1 : (r24 == r35 ? 0 : -1))
            if (r1 < 0) goto L1e3
            goto L1e5
        L1e1:
            r35 = 0
        L1e3:
            int r1 = (r6 > r35 ? 1 : (r6 == r35 ? 0 : -1))
        L1e5:
            if (r8 != 0) goto L1e9
            goto L25f
        L1e9:
            float[] r1 = W0.e.f24662a
            if (r13 != r1) goto L1ee
            goto L210
        L1ee:
            r3 = r28
        L1f0:
            if (r3 >= r10) goto L210
            r8 = r13[r3]
            r9 = r1[r3]
            int r8 = java.lang.Float.compare(r8, r9)
            if (r8 == 0) goto L20d
            r8 = r13[r3]
            r9 = r1[r3]
            float r8 = r8 - r9
            float r8 = java.lang.Math.abs(r8)
            r9 = 981668463(0x3a83126f, float:0.001)
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r8 <= 0) goto L20d
            goto L262
        L20d:
            int r3 = r3 + 1
            goto L1f0
        L210:
            W0.q r1 = W0.j.f24696d
            boolean r1 = W0.d.c(r2, r1)
            if (r1 != 0) goto L219
            goto L262
        L219:
            int r1 = (r6 > r35 ? 1 : (r6 == r35 ? 0 : -1))
            if (r1 != 0) goto L262
            int r1 = (r7 > r34 ? 1 : (r7 == r34 ? 0 : -1))
            if (r1 != 0) goto L262
            float[] r1 = W0.e.f24662a
            W0.o r1 = W0.e.f24666e
            r2 = 0
        L227:
            r6 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 > 0) goto L25f
            W0.i r6 = r1.f24712k
            double r7 = r4.h(r2)
            double r9 = r6.h(r2)
            double r7 = r7 - r9
            double r6 = java.lang.Math.abs(r7)
            r8 = 4562254508917369340(0x3f50624dd2f1a9fc, double:0.001)
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 > 0) goto L262
            W0.i r6 = r1.f24714n
            double r10 = r5.h(r2)
            double r6 = r6.h(r2)
            double r10 = r10 - r6
            double r6 = java.lang.Math.abs(r10)
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 > 0) goto L262
            r6 = 4571171282956062736(0x3f70101010101010, double:0.00392156862745098)
            double r2 = r2 + r6
            goto L227
        L25f:
            r9 = r29
            goto L264
        L262:
            r9 = r28
        L264:
            r0.f24717q = r9
            return
        L267:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Transform must have 9 entries! Has "
            r1.<init>(r2)
            int r2 = r3.length
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L27c:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Invalid range: min="
            r1.<init>(r2)
            r1.append(r6)
            java.lang.String r2 = ", max="
            r1.append(r2)
            r1.append(r7)
            java.lang.String r2 = "; min must be strictly < max"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    @Override // W0.c
    public final float[] a(float[] r4) {
            r3 = this;
            float[] r0 = r3.f24711j
            W0.d.g(r0, r4)
            int r0 = r4.length
            r1 = 3
            if (r0 >= r1) goto La
            return r4
        La:
            r0 = 0
            r1 = r4[r0]
            double r1 = (double) r1
            J4.K0 r3 = r3.f24713m
            double r1 = r3.h(r1)
            float r1 = (float) r1
            r4[r0] = r1
            r0 = 1
            r1 = r4[r0]
            double r1 = (double) r1
            double r1 = r3.h(r1)
            float r1 = (float) r1
            r4[r0] = r1
            r0 = 2
            r1 = r4[r0]
            double r1 = (double) r1
            double r1 = r3.h(r1)
            float r3 = (float) r1
            r4[r0] = r3
            return r4
    }

    @Override // W0.c
    public final float b(int r1) {
            r0 = this;
            float r0 = r0.f24707f
            return r0
    }

    @Override // W0.c
    public final float c(int r1) {
            r0 = this;
            float r0 = r0.f24706e
            return r0
    }

    @Override // W0.c
    public final boolean d() {
            r0 = this;
            boolean r0 = r0.f24717q
            return r0
    }

    @Override // W0.c
    public final long e(float r4, float r5, float r6) {
            r3 = this;
            double r0 = (double) r4
            J4.L0 r4 = r3.f24716p
            double r0 = r4.h(r0)
            float r0 = (float) r0
            double r1 = (double) r5
            double r1 = r4.h(r1)
            float r5 = (float) r1
            double r1 = (double) r6
            double r1 = r4.h(r1)
            float r4 = (float) r1
            float[] r3 = r3.f24710i
            int r6 = r3.length
            r1 = 9
            if (r6 >= r1) goto L1e
            r3 = 0
            return r3
        L1e:
            r6 = 0
            r6 = r3[r6]
            float r6 = r6 * r0
            r1 = 3
            r1 = r3[r1]
            float r1 = r1 * r5
            float r1 = r1 + r6
            r6 = 6
            r6 = r3[r6]
            float r6 = r6 * r4
            float r6 = r6 + r1
            r1 = 1
            r1 = r3[r1]
            float r1 = r1 * r0
            r0 = 4
            r0 = r3[r0]
            float r0 = r0 * r5
            float r0 = r0 + r1
            r5 = 7
            r3 = r3[r5]
            float r3 = r3 * r4
            float r3 = r3 + r0
            int r4 = java.lang.Float.floatToRawIntBits(r6)
            long r4 = (long) r4
            int r3 = java.lang.Float.floatToRawIntBits(r3)
            long r0 = (long) r3
            r3 = 32
            long r3 = r4 << r3
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r0
            long r3 = r3 | r5
            return r3
    }

    @Override // W0.c
    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L67
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<W0.o> r3 = W0.o.class
            if (r3 == r2) goto L10
            goto L67
        L10:
            boolean r2 = super.equals(r5)
            if (r2 != 0) goto L17
            return r1
        L17:
            W0.o r5 = (W0.o) r5
            float r2 = r5.f24706e
            float r3 = r4.f24706e
            int r2 = java.lang.Float.compare(r2, r3)
            if (r2 == 0) goto L24
            return r1
        L24:
            float r2 = r5.f24707f
            float r3 = r4.f24707f
            int r2 = java.lang.Float.compare(r2, r3)
            if (r2 == 0) goto L2f
            return r1
        L2f:
            W0.q r2 = r4.f24705d
            W0.q r3 = r5.f24705d
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L3a
            return r1
        L3a:
            float[] r2 = r4.f24709h
            float[] r3 = r5.f24709h
            boolean r2 = java.util.Arrays.equals(r2, r3)
            if (r2 != 0) goto L45
            return r1
        L45:
            W0.p r2 = r5.f24708g
            W0.p r3 = r4.f24708g
            if (r3 == 0) goto L50
            boolean r4 = kotlin.jvm.internal.l.c(r3, r2)
            return r4
        L50:
            if (r2 != 0) goto L53
            return r0
        L53:
            W0.i r0 = r4.f24712k
            W0.i r2 = r5.f24712k
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 != 0) goto L5e
            return r1
        L5e:
            W0.i r4 = r4.f24714n
            W0.i r5 = r5.f24714n
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            return r4
        L67:
            return r1
    }

    @Override // W0.c
    public final float[] f(float[] r5) {
            r4 = this;
            int r0 = r5.length
            r1 = 3
            if (r0 >= r1) goto L5
            return r5
        L5:
            r0 = 0
            r1 = r5[r0]
            double r1 = (double) r1
            J4.L0 r3 = r4.f24716p
            double r1 = r3.h(r1)
            float r1 = (float) r1
            r5[r0] = r1
            r0 = 1
            r1 = r5[r0]
            double r1 = (double) r1
            double r1 = r3.h(r1)
            float r1 = (float) r1
            r5[r0] = r1
            r0 = 2
            r1 = r5[r0]
            double r1 = (double) r1
            double r1 = r3.h(r1)
            float r1 = (float) r1
            r5[r0] = r1
            float[] r4 = r4.f24710i
            W0.d.g(r4, r5)
            return r5
    }

    @Override // W0.c
    public final float g(float r4, float r5, float r6) {
            r3 = this;
            double r0 = (double) r4
            J4.L0 r4 = r3.f24716p
            double r0 = r4.h(r0)
            float r0 = (float) r0
            double r1 = (double) r5
            double r1 = r4.h(r1)
            float r5 = (float) r1
            double r1 = (double) r6
            double r1 = r4.h(r1)
            float r4 = (float) r1
            float[] r3 = r3.f24710i
            r6 = 2
            r6 = r3[r6]
            float r6 = r6 * r0
            r0 = 5
            r0 = r3[r0]
            float r0 = r0 * r5
            float r0 = r0 + r6
            r5 = 8
            r3 = r3[r5]
            float r3 = r3 * r4
            float r3 = r3 + r0
            return r3
    }

    @Override // W0.c
    public final long h(float r5, float r6, float r7, float r8, W0.c r9) {
            r4 = this;
            float[] r0 = r4.f24711j
            r1 = 0
            r1 = r0[r1]
            float r1 = r1 * r5
            r2 = 3
            r2 = r0[r2]
            float r2 = r2 * r6
            float r2 = r2 + r1
            r1 = 6
            r1 = r0[r1]
            float r1 = r1 * r7
            float r1 = r1 + r2
            r2 = 1
            r2 = r0[r2]
            float r2 = r2 * r5
            r3 = 4
            r3 = r0[r3]
            float r3 = r3 * r6
            float r3 = r3 + r2
            r2 = 7
            r2 = r0[r2]
            float r2 = r2 * r7
            float r2 = r2 + r3
            r3 = 2
            r3 = r0[r3]
            float r3 = r3 * r5
            r5 = 5
            r5 = r0[r5]
            float r5 = r5 * r6
            float r5 = r5 + r3
            r6 = 8
            r6 = r0[r6]
            float r6 = r6 * r7
            float r6 = r6 + r5
            double r0 = (double) r1
            J4.K0 r4 = r4.f24713m
            double r0 = r4.h(r0)
            float r5 = (float) r0
            double r0 = (double) r2
            double r0 = r4.h(r0)
            float r7 = (float) r0
            double r0 = (double) r6
            double r0 = r4.h(r0)
            float r4 = (float) r0
            long r4 = F3.m.b(r5, r7, r4, r8, r9)
            return r4
    }

    @Override // W0.c
    public final int hashCode() {
            r5 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            W0.q r1 = r5.f24705d
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            float[] r0 = r5.f24709h
            int r0 = java.util.Arrays.hashCode(r0)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r5.f24706e
            r2 = 0
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r4 = 0
            if (r3 != 0) goto L22
            r1 = r4
            goto L26
        L22:
            int r1 = java.lang.Float.floatToIntBits(r1)
        L26:
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r5.f24707f
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 != 0) goto L31
            r1 = r4
            goto L35
        L31:
            int r1 = java.lang.Float.floatToIntBits(r1)
        L35:
            int r0 = r0 + r1
            int r0 = r0 * 31
            W0.p r1 = r5.f24708g
            if (r1 == 0) goto L40
            int r4 = r1.hashCode()
        L40:
            int r0 = r0 + r4
            if (r1 != 0) goto L56
            int r0 = r0 * 31
            W0.i r1 = r5.f24712k
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            W0.i r5 = r5.f24714n
            int r5 = r5.hashCode()
            int r5 = r5 + r1
            return r5
        L56:
            return r0
    }
}
