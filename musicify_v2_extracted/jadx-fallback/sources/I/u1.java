package I;

import I.AbstractC1262s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u1<V extends I.AbstractC1262s> implements I.n1<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.A f6897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.B f6898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public V f6901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public V f6902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f6903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public I.C1228a0 f6904h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float[][] f6905j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public V f6906k;
    public V l;

    public u1(F.A r1, F.B r2, int r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f6897a = r1
            r0.f6898b = r2
            r0.f6899c = r3
            r0.f6900d = r4
            return
    }

    public final float c(int r6, int r7) {
            r5 = this;
            F.A r0 = r5.f6897a
            int r1 = r0.f3637b
            int r1 = r1 + (-1)
            r2 = 1000(0x3e8, double:4.94E-321)
            if (r6 < r1) goto Le
            float r5 = (float) r7
        Lb:
            float r6 = (float) r2
            float r5 = r5 / r6
            return r5
        Le:
            int r1 = r0.b(r6)
            int r4 = r6 + 1
            int r4 = r0.b(r4)
            if (r7 != r1) goto L1c
            float r5 = (float) r1
            goto Lb
        L1c:
            int r4 = r4 - r1
            int r6 = r0.b(r6)
            F.B r5 = r5.f6898b
            java.lang.Object r5 = r5.b(r6)
            kotlin.Pair r5 = (kotlin.Pair) r5
            if (r5 == 0) goto L33
            java.lang.Object r5 = r5.getSecond()
            I.B r5 = (I.B) r5
            if (r5 != 0) goto L35
        L33:
            I.C r5 = I.D.f6597d
        L35:
            int r7 = r7 - r1
            float r6 = (float) r7
            float r7 = (float) r4
            float r6 = r6 / r7
            float r5 = r5.a(r6)
            float r5 = r5 * r7
            float r6 = (float) r1
            float r5 = r5 + r6
            goto Lb
    }

    @Override // I.n1
    public final int e() {
            r0 = this;
            int r0 = r0.f6900d
            return r0
    }

    public final void f(V r12, V r13, V r14) {
            r11 = this;
            V extends I.s r0 = r11.f6901e
            F.A r1 = r11.f6897a
            r2 = 0
            if (r0 != 0) goto L2a
            I.s r0 = r12.c()
            r11.f6901e = r0
            I.s r14 = r14.c()
            r11.f6902f = r14
            int r14 = r1.f3637b
            float[] r0 = new float[r14]
            r3 = r2
        L18:
            if (r3 >= r14) goto L28
            int r4 = r1.b(r3)
            float r4 = (float) r4
            r5 = 1000(0x3e8, double:4.94E-321)
            float r5 = (float) r5
            float r4 = r4 / r5
            r0[r3] = r4
            int r3 = r3 + 1
            goto L18
        L28:
            r11.f6903g = r0
        L2a:
            I.a0 r14 = r11.f6904h
            if (r14 == 0) goto L40
            V extends I.s r14 = r11.f6906k
            boolean r14 = kotlin.jvm.internal.l.c(r14, r12)
            if (r14 == 0) goto L40
            V extends I.s r14 = r11.l
            boolean r14 = kotlin.jvm.internal.l.c(r14, r13)
            if (r14 != 0) goto L3f
            goto L40
        L3f:
            return
        L40:
            V extends I.s r14 = r11.f6906k
            boolean r14 = kotlin.jvm.internal.l.c(r14, r12)
            V extends I.s r0 = r11.l
            boolean r0 = kotlin.jvm.internal.l.c(r0, r13)
            r11.f6906k = r12
            r11.l = r13
            int r3 = r12.b()
            float[][] r4 = r11.f6905j
            F.B r5 = r11.f6898b
            int r6 = r11.f6899c
            if (r4 != 0) goto Lb1
            int r14 = r1.f3637b
            float[][] r4 = new float[r14][]
            r0 = r2
        L61:
            if (r0 >= r14) goto Lae
            int r7 = r1.b(r0)
            java.lang.Object r8 = r5.b(r7)
            kotlin.Pair r8 = (kotlin.Pair) r8
            if (r7 != 0) goto L7f
            if (r8 != 0) goto L7f
            float[] r7 = new float[r3]
            r8 = r2
        L74:
            if (r8 >= r3) goto La9
            float r9 = r12.a(r8)
            r7[r8] = r9
            int r8 = r8 + 1
            goto L74
        L7f:
            if (r7 != r6) goto L91
            if (r8 != 0) goto L91
            float[] r7 = new float[r3]
            r8 = r2
        L86:
            if (r8 >= r3) goto La9
            float r9 = r13.a(r8)
            r7[r8] = r9
            int r8 = r8 + 1
            goto L86
        L91:
            kotlin.jvm.internal.l.d(r8)
            java.lang.Object r7 = r8.getFirst()
            I.s r7 = (I.AbstractC1262s) r7
            float[] r8 = new float[r3]
            r9 = r2
        L9d:
            if (r9 >= r3) goto La8
            float r10 = r7.a(r9)
            r8[r9] = r10
            int r9 = r9 + 1
            goto L9d
        La8:
            r7 = r8
        La9:
            r4[r0] = r7
            int r0 = r0 + 1
            goto L61
        Lae:
            r11.f6905j = r4
            goto Le8
        Lb1:
            if (r14 != 0) goto Lcd
            boolean r14 = r5.a(r2)
            if (r14 != 0) goto Lcd
            int r14 = F.AbstractC1101i.a(r1, r2)
            float[] r7 = new float[r3]
            r8 = r2
        Lc0:
            if (r8 >= r3) goto Lcb
            float r9 = r12.a(r8)
            r7[r8] = r9
            int r8 = r8 + 1
            goto Lc0
        Lcb:
            r4[r14] = r7
        Lcd:
            if (r0 != 0) goto Le8
            boolean r12 = r5.a(r6)
            if (r12 != 0) goto Le8
            int r12 = F.AbstractC1101i.a(r1, r6)
            float[] r14 = new float[r3]
        Ldb:
            if (r2 >= r3) goto Le6
            float r0 = r13.a(r2)
            r14[r2] = r0
            int r2 = r2 + 1
            goto Ldb
        Le6:
            r4[r12] = r14
        Le8:
            I.a0 r12 = new I.a0
            float[] r13 = r11.f6903g
            if (r13 == 0) goto Lf4
            r12.<init>(r13, r4)
            r11.f6904h = r12
            return
        Lf4:
            java.lang.String r11 = "times"
            kotlin.jvm.internal.l.m(r11)
            r11 = 0
            throw r11
    }

    @Override // I.n1
    public final int g() {
            r0 = this;
            int r0 = r0.f6899c
            return r0
    }

    @Override // I.j1
    public final V h(long r20, V r22, V r23, V r24) {
            r19 = this;
            r0 = r19
            r1 = r22
            r2 = r23
            r3 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r20 / r3
            long r3 = I.m1.a(r0, r3)
            int r3 = (int) r3
            F.B r4 = r0.f6898b
            java.lang.Object r4 = r4.b(r3)
            kotlin.Pair r4 = (kotlin.Pair) r4
            if (r4 == 0) goto L21
            java.lang.Object r0 = r4.getFirst()
            I.s r0 = (I.AbstractC1262s) r0
            return r0
        L21:
            int r4 = r0.f6899c
            if (r3 < r4) goto L26
            return r2
        L26:
            if (r3 > 0) goto L29
            return r1
        L29:
            r4 = r24
            r0.f(r1, r2, r4)
            F.A r1 = r0.f6897a
            int r1 = F.AbstractC1101i.a(r1, r3)
            r2 = -1
            if (r1 >= r2) goto L3a
            int r1 = r1 + 2
            int r1 = -r1
        L3a:
            V extends I.s r4 = r0.f6901e
            kotlin.jvm.internal.l.d(r4)
            I.a0 r5 = r0.f6904h
            kotlin.jvm.internal.l.d(r5)
            float r0 = r0.c(r1, r3)
            float[] r3 = r5.f6699a
            int r6 = r3.length
            float[][] r7 = r5.f6700b
            r8 = 0
            r9 = r7[r8]
            int r10 = r9.length
            r11 = r3[r8]
            int r12 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r12 > 0) goto L59
            r12 = r8
            goto L63
        L59:
            int r12 = r6 + (-1)
            r13 = r3[r12]
            int r13 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            if (r13 < 0) goto L62
            goto L63
        L62:
            r12 = r2
        L63:
            float[][] r13 = r5.f6701c
            if (r12 == r2) goto Ld3
            r1 = r3[r12]
            int r2 = r9.length
            int r6 = r3.length
            int r6 = r6 + (-1)
            r9 = r3[r6]
            int r14 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r14 >= 0) goto L74
            goto L75
        L74:
            r11 = r1
        L75:
            int r1 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r1 <= 0) goto L7a
            goto L7b
        L7a:
            r9 = r11
        L7b:
            float[] r1 = r5.f6702d
            int r5 = r1.length
            if (r5 >= r2) goto L81
            goto Lbf
        L81:
            r5 = r8
        L82:
            if (r5 >= r6) goto Lbf
            int r11 = r5 + 1
            r14 = r3[r11]
            int r15 = (r9 > r14 ? 1 : (r9 == r14 ? 0 : -1))
            if (r15 > 0) goto Lbd
            r6 = r3[r5]
            float r14 = r14 - r6
            float r9 = r9 - r6
            float r9 = r9 / r14
            r6 = r8
        L92:
            if (r6 >= r2) goto Lbf
            r15 = r7[r5]
            r15 = r15[r6]
            r16 = r7[r11]
            r16 = r16[r6]
            r17 = r13[r5]
            r17 = r17[r6]
            r18 = r13[r11]
            r18 = r18[r6]
            r20 = r9
            r19 = r14
            r21 = r15
            r22 = r16
            r23 = r17
            r24 = r18
            float r9 = p378s7.x.e(r19, r20, r21, r22, r23, r24)
            r15 = r20
            float r9 = r9 / r14
            r1[r6] = r9
            int r6 = r6 + 1
            r9 = r15
            goto L92
        Lbd:
            r5 = r11
            goto L82
        Lbf:
            if (r8 >= r10) goto L12c
            r2 = r7[r12]
            r2 = r2[r8]
            r5 = r3[r12]
            float r5 = r0 - r5
            r6 = r1[r8]
            float r5 = r5 * r6
            float r5 = r5 + r2
            r4.e(r5, r8)
            int r8 = r8 + 1
            goto Lbf
        Ld3:
            int r6 = r6 + (-1)
        Ld5:
            if (r1 >= r6) goto L12c
            r2 = r3[r1]
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 != 0) goto Le9
        Ldd:
            if (r8 >= r10) goto L12c
            r0 = r7[r1]
            r0 = r0[r8]
            r4.e(r0, r8)
            int r8 = r8 + 1
            goto Ldd
        Le9:
            int r5 = r1 + 1
            r9 = r3[r5]
            int r11 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r11 >= 0) goto L12a
            float r9 = r9 - r2
            float r0 = r0 - r2
            float r0 = r0 / r9
        Lf4:
            if (r8 >= r10) goto L12c
            r2 = r7[r1]
            r2 = r2[r8]
            r3 = r7[r5]
            r3 = r3[r8]
            r6 = r13[r1]
            r6 = r6[r8]
            r11 = r13[r5]
            r11 = r11[r8]
            float r12 = r0 * r0
            float r14 = r12 * r0
            float r6 = r6 * r9
            r15 = 2
            float r15 = (float) r15
            float r16 = r15 * r12
            float r16 = r0 - r16
            float r16 = r16 + r14
            float r16 = r16 * r6
            float r11 = r11 * r9
            float r6 = r14 - r12
            float r6 = r6 * r11
            float r6 = r6 + r16
            float r6 = r6 + r2
            r11 = 3
            float r11 = (float) r11
            float r11 = r11 * r12
            float r15 = r15 * r14
            float r11 = r11 - r15
            float r2 = r2 - r3
            float r2 = r2 * r11
            float r6 = r6 - r2
            r4.e(r6, r8)
            int r8 = r8 + 1
            goto Lf4
        L12a:
            r1 = r5
            goto Ld5
        L12c:
            return r4
    }

    @Override // I.j1
    public final V i(long r14, V r16, V r17, V r18) {
            r13 = this;
            r1 = 1000000(0xf4240, double:4.940656E-318)
            long r1 = r14 / r1
            long r1 = I.m1.a(r13, r1)
            int r1 = (int) r1
            r2 = r16
            r3 = r17
            r4 = r18
            r13.f(r2, r3, r4)
            F.A r2 = r13.f6897a
            int r2 = F.AbstractC1101i.a(r2, r1)
            r3 = -1
            if (r2 >= r3) goto L1f
            int r2 = r2 + 2
            int r2 = -r2
        L1f:
            V extends I.s r4 = r13.f6902f
            kotlin.jvm.internal.l.d(r4)
            I.a0 r5 = r13.f6904h
            kotlin.jvm.internal.l.d(r5)
            float r0 = r13.c(r2, r1)
            float[] r1 = r5.f6699a
            int r6 = r1.length
            float[][] r7 = r5.f6700b
            r8 = 0
            r9 = r7[r8]
            int r9 = r9.length
            r10 = r1[r8]
            int r10 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r10 > 0) goto L3e
            r10 = r8
            goto L48
        L3e:
            int r10 = r6 + (-1)
            r11 = r1[r10]
            int r11 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r11 < 0) goto L47
            goto L48
        L47:
            r10 = r3
        L48:
            float[][] r5 = r5.f6701c
            if (r10 == r3) goto L5c
            r0 = r5[r10]
            int r1 = r0.length
            if (r1 >= r9) goto L52
            goto L97
        L52:
            if (r8 >= r9) goto L97
            r1 = r0[r8]
            r4.e(r1, r8)
            int r8 = r8 + 1
            goto L52
        L5c:
            int r6 = r6 + (-1)
        L5e:
            if (r2 >= r6) goto L97
            int r3 = r2 + 1
            r10 = r1[r3]
            int r11 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r11 > 0) goto L95
            r1 = r1[r2]
            float r10 = r10 - r1
            float r0 = r0 - r1
            float r0 = r0 / r10
        L6d:
            if (r8 >= r9) goto L97
            r1 = r7[r2]
            r1 = r1[r8]
            r6 = r7[r3]
            r6 = r6[r8]
            r11 = r5[r2]
            r11 = r11[r8]
            r12 = r5[r3]
            r12 = r12[r8]
            r14 = r0
            r15 = r1
            r16 = r6
            r13 = r10
            r17 = r11
            r18 = r12
            float r0 = p378s7.x.e(r13, r14, r15, r16, r17, r18)
            r1 = r14
            float r0 = r0 / r10
            r4.e(r0, r8)
            int r8 = r8 + 1
            r0 = r1
            goto L6d
        L95:
            r2 = r3
            goto L5e
        L97:
            return r4
    }
}
