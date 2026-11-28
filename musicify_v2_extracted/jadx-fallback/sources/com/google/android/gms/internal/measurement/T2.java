package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T2 {
    public static int a(int r3, byte[] r4, int r5, int r6, com.google.android.gms.internal.measurement.W2 r7) throws com.google.android.gms.internal.measurement.B3 {
            int r0 = r3 >>> 3
            java.lang.String r1 = "Protocol message contained an invalid tag (zero)."
            if (r0 == 0) goto L4d
            r0 = r3 & 7
            if (r0 == 0) goto L48
            r2 = 1
            if (r0 == r2) goto L45
            r2 = 2
            if (r0 == r2) goto L3d
            r2 = 3
            if (r0 == r2) goto L1f
            r3 = 5
            if (r0 != r3) goto L19
            int r5 = r5 + 4
            return r5
        L19:
            com.google.android.gms.internal.measurement.B3 r3 = new com.google.android.gms.internal.measurement.B3
            r3.<init>(r1)
            throw r3
        L1f:
            r3 = r3 & (-8)
            r3 = r3 | 4
            r0 = 0
        L24:
            if (r5 >= r6) goto L33
            int r5 = j(r4, r5, r7)
            int r0 = r7.f53630a
            if (r0 == r3) goto L33
            int r5 = a(r0, r4, r5, r6, r7)
            goto L24
        L33:
            if (r5 > r6) goto L38
            if (r0 != r3) goto L38
            return r5
        L38:
            com.google.android.gms.internal.measurement.B3 r3 = com.google.android.gms.internal.measurement.B3.c()
            throw r3
        L3d:
            int r3 = j(r4, r5, r7)
            int r4 = r7.f53630a
            int r3 = r3 + r4
            return r3
        L45:
            int r5 = r5 + 8
            return r5
        L48:
            int r3 = k(r4, r5, r7)
            return r3
        L4d:
            com.google.android.gms.internal.measurement.B3 r3 = new com.google.android.gms.internal.measurement.B3
            r3.<init>(r1)
            throw r3
    }

    public static int b(int r2, byte[] r3, int r4, int r5, com.google.android.gms.internal.measurement.C3<?> r6, com.google.android.gms.internal.measurement.W2 r7) {
            com.google.android.gms.internal.measurement.w3 r6 = (com.google.android.gms.internal.measurement.C4716w3) r6
            int r4 = j(r3, r4, r7)
            int r0 = r7.f53630a
            r6.f(r0)
        Lb:
            if (r4 >= r5) goto L1f
            int r0 = j(r3, r4, r7)
            int r1 = r7.f53630a
            if (r2 != r1) goto L1f
            int r4 = j(r3, r0, r7)
            int r0 = r7.f53630a
            r6.f(r0)
            goto Lb
        L1f:
            return r4
    }

    public static int c(int r9, byte[] r10, int r11, int r12, com.google.android.gms.internal.measurement.C4662o4 r13, com.google.android.gms.internal.measurement.W2 r14) throws com.google.android.gms.internal.measurement.B3 {
            int r0 = r9 >>> 3
            java.lang.String r1 = "Protocol message contained an invalid tag (zero)."
            if (r0 == 0) goto Lb6
            r0 = r9 & 7
            if (r0 == 0) goto La6
            r2 = 1
            if (r0 == r2) goto L97
            r3 = 2
            if (r0 == r3) goto L6e
            r3 = 3
            if (r0 == r3) goto L2a
            r12 = 5
            if (r0 != r12) goto L24
            int r10 = i(r11, r10)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r13.c(r9, r10)
            int r11 = r11 + 4
            return r11
        L24:
            com.google.android.gms.internal.measurement.B3 r9 = new com.google.android.gms.internal.measurement.B3
            r9.<init>(r1)
            throw r9
        L2a:
            com.google.android.gms.internal.measurement.o4 r7 = new com.google.android.gms.internal.measurement.o4
            r7.<init>()
            r0 = r9 & (-8)
            r0 = r0 | 4
            int r1 = r14.f53634e
            int r1 = r1 + r2
            r14.f53634e = r1
            r3 = 100
            if (r1 >= r3) goto L66
            r1 = 0
        L3d:
            if (r11 >= r12) goto L52
            int r5 = j(r10, r11, r14)
            int r3 = r14.f53630a
            if (r3 == r0) goto L50
            r4 = r10
            r6 = r12
            r8 = r14
            int r11 = c(r3, r4, r5, r6, r7, r8)
            r1 = r3
            goto L3d
        L50:
            r1 = r3
            r11 = r5
        L52:
            r6 = r12
            r8 = r14
            int r10 = r8.f53634e
            int r10 = r10 - r2
            r8.f53634e = r10
            if (r11 > r6) goto L61
            if (r1 != r0) goto L61
            r13.c(r9, r7)
            return r11
        L61:
            com.google.android.gms.internal.measurement.B3 r9 = com.google.android.gms.internal.measurement.B3.c()
            throw r9
        L66:
            com.google.android.gms.internal.measurement.B3 r9 = new com.google.android.gms.internal.measurement.B3
            java.lang.String r10 = "Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit."
            r9.<init>(r10)
            throw r9
        L6e:
            r4 = r10
            r8 = r14
            int r10 = j(r4, r11, r8)
            int r11 = r8.f53630a
            if (r11 < 0) goto L92
            int r12 = r4.length
            int r12 = r12 - r10
            if (r11 > r12) goto L8d
            if (r11 != 0) goto L84
            com.google.android.gms.internal.measurement.c3 r12 = com.google.android.gms.internal.measurement.X2.f53652b
            r13.c(r9, r12)
            goto L8b
        L84:
            com.google.android.gms.internal.measurement.c3 r12 = com.google.android.gms.internal.measurement.X2.g(r4, r10, r11)
            r13.c(r9, r12)
        L8b:
            int r10 = r10 + r11
            return r10
        L8d:
            com.google.android.gms.internal.measurement.B3 r9 = com.google.android.gms.internal.measurement.B3.d()
            throw r9
        L92:
            com.google.android.gms.internal.measurement.B3 r9 = com.google.android.gms.internal.measurement.B3.b()
            throw r9
        L97:
            r4 = r10
            long r0 = l(r11, r4)
            java.lang.Long r10 = java.lang.Long.valueOf(r0)
            r13.c(r9, r10)
            int r11 = r11 + 8
            return r11
        La6:
            r4 = r10
            r8 = r14
            int r10 = k(r4, r11, r8)
            long r11 = r8.f53631b
            java.lang.Long r11 = java.lang.Long.valueOf(r11)
            r13.c(r9, r11)
            return r10
        Lb6:
            com.google.android.gms.internal.measurement.B3 r9 = new com.google.android.gms.internal.measurement.B3
            r9.<init>(r1)
            throw r9
    }

    public static int d(int r2, byte[] r3, int r4, com.google.android.gms.internal.measurement.W2 r5) {
            r2 = r2 & 127(0x7f, float:1.78E-43)
            int r0 = r4 + 1
            r1 = r3[r4]
            if (r1 < 0) goto Le
            int r3 = r1 << 7
            r2 = r2 | r3
            r5.f53630a = r2
            return r0
        Le:
            r1 = r1 & 127(0x7f, float:1.78E-43)
            int r1 = r1 << 7
            r2 = r2 | r1
            int r1 = r4 + 2
            r0 = r3[r0]
            if (r0 < 0) goto L1f
            int r3 = r0 << 14
            r2 = r2 | r3
            r5.f53630a = r2
            return r1
        L1f:
            r0 = r0 & 127(0x7f, float:1.78E-43)
            int r0 = r0 << 14
            r2 = r2 | r0
            int r0 = r4 + 3
            r1 = r3[r1]
            if (r1 < 0) goto L30
            int r3 = r1 << 21
            r2 = r2 | r3
            r5.f53630a = r2
            return r0
        L30:
            r1 = r1 & 127(0x7f, float:1.78E-43)
            int r1 = r1 << 21
            r2 = r2 | r1
            int r4 = r4 + 4
            r0 = r3[r0]
            if (r0 < 0) goto L41
            int r3 = r0 << 28
            r2 = r2 | r3
            r5.f53630a = r2
            return r4
        L41:
            r0 = r0 & 127(0x7f, float:1.78E-43)
            int r0 = r0 << 28
            r2 = r2 | r0
        L46:
            int r0 = r4 + 1
            r4 = r3[r4]
            if (r4 < 0) goto L4f
            r5.f53630a = r2
            return r0
        L4f:
            r4 = r0
            goto L46
    }

    public static <T> int e(java.lang.Object r3, com.google.android.gms.internal.measurement.InterfaceC4599f4<T> r4, byte[] r5, int r6, int r7, int r8, com.google.android.gms.internal.measurement.W2 r9) throws java.io.IOException {
            com.google.android.gms.internal.measurement.W3 r4 = (com.google.android.gms.internal.measurement.W3) r4
            int r0 = r9.f53634e
            int r0 = r0 + 1
            r9.f53634e = r0
            r1 = 100
            if (r0 >= r1) goto L1c
            r2 = r4
            r4 = r3
            r3 = r2
            int r3 = r3.k(r4, r5, r6, r7, r8, r9)
            int r5 = r9.f53634e
            int r5 = r5 + (-1)
            r9.f53634e = r5
            r9.f53632c = r4
            return r3
        L1c:
            com.google.android.gms.internal.measurement.B3 r3 = new com.google.android.gms.internal.measurement.B3
            java.lang.String r4 = "Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit."
            r3.<init>(r4)
            throw r3
    }

    public static <T> int f(java.lang.Object r6, com.google.android.gms.internal.measurement.InterfaceC4599f4<T> r7, byte[] r8, int r9, int r10, com.google.android.gms.internal.measurement.W2 r11) throws java.io.IOException {
            int r0 = r9 + 1
            r9 = r8[r9]
            if (r9 >= 0) goto Lc
            int r0 = d(r9, r8, r0, r11)
            int r9 = r11.f53630a
        Lc:
            r3 = r0
            if (r9 < 0) goto L36
            int r10 = r10 - r3
            if (r9 > r10) goto L36
            int r10 = r11.f53634e
            int r10 = r10 + 1
            r11.f53634e = r10
            r0 = 100
            if (r10 >= r0) goto L2e
            int r4 = r3 + r9
            r1 = r6
            r0 = r7
            r2 = r8
            r5 = r11
            r0.g(r1, r2, r3, r4, r5)
            int r6 = r5.f53634e
            int r6 = r6 + (-1)
            r5.f53634e = r6
            r5.f53632c = r1
            return r4
        L2e:
            com.google.android.gms.internal.measurement.B3 r6 = new com.google.android.gms.internal.measurement.B3
            java.lang.String r7 = "Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit."
            r6.<init>(r7)
            throw r6
        L36:
            com.google.android.gms.internal.measurement.B3 r6 = com.google.android.gms.internal.measurement.B3.d()
            throw r6
    }

    public static int g(byte[] r2, int r3, com.google.android.gms.internal.measurement.W2 r4) throws com.google.android.gms.internal.measurement.B3 {
            int r3 = j(r2, r3, r4)
            int r0 = r4.f53630a
            if (r0 < 0) goto L20
            int r1 = r2.length
            int r1 = r1 - r3
            if (r0 > r1) goto L1b
            if (r0 != 0) goto L13
            com.google.android.gms.internal.measurement.c3 r2 = com.google.android.gms.internal.measurement.X2.f53652b
            r4.f53632c = r2
            return r3
        L13:
            com.google.android.gms.internal.measurement.c3 r2 = com.google.android.gms.internal.measurement.X2.g(r2, r3, r0)
            r4.f53632c = r2
            int r3 = r3 + r0
            return r3
        L1b:
            com.google.android.gms.internal.measurement.B3 r2 = com.google.android.gms.internal.measurement.B3.d()
            throw r2
        L20:
            com.google.android.gms.internal.measurement.B3 r2 = com.google.android.gms.internal.measurement.B3.b()
            throw r2
    }

    public static int h(com.google.android.gms.internal.measurement.InterfaceC4599f4<?> r7, int r8, byte[] r9, int r10, int r11, com.google.android.gms.internal.measurement.C3<?> r12, com.google.android.gms.internal.measurement.W2 r13) throws java.io.IOException {
            com.google.android.gms.internal.measurement.t3 r0 = r7.a()
            r1 = r7
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r13
            int r7 = f(r0, r1, r2, r3, r4, r5)
            r1.c(r0)
            r5.f53632c = r0
            r12.add(r0)
        L15:
            if (r7 >= r4) goto L39
            r6 = r5
            r5 = r4
            int r4 = j(r2, r7, r6)
            int r9 = r6.f53630a
            if (r8 != r9) goto L39
            r3 = r2
            r2 = r1
            com.google.android.gms.internal.measurement.t3 r1 = r2.a()
            int r7 = f(r1, r2, r3, r4, r5, r6)
            r9 = r1
            r1 = r2
            r2 = r3
            r4 = r5
            r5 = r6
            r1.c(r9)
            r5.f53632c = r9
            r12.add(r9)
            goto L15
        L39:
            return r7
    }

    public static int i(int r2, byte[] r3) {
            r0 = r3[r2]
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r1 = r2 + 1
            r1 = r3[r1]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 8
            r0 = r0 | r1
            int r1 = r2 + 2
            r1 = r3[r1]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 16
            r0 = r0 | r1
            int r2 = r2 + 3
            r2 = r3[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 24
            r2 = r2 | r0
            return r2
    }

    public static int j(byte[] r1, int r2, com.google.android.gms.internal.measurement.W2 r3) {
            int r0 = r2 + 1
            r2 = r1[r2]
            if (r2 < 0) goto L9
            r3.f53630a = r2
            return r0
        L9:
            int r1 = d(r2, r1, r0, r3)
            return r1
    }

    public static int k(byte[] r9, int r10, com.google.android.gms.internal.measurement.W2 r11) {
            int r0 = r10 + 1
            r1 = r9[r10]
            long r1 = (long) r1
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 < 0) goto Le
            r11.f53631b = r1
            return r0
        Le:
            r3 = 127(0x7f, double:6.27E-322)
            long r1 = r1 & r3
            int r10 = r10 + 2
            r0 = r9[r0]
            r3 = r0 & 127(0x7f, float:1.78E-43)
            long r3 = (long) r3
            r5 = 7
            long r3 = r3 << r5
            long r1 = r1 | r3
            r3 = r5
        L1c:
            if (r0 >= 0) goto L2c
            int r0 = r10 + 1
            r10 = r9[r10]
            int r3 = r3 + r5
            r4 = r10 & 127(0x7f, float:1.78E-43)
            long r6 = (long) r4
            long r6 = r6 << r3
            long r1 = r1 | r6
            r8 = r0
            r0 = r10
            r10 = r8
            goto L1c
        L2c:
            r11.f53631b = r1
            return r10
    }

    public static long l(int r7, byte[] r8) {
            r0 = r8[r7]
            long r0 = (long) r0
            r2 = 255(0xff, double:1.26E-321)
            long r0 = r0 & r2
            int r4 = r7 + 1
            r4 = r8[r4]
            long r4 = (long) r4
            long r4 = r4 & r2
            r6 = 8
            long r4 = r4 << r6
            long r0 = r0 | r4
            int r4 = r7 + 2
            r4 = r8[r4]
            long r4 = (long) r4
            long r4 = r4 & r2
            r6 = 16
            long r4 = r4 << r6
            long r0 = r0 | r4
            int r4 = r7 + 3
            r4 = r8[r4]
            long r4 = (long) r4
            long r4 = r4 & r2
            r6 = 24
            long r4 = r4 << r6
            long r0 = r0 | r4
            int r4 = r7 + 4
            r4 = r8[r4]
            long r4 = (long) r4
            long r4 = r4 & r2
            r6 = 32
            long r4 = r4 << r6
            long r0 = r0 | r4
            int r4 = r7 + 5
            r4 = r8[r4]
            long r4 = (long) r4
            long r4 = r4 & r2
            r6 = 40
            long r4 = r4 << r6
            long r0 = r0 | r4
            int r4 = r7 + 6
            r4 = r8[r4]
            long r4 = (long) r4
            long r4 = r4 & r2
            r6 = 48
            long r4 = r4 << r6
            long r0 = r0 | r4
            int r7 = r7 + 7
            r7 = r8[r7]
            long r7 = (long) r7
            long r7 = r7 & r2
            r2 = 56
            long r7 = r7 << r2
            long r7 = r7 | r0
            return r7
    }
}
