package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.o2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4799o2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f54154a = 0;

    static {
            int r0 = com.google.android.gms.internal.play_billing.M0.f53976a
            return
    }

    public static int a(java.lang.String r11, byte[] r12, int r13, int r14) {
            int r0 = r11.length()
            r1 = 0
            r2 = r1
        L6:
            int r3 = r13 + r14
            r4 = 128(0x80, float:1.8E-43)
            if (r2 >= r0) goto L1c
            int r5 = r2 + r13
            if (r5 >= r3) goto L1c
            char r6 = r11.charAt(r2)
            if (r6 >= r4) goto L1c
            byte r3 = (byte) r6
            r12[r5] = r3
            int r2 = r2 + 1
            goto L6
        L1c:
            if (r2 != r0) goto L20
            int r13 = r13 + r0
            return r13
        L20:
            int r5 = r13 + r2
        L22:
            if (r2 >= r0) goto L107
            char r6 = r11.charAt(r2)
            if (r6 >= r4) goto L34
            if (r5 >= r3) goto L34
            int r7 = r5 + 1
            byte r6 = (byte) r6
            r12[r5] = r6
            r5 = r7
            goto Lbc
        L34:
            r7 = 2048(0x800, float:2.87E-42)
            if (r6 >= r7) goto L4f
            int r7 = r3 + (-2)
            if (r5 > r7) goto L4f
            int r7 = r5 + 1
            int r8 = r5 + 2
            int r9 = r6 >>> 6
            r9 = r9 | 960(0x3c0, float:1.345E-42)
            byte r9 = (byte) r9
            r12[r5] = r9
            r5 = r6 & 63
            r5 = r5 | r4
            byte r5 = (byte) r5
            r12[r7] = r5
            r5 = r8
            goto Lbc
        L4f:
            r7 = 57343(0xdfff, float:8.0355E-41)
            r8 = 55296(0xd800, float:7.7486E-41)
            if (r6 < r8) goto L59
            if (r6 <= r7) goto L7a
        L59:
            int r9 = r3 + (-3)
            if (r5 > r9) goto L7a
            int r7 = r5 + 1
            int r8 = r5 + 2
            int r9 = r5 + 3
            int r10 = r6 >>> 12
            r10 = r10 | 480(0x1e0, float:6.73E-43)
            byte r10 = (byte) r10
            r12[r5] = r10
            int r5 = r6 >>> 6
            r5 = r5 & 63
            r5 = r5 | r4
            byte r5 = (byte) r5
            r12[r7] = r5
            r5 = r6 & 63
            r5 = r5 | r4
            byte r5 = (byte) r5
            r12[r8] = r5
            r5 = r9
            goto Lbc
        L7a:
            int r9 = r3 + (-4)
            java.lang.String r10 = "Not enough space in output buffer to encode UTF-8 string"
            if (r5 > r9) goto Ld6
            int r2 = r2 + 1
            int r7 = r11.length()
            if (r2 == r7) goto Lc0
            char r7 = r11.charAt(r2)
            boolean r8 = java.lang.Character.isSurrogatePair(r6, r7)
            if (r8 != 0) goto L93
            goto Lc0
        L93:
            int r8 = r5 + 1
            int r9 = r5 + 2
            int r10 = r5 + 3
            int r6 = java.lang.Character.toCodePoint(r6, r7)
            int r7 = r6 >>> 18
            r7 = r7 | 240(0xf0, float:3.36E-43)
            byte r7 = (byte) r7
            r12[r5] = r7
            int r7 = r6 >>> 12
            r7 = r7 & 63
            r7 = r7 | r4
            byte r7 = (byte) r7
            r12[r8] = r7
            int r7 = r6 >>> 6
            r7 = r7 & 63
            r7 = r7 | r4
            byte r7 = (byte) r7
            r12[r9] = r7
            int r5 = r5 + 4
            r6 = r6 & 63
            r6 = r6 | r4
            byte r6 = (byte) r6
            r12[r10] = r6
        Lbc:
            int r2 = r2 + 1
            goto L22
        Lc0:
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r11 = r11.getBytes(r0)
            int r0 = r11.length
            int r2 = r0 - r13
            if (r2 > r14) goto Ld0
            java.lang.System.arraycopy(r11, r1, r12, r13, r0)
        Lce:
            int r13 = r13 + r0
            return r13
        Ld0:
            java.lang.ArrayIndexOutOfBoundsException r11 = new java.lang.ArrayIndexOutOfBoundsException
            r11.<init>(r10)
            throw r11
        Ld6:
            if (r6 < r8) goto L101
            if (r6 > r7) goto L101
            int r2 = r2 + 1
            int r0 = r11.length()
            if (r2 == r0) goto Lec
            char r0 = r11.charAt(r2)
            boolean r0 = java.lang.Character.isSurrogatePair(r6, r0)
            if (r0 != 0) goto L101
        Lec:
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r11 = r11.getBytes(r0)
            int r0 = r11.length
            int r2 = r0 - r13
            if (r2 > r14) goto Lfb
            java.lang.System.arraycopy(r11, r1, r12, r13, r0)
            goto Lce
        Lfb:
            java.lang.ArrayIndexOutOfBoundsException r11 = new java.lang.ArrayIndexOutOfBoundsException
            r11.<init>(r10)
            throw r11
        L101:
            java.lang.ArrayIndexOutOfBoundsException r11 = new java.lang.ArrayIndexOutOfBoundsException
            r11.<init>(r10)
            throw r11
        L107:
            return r5
    }

    public static boolean b(byte[] r8, int r9, int r10) {
        L0:
            if (r9 >= r10) goto L9
            r0 = r8[r9]
            if (r0 < 0) goto L9
            int r9 = r9 + 1
            goto L0
        L9:
            r0 = 1
            if (r9 < r10) goto Ld
            return r0
        Ld:
            if (r9 < r10) goto L10
            return r0
        L10:
            int r1 = r9 + 1
            r2 = r8[r9]
            if (r2 >= 0) goto L72
            r3 = -32
            r4 = -65
            r5 = 0
            if (r2 >= r3) goto L2b
            if (r1 < r10) goto L20
            return r5
        L20:
            r3 = -62
            if (r2 < r3) goto L2a
            int r9 = r9 + 2
            r1 = r8[r1]
            if (r1 <= r4) goto Ld
        L2a:
            return r5
        L2b:
            r6 = -16
            if (r2 >= r6) goto L51
            int r6 = r10 + (-1)
            if (r1 < r6) goto L34
            return r5
        L34:
            int r6 = r9 + 2
            r1 = r8[r1]
            if (r1 > r4) goto L50
            r7 = -96
            if (r2 != r3) goto L42
            if (r1 < r7) goto L41
            goto L42
        L41:
            return r5
        L42:
            r3 = -19
            if (r2 != r3) goto L4a
            if (r1 >= r7) goto L49
            goto L4a
        L49:
            return r5
        L4a:
            int r9 = r9 + 3
            r1 = r8[r6]
            if (r1 <= r4) goto Ld
        L50:
            return r5
        L51:
            int r3 = r10 + (-2)
            if (r1 < r3) goto L56
            return r5
        L56:
            int r3 = r9 + 2
            r1 = r8[r1]
            if (r1 > r4) goto L71
            int r2 = r2 << 28
            int r1 = r1 + 112
            int r1 = r1 + r2
            int r1 = r1 >> 30
            if (r1 != 0) goto L71
            int r1 = r9 + 3
            r2 = r8[r3]
            if (r2 > r4) goto L71
            int r9 = r9 + 4
            r1 = r8[r1]
            if (r1 <= r4) goto Ld
        L71:
            return r5
        L72:
            r9 = r1
            goto Ld
    }
}
