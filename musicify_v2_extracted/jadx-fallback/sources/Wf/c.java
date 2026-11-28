package Wf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25059a = null;

        static {
                java.math.RoundingMode[] r0 = java.math.RoundingMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Wf.c.a.f25059a = r0
                java.math.RoundingMode r1 = java.math.RoundingMode.UNNECESSARY     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = Wf.c.a.f25059a     // Catch: java.lang.NoSuchFieldError -> L1d
                java.math.RoundingMode r1 = java.math.RoundingMode.DOWN     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = Wf.c.a.f25059a     // Catch: java.lang.NoSuchFieldError -> L28
                java.math.RoundingMode r1 = java.math.RoundingMode.FLOOR     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = Wf.c.a.f25059a     // Catch: java.lang.NoSuchFieldError -> L33
                java.math.RoundingMode r1 = java.math.RoundingMode.UP     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = Wf.c.a.f25059a     // Catch: java.lang.NoSuchFieldError -> L3e
                java.math.RoundingMode r1 = java.math.RoundingMode.CEILING     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                int[] r0 = Wf.c.a.f25059a     // Catch: java.lang.NoSuchFieldError -> L49
                java.math.RoundingMode r1 = java.math.RoundingMode.HALF_DOWN     // Catch: java.lang.NoSuchFieldError -> L49
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L49
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L49
            L49:
                int[] r0 = Wf.c.a.f25059a     // Catch: java.lang.NoSuchFieldError -> L54
                java.math.RoundingMode r1 = java.math.RoundingMode.HALF_UP     // Catch: java.lang.NoSuchFieldError -> L54
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L54
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L54
            L54:
                int[] r0 = Wf.c.a.f25059a     // Catch: java.lang.NoSuchFieldError -> L60
                java.math.RoundingMode r1 = java.math.RoundingMode.HALF_EVEN     // Catch: java.lang.NoSuchFieldError -> L60
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L60
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L60
            L60:
                return
        }
    }

    public static long a(long r9, long r11) {
            long r0 = r9 + r11
            long r2 = r9 ^ r11
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r3 = 0
            r6 = 1
            if (r2 >= 0) goto Le
            r2 = r6
            goto Lf
        Le:
            r2 = r3
        Lf:
            long r7 = r9 ^ r0
            int r4 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r4 < 0) goto L16
            r3 = r6
        L16:
            r2 = r2 | r3
            if (r2 == 0) goto L1a
            return r0
        L1a:
            java.lang.ArithmeticException r0 = new java.lang.ArithmeticException
            java.lang.String r1 = "checkedAdd"
            int r1 = r1.length()
            int r1 = r1 + 54
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            java.lang.String r1 = "overflow: checkedAdd("
            r2.append(r1)
            r2.append(r9)
            java.lang.String r9 = ", "
            r2.append(r9)
            java.lang.String r9 = ")"
            java.lang.String r9 = F9.k.b(r11, r9, r2)
            r0.<init>(r9)
            throw r0
    }

    public static long b(long r9, long r11, java.math.RoundingMode r13) {
            r13.getClass()
            long r0 = r9 / r11
            long r2 = r11 * r0
            long r2 = r9 - r2
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 != 0) goto L10
            return r0
        L10:
            long r9 = r9 ^ r11
            r7 = 63
            long r9 = r9 >> r7
            int r9 = (int) r9
            r10 = 1
            r9 = r9 | r10
            int[] r7 = Wf.c.a.f25059a
            int r8 = r13.ordinal()
            r7 = r7[r8]
            switch(r7) {
                case 1: goto L54;
                case 2: goto L5b;
                case 3: goto L4f;
                case 4: goto L51;
                case 5: goto L4b;
                case 6: goto L28;
                case 7: goto L28;
                case 8: goto L28;
                default: goto L22;
            }
        L22:
            java.lang.AssertionError r9 = new java.lang.AssertionError
            r9.<init>()
            throw r9
        L28:
            long r2 = java.lang.Math.abs(r2)
            long r10 = java.lang.Math.abs(r11)
            long r10 = r10 - r2
            long r2 = r2 - r10
            int r10 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r10 != 0) goto L47
            java.math.RoundingMode r10 = java.math.RoundingMode.HALF_UP
            if (r13 == r10) goto L51
            java.math.RoundingMode r10 = java.math.RoundingMode.HALF_EVEN
            if (r13 != r10) goto L46
            r10 = 1
            long r10 = r10 & r0
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r10 == 0) goto L46
            goto L51
        L46:
            return r0
        L47:
            if (r10 <= 0) goto L4a
            goto L51
        L4a:
            return r0
        L4b:
            if (r9 <= 0) goto L4e
            goto L51
        L4e:
            return r0
        L4f:
            if (r9 >= 0) goto L53
        L51:
            long r9 = (long) r9
            long r0 = r0 + r9
        L53:
            return r0
        L54:
            if (r6 != 0) goto L57
            goto L58
        L57:
            r10 = 0
        L58:
            p287ni.a.c(r10)
        L5b:
            return r0
    }

    public static long c(long r4, long r6) {
            java.lang.String r0 = "a"
            p287ni.a.b(r4, r0)
            java.lang.String r0 = "b"
            p287ni.a.b(r6, r0)
            r0 = 0
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 != 0) goto L11
            return r6
        L11:
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 != 0) goto L16
            return r4
        L16:
            int r0 = java.lang.Long.numberOfTrailingZeros(r4)
            long r4 = r4 >> r0
            int r1 = java.lang.Long.numberOfTrailingZeros(r6)
            long r6 = r6 >> r1
        L20:
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 == 0) goto L33
            long r4 = r4 - r6
            r2 = 63
            long r2 = r4 >> r2
            long r2 = r2 & r4
            long r4 = r4 - r2
            long r4 = r4 - r2
            long r6 = r6 + r2
            int r2 = java.lang.Long.numberOfTrailingZeros(r4)
            long r4 = r4 >> r2
            goto L20
        L33:
            int r6 = java.lang.Math.min(r0, r1)
            long r4 = r4 << r6
            return r4
    }

    public static long d(long r9, long r11) {
            int r0 = java.lang.Long.numberOfLeadingZeros(r9)
            long r1 = ~r9
            int r1 = java.lang.Long.numberOfLeadingZeros(r1)
            int r1 = r1 + r0
            int r0 = java.lang.Long.numberOfLeadingZeros(r11)
            int r0 = r0 + r1
            long r1 = ~r11
            int r1 = java.lang.Long.numberOfLeadingZeros(r1)
            int r1 = r1 + r0
            r0 = 65
            if (r1 <= r0) goto L1b
            long r9 = r9 * r11
            return r9
        L1b:
            long r2 = r9 ^ r11
            r0 = 63
            long r2 = r2 >>> r0
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            long r2 = r2 + r4
            r0 = 64
            r4 = 0
            r5 = 1
            if (r1 >= r0) goto L2e
            r0 = r5
            goto L2f
        L2e:
            r0 = r4
        L2f:
            r6 = 0
            int r1 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r1 >= 0) goto L37
            r6 = r5
            goto L38
        L37:
            r6 = r4
        L38:
            r7 = -9223372036854775808
            int r7 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r7 != 0) goto L3f
            r4 = r5
        L3f:
            r4 = r4 & r6
            r0 = r0 | r4
            if (r0 == 0) goto L44
            goto L4f
        L44:
            long r4 = r9 * r11
            if (r1 == 0) goto L50
            long r9 = r4 / r9
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 != 0) goto L4f
            goto L50
        L4f:
            return r2
        L50:
            return r4
    }
}
