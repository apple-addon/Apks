package p109ej;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f57366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f57367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f57368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.io.OutputStream f57369d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends java.io.IOException {
    }

    public e(java.io.OutputStream r1, byte[] r2) {
            r0 = this;
            r0.<init>()
            r0.f57369d = r1
            r0.f57366a = r2
            r1 = 0
            r0.f57368c = r1
            int r1 = r2.length
            r0.f57367b = r1
            return
    }

    public static int a(int r0, int r1) {
            int r0 = h(r0)
            int r1 = c(r1)
            int r1 = r1 + r0
            return r1
    }

    public static int b(int r0, int r1) {
            int r0 = h(r0)
            int r1 = c(r1)
            int r1 = r1 + r0
            return r1
    }

    public static int c(int r0) {
            if (r0 < 0) goto L7
            int r0 = f(r0)
            return r0
        L7:
            r0 = 10
            return r0
    }

    public static int d(int r0, p109ej.p r1) {
            int r0 = h(r0)
            int r1 = e(r1)
            int r1 = r1 + r0
            return r1
    }

    public static int e(p109ej.p r1) {
            int r1 = r1.getSerializedSize()
            int r0 = f(r1)
            int r0 = r0 + r1
            return r0
    }

    public static int f(int r1) {
            r0 = r1 & (-128(0xffffffffffffff80, float:NaN))
            if (r0 != 0) goto L6
            r1 = 1
            return r1
        L6:
            r0 = r1 & (-16384(0xffffffffffffc000, float:NaN))
            if (r0 != 0) goto Lc
            r1 = 2
            return r1
        Lc:
            r0 = -2097152(0xffffffffffe00000, float:NaN)
            r0 = r0 & r1
            if (r0 != 0) goto L13
            r1 = 3
            return r1
        L13:
            r0 = -268435456(0xfffffffff0000000, float:-1.5845633E29)
            r1 = r1 & r0
            if (r1 != 0) goto L1a
            r1 = 4
            return r1
        L1a:
            r1 = 5
            return r1
    }

    public static int g(long r4) {
            r0 = -128(0xffffffffffffff80, double:NaN)
            long r0 = r0 & r4
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Lb
            r4 = 1
            return r4
        Lb:
            r0 = -16384(0xffffffffffffc000, double:NaN)
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L14
            r4 = 2
            return r4
        L14:
            r0 = -2097152(0xffffffffffe00000, double:NaN)
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L1e
            r4 = 3
            return r4
        L1e:
            r0 = -268435456(0xfffffffff0000000, double:NaN)
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L28
            r4 = 4
            return r4
        L28:
            r0 = -34359738368(0xfffffff800000000, double:NaN)
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L34
            r4 = 5
            return r4
        L34:
            r0 = -4398046511104(0xfffffc0000000000, double:NaN)
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L40
            r4 = 6
            return r4
        L40:
            r0 = -562949953421312(0xfffe000000000000, double:NaN)
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L49
            r4 = 7
            return r4
        L49:
            r0 = -72057594037927936(0xff00000000000000, double:-5.486124068793689E303)
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L53
            r4 = 8
            return r4
        L53:
            r0 = -9223372036854775808
            long r4 = r4 & r0
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 != 0) goto L5d
            r4 = 9
            return r4
        L5d:
            r4 = 10
            return r4
    }

    public static int h(int r0) {
            int r0 = r0 << 3
            int r0 = f(r0)
            return r0
    }

    public static p109ej.e j(java.io.OutputStream r1, int r2) {
            ej.e r0 = new ej.e
            byte[] r2 = new byte[r2]
            r0.<init>(r1, r2)
            return r0
    }

    public final void i() throws java.io.IOException {
            r1 = this;
            java.io.OutputStream r0 = r1.f57369d
            if (r0 == 0) goto L7
            r1.k()
        L7:
            return
    }

    public final void k() throws java.io.IOException {
            r4 = this;
            java.io.OutputStream r0 = r4.f57369d
            if (r0 == 0) goto Lf
            byte[] r1 = r4.f57366a
            int r2 = r4.f57368c
            r3 = 0
            r0.write(r1, r3, r2)
            r4.f57368c = r3
            return
        Lf:
            ej.e$a r4 = new ej.e$a
            java.lang.String r0 = "CodedOutputStream was writing to a flat byte array and ran out of space."
            r4.<init>(r0)
            throw r4
    }

    public final void l(int r2, int r3) throws java.io.IOException {
            r1 = this;
            r0 = 0
            r1.x(r2, r0)
            r1.n(r3)
            return
    }

    public final void m(int r2, int r3) throws java.io.IOException {
            r1 = this;
            r0 = 0
            r1.x(r2, r0)
            r1.n(r3)
            return
    }

    public final void n(int r3) throws java.io.IOException {
            r2 = this;
            if (r3 < 0) goto L6
            r2.v(r3)
            return
        L6:
            long r0 = (long) r3
            r2.w(r0)
            return
    }

    public final void o(int r2, p109ej.p r3) throws java.io.IOException {
            r1 = this;
            r0 = 2
            r1.x(r2, r0)
            r1.p(r3)
            return
    }

    public final void p(p109ej.p r2) throws java.io.IOException {
            r1 = this;
            int r0 = r2.getSerializedSize()
            r1.v(r0)
            r2.a(r1)
            return
    }

    public final void q(int r3) throws java.io.IOException {
            r2 = this;
            byte r3 = (byte) r3
            int r0 = r2.f57368c
            int r1 = r2.f57367b
            if (r0 != r1) goto La
            r2.k()
        La:
            int r0 = r2.f57368c
            int r1 = r0 + 1
            r2.f57368c = r1
            byte[] r2 = r2.f57366a
            r2[r0] = r3
            return
    }

    public final void r(p109ej.c r7) throws java.io.IOException {
            r6 = this;
            int r0 = r7.size()
            int r1 = r6.f57368c
            int r2 = r6.f57367b
            int r3 = r2 - r1
            byte[] r4 = r6.f57366a
            r5 = 0
            if (r3 < r0) goto L18
            r7.f(r5, r1, r0, r4)
            int r7 = r6.f57368c
            int r7 = r7 + r0
            r6.f57368c = r7
            return
        L18:
            r7.f(r5, r1, r3, r4)
            int r0 = r0 - r3
            r6.f57368c = r2
            r6.k()
            if (r0 > r2) goto L29
            r7.f(r3, r5, r0, r4)
            r6.f57368c = r0
            goto L3c
        L29:
            if (r3 < 0) goto L59
            if (r0 < 0) goto L4b
            int r1 = r3 + r0
            int r2 = r7.size()
            if (r1 > r2) goto L3d
            if (r0 <= 0) goto L3c
            java.io.OutputStream r6 = r6.f57369d
            r7.F(r6, r3, r0)
        L3c:
            return
        L3d:
            java.lang.IndexOutOfBoundsException r6 = new java.lang.IndexOutOfBoundsException
            r7 = 39
            java.lang.String r0 = "Source end offset exceeded: "
            java.lang.String r7 = J3.C1358q.b(r7, r1, r0)
            r6.<init>(r7)
            throw r6
        L4b:
            java.lang.IndexOutOfBoundsException r6 = new java.lang.IndexOutOfBoundsException
            r7 = 23
            java.lang.String r1 = "Length < 0: "
            java.lang.String r7 = J3.C1358q.b(r7, r0, r1)
            r6.<init>(r7)
            throw r6
        L59:
            java.lang.IndexOutOfBoundsException r6 = new java.lang.IndexOutOfBoundsException
            r7 = 30
            java.lang.String r0 = "Source offset < 0: "
            java.lang.String r7 = J3.C1358q.b(r7, r3, r0)
            r6.<init>(r7)
            throw r6
    }

    public final void s(byte[] r7) throws java.io.IOException {
            r6 = this;
            int r0 = r7.length
            int r1 = r6.f57368c
            int r2 = r6.f57367b
            int r3 = r2 - r1
            byte[] r4 = r6.f57366a
            r5 = 0
            if (r3 < r0) goto L15
            java.lang.System.arraycopy(r7, r5, r4, r1, r0)
            int r7 = r6.f57368c
            int r7 = r7 + r0
            r6.f57368c = r7
            return
        L15:
            java.lang.System.arraycopy(r7, r5, r4, r1, r3)
            int r0 = r0 - r3
            r6.f57368c = r2
            r6.k()
            if (r0 > r2) goto L26
            java.lang.System.arraycopy(r7, r3, r4, r5, r0)
            r6.f57368c = r0
            goto L2b
        L26:
            java.io.OutputStream r6 = r6.f57369d
            r6.write(r7, r3, r0)
        L2b:
            return
    }

    public final void t(int r2) throws java.io.IOException {
            r1 = this;
            r0 = r2 & 255(0xff, float:3.57E-43)
            r1.q(r0)
            int r0 = r2 >> 8
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1.q(r0)
            int r0 = r2 >> 16
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1.q(r0)
            int r2 = r2 >> 24
            r2 = r2 & 255(0xff, float:3.57E-43)
            r1.q(r2)
            return
    }

    public final void u(long r3) throws java.io.IOException {
            r2 = this;
            int r0 = (int) r3
            r0 = r0 & 255(0xff, float:3.57E-43)
            r2.q(r0)
            r0 = 8
            long r0 = r3 >> r0
            int r0 = (int) r0
            r0 = r0 & 255(0xff, float:3.57E-43)
            r2.q(r0)
            r0 = 16
            long r0 = r3 >> r0
            int r0 = (int) r0
            r0 = r0 & 255(0xff, float:3.57E-43)
            r2.q(r0)
            r0 = 24
            long r0 = r3 >> r0
            int r0 = (int) r0
            r0 = r0 & 255(0xff, float:3.57E-43)
            r2.q(r0)
            r0 = 32
            long r0 = r3 >> r0
            int r0 = (int) r0
            r0 = r0 & 255(0xff, float:3.57E-43)
            r2.q(r0)
            r0 = 40
            long r0 = r3 >> r0
            int r0 = (int) r0
            r0 = r0 & 255(0xff, float:3.57E-43)
            r2.q(r0)
            r0 = 48
            long r0 = r3 >> r0
            int r0 = (int) r0
            r0 = r0 & 255(0xff, float:3.57E-43)
            r2.q(r0)
            r0 = 56
            long r3 = r3 >> r0
            int r3 = (int) r3
            r3 = r3 & 255(0xff, float:3.57E-43)
            r2.q(r3)
            return
    }

    public final void v(int r2) throws java.io.IOException {
            r1 = this;
        L0:
            r0 = r2 & (-128(0xffffffffffffff80, float:NaN))
            if (r0 != 0) goto L8
            r1.q(r2)
            return
        L8:
            r0 = r2 & 127(0x7f, float:1.78E-43)
            r0 = r0 | 128(0x80, float:1.8E-43)
            r1.q(r0)
            int r2 = r2 >>> 7
            goto L0
    }

    public final void w(long r5) throws java.io.IOException {
            r4 = this;
        L0:
            r0 = -128(0xffffffffffffff80, double:NaN)
            long r0 = r0 & r5
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Le
            int r5 = (int) r5
            r4.q(r5)
            return
        Le:
            int r0 = (int) r5
            r0 = r0 & 127(0x7f, float:1.78E-43)
            r0 = r0 | 128(0x80, float:1.8E-43)
            r4.q(r0)
            r0 = 7
            long r5 = r5 >>> r0
            goto L0
    }

    public final void x(int r1, int r2) throws java.io.IOException {
            r0 = this;
            int r1 = r1 << 3
            r1 = r1 | r2
            r0.v(r1)
            return
    }
}
