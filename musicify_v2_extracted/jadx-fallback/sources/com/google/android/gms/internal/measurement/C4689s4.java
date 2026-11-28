package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4689s4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.C4696t4 f53878a = null;

    static {
            boolean r0 = com.google.android.gms.internal.measurement.C4676q4.f53864e
            if (r0 == 0) goto L6
            boolean r0 = com.google.android.gms.internal.measurement.C4676q4.f53863d
        L6:
            com.google.android.gms.internal.measurement.t4 r0 = new com.google.android.gms.internal.measurement.t4
            r0.<init>()
            com.google.android.gms.internal.measurement.C4689s4.f53878a = r0
            return
    }

    public static int a(java.lang.String r8) {
            int r0 = r8.length()
            r1 = 0
            r2 = r1
        L6:
            if (r2 >= r0) goto L13
            char r3 = r8.charAt(r2)
            r4 = 128(0x80, float:1.8E-43)
            if (r3 >= r4) goto L13
            int r2 = r2 + 1
            goto L6
        L13:
            r3 = r0
        L14:
            if (r2 >= r0) goto L59
            char r4 = r8.charAt(r2)
            r5 = 2048(0x800, float:2.87E-42)
            if (r4 >= r5) goto L26
            int r4 = 127 - r4
            int r4 = r4 >>> 31
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L14
        L26:
            int r4 = r8.length()
        L2a:
            if (r2 >= r4) goto L58
            char r6 = r8.charAt(r2)
            if (r6 >= r5) goto L38
            int r6 = 127 - r6
            int r6 = r6 >>> 31
            int r1 = r1 + r6
            goto L55
        L38:
            int r1 = r1 + 2
            r7 = 55296(0xd800, float:7.7486E-41)
            if (r7 > r6) goto L55
            r7 = 57343(0xdfff, float:8.0355E-41)
            if (r6 > r7) goto L55
            int r6 = java.lang.Character.codePointAt(r8, r2)
            r7 = 65536(0x10000, float:9.1835E-41)
            if (r6 < r7) goto L4f
            int r2 = r2 + 1
            goto L55
        L4f:
            com.google.android.gms.internal.measurement.w4 r8 = new com.google.android.gms.internal.measurement.w4
            r8.<init>(r2, r4)
            throw r8
        L55:
            int r2 = r2 + 1
            goto L2a
        L58:
            int r3 = r3 + r1
        L59:
            if (r3 < r0) goto L5c
            return r3
        L5c:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            long r0 = (long) r3
            r2 = 4294967296(0x100000000, double:2.121995791E-314)
            long r0 = r0 + r2
            java.lang.String r2 = "UTF-8 length does not fit in int: "
            java.lang.String r0 = C3.J.b(r0, r2)
            r8.<init>(r0)
            throw r8
    }

    public static int b(java.lang.String r7, byte[] r8, int r9, int r10) {
            com.google.android.gms.internal.measurement.t4 r0 = com.google.android.gms.internal.measurement.C4689s4.f53878a
            r0.getClass()
            int r0 = r7.length()
            int r10 = r10 + r9
            r1 = 0
        Lb:
            r2 = 128(0x80, float:1.8E-43)
            if (r1 >= r0) goto L1f
            int r3 = r1 + r9
            if (r3 >= r10) goto L1f
            char r4 = r7.charAt(r1)
            if (r4 >= r2) goto L1f
            byte r2 = (byte) r4
            r8[r3] = r2
            int r1 = r1 + 1
            goto Lb
        L1f:
            if (r1 != r0) goto L23
            int r9 = r9 + r0
            return r9
        L23:
            int r9 = r9 + r1
        L24:
            if (r1 >= r0) goto Lff
            char r3 = r7.charAt(r1)
            if (r3 >= r2) goto L36
            if (r9 >= r10) goto L36
            int r4 = r9 + 1
            byte r3 = (byte) r3
            r8[r9] = r3
            r9 = r4
            goto Lba
        L36:
            r4 = 2048(0x800, float:2.87E-42)
            if (r3 >= r4) goto L50
            int r4 = r10 + (-2)
            if (r9 > r4) goto L50
            int r4 = r9 + 1
            int r5 = r3 >>> 6
            r5 = r5 | 960(0x3c0, float:1.345E-42)
            byte r5 = (byte) r5
            r8[r9] = r5
            int r9 = r9 + 2
            r3 = r3 & 63
            r3 = r3 | r2
            byte r3 = (byte) r3
            r8[r4] = r3
            goto Lba
        L50:
            r4 = 57343(0xdfff, float:8.0355E-41)
            r5 = 55296(0xd800, float:7.7486E-41)
            if (r3 < r5) goto L5a
            if (r4 >= r3) goto L7a
        L5a:
            int r6 = r10 + (-3)
            if (r9 > r6) goto L7a
            int r4 = r9 + 1
            int r5 = r3 >>> 12
            r5 = r5 | 480(0x1e0, float:6.73E-43)
            byte r5 = (byte) r5
            r8[r9] = r5
            int r5 = r9 + 2
            int r6 = r3 >>> 6
            r6 = r6 & 63
            r6 = r6 | r2
            byte r6 = (byte) r6
            r8[r4] = r6
            int r9 = r9 + 3
            r3 = r3 & 63
            r3 = r3 | r2
            byte r3 = (byte) r3
            r8[r5] = r3
            goto Lba
        L7a:
            int r6 = r10 + (-4)
            if (r9 > r6) goto Lc7
            int r4 = r1 + 1
            int r5 = r7.length()
            if (r4 == r5) goto Lbf
            char r1 = r7.charAt(r4)
            boolean r5 = java.lang.Character.isSurrogatePair(r3, r1)
            if (r5 == 0) goto Lbe
            int r1 = java.lang.Character.toCodePoint(r3, r1)
            int r3 = r9 + 1
            int r5 = r1 >>> 18
            r5 = r5 | 240(0xf0, float:3.36E-43)
            byte r5 = (byte) r5
            r8[r9] = r5
            int r5 = r9 + 2
            int r6 = r1 >>> 12
            r6 = r6 & 63
            r6 = r6 | r2
            byte r6 = (byte) r6
            r8[r3] = r6
            int r3 = r9 + 3
            int r6 = r1 >>> 6
            r6 = r6 & 63
            r6 = r6 | r2
            byte r6 = (byte) r6
            r8[r5] = r6
            int r9 = r9 + 4
            r1 = r1 & 63
            r1 = r1 | r2
            byte r1 = (byte) r1
            r8[r3] = r1
            r1 = r4
        Lba:
            int r1 = r1 + 1
            goto L24
        Lbe:
            r1 = r4
        Lbf:
            com.google.android.gms.internal.measurement.w4 r7 = new com.google.android.gms.internal.measurement.w4
            int r1 = r1 + (-1)
            r7.<init>(r1, r0)
            throw r7
        Lc7:
            if (r5 > r3) goto Le3
            if (r3 > r4) goto Le3
            int r8 = r1 + 1
            int r10 = r7.length()
            if (r8 == r10) goto Ldd
            char r7 = r7.charAt(r8)
            boolean r7 = java.lang.Character.isSurrogatePair(r3, r7)
            if (r7 != 0) goto Le3
        Ldd:
            com.google.android.gms.internal.measurement.w4 r7 = new com.google.android.gms.internal.measurement.w4
            r7.<init>(r1, r0)
            throw r7
        Le3:
            java.lang.ArrayIndexOutOfBoundsException r7 = new java.lang.ArrayIndexOutOfBoundsException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r10 = "Failed writing "
            r8.<init>(r10)
            r8.append(r3)
            java.lang.String r10 = " at index "
            r8.append(r10)
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        Lff:
            return r9
    }

    public static /* synthetic */ int c(byte[] r6, int r7, int r8) {
            int r0 = r7 + (-1)
            r0 = r6[r0]
            int r8 = r8 - r7
            r1 = -1
            r2 = -12
            if (r8 == 0) goto L38
            r3 = -65
            r4 = 1
            if (r8 == r4) goto L2c
            r5 = 2
            if (r8 != r5) goto L26
            r8 = r6[r7]
            int r7 = r7 + r4
            r6 = r6[r7]
            if (r0 > r2) goto L25
            if (r8 > r3) goto L25
            if (r6 <= r3) goto L1e
            goto L25
        L1e:
            int r7 = r8 << 8
            r7 = r7 ^ r0
            int r6 = r6 << 16
            r6 = r6 ^ r7
            return r6
        L25:
            return r1
        L26:
            java.lang.AssertionError r6 = new java.lang.AssertionError
            r6.<init>()
            throw r6
        L2c:
            r6 = r6[r7]
            if (r0 > r2) goto L37
            if (r6 <= r3) goto L33
            goto L37
        L33:
            int r6 = r6 << 8
            r6 = r6 ^ r0
            return r6
        L37:
            return r1
        L38:
            if (r0 <= r2) goto L3b
            return r1
        L3b:
            return r0
    }

    public static boolean d(byte[] r8, int r9, int r10) {
            com.google.android.gms.internal.measurement.t4 r0 = com.google.android.gms.internal.measurement.C4689s4.f53878a
            r0.getClass()
        L5:
            if (r9 >= r10) goto Le
            r0 = r8[r9]
            if (r0 < 0) goto Le
            int r9 = r9 + 1
            goto L5
        Le:
            r0 = 0
            if (r9 < r10) goto L14
        L11:
            r2 = r0
            goto L7e
        L14:
            if (r9 < r10) goto L17
            goto L11
        L17:
            int r1 = r9 + 1
            r2 = r8[r9]
            if (r2 >= 0) goto L83
            r3 = -32
            r4 = -1
            r5 = -65
            if (r2 >= r3) goto L33
            if (r1 < r10) goto L27
            goto L7e
        L27:
            r3 = -62
            if (r2 < r3) goto L31
            int r9 = r9 + 2
            r1 = r8[r1]
            if (r1 <= r5) goto L14
        L31:
            r2 = r4
            goto L7e
        L33:
            r6 = -16
            if (r2 >= r6) goto L59
            int r6 = r10 + (-1)
            if (r1 < r6) goto L40
            int r2 = c(r8, r1, r10)
            goto L7e
        L40:
            int r6 = r9 + 2
            r1 = r8[r1]
            if (r1 > r5) goto L31
            r7 = -96
            if (r2 != r3) goto L4c
            if (r1 < r7) goto L31
        L4c:
            r3 = -19
            if (r2 != r3) goto L52
            if (r1 >= r7) goto L31
        L52:
            int r9 = r9 + 3
            r1 = r8[r6]
            if (r1 <= r5) goto L14
            goto L31
        L59:
            int r3 = r10 + (-2)
            if (r1 < r3) goto L62
            int r2 = c(r8, r1, r10)
            goto L7e
        L62:
            int r3 = r9 + 2
            r1 = r8[r1]
            if (r1 > r5) goto L31
            int r2 = r2 << 28
            int r1 = r1 + 112
            int r1 = r1 + r2
            int r1 = r1 >> 30
            if (r1 != 0) goto L31
            int r1 = r9 + 3
            r2 = r8[r3]
            if (r2 > r5) goto L31
            int r9 = r9 + 4
            r1 = r8[r1]
            if (r1 <= r5) goto L14
            goto L31
        L7e:
            if (r2 != 0) goto L82
            r8 = 1
            return r8
        L82:
            return r0
        L83:
            r9 = r1
            goto L14
    }
}
