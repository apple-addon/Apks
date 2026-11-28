package com.apple.android.music.storeapi.bplist;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f50566a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f50567b = null;

    static {
            r0 = 255(0xff, float:3.57E-43)
            byte[] r1 = new byte[r0]
            com.apple.android.music.storeapi.bplist.e.f50566a = r1
            r1 = 64
            byte[] r1 = new byte[r1]
            com.apple.android.music.storeapi.bplist.e.f50567b = r1
            r1 = 0
            r2 = r1
        Le:
            if (r2 >= r0) goto L18
            byte[] r3 = com.apple.android.music.storeapi.bplist.e.f50566a
            r4 = -1
            r3[r2] = r4
            int r2 = r2 + 1
            goto Le
        L18:
            r0 = 90
        L1a:
            r2 = 65
            if (r0 < r2) goto L28
            byte[] r2 = com.apple.android.music.storeapi.bplist.e.f50566a
            int r3 = r0 + (-65)
            byte r3 = (byte) r3
            r2[r0] = r3
            int r0 = r0 + (-1)
            goto L1a
        L28:
            r0 = 122(0x7a, float:1.71E-43)
        L2a:
            r2 = 97
            if (r0 < r2) goto L38
            byte[] r2 = com.apple.android.music.storeapi.bplist.e.f50566a
            int r3 = r0 + (-71)
            byte r3 = (byte) r3
            r2[r0] = r3
            int r0 = r0 + (-1)
            goto L2a
        L38:
            r0 = 57
        L3a:
            r2 = 48
            if (r0 < r2) goto L48
            byte[] r2 = com.apple.android.music.storeapi.bplist.e.f50566a
            int r3 = r0 + 4
            byte r3 = (byte) r3
            r2[r0] = r3
            int r0 = r0 + (-1)
            goto L3a
        L48:
            byte[] r0 = com.apple.android.music.storeapi.bplist.e.f50566a
            r2 = 43
            r3 = 62
            r0[r2] = r3
            r4 = 47
            r5 = 63
            r0[r4] = r5
            r0 = r1
        L57:
            r6 = 25
            if (r0 > r6) goto L65
            byte[] r6 = com.apple.android.music.storeapi.bplist.e.f50567b
            int r7 = r0 + 65
            byte r7 = (byte) r7
            r6[r0] = r7
            int r0 = r0 + 1
            goto L57
        L65:
            r0 = 26
            r6 = r1
        L68:
            r7 = 51
            if (r0 > r7) goto L78
            byte[] r7 = com.apple.android.music.storeapi.bplist.e.f50567b
            int r8 = r6 + 97
            byte r8 = (byte) r8
            r7[r0] = r8
            int r0 = r0 + 1
            int r6 = r6 + 1
            goto L68
        L78:
            r0 = 52
        L7a:
            r6 = 61
            if (r0 > r6) goto L8a
            byte[] r6 = com.apple.android.music.storeapi.bplist.e.f50567b
            int r7 = r1 + 48
            byte r7 = (byte) r7
            r6[r0] = r7
            int r0 = r0 + 1
            int r1 = r1 + 1
            goto L7a
        L8a:
            byte[] r0 = com.apple.android.music.storeapi.bplist.e.f50567b
            r0[r3] = r2
            r0[r5] = r4
            return
    }

    public static byte[] a(byte[] r13) {
            r0 = 0
            if (r13 != 0) goto L5
            goto L10f
        L5:
            int r1 = r13.length
            int r1 = r1 % 4
            if (r1 == 0) goto Lc
            goto L10f
        Lc:
            int r1 = r13.length
            int r1 = r1 / 4
            r2 = 0
            if (r1 != 0) goto L15
            byte[] r13 = new byte[r2]
            return r13
        L15:
            int r3 = r1 * 3
            byte[] r3 = new byte[r3]
            r4 = r2
            r5 = r4
            r6 = r5
        L1c:
            int r7 = r1 + (-1)
            byte[] r8 = com.apple.android.music.storeapi.bplist.e.f50566a
            if (r4 >= r7) goto L77
            int r7 = r5 + 1
            r9 = r13[r5]
            boolean r10 = c(r9)
            if (r10 == 0) goto L10f
            int r10 = r5 + 2
            r7 = r13[r7]
            boolean r11 = c(r7)
            if (r11 == 0) goto L10f
            int r11 = r5 + 3
            r10 = r13[r10]
            boolean r12 = c(r10)
            if (r12 == 0) goto L10f
            int r5 = r5 + 4
            r11 = r13[r11]
            boolean r12 = c(r11)
            if (r12 != 0) goto L4c
            goto L10f
        L4c:
            r9 = r8[r9]
            r7 = r8[r7]
            r10 = r8[r10]
            r8 = r8[r11]
            int r11 = r6 + 1
            int r9 = r9 << 2
            int r12 = r7 >> 4
            r9 = r9 | r12
            byte r9 = (byte) r9
            r3[r6] = r9
            int r9 = r6 + 2
            r7 = r7 & 15
            int r7 = r7 << 4
            int r12 = r10 >> 2
            r12 = r12 & 15
            r7 = r7 | r12
            byte r7 = (byte) r7
            r3[r11] = r7
            int r6 = r6 + 3
            int r7 = r10 << 6
            r7 = r7 | r8
            byte r7 = (byte) r7
            r3[r9] = r7
            int r4 = r4 + 1
            goto L1c
        L77:
            int r1 = r5 + 1
            r7 = r13[r5]
            boolean r9 = c(r7)
            if (r9 == 0) goto L10f
            int r9 = r5 + 2
            r1 = r13[r1]
            boolean r10 = c(r1)
            if (r10 != 0) goto L8d
            goto L10f
        L8d:
            r7 = r8[r7]
            r1 = r8[r1]
            int r5 = r5 + 3
            r9 = r13[r9]
            r13 = r13[r5]
            boolean r5 = c(r9)
            if (r5 == 0) goto Lc7
            boolean r5 = c(r13)
            if (r5 != 0) goto La4
            goto Lc7
        La4:
            r0 = r8[r9]
            r13 = r8[r13]
            int r2 = r6 + 1
            int r4 = r7 << 2
            int r5 = r1 >> 4
            r4 = r4 | r5
            byte r4 = (byte) r4
            r3[r6] = r4
            int r6 = r6 + 2
            r1 = r1 & 15
            int r1 = r1 << 4
            int r4 = r0 >> 2
            r4 = r4 & 15
            r1 = r1 | r4
            byte r1 = (byte) r1
            r3[r2] = r1
            int r0 = r0 << 6
            r13 = r13 | r0
            byte r13 = (byte) r13
            r3[r6] = r13
            return r3
        Lc7:
            r5 = 61
            if (r9 != r5) goto Le4
            if (r13 != r5) goto Le4
            r13 = r1 & 15
            if (r13 == 0) goto Ld2
            goto L10f
        Ld2:
            int r4 = r4 * 3
            int r13 = r4 + 1
            byte[] r13 = new byte[r13]
            java.lang.System.arraycopy(r3, r2, r13, r2, r4)
            int r0 = r7 << 2
            int r1 = r1 >> 4
            r0 = r0 | r1
            byte r0 = (byte) r0
            r13[r6] = r0
            return r13
        Le4:
            if (r9 != r5) goto Le7
            return r0
        Le7:
            if (r13 != r5) goto L10f
            r13 = r8[r9]
            r5 = r13 & 3
            if (r5 == 0) goto Lf0
            goto L10f
        Lf0:
            int r4 = r4 * 3
            int r0 = r4 + 2
            byte[] r0 = new byte[r0]
            java.lang.System.arraycopy(r3, r2, r0, r2, r4)
            int r2 = r6 + 1
            int r3 = r7 << 2
            int r4 = r1 >> 4
            r3 = r3 | r4
            byte r3 = (byte) r3
            r0[r6] = r3
            r1 = r1 & 15
            int r1 = r1 << 4
            int r13 = r13 >> 2
            r13 = r13 & 15
            r13 = r13 | r1
            byte r13 = (byte) r13
            r0[r2] = r13
        L10f:
            return r0
    }

    public static byte[] b(byte[] r13) {
            int r0 = r13.length
            if (r0 < 0) goto Le6
            int r1 = r13.length
            if (r0 > r1) goto Le6
            if (r0 < 0) goto Le6
            r1 = 8
            int r0 = r0 * r1
            int r2 = r0 % 24
            int r0 = r0 / 24
            if (r2 == 0) goto L18
            int r3 = r0 + 1
            int r3 = r3 * 4
            byte[] r3 = new byte[r3]
            goto L1c
        L18:
            int r3 = r0 * 4
            byte[] r3 = new byte[r3]
        L1c:
            r4 = 0
        L1d:
            byte[] r5 = com.apple.android.music.storeapi.bplist.e.f50567b
            if (r4 >= r0) goto L79
            int r6 = r4 * 3
            r7 = r13[r6]
            int r8 = r6 + 1
            r8 = r13[r8]
            int r6 = r6 + 2
            r6 = r13[r6]
            r9 = r8 & 15
            byte r9 = (byte) r9
            r10 = r7 & 3
            byte r10 = (byte) r10
            int r11 = r4 * 4
            r12 = r7 & (-128(0xffffffffffffff80, float:NaN))
            int r7 = r7 >> 2
            if (r12 != 0) goto L3d
        L3b:
            byte r7 = (byte) r7
            goto L40
        L3d:
            r7 = r7 ^ 192(0xc0, float:2.69E-43)
            goto L3b
        L40:
            r12 = r8 & (-128(0xffffffffffffff80, float:NaN))
            int r8 = r8 >> 4
            if (r12 != 0) goto L48
        L46:
            byte r8 = (byte) r8
            goto L4b
        L48:
            r8 = r8 ^ 240(0xf0, float:3.36E-43)
            goto L46
        L4b:
            r12 = r6 & (-128(0xffffffffffffff80, float:NaN))
            if (r12 != 0) goto L53
            int r12 = r6 >> 6
        L51:
            byte r12 = (byte) r12
            goto L58
        L53:
            int r12 = r6 >> 6
            r12 = r12 ^ 252(0xfc, float:3.53E-43)
            goto L51
        L58:
            r7 = r5[r7]
            r3[r11] = r7
            int r7 = r11 + 1
            int r10 = r10 << 4
            r8 = r8 | r10
            r8 = r5[r8]
            r3[r7] = r8
            int r7 = r11 + 2
            int r8 = r9 << 2
            r8 = r8 | r12
            r8 = r5[r8]
            r3[r7] = r8
            int r11 = r11 + 3
            r6 = r6 & 63
            r5 = r5[r6]
            r3[r11] = r5
            int r4 = r4 + 1
            goto L1d
        L79:
            int r0 = r4 * 3
            int r4 = r4 * 4
            r6 = 61
            if (r2 != r1) goto La6
            r13 = r13[r0]
            r0 = r13 & 3
            byte r0 = (byte) r0
            r1 = r13 & (-128(0xffffffffffffff80, float:NaN))
            int r13 = r13 >> 2
            if (r1 != 0) goto L8e
        L8c:
            byte r13 = (byte) r13
            goto L91
        L8e:
            r13 = r13 ^ 192(0xc0, float:2.69E-43)
            goto L8c
        L91:
            r13 = r5[r13]
            r3[r4] = r13
            int r13 = r4 + 1
            int r0 = r0 << 4
            r0 = r5[r0]
            r3[r13] = r0
            int r13 = r4 + 2
            r3[r13] = r6
            int r4 = r4 + 3
            r3[r4] = r6
            return r3
        La6:
            r1 = 16
            if (r2 != r1) goto Le5
            r1 = r13[r0]
            int r0 = r0 + 1
            r13 = r13[r0]
            r0 = r13 & 15
            byte r0 = (byte) r0
            r2 = r1 & 3
            byte r2 = (byte) r2
            r7 = r1 & (-128(0xffffffffffffff80, float:NaN))
            int r1 = r1 >> 2
            if (r7 != 0) goto Lbe
        Lbc:
            byte r1 = (byte) r1
            goto Lc1
        Lbe:
            r1 = r1 ^ 192(0xc0, float:2.69E-43)
            goto Lbc
        Lc1:
            r7 = r13 & (-128(0xffffffffffffff80, float:NaN))
            int r13 = r13 >> 4
            if (r7 != 0) goto Lc9
        Lc7:
            byte r13 = (byte) r13
            goto Lcc
        Lc9:
            r13 = r13 ^ 240(0xf0, float:3.36E-43)
            goto Lc7
        Lcc:
            r1 = r5[r1]
            r3[r4] = r1
            int r1 = r4 + 1
            int r2 = r2 << 4
            r13 = r13 | r2
            r13 = r5[r13]
            r3[r1] = r13
            int r13 = r4 + 2
            int r0 = r0 << 2
            r0 = r5[r0]
            r3[r13] = r0
            int r4 = r4 + 3
            r3[r4] = r6
        Le5:
            return r3
        Le6:
            java.lang.IndexOutOfBoundsException r13 = new java.lang.IndexOutOfBoundsException
            r13.<init>()
            throw r13
    }

    public static boolean c(byte r1) {
            byte[] r0 = com.apple.android.music.storeapi.bplist.e.f50566a
            r1 = r0[r1]
            r0 = -1
            if (r1 == r0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }
}
