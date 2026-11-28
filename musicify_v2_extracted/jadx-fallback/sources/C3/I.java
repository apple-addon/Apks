package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f1630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1633d;

    public I() {
            r1 = this;
            r1.<init>()
            byte[] r0 = C3.d0.f1725f
            r1.f1630a = r0
            return
    }

    public I(byte[] r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f1630a = r1
            r0.f1633d = r2
            return
    }

    public final void a() {
            r2 = this;
            int r0 = r2.f1631b
            if (r0 < 0) goto L10
            int r1 = r2.f1633d
            if (r0 < r1) goto Le
            if (r0 != r1) goto L10
            int r2 = r2.f1632c
            if (r2 != 0) goto L10
        Le:
            r2 = 1
            goto L11
        L10:
            r2 = 0
        L11:
            F3.m.y(r2)
            return
    }

    public final int b() {
            r2 = this;
            int r0 = r2.f1633d
            int r1 = r2.f1631b
            int r0 = r0 - r1
            int r0 = r0 * 8
            int r2 = r2.f1632c
            int r0 = r0 - r2
            return r0
    }

    public final void c() {
            r1 = this;
            int r0 = r1.f1632c
            if (r0 != 0) goto L5
            return
        L5:
            r0 = 0
            r1.f1632c = r0
            int r0 = r1.f1631b
            int r0 = r0 + 1
            r1.f1631b = r0
            r1.a()
            return
    }

    public final int d() {
            r1 = this;
            int r0 = r1.f1632c
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            F3.m.y(r0)
            int r1 = r1.f1631b
            return r1
    }

    public final int e() {
            r1 = this;
            int r0 = r1.f1631b
            int r0 = r0 * 8
            int r1 = r1.f1632c
            int r0 = r0 + r1
            return r0
    }

    public final boolean f() {
            r3 = this;
            byte[] r0 = r3.f1630a
            int r1 = r3.f1631b
            r0 = r0[r1]
            r1 = 128(0x80, float:1.8E-43)
            int r2 = r3.f1632c
            int r1 = r1 >> r2
            r0 = r0 & r1
            if (r0 == 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            r3.n()
            return r0
    }

    public final int g(int r8) {
            r7 = this;
            r0 = 0
            if (r8 != 0) goto L4
            return r0
        L4:
            int r1 = r7.f1632c
            int r1 = r1 + r8
            r7.f1632c = r1
            r1 = r0
        La:
            int r2 = r7.f1632c
            r3 = 8
            if (r2 <= r3) goto L24
            int r2 = r2 + (-8)
            r7.f1632c = r2
            byte[] r3 = r7.f1630a
            int r4 = r7.f1631b
            int r5 = r4 + 1
            r7.f1631b = r5
            r3 = r3[r4]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r2 = r3 << r2
            r1 = r1 | r2
            goto La
        L24:
            byte[] r4 = r7.f1630a
            int r5 = r7.f1631b
            r4 = r4[r5]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r6 = 8 - r2
            int r4 = r4 >> r6
            r1 = r1 | r4
            int r8 = 32 - r8
            r4 = -1
            int r8 = r4 >>> r8
            r8 = r8 & r1
            if (r2 != r3) goto L3e
            r7.f1632c = r0
            int r5 = r5 + 1
            r7.f1631b = r5
        L3e:
            r7.a()
            return r8
    }

    public final void h(int r10, byte[] r11) {
            r9 = this;
            int r0 = r10 >> 3
            r1 = 0
            r2 = r1
        L4:
            r3 = 8
            r4 = 255(0xff, float:3.57E-43)
            if (r2 >= r0) goto L27
            byte[] r5 = r9.f1630a
            int r6 = r9.f1631b
            int r7 = r6 + 1
            r9.f1631b = r7
            r6 = r5[r6]
            int r8 = r9.f1632c
            int r6 = r6 << r8
            byte r6 = (byte) r6
            r11[r2] = r6
            r5 = r5[r7]
            r4 = r4 & r5
            int r3 = r3 - r8
            int r3 = r4 >> r3
            r3 = r3 | r6
            byte r3 = (byte) r3
            r11[r2] = r3
            int r2 = r2 + 1
            goto L4
        L27:
            r10 = r10 & 7
            if (r10 != 0) goto L2c
            return
        L2c:
            r2 = r11[r0]
            int r5 = r4 >> r10
            r2 = r2 & r5
            byte r2 = (byte) r2
            r11[r0] = r2
            int r5 = r9.f1632c
            int r6 = r5 + r10
            if (r6 <= r3) goto L4d
            byte[] r6 = r9.f1630a
            int r7 = r9.f1631b
            int r8 = r7 + 1
            r9.f1631b = r8
            r6 = r6[r7]
            r6 = r6 & r4
            int r6 = r6 << r5
            r2 = r2 | r6
            byte r2 = (byte) r2
            r11[r0] = r2
            int r5 = r5 - r3
            r9.f1632c = r5
        L4d:
            int r2 = r9.f1632c
            int r2 = r2 + r10
            r9.f1632c = r2
            byte[] r5 = r9.f1630a
            int r6 = r9.f1631b
            r5 = r5[r6]
            r4 = r4 & r5
            int r5 = 8 - r2
            int r4 = r4 >> r5
            r5 = r11[r0]
            int r10 = 8 - r10
            int r10 = r4 << r10
            byte r10 = (byte) r10
            r10 = r10 | r5
            byte r10 = (byte) r10
            r11[r0] = r10
            if (r2 != r3) goto L6f
            r9.f1632c = r1
            int r6 = r6 + 1
            r9.f1631b = r6
        L6f:
            r9.a()
            return
    }

    public final long i(int r6) {
            r5 = this;
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r2 = 32
            if (r6 > r2) goto L12
            int r5 = r5.g(r6)
            int r6 = C3.d0.f1720a
            long r5 = (long) r5
            long r5 = r5 & r0
            return r5
        L12:
            int r6 = r6 - r2
            int r6 = r5.g(r6)
            int r5 = r5.g(r2)
            int r3 = C3.d0.f1720a
            long r3 = (long) r6
            long r3 = r3 & r0
            long r2 = r3 << r2
            long r5 = (long) r5
            long r5 = r5 & r0
            long r5 = r5 | r2
            return r5
    }

    public final void j(int r4, byte[] r5) {
            r3 = this;
            int r0 = r3.f1632c
            r1 = 0
            if (r0 != 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = r1
        L8:
            F3.m.y(r0)
            byte[] r0 = r3.f1630a
            int r2 = r3.f1631b
            java.lang.System.arraycopy(r0, r2, r5, r1, r4)
            int r5 = r3.f1631b
            int r5 = r5 + r4
            r3.f1631b = r5
            r3.a()
            return
    }

    public final void k(C3.K r3) {
            r2 = this;
            byte[] r0 = r3.f1638a
            int r1 = r3.f1640c
            r2.l(r0, r1)
            int r3 = r3.f1639b
            int r3 = r3 * 8
            r2.m(r3)
            return
    }

    public final void l(byte[] r1, int r2) {
            r0 = this;
            r0.f1630a = r1
            r1 = 0
            r0.f1631b = r1
            r0.f1632c = r1
            r0.f1633d = r2
            return
    }

    public final void m(int r2) {
            r1 = this;
            int r0 = r2 / 8
            r1.f1631b = r0
            int r0 = r0 * 8
            int r2 = r2 - r0
            r1.f1632c = r2
            r1.a()
            return
    }

    public final void n() {
            r2 = this;
            int r0 = r2.f1632c
            int r0 = r0 + 1
            r2.f1632c = r0
            r1 = 8
            if (r0 != r1) goto L13
            r0 = 0
            r2.f1632c = r0
            int r0 = r2.f1631b
            int r0 = r0 + 1
            r2.f1631b = r0
        L13:
            r2.a()
            return
    }

    public final void o(int r4) {
            r3 = this;
            int r0 = r4 / 8
            int r1 = r3.f1631b
            int r1 = r1 + r0
            r3.f1631b = r1
            int r2 = r3.f1632c
            int r0 = r0 * 8
            int r4 = r4 - r0
            int r4 = r4 + r2
            r3.f1632c = r4
            r0 = 7
            if (r4 <= r0) goto L1a
            int r1 = r1 + 1
            r3.f1631b = r1
            int r4 = r4 + (-8)
            r3.f1632c = r4
        L1a:
            r3.a()
            return
    }

    public final void p(int r2) {
            r1 = this;
            int r0 = r1.f1632c
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            F3.m.y(r0)
            int r0 = r1.f1631b
            int r0 = r0 + r2
            r1.f1631b = r0
            r1.a()
            return
    }
}
