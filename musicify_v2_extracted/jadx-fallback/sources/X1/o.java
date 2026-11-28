package X1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public X1.b f25477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f25479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[][] f25480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.String f25482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f25483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f25484h;

    public final float a(float r4) {
            r3 = this;
            int r3 = r3.f25478b
            r0 = 1086918619(0x40c90fdb, float:6.2831855)
            r1 = 1073741824(0x40000000, float:2.0)
            r2 = 1065353216(0x3f800000, float:1.0)
            switch(r3) {
                case 1: goto L3a;
                case 2: goto L34;
                case 3: goto L2f;
                case 4: goto L2a;
                case 5: goto L22;
                case 6: goto L14;
                default: goto Lc;
            }
        Lc:
            float r4 = r4 * r0
            double r3 = (double) r4
            double r3 = java.lang.Math.sin(r3)
            float r3 = (float) r3
            return r3
        L14:
            r3 = 1082130432(0x40800000, float:4.0)
            float r4 = r4 * r3
            float r4 = r4 % r3
            float r4 = r4 - r1
            float r3 = java.lang.Math.abs(r4)
            float r3 = r2 - r3
            float r3 = r3 * r3
            float r2 = r2 - r3
            return r2
        L22:
            float r4 = r4 * r0
            double r3 = (double) r4
            double r3 = java.lang.Math.cos(r3)
            float r3 = (float) r3
            return r3
        L2a:
            float r4 = r4 * r1
            float r4 = r4 + r2
            float r4 = r4 % r1
            float r2 = r2 - r4
            return r2
        L2f:
            float r4 = r4 * r1
            float r4 = r4 + r2
            float r4 = r4 % r1
            float r4 = r4 - r2
            return r4
        L34:
            float r3 = java.lang.Math.abs(r4)
            float r2 = r2 - r3
            return r2
        L3a:
            float r4 = r4 * r0
            float r3 = java.lang.Math.signum(r4)
            return r3
    }

    public void b(float r3, float r4, float r5, int r6, int r7) {
            r2 = this;
            int r0 = r2.f25481e
            int[] r1 = r2.f25479c
            r1[r0] = r6
            float[][] r6 = r2.f25480d
            r6 = r6[r0]
            r0 = 0
            r6[r0] = r3
            r3 = 1
            r6[r3] = r4
            r4 = 2
            r6[r4] = r5
            int r4 = r2.f25478b
            int r4 = java.lang.Math.max(r4, r7)
            r2.f25478b = r4
            int r4 = r2.f25481e
            int r4 = r4 + r3
            r2.f25481e = r4
            return
    }

    public void c(int r18) {
            r17 = this;
            r0 = r17
            int r1 = r0.f25481e
            if (r1 != 0) goto L1c
            java.io.PrintStream r1 = java.lang.System.err
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Error no points added to "
            r2.<init>(r3)
            java.lang.String r0 = r0.f25482f
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.println(r0)
            return
        L1c:
            r2 = 1
            int r1 = r1 - r2
            int[] r3 = r0.f25479c
            int r4 = r3.length
            int r4 = r4 + 10
            int[] r4 = new int[r4]
            r5 = 0
            r4[r5] = r1
            r4[r2] = r5
            r1 = 2
            r6 = r1
        L2c:
            float[][] r7 = r0.f25480d
            if (r6 <= 0) goto L7a
            int r8 = r6 + (-1)
            r9 = r4[r8]
            int r10 = r6 + (-2)
            r11 = r4[r10]
            if (r9 >= r11) goto L78
            r12 = r3[r11]
            r13 = r9
            r14 = r13
        L3e:
            if (r13 >= r11) goto L57
            r15 = r3[r13]
            if (r15 > r12) goto L54
            r16 = r3[r14]
            r3[r14] = r15
            r3[r13] = r16
            r15 = r7[r14]
            r16 = r7[r13]
            r7[r14] = r16
            r7[r13] = r15
            int r14 = r14 + 1
        L54:
            int r13 = r13 + 1
            goto L3e
        L57:
            r12 = r3[r14]
            r13 = r3[r11]
            r3[r14] = r13
            r3[r11] = r12
            r12 = r7[r14]
            r13 = r7[r11]
            r7[r14] = r13
            r7[r11] = r12
            int r7 = r14 + (-1)
            r4[r10] = r7
            r4[r8] = r9
            int r7 = r6 + 1
            r4[r6] = r11
            int r6 = r6 + 2
            int r14 = r14 + 1
            r4[r7] = r14
            goto L2c
        L78:
            r6 = r10
            goto L2c
        L7a:
            r4 = r2
            r6 = r5
        L7c:
            int r8 = r3.length
            if (r4 >= r8) goto L8c
            r8 = r3[r4]
            int r9 = r4 + (-1)
            r9 = r3[r9]
            if (r8 == r9) goto L89
            int r6 = r6 + 1
        L89:
            int r4 = r4 + 1
            goto L7c
        L8c:
            if (r6 != 0) goto L8f
            r6 = r2
        L8f:
            double[] r4 = new double[r6]
            int[] r8 = new int[r1]
            r9 = 3
            r8[r2] = r9
            r8[r5] = r6
            java.lang.Class r6 = java.lang.Double.TYPE
            java.lang.Object r6 = java.lang.reflect.Array.newInstance(r6, r8)
            double[][] r6 = (double[][]) r6
            r8 = r5
            r9 = r8
        La2:
            int r10 = r0.f25481e
            if (r8 >= r10) goto Ld4
            if (r8 <= 0) goto Lb1
            r10 = r3[r8]
            int r11 = r8 + (-1)
            r11 = r3[r11]
            if (r10 != r11) goto Lb1
            goto Ld1
        Lb1:
            r10 = r3[r8]
            double r10 = (double) r10
            r12 = 4576918229304087675(0x3f847ae147ae147b, double:0.01)
            double r10 = r10 * r12
            r4[r9] = r10
            r10 = r6[r9]
            r11 = r7[r8]
            r12 = r11[r5]
            double r12 = (double) r12
            r10[r5] = r12
            r12 = r11[r2]
            double r12 = (double) r12
            r10[r2] = r12
            r11 = r11[r1]
            double r11 = (double) r11
            r10[r1] = r11
            int r9 = r9 + 1
        Ld1:
            int r8 = r8 + 1
            goto La2
        Ld4:
            r8 = r18
            X1.b r1 = X1.b.a(r8, r4, r6)
            r0.f25477a = r1
            return
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.String r0 = r4.f25482f
            java.text.DecimalFormat r1 = new java.text.DecimalFormat
            java.lang.String r2 = "##.##"
            r1.<init>(r2)
            r2 = 0
        La:
            int r3 = r4.f25481e
            if (r2 >= r3) goto L37
            java.lang.String r3 = "["
            java.lang.StringBuilder r0 = A.e.e(r0, r3)
            int[] r3 = r4.f25479c
            r3 = r3[r2]
            r0.append(r3)
            java.lang.String r3 = " , "
            r0.append(r3)
            float[][] r3 = r4.f25480d
            r3 = r3[r2]
            java.lang.String r3 = r1.format(r3)
            r0.append(r3)
            java.lang.String r3 = "] "
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            int r2 = r2 + 1
            goto La
        L37:
            return r0
    }
}
