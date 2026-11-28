package I;

/* JADX INFO: renamed from: I.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1228a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f6699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[][] f6700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[][] f6701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f6702d;

    public C1228a0(float[] r20, float[][] r21) {
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            r0.<init>()
            int r3 = r1.length
            r4 = 0
            r5 = r2[r4]
            int r5 = r5.length
            float[] r6 = new float[r5]
            r0.f6702d = r6
            int r6 = r3 + (-1)
            float[][] r7 = new float[r6][]
            r8 = r4
        L17:
            if (r8 >= r6) goto L20
            float[] r9 = new float[r5]
            r7[r8] = r9
            int r8 = r8 + 1
            goto L17
        L20:
            float[][] r8 = new float[r3][]
            r9 = r4
        L23:
            if (r9 >= r3) goto L2c
            float[] r10 = new float[r5]
            r8[r9] = r10
            int r9 = r9 + 1
            goto L23
        L2c:
            r9 = r4
        L2d:
            if (r9 >= r5) goto L6b
            r10 = r4
        L30:
            if (r10 >= r6) goto L5e
            int r11 = r10 + 1
            r12 = r1[r11]
            r13 = r1[r10]
            float r12 = r12 - r13
            r13 = r7[r10]
            r14 = r2[r11]
            r14 = r14[r9]
            r15 = r2[r10]
            r15 = r15[r9]
            float r14 = r14 - r15
            float r14 = r14 / r12
            r13[r9] = r14
            if (r10 != 0) goto L4e
            r10 = r8[r10]
            r10[r9] = r14
            goto L5c
        L4e:
            r12 = r8[r10]
            int r10 = r10 + (-1)
            r10 = r7[r10]
            r10 = r10[r9]
            float r10 = r10 + r14
            r13 = 1056964608(0x3f000000, float:0.5)
            float r10 = r10 * r13
            r12[r9] = r10
        L5c:
            r10 = r11
            goto L30
        L5e:
            r10 = r8[r6]
            int r11 = r3 + (-2)
            r11 = r7[r11]
            r11 = r11[r9]
            r10[r9] = r11
            int r9 = r9 + 1
            goto L2d
        L6b:
            r9 = 2143289344(0x7fc00000, float:NaN)
            boolean r10 = java.lang.Float.isNaN(r9)
            if (r10 != 0) goto L95
            r10 = r4
        L74:
            if (r10 >= r5) goto L95
            int r11 = r3 + (-2)
            r11 = r7[r11]
            r12 = r11[r10]
            r13 = 1
            float r13 = (float) r13
            float r13 = r13 - r9
            float r13 = r13 * r12
            r12 = r7[r4]
            r14 = r12[r10]
            float r14 = r14 * r9
            float r14 = r14 + r13
            r12[r10] = r14
            r11[r10] = r14
            r11 = r8[r6]
            r11[r10] = r14
            r11 = r8[r4]
            r11[r10] = r14
            int r10 = r10 + 1
            goto L74
        L95:
            r3 = r4
        L96:
            if (r3 >= r6) goto Lee
            r9 = r4
        L99:
            if (r9 >= r5) goto Le8
            r10 = r7[r3]
            r10 = r10[r9]
            r11 = 0
            int r12 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r12 != 0) goto Lb1
            r10 = r8[r3]
            r10[r9] = r11
            int r10 = r3 + 1
            r10 = r8[r10]
            r10[r9] = r11
            r16 = r5
            goto Le2
        Lb1:
            r11 = r8[r3]
            r11 = r11[r9]
            float r11 = r11 / r10
            int r12 = r3 + 1
            r13 = r8[r12]
            r13 = r13[r9]
            float r13 = r13 / r10
            double r14 = (double) r11
            r16 = r5
            double r4 = (double) r13
            double r4 = java.lang.Math.hypot(r14, r4)
            float r4 = (float) r4
            double r14 = (double) r4
            r17 = 4621256167635550208(0x4022000000000000, double:9.0)
            int r5 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            if (r5 <= 0) goto Le2
            r5 = 1077936128(0x40400000, float:3.0)
            float r5 = r5 / r4
            r4 = r8[r3]
            float r11 = r11 * r5
            r14 = r7[r3]
            r15 = r14[r9]
            float r11 = r11 * r15
            r4[r9] = r11
            r4 = r8[r12]
            float r5 = r5 * r13
            r11 = r14[r9]
            float r5 = r5 * r11
            r4[r9] = r5
        Le2:
            int r9 = r9 + 1
            r5 = r16
            r4 = 0
            goto L99
        Le8:
            r16 = r5
            int r3 = r3 + 1
            r4 = 0
            goto L96
        Lee:
            r0.f6699a = r1
            r0.f6700b = r2
            r0.f6701c = r8
            return
    }
}
