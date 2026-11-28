package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4858i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f55449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.crypto.tink.shaded.protobuf.C4859j f55450c;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.google.crypto.tink.shaded.protobuf.AbstractC4858i {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f55451d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f55452e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f55453f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f55454g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f55455h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f55456i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f55457j;

        public a(byte[] r1, int r2, int r3, boolean r4) {
                r0 = this;
                r0.<init>()
                r4 = 2147483647(0x7fffffff, float:NaN)
                r0.f55457j = r4
                r0.f55451d = r1
                int r3 = r3 + r2
                r0.f55452e = r3
                r0.f55454g = r2
                r0.f55455h = r2
                return
        }

        public final int A() throws java.io.IOException {
                r3 = this;
                int r0 = r3.f55454g
                int r1 = r3.f55452e
                int r1 = r1 - r0
                r2 = 4
                if (r1 < r2) goto L2e
                int r1 = r0 + 4
                r3.f55454g = r1
                byte[] r3 = r3.f55451d
                r1 = r3[r0]
                r1 = r1 & 255(0xff, float:3.57E-43)
                int r2 = r0 + 1
                r2 = r3[r2]
                r2 = r2 & 255(0xff, float:3.57E-43)
                int r2 = r2 << 8
                r1 = r1 | r2
                int r2 = r0 + 2
                r2 = r3[r2]
                r2 = r2 & 255(0xff, float:3.57E-43)
                int r2 = r2 << 16
                r1 = r1 | r2
                int r0 = r0 + 3
                r3 = r3[r0]
                r3 = r3 & 255(0xff, float:3.57E-43)
                int r3 = r3 << 24
                r3 = r3 | r1
                return r3
            L2e:
                com.google.crypto.tink.shaded.protobuf.z r3 = com.google.crypto.tink.shaded.protobuf.C4874z.f()
                throw r3
        }

        public final long B() throws java.io.IOException {
                r9 = this;
                int r0 = r9.f55454g
                int r1 = r9.f55452e
                int r1 = r1 - r0
                r2 = 8
                if (r1 < r2) goto L5c
                int r1 = r0 + 8
                r9.f55454g = r1
                byte[] r9 = r9.f55451d
                r1 = r9[r0]
                long r3 = (long) r1
                r5 = 255(0xff, double:1.26E-321)
                long r3 = r3 & r5
                int r1 = r0 + 1
                r1 = r9[r1]
                long r7 = (long) r1
                long r7 = r7 & r5
                long r1 = r7 << r2
                long r1 = r1 | r3
                int r3 = r0 + 2
                r3 = r9[r3]
                long r3 = (long) r3
                long r3 = r3 & r5
                r7 = 16
                long r3 = r3 << r7
                long r1 = r1 | r3
                int r3 = r0 + 3
                r3 = r9[r3]
                long r3 = (long) r3
                long r3 = r3 & r5
                r7 = 24
                long r3 = r3 << r7
                long r1 = r1 | r3
                int r3 = r0 + 4
                r3 = r9[r3]
                long r3 = (long) r3
                long r3 = r3 & r5
                r7 = 32
                long r3 = r3 << r7
                long r1 = r1 | r3
                int r3 = r0 + 5
                r3 = r9[r3]
                long r3 = (long) r3
                long r3 = r3 & r5
                r7 = 40
                long r3 = r3 << r7
                long r1 = r1 | r3
                int r3 = r0 + 6
                r3 = r9[r3]
                long r3 = (long) r3
                long r3 = r3 & r5
                r7 = 48
                long r3 = r3 << r7
                long r1 = r1 | r3
                int r0 = r0 + 7
                r9 = r9[r0]
                long r3 = (long) r9
                long r3 = r3 & r5
                r9 = 56
                long r3 = r3 << r9
                long r0 = r1 | r3
                return r0
            L5c:
                com.google.crypto.tink.shaded.protobuf.z r9 = com.google.crypto.tink.shaded.protobuf.C4874z.f()
                throw r9
        }

        public final int C() throws java.io.IOException {
                r7 = this;
                int r0 = r7.f55454g
                int r1 = r7.f55452e
                if (r1 != r0) goto L7
                goto L6b
            L7:
                int r2 = r0 + 1
                byte[] r3 = r7.f55451d
                r4 = r3[r0]
                if (r4 < 0) goto L12
                r7.f55454g = r2
                return r4
            L12:
                int r1 = r1 - r2
                r5 = 9
                if (r1 >= r5) goto L18
                goto L6b
            L18:
                int r1 = r0 + 2
                r2 = r3[r2]
                int r2 = r2 << 7
                r2 = r2 ^ r4
                if (r2 >= 0) goto L24
                r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L79
            L24:
                int r4 = r0 + 3
                r1 = r3[r1]
                int r1 = r1 << 14
                r1 = r1 ^ r2
                if (r1 < 0) goto L31
                r0 = r1 ^ 16256(0x3f80, float:2.278E-41)
            L2f:
                r1 = r4
                goto L79
            L31:
                int r2 = r0 + 4
                r4 = r3[r4]
                int r4 = r4 << 21
                r1 = r1 ^ r4
                if (r1 >= 0) goto L40
                r0 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r1
            L3e:
                r1 = r2
                goto L79
            L40:
                int r4 = r0 + 5
                r2 = r3[r2]
                int r5 = r2 << 28
                r1 = r1 ^ r5
                r5 = 266354560(0xfe03f80, float:2.2112565E-29)
                r1 = r1 ^ r5
                if (r2 >= 0) goto L75
                int r2 = r0 + 6
                r4 = r3[r4]
                if (r4 >= 0) goto L77
                int r4 = r0 + 7
                r2 = r3[r2]
                if (r2 >= 0) goto L75
                int r2 = r0 + 8
                r4 = r3[r4]
                if (r4 >= 0) goto L77
                int r4 = r0 + 9
                r2 = r3[r2]
                if (r2 >= 0) goto L75
                int r0 = r0 + 10
                r2 = r3[r4]
                if (r2 >= 0) goto L71
            L6b:
                long r0 = r7.E()
                int r7 = (int) r0
                return r7
            L71:
                r6 = r1
                r1 = r0
                r0 = r6
                goto L79
            L75:
                r0 = r1
                goto L2f
            L77:
                r0 = r1
                goto L3e
            L79:
                r7.f55454g = r1
                return r0
        }

        public final long D() throws java.io.IOException {
                r12 = this;
                int r0 = r12.f55454g
                int r1 = r12.f55452e
                if (r1 != r0) goto L8
                goto Lb6
            L8:
                int r2 = r0 + 1
                byte[] r3 = r12.f55451d
                r4 = r3[r0]
                if (r4 < 0) goto L14
                r12.f55454g = r2
                long r0 = (long) r4
                return r0
            L14:
                int r1 = r1 - r2
                r5 = 9
                if (r1 >= r5) goto L1b
                goto Lb6
            L1b:
                int r1 = r0 + 2
                r2 = r3[r2]
                int r2 = r2 << 7
                r2 = r2 ^ r4
                if (r2 >= 0) goto L29
                r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
                long r2 = (long) r0
                goto Lbd
            L29:
                int r4 = r0 + 3
                r1 = r3[r1]
                int r1 = r1 << 14
                r1 = r1 ^ r2
                if (r1 < 0) goto L38
                r0 = r1 ^ 16256(0x3f80, float:2.278E-41)
                long r2 = (long) r0
                r1 = r4
                goto Lbd
            L38:
                int r2 = r0 + 4
                r4 = r3[r4]
                int r4 = r4 << 21
                r1 = r1 ^ r4
                if (r1 >= 0) goto L4b
                r0 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r1
                long r0 = (long) r0
            L46:
                r10 = r0
                r1 = r2
                r2 = r10
                goto Lbd
            L4b:
                long r4 = (long) r1
                int r1 = r0 + 5
                r2 = r3[r2]
                long r6 = (long) r2
                r2 = 28
                long r6 = r6 << r2
                long r4 = r4 ^ r6
                r6 = 0
                int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r2 < 0) goto L60
                r2 = 266354560(0xfe03f80, double:1.315966377E-315)
            L5e:
                long r2 = r2 ^ r4
                goto Lbd
            L60:
                int r2 = r0 + 6
                r1 = r3[r1]
                long r8 = (long) r1
                r1 = 35
                long r8 = r8 << r1
                long r4 = r4 ^ r8
                int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r1 >= 0) goto L74
                r0 = -34093383808(0xfffffff80fe03f80, double:NaN)
            L72:
                long r0 = r0 ^ r4
                goto L46
            L74:
                int r1 = r0 + 7
                r2 = r3[r2]
                long r8 = (long) r2
                r2 = 42
                long r8 = r8 << r2
                long r4 = r4 ^ r8
                int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r2 < 0) goto L87
                r2 = 4363953127296(0x3f80fe03f80, double:2.1560793202584E-311)
                goto L5e
            L87:
                int r2 = r0 + 8
                r1 = r3[r1]
                long r8 = (long) r1
                r1 = 49
                long r8 = r8 << r1
                long r4 = r4 ^ r8
                int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r1 >= 0) goto L9a
                r0 = -558586000294016(0xfffe03f80fe03f80, double:NaN)
                goto L72
            L9a:
                int r1 = r0 + 9
                r2 = r3[r2]
                long r8 = (long) r2
                r2 = 56
                long r8 = r8 << r2
                long r4 = r4 ^ r8
                r8 = 71499008037633920(0xfe03f80fe03f80, double:6.838959413692434E-304)
                long r4 = r4 ^ r8
                int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r2 >= 0) goto Lbc
                int r0 = r0 + 10
                r1 = r3[r1]
                long r1 = (long) r1
                int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
                if (r1 >= 0) goto Lbb
            Lb6:
                long r0 = r12.E()
                return r0
            Lbb:
                r1 = r0
            Lbc:
                r2 = r4
            Lbd:
                r12.f55454g = r1
                return r2
        }

        public final long E() throws java.io.IOException {
                r6 = this;
                r0 = 0
                r2 = 0
            L3:
                r3 = 64
                if (r2 >= r3) goto L27
                int r3 = r6.f55454g
                int r4 = r6.f55452e
                if (r3 == r4) goto L22
                int r4 = r3 + 1
                r6.f55454g = r4
                byte[] r4 = r6.f55451d
                r3 = r4[r3]
                r4 = r3 & 127(0x7f, float:1.78E-43)
                long r4 = (long) r4
                long r4 = r4 << r2
                long r0 = r0 | r4
                r3 = r3 & 128(0x80, float:1.8E-43)
                if (r3 != 0) goto L1f
                return r0
            L1f:
                int r2 = r2 + 7
                goto L3
            L22:
                com.google.crypto.tink.shaded.protobuf.z r6 = com.google.crypto.tink.shaded.protobuf.C4874z.f()
                throw r6
            L27:
                com.google.crypto.tink.shaded.protobuf.z r6 = com.google.crypto.tink.shaded.protobuf.C4874z.c()
                throw r6
        }

        public final void F() {
                r3 = this;
                int r0 = r3.f55452e
                int r1 = r3.f55453f
                int r0 = r0 + r1
                r3.f55452e = r0
                int r1 = r3.f55455h
                int r1 = r0 - r1
                int r2 = r3.f55457j
                if (r1 <= r2) goto L16
                int r1 = r1 - r2
                r3.f55453f = r1
                int r0 = r0 - r1
                r3.f55452e = r0
                return
            L16:
                r0 = 0
                r3.f55453f = r0
                return
        }

        public final void G(int r3) throws java.io.IOException {
                r2 = this;
                if (r3 < 0) goto Ld
                int r0 = r2.f55452e
                int r1 = r2.f55454g
                int r0 = r0 - r1
                if (r3 > r0) goto Ld
                int r1 = r1 + r3
                r2.f55454g = r1
                return
            Ld:
                if (r3 >= 0) goto L14
                com.google.crypto.tink.shaded.protobuf.z r2 = com.google.crypto.tink.shaded.protobuf.C4874z.d()
                throw r2
            L14:
                com.google.crypto.tink.shaded.protobuf.z r2 = com.google.crypto.tink.shaded.protobuf.C4874z.f()
                throw r2
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final void a(int r1) throws com.google.crypto.tink.shaded.protobuf.C4874z {
                r0 = this;
                int r0 = r0.f55456i
                if (r0 != r1) goto L5
                return
            L5:
                com.google.crypto.tink.shaded.protobuf.z r0 = new com.google.crypto.tink.shaded.protobuf.z
                java.lang.String r1 = "Protocol message end-group tag did not match expected tag."
                r0.<init>(r1)
                throw r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final int d() {
                r1 = this;
                int r0 = r1.f55454g
                int r1 = r1.f55455h
                int r0 = r0 - r1
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final boolean e() throws java.io.IOException {
                r1 = this;
                int r0 = r1.f55454g
                int r1 = r1.f55452e
                if (r0 != r1) goto L8
                r1 = 1
                return r1
            L8:
                r1 = 0
                return r1
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final void f(int r1) {
                r0 = this;
                r0.f55457j = r1
                r0.F()
                return
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final int g(int r2) throws com.google.crypto.tink.shaded.protobuf.C4874z {
                r1 = this;
                if (r2 < 0) goto L16
                int r0 = r1.d()
                int r0 = r0 + r2
                int r2 = r1.f55457j
                if (r0 > r2) goto L11
                r1.f55457j = r0
                r1.F()
                return r2
            L11:
                com.google.crypto.tink.shaded.protobuf.z r1 = com.google.crypto.tink.shaded.protobuf.C4874z.f()
                throw r1
            L16:
                com.google.crypto.tink.shaded.protobuf.z r1 = com.google.crypto.tink.shaded.protobuf.C4874z.d()
                throw r1
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final boolean h() throws java.io.IOException {
                r4 = this;
                long r0 = r4.D()
                r2 = 0
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 == 0) goto Lc
                r4 = 1
                return r4
            Lc:
                r4 = 0
                return r4
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f i() throws java.io.IOException {
                r4 = this;
                int r0 = r4.C()
                byte[] r1 = r4.f55451d
                if (r0 <= 0) goto L19
                int r2 = r4.f55452e
                int r3 = r4.f55454g
                int r2 = r2 - r3
                if (r0 > r2) goto L19
                com.google.crypto.tink.shaded.protobuf.h$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f(r1, r3, r0)
                int r2 = r4.f55454g
                int r2 = r2 + r0
                r4.f55454g = r2
                return r1
            L19:
                if (r0 != 0) goto L1e
                com.google.crypto.tink.shaded.protobuf.h$f r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f55442b
                return r4
            L1e:
                if (r0 <= 0) goto L2f
                int r2 = r4.f55452e
                int r3 = r4.f55454g
                int r2 = r2 - r3
                if (r0 > r2) goto L2f
                int r0 = r0 + r3
                r4.f55454g = r0
                byte[] r4 = java.util.Arrays.copyOfRange(r1, r3, r0)
                goto L35
            L2f:
                if (r0 > 0) goto L42
                if (r0 != 0) goto L3d
                byte[] r4 = com.google.crypto.tink.shaded.protobuf.C4873y.f55539b
            L35:
                com.google.crypto.tink.shaded.protobuf.h$f r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f55442b
                com.google.crypto.tink.shaded.protobuf.h$f r0 = new com.google.crypto.tink.shaded.protobuf.h$f
                r0.<init>(r4)
                return r0
            L3d:
                com.google.crypto.tink.shaded.protobuf.z r4 = com.google.crypto.tink.shaded.protobuf.C4874z.d()
                throw r4
            L42:
                com.google.crypto.tink.shaded.protobuf.z r4 = com.google.crypto.tink.shaded.protobuf.C4874z.f()
                throw r4
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final double j() throws java.io.IOException {
                r2 = this;
                long r0 = r2.B()
                double r0 = java.lang.Double.longBitsToDouble(r0)
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final int k() throws java.io.IOException {
                r0 = this;
                int r0 = r0.C()
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final int l() throws java.io.IOException {
                r0 = this;
                int r0 = r0.A()
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final long m() throws java.io.IOException {
                r2 = this;
                long r0 = r2.B()
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final float n() throws java.io.IOException {
                r0 = this;
                int r0 = r0.A()
                float r0 = java.lang.Float.intBitsToFloat(r0)
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final int o() throws java.io.IOException {
                r0 = this;
                int r0 = r0.C()
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final long p() throws java.io.IOException {
                r2 = this;
                long r0 = r2.D()
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final int q() throws java.io.IOException {
                r0 = this;
                int r0 = r0.A()
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final long r() throws java.io.IOException {
                r2 = this;
                long r0 = r2.B()
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final int s() throws java.io.IOException {
                r0 = this;
                int r0 = r0.C()
                int r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4858i.b(r0)
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final long t() throws java.io.IOException {
                r2 = this;
                long r0 = r2.D()
                long r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4858i.c(r0)
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final java.lang.String u() throws java.io.IOException {
                r5 = this;
                int r0 = r5.C()
                if (r0 <= 0) goto L1c
                int r1 = r5.f55452e
                int r2 = r5.f55454g
                int r1 = r1 - r2
                if (r0 > r1) goto L1c
                java.lang.String r1 = new java.lang.String
                byte[] r3 = r5.f55451d
                java.nio.charset.Charset r4 = com.google.crypto.tink.shaded.protobuf.C4873y.f55538a
                r1.<init>(r3, r2, r0, r4)
                int r2 = r5.f55454g
                int r2 = r2 + r0
                r5.f55454g = r2
                return r1
            L1c:
                if (r0 != 0) goto L21
                java.lang.String r5 = ""
                return r5
            L21:
                if (r0 >= 0) goto L28
                com.google.crypto.tink.shaded.protobuf.z r5 = com.google.crypto.tink.shaded.protobuf.C4874z.d()
                throw r5
            L28:
                com.google.crypto.tink.shaded.protobuf.z r5 = com.google.crypto.tink.shaded.protobuf.C4874z.f()
                throw r5
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final java.lang.String v() throws java.io.IOException {
                r4 = this;
                int r0 = r4.C()
                if (r0 <= 0) goto L1b
                int r1 = r4.f55452e
                int r2 = r4.f55454g
                int r1 = r1 - r2
                if (r0 > r1) goto L1b
                com.google.crypto.tink.shaded.protobuf.q0$b r1 = com.google.crypto.tink.shaded.protobuf.q0.f55518a
                byte[] r3 = r4.f55451d
                java.lang.String r1 = r1.a(r3, r2, r0)
                int r2 = r4.f55454g
                int r2 = r2 + r0
                r4.f55454g = r2
                return r1
            L1b:
                if (r0 != 0) goto L20
                java.lang.String r4 = ""
                return r4
            L20:
                if (r0 > 0) goto L27
                com.google.crypto.tink.shaded.protobuf.z r4 = com.google.crypto.tink.shaded.protobuf.C4874z.d()
                throw r4
            L27:
                com.google.crypto.tink.shaded.protobuf.z r4 = com.google.crypto.tink.shaded.protobuf.C4874z.f()
                throw r4
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final int w() throws java.io.IOException {
                r1 = this;
                boolean r0 = r1.e()
                if (r0 == 0) goto La
                r0 = 0
                r1.f55456i = r0
                return r0
            La:
                int r0 = r1.C()
                r1.f55456i = r0
                int r1 = r0 >>> 3
                if (r1 == 0) goto L15
                return r0
            L15:
                com.google.crypto.tink.shaded.protobuf.z r1 = new com.google.crypto.tink.shaded.protobuf.z
                java.lang.String r0 = "Protocol message contained an invalid tag (zero)."
                r1.<init>(r0)
                throw r1
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final int x() throws java.io.IOException {
                r0 = this;
                int r0 = r0.C()
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final long y() throws java.io.IOException {
                r2 = this;
                long r0 = r2.D()
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final boolean z(int r6) throws java.io.IOException {
                r5 = this;
                r0 = r6 & 7
                r1 = 1
                r2 = 0
                if (r0 == 0) goto L3f
                if (r0 == r1) goto L39
                r3 = 2
                if (r0 == r3) goto L31
                r3 = 4
                r4 = 3
                if (r0 == r4) goto L1e
                if (r0 == r3) goto L1d
                r6 = 5
                if (r0 != r6) goto L18
                r5.G(r3)
                return r1
            L18:
                com.google.crypto.tink.shaded.protobuf.z$a r5 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
                throw r5
            L1d:
                return r2
            L1e:
                int r0 = r5.w()
                if (r0 == 0) goto L2a
                boolean r0 = r5.z(r0)
                if (r0 != 0) goto L1e
            L2a:
                int r6 = r6 >>> r4
                int r6 = r6 << r4
                r6 = r6 | r3
                r5.a(r6)
                return r1
            L31:
                int r6 = r5.C()
                r5.G(r6)
                return r1
            L39:
                r6 = 8
                r5.G(r6)
                return r1
            L3f:
                int r6 = r5.f55452e
                int r0 = r5.f55454g
                int r6 = r6 - r0
                byte[] r0 = r5.f55451d
                r3 = 10
                if (r6 < r3) goto L5f
            L4a:
                if (r2 >= r3) goto L5a
                int r6 = r5.f55454g
                int r4 = r6 + 1
                r5.f55454g = r4
                r6 = r0[r6]
                if (r6 < 0) goto L57
                goto L6f
            L57:
                int r2 = r2 + 1
                goto L4a
            L5a:
                com.google.crypto.tink.shaded.protobuf.z r5 = com.google.crypto.tink.shaded.protobuf.C4874z.c()
                throw r5
            L5f:
                if (r2 >= r3) goto L78
                int r6 = r5.f55454g
                int r4 = r5.f55452e
                if (r6 == r4) goto L73
                int r4 = r6 + 1
                r5.f55454g = r4
                r6 = r0[r6]
                if (r6 < 0) goto L70
            L6f:
                return r1
            L70:
                int r2 = r2 + 1
                goto L5f
            L73:
                com.google.crypto.tink.shaded.protobuf.z r5 = com.google.crypto.tink.shaded.protobuf.C4874z.f()
                throw r5
            L78:
                com.google.crypto.tink.shaded.protobuf.z r5 = com.google.crypto.tink.shaded.protobuf.C4874z.c()
                throw r5
        }
    }

    public AbstractC4858i() {
            r1 = this;
            r1.<init>()
            r0 = 100
            r1.f55449b = r0
            return
    }

    public static int b(int r1) {
            int r0 = r1 >>> 1
            r1 = r1 & 1
            int r1 = -r1
            r1 = r1 ^ r0
            return r1
    }

    public static long c(long r4) {
            r0 = 1
            long r0 = r4 >>> r0
            r2 = 1
            long r4 = r4 & r2
            long r4 = -r4
            long r4 = r4 ^ r0
            return r4
    }

    public abstract void a(int r1) throws com.google.crypto.tink.shaded.protobuf.C4874z;

    public abstract int d();

    public abstract boolean e() throws java.io.IOException;

    public abstract void f(int r1);

    public abstract int g(int r1) throws com.google.crypto.tink.shaded.protobuf.C4874z;

    public abstract boolean h() throws java.io.IOException;

    public abstract com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f i() throws java.io.IOException;

    public abstract double j() throws java.io.IOException;

    public abstract int k() throws java.io.IOException;

    public abstract int l() throws java.io.IOException;

    public abstract long m() throws java.io.IOException;

    public abstract float n() throws java.io.IOException;

    public abstract int o() throws java.io.IOException;

    public abstract long p() throws java.io.IOException;

    public abstract int q() throws java.io.IOException;

    public abstract long r() throws java.io.IOException;

    public abstract int s() throws java.io.IOException;

    public abstract long t() throws java.io.IOException;

    public abstract java.lang.String u() throws java.io.IOException;

    public abstract java.lang.String v() throws java.io.IOException;

    public abstract int w() throws java.io.IOException;

    public abstract int x() throws java.io.IOException;

    public abstract long y() throws java.io.IOException;

    public abstract boolean z(int r1) throws java.io.IOException;
}
