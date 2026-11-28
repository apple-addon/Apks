package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O0 {
    public static int a(byte[] r2, int r3, com.google.android.gms.internal.play_billing.N0 r4) throws com.google.android.gms.internal.play_billing.B1 {
            int r3 = g(r2, r3, r4)
            int r0 = r4.f53980a
            if (r0 < 0) goto L23
            int r1 = r2.length
            int r1 = r1 - r3
            if (r0 > r1) goto L1b
            if (r0 != 0) goto L13
            com.google.android.gms.internal.play_billing.T0 r2 = com.google.android.gms.internal.play_billing.U0.f54039b
            r4.f53982c = r2
            return r3
        L13:
            com.google.android.gms.internal.play_billing.T0 r2 = com.google.android.gms.internal.play_billing.U0.u(r2, r3, r0)
            r4.f53982c = r2
            int r3 = r3 + r0
            return r3
        L1b:
            com.google.android.gms.internal.play_billing.B1 r2 = new com.google.android.gms.internal.play_billing.B1
            java.lang.String r3 = "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."
            r2.<init>(r3)
            throw r2
        L23:
            com.google.android.gms.internal.play_billing.B1 r2 = new com.google.android.gms.internal.play_billing.B1
            java.lang.String r3 = "CodedInputStream encountered an embedded string or message which claimed to have negative size."
            r2.<init>(r3)
            throw r2
    }

    public static int b(int r3, byte[] r4) {
            r0 = r4[r3]
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r1 = r3 + 1
            r1 = r4[r1]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r2 = r3 + 2
            r2 = r4[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r3 = r3 + 3
            r3 = r4[r3]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r4 = r1 << 8
            r4 = r4 | r0
            int r0 = r2 << 16
            r4 = r4 | r0
            int r3 = r3 << 24
            r3 = r3 | r4
            return r3
    }

    public static int c(com.google.android.gms.internal.play_billing.T1 r7, int r8, byte[] r9, int r10, int r11, com.google.android.gms.internal.play_billing.InterfaceC4821u1 r12, com.google.android.gms.internal.play_billing.N0 r13) throws java.io.IOException {
            com.google.android.gms.internal.play_billing.p1 r0 = r7.d()
            r1 = r7
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r13
            int r7 = l(r0, r1, r2, r3, r4, r5)
            r1.a(r0)
            r5.f53982c = r0
            r12.add(r0)
        L15:
            if (r7 >= r4) goto L3a
            r6 = r5
            r5 = r4
            int r4 = g(r2, r7, r6)
            int r9 = r6.f53980a
            if (r8 == r9) goto L22
            goto L3a
        L22:
            r3 = r2
            r2 = r1
            com.google.android.gms.internal.play_billing.p1 r1 = r2.d()
            int r7 = l(r1, r2, r3, r4, r5, r6)
            r9 = r1
            r1 = r2
            r2 = r3
            r4 = r5
            r5 = r6
            r1.a(r9)
            r5.f53982c = r9
            r12.add(r9)
            goto L15
        L3a:
            return r7
    }

    public static int d(byte[] r3, int r4, com.google.android.gms.internal.play_billing.InterfaceC4821u1 r5, com.google.android.gms.internal.play_billing.N0 r6) throws java.io.IOException {
            com.google.android.gms.internal.play_billing.q1 r5 = (com.google.android.gms.internal.play_billing.C4806q1) r5
            int r4 = g(r3, r4, r6)
            int r0 = r6.f53980a
            if (r0 < 0) goto L2c
            int r1 = r3.length
            int r1 = r1 - r4
            java.lang.String r2 = "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."
            if (r0 > r1) goto L26
            int r0 = r0 + r4
        L11:
            if (r4 >= r0) goto L1d
            int r4 = g(r3, r4, r6)
            int r1 = r6.f53980a
            r5.f(r1)
            goto L11
        L1d:
            if (r4 != r0) goto L20
            return r4
        L20:
            com.google.android.gms.internal.play_billing.B1 r3 = new com.google.android.gms.internal.play_billing.B1
            r3.<init>(r2)
            throw r3
        L26:
            com.google.android.gms.internal.play_billing.B1 r3 = new com.google.android.gms.internal.play_billing.B1
            r3.<init>(r2)
            throw r3
        L2c:
            com.google.android.gms.internal.play_billing.B1 r3 = new com.google.android.gms.internal.play_billing.B1
            java.lang.String r4 = "CodedInputStream encountered an embedded string or message which claimed to have negative size."
            r3.<init>(r4)
            throw r3
    }

    public static int e(byte[] r11, int r12, com.google.android.gms.internal.play_billing.N0 r13) throws com.google.android.gms.internal.play_billing.B1 {
            int r12 = g(r11, r12, r13)
            int r0 = r13.f53980a
            if (r0 < 0) goto L14b
            if (r0 != 0) goto Lf
            java.lang.String r11 = ""
            r13.f53982c = r11
            return r12
        Lf:
            int r1 = com.google.android.gms.internal.play_billing.C4799o2.f54154a
            int r1 = r11.length
            int r2 = r1 - r12
            r3 = r12 | r0
            int r2 = r2 - r0
            r2 = r2 | r3
            if (r2 < 0) goto L12f
            int r1 = r12 + r0
            char[] r0 = new char[r0]
            r2 = 0
            r3 = r2
        L20:
            if (r12 >= r1) goto L2f
            r4 = r11[r12]
            if (r4 < 0) goto L2f
            int r12 = r12 + 1
            int r5 = r3 + 1
            char r4 = (char) r4
            r0[r3] = r4
            r3 = r5
            goto L20
        L2f:
            if (r12 >= r1) goto L127
            int r4 = r12 + 1
            r5 = r11[r12]
            if (r5 < 0) goto L4d
            int r12 = r3 + 1
            char r5 = (char) r5
            r0[r3] = r5
            r3 = r12
            r12 = r4
        L3e:
            if (r12 >= r1) goto L2f
            r4 = r11[r12]
            if (r4 < 0) goto L2f
            int r12 = r12 + 1
            int r5 = r3 + 1
            char r4 = (char) r4
            r0[r3] = r4
            r3 = r5
            goto L3e
        L4d:
            r6 = -32
            java.lang.String r7 = "Protocol message had invalid UTF-8."
            if (r5 >= r6) goto L7d
            if (r4 >= r1) goto L77
            int r6 = r3 + 1
            int r12 = r12 + 2
            r4 = r11[r4]
            r8 = -62
            if (r5 < r8) goto L71
            boolean r8 = R6.b.n(r4)
            if (r8 != 0) goto L71
            r5 = r5 & 31
            int r5 = r5 << 6
            r4 = r4 & 63
            r4 = r4 | r5
            char r4 = (char) r4
            r0[r3] = r4
            r3 = r6
            goto L2f
        L71:
            com.google.android.gms.internal.play_billing.B1 r11 = new com.google.android.gms.internal.play_billing.B1
            r11.<init>(r7)
            throw r11
        L77:
            com.google.android.gms.internal.play_billing.B1 r11 = new com.google.android.gms.internal.play_billing.B1
            r11.<init>(r7)
            throw r11
        L7d:
            r8 = -16
            if (r5 >= r8) goto Lc7
            int r8 = r1 + (-1)
            if (r4 >= r8) goto Lc1
            int r8 = r3 + 1
            int r9 = r12 + 2
            r4 = r11[r4]
            int r12 = r12 + 3
            r9 = r11[r9]
            boolean r10 = R6.b.n(r4)
            if (r10 != 0) goto Lbb
            r10 = -96
            if (r5 != r6) goto L9c
            if (r4 < r10) goto Lbb
            r5 = r6
        L9c:
            r6 = -19
            if (r5 != r6) goto La3
            if (r4 >= r10) goto Lbb
            r5 = r6
        La3:
            boolean r6 = R6.b.n(r9)
            if (r6 != 0) goto Lbb
            r5 = r5 & 15
            r4 = r4 & 63
            r6 = r9 & 63
            int r5 = r5 << 12
            int r4 = r4 << 6
            r4 = r4 | r5
            r4 = r4 | r6
            char r4 = (char) r4
            r0[r3] = r4
            r3 = r8
            goto L2f
        Lbb:
            com.google.android.gms.internal.play_billing.B1 r11 = new com.google.android.gms.internal.play_billing.B1
            r11.<init>(r7)
            throw r11
        Lc1:
            com.google.android.gms.internal.play_billing.B1 r11 = new com.google.android.gms.internal.play_billing.B1
            r11.<init>(r7)
            throw r11
        Lc7:
            int r6 = r1 + (-2)
            if (r4 >= r6) goto L121
            int r6 = r12 + 2
            r4 = r11[r4]
            int r8 = r12 + 3
            r6 = r11[r6]
            int r12 = r12 + 4
            r8 = r11[r8]
            boolean r9 = R6.b.n(r4)
            if (r9 != 0) goto L11b
            int r9 = r5 << 28
            int r10 = r4 + 112
            int r10 = r10 + r9
            int r9 = r10 >> 30
            if (r9 != 0) goto L11b
            boolean r9 = R6.b.n(r6)
            if (r9 != 0) goto L11b
            boolean r9 = R6.b.n(r8)
            if (r9 != 0) goto L11b
            r5 = r5 & 7
            r4 = r4 & 63
            r6 = r6 & 63
            r7 = r8 & 63
            int r5 = r5 << 18
            int r4 = r4 << 12
            r4 = r4 | r5
            int r5 = r6 << 6
            r4 = r4 | r5
            r4 = r4 | r7
            int r5 = r4 >>> 10
            r6 = 55232(0xd7c0, float:7.7397E-41)
            int r5 = r5 + r6
            char r5 = (char) r5
            r0[r3] = r5
            int r5 = r3 + 1
            r4 = r4 & 1023(0x3ff, float:1.434E-42)
            r6 = 56320(0xdc00, float:7.8921E-41)
            int r4 = r4 + r6
            char r4 = (char) r4
            r0[r5] = r4
            int r3 = r3 + 2
            goto L2f
        L11b:
            com.google.android.gms.internal.play_billing.B1 r11 = new com.google.android.gms.internal.play_billing.B1
            r11.<init>(r7)
            throw r11
        L121:
            com.google.android.gms.internal.play_billing.B1 r11 = new com.google.android.gms.internal.play_billing.B1
            r11.<init>(r7)
            throw r11
        L127:
            java.lang.String r11 = new java.lang.String
            r11.<init>(r0, r2, r3)
            r13.f53982c = r11
            return r1
        L12f:
            java.lang.ArrayIndexOutOfBoundsException r11 = new java.lang.ArrayIndexOutOfBoundsException
            java.lang.Integer r13 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r12 = new java.lang.Object[]{r13, r12, r0}
            java.lang.String r13 = "buffer length=%d, index=%d, size=%d"
            java.lang.String r12 = java.lang.String.format(r13, r12)
            r11.<init>(r12)
            throw r11
        L14b:
            com.google.android.gms.internal.play_billing.B1 r11 = new com.google.android.gms.internal.play_billing.B1
            java.lang.String r12 = "CodedInputStream encountered an embedded string or message which claimed to have negative size."
            r11.<init>(r12)
            throw r11
    }

    public static int f(int r9, byte[] r10, int r11, int r12, com.google.android.gms.internal.play_billing.C4763f2 r13, com.google.android.gms.internal.play_billing.N0 r14) throws com.google.android.gms.internal.play_billing.B1 {
            int r0 = r9 >>> 3
            java.lang.String r1 = "Protocol message contained an invalid tag (zero)."
            if (r0 == 0) goto Lb7
            r0 = r9 & 7
            if (r0 == 0) goto La7
            r2 = 1
            if (r0 == r2) goto L98
            r3 = 2
            if (r0 == r3) goto L69
            r3 = 3
            if (r0 == r3) goto L2a
            r12 = 5
            if (r0 != r12) goto L24
            int r10 = b(r11, r10)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r13.c(r9, r10)
            int r11 = r11 + 4
            return r11
        L24:
            com.google.android.gms.internal.play_billing.B1 r9 = new com.google.android.gms.internal.play_billing.B1
            r9.<init>(r1)
            throw r9
        L2a:
            r0 = r9 & (-8)
            r0 = r0 | 4
            com.google.android.gms.internal.play_billing.f2 r7 = com.google.android.gms.internal.play_billing.C4763f2.b()
            int r1 = r14.f53984e
            int r1 = r1 + r2
            r14.f53984e = r1
            o(r1)
            r1 = 0
        L3b:
            if (r11 >= r12) goto L47
            int r5 = g(r10, r11, r14)
            int r3 = r14.f53980a
            if (r3 != r0) goto L4a
            r1 = r3
            r11 = r5
        L47:
            r6 = r12
            r8 = r14
            goto L53
        L4a:
            r4 = r10
            r6 = r12
            r8 = r14
            int r11 = f(r3, r4, r5, r6, r7, r8)
            r1 = r3
            goto L3b
        L53:
            int r10 = r8.f53984e
            int r10 = r10 + (-1)
            r8.f53984e = r10
            if (r11 > r6) goto L61
            if (r1 != r0) goto L61
            r13.c(r9, r7)
            return r11
        L61:
            com.google.android.gms.internal.play_billing.B1 r9 = new com.google.android.gms.internal.play_billing.B1
            java.lang.String r10 = "Failed to parse the message."
            r9.<init>(r10)
            throw r9
        L69:
            r4 = r10
            r8 = r14
            int r10 = g(r4, r11, r8)
            int r11 = r8.f53980a
            if (r11 < 0) goto L90
            int r12 = r4.length
            int r12 = r12 - r10
            if (r11 > r12) goto L88
            if (r11 != 0) goto L7f
            com.google.android.gms.internal.play_billing.T0 r12 = com.google.android.gms.internal.play_billing.U0.f54039b
            r13.c(r9, r12)
            goto L86
        L7f:
            com.google.android.gms.internal.play_billing.T0 r12 = com.google.android.gms.internal.play_billing.U0.u(r4, r10, r11)
            r13.c(r9, r12)
        L86:
            int r10 = r10 + r11
            return r10
        L88:
            com.google.android.gms.internal.play_billing.B1 r9 = new com.google.android.gms.internal.play_billing.B1
            java.lang.String r10 = "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."
            r9.<init>(r10)
            throw r9
        L90:
            com.google.android.gms.internal.play_billing.B1 r9 = new com.google.android.gms.internal.play_billing.B1
            java.lang.String r10 = "CodedInputStream encountered an embedded string or message which claimed to have negative size."
            r9.<init>(r10)
            throw r9
        L98:
            r4 = r10
            long r0 = n(r11, r4)
            java.lang.Long r10 = java.lang.Long.valueOf(r0)
            r13.c(r9, r10)
            int r11 = r11 + 8
            return r11
        La7:
            r4 = r10
            r8 = r14
            int r10 = j(r4, r11, r8)
            long r11 = r8.f53981b
            java.lang.Long r11 = java.lang.Long.valueOf(r11)
            r13.c(r9, r11)
            return r10
        Lb7:
            com.google.android.gms.internal.play_billing.B1 r9 = new com.google.android.gms.internal.play_billing.B1
            r9.<init>(r1)
            throw r9
    }

    public static int g(byte[] r1, int r2, com.google.android.gms.internal.play_billing.N0 r3) {
            int r0 = r2 + 1
            r2 = r1[r2]
            if (r2 < 0) goto L9
            r3.f53980a = r2
            return r0
        L9:
            int r1 = h(r2, r1, r0, r3)
            return r1
    }

    public static int h(int r2, byte[] r3, int r4, com.google.android.gms.internal.play_billing.N0 r5) {
            r0 = r3[r4]
            int r1 = r4 + 1
            r2 = r2 & 127(0x7f, float:1.78E-43)
            if (r0 < 0) goto Le
            int r3 = r0 << 7
            r2 = r2 | r3
            r5.f53980a = r2
            return r1
        Le:
            r0 = r0 & 127(0x7f, float:1.78E-43)
            int r0 = r0 << 7
            r2 = r2 | r0
            int r0 = r4 + 2
            r1 = r3[r1]
            if (r1 < 0) goto L1f
            int r3 = r1 << 14
            r2 = r2 | r3
            r5.f53980a = r2
            return r0
        L1f:
            r1 = r1 & 127(0x7f, float:1.78E-43)
            int r1 = r1 << 14
            r2 = r2 | r1
            int r1 = r4 + 3
            r0 = r3[r0]
            if (r0 < 0) goto L30
            int r3 = r0 << 21
            r2 = r2 | r3
            r5.f53980a = r2
            return r1
        L30:
            r0 = r0 & 127(0x7f, float:1.78E-43)
            int r0 = r0 << 21
            r2 = r2 | r0
            int r4 = r4 + 4
            r0 = r3[r1]
            if (r0 < 0) goto L41
            int r3 = r0 << 28
            r2 = r2 | r3
            r5.f53980a = r2
            return r4
        L41:
            r0 = r0 & 127(0x7f, float:1.78E-43)
            int r0 = r0 << 28
            r2 = r2 | r0
        L46:
            int r0 = r4 + 1
            r4 = r3[r4]
            if (r4 >= 0) goto L4e
            r4 = r0
            goto L46
        L4e:
            r5.f53980a = r2
            return r0
    }

    public static int i(int r2, byte[] r3, int r4, int r5, com.google.android.gms.internal.play_billing.InterfaceC4821u1 r6, com.google.android.gms.internal.play_billing.N0 r7) {
            com.google.android.gms.internal.play_billing.q1 r6 = (com.google.android.gms.internal.play_billing.C4806q1) r6
            int r4 = g(r3, r4, r7)
            int r0 = r7.f53980a
            r6.f(r0)
        Lb:
            if (r4 >= r5) goto L20
            int r0 = g(r3, r4, r7)
            int r1 = r7.f53980a
            if (r2 == r1) goto L16
            goto L20
        L16:
            int r4 = g(r3, r0, r7)
            int r0 = r7.f53980a
            r6.f(r0)
            goto Lb
        L20:
            return r4
    }

    public static int j(byte[] r9, int r10, com.google.android.gms.internal.play_billing.N0 r11) {
            r0 = r9[r10]
            long r0 = (long) r0
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            int r3 = r10 + 1
            if (r2 < 0) goto Le
            r11.f53981b = r0
            return r3
        Le:
            int r10 = r10 + 2
            r2 = r9[r3]
            r3 = r2 & 127(0x7f, float:1.78E-43)
            r4 = 127(0x7f, double:6.27E-322)
            long r0 = r0 & r4
            long r3 = (long) r3
            r5 = 7
            long r3 = r3 << r5
            long r0 = r0 | r3
            r3 = r5
        L1c:
            if (r2 >= 0) goto L2c
            int r2 = r10 + 1
            r10 = r9[r10]
            int r3 = r3 + r5
            r4 = r10 & 127(0x7f, float:1.78E-43)
            long r6 = (long) r4
            long r6 = r6 << r3
            long r0 = r0 | r6
            r8 = r2
            r2 = r10
            r10 = r8
            goto L1c
        L2c:
            r11.f53981b = r0
            return r10
    }

    public static int k(java.lang.Object r2, com.google.android.gms.internal.play_billing.T1 r3, byte[] r4, int r5, int r6, int r7, com.google.android.gms.internal.play_billing.N0 r8) throws java.io.IOException {
            com.google.android.gms.internal.play_billing.O1 r3 = (com.google.android.gms.internal.play_billing.O1) r3
            int r0 = r8.f53984e
            int r0 = r0 + 1
            r8.f53984e = r0
            o(r0)
            r1 = r3
            r3 = r2
            r2 = r1
            int r2 = r2.u(r3, r4, r5, r6, r7, r8)
            int r4 = r8.f53984e
            int r4 = r4 + (-1)
            r8.f53984e = r4
            r8.f53982c = r3
            return r2
    }

    public static int l(java.lang.Object r6, com.google.android.gms.internal.play_billing.T1 r7, byte[] r8, int r9, int r10, com.google.android.gms.internal.play_billing.N0 r11) throws java.io.IOException {
            int r0 = r9 + 1
            r9 = r8[r9]
            if (r9 >= 0) goto Lc
            int r0 = h(r9, r8, r0, r11)
            int r9 = r11.f53980a
        Lc:
            r3 = r0
            if (r9 < 0) goto L2d
            int r10 = r10 - r3
            if (r9 > r10) goto L2d
            int r10 = r11.f53984e
            int r10 = r10 + 1
            r11.f53984e = r10
            o(r10)
            int r4 = r3 + r9
            r1 = r6
            r0 = r7
            r2 = r8
            r5 = r11
            r0.i(r1, r2, r3, r4, r5)
            int r6 = r5.f53984e
            int r6 = r6 + (-1)
            r5.f53984e = r6
            r5.f53982c = r1
            return r4
        L2d:
            com.google.android.gms.internal.play_billing.B1 r6 = new com.google.android.gms.internal.play_billing.B1
            java.lang.String r7 = "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."
            r6.<init>(r7)
            throw r6
    }

    public static int m(int r4, byte[] r5, int r6, int r7, com.google.android.gms.internal.play_billing.N0 r8) throws com.google.android.gms.internal.play_billing.B1 {
            int r0 = r4 >>> 3
            java.lang.String r1 = "Protocol message contained an invalid tag (zero)."
            if (r0 == 0) goto L5f
            r0 = r4 & 7
            if (r0 == 0) goto L5a
            r2 = 1
            if (r0 == r2) goto L57
            r3 = 2
            if (r0 == r3) goto L4f
            r3 = 3
            if (r0 == r3) goto L1f
            r4 = 5
            if (r0 != r4) goto L19
            int r6 = r6 + 4
            return r6
        L19:
            com.google.android.gms.internal.play_billing.B1 r4 = new com.google.android.gms.internal.play_billing.B1
            r4.<init>(r1)
            throw r4
        L1f:
            r4 = r4 & (-8)
            r4 = r4 | 4
            int r0 = r8.f53984e
            int r0 = r0 + r2
            r8.f53984e = r0
            o(r0)
            r0 = 0
        L2c:
            if (r6 >= r7) goto L3c
            int r6 = g(r5, r6, r8)
            int r0 = r8.f53980a
            if (r0 != r4) goto L37
            goto L3c
        L37:
            int r6 = m(r0, r5, r6, r7, r8)
            goto L2c
        L3c:
            int r5 = r8.f53984e
            int r5 = r5 + (-1)
            r8.f53984e = r5
            if (r6 > r7) goto L47
            if (r0 != r4) goto L47
            return r6
        L47:
            com.google.android.gms.internal.play_billing.B1 r4 = new com.google.android.gms.internal.play_billing.B1
            java.lang.String r5 = "Failed to parse the message."
            r4.<init>(r5)
            throw r4
        L4f:
            int r4 = g(r5, r6, r8)
            int r5 = r8.f53980a
            int r4 = r4 + r5
            return r4
        L57:
            int r6 = r6 + 8
            return r6
        L5a:
            int r4 = j(r5, r6, r8)
            return r4
        L5f:
            com.google.android.gms.internal.play_billing.B1 r4 = new com.google.android.gms.internal.play_billing.B1
            r4.<init>(r1)
            throw r4
    }

    public static long n(int r18, byte[] r19) {
            r0 = r19[r18]
            long r0 = (long) r0
            int r2 = r18 + 1
            r2 = r19[r2]
            long r2 = (long) r2
            int r4 = r18 + 2
            r4 = r19[r4]
            long r4 = (long) r4
            int r6 = r18 + 3
            r6 = r19[r6]
            long r6 = (long) r6
            int r8 = r18 + 4
            r8 = r19[r8]
            long r8 = (long) r8
            int r10 = r18 + 5
            r10 = r19[r10]
            long r10 = (long) r10
            int r12 = r18 + 6
            r12 = r19[r12]
            long r12 = (long) r12
            int r14 = r18 + 7
            r14 = r19[r14]
            long r14 = (long) r14
            r16 = 255(0xff, double:1.26E-321)
            long r2 = r2 & r16
            long r4 = r4 & r16
            long r6 = r6 & r16
            long r8 = r8 & r16
            long r10 = r10 & r16
            long r12 = r12 & r16
            long r14 = r14 & r16
            long r0 = r0 & r16
            r16 = 8
            long r2 = r2 << r16
            long r0 = r0 | r2
            r2 = 16
            long r2 = r4 << r2
            long r0 = r0 | r2
            r2 = 24
            long r2 = r6 << r2
            long r0 = r0 | r2
            r2 = 32
            long r2 = r8 << r2
            long r0 = r0 | r2
            r2 = 40
            long r2 = r10 << r2
            long r0 = r0 | r2
            r2 = 48
            long r2 = r12 << r2
            long r0 = r0 | r2
            r2 = 56
            long r2 = r14 << r2
            long r0 = r0 | r2
            return r0
    }

    public static void o(int r1) throws com.google.android.gms.internal.play_billing.B1 {
            r0 = 100
            if (r1 >= r0) goto L5
            return
        L5:
            com.google.android.gms.internal.play_billing.B1 r1 = new com.google.android.gms.internal.play_billing.B1
            java.lang.String r0 = "Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit."
            r1.<init>(r0)
            throw r1
    }
}
