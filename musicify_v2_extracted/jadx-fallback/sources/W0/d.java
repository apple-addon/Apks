package W0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static W0.c a(W0.c r11) {
            W0.q r3 = W0.j.f24694b
            W0.a$a r0 = W0.a.f24652b
            long r1 = r11.f24660b
            long r4 = W0.b.f24654a
            boolean r1 = W0.b.a(r1, r4)
            if (r1 == 0) goto L44
            r1 = r11
            W0.o r1 = (W0.o) r1
            W0.q r2 = r1.f24705d
            boolean r4 = c(r2, r3)
            if (r4 == 0) goto L1a
            goto L44
        L1a:
            float[] r11 = r3.a()
            float[] r0 = r0.f24653a
            float[] r2 = r2.a()
            float[] r11 = b(r0, r2, r11)
            float[] r0 = r1.f24710i
            float[] r4 = f(r11, r0)
            W0.o r0 = new W0.o
            r11 = r1
            java.lang.String r1 = r11.f24659a
            W0.p r9 = r11.f24708g
            r10 = -1
            float[] r2 = r11.f24709h
            W0.i r5 = r11.f24712k
            W0.i r6 = r11.f24714n
            float r7 = r11.f24706e
            float r8 = r11.f24707f
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
        L44:
            return r11
    }

    public static final float[] b(float[] r21, float[] r22, float[] r23) {
            r0 = r21
            r1 = r23
            r2 = 8
            r3 = 7
            r4 = 6
            r5 = 5
            r6 = 4
            g(r21, r22)
            g(r0, r1)
            r7 = 0
            r8 = r1[r7]
            r9 = r22[r7]
            float r8 = r8 / r9
            r9 = 1
            r10 = r1[r9]
            r11 = r22[r9]
            float r10 = r10 / r11
            r11 = 2
            r1 = r1[r11]
            r12 = r22[r11]
            float r1 = r1 / r12
            r12 = 3
            float[] r13 = new float[r12]
            r13[r7] = r8
            r13[r9] = r10
            r13[r11] = r1
            float[] r1 = e(r0)
            r8 = r13[r7]
            r10 = r0[r7]
            float r10 = r10 * r8
            r14 = r13[r9]
            r15 = r0[r9]
            float r15 = r15 * r14
            r13 = r13[r11]
            r16 = r0[r11]
            float r16 = r16 * r13
            r17 = r0[r12]
            float r17 = r17 * r8
            r18 = r0[r6]
            float r18 = r18 * r14
            r19 = r0[r5]
            float r19 = r19 * r13
            r20 = r0[r4]
            float r8 = r8 * r20
            r20 = r0[r3]
            float r14 = r14 * r20
            r0 = r0[r2]
            float r13 = r13 * r0
            r0 = 9
            float[] r0 = new float[r0]
            r0[r7] = r10
            r0[r9] = r15
            r0[r11] = r16
            r0[r12] = r17
            r0[r6] = r18
            r0[r5] = r19
            r0[r4] = r8
            r0[r3] = r14
            r0[r2] = r13
            float[] r0 = f(r1, r0)
            return r0
    }

    public static final boolean c(W0.q r3, W0.q r4) {
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            float r1 = r3.f24727a
            float r2 = r4.f24727a
            float r1 = r1 - r2
            float r1 = java.lang.Math.abs(r1)
            r2 = 981668463(0x3a83126f, float:0.001)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 >= 0) goto L22
            float r3 = r3.f24728b
            float r4 = r4.f24728b
            float r3 = r3 - r4
            float r3 = java.lang.Math.abs(r3)
            int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r3 >= 0) goto L22
            return r0
        L22:
            r3 = 0
            return r3
    }

    public static final W0.g d(W0.c r4, W0.c r5) {
            if (r4 != r5) goto L9
            W0.f r5 = new W0.f
            r0 = 1
            r5.<init>(r4, r4, r0)
            return r5
        L9:
            long r0 = W0.b.f24654a
            long r2 = r4.f24660b
            boolean r2 = W0.b.a(r2, r0)
            if (r2 == 0) goto L25
            long r2 = r5.f24660b
            boolean r0 = W0.b.a(r2, r0)
            if (r0 == 0) goto L25
            W0.g$a r0 = new W0.g$a
            W0.o r4 = (W0.o) r4
            W0.o r5 = (W0.o) r5
            r0.<init>(r4, r5)
            return r0
        L25:
            W0.g r0 = new W0.g
            r1 = 0
            r0.<init>(r4, r5, r1)
            return r0
    }

    public static final float[] e(float[] r24) {
            r0 = r24
            r1 = 0
            r2 = r0[r1]
            r3 = 3
            r4 = r0[r3]
            r5 = 6
            r6 = r0[r5]
            r7 = 1
            r8 = r0[r7]
            r9 = 4
            r10 = r0[r9]
            r11 = 7
            r12 = r0[r11]
            r13 = 2
            r14 = r0[r13]
            r15 = 5
            r16 = r0[r15]
            r17 = 8
            r18 = r0[r17]
            float r19 = r10 * r18
            float r20 = r12 * r16
            float r19 = r19 - r20
            float r20 = r12 * r14
            float r21 = r8 * r18
            float r20 = r20 - r21
            float r21 = r8 * r16
            float r22 = r10 * r14
            float r21 = r21 - r22
            float r22 = r2 * r19
            float r23 = r4 * r20
            float r23 = r23 + r22
            float r22 = r6 * r21
            float r22 = r22 + r23
            int r0 = r0.length
            float[] r0 = new float[r0]
            float r19 = r19 / r22
            r0[r1] = r19
            float r20 = r20 / r22
            r0[r7] = r20
            float r21 = r21 / r22
            r0[r13] = r21
            float r1 = r6 * r16
            float r7 = r4 * r18
            float r1 = r1 - r7
            float r1 = r1 / r22
            r0[r3] = r1
            float r18 = r18 * r2
            float r1 = r6 * r14
            float r18 = r18 - r1
            float r18 = r18 / r22
            r0[r9] = r18
            float r14 = r14 * r4
            float r16 = r16 * r2
            float r14 = r14 - r16
            float r14 = r14 / r22
            r0[r15] = r14
            float r1 = r4 * r12
            float r3 = r6 * r10
            float r1 = r1 - r3
            float r1 = r1 / r22
            r0[r5] = r1
            float r6 = r6 * r8
            float r12 = r12 * r2
            float r6 = r6 - r12
            float r6 = r6 / r22
            r0[r11] = r6
            float r2 = r2 * r10
            float r4 = r4 * r8
            float r2 = r2 - r4
            float r2 = r2 / r22
            r0[r17] = r2
            return r0
    }

    public static final float[] f(float[] r21, float[] r22) {
            r0 = r21
            r1 = r22
            r2 = 9
            float[] r3 = new float[r2]
            int r4 = r0.length
            if (r4 >= r2) goto Lc
            goto Lf
        Lc:
            int r4 = r1.length
            if (r4 >= r2) goto L10
        Lf:
            return r3
        L10:
            r2 = 0
            r4 = r0[r2]
            r5 = r1[r2]
            float r4 = r4 * r5
            r5 = 3
            r6 = r0[r5]
            r7 = 1
            r8 = r1[r7]
            float r9 = r6 * r8
            float r9 = r9 + r4
            r4 = 6
            r10 = r0[r4]
            r11 = 2
            r12 = r1[r11]
            float r13 = r10 * r12
            float r13 = r13 + r9
            r3[r2] = r13
            r9 = r0[r7]
            r13 = r1[r2]
            float r9 = r9 * r13
            r14 = 4
            r15 = r0[r14]
            float r8 = r8 * r15
            float r8 = r8 + r9
            r9 = 7
            r16 = r0[r9]
            float r17 = r16 * r12
            float r17 = r17 + r8
            r3[r7] = r17
            r8 = r0[r11]
            float r8 = r8 * r13
            r13 = 5
            r17 = r0[r13]
            r18 = r1[r7]
            float r18 = r18 * r17
            float r18 = r18 + r8
            r8 = 8
            r19 = r0[r8]
            float r12 = r12 * r19
            float r12 = r12 + r18
            r3[r11] = r12
            r2 = r0[r2]
            r12 = r1[r5]
            float r12 = r12 * r2
            r18 = r1[r14]
            float r6 = r6 * r18
            float r6 = r6 + r12
            r12 = r1[r13]
            float r20 = r10 * r12
            float r20 = r20 + r6
            r3[r5] = r20
            r6 = r0[r7]
            r7 = r1[r5]
            float r20 = r6 * r7
            float r15 = r15 * r18
            float r15 = r15 + r20
            float r18 = r16 * r12
            float r18 = r18 + r15
            r3[r14] = r18
            r11 = r0[r11]
            float r7 = r7 * r11
            r15 = r1[r14]
            float r17 = r17 * r15
            float r17 = r17 + r7
            float r12 = r12 * r19
            float r12 = r12 + r17
            r3[r13] = r12
            r7 = r1[r4]
            float r2 = r2 * r7
            r5 = r0[r5]
            r7 = r1[r9]
            float r5 = r5 * r7
            float r5 = r5 + r2
            r2 = r1[r8]
            float r10 = r10 * r2
            float r10 = r10 + r5
            r3[r4] = r10
            r4 = r1[r4]
            float r6 = r6 * r4
            r5 = r0[r14]
            float r5 = r5 * r7
            float r5 = r5 + r6
            float r16 = r16 * r2
            float r16 = r16 + r5
            r3[r9] = r16
            float r11 = r11 * r4
            r0 = r0[r13]
            r1 = r1[r9]
            float r0 = r0 * r1
            float r0 = r0 + r11
            float r19 = r19 * r2
            float r19 = r19 + r0
            r3[r8] = r19
            return r3
    }

    public static final float[] g(float[] r8, float[] r9) {
            int r0 = r8.length
            r1 = 9
            if (r0 >= r1) goto L6
            goto La
        L6:
            int r0 = r9.length
            r1 = 3
            if (r0 >= r1) goto Lb
        La:
            return r9
        Lb:
            r0 = 0
            r2 = r9[r0]
            r3 = 1
            r4 = r9[r3]
            r5 = 2
            r6 = r9[r5]
            r7 = r8[r0]
            float r7 = r7 * r2
            r1 = r8[r1]
            float r1 = r1 * r4
            float r1 = r1 + r7
            r7 = 6
            r7 = r8[r7]
            float r7 = r7 * r6
            float r7 = r7 + r1
            r9[r0] = r7
            r0 = r8[r3]
            float r0 = r0 * r2
            r1 = 4
            r1 = r8[r1]
            float r1 = r1 * r4
            float r1 = r1 + r0
            r0 = 7
            r0 = r8[r0]
            float r0 = r0 * r6
            float r0 = r0 + r1
            r9[r3] = r0
            r0 = r8[r5]
            float r0 = r0 * r2
            r1 = 5
            r1 = r8[r1]
            float r1 = r1 * r4
            float r1 = r1 + r0
            r0 = 8
            r8 = r8[r0]
            float r8 = r8 * r6
            float r8 = r8 + r1
            r9[r5] = r8
            return r9
    }
}
