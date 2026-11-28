package X1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends X1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double[] f25438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double[][] f25439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double[][] f25440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double[] f25441d;

    public g(double[] r22, double[][] r23) {
            r21 = this;
            r0 = r21
            r1 = r22
            r2 = r23
            r0.<init>()
            int r3 = r1.length
            r4 = 0
            r5 = r2[r4]
            int r5 = r5.length
            double[] r6 = new double[r5]
            r0.f25441d = r6
            int r6 = r3 + (-1)
            r7 = 2
            int[] r8 = new int[r7]
            r9 = 1
            r8[r9] = r5
            r8[r4] = r6
            java.lang.Class r10 = java.lang.Double.TYPE
            java.lang.Object r8 = java.lang.reflect.Array.newInstance(r10, r8)
            double[][] r8 = (double[][]) r8
            int[] r11 = new int[r7]
            r11[r9] = r5
            r11[r4] = r3
            java.lang.Object r9 = java.lang.reflect.Array.newInstance(r10, r11)
            double[][] r9 = (double[][]) r9
            r10 = r4
        L31:
            if (r10 >= r5) goto L73
            r11 = r4
        L34:
            if (r11 >= r6) goto L66
            int r12 = r11 + 1
            r13 = r1[r12]
            r15 = r1[r11]
            double r13 = r13 - r15
            r15 = r8[r11]
            r16 = r2[r12]
            r16 = r16[r10]
            r18 = r2[r11]
            r18 = r18[r10]
            double r16 = r16 - r18
            double r16 = r16 / r13
            r15[r10] = r16
            if (r11 != 0) goto L54
            r11 = r9[r11]
            r11[r10] = r16
            goto L64
        L54:
            r13 = r9[r11]
            int r11 = r11 + (-1)
            r11 = r8[r11]
            r14 = r11[r10]
            double r14 = r14 + r16
            r16 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r14 = r14 * r16
            r13[r10] = r14
        L64:
            r11 = r12
            goto L34
        L66:
            r11 = r9[r6]
            int r12 = r3 + (-2)
            r12 = r8[r12]
            r12 = r12[r10]
            r11[r10] = r12
            int r10 = r10 + 1
            goto L31
        L73:
            r3 = r4
        L74:
            if (r3 >= r6) goto Lc5
            r7 = r4
        L77:
            if (r7 >= r5) goto Lc2
            r10 = r8[r3]
            r10 = r10[r7]
            r12 = 0
            int r14 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r14 != 0) goto L8e
            r10 = r9[r3]
            r10[r7] = r12
            int r10 = r3 + 1
            r10 = r9[r10]
            r10[r7] = r12
            goto Lbf
        L8e:
            r12 = r9[r3]
            r12 = r12[r7]
            double r12 = r12 / r10
            int r14 = r3 + 1
            r15 = r9[r14]
            r15 = r15[r7]
            double r10 = r15 / r10
            double r15 = java.lang.Math.hypot(r12, r10)
            r17 = 4621256167635550208(0x4022000000000000, double:9.0)
            int r17 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r17 <= 0) goto Lbf
            r17 = 4613937818241073152(0x4008000000000000, double:3.0)
            double r17 = r17 / r15
            r15 = r9[r3]
            double r12 = r12 * r17
            r16 = r8[r3]
            r19 = r16[r7]
            double r12 = r12 * r19
            r15[r7] = r12
            r12 = r9[r14]
            double r17 = r17 * r10
            r10 = r16[r7]
            double r17 = r17 * r10
            r12[r7] = r17
        Lbf:
            int r7 = r7 + 1
            goto L77
        Lc2:
            int r3 = r3 + 1
            goto L74
        Lc5:
            r0.f25438a = r1
            r0.f25439b = r2
            r0.f25440c = r9
            return
    }

    public static double g(double r10, double r12, double r14, double r16, double r18, double r20) {
            double r0 = r12 * r12
            r2 = -4604930618986332160(0xc018000000000000, double:-6.0)
            double r2 = r2 * r0
            double r2 = r2 * r16
            r4 = 4618441417868443648(0x4018000000000000, double:6.0)
            double r6 = r12 * r4
            double r8 = r6 * r16
            double r8 = r8 + r2
            double r4 = r4 * r0
            double r4 = r4 * r14
            double r4 = r4 + r8
            double r6 = r6 * r14
            double r4 = r4 - r6
            r14 = 4613937818241073152(0x4008000000000000, double:3.0)
            double r14 = r14 * r10
            double r2 = r14 * r20
            double r2 = r2 * r0
            double r2 = r2 + r4
            double r14 = r14 * r18
            double r14 = r14 * r0
            double r14 = r14 + r2
            r0 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r0 = r0 * r10
            double r0 = r0 * r20
            double r0 = r0 * r12
            double r14 = r14 - r0
            r0 = 4616189618054758400(0x4010000000000000, double:4.0)
            double r0 = r0 * r10
            double r0 = r0 * r18
            double r0 = r0 * r12
            double r14 = r14 - r0
            double r10 = r10 * r18
            double r10 = r10 + r14
            return r10
    }

    public static double i(double r12, double r14, double r16, double r18, double r20, double r22) {
            double r0 = r14 * r14
            double r2 = r0 * r14
            r4 = -4611686018427387904(0xc000000000000000, double:-2.0)
            double r4 = r4 * r2
            double r4 = r4 * r18
            r6 = 4613937818241073152(0x4008000000000000, double:3.0)
            double r6 = r6 * r0
            double r8 = r6 * r18
            double r8 = r8 + r4
            r4 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r10 = r2 * r4
            double r10 = r10 * r16
            double r10 = r10 + r8
            double r6 = r6 * r16
            double r10 = r10 - r6
            double r10 = r10 + r16
            double r6 = r12 * r22
            double r8 = r6 * r2
            double r8 = r8 + r10
            double r10 = r12 * r20
            double r2 = r2 * r10
            double r2 = r2 + r8
            double r6 = r6 * r0
            double r2 = r2 - r6
            double r12 = r12 * r4
            double r12 = r12 * r20
            double r12 = r12 * r0
            double r2 = r2 - r12
            double r10 = r10 * r14
            double r10 = r10 + r2
            return r10
    }

    @Override // X1.b
    public final double b(double r25) {
            r24 = this;
            r0 = r24
            double[] r1 = r0.f25438a
            int r2 = r1.length
            r3 = 0
            r4 = r1[r3]
            int r6 = (r25 > r4 ? 1 : (r25 == r4 ? 0 : -1))
            double[][] r7 = r0.f25439b
            if (r6 > 0) goto L1b
            r1 = r7[r3]
            r1 = r1[r3]
            double r6 = r25 - r4
            double r3 = r0.h(r4)
        L18:
            double r3 = r3 * r6
            double r3 = r3 + r1
            return r3
        L1b:
            int r2 = r2 + (-1)
            r4 = r1[r2]
            int r6 = (r25 > r4 ? 1 : (r25 == r4 ? 0 : -1))
            if (r6 < 0) goto L2e
            r1 = r7[r2]
            r1 = r1[r3]
            double r6 = r25 - r4
            double r3 = r0.h(r4)
            goto L18
        L2e:
            r4 = r3
        L2f:
            if (r4 >= r2) goto L63
            r5 = r1[r4]
            int r8 = (r25 > r5 ? 1 : (r25 == r5 ? 0 : -1))
            if (r8 != 0) goto L3c
            r0 = r7[r4]
            r0 = r0[r3]
            return r0
        L3c:
            int r8 = r4 + 1
            r9 = r1[r8]
            int r11 = (r25 > r9 ? 1 : (r25 == r9 ? 0 : -1))
            if (r11 >= 0) goto L61
            double r12 = r9 - r5
            double r1 = r25 - r5
            double r14 = r1 / r12
            r1 = r7[r4]
            r16 = r1[r3]
            r1 = r7[r8]
            r18 = r1[r3]
            double[][] r0 = r0.f25440c
            r1 = r0[r4]
            r20 = r1[r3]
            r0 = r0[r8]
            r22 = r0[r3]
            double r0 = i(r12, r14, r16, r18, r20, r22)
            return r0
        L61:
            r4 = r8
            goto L2f
        L63:
            r0 = 0
            return r0
    }

    @Override // X1.b
    public final void c(double r23, double[] r25) {
            r22 = this;
            r0 = r22
            double[] r1 = r0.f25438a
            int r2 = r1.length
            double[][] r3 = r0.f25439b
            r4 = 0
            r5 = r3[r4]
            int r5 = r5.length
            r6 = r1[r4]
            int r8 = (r23 > r6 ? 1 : (r23 == r6 ? 0 : -1))
            double[] r9 = r0.f25441d
            if (r8 > 0) goto L2a
            r0.e(r6, r9)
            r0 = r4
        L17:
            if (r0 >= r5) goto L8e
            r2 = r3[r4]
            r6 = r2[r0]
            r10 = r1[r4]
            double r10 = r23 - r10
            r12 = r9[r0]
            double r10 = r10 * r12
            double r10 = r10 + r6
            r25[r0] = r10
            int r0 = r0 + 1
            goto L17
        L2a:
            int r6 = r2 + (-1)
            r7 = r1[r6]
            int r10 = (r23 > r7 ? 1 : (r23 == r7 ? 0 : -1))
            if (r10 < 0) goto L48
            r0.e(r7, r9)
        L35:
            if (r4 >= r5) goto L8e
            r0 = r3[r6]
            r7 = r0[r4]
            r10 = r1[r6]
            double r10 = r23 - r10
            r12 = r9[r4]
            double r10 = r10 * r12
            double r10 = r10 + r7
            r25[r4] = r10
            int r4 = r4 + 1
            goto L35
        L48:
            r6 = r4
        L49:
            int r7 = r2 + (-1)
            if (r6 >= r7) goto L8e
            r7 = r1[r6]
            int r7 = (r23 > r7 ? 1 : (r23 == r7 ? 0 : -1))
            if (r7 != 0) goto L5f
            r7 = r4
        L54:
            if (r7 >= r5) goto L5f
            r8 = r3[r6]
            r8 = r8[r7]
            r25[r7] = r8
            int r7 = r7 + 1
            goto L54
        L5f:
            int r7 = r6 + 1
            r8 = r1[r7]
            int r10 = (r23 > r8 ? 1 : (r23 == r8 ? 0 : -1))
            if (r10 >= 0) goto L8c
            r1 = r1[r6]
            double r10 = r8 - r1
            double r1 = r23 - r1
            double r12 = r1 / r10
        L6f:
            if (r4 >= r5) goto L8e
            r1 = r3[r6]
            r14 = r1[r4]
            r1 = r3[r7]
            r16 = r1[r4]
            double[][] r1 = r0.f25440c
            r2 = r1[r6]
            r18 = r2[r4]
            r1 = r1[r7]
            r20 = r1[r4]
            double r1 = i(r10, r12, r14, r16, r18, r20)
            r25[r4] = r1
            int r4 = r4 + 1
            goto L6f
        L8c:
            r6 = r7
            goto L49
        L8e:
            return
    }

    @Override // X1.b
    public final void d(double r23, float[] r25) {
            r22 = this;
            r0 = r22
            double[] r1 = r0.f25438a
            int r2 = r1.length
            double[][] r3 = r0.f25439b
            r4 = 0
            r5 = r3[r4]
            int r5 = r5.length
            r6 = r1[r4]
            int r8 = (r23 > r6 ? 1 : (r23 == r6 ? 0 : -1))
            double[] r9 = r0.f25441d
            if (r8 > 0) goto L2b
            r0.e(r6, r9)
            r0 = r4
        L17:
            if (r0 >= r5) goto L92
            r2 = r3[r4]
            r6 = r2[r0]
            r10 = r1[r4]
            double r10 = r23 - r10
            r12 = r9[r0]
            double r10 = r10 * r12
            double r10 = r10 + r6
            float r2 = (float) r10
            r25[r0] = r2
            int r0 = r0 + 1
            goto L17
        L2b:
            int r6 = r2 + (-1)
            r7 = r1[r6]
            int r10 = (r23 > r7 ? 1 : (r23 == r7 ? 0 : -1))
            if (r10 < 0) goto L4a
            r0.e(r7, r9)
        L36:
            if (r4 >= r5) goto L92
            r0 = r3[r6]
            r7 = r0[r4]
            r10 = r1[r6]
            double r10 = r23 - r10
            r12 = r9[r4]
            double r10 = r10 * r12
            double r10 = r10 + r7
            float r0 = (float) r10
            r25[r4] = r0
            int r4 = r4 + 1
            goto L36
        L4a:
            r6 = r4
        L4b:
            int r7 = r2 + (-1)
            if (r6 >= r7) goto L92
            r7 = r1[r6]
            int r7 = (r23 > r7 ? 1 : (r23 == r7 ? 0 : -1))
            if (r7 != 0) goto L62
            r7 = r4
        L56:
            if (r7 >= r5) goto L62
            r8 = r3[r6]
            r8 = r8[r7]
            float r8 = (float) r8
            r25[r7] = r8
            int r7 = r7 + 1
            goto L56
        L62:
            int r7 = r6 + 1
            r8 = r1[r7]
            int r10 = (r23 > r8 ? 1 : (r23 == r8 ? 0 : -1))
            if (r10 >= 0) goto L90
            r1 = r1[r6]
            double r10 = r8 - r1
            double r1 = r23 - r1
            double r12 = r1 / r10
        L72:
            if (r4 >= r5) goto L92
            r1 = r3[r6]
            r14 = r1[r4]
            r1 = r3[r7]
            r16 = r1[r4]
            double[][] r1 = r0.f25440c
            r2 = r1[r6]
            r18 = r2[r4]
            r1 = r1[r7]
            r20 = r1[r4]
            double r1 = i(r10, r12, r14, r16, r18, r20)
            float r1 = (float) r1
            r25[r4] = r1
            int r4 = r4 + 1
            goto L72
        L90:
            r6 = r7
            goto L4b
        L92:
            return
    }

    @Override // X1.b
    public final void e(double r25, double[] r27) {
            r24 = this;
            r0 = r24
            double[] r1 = r0.f25438a
            int r2 = r1.length
            double[][] r3 = r0.f25439b
            r4 = 0
            r5 = r3[r4]
            int r5 = r5.length
            r6 = r1[r4]
            int r8 = (r25 > r6 ? 1 : (r25 == r6 ? 0 : -1))
            if (r8 > 0) goto L12
            goto L1d
        L12:
            int r6 = r2 + (-1)
            r6 = r1[r6]
            int r8 = (r25 > r6 ? 1 : (r25 == r6 ? 0 : -1))
            if (r8 < 0) goto L1b
            goto L1d
        L1b:
            r6 = r25
        L1d:
            r8 = r4
        L1e:
            int r9 = r2 + (-1)
            if (r8 >= r9) goto L51
            int r9 = r8 + 1
            r10 = r1[r9]
            int r12 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r12 > 0) goto L4f
            r1 = r1[r8]
            double r12 = r10 - r1
            double r6 = r6 - r1
            double r14 = r6 / r12
        L31:
            if (r4 >= r5) goto L51
            r1 = r3[r8]
            r16 = r1[r4]
            r1 = r3[r9]
            r18 = r1[r4]
            double[][] r1 = r0.f25440c
            r2 = r1[r8]
            r20 = r2[r4]
            r1 = r1[r9]
            r22 = r1[r4]
            double r1 = g(r12, r14, r16, r18, r20, r22)
            double r1 = r1 / r12
            r27[r4] = r1
            int r4 = r4 + 1
            goto L31
        L4f:
            r8 = r9
            goto L1e
        L51:
            return
    }

    @Override // X1.b
    public final double[] f() {
            r0 = this;
            double[] r0 = r0.f25438a
            return r0
    }

    public final double h(double r23) {
            r22 = this;
            r0 = r22
            double[] r1 = r0.f25438a
            int r2 = r1.length
            r3 = 0
            r4 = r1[r3]
            int r6 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            if (r6 >= 0) goto Ld
            goto L18
        Ld:
            int r4 = r2 + (-1)
            r4 = r1[r4]
            int r6 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            if (r6 < 0) goto L16
            goto L18
        L16:
            r4 = r23
        L18:
            r6 = r3
        L19:
            int r7 = r2 + (-1)
            if (r6 >= r7) goto L48
            int r7 = r6 + 1
            r8 = r1[r7]
            int r10 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r10 > 0) goto L46
            r1 = r1[r6]
            double r10 = r8 - r1
            double r4 = r4 - r1
            double r12 = r4 / r10
            double[][] r1 = r0.f25439b
            r2 = r1[r6]
            r14 = r2[r3]
            r1 = r1[r7]
            r16 = r1[r3]
            double[][] r0 = r0.f25440c
            r1 = r0[r6]
            r18 = r1[r3]
            r0 = r0[r7]
            r20 = r0[r3]
            double r0 = g(r10, r12, r14, r16, r18, r20)
            double r0 = r0 / r10
            return r0
        L46:
            r6 = r7
            goto L19
        L48:
            r0 = 0
            return r0
    }
}
