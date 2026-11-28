package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final char[] f1634d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final char[] f1635e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Uf.L<java.nio.charset.Charset> f1636f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicBoolean f1637g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f1638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1640c;

    static {
            r0 = 2
            char[] r0 = new char[r0]
            r0 = {x0030: FILL_ARRAY_DATA , data: [13, 10} // fill-array
            C3.K.f1634d = r0
            r0 = 1
            char[] r0 = new char[r0]
            r1 = 10
            r2 = 0
            r0[r2] = r1
            C3.K.f1635e = r0
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.US_ASCII
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_16
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_16BE
            java.nio.charset.Charset r4 = java.nio.charset.StandardCharsets.UTF_16LE
            r5 = 5
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1, r2, r3, r4}
            Uf.L r0 = Uf.L.u(r5, r0)
            C3.K.f1636f = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>()
            C3.K.f1637g = r0
            return
    }

    public K() {
            r1 = this;
            r1.<init>()
            byte[] r0 = C3.d0.f1725f
            r1.f1638a = r0
            return
    }

    public K(int r2) {
            r1 = this;
            r1.<init>()
            byte[] r0 = new byte[r2]
            r1.f1638a = r0
            r1.f1640c = r2
            return
    }

    public K(byte[] r1) {
            r0 = this;
            r0.<init>()
            r0.f1638a = r1
            int r1 = r1.length
            r0.f1640c = r1
            return
    }

    public K(byte[] r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f1638a = r1
            r0.f1640c = r2
            return
    }

    public static int b(int r2, int r3, int r4, int r5) {
            r2 = r2 & 7
            int r2 = r2 << 2
            r0 = r3 & 48
            int r0 = r0 >> 4
            r2 = r2 | r0
            long r0 = (long) r2
            byte r2 = W.K.c(r0)
            byte r3 = (byte) r3
            r3 = r3 & 15
            int r3 = r3 << 4
            byte r4 = (byte) r4
            r0 = r4 & 60
            int r0 = r0 >> 2
            r3 = r3 | r0
            long r0 = (long) r3
            byte r3 = W.K.c(r0)
            r4 = r4 & 3
            int r4 = r4 << 6
            byte r5 = (byte) r5
            r5 = r5 & 63
            r4 = r4 | r5
            long r4 = (long) r4
            byte r4 = W.K.c(r4)
            r5 = 0
            int r2 = Yf.b.k1(r5, r2, r3, r4)
            return r2
    }

    public static int d(java.nio.charset.Charset r2) {
            Uf.L<java.nio.charset.Charset> r0 = C3.K.f1636f
            boolean r0 = r0.contains(r2)
            java.lang.String r1 = "Unsupported charset: %s"
            F3.m.q(r0, r1, r2)
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L1e
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.US_ASCII
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L1c
            goto L1e
        L1c:
            r2 = 2
            return r2
        L1e:
            r2 = 1
            return r2
    }

    public static boolean e(byte r1) {
            r1 = r1 & 192(0xc0, float:2.69E-43)
            r0 = 128(0x80, float:1.8E-43)
            if (r1 != r0) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    public final int A() {
            r3 = this;
            r0 = 1
            r3.f(r0)
            byte[] r0 = r3.f1638a
            int r1 = r3.f1639b
            int r2 = r1 + 1
            r3.f1639b = r2
            r3 = r0[r1]
            r3 = r3 & 255(0xff, float:3.57E-43)
            return r3
    }

    public final int B() {
            r6 = this;
            r0 = 4
            r6.f(r0)
            byte[] r1 = r6.f1638a
            int r2 = r6.f1639b
            int r3 = r2 + 1
            r6.f1639b = r3
            r4 = r1[r2]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r4 = r4 << 8
            int r5 = r2 + 2
            r6.f1639b = r5
            r1 = r1[r3]
            r1 = r1 & 255(0xff, float:3.57E-43)
            r1 = r1 | r4
            int r2 = r2 + r0
            r6.f1639b = r2
            return r1
    }

    public final long C() {
            r11 = this;
            r0 = 4
            r11.f(r0)
            byte[] r1 = r11.f1638a
            int r2 = r11.f1639b
            int r3 = r2 + 1
            r11.f1639b = r3
            r4 = r1[r2]
            long r4 = (long) r4
            r6 = 255(0xff, double:1.26E-321)
            long r4 = r4 & r6
            r8 = 24
            long r4 = r4 << r8
            int r8 = r2 + 2
            r11.f1639b = r8
            r3 = r1[r3]
            long r9 = (long) r3
            long r9 = r9 & r6
            r3 = 16
            long r9 = r9 << r3
            long r3 = r4 | r9
            int r5 = r2 + 3
            r11.f1639b = r5
            r8 = r1[r8]
            long r8 = (long) r8
            long r8 = r8 & r6
            r10 = 8
            long r8 = r8 << r10
            long r3 = r3 | r8
            int r2 = r2 + r0
            r11.f1639b = r2
            r11 = r1[r5]
            long r0 = (long) r11
            long r0 = r0 & r6
            long r0 = r0 | r3
            return r0
    }

    public final int D() {
            r6 = this;
            r0 = 3
            r6.f(r0)
            byte[] r1 = r6.f1638a
            int r2 = r6.f1639b
            int r3 = r2 + 1
            r6.f1639b = r3
            r4 = r1[r2]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r4 = r4 << 16
            int r5 = r2 + 2
            r6.f1639b = r5
            r3 = r1[r3]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 8
            r3 = r3 | r4
            int r2 = r2 + r0
            r6.f1639b = r2
            r6 = r1[r5]
            r6 = r6 & 255(0xff, float:3.57E-43)
            r6 = r6 | r3
            return r6
    }

    public final int E() {
            r2 = this;
            int r2 = r2.m()
            if (r2 < 0) goto L7
            return r2
        L7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Top bit not zero: "
            java.lang.String r2 = F9.c.a(r2, r1)
            r0.<init>(r2)
            throw r0
    }

    public final int F() {
            r10 = this;
            r0 = 0
            r2 = 0
            r3 = r0
        L4:
            r5 = 9
            if (r2 >= r5) goto L2d
            int r5 = r10.f1639b
            int r6 = r10.f1640c
            if (r5 == r6) goto L25
            int r5 = r10.A()
            long r5 = (long) r5
            r7 = 127(0x7f, double:6.27E-322)
            long r7 = r7 & r5
            int r9 = r2 * 7
            long r7 = r7 << r9
            long r3 = r3 | r7
            r7 = 128(0x80, double:6.3E-322)
            long r5 = r5 & r7
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 != 0) goto L22
            goto L2d
        L22:
            int r2 = r2 + 1
            goto L4
        L25:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "Attempting to read a byte over the limit."
            r10.<init>(r0)
            throw r10
        L2d:
            int r10 = Yf.b.i1(r3)
            return r10
    }

    public final long G() {
            r4 = this;
            long r0 = r4.u()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 < 0) goto Lb
            return r0
        Lb:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r2 = "Top bit not zero: "
            java.lang.String r0 = C3.J.b(r0, r2)
            r4.<init>(r0)
            throw r4
    }

    public final int H() {
            r5 = this;
            r0 = 2
            r5.f(r0)
            byte[] r1 = r5.f1638a
            int r2 = r5.f1639b
            int r3 = r2 + 1
            r5.f1639b = r3
            r4 = r1[r2]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r4 = r4 << 8
            int r2 = r2 + r0
            r5.f1639b = r2
            r5 = r1[r3]
            r5 = r5 & 255(0xff, float:3.57E-43)
            r5 = r5 | r4
            return r5
    }

    public final long I() {
            r11 = this;
            r0 = 1
            r11.f(r0)
            byte[] r1 = r11.f1638a
            int r2 = r11.f1639b
            r1 = r1[r2]
            long r1 = (long) r1
            r3 = 7
            r4 = r3
        Ld:
            r5 = 6
            if (r4 < 0) goto L28
            int r6 = r0 << r4
            long r7 = (long) r6
            long r7 = r7 & r1
            r9 = 0
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 != 0) goto L25
            if (r4 >= r5) goto L21
            int r6 = r6 - r0
            long r6 = (long) r6
            long r1 = r1 & r6
            int r3 = r3 - r4
            goto L29
        L21:
            if (r4 != r3) goto L28
            r3 = r0
            goto L29
        L25:
            int r4 = r4 + (-1)
            goto Ld
        L28:
            r3 = 0
        L29:
            if (r3 == 0) goto L57
            r11.f(r3)
        L2e:
            if (r0 >= r3) goto L51
            byte[] r4 = r11.f1638a
            int r6 = r11.f1639b
            int r6 = r6 + r0
            r4 = r4[r6]
            r6 = r4 & 192(0xc0, float:2.69E-43)
            r7 = 128(0x80, float:1.8E-43)
            if (r6 != r7) goto L45
            long r1 = r1 << r5
            r4 = r4 & 63
            long r6 = (long) r4
            long r1 = r1 | r6
            int r0 = r0 + 1
            goto L2e
        L45:
            java.lang.NumberFormatException r11 = new java.lang.NumberFormatException
            java.lang.String r0 = "Invalid UTF-8 sequence continuation byte: "
            java.lang.String r0 = C3.J.b(r1, r0)
            r11.<init>(r0)
            throw r11
        L51:
            int r0 = r11.f1639b
            int r0 = r0 + r3
            r11.f1639b = r0
            return r1
        L57:
            java.lang.NumberFormatException r11 = new java.lang.NumberFormatException
            java.lang.String r0 = "Invalid UTF-8 sequence first byte: "
            java.lang.String r0 = C3.J.b(r1, r0)
            r11.<init>(r0)
            throw r11
    }

    public final java.nio.charset.Charset J() {
            r7 = this;
            int r0 = r7.a()
            r1 = 3
            if (r0 < r1) goto L27
            byte[] r0 = r7.f1638a
            int r2 = r7.f1639b
            r3 = r0[r2]
            r4 = -17
            if (r3 != r4) goto L27
            int r3 = r2 + 1
            r3 = r0[r3]
            r4 = -69
            if (r3 != r4) goto L27
            int r3 = r2 + 2
            r0 = r0[r3]
            r3 = -65
            if (r0 != r3) goto L27
            int r2 = r2 + r1
            r7.f1639b = r2
            java.nio.charset.Charset r7 = java.nio.charset.StandardCharsets.UTF_8
            return r7
        L27:
            int r0 = r7.a()
            r1 = 2
            if (r0 < r1) goto L52
            byte[] r0 = r7.f1638a
            int r2 = r7.f1639b
            r3 = r0[r2]
            r4 = -1
            r5 = -2
            if (r3 != r5) goto L44
            int r6 = r2 + 1
            r6 = r0[r6]
            if (r6 != r4) goto L44
            int r2 = r2 + r1
            r7.f1639b = r2
            java.nio.charset.Charset r7 = java.nio.charset.StandardCharsets.UTF_16BE
            return r7
        L44:
            if (r3 != r4) goto L52
            int r3 = r2 + 1
            r0 = r0[r3]
            if (r0 != r5) goto L52
            int r2 = r2 + r1
            r7.f1639b = r2
            java.nio.charset.Charset r7 = java.nio.charset.StandardCharsets.UTF_16LE
            return r7
        L52:
            r7 = 0
            return r7
    }

    public final void K(int r3) {
            r2 = this;
            byte[] r0 = r2.f1638a
            int r1 = r0.length
            if (r1 >= r3) goto L7
            byte[] r0 = new byte[r3]
        L7:
            r2.L(r0, r3)
            return
    }

    public final void L(byte[] r1, int r2) {
            r0 = this;
            r0.f1638a = r1
            r0.f1640c = r2
            r1 = 0
            r0.f1639b = r1
            return
    }

    public final void M(int r2) {
            r1 = this;
            if (r2 < 0) goto L9
            byte[] r0 = r1.f1638a
            int r0 = r0.length
            if (r2 > r0) goto L9
            r0 = 1
            goto La
        L9:
            r0 = 0
        La:
            F3.m.n(r0)
            r1.f1640c = r2
            return
    }

    public final void N(int r2) {
            r1 = this;
            if (r2 < 0) goto L8
            int r0 = r1.f1640c
            if (r2 > r0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            F3.m.n(r0)
            r1.f1639b = r2
            return
    }

    public final void O(int r2) {
            r1 = this;
            int r0 = r1.f1639b
            int r0 = r0 + r2
            r1.N(r0)
            return
    }

    public final int a() {
            r1 = this;
            int r0 = r1.f1640c
            int r1 = r1.f1639b
            int r0 = r0 - r1
            r1 = 0
            int r1 = java.lang.Math.max(r0, r1)
            return r1
    }

    public final void c(int r3) {
            r2 = this;
            byte[] r0 = r2.f1638a
            int r1 = r0.length
            if (r3 <= r1) goto Lb
            byte[] r3 = java.util.Arrays.copyOf(r0, r3)
            r2.f1638a = r3
        Lb:
            return
    }

    public final void f(int r4) {
            r3 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = C3.K.f1637g
            boolean r0 = r0.get()
            if (r0 == 0) goto L28
            int r0 = r3.a()
            if (r0 < r4) goto Lf
            goto L28
        Lf:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "bytesNeeded= "
            java.lang.String r2 = ", bytesLeft="
            java.lang.StringBuilder r4 = J3.C1334e.c(r4, r1, r2)
            int r3 = r3.a()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r0.<init>(r3)
            throw r0
        L28:
            return
    }

    public final char g(int r2, java.nio.ByteOrder r3) {
            r1 = this;
            r0 = 2
            r1.f(r0)
            java.nio.ByteOrder r0 = java.nio.ByteOrder.BIG_ENDIAN
            if (r3 != r0) goto L1a
            byte[] r3 = r1.f1638a
            int r1 = r1.f1639b
            int r1 = r1 + r2
            r2 = r3[r1]
            int r1 = r1 + 1
            r1 = r3[r1]
        L13:
            int r2 = r2 << 8
            r1 = r1 & 255(0xff, float:3.57E-43)
            r1 = r1 | r2
            char r1 = (char) r1
            return r1
        L1a:
            byte[] r3 = r1.f1638a
            int r1 = r1.f1639b
            int r1 = r1 + r2
            int r2 = r1 + 1
            r2 = r3[r2]
            r1 = r3[r1]
            goto L13
    }

    public final int h(java.nio.charset.Charset r8) {
            r7 = this;
            Uf.L<java.nio.charset.Charset> r0 = C3.K.f1636f
            boolean r0 = r0.contains(r8)
            java.lang.String r1 = "Unsupported charset: %s"
            F3.m.q(r0, r1, r8)
            int r0 = r7.a()
            int r1 = d(r8)
            if (r0 < r1) goto L142
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.US_ASCII
            boolean r0 = r8.equals(r0)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L2f
            byte[] r8 = r7.f1638a
            int r7 = r7.f1639b
            r7 = r8[r7]
            r8 = r7 & 128(0x80, float:1.8E-43)
            if (r8 == 0) goto L2b
            goto Ld2
        L2b:
            r7 = r7 & 255(0xff, float:3.57E-43)
            goto L13e
        L2f:
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
            boolean r0 = r8.equals(r0)
            r3 = 2
            r4 = 4
            if (r0 == 0) goto L115
            byte[] r8 = r7.f1638a
            int r0 = r7.f1639b
            r8 = r8[r0]
            r0 = r8 & 128(0x80, float:1.8E-43)
            r5 = 3
            if (r0 != 0) goto L47
            r8 = r1
            goto Lca
        L47:
            r0 = 224(0xe0, float:3.14E-43)
            r8 = r8 & r0
            r6 = 192(0xc0, float:2.69E-43)
            if (r8 != r6) goto L63
            int r8 = r7.a()
            if (r8 < r3) goto L63
            byte[] r8 = r7.f1638a
            int r6 = r7.f1639b
            int r6 = r6 + r1
            r8 = r8[r6]
            boolean r8 = e(r8)
            if (r8 == 0) goto L63
            r8 = r3
            goto Lca
        L63:
            byte[] r8 = r7.f1638a
            int r6 = r7.f1639b
            r8 = r8[r6]
            r6 = 240(0xf0, float:3.36E-43)
            r8 = r8 & r6
            if (r8 != r0) goto L90
            int r8 = r7.a()
            if (r8 < r5) goto L90
            byte[] r8 = r7.f1638a
            int r0 = r7.f1639b
            int r0 = r0 + r1
            r8 = r8[r0]
            boolean r8 = e(r8)
            if (r8 == 0) goto L90
            byte[] r8 = r7.f1638a
            int r0 = r7.f1639b
            int r0 = r0 + r3
            r8 = r8[r0]
            boolean r8 = e(r8)
            if (r8 == 0) goto L90
            r8 = r5
            goto Lca
        L90:
            byte[] r8 = r7.f1638a
            int r0 = r7.f1639b
            r8 = r8[r0]
            r8 = r8 & 248(0xf8, float:3.48E-43)
            if (r8 != r6) goto Lc9
            int r8 = r7.a()
            if (r8 < r4) goto Lc9
            byte[] r8 = r7.f1638a
            int r0 = r7.f1639b
            int r0 = r0 + r1
            r8 = r8[r0]
            boolean r8 = e(r8)
            if (r8 == 0) goto Lc9
            byte[] r8 = r7.f1638a
            int r0 = r7.f1639b
            int r0 = r0 + r3
            r8 = r8[r0]
            boolean r8 = e(r8)
            if (r8 == 0) goto Lc9
            byte[] r8 = r7.f1638a
            int r0 = r7.f1639b
            int r0 = r0 + r5
            r8 = r8[r0]
            boolean r8 = e(r8)
            if (r8 == 0) goto Lc9
            r8 = r4
            goto Lca
        Lc9:
            r8 = r2
        Lca:
            if (r8 == r1) goto L10c
            if (r8 == r3) goto Lfe
            if (r8 == r5) goto Lea
            if (r8 == r4) goto Ld3
        Ld2:
            return r2
        Ld3:
            byte[] r0 = r7.f1638a
            int r7 = r7.f1639b
            r1 = r0[r7]
            int r2 = r7 + 1
            r2 = r0[r2]
            int r3 = r7 + 2
            r3 = r0[r3]
            int r7 = r7 + r5
            r7 = r0[r7]
            int r7 = b(r1, r2, r3, r7)
        Le8:
            r1 = r8
            goto L13e
        Lea:
            byte[] r0 = r7.f1638a
            int r7 = r7.f1639b
            r1 = r0[r7]
            r1 = r1 & 15
            int r4 = r7 + 1
            r4 = r0[r4]
            int r7 = r7 + r3
            r7 = r0[r7]
            int r7 = b(r2, r1, r4, r7)
            goto Le8
        Lfe:
            byte[] r0 = r7.f1638a
            int r7 = r7.f1639b
            r3 = r0[r7]
            int r7 = r7 + r1
            r7 = r0[r7]
            int r7 = b(r2, r2, r3, r7)
            goto Le8
        L10c:
            byte[] r0 = r7.f1638a
            int r7 = r7.f1639b
            r7 = r0[r7]
            r7 = r7 & 255(0xff, float:3.57E-43)
            goto Le8
        L115:
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_16LE
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L120
            java.nio.ByteOrder r8 = java.nio.ByteOrder.LITTLE_ENDIAN
            goto L122
        L120:
            java.nio.ByteOrder r8 = java.nio.ByteOrder.BIG_ENDIAN
        L122:
            char r0 = r7.g(r2, r8)
            boolean r1 = java.lang.Character.isHighSurrogate(r0)
            if (r1 == 0) goto L13c
            int r1 = r7.a()
            if (r1 < r4) goto L13c
            char r7 = r7.g(r3, r8)
            int r7 = java.lang.Character.toCodePoint(r0, r7)
            r1 = r4
            goto L13e
        L13c:
            r7 = r0
            r1 = r3
        L13e:
            int r7 = r7 << 8
            r7 = r7 | r1
            return r7
        L142:
            java.lang.IndexOutOfBoundsException r8 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "position="
            r0.<init>(r1)
            int r1 = r7.f1639b
            r0.append(r1)
            java.lang.String r1 = ", limit="
            r0.append(r1)
            int r7 = r7.f1640c
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            r8.<init>(r7)
            throw r8
    }

    public final int i() {
            r3 = this;
            int r0 = r3.a()
            r1 = 4
            if (r0 < r1) goto L11
            int r0 = r3.m()
            int r2 = r3.f1639b
            int r2 = r2 - r1
            r3.f1639b = r2
            return r0
        L11:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "position="
            r1.<init>(r2)
            int r2 = r3.f1639b
            r1.append(r2)
            java.lang.String r2 = ", limit="
            r1.append(r2)
            int r3 = r3.f1640c
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public final int j() {
            r1 = this;
            r0 = 1
            r1.f(r0)
            byte[] r0 = r1.f1638a
            int r1 = r1.f1639b
            r1 = r0[r1]
            r1 = r1 & 255(0xff, float:3.57E-43)
            return r1
    }

    public final void k(byte[] r3, int r4, int r5) {
            r2 = this;
            r2.f(r5)
            byte[] r0 = r2.f1638a
            int r1 = r2.f1639b
            java.lang.System.arraycopy(r0, r1, r3, r4, r5)
            int r3 = r2.f1639b
            int r3 = r3 + r5
            r2.f1639b = r3
            return
    }

    public final char l(java.nio.charset.Charset r8, char[] r9) {
            r7 = this;
            int r0 = r7.a()
            int r1 = d(r8)
            r2 = 0
            if (r0 >= r1) goto Lc
            goto L58
        Lc:
            int r8 = r7.h(r8)
            if (r8 != 0) goto L13
            goto L58
        L13:
            int r0 = r8 >>> 8
            long r0 = (long) r0
            r3 = 32
            long r3 = r0 >> r3
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r4 = 1
            if (r3 != 0) goto L23
            r3 = r4
            goto L24
        L23:
            r3 = r2
        L24:
            java.lang.String r5 = "out of range: %s"
            F3.m.o(r3, r5, r0)
            int r0 = (int) r0
            boolean r1 = java.lang.Character.isSupplementaryCodePoint(r0)
            if (r1 == 0) goto L31
            goto L58
        L31:
            long r0 = (long) r0
            int r3 = (int) r0
            char r3 = (char) r3
            long r5 = (long) r3
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 != 0) goto L3a
            goto L3b
        L3a:
            r4 = r2
        L3b:
            java.lang.String r5 = "Out of range: %s"
            F3.m.o(r4, r5, r0)
            int r0 = r9.length
            r1 = r2
        L42:
            if (r1 >= r0) goto L58
            char r4 = r9[r1]
            if (r4 != r3) goto L55
            int r9 = r7.f1639b
            r8 = r8 & 255(0xff, float:3.57E-43)
            long r0 = (long) r8
            int r8 = Yf.b.i1(r0)
            int r8 = r8 + r9
            r7.f1639b = r8
            return r3
        L55:
            int r1 = r1 + 1
            goto L42
        L58:
            return r2
    }

    public final int m() {
            r6 = this;
            r0 = 4
            r6.f(r0)
            byte[] r1 = r6.f1638a
            int r2 = r6.f1639b
            int r3 = r2 + 1
            r6.f1639b = r3
            r4 = r1[r2]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r4 = r4 << 24
            int r5 = r2 + 2
            r6.f1639b = r5
            r3 = r1[r3]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 16
            r3 = r3 | r4
            int r4 = r2 + 3
            r6.f1639b = r4
            r5 = r1[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r5 = r5 << 8
            r3 = r3 | r5
            int r2 = r2 + r0
            r6.f1639b = r2
            r6 = r1[r4]
            r6 = r6 & 255(0xff, float:3.57E-43)
            r6 = r6 | r3
            return r6
    }

    public final java.lang.String n(java.nio.charset.Charset r5) {
            r4 = this;
            Uf.L<java.nio.charset.Charset> r0 = C3.K.f1636f
            boolean r0 = r0.contains(r5)
            java.lang.String r1 = "Unsupported charset: %s"
            F3.m.q(r0, r1, r5)
            int r0 = r4.a()
            if (r0 != 0) goto L13
            r4 = 0
            return r4
        L13:
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.US_ASCII
            boolean r1 = r5.equals(r0)
            if (r1 != 0) goto L1e
            r4.J()
        L1e:
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L5c
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L2d
            goto L5c
        L2d:
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_16
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L5a
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_16LE
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L5a
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_16BE
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L46
            goto L5a
        L46:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unsupported charset: "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r4.<init>(r5)
            throw r4
        L5a:
            r0 = 2
            goto L5d
        L5c:
            r0 = 1
        L5d:
            int r1 = r4.f1639b
        L5f:
            int r2 = r4.f1640c
            int r3 = r0 + (-1)
            int r3 = r2 - r3
            if (r1 >= r3) goto Lbe
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_8
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L77
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.US_ASCII
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L82
        L77:
            byte[] r2 = r4.f1638a
            r2 = r2[r1]
            boolean r2 = C3.d0.K(r2)
            if (r2 == 0) goto L82
            goto Lbf
        L82:
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_16
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L92
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_16BE
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto La3
        L92:
            byte[] r2 = r4.f1638a
            r3 = r2[r1]
            if (r3 != 0) goto La3
            int r3 = r1 + 1
            r2 = r2[r3]
            boolean r2 = C3.d0.K(r2)
            if (r2 == 0) goto La3
            goto Lbf
        La3:
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_16LE
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto Lbc
            byte[] r2 = r4.f1638a
            int r3 = r1 + 1
            r3 = r2[r3]
            if (r3 != 0) goto Lbc
            r2 = r2[r1]
            boolean r2 = C3.d0.K(r2)
            if (r2 == 0) goto Lbc
            goto Lbf
        Lbc:
            int r1 = r1 + r0
            goto L5f
        Lbe:
            r1 = r2
        Lbf:
            int r0 = r4.f1639b
            int r1 = r1 - r0
            java.lang.String r0 = r4.y(r1, r5)
            int r1 = r4.f1639b
            int r2 = r4.f1640c
            if (r1 != r2) goto Lcd
            goto Ldc
        Lcd:
            char[] r1 = C3.K.f1634d
            char r1 = r4.l(r5, r1)
            r2 = 13
            if (r1 != r2) goto Ldc
            char[] r1 = C3.K.f1635e
            r4.l(r5, r1)
        Ldc:
            return r0
    }

    public final int o() {
            r6 = this;
            r0 = 4
            r6.f(r0)
            byte[] r1 = r6.f1638a
            int r2 = r6.f1639b
            int r3 = r2 + 1
            r6.f1639b = r3
            r4 = r1[r2]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r5 = r2 + 2
            r6.f1639b = r5
            r3 = r1[r3]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 8
            r3 = r3 | r4
            int r4 = r2 + 3
            r6.f1639b = r4
            r5 = r1[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r5 = r5 << 16
            r3 = r3 | r5
            int r2 = r2 + r0
            r6.f1639b = r2
            r6 = r1[r4]
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r6 = r6 << 24
            r6 = r6 | r3
            return r6
    }

    public final long p() {
            r11 = this;
            r0 = 8
            r11.f(r0)
            byte[] r1 = r11.f1638a
            int r2 = r11.f1639b
            int r3 = r2 + 1
            r11.f1639b = r3
            r4 = r1[r2]
            long r4 = (long) r4
            r6 = 255(0xff, double:1.26E-321)
            long r4 = r4 & r6
            int r8 = r2 + 2
            r11.f1639b = r8
            r3 = r1[r3]
            long r9 = (long) r3
            long r9 = r9 & r6
            long r9 = r9 << r0
            long r3 = r4 | r9
            int r5 = r2 + 3
            r11.f1639b = r5
            r8 = r1[r8]
            long r8 = (long) r8
            long r8 = r8 & r6
            r10 = 16
            long r8 = r8 << r10
            long r3 = r3 | r8
            int r8 = r2 + 4
            r11.f1639b = r8
            r5 = r1[r5]
            long r9 = (long) r5
            long r9 = r9 & r6
            r5 = 24
            long r9 = r9 << r5
            long r3 = r3 | r9
            int r5 = r2 + 5
            r11.f1639b = r5
            r8 = r1[r8]
            long r8 = (long) r8
            long r8 = r8 & r6
            r10 = 32
            long r8 = r8 << r10
            long r3 = r3 | r8
            int r8 = r2 + 6
            r11.f1639b = r8
            r5 = r1[r5]
            long r9 = (long) r5
            long r9 = r9 & r6
            r5 = 40
            long r9 = r9 << r5
            long r3 = r3 | r9
            int r5 = r2 + 7
            r11.f1639b = r5
            r8 = r1[r8]
            long r8 = (long) r8
            long r8 = r8 & r6
            r10 = 48
            long r8 = r8 << r10
            long r3 = r3 | r8
            int r2 = r2 + r0
            r11.f1639b = r2
            r11 = r1[r5]
            long r0 = (long) r11
            long r0 = r0 & r6
            r11 = 56
            long r0 = r0 << r11
            long r0 = r0 | r3
            return r0
    }

    public final short q() {
            r5 = this;
            r0 = 2
            r5.f(r0)
            byte[] r1 = r5.f1638a
            int r2 = r5.f1639b
            int r3 = r2 + 1
            r5.f1639b = r3
            r4 = r1[r2]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r2 = r2 + r0
            r5.f1639b = r2
            r5 = r1[r3]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r5 = r5 << 8
            r5 = r5 | r4
            short r5 = (short) r5
            return r5
    }

    public final long r() {
            r11 = this;
            r0 = 4
            r11.f(r0)
            byte[] r1 = r11.f1638a
            int r2 = r11.f1639b
            int r3 = r2 + 1
            r11.f1639b = r3
            r4 = r1[r2]
            long r4 = (long) r4
            r6 = 255(0xff, double:1.26E-321)
            long r4 = r4 & r6
            int r8 = r2 + 2
            r11.f1639b = r8
            r3 = r1[r3]
            long r9 = (long) r3
            long r9 = r9 & r6
            r3 = 8
            long r9 = r9 << r3
            long r3 = r4 | r9
            int r5 = r2 + 3
            r11.f1639b = r5
            r8 = r1[r8]
            long r8 = (long) r8
            long r8 = r8 & r6
            r10 = 16
            long r8 = r8 << r10
            long r3 = r3 | r8
            int r2 = r2 + r0
            r11.f1639b = r2
            r11 = r1[r5]
            long r0 = (long) r11
            long r0 = r0 & r6
            r11 = 24
            long r0 = r0 << r11
            long r0 = r0 | r3
            return r0
    }

    public final int s() {
            r2 = this;
            int r2 = r2.o()
            if (r2 < 0) goto L7
            return r2
        L7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Top bit not zero: "
            java.lang.String r2 = F9.c.a(r2, r1)
            r0.<init>(r2)
            throw r0
    }

    public final int t() {
            r5 = this;
            r0 = 2
            r5.f(r0)
            byte[] r1 = r5.f1638a
            int r2 = r5.f1639b
            int r3 = r2 + 1
            r5.f1639b = r3
            r4 = r1[r2]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r2 = r2 + r0
            r5.f1639b = r2
            r5 = r1[r3]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r5 = r5 << 8
            r5 = r5 | r4
            return r5
    }

    public final long u() {
            r11 = this;
            r0 = 8
            r11.f(r0)
            byte[] r1 = r11.f1638a
            int r2 = r11.f1639b
            int r3 = r2 + 1
            r11.f1639b = r3
            r4 = r1[r2]
            long r4 = (long) r4
            r6 = 255(0xff, double:1.26E-321)
            long r4 = r4 & r6
            r8 = 56
            long r4 = r4 << r8
            int r8 = r2 + 2
            r11.f1639b = r8
            r3 = r1[r3]
            long r9 = (long) r3
            long r9 = r9 & r6
            r3 = 48
            long r9 = r9 << r3
            long r3 = r4 | r9
            int r5 = r2 + 3
            r11.f1639b = r5
            r8 = r1[r8]
            long r8 = (long) r8
            long r8 = r8 & r6
            r10 = 40
            long r8 = r8 << r10
            long r3 = r3 | r8
            int r8 = r2 + 4
            r11.f1639b = r8
            r5 = r1[r5]
            long r9 = (long) r5
            long r9 = r9 & r6
            r5 = 32
            long r9 = r9 << r5
            long r3 = r3 | r9
            int r5 = r2 + 5
            r11.f1639b = r5
            r8 = r1[r8]
            long r8 = (long) r8
            long r8 = r8 & r6
            r10 = 24
            long r8 = r8 << r10
            long r3 = r3 | r8
            int r8 = r2 + 6
            r11.f1639b = r8
            r5 = r1[r5]
            long r9 = (long) r5
            long r9 = r9 & r6
            r5 = 16
            long r9 = r9 << r5
            long r3 = r3 | r9
            int r5 = r2 + 7
            r11.f1639b = r5
            r8 = r1[r8]
            long r8 = (long) r8
            long r8 = r8 & r6
            long r8 = r8 << r0
            long r3 = r3 | r8
            int r2 = r2 + r0
            r11.f1639b = r2
            r11 = r1[r5]
            long r0 = (long) r11
            long r0 = r0 & r6
            long r0 = r0 | r3
            return r0
    }

    public final java.lang.String v() {
            r6 = this;
            int r0 = r6.a()
            if (r0 != 0) goto L8
            r6 = 0
            return r6
        L8:
            int r0 = r6.f1639b
        La:
            int r1 = r6.f1640c
            if (r0 >= r1) goto L17
            byte[] r1 = r6.f1638a
            r1 = r1[r0]
            if (r1 == 0) goto L17
            int r0 = r0 + 1
            goto La
        L17:
            byte[] r1 = r6.f1638a
            int r2 = r6.f1639b
            int r3 = r0 - r2
            int r4 = C3.d0.f1720a
            java.lang.String r4 = new java.lang.String
            java.nio.charset.Charset r5 = java.nio.charset.StandardCharsets.UTF_8
            r4.<init>(r1, r2, r3, r5)
            r6.f1639b = r0
            int r1 = r6.f1640c
            if (r0 >= r1) goto L30
            int r0 = r0 + 1
            r6.f1639b = r0
        L30:
            return r4
    }

    public final java.lang.String w(int r6) {
            r5 = this;
            r5.f(r6)
            if (r6 != 0) goto L8
            java.lang.String r5 = ""
            return r5
        L8:
            int r0 = r5.f1639b
            int r1 = r0 + r6
            int r1 = r1 + (-1)
            int r2 = r5.f1640c
            if (r1 >= r2) goto L1b
            byte[] r2 = r5.f1638a
            r1 = r2[r1]
            if (r1 != 0) goto L1b
            int r1 = r6 + (-1)
            goto L1c
        L1b:
            r1 = r6
        L1c:
            byte[] r2 = r5.f1638a
            int r3 = C3.d0.f1720a
            java.lang.String r3 = new java.lang.String
            java.nio.charset.Charset r4 = java.nio.charset.StandardCharsets.UTF_8
            r3.<init>(r2, r0, r1, r4)
            int r0 = r5.f1639b
            int r0 = r0 + r6
            r5.f1639b = r0
            return r3
    }

    public final short x() {
            r5 = this;
            r0 = 2
            r5.f(r0)
            byte[] r1 = r5.f1638a
            int r2 = r5.f1639b
            int r3 = r2 + 1
            r5.f1639b = r3
            r4 = r1[r2]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r4 = r4 << 8
            int r2 = r2 + r0
            r5.f1639b = r2
            r5 = r1[r3]
            r5 = r5 & 255(0xff, float:3.57E-43)
            r5 = r5 | r4
            short r5 = (short) r5
            return r5
    }

    public final java.lang.String y(int r4, java.nio.charset.Charset r5) {
            r3 = this;
            r3.f(r4)
            java.lang.String r0 = new java.lang.String
            byte[] r1 = r3.f1638a
            int r2 = r3.f1639b
            r0.<init>(r1, r2, r4, r5)
            int r5 = r3.f1639b
            int r5 = r5 + r4
            r3.f1639b = r5
            return r0
    }

    public final int z() {
            r3 = this;
            int r0 = r3.A()
            int r1 = r3.A()
            int r2 = r3.A()
            int r3 = r3.A()
            int r0 = r0 << 21
            int r1 = r1 << 14
            r0 = r0 | r1
            int r1 = r2 << 7
            r0 = r0 | r1
            r3 = r3 | r0
            return r3
    }
}
