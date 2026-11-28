package F3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m implements Ng.f, Re.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3757a;

    public /* synthetic */ m(int r1) {
            r0 = this;
            r0.f3757a = r1
            r0.<init>()
            return
    }

    public static final long A(long r9, long r11) {
            W0.c r0 = V0.C2558y.f(r11)
            long r9 = V0.C2558y.a(r9, r0)
            float r0 = V0.C2558y.d(r11)
            float r1 = V0.C2558y.d(r9)
            r2 = 1065353216(0x3f800000, float:1.0)
            float r2 = r2 - r1
            float r3 = r0 * r2
            float r3 = r3 + r1
            float r4 = V0.C2558y.h(r9)
            float r5 = V0.C2558y.h(r11)
            r6 = 0
            int r7 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r7 != 0) goto L25
            r5 = r6
            goto L2a
        L25:
            float r4 = r4 * r1
            float r5 = r5 * r0
            float r5 = r5 * r2
            float r5 = r5 + r4
            float r5 = r5 / r3
        L2a:
            float r4 = V0.C2558y.g(r9)
            float r8 = V0.C2558y.g(r11)
            if (r7 != 0) goto L36
            r8 = r6
            goto L3b
        L36:
            float r4 = r4 * r1
            float r8 = r8 * r0
            float r8 = r8 * r2
            float r8 = r8 + r4
            float r8 = r8 / r3
        L3b:
            float r9 = V0.C2558y.e(r9)
            float r10 = V0.C2558y.e(r11)
            if (r7 != 0) goto L46
            goto L4c
        L46:
            float r9 = r9 * r1
            float r10 = r10 * r0
            float r10 = r10 * r2
            float r10 = r10 + r9
            float r6 = r10 / r3
        L4c:
            W0.c r9 = V0.C2558y.f(r11)
            long r9 = h(r5, r8, r6, r3, r9)
            return r9
    }

    public static java.lang.Object B(int r3) {
            r0 = 2
            if (r3 < r0) goto L1e
            r0 = 1073741824(0x40000000, float:2.0)
            if (r3 > r0) goto L1e
            int r0 = java.lang.Integer.highestOneBit(r3)
            if (r0 != r3) goto L1e
            r0 = 256(0x100, float:3.59E-43)
            if (r3 > r0) goto L14
            byte[] r3 = new byte[r3]
            return r3
        L14:
            r0 = 65536(0x10000, float:9.1835E-41)
            if (r3 > r0) goto L1b
            short[] r3 = new short[r3]
            return r3
        L1b:
            int[] r3 = new int[r3]
            return r3
        L1e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r1 = 52
            java.lang.String r2 = "must be power of 2 between 2^1 and 2^30: "
            java.lang.String r3 = J3.C1358q.b(r1, r3, r2)
            r0.<init>(r3)
            throw r0
    }

    public static final long C(long r9, long r11, float r13) {
            W0.l r0 = W0.e.f24683x
            long r9 = V0.C2558y.a(r9, r0)
            long r1 = V0.C2558y.a(r11, r0)
            float r3 = V0.C2558y.d(r9)
            float r4 = V0.C2558y.h(r9)
            float r5 = V0.C2558y.g(r9)
            float r9 = V0.C2558y.e(r9)
            float r10 = V0.C2558y.d(r1)
            float r6 = V0.C2558y.h(r1)
            float r7 = V0.C2558y.g(r1)
            float r1 = V0.C2558y.e(r1)
            r2 = 0
            int r8 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r8 >= 0) goto L30
            r13 = r2
        L30:
            r2 = 1065353216(0x3f800000, float:1.0)
            int r8 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r8 <= 0) goto L37
            r13 = r2
        L37:
            float r2 = O1.q.m(r4, r6, r13)
            float r4 = O1.q.m(r5, r7, r13)
            float r9 = O1.q.m(r9, r1, r13)
            float r10 = O1.q.m(r3, r10, r13)
            long r9 = h(r2, r4, r9, r10, r0)
            W0.c r11 = V0.C2558y.f(r11)
            long r9 = V0.C2558y.a(r9, r11)
            return r9
    }

    public static final float D(long r7) {
            W0.c r0 = V0.C2558y.f(r7)
            long r1 = r0.f24660b
            long r3 = W0.b.f24654a
            boolean r1 = W0.b.a(r1, r3)
            if (r1 != 0) goto L25
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "The specified color must be encoded in an RGB color space. The supplied color space is "
            r1.<init>(r2)
            long r2 = r0.f24660b
            java.lang.String r2 = W0.b.b(r2)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            V0.Q.a(r1)
        L25:
            W0.o r0 = (W0.o) r0
            float r1 = V0.C2558y.h(r7)
            double r1 = (double) r1
            J4.L0 r0 = r0.f24716p
            double r1 = r0.h(r1)
            float r3 = V0.C2558y.g(r7)
            double r3 = (double) r3
            double r3 = r0.h(r3)
            float r7 = V0.C2558y.e(r7)
            double r7 = (double) r7
            double r7 = r0.h(r7)
            r5 = 4596827742536767164(0x3fcb367a0f9096bc, double:0.2126)
            double r1 = r1 * r5
            r5 = 4604617168452267173(0x3fe6e2eb1c432ca5, double:0.7152)
            double r3 = r3 * r5
            double r3 = r3 + r1
            r0 = 4589866978952703325(0x3fb27bb2fec56d5d, double:0.0722)
            double r7 = r7 * r0
            double r7 = r7 + r3
            float r7 = (float) r7
            r8 = 0
            int r0 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r0 >= 0) goto L5f
            r7 = r8
        L5f:
            r8 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r0 <= 0) goto L66
            return r8
        L66:
            return r7
    }

    public static int E(int r1, int r2, int r3) {
            int r0 = ~r3
            r1 = r1 & r0
            r2 = r2 & r3
            r1 = r1 | r2
            return r1
    }

    public static int F(int r1) {
            r0 = 32
            if (r1 >= r0) goto L6
            r0 = 4
            goto L7
        L6:
            r0 = 2
        L7:
            int r1 = r1 + 1
            int r1 = r1 * r0
            return r1
    }

    public static final byte[] G(java.io.InputStream r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            int r1 = r4.available()
            r2 = 8192(0x2000, float:1.148E-41)
            int r1 = java.lang.Math.max(r2, r1)
            r0.<init>(r1)
            byte[] r1 = new byte[r2]
            int r2 = r4.read(r1)
        L1a:
            if (r2 < 0) goto L25
            r3 = 0
            r0.write(r1, r3, r2)
            int r2 = r4.read(r1)
            goto L1a
        L25:
            byte[] r4 = r0.toByteArray()
            java.lang.String r0 = "toByteArray(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            return r4
    }

    public static int H(java.lang.Object r9, java.lang.Object r10, int r11, java.lang.Object r12, int[] r13, java.lang.Object[] r14, java.lang.Object[] r15) {
            int r0 = Bd.c.o(r9)
            r1 = r0 & r11
            int r2 = J(r1, r12)
            r3 = -1
            if (r2 != 0) goto Le
            goto L40
        Le:
            int r4 = ~r11
            r0 = r0 & r4
            r5 = r3
        L11:
            int r2 = r2 + (-1)
            r6 = r13[r2]
            r7 = r6 & r4
            if (r7 != r0) goto L3c
            r7 = r14[r2]
            boolean r7 = p242la.C5335f0.r(r9, r7)
            if (r7 == 0) goto L3c
            if (r15 == 0) goto L2b
            r7 = r15[r2]
            boolean r7 = p242la.C5335f0.r(r10, r7)
            if (r7 == 0) goto L3c
        L2b:
            r9 = r6 & r11
            if (r5 != r3) goto L33
            K(r1, r9, r12)
            return r2
        L33:
            r10 = r13[r5]
            int r9 = E(r10, r9, r11)
            r13[r5] = r9
            return r2
        L3c:
            r5 = r6 & r11
            if (r5 != 0) goto L41
        L40:
            return r3
        L41:
            r8 = r5
            r5 = r2
            r2 = r8
            goto L11
    }

    public static final O0.i I(O0.i r9, float r10, float r11) {
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r1 != 0) goto Lb
            int r0 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r0 != 0) goto Lb
            return r9
        Lb:
            r6 = 0
            r7 = 0
            r4 = 0
            r5 = 0
            r8 = 524284(0x7fffc, float:7.34678E-40)
            r1 = r9
            r2 = r10
            r3 = r11
            O0.i r9 = V0.L.c(r1, r2, r3, r4, r5, r6, r7, r8)
            return r9
    }

    public static int J(int r1, java.lang.Object r2) {
            boolean r0 = r2 instanceof byte[]
            if (r0 == 0) goto Lb
            byte[] r2 = (byte[]) r2
            r1 = r2[r1]
            r1 = r1 & 255(0xff, float:3.57E-43)
            return r1
        Lb:
            boolean r0 = r2 instanceof short[]
            if (r0 == 0) goto L18
            short[] r2 = (short[]) r2
            short r1 = r2[r1]
            r2 = 65535(0xffff, float:9.1834E-41)
            r1 = r1 & r2
            return r1
        L18:
            int[] r2 = (int[]) r2
            r1 = r2[r1]
            return r1
    }

    public static void K(int r1, int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof byte[]
            if (r0 == 0) goto La
            byte[] r3 = (byte[]) r3
            byte r2 = (byte) r2
            r3[r1] = r2
            return
        La:
            boolean r0 = r3 instanceof short[]
            if (r0 == 0) goto L14
            short[] r3 = (short[]) r3
            short r2 = (short) r2
            r3[r1] = r2
            return
        L14:
            int[] r3 = (int[]) r3
            r3[r1] = r2
            return
    }

    public static final int L(long r1) {
            float[] r0 = W0.e.f24662a
            W0.o r0 = W0.e.f24666e
            long r1 = V0.C2558y.a(r1, r0)
            r0 = 32
            long r1 = r1 >>> r0
            int r1 = (int) r1
            return r1
    }

    public static final long b(float r20, float r21, float r22, float r23, W0.c r24) {
            r0 = r24
            r1 = 1
            r2 = 31
            boolean r3 = r0.d()
            r4 = 16
            r5 = 32
            r6 = 1056964608(0x3f000000, float:0.5)
            r7 = 1065353216(0x3f800000, float:1.0)
            r8 = 0
            if (r3 == 0) goto L63
            int r0 = (r23 > r8 ? 1 : (r23 == r8 ? 0 : -1))
            if (r0 >= 0) goto L1a
            r0 = r8
            goto L1c
        L1a:
            r0 = r23
        L1c:
            int r1 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r1 <= 0) goto L21
            r0 = r7
        L21:
            r1 = 1132396544(0x437f0000, float:255.0)
            float r0 = r0 * r1
            float r0 = r0 + r6
            int r0 = (int) r0
            int r0 = r0 << 24
            int r2 = (r20 > r8 ? 1 : (r20 == r8 ? 0 : -1))
            if (r2 >= 0) goto L2e
            r2 = r8
            goto L30
        L2e:
            r2 = r20
        L30:
            int r3 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r3 <= 0) goto L35
            r2 = r7
        L35:
            float r2 = r2 * r1
            float r2 = r2 + r6
            int r2 = (int) r2
            int r2 = r2 << r4
            r0 = r0 | r2
            int r2 = (r21 > r8 ? 1 : (r21 == r8 ? 0 : -1))
            if (r2 >= 0) goto L40
            r2 = r8
            goto L42
        L40:
            r2 = r21
        L42:
            int r3 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r3 <= 0) goto L47
            r2 = r7
        L47:
            float r2 = r2 * r1
            float r2 = r2 + r6
            int r2 = (int) r2
            int r2 = r2 << 8
            r0 = r0 | r2
            int r2 = (r22 > r8 ? 1 : (r22 == r8 ? 0 : -1))
            if (r2 >= 0) goto L52
            goto L54
        L52:
            r8 = r22
        L54:
            int r2 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r2 <= 0) goto L59
            goto L5a
        L59:
            r7 = r8
        L5a:
            float r7 = r7 * r1
            float r7 = r7 + r6
            int r1 = (int) r7
            r0 = r0 | r1
            long r0 = (long) r0
            long r0 = r0 << r5
            int r2 = V0.C2558y.f23312j
            return r0
        L63:
            int r3 = W0.b.f24658e
            long r9 = r0.f24660b
            long r9 = r9 >> r5
            int r3 = (int) r9
            r9 = 3
            if (r3 != r9) goto L6d
            goto L72
        L6d:
            java.lang.String r3 = "Color only works with ColorSpaces with 3 components"
            V0.Q.a(r3)
        L72:
            r3 = -1
            int r9 = r0.f24661c
            if (r9 == r3) goto L78
            goto L7d
        L78:
            java.lang.String r3 = "Unknown color space, please use a color space in ColorSpaces"
            V0.Q.a(r3)
        L7d:
            r3 = 0
            float r10 = r0.c(r3)
            float r11 = r0.b(r3)
            int r12 = (r20 > r10 ? 1 : (r20 == r10 ? 0 : -1))
            if (r12 >= 0) goto L8b
            goto L8d
        L8b:
            r10 = r20
        L8d:
            int r12 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r12 <= 0) goto L92
            goto L93
        L92:
            r11 = r10
        L93:
            int r10 = java.lang.Float.floatToRawIntBits(r11)
            int r11 = r10 >>> 31
            int r12 = r10 >>> 23
            r13 = 255(0xff, float:3.57E-43)
            r12 = r12 & r13
            r14 = 8388607(0x7fffff, float:1.1754942E-38)
            r15 = r10 & r14
            r16 = 8388608(0x800000, float:1.1754944E-38)
            r3 = -10
            r17 = 49
            r18 = 512(0x200, float:7.17E-43)
            if (r12 != r13) goto Lb5
            if (r15 == 0) goto Lb2
            r10 = r18
            goto Lb3
        Lb2:
            r10 = 0
        Lb3:
            r12 = r2
            goto Le2
        Lb5:
            int r12 = r12 + (-112)
            if (r12 < r2) goto Lbd
            r12 = r17
            r10 = 0
            goto Le2
        Lbd:
            if (r12 > 0) goto Ld2
            if (r12 < r3) goto Ld0
            r10 = r15 | r16
            int r12 = 1 - r12
            int r10 = r10 >> r12
            r12 = r10 & 4096(0x1000, float:5.74E-42)
            if (r12 == 0) goto Lcc
            int r10 = r10 + 8192
        Lcc:
            int r10 = r10 >> 13
        Lce:
            r12 = 0
            goto Le2
        Ld0:
            r10 = 0
            goto Lce
        Ld2:
            int r15 = r15 >> 13
            r10 = r10 & 4096(0x1000, float:5.74E-42)
            if (r10 == 0) goto Le1
            int r10 = r12 << 10
            r10 = r10 | r15
            int r10 = r10 + r1
            int r11 = r11 << 15
            r10 = r10 | r11
        Ldf:
            short r10 = (short) r10
            goto Le9
        Le1:
            r10 = r15
        Le2:
            int r11 = r11 << 15
            int r12 = r12 << 10
            r11 = r11 | r12
            r10 = r10 | r11
            goto Ldf
        Le9:
            float r11 = r0.c(r1)
            float r12 = r0.b(r1)
            int r15 = (r21 > r11 ? 1 : (r21 == r11 ? 0 : -1))
            if (r15 >= 0) goto Lf6
            goto Lf8
        Lf6:
            r11 = r21
        Lf8:
            int r15 = (r11 > r12 ? 1 : (r11 == r12 ? 0 : -1))
            if (r15 <= 0) goto Lfd
            goto Lfe
        Lfd:
            r12 = r11
        Lfe:
            int r11 = java.lang.Float.floatToRawIntBits(r12)
            int r12 = r11 >>> 31
            int r15 = r11 >>> 23
            r15 = r15 & r13
            r19 = r11 & r14
            if (r15 != r13) goto L113
            if (r19 == 0) goto L110
            r11 = r18
            goto L111
        L110:
            r11 = 0
        L111:
            r15 = r2
            goto L142
        L113:
            int r15 = r15 + (-112)
            if (r15 < r2) goto L11b
            r15 = r17
            r11 = 0
            goto L142
        L11b:
            if (r15 > 0) goto L130
            if (r15 < r3) goto L12e
            r11 = r19 | r16
            int r15 = 1 - r15
            int r11 = r11 >> r15
            r15 = r11 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto L12a
            int r11 = r11 + 8192
        L12a:
            int r11 = r11 >> 13
        L12c:
            r15 = 0
            goto L142
        L12e:
            r11 = 0
            goto L12c
        L130:
            int r19 = r19 >> 13
            r11 = r11 & 4096(0x1000, float:5.74E-42)
            if (r11 == 0) goto L140
            int r11 = r15 << 10
            r11 = r11 | r19
            int r11 = r11 + r1
            int r12 = r12 << 15
            r11 = r11 | r12
        L13e:
            short r11 = (short) r11
            goto L149
        L140:
            r11 = r19
        L142:
            int r12 = r12 << 15
            int r15 = r15 << 10
            r12 = r12 | r15
            r11 = r11 | r12
            goto L13e
        L149:
            r12 = 2
            float r15 = r0.c(r12)
            float r0 = r0.b(r12)
            int r12 = (r22 > r15 ? 1 : (r22 == r15 ? 0 : -1))
            if (r12 >= 0) goto L157
            goto L159
        L157:
            r15 = r22
        L159:
            int r12 = (r15 > r0 ? 1 : (r15 == r0 ? 0 : -1))
            if (r12 <= 0) goto L15e
            goto L15f
        L15e:
            r0 = r15
        L15f:
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            int r12 = r0 >>> 31
            int r15 = r0 >>> 23
            r15 = r15 & r13
            r14 = r14 & r0
            if (r15 != r13) goto L170
            if (r14 == 0) goto L176
            r3 = r18
            goto L19d
        L170:
            int r15 = r15 + (-112)
            if (r15 < r2) goto L178
            r2 = r17
        L176:
            r3 = 0
            goto L19d
        L178:
            if (r15 > 0) goto L18d
            if (r15 < r3) goto L18b
            r0 = r14 | r16
            int r1 = r1 - r15
            int r0 = r0 >> r1
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L186
            int r0 = r0 + 8192
        L186:
            int r0 = r0 >> 13
            r3 = r0
            r2 = 0
            goto L19d
        L18b:
            r2 = 0
            goto L176
        L18d:
            int r3 = r14 >> 13
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L19c
            int r0 = r15 << 10
            r0 = r0 | r3
            int r0 = r0 + r1
            int r1 = r12 << 15
            r0 = r0 | r1
        L19a:
            short r0 = (short) r0
            goto L1a4
        L19c:
            r2 = r15
        L19d:
            int r0 = r12 << 15
            int r1 = r2 << 10
            r0 = r0 | r1
            r0 = r0 | r3
            goto L19a
        L1a4:
            int r1 = (r23 > r8 ? 1 : (r23 == r8 ? 0 : -1))
            if (r1 >= 0) goto L1a9
            goto L1ab
        L1a9:
            r8 = r23
        L1ab:
            int r1 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r1 <= 0) goto L1b0
            goto L1b1
        L1b0:
            r7 = r8
        L1b1:
            r1 = 1149222912(0x447fc000, float:1023.0)
            float r7 = r7 * r1
            float r7 = r7 + r6
            int r1 = (int) r7
            long r2 = (long) r10
            r6 = 65535(0xffff, double:3.23786E-319)
            long r2 = r2 & r6
            r8 = 48
            long r2 = r2 << r8
            long r10 = (long) r11
            long r10 = r10 & r6
            long r10 = r10 << r5
            long r2 = r2 | r10
            long r10 = (long) r0
            long r5 = r10 & r6
            long r4 = r5 << r4
            long r2 = r2 | r4
            long r0 = (long) r1
            r4 = 1023(0x3ff, double:5.054E-321)
            long r0 = r0 & r4
            r4 = 6
            long r0 = r0 << r4
            long r0 = r0 | r2
            long r2 = (long) r9
            r4 = 63
            long r2 = r2 & r4
            long r0 = r0 | r2
            int r2 = V0.C2558y.f23312j
            return r0
    }

    public static final long c(int r2) {
            long r0 = (long) r2
            r2 = 32
            long r0 = r0 << r2
            int r2 = V0.C2558y.f23312j
            return r0
    }

    public static final long d(int r0, int r1, int r2, int r3) {
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 24
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r0 = r0 << 16
            r0 = r0 | r3
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 8
            r0 = r0 | r1
            r1 = r2 & 255(0xff, float:3.57E-43)
            r0 = r0 | r1
            long r0 = c(r0)
            return r0
    }

    public static final long e(long r1) {
            r0 = 32
            long r1 = r1 << r0
            int r0 = V0.C2558y.f23312j
            return r1
    }

    public static long f(float r0, float r1, float r2, float r3, int r4) {
            r4 = r4 & 8
            if (r4 == 0) goto L6
            r3 = 1065353216(0x3f800000, float:1.0)
        L6:
            W0.o r4 = W0.e.f24666e
            long r0 = b(r0, r1, r2, r3, r4)
            return r0
    }

    public static /* synthetic */ long g(int r1, int r2, int r3) {
            r0 = 255(0xff, float:3.57E-43)
            long r1 = d(r1, r2, r3, r0)
            return r1
    }

    public static final long h(float r18, float r19, float r20, float r21, W0.c r22) {
            r0 = r21
            r1 = 31
            boolean r2 = r22.d()
            r3 = 32
            r4 = 16
            r5 = 1056964608(0x3f000000, float:0.5)
            if (r2 == 0) goto L2e
            r1 = 1132396544(0x437f0000, float:255.0)
            float r0 = r0 * r1
            float r0 = r0 + r5
            int r0 = (int) r0
            int r0 = r0 << 24
            float r2 = r18 * r1
            float r2 = r2 + r5
            int r2 = (int) r2
            int r2 = r2 << r4
            r0 = r0 | r2
            float r2 = r19 * r1
            float r2 = r2 + r5
            int r2 = (int) r2
            int r2 = r2 << 8
            r0 = r0 | r2
            float r1 = r1 * r20
            float r1 = r1 + r5
            int r1 = (int) r1
            r0 = r0 | r1
            long r0 = (long) r0
            long r0 = r0 << r3
            int r2 = V0.C2558y.f23312j
            return r0
        L2e:
            int r2 = java.lang.Float.floatToRawIntBits(r18)
            int r6 = r2 >>> 31
            int r7 = r2 >>> 23
            r8 = 255(0xff, float:3.57E-43)
            r7 = r7 & r8
            r9 = 8388607(0x7fffff, float:1.1754942E-38)
            r10 = r2 & r9
            r11 = 8388608(0x800000, float:1.1754944E-38)
            r12 = -10
            r13 = 49
            r14 = 512(0x200, float:7.17E-43)
            r15 = 0
            if (r7 != r8) goto L50
            if (r10 == 0) goto L4d
            r2 = r14
            goto L4e
        L4d:
            r2 = r15
        L4e:
            r7 = r1
            goto L7e
        L50:
            int r7 = r7 + (-112)
            if (r7 < r1) goto L57
            r7 = r13
            r2 = r15
            goto L7e
        L57:
            if (r7 > 0) goto L6d
            if (r7 < r12) goto L6a
            r2 = r10 | r11
            int r7 = 1 - r7
            int r2 = r2 >> r7
            r7 = r2 & 4096(0x1000, float:5.74E-42)
            if (r7 == 0) goto L66
            int r2 = r2 + 8192
        L66:
            int r2 = r2 >> 13
            r7 = r15
            goto L7e
        L6a:
            r2 = r15
            r7 = r2
            goto L7e
        L6d:
            int r10 = r10 >> 13
            r2 = r2 & 4096(0x1000, float:5.74E-42)
            if (r2 == 0) goto L7d
            int r2 = r7 << 10
            r2 = r2 | r10
            int r2 = r2 + 1
            int r6 = r6 << 15
            r2 = r2 | r6
        L7b:
            short r2 = (short) r2
            goto L85
        L7d:
            r2 = r10
        L7e:
            int r6 = r6 << 15
            int r7 = r7 << 10
            r6 = r6 | r7
            r2 = r2 | r6
            goto L7b
        L85:
            int r6 = java.lang.Float.floatToRawIntBits(r19)
            int r7 = r6 >>> 31
            int r10 = r6 >>> 23
            r10 = r10 & r8
            r16 = r6 & r9
            if (r10 != r8) goto L99
            if (r16 == 0) goto L96
            r6 = r14
            goto L97
        L96:
            r6 = r15
        L97:
            r10 = r1
            goto Lc9
        L99:
            int r10 = r10 + (-112)
            if (r10 < r1) goto La0
            r10 = r13
            r6 = r15
            goto Lc9
        La0:
            if (r10 > 0) goto Lb6
            if (r10 < r12) goto Lb3
            r6 = r16 | r11
            int r10 = 1 - r10
            int r6 = r6 >> r10
            r10 = r6 & 4096(0x1000, float:5.74E-42)
            if (r10 == 0) goto Laf
            int r6 = r6 + 8192
        Laf:
            int r6 = r6 >> 13
            r10 = r15
            goto Lc9
        Lb3:
            r6 = r15
            r10 = r6
            goto Lc9
        Lb6:
            int r16 = r16 >> 13
            r6 = r6 & 4096(0x1000, float:5.74E-42)
            if (r6 == 0) goto Lc7
            int r6 = r10 << 10
            r6 = r6 | r16
            int r6 = r6 + 1
            int r7 = r7 << 15
            r6 = r6 | r7
        Lc5:
            short r6 = (short) r6
            goto Ld0
        Lc7:
            r6 = r16
        Lc9:
            int r7 = r7 << 15
            int r10 = r10 << 10
            r7 = r7 | r10
            r6 = r6 | r7
            goto Lc5
        Ld0:
            int r7 = java.lang.Float.floatToRawIntBits(r20)
            int r10 = r7 >>> 31
            r16 = r3
            int r3 = r7 >>> 23
            r3 = r3 & r8
            r9 = r9 & r7
            if (r3 != r8) goto Le4
            if (r9 == 0) goto Le1
            goto Le2
        Le1:
            r14 = r15
        Le2:
            r15 = r14
            goto L114
        Le4:
            int r3 = r3 + (-112)
            if (r3 < r1) goto Lea
            r1 = r13
            goto L114
        Lea:
            if (r3 > 0) goto L103
            if (r3 < r12) goto L101
            r1 = r9 | r11
            int r3 = 1 - r3
            int r1 = r1 >> r3
            r3 = r1 & 4096(0x1000, float:5.74E-42)
            if (r3 == 0) goto Lf9
            int r1 = r1 + 8192
        Lf9:
            int r1 = r1 >> 13
            r17 = r15
            r15 = r1
            r1 = r17
            goto L114
        L101:
            r1 = r15
            goto L114
        L103:
            int r15 = r9 >> 13
            r1 = r7 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L113
            int r1 = r3 << 10
            r1 = r1 | r15
            int r1 = r1 + 1
            int r3 = r10 << 15
            r1 = r1 | r3
        L111:
            short r1 = (short) r1
            goto L11b
        L113:
            r1 = r3
        L114:
            int r3 = r10 << 15
            int r1 = r1 << 10
            r1 = r1 | r3
            r1 = r1 | r15
            goto L111
        L11b:
            r3 = 1065353216(0x3f800000, float:1.0)
            float r0 = java.lang.Math.min(r0, r3)
            r3 = 0
            float r0 = java.lang.Math.max(r3, r0)
            r3 = 1149222912(0x447fc000, float:1023.0)
            float r0 = r0 * r3
            float r0 = r0 + r5
            int r0 = (int) r0
            long r2 = (long) r2
            r7 = 65535(0xffff, double:3.23786E-319)
            long r2 = r2 & r7
            r5 = 48
            long r2 = r2 << r5
            long r5 = (long) r6
            long r5 = r5 & r7
            long r5 = r5 << r16
            long r2 = r2 | r5
            long r5 = (long) r1
            long r5 = r5 & r7
            long r4 = r5 << r4
            long r1 = r2 | r4
            long r3 = (long) r0
            r5 = 1023(0x3ff, double:5.054E-321)
            long r3 = r3 & r5
            r0 = 6
            long r3 = r3 << r0
            long r0 = r1 | r3
            r2 = r22
            int r2 = r2.f24661c
            long r2 = (long) r2
            r4 = 63
            long r2 = r2 & r4
            long r0 = r0 | r2
            int r2 = V0.C2558y.f23312j
            return r0
    }

    public static final java.util.ArrayList i(java.util.ArrayList r5) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r5 = r5.iterator()
        L9:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L30
            java.lang.Object r1 = r5.next()
            Rf.v r1 = (Rf.v) r1
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            int r3 = r1.a()
            java.lang.String r4 = "event_type"
            r2.putInt(r4, r3)
            long r3 = r1.b()
            java.lang.String r1 = "event_timestamp"
            r2.putLong(r1, r3)
            r0.add(r2)
            goto L9
        L30:
            return r0
    }

    public static java.lang.String j(int r1, int r2, java.lang.String r3) {
            if (r1 >= 0) goto L11
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r3, r1}
            java.lang.String r2 = "%s (%s) must not be negative"
            java.lang.String r1 = Bd.c.k(r2, r1)
            return r1
        L11:
            if (r2 < 0) goto L26
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r1 = new java.lang.Object[]{r3, r1, r2}
            java.lang.String r2 = "%s (%s) must not be greater than size (%s)"
            java.lang.String r1 = Bd.c.k(r2, r1)
            return r1
        L26:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r3 = 26
            java.lang.String r0 = "negative size: "
            java.lang.String r2 = J3.C1358q.b(r3, r2, r0)
            r1.<init>(r2)
            throw r1
    }

    public static void k(int r0, java.lang.String r1, boolean r2) {
            if (r2 == 0) goto L3
            return
        L3:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r0 = Bd.c.k(r1, r0)
            r2.<init>(r0)
            throw r2
    }

    public static void l(java.lang.String r0, int r1, int r2, boolean r3) {
            if (r3 == 0) goto L3
            return
        L3:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            java.lang.String r0 = Bd.c.k(r0, r1)
            r3.<init>(r0)
            throw r3
    }

    public static void m(java.lang.String r0, boolean r1) {
            if (r1 == 0) goto L3
            return
        L3:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r1.<init>(r0)
            throw r1
    }

    public static void n(boolean r0) {
            if (r0 == 0) goto L3
            return
        L3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
    }

    public static void o(boolean r0, java.lang.String r1, long r2) {
            if (r0 == 0) goto L3
            return
        L3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r1 = Bd.c.k(r1, r2)
            r0.<init>(r1)
            throw r0
    }

    public static void p(boolean r0, java.lang.String r1, long r2, long r4) {
            if (r0 == 0) goto L3
            return
        L3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.Long r3 = java.lang.Long.valueOf(r4)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
            java.lang.String r1 = Bd.c.k(r1, r2)
            r0.<init>(r1)
            throw r0
    }

    public static void q(boolean r0, java.lang.String r1, java.lang.Comparable r2) {
            if (r0 == 0) goto L3
            return
        L3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r1 = Bd.c.k(r1, r2)
            r0.<init>(r1)
            throw r0
    }

    public static void r(boolean r0, java.lang.String r1, java.lang.Object r2, java.lang.Comparable r3) {
            if (r0 == 0) goto L3
            return
        L3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
            java.lang.String r1 = Bd.c.k(r1, r2)
            r0.<init>(r1)
            throw r0
    }

    public static void s(int r2, int r3) {
            if (r2 < 0) goto L6
            if (r2 < r3) goto L5
            goto L6
        L5:
            return
        L6:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "index"
            if (r2 < 0) goto L2f
            if (r3 < 0) goto L21
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r2 = new java.lang.Object[]{r1, r2, r3}
            java.lang.String r3 = "%s (%s) must be less than size (%s)"
            java.lang.String r2 = Bd.c.k(r3, r2)
            goto L3d
        L21:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r0 = 26
            java.lang.String r1 = "negative size: "
            java.lang.String r3 = J3.C1358q.b(r0, r3, r1)
            r2.<init>(r3)
            throw r2
        L2f:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r1, r2}
            java.lang.String r3 = "%s (%s) must not be negative"
            java.lang.String r2 = Bd.c.k(r3, r2)
        L3d:
            r0.<init>(r2)
            throw r0
    }

    public static void t(I3.d0 r0) {
            r0.getClass()
            return
    }

    public static void u(java.lang.Object r0, java.lang.String r1) {
            if (r0 == 0) goto L3
            return
        L3:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r1)
            throw r0
    }

    public static void v(int r2, int r3) {
            if (r2 < 0) goto L5
            if (r2 > r3) goto L5
            return
        L5:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "index"
            java.lang.String r2 = j(r2, r3, r1)
            r0.<init>(r2)
            throw r0
    }

    public static void w(int r1, int r2, int r3) {
            if (r1 < 0) goto L8
            if (r2 < r1) goto L8
            if (r2 <= r3) goto L7
            goto L8
        L7:
            return
        L8:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            if (r1 < 0) goto L2d
            if (r1 > r3) goto L2d
            if (r2 < 0) goto L26
            if (r2 <= r3) goto L13
            goto L26
        L13:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r2, r1}
            java.lang.String r2 = "end index (%s) must not be less than start index (%s)"
            java.lang.String r1 = Bd.c.k(r2, r1)
            goto L33
        L26:
            java.lang.String r1 = "end index"
            java.lang.String r1 = j(r2, r3, r1)
            goto L33
        L2d:
            java.lang.String r2 = "start index"
            java.lang.String r1 = j(r1, r3, r2)
        L33:
            r0.<init>(r1)
            throw r0
    }

    public static void x(java.lang.String r0, boolean r1) {
            if (r1 == 0) goto L3
            return
        L3:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r1.<init>(r0)
            throw r1
    }

    public static void y(boolean r0) {
            if (r0 == 0) goto L3
            return
        L3:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
    }

    public static void z(F3.f r0) {
            if (r0 == 0) goto L5
            r0.close()     // Catch: java.io.IOException -> L5
        L5:
            return
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f3757a
            switch(r2) {
                case 2: goto L17;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.j()
            int r2 = (int) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L17:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.D()
            int r2 = (int) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
    }
}
