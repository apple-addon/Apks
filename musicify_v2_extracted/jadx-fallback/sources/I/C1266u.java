package I;

/* JADX INFO: renamed from: I.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1266u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I.C1266u.a[][] f6873a;

    /* JADX INFO: renamed from: I.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f6874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f6875b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f6876c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f6877d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f6878e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f6879f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final float f6880g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f6881h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f6882i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final float[] f6883j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final float f6884k;
        public final float l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final float f6885m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final float f6886n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final float f6887o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final boolean f6888p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final float f6889q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final float f6890r;

        public a(int r18, float r19, float r20, float r21, float r22, float r23, float r24) {
                r17 = this;
                r0 = r17
                r1 = r18
                r2 = r19
                r3 = r20
                r4 = r21
                r5 = r22
                r6 = r23
                r7 = r24
                r0.<init>()
                r0.f6874a = r2
                r0.f6875b = r3
                r0.f6876c = r4
                r0.f6877d = r5
                r0.f6878e = r6
                r0.f6879f = r7
                float r8 = r6 - r4
                float r9 = r7 - r5
                r10 = 0
                r12 = 1
                if (r1 == r12) goto L33
                r13 = 4
                if (r1 == r13) goto L35
                r13 = 5
                if (r1 == r13) goto L2f
            L2d:
                r13 = 0
                goto L3a
            L2f:
                int r13 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
                if (r13 >= 0) goto L2d
            L33:
                r13 = r12
                goto L3a
            L35:
                int r13 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
                if (r13 <= 0) goto L2d
                goto L33
            L3a:
                if (r13 == 0) goto L3f
                r14 = -1082130432(0xffffffffbf800000, float:-1.0)
                goto L41
            L3f:
                r14 = 1065353216(0x3f800000, float:1.0)
            L41:
                r0.f6885m = r14
                float r15 = (float) r12
                float r2 = r3 - r2
                float r15 = r15 / r2
                r0.f6884k = r15
                r2 = 101(0x65, float:1.42E-43)
                float[] r2 = new float[r2]
                r0.f6883j = r2
                r2 = 3
                if (r1 != r2) goto L54
                r1 = r12
                goto L55
            L54:
                r1 = 0
            L55:
                if (r1 != 0) goto L6a
                float r2 = java.lang.Math.abs(r8)
                r3 = 981668463(0x3a83126f, float:0.001)
                int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                if (r2 < 0) goto L6a
                float r2 = java.lang.Math.abs(r9)
                int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                if (r2 >= 0) goto L6e
            L6a:
                r16 = r12
                goto L117
            L6e:
                float r8 = r8 * r14
                r0.f6886n = r8
                float r2 = -r14
                float r9 = r9 * r2
                r0.f6887o = r9
                if (r13 == 0) goto L79
                r2 = r6
                goto L7a
            L79:
                r2 = r4
            L7a:
                r0.f6889q = r2
                if (r13 == 0) goto L80
                r2 = r5
                goto L81
            L80:
                r2 = r7
            L81:
                r0.f6890r = r2
                float r2 = r6 - r4
                float r3 = r5 - r7
                float[] r4 = I.C1268v.f6907a
                r5 = 90
                float r6 = (float) r5
                r13 = r3
                r8 = r10
                r9 = r8
                r7 = r12
            L90:
                r14 = 4636033603912859648(0x4056800000000000, double:90.0)
                r16 = r12
                r18 = r13
                double r12 = (double) r7
                double r12 = r12 * r14
                double r14 = (double) r5
                double r12 = r12 / r14
                double r12 = java.lang.Math.toRadians(r12)
                float r12 = (float) r12
                double r12 = (double) r12
                double r14 = java.lang.Math.sin(r12)
                float r14 = (float) r14
                double r12 = java.lang.Math.cos(r12)
                float r12 = (float) r12
                float r14 = r14 * r2
                float r12 = r12 * r3
                float r9 = r14 - r9
                r13 = r10
                double r10 = (double) r9
                float r9 = r12 - r18
                r19 = r13
                r18 = r14
                double r13 = (double) r9
                double r9 = java.lang.Math.hypot(r10, r13)
                float r9 = (float) r9
                float r8 = r8 + r9
                r4[r7] = r8
                if (r7 == r5) goto Lce
                int r7 = r7 + 1
                r9 = r18
                r10 = r19
                r13 = r12
                r12 = r16
                goto L90
            Lce:
                r0.f6880g = r8
                r2 = r16
            Ld2:
                r3 = r4[r2]
                float r3 = r3 / r8
                r4[r2] = r3
                if (r2 == r5) goto Ldc
                int r2 = r2 + 1
                goto Ld2
            Ldc:
                float[] r2 = r0.f6883j
                int r3 = r2.length
                r5 = 0
            Le0:
                if (r5 >= r3) goto L10e
                float r7 = (float) r5
                r8 = 1120403456(0x42c80000, float:100.0)
                float r7 = r7 / r8
                r8 = 91
                r9 = 0
                int r8 = java.util.Arrays.binarySearch(r4, r9, r8, r7)
                if (r8 < 0) goto Lf4
                float r7 = (float) r8
                float r7 = r7 / r6
                r2[r5] = r7
                goto L10b
            Lf4:
                r10 = -1
                if (r8 != r10) goto Lfa
                r2[r5] = r19
                goto L10b
            Lfa:
                int r8 = -r8
                int r10 = r8 + (-2)
                int r8 = r8 + (-1)
                float r11 = (float) r10
                r10 = r4[r10]
                float r7 = r7 - r10
                r8 = r4[r8]
                float r8 = r8 - r10
                float r7 = r7 / r8
                float r7 = r7 + r11
                float r7 = r7 / r6
                r2[r5] = r7
            L10b:
                int r5 = r5 + 1
                goto Le0
            L10e:
                float r2 = r0.f6880g
                float r3 = r0.f6884k
                float r2 = r2 * r3
                r0.l = r2
                r12 = r1
                goto L131
            L117:
                double r1 = (double) r9
                double r3 = (double) r8
                double r1 = java.lang.Math.hypot(r1, r3)
                float r1 = (float) r1
                r0.f6880g = r1
                float r1 = r1 * r15
                r0.l = r1
                float r8 = r8 * r15
                r0.f6889q = r8
                float r9 = r9 * r15
                r0.f6890r = r9
                r1 = 2143289344(0x7fc00000, float:NaN)
                r0.f6886n = r1
                r0.f6887o = r1
                r12 = r16
            L131:
                r0.f6888p = r12
                return
        }

        public final float a() {
                r6 = this;
                float r0 = r6.f6886n
                float r1 = r6.f6882i
                float r0 = r0 * r1
                float r1 = r6.f6887o
                float r1 = -r1
                float r2 = r6.f6881h
                float r1 = r1 * r2
                double r2 = (double) r0
                double r4 = (double) r1
                double r1 = java.lang.Math.hypot(r2, r4)
                float r1 = (float) r1
                float r2 = r6.l
                float r2 = r2 / r1
                float r6 = r6.f6885m
                float r0 = r0 * r6
                float r0 = r0 * r2
                return r0
        }

        public final float b() {
                r6 = this;
                float r0 = r6.f6886n
                float r1 = r6.f6882i
                float r0 = r0 * r1
                float r1 = r6.f6887o
                float r1 = -r1
                float r2 = r6.f6881h
                float r1 = r1 * r2
                double r2 = (double) r0
                double r4 = (double) r1
                double r2 = java.lang.Math.hypot(r2, r4)
                float r0 = (float) r2
                float r2 = r6.l
                float r2 = r2 / r0
                float r6 = r6.f6885m
                float r1 = r1 * r6
                float r1 = r1 * r2
                return r1
        }

        public final void c(float r5) {
                r4 = this;
                float r0 = r4.f6885m
                r1 = -1082130432(0xffffffffbf800000, float:-1.0)
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 != 0) goto Lc
                float r0 = r4.f6875b
                float r0 = r0 - r5
                goto L10
            Lc:
                float r0 = r4.f6874a
                float r0 = r5 - r0
            L10:
                float r5 = r4.f6884k
                float r0 = r0 * r5
                r5 = 0
                int r1 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
                if (r1 > 0) goto L19
                goto L33
            L19:
                r5 = 1065353216(0x3f800000, float:1.0)
                int r1 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
                if (r1 < 0) goto L20
                goto L33
            L20:
                r5 = 100
                float r5 = (float) r5
                float r0 = r0 * r5
                int r5 = (int) r0
                float r1 = (float) r5
                float r0 = r0 - r1
                float[] r1 = r4.f6883j
                r2 = r1[r5]
                int r5 = r5 + 1
                r5 = r1[r5]
                float r5 = I6.P.a(r5, r2, r0, r2)
            L33:
                r0 = 1070141403(0x3fc90fdb, float:1.5707964)
                float r5 = r5 * r0
                double r0 = (double) r5
                double r2 = java.lang.Math.sin(r0)
                float r5 = (float) r2
                r4.f6881h = r5
                double r0 = java.lang.Math.cos(r0)
                float r5 = (float) r0
                r4.f6882i = r5
                return
        }
    }

    public C1266u(int[] r23, float[] r24, float[][] r25) {
            r22 = this;
            r0 = r24
            r22.<init>()
            int r1 = r0.length
            r2 = 1
            int r1 = r1 - r2
            I.u$a[][] r3 = new I.C1266u.a[r1][]
            r4 = 0
            r6 = r2
            r7 = r6
            r5 = r4
        Le:
            if (r5 >= r1) goto L73
            r8 = r23[r5]
            r9 = 2
            r10 = 3
            if (r8 == 0) goto L24
            if (r8 == r2) goto L2d
            if (r8 == r9) goto L2b
            if (r8 == r10) goto L26
            r10 = 4
            if (r8 == r10) goto L24
            r10 = 5
            if (r8 == r10) goto L24
            r11 = r7
            goto L2f
        L24:
            r11 = r10
            goto L2f
        L26:
            if (r6 != r2) goto L2d
            goto L2b
        L29:
            r11 = r6
            goto L2f
        L2b:
            r6 = r9
            goto L29
        L2d:
            r6 = r2
            goto L29
        L2f:
            r7 = r25[r5]
            int r8 = r5 + 1
            r18 = r25[r8]
            r12 = r0[r5]
            r13 = r0[r8]
            int r10 = r7.length
            int r10 = r10 / r9
            int r14 = r7.length
            int r14 = r14 % r9
            int r9 = r14 + r10
            I.u$a[] r10 = new I.C1266u.a[r9]
            r14 = r4
        L42:
            if (r14 >= r9) goto L6c
            int r15 = r14 * 2
            r16 = r10
            I.u$a r10 = new I.u$a
            r17 = r14
            r14 = r7[r15]
            int r19 = r15 + 1
            r20 = r15
            r15 = r7[r19]
            r20 = r18[r20]
            r19 = r18[r19]
            r21 = r19
            r19 = r16
            r16 = r20
            r20 = r17
            r17 = r21
            r10.<init>(r11, r12, r13, r14, r15, r16, r17)
            r19[r20] = r10
            int r14 = r20 + 1
            r10 = r19
            goto L42
        L6c:
            r19 = r10
            r3[r5] = r19
            r5 = r8
            r7 = r11
            goto Le
        L73:
            r5 = r22
            r5.f6873a = r3
            return
    }
}
