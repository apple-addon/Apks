package p205jd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.String f61103a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.String f61104b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f61105c = null;

    static {
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            p205jd.d.f61103a = r0
            r0 = -9223372036854775808
            java.lang.String r0 = java.lang.String.valueOf(r0)
            p205jd.d.f61104b = r0
            r0 = 1000(0x3e8, float:1.401E-42)
            int[] r0 = new int[r0]
            p205jd.d.f61105c = r0
            r0 = 0
            r1 = r0
            r2 = r1
        L19:
            r3 = 10
            if (r1 >= r3) goto L3f
            r4 = r0
        L1e:
            if (r4 >= r3) goto L3c
            r5 = r0
        L21:
            if (r5 >= r3) goto L39
            int r6 = r1 + 48
            int r6 = r6 << 16
            int r7 = r4 + 48
            int r7 = r7 << 8
            r6 = r6 | r7
            int r7 = r5 + 48
            r6 = r6 | r7
            int[] r7 = p205jd.d.f61105c
            int r8 = r2 + 1
            r7[r2] = r6
            int r5 = r5 + 1
            r2 = r8
            goto L21
        L39:
            int r4 = r4 + 1
            goto L1e
        L3c:
            int r1 = r1 + 1
            goto L19
        L3f:
            return
    }

    public static int a(byte[] r3, int r4, int r5) {
            int[] r0 = p205jd.d.f61105c
            r4 = r0[r4]
            int r0 = r5 + 1
            int r1 = r4 >> 16
            byte r1 = (byte) r1
            r3[r5] = r1
            int r1 = r5 + 2
            int r2 = r4 >> 8
            byte r2 = (byte) r2
            r3[r0] = r2
            int r5 = r5 + 3
            byte r4 = (byte) r4
            r3[r1] = r4
            return r5
    }

    public static int b(char[] r3, int r4, int r5) {
            int[] r0 = p205jd.d.f61105c
            r4 = r0[r4]
            int r0 = r5 + 1
            int r1 = r4 >> 16
            char r1 = (char) r1
            r3[r5] = r1
            int r1 = r5 + 2
            int r2 = r4 >> 8
            r2 = r2 & 127(0x7f, float:1.78E-43)
            char r2 = (char) r2
            r3[r0] = r2
            int r5 = r5 + 3
            r4 = r4 & 127(0x7f, float:1.78E-43)
            char r4 = (char) r4
            r3[r1] = r4
            return r5
    }

    public static int c(byte[] r2, int r3, int r4) {
            int[] r0 = p205jd.d.f61105c
            r0 = r0[r3]
            r1 = 9
            if (r3 <= r1) goto L1c
            r1 = 99
            if (r3 <= r1) goto L14
            int r3 = r4 + 1
            int r1 = r0 >> 16
            byte r1 = (byte) r1
            r2[r4] = r1
            r4 = r3
        L14:
            int r3 = r4 + 1
            int r1 = r0 >> 8
            byte r1 = (byte) r1
            r2[r4] = r1
            r4 = r3
        L1c:
            int r3 = r4 + 1
            byte r0 = (byte) r0
            r2[r4] = r0
            return r3
    }

    public static int d(char[] r2, int r3, int r4) {
            int[] r0 = p205jd.d.f61105c
            r0 = r0[r3]
            r1 = 9
            if (r3 <= r1) goto L1e
            r1 = 99
            if (r3 <= r1) goto L14
            int r3 = r4 + 1
            int r1 = r0 >> 16
            char r1 = (char) r1
            r2[r4] = r1
            r4 = r3
        L14:
            int r3 = r4 + 1
            int r1 = r0 >> 8
            r1 = r1 & 127(0x7f, float:1.78E-43)
            char r1 = (char) r1
            r2[r4] = r1
            r4 = r3
        L1e:
            int r3 = r4 + 1
            r0 = r0 & 127(0x7f, float:1.78E-43)
            char r0 = (char) r0
            r2[r4] = r0
            return r3
    }

    public static int e(byte[] r6, int r7, int r8) {
            int r0 = r7 / 1000
            int r1 = r0 * 1000
            int r7 = r7 - r1
            int r1 = r0 / 1000
            int r2 = r1 * 1000
            int r0 = r0 - r2
            int[] r2 = p205jd.d.f61105c
            r1 = r2[r1]
            int r3 = r8 + 1
            int r4 = r1 >> 16
            byte r4 = (byte) r4
            r6[r8] = r4
            int r4 = r8 + 2
            int r5 = r1 >> 8
            byte r5 = (byte) r5
            r6[r3] = r5
            int r3 = r8 + 3
            byte r1 = (byte) r1
            r6[r4] = r1
            r0 = r2[r0]
            int r1 = r8 + 4
            int r4 = r0 >> 16
            byte r4 = (byte) r4
            r6[r3] = r4
            int r3 = r8 + 5
            int r4 = r0 >> 8
            byte r4 = (byte) r4
            r6[r1] = r4
            int r1 = r8 + 6
            byte r0 = (byte) r0
            r6[r3] = r0
            r7 = r2[r7]
            int r0 = r8 + 7
            int r2 = r7 >> 16
            byte r2 = (byte) r2
            r6[r1] = r2
            int r1 = r8 + 8
            int r2 = r7 >> 8
            byte r2 = (byte) r2
            r6[r0] = r2
            int r8 = r8 + 9
            byte r7 = (byte) r7
            r6[r1] = r7
            return r8
    }

    public static int f(char[] r7, int r8, int r9) {
            int r0 = r8 / 1000
            int r1 = r0 * 1000
            int r8 = r8 - r1
            int r1 = r0 / 1000
            int[] r2 = p205jd.d.f61105c
            r3 = r2[r1]
            int r4 = r9 + 1
            int r5 = r3 >> 16
            char r5 = (char) r5
            r7[r9] = r5
            int r5 = r9 + 2
            int r6 = r3 >> 8
            r6 = r6 & 127(0x7f, float:1.78E-43)
            char r6 = (char) r6
            r7[r4] = r6
            int r4 = r9 + 3
            r3 = r3 & 127(0x7f, float:1.78E-43)
            char r3 = (char) r3
            r7[r5] = r3
            int r1 = r1 * 1000
            int r0 = r0 - r1
            r0 = r2[r0]
            int r1 = r9 + 4
            int r3 = r0 >> 16
            char r3 = (char) r3
            r7[r4] = r3
            int r3 = r9 + 5
            int r4 = r0 >> 8
            r4 = r4 & 127(0x7f, float:1.78E-43)
            char r4 = (char) r4
            r7[r1] = r4
            int r1 = r9 + 6
            r0 = r0 & 127(0x7f, float:1.78E-43)
            char r0 = (char) r0
            r7[r3] = r0
            r8 = r2[r8]
            int r0 = r9 + 7
            int r2 = r8 >> 16
            char r2 = (char) r2
            r7[r1] = r2
            int r1 = r9 + 8
            int r2 = r8 >> 8
            r2 = r2 & 127(0x7f, float:1.78E-43)
            char r2 = (char) r2
            r7[r0] = r2
            int r9 = r9 + 9
            r8 = r8 & 127(0x7f, float:1.78E-43)
            char r8 = (char) r8
            r7[r1] = r8
            return r9
    }

    public static int g(byte[] r4, int r5, int r6) {
            if (r5 >= 0) goto L25
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r5 != r0) goto L1d
            java.lang.String r5 = p205jd.d.f61103a
            int r0 = r5.length()
            r1 = 0
        Ld:
            if (r1 >= r0) goto L1c
            int r2 = r6 + 1
            char r3 = r5.charAt(r1)
            byte r3 = (byte) r3
            r4[r6] = r3
            int r1 = r1 + 1
            r6 = r2
            goto Ld
        L1c:
            return r6
        L1d:
            int r0 = r6 + 1
            r1 = 45
            r4[r6] = r1
            int r5 = -r5
            r6 = r0
        L25:
            r0 = 1000000(0xf4240, float:1.401298E-39)
            if (r5 >= r0) goto L4d
            r0 = 1000(0x3e8, float:1.401E-42)
            if (r5 >= r0) goto L3f
            r0 = 10
            if (r5 >= r0) goto L3a
            int r0 = r6 + 1
            int r5 = r5 + 48
            byte r5 = (byte) r5
            r4[r6] = r5
            return r0
        L3a:
            int r4 = c(r4, r5, r6)
            return r4
        L3f:
            int r0 = r5 / 1000
            int r1 = r0 * 1000
            int r5 = r5 - r1
            int r6 = c(r4, r0, r6)
            int r4 = a(r4, r5, r6)
            return r4
        L4d:
            r0 = 1000000000(0x3b9aca00, float:0.0047237873)
            if (r5 < r0) goto L6d
            int r1 = r5 - r0
            if (r1 < r0) goto L62
            r0 = 2000000000(0x77359400, float:3.682842E33)
            int r1 = r5 - r0
            int r5 = r6 + 1
            r0 = 50
            r4[r6] = r0
            goto L68
        L62:
            int r5 = r6 + 1
            r0 = 49
            r4[r6] = r0
        L68:
            int r4 = e(r4, r1, r5)
            return r4
        L6d:
            int r0 = r5 / 1000
            int r1 = r0 * 1000
            int r5 = r5 - r1
            int r1 = r0 / 1000
            int r2 = r1 * 1000
            int r0 = r0 - r2
            int r6 = c(r4, r1, r6)
            int r6 = a(r4, r0, r6)
            int r4 = a(r4, r5, r6)
            return r4
    }

    public static int h(char[] r3, int r4, int r5) {
            if (r4 >= 0) goto L1a
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r4 != r0) goto L12
            java.lang.String r4 = p205jd.d.f61103a
            int r0 = r4.length()
            r1 = 0
            r4.getChars(r1, r0, r3, r5)
            int r0 = r0 + r5
            return r0
        L12:
            int r0 = r5 + 1
            r1 = 45
            r3[r5] = r1
            int r4 = -r4
            r5 = r0
        L1a:
            r0 = 1000000(0xf4240, float:1.401298E-39)
            if (r4 >= r0) goto L42
            r0 = 1000(0x3e8, float:1.401E-42)
            if (r4 >= r0) goto L34
            r0 = 10
            if (r4 >= r0) goto L2f
            int r4 = r4 + 48
            char r4 = (char) r4
            r3[r5] = r4
            int r5 = r5 + 1
            return r5
        L2f:
            int r3 = d(r3, r4, r5)
            return r3
        L34:
            int r0 = r4 / 1000
            int r1 = r0 * 1000
            int r4 = r4 - r1
            int r5 = d(r3, r0, r5)
            int r3 = b(r3, r4, r5)
            return r3
        L42:
            r0 = 1000000000(0x3b9aca00, float:0.0047237873)
            if (r4 < r0) goto L62
            int r1 = r4 - r0
            if (r1 < r0) goto L57
            r0 = 2000000000(0x77359400, float:3.682842E33)
            int r1 = r4 - r0
            int r4 = r5 + 1
            r0 = 50
            r3[r5] = r0
            goto L5d
        L57:
            int r4 = r5 + 1
            r0 = 49
            r3[r5] = r0
        L5d:
            int r3 = f(r3, r1, r4)
            return r3
        L62:
            int r0 = r4 / 1000
            int r1 = r0 * 1000
            int r4 = r4 - r1
            int r1 = r0 / 1000
            int r2 = r1 * 1000
            int r0 = r0 - r2
            int r5 = d(r3, r1, r5)
            int r5 = b(r3, r0, r5)
            int r3 = b(r3, r4, r5)
            return r3
    }

    public static int i(long r6, byte[] r8, int r9) {
            r0 = 0
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 >= 0) goto L39
            r0 = -2147483648(0xffffffff80000000, double:NaN)
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 <= 0) goto L13
            int r6 = (int) r6
            int r6 = g(r8, r6, r9)
            return r6
        L13:
            r0 = -9223372036854775808
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 != 0) goto L30
            java.lang.String r6 = p205jd.d.f61104b
            int r7 = r6.length()
            r0 = 0
        L20:
            if (r0 >= r7) goto L2f
            int r1 = r9 + 1
            char r2 = r6.charAt(r0)
            byte r2 = (byte) r2
            r8[r9] = r2
            int r0 = r0 + 1
            r9 = r1
            goto L20
        L2f:
            return r9
        L30:
            int r0 = r9 + 1
            r1 = 45
            r8[r9] = r1
            long r6 = -r6
            r9 = r0
            goto L46
        L39:
            r0 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 > 0) goto L46
            int r6 = (int) r6
            int r6 = g(r8, r6, r9)
            return r6
        L46:
            r0 = 1000000000(0x3b9aca00, double:4.94065646E-315)
            long r2 = r6 / r0
            long r4 = r2 * r0
            long r6 = r6 - r4
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 >= 0) goto Ld7
            int r0 = (int) r2
            r1 = 1000000(0xf4240, float:1.401298E-39)
            int[] r2 = p205jd.d.f61105c
            if (r0 >= r1) goto L9e
            r1 = 1000(0x3e8, float:1.401E-42)
            if (r0 >= r1) goto L64
            int r9 = c(r8, r0, r9)
            goto Le5
        L64:
            int r1 = r0 / 1000
            int r3 = r1 * 1000
            int r0 = r0 - r3
            r3 = r2[r1]
            r4 = 9
            if (r1 <= r4) goto L83
            r4 = 99
            if (r1 <= r4) goto L7b
            int r1 = r9 + 1
            int r4 = r3 >> 16
            byte r4 = (byte) r4
            r8[r9] = r4
            r9 = r1
        L7b:
            int r1 = r9 + 1
            int r4 = r3 >> 8
            byte r4 = (byte) r4
            r8[r9] = r4
            r9 = r1
        L83:
            int r1 = r9 + 1
            byte r3 = (byte) r3
            r8[r9] = r3
            r0 = r2[r0]
            int r2 = r9 + 2
            int r3 = r0 >> 16
            byte r3 = (byte) r3
            r8[r1] = r3
            int r1 = r9 + 3
            int r3 = r0 >> 8
            byte r3 = (byte) r3
            r8[r2] = r3
            int r9 = r9 + 4
            byte r0 = (byte) r0
            r8[r1] = r0
            goto Le5
        L9e:
            int r1 = r0 / 1000
            int r3 = r1 * 1000
            int r0 = r0 - r3
            int r3 = r1 / 1000
            int r4 = r3 * 1000
            int r1 = r1 - r4
            int r9 = c(r8, r3, r9)
            r1 = r2[r1]
            int r3 = r9 + 1
            int r4 = r1 >> 16
            byte r4 = (byte) r4
            r8[r9] = r4
            int r4 = r9 + 2
            int r5 = r1 >> 8
            byte r5 = (byte) r5
            r8[r3] = r5
            int r3 = r9 + 3
            byte r1 = (byte) r1
            r8[r4] = r1
            r0 = r2[r0]
            int r1 = r9 + 4
            int r2 = r0 >> 16
            byte r2 = (byte) r2
            r8[r3] = r2
            int r2 = r9 + 5
            int r3 = r0 >> 8
            byte r3 = (byte) r3
            r8[r1] = r3
            int r9 = r9 + 6
            byte r0 = (byte) r0
            r8[r2] = r0
            goto Le5
        Ld7:
            long r4 = r2 / r0
            long r0 = r0 * r4
            long r2 = r2 - r0
            int r0 = (int) r4
            int r9 = c(r8, r0, r9)
            int r0 = (int) r2
            int r9 = e(r8, r0, r9)
        Le5:
            int r6 = (int) r6
            int r6 = e(r8, r6, r9)
            return r6
    }

    public static int j(long r6, char[] r8, int r9) {
            r0 = 0
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 >= 0) goto L2e
            r0 = -2147483648(0xffffffff80000000, double:NaN)
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 <= 0) goto L13
            int r6 = (int) r6
            int r6 = h(r8, r6, r9)
            return r6
        L13:
            r0 = -9223372036854775808
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 != 0) goto L25
            java.lang.String r6 = p205jd.d.f61104b
            int r7 = r6.length()
            r0 = 0
            r6.getChars(r0, r7, r8, r9)
            int r7 = r7 + r9
            return r7
        L25:
            int r0 = r9 + 1
            r1 = 45
            r8[r9] = r1
            long r6 = -r6
            r9 = r0
            goto L3b
        L2e:
            r0 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 > 0) goto L3b
            int r6 = (int) r6
            int r6 = h(r8, r6, r9)
            return r6
        L3b:
            r0 = 1000000000(0x3b9aca00, double:4.94065646E-315)
            long r2 = r6 / r0
            long r4 = r2 * r0
            long r6 = r6 - r4
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 >= 0) goto Ldc
            int r0 = (int) r2
            r1 = 1000000(0xf4240, float:1.401298E-39)
            int[] r2 = p205jd.d.f61105c
            if (r0 >= r1) goto L9b
            r1 = 1000(0x3e8, float:1.401E-42)
            if (r0 >= r1) goto L59
            int r9 = d(r8, r0, r9)
            goto Lea
        L59:
            int r1 = r0 / 1000
            int r3 = r1 * 1000
            int r0 = r0 - r3
            r3 = r2[r1]
            r4 = 9
            if (r1 <= r4) goto L7a
            r4 = 99
            if (r1 <= r4) goto L70
            int r1 = r9 + 1
            int r4 = r3 >> 16
            char r4 = (char) r4
            r8[r9] = r4
            r9 = r1
        L70:
            int r1 = r9 + 1
            int r4 = r3 >> 8
            r4 = r4 & 127(0x7f, float:1.78E-43)
            char r4 = (char) r4
            r8[r9] = r4
            r9 = r1
        L7a:
            int r1 = r9 + 1
            r3 = r3 & 127(0x7f, float:1.78E-43)
            char r3 = (char) r3
            r8[r9] = r3
            r0 = r2[r0]
            int r2 = r9 + 2
            int r3 = r0 >> 16
            char r3 = (char) r3
            r8[r1] = r3
            int r1 = r9 + 3
            int r3 = r0 >> 8
            r3 = r3 & 127(0x7f, float:1.78E-43)
            char r3 = (char) r3
            r8[r2] = r3
            int r9 = r9 + 4
            r0 = r0 & 127(0x7f, float:1.78E-43)
            char r0 = (char) r0
            r8[r1] = r0
            goto Lea
        L9b:
            int r1 = r0 / 1000
            int r3 = r1 * 1000
            int r0 = r0 - r3
            int r3 = r1 / 1000
            int r4 = r3 * 1000
            int r1 = r1 - r4
            int r9 = d(r8, r3, r9)
            r1 = r2[r1]
            int r3 = r9 + 1
            int r4 = r1 >> 16
            char r4 = (char) r4
            r8[r9] = r4
            int r4 = r9 + 2
            int r5 = r1 >> 8
            r5 = r5 & 127(0x7f, float:1.78E-43)
            char r5 = (char) r5
            r8[r3] = r5
            int r3 = r9 + 3
            r1 = r1 & 127(0x7f, float:1.78E-43)
            char r1 = (char) r1
            r8[r4] = r1
            r0 = r2[r0]
            int r1 = r9 + 4
            int r2 = r0 >> 16
            char r2 = (char) r2
            r8[r3] = r2
            int r2 = r9 + 5
            int r3 = r0 >> 8
            r3 = r3 & 127(0x7f, float:1.78E-43)
            char r3 = (char) r3
            r8[r1] = r3
            int r9 = r9 + 6
            r0 = r0 & 127(0x7f, float:1.78E-43)
            char r0 = (char) r0
            r8[r2] = r0
            goto Lea
        Ldc:
            long r4 = r2 / r0
            long r0 = r0 * r4
            long r2 = r2 - r0
            int r0 = (int) r4
            int r9 = d(r8, r0, r9)
            int r0 = (int) r2
            int r9 = f(r8, r0, r9)
        Lea:
            int r6 = (int) r6
            int r6 = f(r8, r6, r9)
            return r6
    }
}
