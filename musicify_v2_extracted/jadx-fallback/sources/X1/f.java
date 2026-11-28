package X1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends X1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double[] f25435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double[][] f25436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double[] f25437c;

    @Override // X1.b
    public final double b(double r11) {
            r10 = this;
            double[] r0 = r10.f25435a
            int r1 = r0.length
            r2 = 0
            r3 = r0[r2]
            int r5 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            double[][] r6 = r10.f25436b
            if (r5 > 0) goto L18
            r0 = r6[r2]
            r0 = r0[r2]
            double r11 = r11 - r3
            double r2 = r10.g(r3)
            double r2 = r2 * r11
            double r2 = r2 + r0
            return r2
        L18:
            int r1 = r1 + (-1)
            r3 = r0[r1]
            int r5 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r5 < 0) goto L2c
            r0 = r6[r1]
            r0 = r0[r2]
            double r11 = r11 - r3
            double r2 = r10.g(r3)
            double r2 = r2 * r11
            double r2 = r2 + r0
            return r2
        L2c:
            r10 = r2
        L2d:
            if (r10 >= r1) goto L56
            r3 = r0[r10]
            int r5 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r5 != 0) goto L3a
            r10 = r6[r10]
            r10 = r10[r2]
            return r10
        L3a:
            int r5 = r10 + 1
            r7 = r0[r5]
            int r9 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r9 >= 0) goto L54
            double r7 = r7 - r3
            double r11 = r11 - r3
            double r11 = r11 / r7
            r10 = r6[r10]
            r0 = r10[r2]
            r10 = r6[r5]
            r2 = r10[r2]
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = r4 - r11
            double r4 = r4 * r0
            double r2 = r2 * r11
            double r2 = r2 + r4
            return r2
        L54:
            r10 = r5
            goto L2d
        L56:
            r10 = 0
            return r10
    }

    @Override // X1.b
    public final void c(double r14, double[] r16) {
            r13 = this;
            double[] r0 = r13.f25435a
            int r1 = r0.length
            double[][] r2 = r13.f25436b
            r3 = 0
            r4 = r2[r3]
            int r4 = r4.length
            r5 = r0[r3]
            int r7 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            double[] r8 = r13.f25437c
            if (r7 > 0) goto L28
            r13.e(r5, r8)
            r13 = r3
        L15:
            if (r13 >= r4) goto L82
            r1 = r2[r3]
            r5 = r1[r13]
            r9 = r0[r3]
            double r9 = r14 - r9
            r11 = r8[r13]
            double r9 = r9 * r11
            double r9 = r9 + r5
            r16[r13] = r9
            int r13 = r13 + 1
            goto L15
        L28:
            int r5 = r1 + (-1)
            r6 = r0[r5]
            int r9 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r9 < 0) goto L46
            r13.e(r6, r8)
        L33:
            if (r3 >= r4) goto L82
            r13 = r2[r5]
            r6 = r13[r3]
            r9 = r0[r5]
            double r9 = r14 - r9
            r11 = r8[r3]
            double r9 = r9 * r11
            double r9 = r9 + r6
            r16[r3] = r9
            int r3 = r3 + 1
            goto L33
        L46:
            r13 = r3
        L47:
            int r5 = r1 + (-1)
            if (r13 >= r5) goto L82
            r5 = r0[r13]
            int r5 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r5 != 0) goto L5d
            r5 = r3
        L52:
            if (r5 >= r4) goto L5d
            r6 = r2[r13]
            r6 = r6[r5]
            r16[r5] = r6
            int r5 = r5 + 1
            goto L52
        L5d:
            int r5 = r13 + 1
            r6 = r0[r5]
            int r8 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r8 >= 0) goto L80
            r0 = r0[r13]
            double r6 = r6 - r0
            double r0 = r14 - r0
            double r0 = r0 / r6
        L6b:
            if (r3 >= r4) goto L82
            r6 = r2[r13]
            r6 = r6[r3]
            r8 = r2[r5]
            r8 = r8[r3]
            r10 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r10 = r10 - r0
            double r10 = r10 * r6
            double r8 = r8 * r0
            double r8 = r8 + r10
            r16[r3] = r8
            int r3 = r3 + 1
            goto L6b
        L80:
            r13 = r5
            goto L47
        L82:
            return
    }

    @Override // X1.b
    public final void d(double r14, float[] r16) {
            r13 = this;
            double[] r0 = r13.f25435a
            int r1 = r0.length
            double[][] r2 = r13.f25436b
            r3 = 0
            r4 = r2[r3]
            int r4 = r4.length
            r5 = r0[r3]
            int r7 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            double[] r8 = r13.f25437c
            if (r7 > 0) goto L29
            r13.e(r5, r8)
            r13 = r3
        L15:
            if (r13 >= r4) goto L86
            r1 = r2[r3]
            r5 = r1[r13]
            r9 = r0[r3]
            double r9 = r14 - r9
            r11 = r8[r13]
            double r9 = r9 * r11
            double r9 = r9 + r5
            float r1 = (float) r9
            r16[r13] = r1
            int r13 = r13 + 1
            goto L15
        L29:
            int r5 = r1 + (-1)
            r6 = r0[r5]
            int r9 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r9 < 0) goto L48
            r13.e(r6, r8)
        L34:
            if (r3 >= r4) goto L86
            r13 = r2[r5]
            r6 = r13[r3]
            r9 = r0[r5]
            double r9 = r14 - r9
            r11 = r8[r3]
            double r9 = r9 * r11
            double r9 = r9 + r6
            float r13 = (float) r9
            r16[r3] = r13
            int r3 = r3 + 1
            goto L34
        L48:
            r13 = r3
        L49:
            int r5 = r1 + (-1)
            if (r13 >= r5) goto L86
            r5 = r0[r13]
            int r5 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r5 != 0) goto L60
            r5 = r3
        L54:
            if (r5 >= r4) goto L60
            r6 = r2[r13]
            r6 = r6[r5]
            float r6 = (float) r6
            r16[r5] = r6
            int r5 = r5 + 1
            goto L54
        L60:
            int r5 = r13 + 1
            r6 = r0[r5]
            int r8 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r8 >= 0) goto L84
            r0 = r0[r13]
            double r6 = r6 - r0
            double r0 = r14 - r0
            double r0 = r0 / r6
        L6e:
            if (r3 >= r4) goto L86
            r6 = r2[r13]
            r6 = r6[r3]
            r8 = r2[r5]
            r8 = r8[r3]
            r10 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r10 = r10 - r0
            double r10 = r10 * r6
            double r8 = r8 * r0
            double r8 = r8 + r10
            float r6 = (float) r8
            r16[r3] = r6
            int r3 = r3 + 1
            goto L6e
        L84:
            r13 = r5
            goto L49
        L86:
            return
    }

    @Override // X1.b
    public final void e(double r10, double[] r12) {
            r9 = this;
            double[] r0 = r9.f25435a
            int r1 = r0.length
            double[][] r9 = r9.f25436b
            r2 = 0
            r3 = r9[r2]
            int r3 = r3.length
            r4 = r0[r2]
            int r6 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r6 > 0) goto L11
        Lf:
            r10 = r4
            goto L1a
        L11:
            int r4 = r1 + (-1)
            r4 = r0[r4]
            int r6 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r6 < 0) goto L1a
            goto Lf
        L1a:
            r4 = r2
        L1b:
            int r5 = r1 + (-1)
            if (r4 >= r5) goto L3d
            int r5 = r4 + 1
            r6 = r0[r5]
            int r8 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r8 > 0) goto L3b
            r10 = r0[r4]
            double r6 = r6 - r10
        L2a:
            if (r2 >= r3) goto L3d
            r10 = r9[r4]
            r10 = r10[r2]
            r0 = r9[r5]
            r0 = r0[r2]
            double r0 = r0 - r10
            double r0 = r0 / r6
            r12[r2] = r0
            int r2 = r2 + 1
            goto L2a
        L3b:
            r4 = r5
            goto L1b
        L3d:
            return
    }

    @Override // X1.b
    public final double[] f() {
            r0 = this;
            double[] r0 = r0.f25435a
            return r0
    }

    public final double g(double r9) {
            r8 = this;
            double[] r0 = r8.f25435a
            int r1 = r0.length
            r2 = 0
            r3 = r0[r2]
            int r5 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r5 >= 0) goto Lc
        La:
            r9 = r3
            goto L15
        Lc:
            int r3 = r1 + (-1)
            r3 = r0[r3]
            int r5 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r5 < 0) goto L15
            goto La
        L15:
            r3 = r2
        L16:
            int r4 = r1 + (-1)
            if (r3 >= r4) goto L34
            int r4 = r3 + 1
            r5 = r0[r4]
            int r7 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r7 > 0) goto L32
            r9 = r0[r3]
            double r5 = r5 - r9
            double[][] r8 = r8.f25436b
            r9 = r8[r3]
            r9 = r9[r2]
            r8 = r8[r4]
            r0 = r8[r2]
            double r0 = r0 - r9
            double r0 = r0 / r5
            return r0
        L32:
            r3 = r4
            goto L16
        L34:
            r8 = 0
            return r8
    }
}
