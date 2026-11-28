package Wf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25058a = null;

        static {
                java.math.RoundingMode[] r0 = java.math.RoundingMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Wf.b.a.f25058a = r0
                java.math.RoundingMode r1 = java.math.RoundingMode.UNNECESSARY     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = Wf.b.a.f25058a     // Catch: java.lang.NoSuchFieldError -> L1d
                java.math.RoundingMode r1 = java.math.RoundingMode.DOWN     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = Wf.b.a.f25058a     // Catch: java.lang.NoSuchFieldError -> L28
                java.math.RoundingMode r1 = java.math.RoundingMode.FLOOR     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = Wf.b.a.f25058a     // Catch: java.lang.NoSuchFieldError -> L33
                java.math.RoundingMode r1 = java.math.RoundingMode.UP     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = Wf.b.a.f25058a     // Catch: java.lang.NoSuchFieldError -> L3e
                java.math.RoundingMode r1 = java.math.RoundingMode.CEILING     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                int[] r0 = Wf.b.a.f25058a     // Catch: java.lang.NoSuchFieldError -> L49
                java.math.RoundingMode r1 = java.math.RoundingMode.HALF_DOWN     // Catch: java.lang.NoSuchFieldError -> L49
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L49
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L49
            L49:
                int[] r0 = Wf.b.a.f25058a     // Catch: java.lang.NoSuchFieldError -> L54
                java.math.RoundingMode r1 = java.math.RoundingMode.HALF_UP     // Catch: java.lang.NoSuchFieldError -> L54
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L54
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L54
            L54:
                int[] r0 = Wf.b.a.f25058a     // Catch: java.lang.NoSuchFieldError -> L60
                java.math.RoundingMode r1 = java.math.RoundingMode.HALF_EVEN     // Catch: java.lang.NoSuchFieldError -> L60
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L60
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L60
            L60:
                return
        }
    }

    public static int a(int r5, int r6) {
            long r0 = (long) r5
            long r2 = (long) r6
            long r0 = r0 + r2
            int r2 = (int) r0
            long r3 = (long) r2
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            if (r0 == 0) goto Lf
            return r2
        Lf:
            java.lang.ArithmeticException r0 = new java.lang.ArithmeticException
            java.lang.String r1 = "checkedAdd"
            int r1 = r1.length()
            int r1 = r1 + 36
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            java.lang.String r1 = "overflow: checkedAdd("
            r2.append(r1)
            r2.append(r5)
            java.lang.String r5 = ", "
            r2.append(r5)
            r2.append(r6)
            java.lang.String r5 = ")"
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            r0.<init>(r5)
            throw r0
    }

    public static int b(int r5, int r6) {
            java.math.RoundingMode r0 = java.math.RoundingMode.CEILING
            r0.getClass()
            if (r6 == 0) goto L49
            int r1 = r5 / r6
            int r2 = r6 * r1
            int r2 = r5 - r2
            if (r2 != 0) goto L10
            goto L40
        L10:
            r5 = r5 ^ r6
            int r5 = r5 >> 31
            r3 = 1
            r5 = r5 | r3
            int[] r4 = Wf.b.a.f25058a
            int r0 = r0.ordinal()
            r0 = r4[r0]
            switch(r0) {
                case 1: goto L41;
                case 2: goto L40;
                case 3: goto L3d;
                case 4: goto L3f;
                case 5: goto L3a;
                case 6: goto L26;
                case 7: goto L26;
                case 8: goto L26;
                default: goto L20;
            }
        L20:
            java.lang.AssertionError r5 = new java.lang.AssertionError
            r5.<init>()
            throw r5
        L26:
            int r0 = java.lang.Math.abs(r2)
            int r6 = java.lang.Math.abs(r6)
            int r6 = r6 - r0
            int r0 = r0 - r6
            if (r0 != 0) goto L37
            java.math.RoundingMode r5 = java.math.RoundingMode.HALF_UP
            java.math.RoundingMode r5 = java.math.RoundingMode.HALF_EVEN
            goto L40
        L37:
            if (r0 <= 0) goto L40
            goto L3f
        L3a:
            if (r5 <= 0) goto L40
            goto L3f
        L3d:
            if (r5 >= 0) goto L40
        L3f:
            int r1 = r1 + r5
        L40:
            return r1
        L41:
            if (r2 != 0) goto L44
            goto L45
        L44:
            r3 = 0
        L45:
            p287ni.a.c(r3)
            return r1
        L49:
            java.lang.ArithmeticException r5 = new java.lang.ArithmeticException
            java.lang.String r6 = "/ by zero"
            r5.<init>(r6)
            throw r5
    }

    public static int c(int r4) {
            java.math.RoundingMode r0 = java.math.RoundingMode.UNNECESSARY
            if (r4 <= 0) goto L48
            int[] r1 = Wf.b.a.f25058a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            switch(r0) {
                case 1: goto L2f;
                case 2: goto L41;
                case 3: goto L41;
                case 4: goto L27;
                case 5: goto L27;
                case 6: goto L16;
                case 7: goto L16;
                case 8: goto L16;
                default: goto L10;
            }
        L10:
            java.lang.AssertionError r4 = new java.lang.AssertionError
            r4.<init>()
            throw r4
        L16:
            int r0 = java.lang.Integer.numberOfLeadingZeros(r4)
            r1 = -1257966797(0xffffffffb504f333, float:-4.9527733E-7)
            int r1 = r1 >>> r0
            int r0 = 31 - r0
            int r1 = r1 - r4
            int r4 = ~r1
            int r4 = ~r4
            int r4 = r4 >>> 31
            int r0 = r0 + r4
            return r0
        L27:
            int r4 = r4 - r1
            int r4 = java.lang.Integer.numberOfLeadingZeros(r4)
            int r4 = 32 - r4
            return r4
        L2f:
            r0 = 0
            if (r4 <= 0) goto L34
            r2 = r1
            goto L35
        L34:
            r2 = r0
        L35:
            int r3 = r4 + (-1)
            r3 = r3 & r4
            if (r3 != 0) goto L3b
            goto L3c
        L3b:
            r1 = r0
        L3c:
            r0 = r2 & r1
            p287ni.a.c(r0)
        L41:
            int r4 = java.lang.Integer.numberOfLeadingZeros(r4)
            int r4 = 31 - r4
            return r4
        L48:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r2 = 27
            r1.<init>(r2)
            java.lang.String r2 = "x ("
            r1.append(r2)
            r1.append(r4)
            java.lang.String r4 = ") must be > 0"
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r0.<init>(r4)
            throw r0
    }
}
