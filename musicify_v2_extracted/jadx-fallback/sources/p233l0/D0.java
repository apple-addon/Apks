package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f63026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f63027b;

    public static long b(boolean r1, int r2, int r3, int r4, int r5) {
            if (r1 == 0) goto L4
            r0 = r4
            goto L5
        L4:
            r0 = r5
        L5:
            if (r1 == 0) goto L8
            r4 = r5
        L8:
            if (r2 >= r3) goto Lf
            long r1 = Nj.C1727u0.d(r2, r2)
            return r1
        Lf:
            if (r2 != r3) goto L1e
            if (r0 != 0) goto L19
            int r4 = r4 + r3
            long r1 = Nj.C1727u0.d(r3, r4)
            return r1
        L19:
            long r1 = Nj.C1727u0.d(r3, r3)
            return r1
        L1e:
            int r1 = r3 + r0
            if (r2 >= r1) goto L2f
            if (r4 != 0) goto L29
            long r1 = Nj.C1727u0.d(r3, r3)
            return r1
        L29:
            int r4 = r4 + r3
            long r1 = Nj.C1727u0.d(r3, r4)
            return r1
        L2f:
            int r2 = r2 - r0
            int r2 = r2 + r4
            long r1 = Nj.C1727u0.d(r2, r2)
            return r1
    }

    public final long a(int r14, boolean r15) {
            r13 = this;
            r0 = -1
            int[] r1 = r13.f63026a
            int r13 = r13.f63027b
            if (r13 < 0) goto L73
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r4 = 32
            if (r15 != 0) goto L42
            int r13 = r13 + (-1)
            r5 = r14
        L13:
            if (r0 >= r13) goto L40
            int r6 = r13 * 3
            r7 = r1[r6]
            int r8 = r6 + 1
            r8 = r1[r8]
            int r6 = r6 + 2
            r6 = r1[r6]
            long r9 = b(r15, r14, r7, r8, r6)
            long r5 = b(r15, r5, r7, r8, r6)
            int r14 = p507z1.W.f86328c
            long r7 = r9 >> r4
            int r14 = (int) r7
            long r7 = r5 >> r4
            int r7 = (int) r7
            int r14 = java.lang.Math.min(r14, r7)
            long r7 = r9 & r2
            int r7 = (int) r7
            long r5 = r5 & r2
            int r5 = (int) r5
            int r5 = java.lang.Math.max(r7, r5)
            int r13 = r13 + r0
            goto L13
        L40:
            r0 = r5
            goto L74
        L42:
            r0 = 0
            r5 = r0
            r0 = r14
        L45:
            if (r5 >= r13) goto L74
            int r6 = r5 * 3
            r7 = r1[r6]
            int r8 = r6 + 1
            r8 = r1[r8]
            int r6 = r6 + 2
            r6 = r1[r6]
            long r9 = b(r15, r14, r7, r8, r6)
            long r6 = b(r15, r0, r7, r8, r6)
            int r14 = p507z1.W.f86328c
            long r11 = r9 >> r4
            int r14 = (int) r11
            long r11 = r6 >> r4
            int r0 = (int) r11
            int r14 = java.lang.Math.min(r14, r0)
            long r8 = r9 & r2
            int r0 = (int) r8
            long r6 = r6 & r2
            int r6 = (int) r6
            int r0 = java.lang.Math.max(r0, r6)
            int r5 = r5 + 1
            goto L45
        L73:
            r0 = r14
        L74:
            long r13 = Nj.C1727u0.d(r14, r0)
            return r13
    }

    public final void c(int r5, int r6, int r7) {
            r4 = this;
            r0 = 1
            if (r7 < 0) goto L5
            r1 = r0
            goto L6
        L5:
            r1 = 0
        L6:
            if (r1 != 0) goto L19
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected newLen to be ≥ 0, was "
            r1.<init>(r2)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            R.d.a(r1)
        L19:
            int r5 = java.lang.Math.min(r5, r6)
            int r6 = java.lang.Math.max(r5, r6)
            int r6 = r6 - r5
            r1 = 2
            if (r6 >= r1) goto L28
            if (r6 != r7) goto L28
            return
        L28:
            int r2 = r4.f63027b
            int r2 = r2 + r0
            int[] r0 = r4.f63026a
            int r3 = r0.length
            int r3 = r3 / 3
            if (r2 <= r3) goto L4b
            int r3 = r2 * 2
            int r0 = r0.length
            int r0 = r0 / 3
            int r0 = r0 * r1
            int r0 = java.lang.Math.max(r3, r0)
            int[] r3 = r4.f63026a
            int r0 = r0 * 3
            int[] r0 = java.util.Arrays.copyOf(r3, r0)
            java.lang.String r3 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r0, r3)
            r4.f63026a = r0
        L4b:
            int[] r0 = r4.f63026a
            int r3 = r4.f63027b
            int r3 = r3 * 3
            r0[r3] = r5
            int r5 = r3 + 1
            r0[r5] = r6
            int r3 = r3 + r1
            r0[r3] = r7
            r4.f63027b = r2
            return
    }
}
