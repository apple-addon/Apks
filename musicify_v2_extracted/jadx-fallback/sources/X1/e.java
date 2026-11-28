package X1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public X1.e.a f25416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f25417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f25419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.util.ArrayList<X1.e.b> f25421f;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public X1.h f25422a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float[] f25423b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public double[] f25424c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float[] f25425d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float[] f25426e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float[] f25427f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public X1.b f25428g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public double[] f25429h;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f25430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f25431b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f25432c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f25433d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f25434e;

        public b(float r1, float r2, float r3, float r4, int r5) {
                r0 = this;
                r0.<init>()
                r0.f25430a = r5
                r0.f25431b = r4
                r0.f25432c = r2
                r0.f25433d = r1
                r0.f25434e = r3
                return
        }
    }

    public final float a(float r26) {
            r25 = this;
            r0 = r25
            r1 = r26
            X1.e$a r0 = r0.f25416a
            X1.b r2 = r0.f25428g
            r3 = 1
            r4 = 2
            r5 = 0
            if (r2 == 0) goto L14
            double r6 = (double) r1
            double[] r8 = r0.f25429h
            r2.c(r6, r8)
            goto L2b
        L14:
            double[] r2 = r0.f25429h
            float[] r6 = r0.f25426e
            r6 = r6[r5]
            double r6 = (double) r6
            r2[r5] = r6
            float[] r6 = r0.f25427f
            r6 = r6[r5]
            double r6 = (double) r6
            r2[r3] = r6
            float[] r6 = r0.f25423b
            r6 = r6[r5]
            double r6 = (double) r6
            r2[r4] = r6
        L2b:
            double[] r2 = r0.f25429h
            r5 = r2[r5]
            r7 = r2[r3]
            double r1 = (double) r1
            X1.h r9 = r0.f25422a
            r9.getClass()
            r10 = 0
            int r12 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            r15 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            if (r12 > 0) goto L46
            r25 = r4
            r17 = r5
        L43:
            r21 = 4611686018427387904(0x4000000000000000, double:2.0)
            goto L8c
        L46:
            int r10 = (r1 > r15 ? 1 : (r1 == r15 ? 0 : -1))
            if (r10 < 0) goto L50
            r25 = r4
            r17 = r5
            r10 = r15
            goto L43
        L50:
            double[] r10 = r9.f25443b
            int r10 = java.util.Arrays.binarySearch(r10, r1)
            if (r10 >= 0) goto L5a
            int r10 = -r10
            int r10 = r10 - r3
        L5a:
            float[] r3 = r9.f25442a
            r11 = r3[r10]
            int r12 = r10 + (-1)
            r3 = r3[r12]
            float r11 = r11 - r3
            r25 = r4
            r17 = r5
            double r4 = (double) r11
            double[] r6 = r9.f25443b
            r10 = r6[r10]
            r19 = r6[r12]
            double r10 = r10 - r19
            double r4 = r4 / r10
            double[] r6 = r9.f25444c
            r10 = r6[r12]
            r21 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r13 = (double) r3
            double r23 = r4 * r19
            double r13 = r13 - r23
            double r23 = r1 - r19
            double r23 = r23 * r13
            double r23 = r23 + r10
            double r1 = r1 * r1
            double r19 = r19 * r19
            double r1 = r1 - r19
            double r1 = r1 * r4
            double r1 = r1 / r21
            double r10 = r1 + r23
        L8c:
            double r10 = r10 + r7
            int r1 = r9.f25446e
            r2 = 4618760256179416344(0x401921fb54442d18, double:6.283185307179586)
            r4 = 4616189618054758400(0x4010000000000000, double:4.0)
            switch(r1) {
                case 1: goto Ld6;
                case 2: goto Lcc;
                case 3: goto Lc4;
                case 4: goto Lbc;
                case 5: goto Lb5;
                case 6: goto La7;
                case 7: goto L9f;
                default: goto L99;
            }
        L99:
            double r2 = r2 * r10
            double r1 = java.lang.Math.sin(r2)
            goto Lde
        L9f:
            X1.g r1 = r9.f25445d
            double r10 = r10 % r15
            double r1 = r1.b(r10)
            goto Lde
        La7:
            double r10 = r10 * r4
            double r10 = r10 % r4
            double r10 = r10 - r21
            double r1 = java.lang.Math.abs(r10)
            double r1 = r15 - r1
            double r1 = r1 * r1
        Lb2:
            double r1 = r15 - r1
            goto Lde
        Lb5:
            double r7 = r7 + r10
            double r7 = r7 * r2
            double r1 = java.lang.Math.cos(r7)
            goto Lde
        Lbc:
            double r10 = r10 * r21
            double r10 = r10 + r15
            double r10 = r10 % r21
            double r1 = r15 - r10
            goto Lde
        Lc4:
            double r10 = r10 * r21
            double r10 = r10 + r15
            double r10 = r10 % r21
            double r1 = r10 - r15
            goto Lde
        Lcc:
            double r10 = r10 * r4
            double r10 = r10 + r15
            double r10 = r10 % r4
            double r10 = r10 - r21
            double r1 = java.lang.Math.abs(r10)
            goto Lb2
        Ld6:
            r1 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r10 = r10 % r15
            double r1 = r1 - r10
            double r1 = java.lang.Math.signum(r1)
        Lde:
            double[] r0 = r0.f25429h
            r3 = r0[r25]
            double r1 = r1 * r3
            double r1 = r1 + r17
            float r0 = (float) r1
            return r0
    }

    public void b(androidx.constraintlayout.widget.a r1) {
            r0 = this;
            return
    }

    public final void c() {
            r29 = this;
            r0 = r29
            java.util.ArrayList<X1.e$b> r1 = r0.f25421f
            int r2 = r1.size()
            if (r2 != 0) goto Lb
            return
        Lb:
            X1.d r3 = new X1.d
            r3.<init>()
            java.util.Collections.sort(r1, r3)
            double[] r3 = new double[r2]
            r4 = 2
            int[] r5 = new int[r4]
            r6 = 1
            r7 = 3
            r5[r6] = r7
            r8 = 0
            r5[r8] = r2
            java.lang.Class r9 = java.lang.Double.TYPE
            java.lang.Object r5 = java.lang.reflect.Array.newInstance(r9, r5)
            double[][] r5 = (double[][]) r5
            X1.e$a r10 = new X1.e$a
            int r11 = r0.f25418c
            java.lang.String r12 = r0.f25419d
            r10.<init>()
            X1.h r13 = new X1.h
            r13.<init>()
            float[] r14 = new float[r8]
            r13.f25442a = r14
            double[] r14 = new double[r8]
            r13.f25443b = r14
            r10.f25422a = r13
            r13.f25446e = r11
            if (r12 == 0) goto Lf7
            int r11 = r12.length()
            int r11 = r11 / r4
            double[] r11 = new double[r11]
            r16 = r7
            r7 = 40
            int r7 = r12.indexOf(r7)
            int r7 = r7 + r6
            r17 = r8
            r8 = 44
            int r18 = r12.indexOf(r8, r7)
            r19 = r18
            r18 = r6
            r6 = r19
            r19 = r17
            r20 = 4607182418800017408(0x3ff0000000000000, double:1.0)
        L65:
            r14 = -1
            if (r6 == r14) goto L81
            java.lang.String r7 = r12.substring(r7, r6)
            java.lang.String r7 = r7.trim()
            int r14 = r19 + 1
            double r22 = java.lang.Double.parseDouble(r7)
            r11[r19] = r22
            int r7 = r6 + 1
            int r6 = r12.indexOf(r8, r7)
            r19 = r14
            goto L65
        L81:
            r6 = 41
            int r6 = r12.indexOf(r6, r7)
            java.lang.String r6 = r12.substring(r7, r6)
            java.lang.String r6 = r6.trim()
            int r7 = r19 + 1
            double r14 = java.lang.Double.parseDouble(r6)
            r11[r19] = r14
            double[] r6 = java.util.Arrays.copyOf(r11, r7)
            int r7 = r6.length
            int r7 = r7 * 3
            int r7 = r7 - r4
            int r8 = r6.length
            int r8 = r8 + (-1)
            double r11 = (double) r8
            double r14 = r20 / r11
            int[] r11 = new int[r4]
            r11[r18] = r18
            r11[r17] = r7
            java.lang.Object r11 = java.lang.reflect.Array.newInstance(r9, r11)
            double[][] r11 = (double[][]) r11
            double[] r7 = new double[r7]
            r19 = r4
            r12 = r17
        Lb7:
            int r4 = r6.length
            if (r12 >= r4) goto Lef
            r22 = r6[r12]
            int r4 = r12 + r8
            r24 = r11[r4]
            r24[r17] = r22
            r24 = r14
            double r14 = (double) r12
            double r14 = r14 * r24
            r7[r4] = r14
            if (r12 <= 0) goto Lea
            int r4 = r8 * 2
            int r4 = r4 + r12
            r26 = r11[r4]
            double r27 = r22 + r20
            r26[r17] = r27
            double r26 = r14 + r20
            r7[r4] = r26
            int r4 = r12 + (-1)
            r26 = r11[r4]
            double r22 = r22 - r20
            double r22 = r22 - r24
            r26[r17] = r22
            r22 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            double r14 = r14 + r22
            double r14 = r14 - r24
            r7[r4] = r14
        Lea:
            int r12 = r12 + 1
            r14 = r24
            goto Lb7
        Lef:
            X1.g r4 = new X1.g
            r4.<init>(r7, r11)
            r13.f25445d = r4
            goto L101
        Lf7:
            r19 = r4
            r18 = r6
            r16 = r7
            r17 = r8
            r20 = 4607182418800017408(0x3ff0000000000000, double:1.0)
        L101:
            float[] r4 = new float[r2]
            r10.f25423b = r4
            double[] r4 = new double[r2]
            r10.f25424c = r4
            float[] r4 = new float[r2]
            r10.f25425d = r4
            float[] r4 = new float[r2]
            r10.f25426e = r4
            float[] r4 = new float[r2]
            r10.f25427f = r4
            float[] r2 = new float[r2]
            r0.f25416a = r10
            java.util.Iterator r1 = r1.iterator()
            r2 = r17
        L11f:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L166
            java.lang.Object r4 = r1.next()
            X1.e$b r4 = (X1.e.b) r4
            float r6 = r4.f25433d
            double r7 = (double) r6
            r10 = 4576918229304087675(0x3f847ae147ae147b, double:0.01)
            double r7 = r7 * r10
            r3[r2] = r7
            r7 = r5[r2]
            float r8 = r4.f25431b
            double r10 = (double) r8
            r7[r17] = r10
            float r10 = r4.f25432c
            double r11 = (double) r10
            r7[r18] = r11
            float r11 = r4.f25434e
            double r12 = (double) r11
            r7[r19] = r12
            X1.e$a r7 = r0.f25416a
            int r4 = r4.f25430a
            double r12 = (double) r4
            r14 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r12 = r12 / r14
            double[] r4 = r7.f25424c
            r4[r2] = r12
            float[] r4 = r7.f25425d
            r4[r2] = r6
            float[] r4 = r7.f25426e
            r4[r2] = r10
            float[] r4 = r7.f25427f
            r4[r2] = r11
            float[] r4 = r7.f25423b
            r4[r2] = r8
            int r2 = r2 + 1
            goto L11f
        L166:
            X1.e$a r0 = r0.f25416a
            double[] r1 = r0.f25424c
            int r2 = r1.length
            r4 = r19
            int[] r6 = new int[r4]
            r6[r18] = r16
            r6[r17] = r2
            java.lang.Object r2 = java.lang.reflect.Array.newInstance(r9, r6)
            double[][] r2 = (double[][]) r2
            float[] r6 = r0.f25423b
            int r7 = r6.length
            int r7 = r7 + r4
            double[] r7 = new double[r7]
            r0.f25429h = r7
            int r7 = r6.length
            int r7 = r7 + r4
            double[] r4 = new double[r7]
            r7 = r1[r17]
            r9 = 0
            int r4 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            float[] r7 = r0.f25425d
            X1.h r8 = r0.f25422a
            if (r4 <= 0) goto L196
            r4 = r7[r17]
            r8.a(r9, r4)
        L196:
            int r4 = r1.length
            int r4 = r4 + (-1)
            r11 = r1[r4]
            int r11 = (r11 > r20 ? 1 : (r11 == r20 ? 0 : -1))
            if (r11 >= 0) goto L1a6
            r4 = r7[r4]
            r11 = r20
            r8.a(r11, r4)
        L1a6:
            r4 = r17
        L1a8:
            int r11 = r2.length
            if (r4 >= r11) goto L1cc
            r11 = r2[r4]
            float[] r12 = r0.f25426e
            r12 = r12[r4]
            double r12 = (double) r12
            r11[r17] = r12
            float[] r12 = r0.f25427f
            r12 = r12[r4]
            double r12 = (double) r12
            r11[r18] = r12
            r12 = r6[r4]
            double r12 = (double) r12
            r19 = 2
            r11[r19] = r12
            r11 = r1[r4]
            r13 = r7[r4]
            r8.a(r11, r13)
            int r4 = r4 + 1
            goto L1a8
        L1cc:
            r6 = r9
            r4 = r17
        L1cf:
            float[] r11 = r8.f25442a
            int r12 = r11.length
            if (r4 >= r12) goto L1db
            r11 = r11[r4]
            double r11 = (double) r11
            double r6 = r6 + r11
            int r4 = r4 + 1
            goto L1cf
        L1db:
            r11 = r9
            r4 = r18
        L1de:
            float[] r13 = r8.f25442a
            int r14 = r13.length
            r15 = 1073741824(0x40000000, float:2.0)
            if (r4 >= r14) goto L1ff
            int r14 = r4 + (-1)
            r16 = r13[r14]
            r13 = r13[r4]
            float r16 = r16 + r13
            float r13 = r16 / r15
            double[] r15 = r8.f25443b
            r19 = r15[r4]
            r14 = r15[r14]
            double r19 = r19 - r14
            double r13 = (double) r13
            double r19 = r19 * r13
            double r11 = r19 + r11
            int r4 = r4 + 1
            goto L1de
        L1ff:
            r4 = r17
        L201:
            float[] r13 = r8.f25442a
            int r14 = r13.length
            if (r4 >= r14) goto L215
            r14 = r13[r4]
            r19 = r9
            double r9 = r6 / r11
            float r9 = (float) r9
            float r14 = r14 * r9
            r13[r4] = r14
            int r4 = r4 + 1
            r9 = r19
            goto L201
        L215:
            r19 = r9
            double[] r4 = r8.f25444c
            r4[r17] = r19
            r4 = r18
        L21d:
            float[] r6 = r8.f25442a
            int r7 = r6.length
            if (r4 >= r7) goto L23e
            int r7 = r4 + (-1)
            r9 = r6[r7]
            r6 = r6[r4]
            float r9 = r9 + r6
            float r9 = r9 / r15
            double[] r6 = r8.f25443b
            r10 = r6[r4]
            r12 = r6[r7]
            double r10 = r10 - r12
            double[] r6 = r8.f25444c
            r12 = r6[r7]
            r14 = r6
            double r6 = (double) r9
            double r10 = r10 * r6
            double r10 = r10 + r12
            r14[r4] = r10
            int r4 = r4 + 1
            goto L21d
        L23e:
            int r4 = r1.length
            r6 = r18
            if (r4 <= r6) goto L24c
            r4 = r17
            X1.b r1 = X1.b.a(r4, r1, r2)
            r0.f25428g = r1
            goto L251
        L24c:
            r4 = r17
            r1 = 0
            r0.f25428g = r1
        L251:
            X1.b.a(r4, r3, r5)
            return
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.String r0 = r4.f25417b
            java.text.DecimalFormat r1 = new java.text.DecimalFormat
            java.lang.String r2 = "##.##"
            r1.<init>(r2)
            java.util.ArrayList<X1.e$b> r4 = r4.f25421f
            java.util.Iterator r4 = r4.iterator()
        Lf:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L3f
            java.lang.Object r2 = r4.next()
            X1.e$b r2 = (X1.e.b) r2
            java.lang.String r3 = "["
            java.lang.StringBuilder r0 = A.e.e(r0, r3)
            int r3 = r2.f25430a
            r0.append(r3)
            java.lang.String r3 = " , "
            r0.append(r3)
            float r2 = r2.f25431b
            double r2 = (double) r2
            java.lang.String r2 = r1.format(r2)
            r0.append(r2)
            java.lang.String r2 = "] "
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            goto Lf
        L3f:
            return r0
    }
}
