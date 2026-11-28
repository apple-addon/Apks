package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.t6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4510t6 extends com.google.android.gms.internal.cast.AbstractC4526v6 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f53320f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f53321g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f53322h;

    public C4510t6(byte[] r3, int r4) {
            r2 = this;
            r2.<init>()
            int r0 = r3.length
            int r1 = r0 - r4
            r1 = r1 | r4
            if (r1 < 0) goto L11
            r2.f53320f = r3
            r3 = 0
            r2.f53322h = r3
            r2.f53321g = r4
            return
        L11:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.util.Locale r3 = java.util.Locale.US
            java.lang.String r3 = "Array range is invalid. Buffer.length="
            java.lang.String r1 = ", offset=0, length="
            java.lang.String r3 = J3.r.d(r0, r4, r3, r1)
            r2.<init>(r3)
            throw r2
    }

    public final void e(int r1, int r2) throws java.io.IOException {
            r0 = this;
            int r1 = r1 << 3
            r1 = r1 | r2
            r0.p(r1)
            return
    }

    public final void f(int r1, int r2) throws java.io.IOException {
            r0 = this;
            int r1 = r1 << 3
            r0.p(r1)
            r0.o(r2)
            return
    }

    public final void g(int r1, int r2) throws java.io.IOException {
            r0 = this;
            int r1 = r1 << 3
            r0.p(r1)
            r0.p(r2)
            return
    }

    public final void h(int r1, int r2) throws java.io.IOException {
            r0 = this;
            int r1 = r1 << 3
            r1 = r1 | 5
            r0.p(r1)
            r0.q(r2)
            return
    }

    public final void i(int r1, long r2) throws java.io.IOException {
            r0 = this;
            int r1 = r1 << 3
            r0.p(r1)
            r0.r(r2)
            return
    }

    public final void j(int r1, long r2) throws java.io.IOException {
            r0 = this;
            int r1 = r1 << 3
            r1 = r1 | 1
            r0.p(r1)
            r0.s(r2)
            return
    }

    public final void k(int r1, boolean r2) throws java.io.IOException {
            r0 = this;
            int r1 = r1 << 3
            r0.p(r1)
            r0.n(r2)
            return
    }

    public final void l(int r8, java.lang.String r9) throws java.io.IOException {
            r7 = this;
            int r8 = r8 << 3
            r8 = r8 | 2
            r7.p(r8)
            int r8 = r7.f53322h
            int r0 = r9.length()     // Catch: com.google.android.gms.internal.cast.C4424j -> L35 java.lang.IndexOutOfBoundsException -> L49
            int r0 = r0 * 3
            int r0 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r0)     // Catch: com.google.android.gms.internal.cast.C4424j -> L35 java.lang.IndexOutOfBoundsException -> L49
            int r1 = r9.length()     // Catch: com.google.android.gms.internal.cast.C4424j -> L35 java.lang.IndexOutOfBoundsException -> L49
            int r1 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r1)     // Catch: com.google.android.gms.internal.cast.C4424j -> L35 java.lang.IndexOutOfBoundsException -> L49
            byte[] r2 = r7.f53320f
            int r3 = r7.f53321g
            if (r1 != r0) goto L38
            int r0 = r8 + r1
            r7.f53322h = r0     // Catch: com.google.android.gms.internal.cast.C4424j -> L35 java.lang.IndexOutOfBoundsException -> L49
            int r3 = r3 - r0
            int r0 = com.google.android.gms.internal.cast.C4432k.b(r9, r2, r0, r3)     // Catch: com.google.android.gms.internal.cast.C4424j -> L35 java.lang.IndexOutOfBoundsException -> L49
            r7.f53322h = r8     // Catch: com.google.android.gms.internal.cast.C4424j -> L35 java.lang.IndexOutOfBoundsException -> L49
            int r2 = r0 - r8
            int r2 = r2 - r1
            r7.p(r2)     // Catch: com.google.android.gms.internal.cast.C4424j -> L35 java.lang.IndexOutOfBoundsException -> L49
            r7.f53322h = r0     // Catch: com.google.android.gms.internal.cast.C4424j -> L35 java.lang.IndexOutOfBoundsException -> L49
            return
        L35:
            r0 = move-exception
            r6 = r0
            goto L51
        L38:
            int r0 = com.google.android.gms.internal.cast.C4432k.a(r9)     // Catch: com.google.android.gms.internal.cast.C4424j -> L35 java.lang.IndexOutOfBoundsException -> L49
            r7.p(r0)     // Catch: com.google.android.gms.internal.cast.C4424j -> L35 java.lang.IndexOutOfBoundsException -> L49
            int r0 = r7.f53322h     // Catch: com.google.android.gms.internal.cast.C4424j -> L35 java.lang.IndexOutOfBoundsException -> L49
            int r3 = r3 - r0
            int r0 = com.google.android.gms.internal.cast.C4432k.b(r9, r2, r0, r3)     // Catch: com.google.android.gms.internal.cast.C4424j -> L35 java.lang.IndexOutOfBoundsException -> L49
            r7.f53322h = r0     // Catch: com.google.android.gms.internal.cast.C4424j -> L35 java.lang.IndexOutOfBoundsException -> L49
            return
        L49:
            r0 = move-exception
            r7 = r0
            com.google.android.gms.internal.cast.u6 r8 = new com.google.android.gms.internal.cast.u6
            r8.<init>(r7)
            throw r8
        L51:
            r7.f53322h = r8
            java.util.logging.Level r2 = java.util.logging.Level.WARNING
            java.util.logging.Logger r1 = com.google.android.gms.internal.cast.AbstractC4526v6.f53347d
            java.lang.String r3 = "com.google.protobuf.CodedOutputStream"
            java.lang.String r4 = "inefficientWriteStringNoTag"
            java.lang.String r5 = "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!"
            r1.logp(r2, r3, r4, r5, r6)
            java.nio.charset.Charset r8 = com.google.android.gms.internal.cast.Q6.f52973a
            byte[] r8 = r9.getBytes(r8)
            int r9 = r8.length     // Catch: java.lang.IndexOutOfBoundsException -> L6e
            r7.p(r9)     // Catch: java.lang.IndexOutOfBoundsException -> L6e
            r7.t(r9, r8)     // Catch: java.lang.IndexOutOfBoundsException -> L6e
            return
        L6e:
            r0 = move-exception
            r7 = r0
            com.google.android.gms.internal.cast.u6 r8 = new com.google.android.gms.internal.cast.u6
            r8.<init>(r7)
            throw r8
    }

    public final void m(int r1, com.google.android.gms.internal.cast.AbstractC4502s6 r2) throws java.io.IOException {
            r0 = this;
            int r1 = r1 << 3
            r1 = r1 | 2
            r0.p(r1)
            int r1 = r2.f()
            r0.p(r1)
            r2.n(r0)
            return
    }

    public final void n(byte r10) throws java.io.IOException {
            r9 = this;
            int r1 = r9.f53322h
            byte[] r0 = r9.f53320f     // Catch: java.lang.IndexOutOfBoundsException -> L10
            int r2 = r1 + 1
            r0[r1] = r10     // Catch: java.lang.IndexOutOfBoundsException -> Lb
            r9.f53322h = r2
            return
        Lb:
            r0 = move-exception
            r10 = r0
            r1 = r2
        Le:
            r8 = r10
            goto L13
        L10:
            r0 = move-exception
            r10 = r0
            goto Le
        L13:
            com.google.android.gms.internal.cast.u6 r2 = new com.google.android.gms.internal.cast.u6
            long r3 = (long) r1
            int r9 = r9.f53321g
            long r5 = (long) r9
            r7 = 1
            r2.<init>(r3, r5, r7, r8)
            throw r2
    }

    public final void o(int r3) throws java.io.IOException {
            r2 = this;
            if (r3 < 0) goto L6
            r2.p(r3)
            return
        L6:
            long r0 = (long) r3
            r2.r(r0)
            return
    }

    public final void p(int r10) throws java.io.IOException {
            r9 = this;
            int r0 = r9.f53322h
        L2:
            r1 = r10 & (-128(0xffffffffffffff80, float:NaN))
            byte[] r2 = r9.f53320f
            if (r1 != 0) goto L14
            int r1 = r0 + 1
            byte r10 = (byte) r10
            r2[r0] = r10     // Catch: java.lang.IndexOutOfBoundsException -> L10
            r9.f53322h = r1
            return
        L10:
            r0 = move-exception
            r10 = r0
            r8 = r10
            goto L1f
        L14:
            int r1 = r0 + 1
            r3 = r10 | 128(0x80, float:1.8E-43)
            byte r3 = (byte) r3
            r2[r0] = r3     // Catch: java.lang.IndexOutOfBoundsException -> L10
            int r10 = r10 >>> 7
            r0 = r1
            goto L2
        L1f:
            com.google.android.gms.internal.cast.u6 r2 = new com.google.android.gms.internal.cast.u6
            long r3 = (long) r1
            int r9 = r9.f53321g
            long r5 = (long) r9
            r7 = 1
            r2.<init>(r3, r5, r7, r8)
            throw r2
    }

    public final void q(int r10) throws java.io.IOException {
            r9 = this;
            int r1 = r9.f53322h
            byte[] r0 = r9.f53320f     // Catch: java.lang.IndexOutOfBoundsException -> L21
            byte r2 = (byte) r10     // Catch: java.lang.IndexOutOfBoundsException -> L21
            r0[r1] = r2     // Catch: java.lang.IndexOutOfBoundsException -> L21
            int r2 = r1 + 1
            int r3 = r10 >> 8
            byte r3 = (byte) r3     // Catch: java.lang.IndexOutOfBoundsException -> L21
            r0[r2] = r3     // Catch: java.lang.IndexOutOfBoundsException -> L21
            int r2 = r1 + 2
            int r3 = r10 >> 16
            byte r3 = (byte) r3     // Catch: java.lang.IndexOutOfBoundsException -> L21
            r0[r2] = r3     // Catch: java.lang.IndexOutOfBoundsException -> L21
            int r2 = r1 + 3
            int r10 = r10 >> 24
            byte r10 = (byte) r10     // Catch: java.lang.IndexOutOfBoundsException -> L21
            r0[r2] = r10     // Catch: java.lang.IndexOutOfBoundsException -> L21
            int r1 = r1 + 4
            r9.f53322h = r1
            return
        L21:
            r0 = move-exception
            r10 = r0
            r8 = r10
            long r3 = (long) r1
            com.google.android.gms.internal.cast.u6 r2 = new com.google.android.gms.internal.cast.u6
            int r9 = r9.f53321g
            long r5 = (long) r9
            r7 = 4
            r2.<init>(r3, r5, r7, r8)
            throw r2
    }

    public final void r(long r18) throws java.io.IOException {
            r17 = this;
            r0 = r17
            int r1 = r0.f53322h
            byte[] r2 = r0.f53320f
            boolean r3 = com.google.android.gms.internal.cast.AbstractC4526v6.f53348e
            r4 = 7
            r5 = 0
            r7 = -128(0xffffffffffffff80, double:NaN)
            int r9 = r0.f53321g
            if (r3 == 0) goto L3f
            int r3 = r9 - r1
            r10 = 10
            if (r3 < r10) goto L3f
            r9 = r18
        L19:
            long r11 = r9 & r7
            int r3 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r3 != 0) goto L2d
            int r3 = r1 + 1
            long r4 = (long) r1
            int r1 = (int) r9
            byte r1 = (byte) r1
            long r6 = com.google.android.gms.internal.cast.C4416i.f53155f
            long r6 = r6 + r4
            com.google.android.gms.internal.cast.h r4 = com.google.android.gms.internal.cast.C4416i.f53152c
            r4.a(r2, r6, r1)
            goto L4d
        L2d:
            int r3 = r1 + 1
            long r11 = (long) r1
            int r1 = (int) r9
            r1 = r1 | 128(0x80, float:1.8E-43)
            byte r1 = (byte) r1
            long r13 = com.google.android.gms.internal.cast.C4416i.f53155f
            long r13 = r13 + r11
            com.google.android.gms.internal.cast.h r11 = com.google.android.gms.internal.cast.C4416i.f53152c
            r11.a(r2, r13, r1)
            long r9 = r9 >>> r4
            r1 = r3
            goto L19
        L3f:
            r10 = r18
        L41:
            long r12 = r10 & r7
            int r3 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r3 != 0) goto L54
            int r3 = r1 + 1
            int r4 = (int) r10
            byte r4 = (byte) r4
            r2[r1] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L50
        L4d:
            r0.f53322h = r3
            return
        L50:
            r0 = move-exception
            r16 = r0
            goto L5f
        L54:
            int r3 = r1 + 1
            int r12 = (int) r10
            r12 = r12 | 128(0x80, float:1.8E-43)
            byte r12 = (byte) r12
            r2[r1] = r12     // Catch: java.lang.IndexOutOfBoundsException -> L50
            long r10 = r10 >>> r4
            r1 = r3
            goto L41
        L5f:
            com.google.android.gms.internal.cast.u6 r10 = new com.google.android.gms.internal.cast.u6
            long r11 = (long) r3
            long r13 = (long) r9
            r15 = 1
            r10.<init>(r11, r13, r15, r16)
            throw r10
    }

    public final void s(long r10) throws java.io.IOException {
            r9 = this;
            int r1 = r9.f53322h
            byte[] r0 = r9.f53320f     // Catch: java.lang.IndexOutOfBoundsException -> L51
            int r2 = (int) r10     // Catch: java.lang.IndexOutOfBoundsException -> L51
            byte r2 = (byte) r2     // Catch: java.lang.IndexOutOfBoundsException -> L51
            r0[r1] = r2     // Catch: java.lang.IndexOutOfBoundsException -> L51
            int r2 = r1 + 1
            r3 = 8
            long r4 = r10 >> r3
            int r4 = (int) r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
            byte r4 = (byte) r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
            r0[r2] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
            int r2 = r1 + 2
            r4 = 16
            long r4 = r10 >> r4
            int r4 = (int) r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
            byte r4 = (byte) r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
            r0[r2] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
            int r2 = r1 + 3
            r4 = 24
            long r4 = r10 >> r4
            int r4 = (int) r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
            byte r4 = (byte) r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
            r0[r2] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
            int r2 = r1 + 4
            r4 = 32
            long r4 = r10 >> r4
            int r4 = (int) r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
            byte r4 = (byte) r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
            r0[r2] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
            int r2 = r1 + 5
            r4 = 40
            long r4 = r10 >> r4
            int r4 = (int) r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
            byte r4 = (byte) r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
            r0[r2] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
            int r2 = r1 + 6
            r4 = 48
            long r4 = r10 >> r4
            int r4 = (int) r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
            byte r4 = (byte) r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
            r0[r2] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L51
            int r2 = r1 + 7
            r4 = 56
            long r10 = r10 >> r4
            int r10 = (int) r10     // Catch: java.lang.IndexOutOfBoundsException -> L51
            byte r10 = (byte) r10     // Catch: java.lang.IndexOutOfBoundsException -> L51
            r0[r2] = r10     // Catch: java.lang.IndexOutOfBoundsException -> L51
            int r1 = r1 + r3
            r9.f53322h = r1
            return
        L51:
            r0 = move-exception
            r10 = r0
            r8 = r10
            long r3 = (long) r1
            com.google.android.gms.internal.cast.u6 r2 = new com.google.android.gms.internal.cast.u6
            int r9 = r9.f53321g
            long r5 = (long) r9
            r7 = 8
            r2.<init>(r3, r5, r7, r8)
            throw r2
    }

    public final void t(int r8, byte[] r9) throws java.io.IOException {
            r7 = this;
            byte[] r0 = r7.f53320f     // Catch: java.lang.IndexOutOfBoundsException -> Le
            int r1 = r7.f53322h     // Catch: java.lang.IndexOutOfBoundsException -> Le
            r2 = 0
            java.lang.System.arraycopy(r9, r2, r0, r1, r8)     // Catch: java.lang.IndexOutOfBoundsException -> Le
            int r9 = r7.f53322h
            int r9 = r9 + r8
            r7.f53322h = r9
            return
        Le:
            r0 = move-exception
            r9 = r0
            r6 = r9
            com.google.android.gms.internal.cast.u6 r0 = new com.google.android.gms.internal.cast.u6
            int r9 = r7.f53322h
            long r1 = (long) r9
            int r7 = r7.f53321g
            long r3 = (long) r7
            r5 = r8
            r0.<init>(r1, r3, r5, r6)
            throw r0
    }
}
