package Gj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f5529a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f5530b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long[] f5531c = null;

    static {
            r0 = 256(0x100, float:3.59E-43)
            int[] r1 = new int[r0]
            r2 = 0
            r3 = r2
        L6:
            java.lang.String r4 = "0123456789abcdef"
            if (r3 >= r0) goto L1e
            int r5 = r3 >> 4
            char r5 = r4.charAt(r5)
            int r5 = r5 << 8
            r6 = r3 & 15
            char r4 = r4.charAt(r6)
            r4 = r4 | r5
            r1[r3] = r4
            int r3 = r3 + 1
            goto L6
        L1e:
            Gj.d.f5529a = r1
            int[] r1 = new int[r0]
            r3 = r2
        L23:
            java.lang.String r5 = "0123456789ABCDEF"
            if (r3 >= r0) goto L3b
            int r6 = r3 >> 4
            char r6 = r5.charAt(r6)
            int r6 = r6 << 8
            r7 = r3 & 15
            char r5 = r5.charAt(r7)
            r5 = r5 | r6
            r1[r3] = r5
            int r3 = r3 + 1
            goto L23
        L3b:
            Gj.d.f5530b = r1
            int[] r1 = new int[r0]
            r3 = r2
        L40:
            if (r3 >= r0) goto L48
            r6 = -1
            r1[r3] = r6
            int r3 = r3 + 1
            goto L40
        L48:
            r3 = r2
            r6 = r3
        L4a:
            int r7 = r4.length()
            if (r3 >= r7) goto L5c
            char r7 = r4.charAt(r3)
            int r8 = r6 + 1
            r1[r7] = r6
            int r3 = r3 + 1
            r6 = r8
            goto L4a
        L5c:
            r3 = r2
            r6 = r3
        L5e:
            int r7 = r5.length()
            if (r3 >= r7) goto L70
            char r7 = r5.charAt(r3)
            int r8 = r6 + 1
            r1[r7] = r6
            int r3 = r3 + 1
            r6 = r8
            goto L5e
        L70:
            long[] r1 = new long[r0]
            r3 = r2
        L73:
            if (r3 >= r0) goto L7c
            r6 = -1
            r1[r3] = r6
            int r3 = r3 + 1
            goto L73
        L7c:
            r0 = r2
            r3 = r0
        L7e:
            int r6 = r4.length()
            if (r0 >= r6) goto L91
            char r6 = r4.charAt(r0)
            int r7 = r3 + 1
            long r8 = (long) r3
            r1[r6] = r8
            int r0 = r0 + 1
            r3 = r7
            goto L7e
        L91:
            r0 = r2
        L92:
            int r3 = r5.length()
            if (r2 >= r3) goto La5
            char r3 = r5.charAt(r2)
            int r4 = r0 + 1
            long r6 = (long) r0
            r1[r3] = r6
            int r2 = r2 + 1
            r0 = r4
            goto L92
        La5:
            Gj.d.f5531c = r1
            return
    }

    public static final int a(long r3) {
            r0 = 0
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 > 0) goto Lf
            r0 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 > 0) goto Lf
            int r3 = (int) r3
            return r3
        Lf:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "The resulting string length is too big: "
            r1.<init>(r2)
            r2 = 10
            java.lang.String r3 = E1.M.u(r2, r3)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public static final void b(int r3, int r4, java.lang.String r5) {
            int r0 = r4 - r3
            r1 = 1
            if (r0 < r1) goto L37
            r4 = 16
            if (r0 <= r4) goto L36
            int r0 = r0 + r3
            int r0 = r0 - r4
        Lb:
            if (r3 >= r0) goto L36
            char r4 = r5.charAt(r3)
            r1 = 48
            if (r4 != r1) goto L18
            int r3 = r3 + 1
            goto Lb
        L18:
            java.lang.NumberFormatException r4 = new java.lang.NumberFormatException
            java.lang.String r0 = "Expected the hexadecimal digit '0' at index "
            java.lang.String r1 = ", but was '"
            java.lang.StringBuilder r0 = J3.C1334e.c(r3, r0, r1)
            char r3 = r5.charAt(r3)
            r0.append(r3)
            java.lang.String r3 = "'.\nThe result won't fit the type being parsed."
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r4.<init>(r3)
            throw r4
        L36:
            return
        L37:
            java.lang.String r4 = r5.substring(r3, r4)
            java.lang.String r5 = "substring(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            java.lang.NumberFormatException r5 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected at least 1 hexadecimal digits at index "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = ", but was \""
            r1.append(r3)
            r1.append(r4)
            java.lang.String r3 = "\" of length "
            r1.append(r3)
            r1.append(r0)
            java.lang.String r3 = r1.toString()
            r5.<init>(r3)
            throw r5
    }

    public static final int c(byte[] r0, int r1, int[] r2, char[] r3, int r4) {
            r0 = r0[r1]
            r0 = r0 & 255(0xff, float:3.57E-43)
            r0 = r2[r0]
            int r1 = r0 >> 8
            char r1 = (char) r1
            r3[r4] = r1
            int r1 = r4 + 1
            r0 = r0 & 255(0xff, float:3.57E-43)
            char r0 = (char) r0
            r3[r1] = r0
            int r4 = r4 + 2
            return r4
    }

    public static long d(int r2, int r3, java.lang.String r4) {
            Gj.e r0 = Gj.e.f5532d
            java.lang.String r1 = "format"
            kotlin.jvm.internal.l.g(r0, r1)
            int r1 = r4.length()
            p042bi.AbstractC3139c.a.a(r2, r3, r1)
            Gj.e$b r0 = r0.f5535c
            boolean r0 = r0.f5546a
            if (r0 == 0) goto L1c
            b(r2, r3, r4)
            long r2 = e(r2, r3, r4)
            return r2
        L1c:
            int r0 = r3 - r2
            if (r0 <= 0) goto L28
            b(r2, r3, r4)
            long r2 = e(r2, r3, r4)
            return r2
        L28:
            java.lang.String r2 = r4.substring(r2, r3)
            java.lang.String r3 = "substring(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.NumberFormatException r3 = new java.lang.NumberFormatException
            java.lang.String r4 = "Expected a hexadecimal number with prefix \"\" and suffix \"\", but was "
            java.lang.String r2 = r4.concat(r2)
            r3.<init>(r2)
            throw r3
    }

    public static final long e(int r7, int r8, java.lang.String r9) {
            r0 = 0
            r2 = r0
        L3:
            if (r7 >= r8) goto L34
            r4 = 4
            long r2 = r2 << r4
            char r4 = r9.charAt(r7)
            int r5 = r4 >>> 8
            if (r5 != 0) goto L1b
            long[] r5 = Gj.d.f5531c
            r4 = r5[r4]
            int r6 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r6 < 0) goto L1b
            long r2 = r2 | r4
            int r7 = r7 + 1
            goto L3
        L1b:
            java.lang.NumberFormatException r8 = new java.lang.NumberFormatException
            java.lang.String r0 = "Expected a hexadecimal digit at index "
            java.lang.String r1 = ", but was "
            java.lang.StringBuilder r0 = J3.C1334e.c(r7, r0, r1)
            char r7 = r9.charAt(r7)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            r8.<init>(r7)
            throw r8
        L34:
            return r2
    }

    public static final int f(java.lang.String r3, char[] r4, int r5) {
            int r0 = r3.length()
            if (r0 == 0) goto L18
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L12
            int r0 = r3.length()
            r3.getChars(r2, r0, r4, r5)
            goto L18
        L12:
            char r0 = r3.charAt(r2)
            r4[r5] = r0
        L18:
            int r3 = r3.length()
            int r3 = r3 + r5
            return r3
    }
}
