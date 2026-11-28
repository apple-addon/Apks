package p467x1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f82743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f82744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f82745c;

    public static /* synthetic */ void b(p467x1.a r12, int r13, int r14, int r15, int r16, int r17, int r18, boolean r19, boolean r20, boolean r21, int r22) {
            r0 = r22 & 32
            if (r0 == 0) goto L7
            r0 = -1
            r7 = r0
            goto L9
        L7:
            r7 = r18
        L9:
            r11 = -1
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r8 = r19
            r9 = r20
            r10 = r21
            r1.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
    }

    public final void a(int r10, int r11, int r12, int r13, int r14, int r15, boolean r16, boolean r17, boolean r18, int r19) {
            r9 = this;
            long[] r0 = r9.f82743a
            int r1 = r9.f82745c
            int r2 = r1 + 3
            r9.f82745c = r2
            int r3 = r0.length
            if (r3 > r2) goto L27
            int r3 = r3 * 2
            int r2 = java.lang.Math.max(r3, r2)
            long[] r0 = java.util.Arrays.copyOf(r0, r2)
            java.lang.String r3 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r0, r3)
            r9.f82743a = r0
            long[] r0 = r9.f82744b
            long[] r0 = java.util.Arrays.copyOf(r0, r2)
            kotlin.jvm.internal.l.f(r0, r3)
            r9.f82744b = r0
        L27:
            long[] r9 = r9.f82743a
            long r2 = (long) r11
            r11 = 32
            long r2 = r2 << r11
            long r4 = (long) r12
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r6
            long r2 = r2 | r4
            r9[r1] = r2
            int r12 = r1 + 1
            long r2 = (long) r13
            long r2 = r2 << r11
            long r4 = (long) r14
            long r4 = r4 & r6
            long r2 = r2 | r4
            r9[r12] = r2
            int r11 = r1 + 2
            r12 = r18
            long r2 = (long) r12
            r12 = 63
            long r2 = r2 << r12
            r12 = r17
            long r4 = (long) r12
            r12 = 62
            long r4 = r4 << r12
            long r2 = r2 | r4
            r12 = r16
            long r4 = (long) r12
            r12 = 61
            long r4 = r4 << r12
            long r2 = r2 | r4
            r12 = 1
            long r4 = (long) r12
            r12 = 60
            long r4 = r4 << r12
            long r2 = r2 | r4
            r12 = 0
            r0 = 1023(0x3ff, float:1.434E-42)
            int r12 = java.lang.Math.min(r12, r0)
            long r4 = (long) r12
            r12 = 50
            long r4 = r4 << r12
            long r2 = r2 | r4
            r4 = 33554431(0x1ffffff, float:9.403954E-38)
            r5 = r15 & r4
            long r6 = (long) r5
            r8 = 25
            long r6 = r6 << r8
            long r2 = r2 | r6
            r10 = r10 & r4
            long r6 = (long) r10
            long r2 = r2 | r6
            r9[r11] = r2
            if (r15 >= 0) goto L7a
            goto La0
        L7a:
            r10 = -1
            r11 = r19
            if (r11 == r10) goto L81
            r10 = r11
            goto L83
        L81:
            int r10 = r1 + (-3)
        L83:
            if (r10 < 0) goto La0
            int r11 = r10 + 2
            r2 = r9[r11]
            int r6 = (int) r2
            r6 = r6 & r4
            if (r6 != r5) goto L9d
            int r1 = r1 - r10
            int r1 = r1 / 3
            long r4 = p467x1.b.f82746a
            long r2 = r2 & r4
            int r10 = java.lang.Math.min(r1, r0)
            long r0 = (long) r10
            long r0 = r0 << r12
            long r0 = r0 | r2
            r9[r11] = r0
            return
        L9d:
            int r10 = r10 + (-3)
            goto L83
        La0:
            return
    }

    public final void c(int r9, boolean r10) {
            r8 = this;
            r0 = 33554431(0x1ffffff, float:9.403954E-38)
            r9 = r9 & r0
            long[] r1 = r8.f82743a
            int r8 = r8.f82745c
            r2 = 0
        L9:
            int r3 = r1.length
            int r3 = r3 + (-2)
            if (r2 >= r3) goto L2d
            if (r2 >= r8) goto L2d
            int r3 = r2 + 2
            r4 = r1[r3]
            int r6 = (int) r4
            r6 = r6 & r0
            if (r6 != r9) goto L2a
            r8 = 8070450532247928831(0x6fffffffffffffff, double:3.1050361846014175E231)
            long r8 = r8 & r4
            long r4 = (long) r10
            r6 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r6 = r6 * r4
            long r8 = r8 | r6
            r6 = -9223372036854775808
            long r4 = r4 * r6
            long r8 = r8 | r4
            r1[r3] = r8
            return
        L2a:
            int r2 = r2 + 3
            goto L9
        L2d:
            return
    }

    public final void d(int r23, int r24, long r25) {
            r22 = this;
            r0 = r22
            long[] r1 = r0.f82743a
            long[] r2 = r0.f82744b
            r3 = 0
            r2[r3] = r25
            r3 = 1
        La:
            if (r3 <= 0) goto La7
            int r3 = r3 + (-1)
            r4 = r2[r3]
            int r6 = (int) r4
            r7 = 33554431(0x1ffffff, float:9.403954E-38)
            r6 = r6 & r7
            r8 = 25
            long r9 = r4 >> r8
            int r9 = (int) r9
            r9 = r9 & r7
            r10 = 50
            long r4 = r4 >> r10
            int r4 = (int) r4
            r5 = 1023(0x3ff, float:1.434E-42)
            r4 = r4 & r5
            if (r4 != r5) goto L27
            int r4 = r0.f82745c
            goto L2a
        L27:
            int r4 = r4 * 3
            int r4 = r4 + r9
        L2a:
            if (r9 < 0) goto La7
        L2c:
            int r11 = r1.length
            int r11 = r11 + (-2)
            if (r9 >= r11) goto La
            if (r9 >= r4) goto La
            int r11 = r9 + 2
            r12 = r1[r11]
            long r14 = r12 >> r8
            int r14 = (int) r14
            r14 = r14 & r7
            if (r14 != r6) goto L98
            r14 = r1[r9]
            int r16 = r9 + 1
            r25 = r7
            r26 = r8
            r7 = r1[r16]
            r17 = 32
            r18 = r10
            r19 = r11
            long r10 = r14 >> r17
            int r10 = (int) r10
            int r10 = r10 + r23
            int r11 = (int) r14
            int r11 = r11 + r24
            long r14 = (long) r10
            long r14 = r14 << r17
            long r10 = (long) r11
            r20 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r10 = r10 & r20
            long r10 = r10 | r14
            r1[r9] = r10
            long r10 = r7 >> r17
            int r10 = (int) r10
            int r10 = r10 + r23
            int r7 = (int) r7
            int r7 = r7 + r24
            long r10 = (long) r10
            long r10 = r10 << r17
            long r7 = (long) r7
            long r7 = r7 & r20
            long r7 = r7 | r10
            r1[r16] = r7
            r7 = 63
            long r7 = r12 >> r7
            r10 = 1
            long r7 = r7 & r10
            r10 = 60
            long r7 = r7 << r10
            long r7 = r7 | r12
            r1[r19] = r7
            long r7 = r12 >> r18
            int r7 = (int) r7
            r7 = r7 & r5
            if (r7 <= 0) goto L9e
            int r7 = r3 + 1
            int r8 = r9 + 3
            long r10 = p467x1.b.f82747b
            long r10 = r10 & r12
            r8 = r8 & r25
            long r12 = (long) r8
            long r12 = r12 << r26
            long r10 = r10 | r12
            r2[r3] = r10
            r3 = r7
            goto L9e
        L98:
            r25 = r7
            r26 = r8
            r18 = r10
        L9e:
            int r9 = r9 + 3
            r7 = r25
            r8 = r26
            r10 = r18
            goto L2c
        La7:
            return
    }

    public final void e(int r7, p308oi.r r8) {
            r6 = this;
            r0 = 33554431(0x1ffffff, float:9.403954E-38)
            r7 = r7 & r0
            long[] r1 = r6.f82743a
            int r6 = r6.f82745c
            r2 = 0
        L9:
            int r3 = r1.length
            int r3 = r3 + (-2)
            if (r2 >= r3) goto L3f
            if (r2 >= r6) goto L3f
            int r3 = r2 + 2
            r3 = r1[r3]
            int r3 = (int) r3
            r3 = r3 & r0
            if (r3 != r7) goto L3c
            r6 = r1[r2]
            int r2 = r2 + 1
            r0 = r1[r2]
            r2 = 32
            long r3 = r6 >> r2
            int r3 = (int) r3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r6 = (int) r6
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            long r4 = r0 >> r2
            int r7 = (int) r4
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            int r0 = (int) r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r8.invoke(r3, r6, r7, r0)
            return
        L3c:
            int r2 = r2 + 3
            goto L9
        L3f:
            return
    }
}
