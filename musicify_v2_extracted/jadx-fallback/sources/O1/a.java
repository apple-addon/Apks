package O1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f14391a;

    /* JADX INFO: renamed from: O1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0145a {
        public static long a(int r4, int r5, int r6, int r7) {
                r0 = 262142(0x3fffe, float:3.67339E-40)
                int r6 = java.lang.Math.min(r6, r0)
                r1 = 2147483647(0x7fffffff, float:NaN)
                if (r7 != r1) goto Le
                r7 = r1
                goto L12
            Le:
                int r7 = java.lang.Math.min(r7, r0)
            L12:
                if (r7 != r1) goto L16
                r2 = r6
                goto L17
            L16:
                r2 = r7
            L17:
                r3 = 8191(0x1fff, float:1.1478E-41)
                if (r2 >= r3) goto L1c
                goto L33
            L1c:
                r0 = 32767(0x7fff, float:4.5916E-41)
                if (r2 >= r0) goto L24
                r0 = 65534(0xfffe, float:9.1833E-41)
                goto L33
            L24:
                r0 = 65535(0xffff, float:9.1834E-41)
                if (r2 >= r0) goto L2c
                r0 = 32766(0x7ffe, float:4.5915E-41)
                goto L33
            L2c:
                r0 = 262143(0x3ffff, float:3.6734E-40)
                if (r2 >= r0) goto L43
                r0 = 8190(0x1ffe, float:1.1477E-41)
            L33:
                if (r5 != r1) goto L36
                goto L3a
            L36:
                int r1 = java.lang.Math.min(r0, r5)
            L3a:
                int r4 = java.lang.Math.min(r0, r4)
                long r4 = O1.b.a(r4, r1, r6, r7)
                return r4
            L43:
                O1.b.l(r2)
                ai.h r4 = new ai.h
                r4.<init>()
                throw r4
        }

        public static long b(int r4, int r5, int r6, int r7) {
                r0 = 262142(0x3fffe, float:3.67339E-40)
                int r4 = java.lang.Math.min(r4, r0)
                r1 = 2147483647(0x7fffffff, float:NaN)
                if (r5 != r1) goto Le
                r5 = r1
                goto L12
            Le:
                int r5 = java.lang.Math.min(r5, r0)
            L12:
                if (r5 != r1) goto L16
                r2 = r4
                goto L17
            L16:
                r2 = r5
            L17:
                r3 = 8191(0x1fff, float:1.1478E-41)
                if (r2 >= r3) goto L1c
                goto L33
            L1c:
                r0 = 32767(0x7fff, float:4.5916E-41)
                if (r2 >= r0) goto L24
                r0 = 65534(0xfffe, float:9.1833E-41)
                goto L33
            L24:
                r0 = 65535(0xffff, float:9.1834E-41)
                if (r2 >= r0) goto L2c
                r0 = 32766(0x7ffe, float:4.5915E-41)
                goto L33
            L2c:
                r0 = 262143(0x3ffff, float:3.6734E-40)
                if (r2 >= r0) goto L43
                r0 = 8190(0x1ffe, float:1.1477E-41)
            L33:
                if (r7 != r1) goto L36
                goto L3a
            L36:
                int r1 = java.lang.Math.min(r0, r7)
            L3a:
                int r6 = java.lang.Math.min(r0, r6)
                long r4 = O1.b.a(r4, r5, r6, r1)
                return r4
            L43:
                O1.b.l(r2)
                ai.h r4 = new ai.h
                r4.<init>()
                throw r4
        }
    }

    public /* synthetic */ a(long r1) {
            r0 = this;
            r0.<init>()
            r0.f14391a = r1
            return
    }

    public static long a(long r1, int r3, int r4, int r5, int r6, int r7) {
            r0 = r7 & 1
            if (r0 == 0) goto L8
            int r3 = j(r1)
        L8:
            r0 = r7 & 2
            if (r0 == 0) goto L10
            int r4 = h(r1)
        L10:
            r0 = r7 & 4
            if (r0 == 0) goto L18
            int r5 = i(r1)
        L18:
            r7 = r7 & 8
            if (r7 == 0) goto L20
            int r6 = g(r1)
        L20:
            if (r4 < r3) goto L29
            if (r6 < r5) goto L29
            if (r3 < 0) goto L29
            if (r5 < 0) goto L29
            goto L2e
        L29:
            java.lang.String r1 = "maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0"
            O1.i.a(r1)
        L2e:
            long r1 = O1.b.h(r3, r4, r5, r6)
            return r1
    }

    public static final boolean b(long r0, long r2) {
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public static final boolean c(long r3) {
            r0 = 3
            long r0 = r0 & r3
            int r0 = (int) r0
            r1 = r0 & 1
            r2 = 1
            int r1 = r1 << r2
            r0 = r0 & 2
            int r0 = r0 >> r2
            int r0 = r0 * 3
            int r0 = r0 + r1
            int r1 = 18 - r0
            int r1 = r2 << r1
            int r1 = r1 - r2
            int r0 = r0 + 46
            long r3 = r3 >> r0
            int r3 = (int) r3
            r3 = r3 & r1
            if (r3 == 0) goto L1b
            return r2
        L1b:
            r3 = 0
            return r3
    }

    public static final boolean d(long r3) {
            r0 = 3
            long r0 = r0 & r3
            int r0 = (int) r0
            r1 = r0 & 1
            r2 = 1
            int r1 = r1 << r2
            r0 = r0 & 2
            int r0 = r0 >> r2
            int r0 = r0 * 3
            int r0 = r0 + r1
            int r0 = r0 + 13
            int r0 = r2 << r0
            int r0 = r0 - r2
            r1 = 33
            long r3 = r3 >> r1
            int r3 = (int) r3
            r3 = r3 & r0
            if (r3 == 0) goto L1b
            return r2
        L1b:
            r3 = 0
            return r3
    }

    public static final boolean e(long r5) {
            r0 = 3
            long r0 = r0 & r5
            int r0 = (int) r0
            r1 = r0 & 1
            r2 = 1
            int r1 = r1 << r2
            r0 = r0 & 2
            int r0 = r0 >> r2
            int r0 = r0 * 3
            int r0 = r0 + r1
            int r1 = 18 - r0
            int r1 = r2 << r1
            int r1 = r1 - r2
            int r3 = r0 + 15
            long r3 = r5 >> r3
            int r3 = (int) r3
            r3 = r3 & r1
            int r0 = r0 + 46
            long r5 = r5 >> r0
            int r5 = (int) r5
            r5 = r5 & r1
            if (r5 != 0) goto L24
            r5 = 2147483647(0x7fffffff, float:NaN)
            goto L25
        L24:
            int r5 = r5 - r2
        L25:
            if (r3 != r5) goto L28
            return r2
        L28:
            r5 = 0
            return r5
    }

    public static final boolean f(long r5) {
            r0 = 3
            long r0 = r0 & r5
            int r0 = (int) r0
            r1 = r0 & 1
            r2 = 1
            int r1 = r1 << r2
            r3 = 2
            r0 = r0 & r3
            int r0 = r0 >> r2
            int r0 = r0 * 3
            int r0 = r0 + r1
            int r0 = r0 + 13
            int r0 = r2 << r0
            int r0 = r0 - r2
            long r3 = r5 >> r3
            int r1 = (int) r3
            r1 = r1 & r0
            r3 = 33
            long r5 = r5 >> r3
            int r5 = (int) r5
            r5 = r5 & r0
            if (r5 != 0) goto L22
            r5 = 2147483647(0x7fffffff, float:NaN)
            goto L23
        L22:
            int r5 = r5 - r2
        L23:
            if (r1 != r5) goto L26
            return r2
        L26:
            r5 = 0
            return r5
    }

    public static final int g(long r3) {
            r0 = 3
            long r0 = r0 & r3
            int r0 = (int) r0
            r1 = r0 & 1
            r2 = 1
            int r1 = r1 << r2
            r0 = r0 & 2
            int r0 = r0 >> r2
            int r0 = r0 * 3
            int r0 = r0 + r1
            int r1 = 18 - r0
            int r1 = r2 << r1
            int r1 = r1 - r2
            int r0 = r0 + 46
            long r3 = r3 >> r0
            int r3 = (int) r3
            r3 = r3 & r1
            if (r3 != 0) goto L1e
            r3 = 2147483647(0x7fffffff, float:NaN)
            return r3
        L1e:
            int r3 = r3 - r2
            return r3
    }

    public static final int h(long r3) {
            r0 = 3
            long r0 = r0 & r3
            int r0 = (int) r0
            r1 = r0 & 1
            r2 = 1
            int r1 = r1 << r2
            r0 = r0 & 2
            int r0 = r0 >> r2
            int r0 = r0 * 3
            int r0 = r0 + r1
            int r0 = r0 + 13
            int r0 = r2 << r0
            int r0 = r0 - r2
            r1 = 33
            long r3 = r3 >> r1
            int r3 = (int) r3
            r3 = r3 & r0
            if (r3 != 0) goto L1e
            r3 = 2147483647(0x7fffffff, float:NaN)
            return r3
        L1e:
            int r3 = r3 - r2
            return r3
    }

    public static final int i(long r3) {
            r0 = 3
            long r0 = r0 & r3
            int r0 = (int) r0
            r1 = r0 & 1
            r2 = 1
            int r1 = r1 << r2
            r0 = r0 & 2
            int r0 = r0 >> r2
            int r0 = r0 * 3
            int r0 = r0 + r1
            int r1 = 18 - r0
            int r1 = r2 << r1
            int r1 = r1 - r2
            int r0 = r0 + 15
            long r3 = r3 >> r0
            int r3 = (int) r3
            r3 = r3 & r1
            return r3
    }

    public static final int j(long r4) {
            r0 = 3
            long r0 = r0 & r4
            int r0 = (int) r0
            r1 = r0 & 1
            r2 = 1
            int r1 = r1 << r2
            r3 = 2
            r0 = r0 & r3
            int r0 = r0 >> r2
            int r0 = r0 * 3
            int r0 = r0 + r1
            int r0 = r0 + 13
            int r0 = r2 << r0
            int r0 = r0 - r2
            long r4 = r4 >> r3
            int r4 = (int) r4
            r4 = r4 & r0
            return r4
    }

    public static java.lang.String k(long r4) {
            int r0 = h(r4)
            java.lang.String r1 = "Infinity"
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r0 != r2) goto Ld
            r0 = r1
            goto L11
        Ld:
            java.lang.String r0 = java.lang.String.valueOf(r0)
        L11:
            int r3 = g(r4)
            if (r3 != r2) goto L18
            goto L1c
        L18:
            java.lang.String r1 = java.lang.String.valueOf(r3)
        L1c:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Constraints(minWidth = "
            r2.<init>(r3)
            int r3 = j(r4)
            r2.append(r3)
            java.lang.String r3 = ", maxWidth = "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = ", minHeight = "
            r2.append(r0)
            int r4 = i(r4)
            r2.append(r4)
            java.lang.String r4 = ", maxHeight = "
            r2.append(r4)
            r4 = 41
            java.lang.String r4 = H.C1151a.f(r2, r1, r4)
            return r4
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof O1.a
            if (r0 != 0) goto L5
            goto Lf
        L5:
            O1.a r3 = (O1.a) r3
            long r0 = r3.f14391a
            long r2 = r2.f14391a
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 == 0) goto L11
        Lf:
            r2 = 0
            return r2
        L11:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r2 = this;
            long r0 = r2.f14391a
            int r2 = java.lang.Long.hashCode(r0)
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            long r0 = r2.f14391a
            java.lang.String r2 = k(r0)
            return r2
    }
}
