package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.gms.internal.play_billing.Y0 f54048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f54049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f54050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f54051d;

    public W0(byte[] r3, int r4) {
            r2 = this;
            r2.<init>()
            int r0 = r3.length
            int r1 = r0 - r4
            r1 = r1 | r4
            if (r1 < 0) goto L11
            r2.f54049b = r3
            r3 = 0
            r2.f54051d = r3
            r2.f54050c = r4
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

    public static int v(int r0) {
            int r0 = java.lang.Integer.numberOfLeadingZeros(r0)
            int r0 = r0 * 9
            int r0 = 352 - r0
            int r0 = r0 >>> 6
            return r0
    }

    public static int w(long r0) {
            int r0 = java.lang.Long.numberOfLeadingZeros(r0)
            int r0 = r0 * 9
            int r0 = 640 - r0
            int r0 = r0 >>> 6
            return r0
    }

    public final void a() {
            r1 = this;
            int r0 = r1.b()
            if (r0 > 0) goto L15
            int r1 = r1.b()
            if (r1 < 0) goto Ld
            return
        Ld:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Wrote more data than expected."
            r1.<init>(r0)
            throw r1
        L15:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Did not write as much data as expected."
            r1.<init>(r0)
            throw r1
    }

    public final int b() {
            r1 = this;
            int r0 = r1.f54050c
            int r1 = r1.f54051d
            int r0 = r0 - r1
            return r0
    }

    public final void c(byte r10) throws java.io.IOException {
            r9 = this;
            int r1 = r9.f54051d
            byte[] r0 = r9.f54049b     // Catch: java.lang.IndexOutOfBoundsException -> L10
            int r2 = r1 + 1
            r0[r1] = r10     // Catch: java.lang.IndexOutOfBoundsException -> Lb
            r9.f54051d = r2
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
            com.google.android.gms.internal.play_billing.X0 r2 = new com.google.android.gms.internal.play_billing.X0
            long r3 = (long) r1
            int r9 = r9.f54050c
            long r5 = (long) r9
            r7 = 1
            r2.<init>(r3, r5, r7, r8)
            throw r2
    }

    public final void d(byte[] r8, int r9, int r10) throws java.io.IOException {
            r7 = this;
            byte[] r0 = r7.f54049b     // Catch: java.lang.IndexOutOfBoundsException -> Ld
            int r1 = r7.f54051d     // Catch: java.lang.IndexOutOfBoundsException -> Ld
            java.lang.System.arraycopy(r8, r9, r0, r1, r10)     // Catch: java.lang.IndexOutOfBoundsException -> Ld
            int r8 = r7.f54051d
            int r8 = r8 + r10
            r7.f54051d = r8
            return
        Ld:
            r0 = move-exception
            r8 = r0
            r6 = r8
            com.google.android.gms.internal.play_billing.X0 r0 = new com.google.android.gms.internal.play_billing.X0
            int r8 = r7.f54051d
            long r1 = (long) r8
            int r7 = r7.f54050c
            long r3 = (long) r7
            r5 = r10
            r0.<init>(r1, r3, r5, r6)
            throw r0
    }

    public final void e(int r1, boolean r2) throws java.io.IOException {
            r0 = this;
            int r1 = r1 << 3
            r0.s(r1)
            r0.c(r2)
            return
    }

    public final void f(int r1, com.google.android.gms.internal.play_billing.U0 r2) throws java.io.IOException {
            r0 = this;
            int r1 = r1 << 3
            r1 = r1 | 2
            r0.s(r1)
            r0.g(r2)
            return
    }

    public final void g(com.google.android.gms.internal.play_billing.U0 r2) throws java.io.IOException {
            r1 = this;
            int r0 = r2.f()
            r1.s(r0)
            r2.q(r1)
            return
    }

    public final void h(int r1, int r2) throws java.io.IOException {
            r0 = this;
            int r1 = r1 << 3
            r1 = r1 | 5
            r0.s(r1)
            r0.i(r2)
            return
    }

    public final void i(int r10) throws java.io.IOException {
            r9 = this;
            int r1 = r9.f54051d
            byte[] r0 = r9.f54049b     // Catch: java.lang.IndexOutOfBoundsException -> L21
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
            r9.f54051d = r1
            return
        L21:
            r0 = move-exception
            r10 = r0
            r8 = r10
            long r3 = (long) r1
            com.google.android.gms.internal.play_billing.X0 r2 = new com.google.android.gms.internal.play_billing.X0
            int r9 = r9.f54050c
            long r5 = (long) r9
            r7 = 4
            r2.<init>(r3, r5, r7, r8)
            throw r2
    }

    public final void j(int r1, long r2) throws java.io.IOException {
            r0 = this;
            int r1 = r1 << 3
            r1 = r1 | 1
            r0.s(r1)
            r0.k(r2)
            return
    }

    public final void k(long r10) throws java.io.IOException {
            r9 = this;
            int r1 = r9.f54051d
            byte[] r0 = r9.f54049b     // Catch: java.lang.IndexOutOfBoundsException -> L51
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
            r9.f54051d = r1
            return
        L51:
            r0 = move-exception
            r10 = r0
            r8 = r10
            long r3 = (long) r1
            com.google.android.gms.internal.play_billing.X0 r2 = new com.google.android.gms.internal.play_billing.X0
            int r9 = r9.f54050c
            long r5 = (long) r9
            r7 = 8
            r2.<init>(r3, r5, r7, r8)
            throw r2
    }

    public final void l(int r1, int r2) throws java.io.IOException {
            r0 = this;
            int r1 = r1 << 3
            r0.s(r1)
            r0.m(r2)
            return
    }

    public final void m(int r10) throws java.io.IOException {
            r9 = this;
            if (r10 < 0) goto L6
            r9.s(r10)
            return
        L6:
            int r1 = r9.f54051d
            byte[] r0 = r9.f54049b     // Catch: java.lang.IndexOutOfBoundsException -> L5a
            long r2 = (long) r10
            int r10 = r1 + 1
            int r4 = (int) r2
            r4 = r4 | 128(0x80, float:1.8E-43)
            byte r4 = (byte) r4
            r0[r1] = r4     // Catch: java.lang.IndexOutOfBoundsException -> L5e
            int r4 = r1 + 2
            r5 = 7
            long r5 = r2 >>> r5
            int r5 = (int) r5
            r5 = r5 | 128(0x80, float:1.8E-43)
            byte r5 = (byte) r5
            r0[r10] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L67
            int r10 = r1 + 3
            r5 = 14
            long r5 = r2 >>> r5
            int r5 = (int) r5
            r5 = r5 | 128(0x80, float:1.8E-43)
            byte r5 = (byte) r5
            r0[r4] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L5e
            int r4 = r1 + 4
            r5 = 21
            long r5 = r2 >>> r5
            int r5 = (int) r5
            r5 = r5 | 128(0x80, float:1.8E-43)
            byte r5 = (byte) r5
            r0[r10] = r5     // Catch: java.lang.IndexOutOfBoundsException -> L67
            int r10 = r1 + 5
            r5 = 28
            long r2 = r2 >>> r5
            int r2 = (int) r2
            r2 = r2 | 128(0x80, float:1.8E-43)
            byte r2 = (byte) r2
            r0[r4] = r2     // Catch: java.lang.IndexOutOfBoundsException -> L5e
            int r2 = r1 + 6
            r3 = -1
            r0[r10] = r3     // Catch: java.lang.IndexOutOfBoundsException -> L62
            int r10 = r1 + 7
            r0[r2] = r3     // Catch: java.lang.IndexOutOfBoundsException -> L5e
            int r2 = r1 + 8
            r0[r10] = r3     // Catch: java.lang.IndexOutOfBoundsException -> L62
            int r10 = r1 + 9
            r0[r2] = r3     // Catch: java.lang.IndexOutOfBoundsException -> L5e
            int r1 = r1 + 10
            r2 = 1
            r0[r10] = r2     // Catch: java.lang.IndexOutOfBoundsException -> L5a
            r9.f54051d = r1
            return
        L5a:
            r0 = move-exception
            r10 = r0
            r8 = r10
            goto L6b
        L5e:
            r0 = move-exception
            r1 = r10
            r8 = r0
            goto L6b
        L62:
            r0 = move-exception
            r10 = r0
            r8 = r10
            r1 = r2
            goto L6b
        L67:
            r0 = move-exception
            r10 = r0
            r8 = r10
            r1 = r4
        L6b:
            com.google.android.gms.internal.play_billing.X0 r2 = new com.google.android.gms.internal.play_billing.X0
            long r3 = (long) r1
            int r9 = r9.f54050c
            long r5 = (long) r9
            r7 = 10
            r2.<init>(r3, r5, r7, r8)
            throw r2
    }

    public final void n(com.google.android.gms.internal.play_billing.L1 r2) throws java.io.IOException {
            r1 = this;
            int r0 = r2.p()
            r1.s(r0)
            r2.a(r1)
            return
    }

    public final void o(int r1, java.lang.String r2) throws java.io.IOException {
            r0 = this;
            int r1 = r1 << 3
            r1 = r1 | 2
            r0.s(r1)
            r0.p(r2)
            return
    }

    public final void p(java.lang.String r6) throws java.io.IOException {
            r5 = this;
            int r0 = r5.f54051d
            int r1 = r6.length()     // Catch: java.lang.IndexOutOfBoundsException -> L41
            int r1 = r1 * 3
            int r1 = v(r1)     // Catch: java.lang.IndexOutOfBoundsException -> L41
            int r2 = r6.length()     // Catch: java.lang.IndexOutOfBoundsException -> L41
            int r2 = v(r2)     // Catch: java.lang.IndexOutOfBoundsException -> L41
            byte[] r3 = r5.f54049b
            if (r2 != r1) goto L2d
            int r1 = r0 + r2
            r5.f54051d = r1     // Catch: java.lang.IndexOutOfBoundsException -> L41
            int r4 = r3.length     // Catch: java.lang.IndexOutOfBoundsException -> L41
            int r4 = r4 - r1
            int r6 = com.google.android.gms.internal.play_billing.C4799o2.a(r6, r3, r1, r4)     // Catch: java.lang.IndexOutOfBoundsException -> L41
            r5.f54051d = r0     // Catch: java.lang.IndexOutOfBoundsException -> L41
            int r0 = r6 - r0
            int r0 = r0 - r2
            r5.s(r0)     // Catch: java.lang.IndexOutOfBoundsException -> L41
            r5.f54051d = r6     // Catch: java.lang.IndexOutOfBoundsException -> L41
            return
        L2d:
            int r0 = com.google.android.gms.internal.play_billing.C4799o2.f54154a     // Catch: java.lang.IndexOutOfBoundsException -> L41
            int r0 = com.google.android.gms.internal.play_billing.C4787l2.a(r6)     // Catch: java.lang.IndexOutOfBoundsException -> L41
            r5.s(r0)     // Catch: java.lang.IndexOutOfBoundsException -> L41
            int r0 = r5.f54051d     // Catch: java.lang.IndexOutOfBoundsException -> L41
            int r1 = r3.length     // Catch: java.lang.IndexOutOfBoundsException -> L41
            int r1 = r1 - r0
            int r6 = com.google.android.gms.internal.play_billing.C4799o2.a(r6, r3, r0, r1)     // Catch: java.lang.IndexOutOfBoundsException -> L41
            r5.f54051d = r6     // Catch: java.lang.IndexOutOfBoundsException -> L41
            return
        L41:
            r5 = move-exception
            com.google.android.gms.internal.play_billing.X0 r6 = new com.google.android.gms.internal.play_billing.X0
            java.lang.String r0 = "CodedOutputStream was writing to a flat byte array and ran out of space."
            r6.<init>(r0, r5)
            throw r6
    }

    public final void q(int r1, int r2) throws java.io.IOException {
            r0 = this;
            int r1 = r1 << 3
            r1 = r1 | r2
            r0.s(r1)
            return
    }

    public final void r(int r1, int r2) throws java.io.IOException {
            r0 = this;
            int r1 = r1 << 3
            r0.s(r1)
            r0.s(r2)
            return
    }

    public final void s(int r10) throws java.io.IOException {
            r9 = this;
            int r0 = r9.f54051d
            r1 = r10 & (-128(0xffffffffffffff80, float:NaN))
            byte[] r2 = r9.f54049b
            if (r1 != 0) goto L14
            int r1 = r0 + 1
            byte r10 = (byte) r10
            r2[r0] = r10     // Catch: java.lang.IndexOutOfBoundsException -> L10
            r9.f54051d = r1     // Catch: java.lang.IndexOutOfBoundsException -> L10
            return
        L10:
            r0 = move-exception
            r10 = r0
            r8 = r10
            goto L71
        L14:
            int r1 = r0 + 1
            r3 = r10 | 128(0x80, float:1.8E-43)
            byte r3 = (byte) r3     // Catch: java.lang.IndexOutOfBoundsException -> L10
            r2[r0] = r3     // Catch: java.lang.IndexOutOfBoundsException -> L10
            int r3 = r10 >>> 7
            r4 = r3 & (-128(0xffffffffffffff80, float:NaN))
            if (r4 != 0) goto L2d
            int r10 = r0 + 2
            byte r0 = (byte) r3
            r2[r1] = r0     // Catch: java.lang.IndexOutOfBoundsException -> L29
            r9.f54051d = r10     // Catch: java.lang.IndexOutOfBoundsException -> L29
            return
        L29:
            r0 = move-exception
            r1 = r10
            r8 = r0
            goto L71
        L2d:
            int r4 = r0 + 2
            r3 = r3 | 128(0x80, float:1.8E-43)
            byte r3 = (byte) r3
            r2[r1] = r3     // Catch: java.lang.IndexOutOfBoundsException -> L68
            int r1 = r10 >>> 14
            r3 = r1 & (-128(0xffffffffffffff80, float:NaN))
            if (r3 != 0) goto L42
            int r10 = r0 + 3
            byte r0 = (byte) r1
            r2[r4] = r0     // Catch: java.lang.IndexOutOfBoundsException -> L29
            r9.f54051d = r10     // Catch: java.lang.IndexOutOfBoundsException -> L29
            return
        L42:
            int r3 = r0 + 3
            r1 = r1 | 128(0x80, float:1.8E-43)
            byte r1 = (byte) r1
            r2[r4] = r1     // Catch: java.lang.IndexOutOfBoundsException -> L6d
            int r1 = r10 >>> 21
            r4 = r1 & (-128(0xffffffffffffff80, float:NaN))
            if (r4 != 0) goto L57
            int r10 = r0 + 4
            byte r0 = (byte) r1
            r2[r3] = r0     // Catch: java.lang.IndexOutOfBoundsException -> L29
            r9.f54051d = r10     // Catch: java.lang.IndexOutOfBoundsException -> L29
            return
        L57:
            int r4 = r0 + 4
            r1 = r1 | 128(0x80, float:1.8E-43)
            byte r1 = (byte) r1
            r2[r3] = r1     // Catch: java.lang.IndexOutOfBoundsException -> L68
            int r10 = r10 >>> 28
            int r1 = r0 + 5
            byte r10 = (byte) r10
            r2[r4] = r10     // Catch: java.lang.IndexOutOfBoundsException -> L10
            r9.f54051d = r1     // Catch: java.lang.IndexOutOfBoundsException -> L10
            return
        L68:
            r0 = move-exception
            r10 = r0
            r8 = r10
            r1 = r4
            goto L71
        L6d:
            r0 = move-exception
            r10 = r0
            r8 = r10
            r1 = r3
        L71:
            com.google.android.gms.internal.play_billing.X0 r2 = new com.google.android.gms.internal.play_billing.X0
            long r3 = (long) r1
            int r9 = r9.f54050c
            long r5 = (long) r9
            r7 = 1
            r2.<init>(r3, r5, r7, r8)
            throw r2
    }

    public final void t(int r1, long r2) throws java.io.IOException {
            r0 = this;
            int r1 = r1 << 3
            r0.s(r1)
            r0.u(r2)
            return
    }

    public final void u(long r13) throws java.io.IOException {
            r12 = this;
            r0 = -128(0xffffffffffffff80, double:NaN)
            long r2 = r13 & r0
            int r4 = r12.f54051d
            r5 = 0
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            byte[] r3 = r12.f54049b
            if (r2 != 0) goto L1c
            int r13 = (int) r13
            byte r13 = (byte) r13
            r3[r4] = r13     // Catch: java.lang.IndexOutOfBoundsException -> L17
            int r13 = r4 + 1
            r12.f54051d = r13     // Catch: java.lang.IndexOutOfBoundsException -> L17
            return
        L17:
            r0 = move-exception
            r13 = r0
            r11 = r13
            goto Lfe
        L1c:
            int r2 = (int) r13     // Catch: java.lang.IndexOutOfBoundsException -> L17
            r2 = r2 | 128(0x80, float:1.8E-43)
            byte r2 = (byte) r2     // Catch: java.lang.IndexOutOfBoundsException -> L17
            r3[r4] = r2     // Catch: java.lang.IndexOutOfBoundsException -> L17
            int r2 = r4 + 1
            r7 = 7
            long r7 = r13 >>> r7
            long r9 = r7 & r0
            int r9 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            int r7 = (int) r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            if (r9 != 0) goto L36
            byte r13 = (byte) r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            r3[r2] = r13     // Catch: java.lang.IndexOutOfBoundsException -> L17
            int r13 = r4 + 2
            r12.f54051d = r13     // Catch: java.lang.IndexOutOfBoundsException -> L17
            return
        L36:
            r7 = r7 | 128(0x80, float:1.8E-43)
            byte r7 = (byte) r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            r3[r2] = r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            int r2 = r4 + 2
            r7 = 14
            long r7 = r13 >>> r7
            long r9 = r7 & r0
            int r9 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            int r7 = (int) r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            if (r9 != 0) goto L50
            byte r13 = (byte) r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            r3[r2] = r13     // Catch: java.lang.IndexOutOfBoundsException -> L17
            int r13 = r4 + 3
            r12.f54051d = r13     // Catch: java.lang.IndexOutOfBoundsException -> L17
            return
        L50:
            r7 = r7 | 128(0x80, float:1.8E-43)
            byte r7 = (byte) r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            r3[r2] = r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            int r2 = r4 + 3
            r7 = 21
            long r7 = r13 >>> r7
            long r9 = r7 & r0
            int r9 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            int r7 = (int) r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            if (r9 != 0) goto L6a
            byte r13 = (byte) r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            r3[r2] = r13     // Catch: java.lang.IndexOutOfBoundsException -> L17
            int r13 = r4 + 4
            r12.f54051d = r13     // Catch: java.lang.IndexOutOfBoundsException -> L17
            return
        L6a:
            r7 = r7 | 128(0x80, float:1.8E-43)
            byte r7 = (byte) r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            r3[r2] = r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            int r2 = r4 + 4
            r7 = 28
            long r7 = r13 >>> r7
            long r9 = r7 & r0
            int r9 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            int r7 = (int) r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            if (r9 != 0) goto L84
            byte r13 = (byte) r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            r3[r2] = r13     // Catch: java.lang.IndexOutOfBoundsException -> L17
            int r13 = r4 + 5
            r12.f54051d = r13     // Catch: java.lang.IndexOutOfBoundsException -> L17
            return
        L84:
            r7 = r7 | 128(0x80, float:1.8E-43)
            byte r7 = (byte) r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            r3[r2] = r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            int r2 = r4 + 5
            r7 = 35
            long r7 = r13 >>> r7
            long r9 = r7 & r0
            int r9 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            int r7 = (int) r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            if (r9 != 0) goto L9e
            byte r13 = (byte) r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            r3[r2] = r13     // Catch: java.lang.IndexOutOfBoundsException -> L17
            int r13 = r4 + 6
            r12.f54051d = r13     // Catch: java.lang.IndexOutOfBoundsException -> L17
            return
        L9e:
            r7 = r7 | 128(0x80, float:1.8E-43)
            byte r7 = (byte) r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            r3[r2] = r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            int r2 = r4 + 6
            r7 = 42
            long r7 = r13 >>> r7
            long r9 = r7 & r0
            int r9 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            int r7 = (int) r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            if (r9 != 0) goto Lb8
            byte r13 = (byte) r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            r3[r2] = r13     // Catch: java.lang.IndexOutOfBoundsException -> L17
            int r13 = r4 + 7
            r12.f54051d = r13     // Catch: java.lang.IndexOutOfBoundsException -> L17
            return
        Lb8:
            r7 = r7 | 128(0x80, float:1.8E-43)
            byte r7 = (byte) r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            r3[r2] = r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            int r2 = r4 + 7
            r7 = 49
            long r7 = r13 >>> r7
            long r9 = r7 & r0
            int r9 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            int r7 = (int) r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            if (r9 != 0) goto Ld2
            byte r13 = (byte) r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            r3[r2] = r13     // Catch: java.lang.IndexOutOfBoundsException -> L17
            int r13 = r4 + 8
            r12.f54051d = r13     // Catch: java.lang.IndexOutOfBoundsException -> L17
            return
        Ld2:
            r7 = r7 | 128(0x80, float:1.8E-43)
            byte r7 = (byte) r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            r3[r2] = r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            int r2 = r4 + 8
            r7 = 56
            long r7 = r13 >>> r7
            long r0 = r0 & r7
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            int r1 = (int) r7     // Catch: java.lang.IndexOutOfBoundsException -> L17
            if (r0 != 0) goto Leb
            byte r13 = (byte) r1     // Catch: java.lang.IndexOutOfBoundsException -> L17
            r3[r2] = r13     // Catch: java.lang.IndexOutOfBoundsException -> L17
            int r13 = r4 + 9
            r12.f54051d = r13     // Catch: java.lang.IndexOutOfBoundsException -> L17
            return
        Leb:
            r0 = r1 | 128(0x80, float:1.8E-43)
            byte r0 = (byte) r0     // Catch: java.lang.IndexOutOfBoundsException -> L17
            r3[r2] = r0     // Catch: java.lang.IndexOutOfBoundsException -> L17
            int r0 = r4 + 9
            r1 = 63
            long r13 = r13 >>> r1
            int r13 = (int) r13     // Catch: java.lang.IndexOutOfBoundsException -> L17
            byte r13 = (byte) r13     // Catch: java.lang.IndexOutOfBoundsException -> L17
            r3[r0] = r13     // Catch: java.lang.IndexOutOfBoundsException -> L17
            int r13 = r4 + 10
            r12.f54051d = r13     // Catch: java.lang.IndexOutOfBoundsException -> L17
            return
        Lfe:
            long r6 = (long) r4
            com.google.android.gms.internal.play_billing.X0 r5 = new com.google.android.gms.internal.play_billing.X0
            int r12 = r12.f54050c
            long r8 = (long) r12
            r10 = 1
            r5.<init>(r6, r8, r10, r11)
            throw r5
    }
}
