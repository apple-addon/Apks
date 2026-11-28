package p208jg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.nio.charset.Charset f61216a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends jg.e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int[] f61217a = null;

        static {
                r0 = 256(0x100, float:3.59E-43)
                int[] r0 = new int[r0]
                r0 = {x000a: FILL_ARRAY_DATA , data: [-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1} // fill-array
                jg.e.b.f61217a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends jg.e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final byte[] f61218a = null;

        static {
                r0 = 64
                byte[] r0 = new byte[r0]
                r0 = {x000a: FILL_ARRAY_DATA , data: [65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47} // fill-array
                jg.e.c.f61218a = r0
                return
        }
    }

    static {
            java.lang.String r0 = "UTF-8"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            p208jg.e.f61216a = r0
            return
    }

    public static byte[] a(java.lang.String r15) {
            java.nio.charset.Charset r0 = p208jg.e.f61216a
            byte[] r15 = r15.getBytes(r0)
            int r0 = r15.length
            int r1 = r0 * 3
            r2 = 4
            int r1 = r1 / r2
            byte[] r3 = new byte[r1]
            int[] r4 = jg.e.b.f61217a
            r5 = 0
            r6 = r5
            r7 = r6
            r8 = r7
            r9 = r8
        L14:
            r10 = 3
            r11 = 2
            r12 = 1
            if (r6 >= r0) goto Ldc
            if (r7 != 0) goto L61
        L1b:
            int r13 = r6 + 4
            if (r13 > r0) goto L5d
            r8 = r15[r6]
            r8 = r8 & 255(0xff, float:3.57E-43)
            r8 = r4[r8]
            int r8 = r8 << 18
            int r14 = r6 + 1
            r14 = r15[r14]
            r14 = r14 & 255(0xff, float:3.57E-43)
            r14 = r4[r14]
            int r14 = r14 << 12
            r8 = r8 | r14
            int r14 = r6 + 2
            r14 = r15[r14]
            r14 = r14 & 255(0xff, float:3.57E-43)
            r14 = r4[r14]
            int r14 = r14 << 6
            r8 = r8 | r14
            int r14 = r6 + 3
            r14 = r15[r14]
            r14 = r14 & 255(0xff, float:3.57E-43)
            r14 = r4[r14]
            r8 = r8 | r14
            if (r8 < 0) goto L5d
            int r6 = r9 + 2
            byte r14 = (byte) r8
            r3[r6] = r14
            int r6 = r9 + 1
            int r14 = r8 >> 8
            byte r14 = (byte) r14
            r3[r6] = r14
            int r6 = r8 >> 16
            byte r6 = (byte) r6
            r3[r9] = r6
            int r9 = r9 + 3
            r6 = r13
            goto L1b
        L5d:
            if (r6 < r0) goto L61
            goto Ldc
        L61:
            int r13 = r6 + 1
            r6 = r15[r6]
            r6 = r6 & 255(0xff, float:3.57E-43)
            r6 = r4[r6]
            r14 = -1
            if (r7 == 0) goto Ld4
            if (r7 == r12) goto Lce
            r12 = -2
            if (r7 == r11) goto Lb7
            r11 = 5
            if (r7 == r10) goto L87
            if (r7 == r2) goto L7e
            if (r7 == r11) goto L7a
            goto Ld9
        L7a:
            if (r6 != r14) goto L105
            goto Ld9
        L7e:
            if (r6 != r12) goto L84
            int r7 = r7 + 1
            goto Ld9
        L84:
            if (r6 != r14) goto L105
            goto Ld9
        L87:
            if (r6 < 0) goto La2
            int r7 = r8 << 6
            r6 = r6 | r7
            int r7 = r9 + 2
            byte r8 = (byte) r6
            r3[r7] = r8
            int r7 = r9 + 1
            int r8 = r6 >> 8
            byte r8 = (byte) r8
            r3[r7] = r8
            int r7 = r6 >> 16
            byte r7 = (byte) r7
            r3[r9] = r7
            int r9 = r9 + 3
            r7 = r5
        La0:
            r8 = r6
            goto Ld9
        La2:
            if (r6 != r12) goto Lb4
            int r6 = r9 + 1
            int r7 = r8 >> 2
            byte r7 = (byte) r7
            r3[r6] = r7
            int r6 = r8 >> 10
            byte r6 = (byte) r6
            r3[r9] = r6
            int r9 = r9 + 2
            r7 = r11
            goto Ld9
        Lb4:
            if (r6 != r14) goto L105
            goto Ld9
        Lb7:
            if (r6 < 0) goto Lbf
        Lb9:
            int r8 = r8 << 6
            r6 = r6 | r8
        Lbc:
            int r7 = r7 + 1
            goto La0
        Lbf:
            if (r6 != r12) goto Lcb
            int r6 = r9 + 1
            int r7 = r8 >> 4
            byte r7 = (byte) r7
            r3[r9] = r7
            r7 = r2
            r9 = r6
            goto Ld9
        Lcb:
            if (r6 != r14) goto L105
            goto Ld9
        Lce:
            if (r6 < 0) goto Ld1
            goto Lb9
        Ld1:
            if (r6 != r14) goto L105
            goto Ld9
        Ld4:
            if (r6 < 0) goto Ld7
            goto Lbc
        Ld7:
            if (r6 != r14) goto L105
        Ld9:
            r6 = r13
            goto L14
        Ldc:
            if (r7 == r12) goto L105
            if (r7 == r11) goto Lf4
            if (r7 == r10) goto Le5
            if (r7 == r2) goto L105
            goto Lfc
        Le5:
            int r15 = r9 + 1
            int r0 = r8 >> 10
            byte r0 = (byte) r0
            r3[r9] = r0
            int r9 = r9 + 2
            int r0 = r8 >> 2
            byte r0 = (byte) r0
            r3[r15] = r0
            goto Lfc
        Lf4:
            int r15 = r9 + 1
            int r0 = r8 >> 4
            byte r0 = (byte) r0
            r3[r9] = r0
            r9 = r15
        Lfc:
            if (r9 != r1) goto Lff
            return r3
        Lff:
            byte[] r15 = new byte[r9]
            java.lang.System.arraycopy(r3, r5, r15, r5, r9)
            return r15
        L105:
            java.lang.IllegalArgumentException r15 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "bad base-64"
            r15.<init>(r0)
            throw r15
    }

    public static byte[] b(byte[] r11) {
            int r0 = r11.length
            byte[] r1 = jg.e.c.f61218a
            int r2 = r0 / 3
            int r2 = r2 * 4
            int r3 = r0 % 3
            if (r3 <= 0) goto Ld
            int r2 = r2 + 4
        Ld:
            byte[] r2 = new byte[r2]
            r3 = -1
            r4 = 0
            r6 = r3
            r5 = r4
        L13:
            int r7 = r4 + 3
            r8 = 10
            if (r7 > r0) goto L62
            r9 = r11[r4]
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r9 = r9 << 16
            int r10 = r4 + 1
            r10 = r11[r10]
            r10 = r10 & 255(0xff, float:3.57E-43)
            int r10 = r10 << 8
            r9 = r9 | r10
            int r4 = r4 + 2
            r4 = r11[r4]
            r4 = r4 & 255(0xff, float:3.57E-43)
            r4 = r4 | r9
            int r9 = r4 >> 18
            r9 = r9 & 63
            r9 = r1[r9]
            r2[r5] = r9
            int r9 = r5 + 1
            int r10 = r4 >> 12
            r10 = r10 & 63
            r10 = r1[r10]
            r2[r9] = r10
            int r9 = r5 + 2
            int r10 = r4 >> 6
            r10 = r10 & 63
            r10 = r1[r10]
            r2[r9] = r10
            int r9 = r5 + 3
            r4 = r4 & 63
            r4 = r1[r4]
            r2[r9] = r4
            int r4 = r5 + 4
            int r6 = r6 + r3
            if (r6 != 0) goto L60
            int r5 = r5 + 5
            r2[r4] = r8
            r6 = 19
        L5e:
            r4 = r7
            goto L13
        L60:
            r5 = r4
            goto L5e
        L62:
            int r3 = r0 + (-1)
            r6 = 61
            if (r4 != r3) goto L87
            r11 = r11[r4]
            r11 = r11 & 255(0xff, float:3.57E-43)
            int r11 = r11 << 4
            int r0 = r5 + 1
            int r3 = r11 >> 6
            r3 = r3 & 63
            r3 = r1[r3]
            r2[r5] = r3
            int r3 = r5 + 2
            r11 = r11 & 63
            r11 = r1[r11]
            r2[r0] = r11
            int r5 = r5 + 3
            r2[r3] = r6
            r2[r5] = r6
            return r2
        L87:
            int r0 = r0 + (-2)
            if (r4 != r0) goto Lb7
            int r0 = r4 + 1
            r3 = r11[r4]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << r8
            r11 = r11[r0]
            r11 = r11 & 255(0xff, float:3.57E-43)
            int r11 = r11 << 2
            r11 = r11 | r3
            int r0 = r5 + 1
            int r3 = r11 >> 12
            r3 = r3 & 63
            r3 = r1[r3]
            r2[r5] = r3
            int r3 = r5 + 2
            int r4 = r11 >> 6
            r4 = r4 & 63
            r4 = r1[r4]
            r2[r0] = r4
            int r5 = r5 + 3
            r11 = r11 & 63
            r11 = r1[r11]
            r2[r3] = r11
            r2[r5] = r6
        Lb7:
            return r2
    }
}
