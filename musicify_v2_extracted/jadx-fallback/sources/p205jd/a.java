package p205jd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f61092a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f61093b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f61094c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f61095d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f61096e = null;

    static {
            java.lang.String r0 = "0123456789ABCDEF"
            char[] r0 = r0.toCharArray()
            p205jd.a.f61092a = r0
            int r0 = r0.length
            byte[] r1 = new byte[r0]
            p205jd.a.f61093b = r1
            r1 = 0
            r2 = r1
        Lf:
            if (r2 >= r0) goto L1d
            byte[] r3 = p205jd.a.f61093b
            char[] r4 = p205jd.a.f61092a
            char r4 = r4[r2]
            byte r4 = (byte) r4
            r3[r2] = r4
            int r2 = r2 + 1
            goto Lf
        L1d:
            r0 = 256(0x100, float:3.59E-43)
            int[] r2 = new int[r0]
            r3 = r1
        L22:
            r4 = 32
            r5 = -1
            if (r3 >= r4) goto L2c
            r2[r3] = r5
            int r3 = r3 + 1
            goto L22
        L2c:
            r3 = 34
            r6 = 1
            r2[r3] = r6
            r7 = 92
            r2[r7] = r6
            int[] r8 = new int[r0]
            java.lang.System.arraycopy(r2, r1, r8, r1, r0)
            r2 = 128(0x80, float:1.8E-43)
            r9 = r2
        L3d:
            if (r9 >= r0) goto L5d
            r10 = r9 & 224(0xe0, float:3.14E-43)
            r11 = 192(0xc0, float:2.69E-43)
            if (r10 != r11) goto L47
            r10 = 2
            goto L58
        L47:
            r10 = r9 & 240(0xf0, float:3.36E-43)
            r11 = 224(0xe0, float:3.14E-43)
            if (r10 != r11) goto L4f
            r10 = 3
            goto L58
        L4f:
            r10 = r9 & 248(0xf8, float:3.48E-43)
            r11 = 240(0xf0, float:3.36E-43)
            if (r10 != r11) goto L57
            r10 = 4
            goto L58
        L57:
            r10 = r5
        L58:
            r8[r9] = r10
            int r9 = r9 + 1
            goto L3d
        L5d:
            p205jd.a.f61094c = r8
            int[] r8 = new int[r0]
            java.util.Arrays.fill(r8, r5)
            r9 = 33
        L66:
            if (r9 >= r0) goto L74
            char r10 = (char) r9
            boolean r10 = java.lang.Character.isJavaIdentifierPart(r10)
            if (r10 == 0) goto L71
            r8[r9] = r1
        L71:
            int r9 = r9 + 1
            goto L66
        L74:
            r9 = 64
            r8[r9] = r1
            r9 = 35
            r8[r9] = r1
            r10 = 42
            r8[r10] = r1
            r11 = 45
            r8[r11] = r1
            r11 = 43
            r8[r11] = r1
            int[] r11 = new int[r0]
            java.lang.System.arraycopy(r8, r1, r11, r1, r0)
            java.util.Arrays.fill(r11, r2, r2, r1)
            int[] r8 = new int[r0]
            int[] r11 = p205jd.a.f61094c
            java.lang.System.arraycopy(r11, r2, r8, r2, r2)
            java.util.Arrays.fill(r8, r1, r4, r5)
            r12 = 9
            r8[r12] = r1
            r13 = 10
            r8[r13] = r13
            r14 = 13
            r8[r14] = r14
            r8[r10] = r10
            int[] r0 = new int[r0]
            java.lang.System.arraycopy(r11, r2, r0, r2, r2)
            java.util.Arrays.fill(r0, r1, r4, r5)
            r0[r4] = r6
            r0[r12] = r6
            r0[r13] = r13
            r0[r14] = r14
            r6 = 47
            r0[r6] = r6
            r0[r9] = r9
            int[] r0 = new int[r2]
            r6 = r1
        Lc1:
            if (r6 >= r4) goto Lc8
            r0[r6] = r5
            int r6 = r6 + 1
            goto Lc1
        Lc8:
            r0[r3] = r3
            r0[r7] = r7
            r3 = 8
            r4 = 98
            r0[r3] = r4
            r3 = 116(0x74, float:1.63E-43)
            r0[r12] = r3
            r3 = 12
            r4 = 102(0x66, float:1.43E-43)
            r0[r3] = r4
            r3 = 110(0x6e, float:1.54E-43)
            r0[r13] = r3
            r3 = 114(0x72, float:1.6E-43)
            r0[r14] = r3
            p205jd.a.f61095d = r0
            int[] r0 = new int[r2]
            p205jd.a.f61096e = r0
            java.util.Arrays.fill(r0, r5)
            r0 = r1
        Lee:
            if (r0 >= r13) goto Lf9
            int[] r2 = p205jd.a.f61096e
            int r3 = r0 + 48
            r2[r3] = r0
            int r0 = r0 + 1
            goto Lee
        Lf9:
            r0 = 6
            if (r1 >= r0) goto L10b
            int[] r0 = p205jd.a.f61096e
            int r2 = r1 + 97
            int r3 = r1 + 10
            r0[r2] = r3
            int r2 = r1 + 65
            r0[r2] = r3
            int r1 = r1 + 1
            goto Lf9
        L10b:
            return
    }
}
