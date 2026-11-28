package wk;

/* JADX INFO: renamed from: wk.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6716f implements wk.InterfaceC6718h, wk.InterfaceC6717g, java.lang.Cloneable, java.nio.channels.ByteChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public wk.D f82413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f82414b;

    /* JADX INFO: renamed from: wk.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends java.io.InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ wk.C6716f f82415a;

        public a(wk.C6716f r1) {
                r0 = this;
                r0.f82415a = r1
                r0.<init>()
                return
        }

        @Override // java.io.InputStream
        public final int available() {
                r4 = this;
                wk.f r4 = r4.f82415a
                long r0 = r4.f82414b
                r4 = 2147483647(0x7fffffff, float:NaN)
                long r2 = (long) r4
                long r0 = java.lang.Math.min(r0, r2)
                int r4 = (int) r0
                return r4
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
                r0 = this;
                return
        }

        @Override // java.io.InputStream
        public final int read() {
                r4 = this;
                wk.f r4 = r4.f82415a
                long r0 = r4.f82414b
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 <= 0) goto L11
                byte r4 = r4.m()
                r4 = r4 & 255(0xff, float:3.57E-43)
                return r4
            L11:
                r4 = -1
                return r4
        }

        @Override // java.io.InputStream
        public final int read(byte[] r2, int r3, int r4) {
                r1 = this;
                java.lang.String r0 = "sink"
                kotlin.jvm.internal.l.g(r2, r0)
                wk.f r1 = r1.f82415a
                int r1 = r1.l(r2, r3, r4)
                return r1
        }

        public final java.lang.String toString() {
                r1 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                wk.f r1 = r1.f82415a
                r0.append(r1)
                java.lang.String r1 = ".inputStream()"
                r0.append(r1)
                java.lang.String r1 = r0.toString()
                return r1
        }
    }

    public C6716f() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void A0(long r13) {
            r12 = this;
            r0 = 0
            int r0 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r0 != 0) goto Lc
            r13 = 48
            r12.o0(r13)
            return
        Lc:
            r0 = 1
            long r1 = r13 >>> r0
            long r1 = r1 | r13
            r3 = 2
            long r4 = r1 >>> r3
            long r1 = r1 | r4
            r4 = 4
            long r5 = r1 >>> r4
            long r1 = r1 | r5
            r5 = 8
            long r6 = r1 >>> r5
            long r1 = r1 | r6
            r6 = 16
            long r7 = r1 >>> r6
            long r1 = r1 | r7
            r7 = 32
            long r8 = r1 >>> r7
            long r1 = r1 | r8
            long r8 = r1 >>> r0
            r10 = 6148914691236517205(0x5555555555555555, double:1.1945305291614955E103)
            long r8 = r8 & r10
            long r1 = r1 - r8
            long r8 = r1 >>> r3
            r10 = 3689348814741910323(0x3333333333333333, double:4.667261458395856E-62)
            long r8 = r8 & r10
            long r1 = r1 & r10
            long r8 = r8 + r1
            long r1 = r8 >>> r4
            long r1 = r1 + r8
            r8 = 1085102592571150095(0xf0f0f0f0f0f0f0f, double:3.815736827118017E-236)
            long r1 = r1 & r8
            long r8 = r1 >>> r5
            long r1 = r1 + r8
            long r5 = r1 >>> r6
            long r1 = r1 + r5
            r5 = 63
            long r8 = r1 & r5
            long r1 = r1 >>> r7
            long r1 = r1 & r5
            long r8 = r8 + r1
            r1 = 3
            long r1 = (long) r1
            long r8 = r8 + r1
            long r1 = (long) r4
            long r8 = r8 / r1
            int r1 = (int) r8
            wk.D r2 = r12.S(r1)
            int r3 = r2.f82382c
            int r5 = r3 + r1
            int r5 = r5 - r0
        L5f:
            if (r5 < r3) goto L71
            byte[] r0 = xk.a.f84139a
            r6 = 15
            long r6 = r6 & r13
            int r6 = (int) r6
            r0 = r0[r6]
            byte[] r6 = r2.f82380a
            r6[r5] = r0
            long r13 = r13 >>> r4
            int r5 = r5 + (-1)
            goto L5f
        L71:
            int r13 = r2.f82382c
            int r13 = r13 + r1
            r2.f82382c = r13
            long r13 = r12.f82414b
            long r0 = (long) r1
            long r13 = r13 + r0
            r12.f82414b = r13
            return
    }

    public final void C(long r7) throws java.io.EOFException {
            r6 = this;
        L0:
            r0 = 0
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 <= 0) goto L35
            wk.D r0 = r6.f82413a
            if (r0 == 0) goto L2f
            int r1 = r0.f82382c
            int r2 = r0.f82381b
            int r1 = r1 - r2
            long r1 = (long) r1
            long r1 = java.lang.Math.min(r7, r1)
            int r1 = (int) r1
            long r2 = r6.f82414b
            long r4 = (long) r1
            long r2 = r2 - r4
            r6.f82414b = r2
            long r7 = r7 - r4
            int r2 = r0.f82381b
            int r2 = r2 + r1
            r0.f82381b = r2
            int r1 = r0.f82382c
            if (r2 != r1) goto L0
            wk.D r1 = r0.a()
            r6.f82413a = r1
            wk.E.a(r0)
            goto L0
        L2f:
            java.io.EOFException r6 = new java.io.EOFException
            r6.<init>()
            throw r6
        L35:
            return
    }

    public final void D0(int r8) {
            r7 = this;
            r0 = 4
            wk.D r1 = r7.S(r0)
            int r2 = r1.f82382c
            int r3 = r2 + 1
            int r4 = r8 >>> 24
            r4 = r4 & 255(0xff, float:3.57E-43)
            byte r4 = (byte) r4
            byte[] r5 = r1.f82380a
            r5[r2] = r4
            int r4 = r2 + 2
            int r6 = r8 >>> 16
            r6 = r6 & 255(0xff, float:3.57E-43)
            byte r6 = (byte) r6
            r5[r3] = r6
            int r3 = r2 + 3
            int r6 = r8 >>> 8
            r6 = r6 & 255(0xff, float:3.57E-43)
            byte r6 = (byte) r6
            r5[r4] = r6
            int r2 = r2 + r0
            r8 = r8 & 255(0xff, float:3.57E-43)
            byte r8 = (byte) r8
            r5[r3] = r8
            r1.f82382c = r2
            long r0 = r7.f82414b
            r2 = 4
            long r0 = r0 + r2
            r7.f82414b = r0
            return
    }

    public final wk.C6719i G(int r8) {
            r7 = this;
            if (r8 != 0) goto L5
            wk.i r7 = wk.C6719i.f82416d
            return r7
        L5:
            long r0 = r7.f82414b
            r2 = 0
            long r4 = (long) r8
            E0.x.l(r0, r2, r4)
            wk.D r0 = r7.f82413a
            r1 = 0
            r2 = r1
            r3 = r2
        L12:
            if (r2 >= r8) goto L2c
            kotlin.jvm.internal.l.d(r0)
            int r4 = r0.f82382c
            int r5 = r0.f82381b
            if (r4 == r5) goto L24
            int r4 = r4 - r5
            int r2 = r2 + r4
            int r3 = r3 + 1
            wk.D r0 = r0.f82385f
            goto L12
        L24:
            java.lang.AssertionError r7 = new java.lang.AssertionError
            java.lang.String r8 = "s.limit == s.pos"
            r7.<init>(r8)
            throw r7
        L2c:
            byte[][] r0 = new byte[r3][]
            int r2 = r3 * 2
            int[] r2 = new int[r2]
            wk.D r7 = r7.f82413a
            r4 = r1
        L35:
            if (r1 >= r8) goto L57
            kotlin.jvm.internal.l.d(r7)
            byte[] r5 = r7.f82380a
            r0[r4] = r5
            int r5 = r7.f82382c
            int r6 = r7.f82381b
            int r5 = r5 - r6
            int r1 = r1 + r5
            int r5 = java.lang.Math.min(r1, r8)
            r2[r4] = r5
            int r5 = r4 + r3
            int r6 = r7.f82381b
            r2[r5] = r6
            r5 = 1
            r7.f82383d = r5
            int r4 = r4 + r5
            wk.D r7 = r7.f82385f
            goto L35
        L57:
            wk.F r7 = new wk.F
            r7.<init>(r0, r2)
            return r7
    }

    @Override // wk.InterfaceC6718h
    public final java.io.InputStream K0() {
            r1 = this;
            wk.f$a r0 = new wk.f$a
            r0.<init>(r1)
            return r0
    }

    public final void L0(int r10, int r11, java.lang.String r12) {
            r9 = this;
            java.lang.String r0 = "string"
            kotlin.jvm.internal.l.g(r12, r0)
            if (r10 < 0) goto L140
            if (r11 < r10) goto L12e
            int r0 = r12.length()
            if (r11 > r0) goto L111
        Lf:
            if (r10 >= r11) goto L110
            char r0 = r12.charAt(r10)
            r1 = 128(0x80, float:1.8E-43)
            if (r0 >= r1) goto L4d
            r2 = 1
            wk.D r2 = r9.S(r2)
            int r3 = r2.f82382c
            int r3 = r3 - r10
            int r4 = 8192 - r3
            int r4 = java.lang.Math.min(r11, r4)
            int r5 = r10 + 1
            int r10 = r10 + r3
            byte r0 = (byte) r0
            byte[] r6 = r2.f82380a
            r6[r10] = r0
        L2f:
            r10 = r5
            if (r10 >= r4) goto L3f
            char r0 = r12.charAt(r10)
            if (r0 >= r1) goto L3f
            int r5 = r10 + 1
            int r10 = r10 + r3
            byte r0 = (byte) r0
            r6[r10] = r0
            goto L2f
        L3f:
            int r3 = r3 + r10
            int r0 = r2.f82382c
            int r3 = r3 - r0
            int r0 = r0 + r3
            r2.f82382c = r0
            long r0 = r9.f82414b
            long r2 = (long) r3
            long r0 = r0 + r2
            r9.f82414b = r0
            goto Lf
        L4d:
            r2 = 2048(0x800, float:2.87E-42)
            if (r0 >= r2) goto L76
            r2 = 2
            wk.D r3 = r9.S(r2)
            int r4 = r3.f82382c
            int r5 = r0 >> 6
            r5 = r5 | 192(0xc0, float:2.69E-43)
            byte r5 = (byte) r5
            byte[] r6 = r3.f82380a
            r6[r4] = r5
            int r5 = r4 + 1
            r0 = r0 & 63
            r0 = r0 | r1
            byte r0 = (byte) r0
            r6[r5] = r0
            int r4 = r4 + r2
            r3.f82382c = r4
            long r0 = r9.f82414b
            r2 = 2
            long r0 = r0 + r2
            r9.f82414b = r0
        L73:
            int r10 = r10 + 1
            goto Lf
        L76:
            r2 = 55296(0xd800, float:7.7486E-41)
            r3 = 63
            if (r0 < r2) goto Le3
            r2 = 57343(0xdfff, float:8.0355E-41)
            if (r0 <= r2) goto L83
            goto Le3
        L83:
            int r2 = r10 + 1
            if (r2 >= r11) goto L8c
            char r4 = r12.charAt(r2)
            goto L8d
        L8c:
            r4 = 0
        L8d:
            r5 = 56319(0xdbff, float:7.892E-41)
            if (r0 > r5) goto Ldd
            r5 = 56320(0xdc00, float:7.8921E-41)
            if (r5 > r4) goto Ldd
            r5 = 57344(0xe000, float:8.0356E-41)
            if (r4 >= r5) goto Ldd
            r0 = r0 & 1023(0x3ff, float:1.434E-42)
            int r0 = r0 << 10
            r2 = r4 & 1023(0x3ff, float:1.434E-42)
            r0 = r0 | r2
            r2 = 65536(0x10000, float:9.1835E-41)
            int r0 = r0 + r2
            r2 = 4
            wk.D r4 = r9.S(r2)
            int r5 = r4.f82382c
            int r6 = r0 >> 18
            r6 = r6 | 240(0xf0, float:3.36E-43)
            byte r6 = (byte) r6
            byte[] r7 = r4.f82380a
            r7[r5] = r6
            int r6 = r5 + 1
            int r8 = r0 >> 12
            r8 = r8 & r3
            r8 = r8 | r1
            byte r8 = (byte) r8
            r7[r6] = r8
            int r6 = r5 + 2
            int r8 = r0 >> 6
            r8 = r8 & r3
            r8 = r8 | r1
            byte r8 = (byte) r8
            r7[r6] = r8
            int r6 = r5 + 3
            r0 = r0 & r3
            r0 = r0 | r1
            byte r0 = (byte) r0
            r7[r6] = r0
            int r5 = r5 + r2
            r4.f82382c = r5
            long r0 = r9.f82414b
            r2 = 4
            long r0 = r0 + r2
            r9.f82414b = r0
            int r10 = r10 + 2
            goto Lf
        Ldd:
            r9.o0(r3)
            r10 = r2
            goto Lf
        Le3:
            r2 = 3
            wk.D r4 = r9.S(r2)
            int r5 = r4.f82382c
            int r6 = r0 >> 12
            r6 = r6 | 224(0xe0, float:3.14E-43)
            byte r6 = (byte) r6
            byte[] r7 = r4.f82380a
            r7[r5] = r6
            int r6 = r5 + 1
            int r8 = r0 >> 6
            r3 = r3 & r8
            r3 = r3 | r1
            byte r3 = (byte) r3
            r7[r6] = r3
            int r3 = r5 + 2
            r0 = r0 & 63
            r0 = r0 | r1
            byte r0 = (byte) r0
            r7[r3] = r0
            int r5 = r5 + r2
            r4.f82382c = r5
            long r0 = r9.f82414b
            r2 = 3
            long r0 = r0 + r2
            r9.f82414b = r0
            goto L73
        L110:
            return
        L111:
            java.lang.String r9 = "endIndex > string.length: "
            java.lang.String r10 = " > "
            java.lang.StringBuilder r9 = J3.C1334e.c(r11, r9, r10)
            int r10 = r12.length()
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        L12e:
            java.lang.String r9 = "endIndex < beginIndex: "
            java.lang.String r12 = " < "
            java.lang.String r9 = J3.r.d(r11, r10, r9, r12)
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        L140:
            java.lang.String r9 = "beginIndex < 0: "
            java.lang.String r9 = F9.c.a(r10, r9)
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
    }

    public final void M0(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "string"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            int r1 = r3.length()
            r2.L0(r0, r1, r3)
            return
    }

    public final void N0(int r19) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = 0
            r3 = 8
            r4 = 4
            r5 = 3
            r6 = 6
            r7 = 2
            r8 = 1
            r9 = 128(0x80, float:1.8E-43)
            if (r1 >= r9) goto L14
            r18.o0(r19)
            return
        L14:
            r10 = 2048(0x800, float:2.87E-42)
            r11 = 63
            if (r1 >= r10) goto L3a
            wk.D r2 = r0.S(r7)
            int r3 = r2.f82382c
            int r4 = r1 >> 6
            r4 = r4 | 192(0xc0, float:2.69E-43)
            byte r4 = (byte) r4
            byte[] r5 = r2.f82380a
            r5[r3] = r4
            int r8 = r8 + r3
            r1 = r1 & r11
            r1 = r1 | r9
            byte r1 = (byte) r1
            r5[r8] = r1
            int r3 = r3 + r7
            r2.f82382c = r3
            long r1 = r0.f82414b
            r3 = 2
            long r1 = r1 + r3
            r0.f82414b = r1
            return
        L3a:
            r10 = 55296(0xd800, float:7.7486E-41)
            if (r10 > r1) goto L48
            r10 = 57344(0xe000, float:8.0356E-41)
            if (r1 >= r10) goto L48
            r0.o0(r11)
            return
        L48:
            r10 = 65536(0x10000, float:9.1835E-41)
            if (r1 >= r10) goto L74
            wk.D r2 = r0.S(r5)
            int r3 = r2.f82382c
            int r4 = r1 >> 12
            r4 = r4 | 224(0xe0, float:3.14E-43)
            byte r4 = (byte) r4
            byte[] r10 = r2.f82380a
            r10[r3] = r4
            int r8 = r8 + r3
            int r4 = r1 >> 6
            r4 = r4 & r11
            r4 = r4 | r9
            byte r4 = (byte) r4
            r10[r8] = r4
            int r7 = r7 + r3
            r1 = r1 & r11
            r1 = r1 | r9
            byte r1 = (byte) r1
            r10[r7] = r1
            int r3 = r3 + r5
            r2.f82382c = r3
            long r1 = r0.f82414b
            r3 = 3
            long r1 = r1 + r3
            r0.f82414b = r1
            return
        L74:
            r10 = 1114111(0x10ffff, float:1.561202E-39)
            if (r1 > r10) goto La9
            wk.D r2 = r0.S(r4)
            int r3 = r2.f82382c
            int r10 = r1 >> 18
            r10 = r10 | 240(0xf0, float:3.36E-43)
            byte r10 = (byte) r10
            byte[] r12 = r2.f82380a
            r12[r3] = r10
            int r8 = r8 + r3
            int r10 = r1 >> 12
            r10 = r10 & r11
            r10 = r10 | r9
            byte r10 = (byte) r10
            r12[r8] = r10
            int r7 = r7 + r3
            int r6 = r1 >> 6
            r6 = r6 & r11
            r6 = r6 | r9
            byte r6 = (byte) r6
            r12[r7] = r6
            int r5 = r5 + r3
            r1 = r1 & r11
            r1 = r1 | r9
            byte r1 = (byte) r1
            r12[r5] = r1
            int r3 = r3 + r4
            r2.f82382c = r3
            long r1 = r0.f82414b
            r3 = 4
            long r1 = r1 + r3
            r0.f82414b = r1
            return
        La9:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Unexpected code point: 0x"
            r9.<init>(r10)
            if (r1 == 0) goto L107
            char[] r10 = xk.b.f84140a
            int r11 = r1 >> 28
            r11 = r11 & 15
            char r11 = r10[r11]
            int r12 = r1 >> 24
            r12 = r12 & 15
            char r12 = r10[r12]
            int r13 = r1 >> 20
            r13 = r13 & 15
            char r13 = r10[r13]
            int r14 = r1 >> 16
            r14 = r14 & 15
            char r14 = r10[r14]
            int r15 = r1 >> 12
            r15 = r15 & 15
            char r15 = r10[r15]
            int r16 = r1 >> 8
            r16 = r16 & 15
            char r16 = r10[r16]
            int r17 = r1 >> 4
            r17 = r17 & 15
            char r17 = r10[r17]
            r1 = r1 & 15
            char r1 = r10[r1]
            char[] r10 = new char[r3]
            r10[r2] = r11
            r10[r8] = r12
            r10[r7] = r13
            r10[r5] = r14
            r10[r4] = r15
            r4 = 5
            r10[r4] = r16
            r10[r6] = r17
            r4 = 7
            r10[r4] = r1
        Lf8:
            if (r2 >= r3) goto L102
            char r1 = r10[r2]
            r4 = 48
            if (r1 != r4) goto L102
            int r2 = r2 + r8
            goto Lf8
        L102:
            java.lang.String r1 = Gj.w.u(r10, r2, r3)
            goto L109
        L107:
            java.lang.String r1 = "0"
        L109:
            r9.append(r1)
            java.lang.String r1 = r9.toString()
            r0.<init>(r1)
            throw r0
    }

    @Override // wk.InterfaceC6717g
    public final /* bridge */ /* synthetic */ wk.InterfaceC6717g P(java.lang.String r1) {
            r0 = this;
            r0.M0(r1)
            return r0
    }

    public final wk.D S(int r3) {
            r2 = this;
            r0 = 1
            if (r3 < r0) goto L2e
            r0 = 8192(0x2000, float:1.148E-41)
            if (r3 > r0) goto L2e
            wk.D r1 = r2.f82413a
            if (r1 != 0) goto L16
            wk.D r3 = wk.E.b()
            r2.f82413a = r3
            r3.f82386g = r3
            r3.f82385f = r3
            return r3
        L16:
            wk.D r2 = r1.f82386g
            kotlin.jvm.internal.l.d(r2)
            int r1 = r2.f82382c
            int r1 = r1 + r3
            if (r1 > r0) goto L26
            boolean r3 = r2.f82384e
            if (r3 != 0) goto L25
            goto L26
        L25:
            return r2
        L26:
            wk.D r3 = wk.E.b()
            r2.b(r3)
            return r3
        L2e:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "unexpected capacity"
            r2.<init>(r3)
            throw r2
    }

    @Override // wk.InterfaceC6718h
    public final long T(wk.InterfaceC6717g r5) throws java.io.IOException {
            r4 = this;
            long r0 = r4.f82414b
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 <= 0) goto Lb
            r5.a0(r4, r0)
        Lb:
            return r0
    }

    @Override // wk.InterfaceC6717g
    public final wk.InterfaceC6717g W(byte[] r2) {
            r1 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r2.length
            r1.c0(r0, r2)
            return r1
    }

    @Override // wk.InterfaceC6717g
    public final /* bridge */ /* synthetic */ wk.InterfaceC6717g X(wk.C6719i r1) {
            r0 = this;
            r0.e0(r1)
            return r0
    }

    @Override // wk.InterfaceC6717g
    public final /* bridge */ /* synthetic */ wk.InterfaceC6717g Z(long r1) {
            r0 = this;
            r0.v0(r1)
            return r0
    }

    public final void a() {
            r2 = this;
            long r0 = r2.f82414b
            r2.C(r0)
            return
    }

    @Override // wk.G
    public final void a0(wk.C6716f r9, long r10) {
            r8 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r9, r0)
            if (r9 == r8) goto L11b
            long r1 = r9.f82414b
            r3 = 0
            r5 = r10
            E0.x.l(r1, r3, r5)
        Lf:
            r0 = 0
            int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r0 <= 0) goto L11a
            wk.D r0 = r9.f82413a
            kotlin.jvm.internal.l.d(r0)
            int r0 = r0.f82382c
            wk.D r1 = r9.f82413a
            kotlin.jvm.internal.l.d(r1)
            int r1 = r1.f82381b
            int r0 = r0 - r1
            long r0 = (long) r0
            int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            r1 = 0
            if (r0 >= 0) goto La4
            wk.D r0 = r8.f82413a
            if (r0 == 0) goto L31
            wk.D r0 = r0.f82386g
            goto L32
        L31:
            r0 = 0
        L32:
            if (r0 == 0) goto L60
            boolean r2 = r0.f82384e
            if (r2 == 0) goto L60
            int r2 = r0.f82382c
            long r2 = (long) r2
            long r2 = r2 + r10
            boolean r4 = r0.f82383d
            if (r4 == 0) goto L42
            r4 = r1
            goto L44
        L42:
            int r4 = r0.f82381b
        L44:
            long r4 = (long) r4
            long r2 = r2 - r4
            r4 = 8192(0x2000, double:4.0474E-320)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 > 0) goto L60
            wk.D r1 = r9.f82413a
            kotlin.jvm.internal.l.d(r1)
            int r2 = (int) r10
            r1.d(r0, r2)
            long r0 = r9.f82414b
            long r0 = r0 - r10
            r9.f82414b = r0
            long r0 = r8.f82414b
            long r0 = r0 + r10
            r8.f82414b = r0
            return
        L60:
            wk.D r0 = r9.f82413a
            kotlin.jvm.internal.l.d(r0)
            int r2 = (int) r10
            if (r2 <= 0) goto L9c
            int r3 = r0.f82382c
            int r4 = r0.f82381b
            int r3 = r3 - r4
            if (r2 > r3) goto L9c
            r3 = 1024(0x400, float:1.435E-42)
            if (r2 < r3) goto L78
            wk.D r3 = r0.c()
            goto L87
        L78:
            wk.D r3 = wk.E.b()
            int r4 = r0.f82381b
            int r5 = r4 + r2
            byte[] r6 = r0.f82380a
            byte[] r7 = r3.f82380a
            p242la.C5335f0.h(r1, r6, r4, r7, r5)
        L87:
            int r4 = r3.f82381b
            int r4 = r4 + r2
            r3.f82382c = r4
            int r4 = r0.f82381b
            int r4 = r4 + r2
            r0.f82381b = r4
            wk.D r0 = r0.f82386g
            kotlin.jvm.internal.l.d(r0)
            r0.b(r3)
            r9.f82413a = r3
            goto La4
        L9c:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "byteCount out of range"
            r8.<init>(r9)
            throw r8
        La4:
            wk.D r0 = r9.f82413a
            kotlin.jvm.internal.l.d(r0)
            int r2 = r0.f82382c
            int r3 = r0.f82381b
            int r2 = r2 - r3
            long r2 = (long) r2
            wk.D r4 = r0.a()
            r9.f82413a = r4
            wk.D r4 = r8.f82413a
            if (r4 != 0) goto Lc0
            r8.f82413a = r0
            r0.f82386g = r0
            r0.f82385f = r0
            goto L105
        Lc0:
            wk.D r4 = r4.f82386g
            kotlin.jvm.internal.l.d(r4)
            r4.b(r0)
            wk.D r4 = r0.f82386g
            if (r4 == r0) goto L112
            kotlin.jvm.internal.l.d(r4)
            boolean r4 = r4.f82384e
            if (r4 != 0) goto Ld4
            goto L105
        Ld4:
            int r4 = r0.f82382c
            int r5 = r0.f82381b
            int r4 = r4 - r5
            wk.D r5 = r0.f82386g
            kotlin.jvm.internal.l.d(r5)
            int r5 = r5.f82382c
            int r5 = 8192 - r5
            wk.D r6 = r0.f82386g
            kotlin.jvm.internal.l.d(r6)
            boolean r6 = r6.f82383d
            if (r6 == 0) goto Lec
            goto Lf3
        Lec:
            wk.D r1 = r0.f82386g
            kotlin.jvm.internal.l.d(r1)
            int r1 = r1.f82381b
        Lf3:
            int r5 = r5 + r1
            if (r4 <= r5) goto Lf7
            goto L105
        Lf7:
            wk.D r1 = r0.f82386g
            kotlin.jvm.internal.l.d(r1)
            r0.d(r1, r4)
            r0.a()
            wk.E.a(r0)
        L105:
            long r0 = r9.f82414b
            long r0 = r0 - r2
            r9.f82414b = r0
            long r0 = r8.f82414b
            long r0 = r0 + r2
            r8.f82414b = r0
            long r10 = r10 - r2
            goto Lf
        L112:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "cannot compact"
            r8.<init>(r9)
            throw r8
        L11a:
            return
        L11b:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "source == this"
            r8.<init>(r9)
            throw r8
    }

    public final long b() {
            r5 = this;
            long r0 = r5.f82414b
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L9
            return r2
        L9:
            wk.D r5 = r5.f82413a
            kotlin.jvm.internal.l.d(r5)
            wk.D r5 = r5.f82386g
            kotlin.jvm.internal.l.d(r5)
            int r2 = r5.f82382c
            r3 = 8192(0x2000, float:1.148E-41)
            if (r2 >= r3) goto L22
            boolean r3 = r5.f82384e
            if (r3 == 0) goto L22
            int r5 = r5.f82381b
            int r2 = r2 - r5
            long r2 = (long) r2
            long r0 = r0 - r2
        L22:
            return r0
    }

    public final void c(wk.C6716f r8, long r9, long r11) {
            r7 = this;
            java.lang.String r0 = "out"
            kotlin.jvm.internal.l.g(r8, r0)
            long r1 = r7.f82414b
            r3 = r9
            r5 = r11
            E0.x.l(r1, r3, r5)
            r9 = 0
            int r11 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r11 != 0) goto L13
            goto L65
        L13:
            long r11 = r8.f82414b
            long r11 = r11 + r5
            r8.f82414b = r11
            wk.D r7 = r7.f82413a
        L1a:
            kotlin.jvm.internal.l.d(r7)
            int r11 = r7.f82382c
            int r12 = r7.f82381b
            int r11 = r11 - r12
            long r11 = (long) r11
            int r0 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r0 < 0) goto L2b
            long r3 = r3 - r11
            wk.D r7 = r7.f82385f
            goto L1a
        L2b:
            r11 = r5
        L2c:
            int r0 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r0 <= 0) goto L65
            kotlin.jvm.internal.l.d(r7)
            wk.D r0 = r7.c()
            int r1 = r0.f82381b
            int r2 = (int) r3
            int r1 = r1 + r2
            r0.f82381b = r1
            int r2 = (int) r11
            int r1 = r1 + r2
            int r2 = r0.f82382c
            int r1 = java.lang.Math.min(r1, r2)
            r0.f82382c = r1
            wk.D r1 = r8.f82413a
            if (r1 != 0) goto L52
            r0.f82386g = r0
            r0.f82385f = r0
            r8.f82413a = r0
            goto L5a
        L52:
            wk.D r1 = r1.f82386g
            kotlin.jvm.internal.l.d(r1)
            r1.b(r0)
        L5a:
            int r1 = r0.f82382c
            int r0 = r0.f82381b
            int r1 = r1 - r0
            long r0 = (long) r1
            long r11 = r11 - r0
            wk.D r7 = r7.f82385f
            r3 = r9
            goto L2c
        L65:
            return
    }

    public final void c0(int r9, byte[] r10) {
            r8 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r10, r0)
            int r0 = r10.length
            long r1 = (long) r0
            r0 = 0
            long r3 = (long) r0
            long r5 = (long) r9
            E0.x.l(r1, r3, r5)
        Ld:
            if (r0 >= r9) goto L2e
            r1 = 1
            wk.D r1 = r8.S(r1)
            int r2 = r9 - r0
            int r3 = r1.f82382c
            int r3 = 8192 - r3
            int r2 = java.lang.Math.min(r2, r3)
            int r3 = r1.f82382c
            int r4 = r0 + r2
            byte[] r7 = r1.f82380a
            p242la.C5335f0.h(r3, r10, r0, r7, r4)
            int r0 = r1.f82382c
            int r0 = r0 + r2
            r1.f82382c = r0
            r0 = r4
            goto Ld
        L2e:
            long r9 = r8.f82414b
            long r9 = r9 + r5
            r8.f82414b = r9
            return
    }

    public final java.lang.Object clone() {
            r6 = this;
            wk.f r0 = new wk.f
            r0.<init>()
            long r1 = r6.f82414b
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto Le
            return r0
        Le:
            wk.D r1 = r6.f82413a
            kotlin.jvm.internal.l.d(r1)
            wk.D r2 = r1.c()
            r0.f82413a = r2
            r2.f82386g = r2
            r2.f82385f = r2
            wk.D r3 = r1.f82385f
        L1f:
            if (r3 == r1) goto L33
            wk.D r4 = r2.f82386g
            kotlin.jvm.internal.l.d(r4)
            kotlin.jvm.internal.l.d(r3)
            wk.D r5 = r3.c()
            r4.b(r5)
            wk.D r3 = r3.f82385f
            goto L1f
        L33:
            long r1 = r6.f82414b
            r0.f82414b = r1
            return r0
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, wk.G
    public final void close() {
            r0 = this;
            return
    }

    public final void e0(wk.C6719i r2) {
            r1 = this;
            java.lang.String r0 = "byteString"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r2.n()
            r2.B(r1, r0)
            return
    }

    public final boolean equals(java.lang.Object r21) {
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = 1
            if (r0 != r1) goto L8
            return r2
        L8:
            boolean r3 = r1 instanceof wk.C6716f
            r4 = 0
            if (r3 != 0) goto Le
            return r4
        Le:
            long r5 = r0.f82414b
            wk.f r1 = (wk.C6716f) r1
            long r7 = r1.f82414b
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 == 0) goto L19
            return r4
        L19:
            r7 = 0
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 != 0) goto L20
            return r2
        L20:
            wk.D r3 = r0.f82413a
            kotlin.jvm.internal.l.d(r3)
            wk.D r1 = r1.f82413a
            kotlin.jvm.internal.l.d(r1)
            int r5 = r3.f82381b
            int r6 = r1.f82381b
            r9 = r7
        L2f:
            long r11 = r0.f82414b
            int r11 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r11 >= 0) goto L86
            int r11 = r3.f82382c
            int r11 = r11 - r5
            int r12 = r1.f82382c
            int r12 = r12 - r6
            int r11 = java.lang.Math.min(r11, r12)
            long r11 = (long) r11
            r13 = r7
        L41:
            int r15 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r15 >= 0) goto L63
            int r15 = r5 + 1
            r16 = r2
            byte[] r2 = r3.f82380a
            r2 = r2[r5]
            int r5 = r6 + 1
            r17 = r4
            byte[] r4 = r1.f82380a
            r4 = r4[r6]
            if (r2 == r4) goto L58
            return r17
        L58:
            r18 = 1
            long r13 = r13 + r18
            r6 = r5
            r5 = r15
            r2 = r16
            r4 = r17
            goto L41
        L63:
            r16 = r2
            r17 = r4
            int r2 = r3.f82382c
            if (r5 != r2) goto L74
            wk.D r2 = r3.f82385f
            kotlin.jvm.internal.l.d(r2)
            int r3 = r2.f82381b
            r5 = r3
            r3 = r2
        L74:
            int r2 = r1.f82382c
            if (r6 != r2) goto L80
            wk.D r1 = r1.f82385f
            kotlin.jvm.internal.l.d(r1)
            int r2 = r1.f82381b
            r6 = r2
        L80:
            long r9 = r9 + r11
            r2 = r16
            r4 = r17
            goto L2f
        L86:
            r16 = r2
            return r16
    }

    public final void f0(wk.I r5) throws java.io.IOException {
            r4 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r5, r0)
        L5:
            r0 = 8192(0x2000, double:4.0474E-320)
            long r0 = r5.m0(r4, r0)
            r2 = -1
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L12
            goto L5
        L12:
            return
    }

    @Override // wk.G, java.io.Flushable
    public final void flush() {
            r0 = this;
            return
    }

    @Override // wk.InterfaceC6718h
    public final wk.C6716f g() {
            r0 = this;
            return r0
    }

    public final boolean h() {
            r4 = this;
            long r0 = r4.f82414b
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto La
            r4 = 1
            return r4
        La:
            r4 = 0
            return r4
    }

    @Override // wk.InterfaceC6718h
    public final byte[] h0() {
            r2 = this;
            long r0 = r2.f82414b
            byte[] r2 = r2.n(r0)
            return r2
    }

    public final int hashCode() {
            r5 = this;
            wk.D r0 = r5.f82413a
            if (r0 != 0) goto L6
            r5 = 0
            return r5
        L6:
            r1 = 1
        L7:
            int r2 = r0.f82381b
            int r3 = r0.f82382c
        Lb:
            if (r2 >= r3) goto L17
            int r1 = r1 * 31
            byte[] r4 = r0.f82380a
            r4 = r4[r2]
            int r1 = r1 + r4
            int r2 = r2 + 1
            goto Lb
        L17:
            wk.D r0 = r0.f82385f
            kotlin.jvm.internal.l.d(r0)
            wk.D r2 = r5.f82413a
            if (r0 != r2) goto L7
            return r1
    }

    public final byte i(long r7) {
            r6 = this;
            long r0 = r6.f82414b
            r4 = 1
            r2 = r7
            E0.x.l(r0, r2, r4)
            wk.D r7 = r6.f82413a
            if (r7 == 0) goto L4d
            long r0 = r6.f82414b
            long r4 = r0 - r2
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 >= 0) goto L30
        L14:
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 <= 0) goto L25
            wk.D r7 = r7.f82386g
            kotlin.jvm.internal.l.d(r7)
            int r6 = r7.f82382c
            int r8 = r7.f82381b
            int r6 = r6 - r8
            long r4 = (long) r6
            long r0 = r0 - r4
            goto L14
        L25:
            int r6 = r7.f82381b
            long r4 = (long) r6
            long r4 = r4 + r2
            long r4 = r4 - r0
            int r6 = (int) r4
            byte[] r7 = r7.f82380a
            r6 = r7[r6]
            return r6
        L30:
            r0 = 0
        L32:
            int r6 = r7.f82382c
            int r8 = r7.f82381b
            int r6 = r6 - r8
            long r4 = (long) r6
            long r4 = r4 + r0
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 > 0) goto L44
            wk.D r7 = r7.f82385f
            kotlin.jvm.internal.l.d(r7)
            r0 = r4
            goto L32
        L44:
            long r4 = (long) r8
            long r4 = r4 + r2
            long r4 = r4 - r0
            int r6 = (int) r4
            byte[] r7 = r7.f82380a
            r6 = r7[r6]
            return r6
        L4d:
            r6 = 0
            kotlin.jvm.internal.l.d(r6)
            throw r6
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
            r0 = this;
            r0 = 1
            return r0
    }

    public final long j(wk.C6719i r12) {
            r11 = this;
            java.lang.String r0 = "targetBytes"
            kotlin.jvm.internal.l.g(r12, r0)
            wk.D r0 = r11.f82413a
            if (r0 != 0) goto Lb
            goto L10a
        Lb:
            long r1 = r11.f82414b
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r6 = 1
            r7 = 2
            r8 = 0
            if (r5 >= 0) goto L93
        L16:
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 <= 0) goto L27
            wk.D r0 = r0.f82386g
            kotlin.jvm.internal.l.d(r0)
            int r5 = r0.f82382c
            int r9 = r0.f82381b
            int r5 = r5 - r9
            long r9 = (long) r5
            long r1 = r1 - r9
            goto L16
        L27:
            byte[] r12 = r12.f82417a
            int r5 = r12.length
            if (r5 != r7) goto L60
            r5 = r12[r8]
            r12 = r12[r6]
        L30:
            long r6 = r11.f82414b
            int r6 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r6 >= 0) goto L10a
            int r6 = r0.f82381b
            long r6 = (long) r6
            long r6 = r6 + r3
            long r6 = r6 - r1
            int r3 = (int) r6
            int r4 = r0.f82382c
        L3e:
            if (r3 >= r4) goto L52
            byte[] r6 = r0.f82380a
            r6 = r6[r3]
            if (r6 == r5) goto L4c
            if (r6 != r12) goto L49
            goto L4c
        L49:
            int r3 = r3 + 1
            goto L3e
        L4c:
            int r11 = r0.f82381b
        L4e:
            int r3 = r3 - r11
            long r11 = (long) r3
            long r11 = r11 + r1
            return r11
        L52:
            int r3 = r0.f82382c
            int r4 = r0.f82381b
            int r3 = r3 - r4
            long r3 = (long) r3
            long r3 = r3 + r1
            wk.D r0 = r0.f82385f
            kotlin.jvm.internal.l.d(r0)
            r1 = r3
            goto L30
        L60:
            long r5 = r11.f82414b
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 >= 0) goto L10a
            int r5 = r0.f82381b
            long r5 = (long) r5
            long r5 = r5 + r3
            long r5 = r5 - r1
            int r3 = (int) r5
            int r4 = r0.f82382c
        L6e:
            if (r3 >= r4) goto L85
            byte[] r5 = r0.f82380a
            r5 = r5[r3]
            int r6 = r12.length
            r7 = r8
        L76:
            if (r7 >= r6) goto L82
            r9 = r12[r7]
            if (r5 != r9) goto L7f
        L7c:
            int r11 = r0.f82381b
            goto L4e
        L7f:
            int r7 = r7 + 1
            goto L76
        L82:
            int r3 = r3 + 1
            goto L6e
        L85:
            int r3 = r0.f82382c
            int r4 = r0.f82381b
            int r3 = r3 - r4
            long r3 = (long) r3
            long r3 = r3 + r1
            wk.D r0 = r0.f82385f
            kotlin.jvm.internal.l.d(r0)
            r1 = r3
            goto L60
        L93:
            r1 = r3
        L94:
            int r5 = r0.f82382c
            int r9 = r0.f82381b
            int r5 = r5 - r9
            long r9 = (long) r5
            long r9 = r9 + r1
            int r5 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r5 > 0) goto La6
            wk.D r0 = r0.f82385f
            kotlin.jvm.internal.l.d(r0)
            r1 = r9
            goto L94
        La6:
            byte[] r12 = r12.f82417a
            int r5 = r12.length
            if (r5 != r7) goto Ld9
            r5 = r12[r8]
            r12 = r12[r6]
        Laf:
            long r6 = r11.f82414b
            int r6 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r6 >= 0) goto L10a
            int r6 = r0.f82381b
            long r6 = (long) r6
            long r6 = r6 + r3
            long r6 = r6 - r1
            int r3 = (int) r6
            int r4 = r0.f82382c
        Lbd:
            if (r3 >= r4) goto Lcb
            byte[] r6 = r0.f82380a
            r6 = r6[r3]
            if (r6 == r5) goto L4c
            if (r6 != r12) goto Lc8
            goto L4c
        Lc8:
            int r3 = r3 + 1
            goto Lbd
        Lcb:
            int r3 = r0.f82382c
            int r4 = r0.f82381b
            int r3 = r3 - r4
            long r3 = (long) r3
            long r3 = r3 + r1
            wk.D r0 = r0.f82385f
            kotlin.jvm.internal.l.d(r0)
            r1 = r3
            goto Laf
        Ld9:
            long r5 = r11.f82414b
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 >= 0) goto L10a
            int r5 = r0.f82381b
            long r5 = (long) r5
            long r5 = r5 + r3
            long r5 = r5 - r1
            int r3 = (int) r5
            int r4 = r0.f82382c
        Le7:
            if (r3 >= r4) goto Lfc
            byte[] r5 = r0.f82380a
            r5 = r5[r3]
            int r6 = r12.length
            r7 = r8
        Lef:
            if (r7 >= r6) goto Lf9
            r9 = r12[r7]
            if (r5 != r9) goto Lf6
            goto L7c
        Lf6:
            int r7 = r7 + 1
            goto Lef
        Lf9:
            int r3 = r3 + 1
            goto Le7
        Lfc:
            int r3 = r0.f82382c
            int r4 = r0.f82381b
            int r3 = r3 - r4
            long r3 = (long) r3
            long r3 = r3 + r1
            wk.D r0 = r0.f82385f
            kotlin.jvm.internal.l.d(r0)
            r1 = r3
            goto Ld9
        L10a:
            r11 = -1
            return r11
    }

    public final boolean k(wk.C6719i r8) {
            r7 = this;
            java.lang.String r0 = "bytes"
            kotlin.jvm.internal.l.g(r8, r0)
            byte[] r0 = r8.f82417a
            int r1 = r0.length
            r2 = 0
            if (r1 < 0) goto L2a
            long r3 = r7.f82414b
            long r5 = (long) r1
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 < 0) goto L2a
            int r0 = r0.length
            if (r0 >= r1) goto L16
            goto L2a
        L16:
            r0 = r2
        L17:
            if (r0 >= r1) goto L28
            long r3 = (long) r0
            byte r3 = r7.i(r3)
            byte[] r4 = r8.f82417a
            r4 = r4[r0]
            if (r3 == r4) goto L25
            goto L2a
        L25:
            int r0 = r0 + 1
            goto L17
        L28:
            r7 = 1
            return r7
        L2a:
            return r2
    }

    @Override // wk.InterfaceC6717g
    public final /* bridge */ /* synthetic */ wk.InterfaceC6717g k0(int r1) {
            r0 = this;
            r0.o0(r1)
            return r0
    }

    public final int l(byte[] r8, int r9, int r10) {
            r7 = this;
            int r0 = r8.length
            long r1 = (long) r0
            long r3 = (long) r9
            long r5 = (long) r10
            E0.x.l(r1, r3, r5)
            wk.D r0 = r7.f82413a
            if (r0 != 0) goto Ld
            r7 = -1
            return r7
        Ld:
            int r1 = r0.f82382c
            int r2 = r0.f82381b
            int r1 = r1 - r2
            int r10 = java.lang.Math.min(r10, r1)
            int r1 = r0.f82381b
            int r2 = r1 + r10
            byte[] r3 = r0.f82380a
            p242la.C5335f0.h(r9, r3, r1, r8, r2)
            int r8 = r0.f82381b
            int r8 = r8 + r10
            r0.f82381b = r8
            long r1 = r7.f82414b
            long r3 = (long) r10
            long r1 = r1 - r3
            r7.f82414b = r1
            int r9 = r0.f82382c
            if (r8 != r9) goto L37
            wk.D r8 = r0.a()
            r7.f82413a = r8
            wk.E.a(r0)
        L37:
            return r10
    }

    public final byte m() throws java.io.EOFException {
            r8 = this;
            long r0 = r8.f82414b
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L2d
            wk.D r0 = r8.f82413a
            kotlin.jvm.internal.l.d(r0)
            int r1 = r0.f82381b
            int r2 = r0.f82382c
            int r3 = r1 + 1
            byte[] r4 = r0.f82380a
            r1 = r4[r1]
            long r4 = r8.f82414b
            r6 = 1
            long r4 = r4 - r6
            r8.f82414b = r4
            if (r3 != r2) goto L2a
            wk.D r2 = r0.a()
            r8.f82413a = r2
            wk.E.a(r0)
            return r1
        L2a:
            r0.f82381b = r3
            return r1
        L2d:
            java.io.EOFException r8 = new java.io.EOFException
            r8.<init>()
            throw r8
    }

    @Override // wk.I
    public final long m0(wk.C6716f r5, long r6) {
            r4 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = 0
            int r2 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r2 < 0) goto L1d
            long r2 = r4.f82414b
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L14
            r4 = -1
            return r4
        L14:
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 <= 0) goto L19
            r6 = r2
        L19:
            r5.a0(r4, r6)
            return r6
        L1d:
            java.lang.String r4 = "byteCount < 0: "
            java.lang.String r4 = C3.J.b(r6, r4)
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
    }

    public final byte[] n(long r4) throws java.io.EOFException {
            r3 = this;
            r0 = 0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L31
            r0 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 > 0) goto L31
            long r0 = r3.f82414b
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 < 0) goto L2b
            int r4 = (int) r4
            byte[] r5 = new byte[r4]
            r0 = 0
        L17:
            if (r0 >= r4) goto L2a
            int r1 = r4 - r0
            int r1 = r3.l(r5, r0, r1)
            r2 = -1
            if (r1 == r2) goto L24
            int r0 = r0 + r1
            goto L17
        L24:
            java.io.EOFException r3 = new java.io.EOFException
            r3.<init>()
            throw r3
        L2a:
            return r5
        L2b:
            java.io.EOFException r3 = new java.io.EOFException
            r3.<init>()
            throw r3
        L31:
            java.lang.String r3 = "byteCount: "
            java.lang.String r3 = C3.J.b(r4, r3)
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    public final wk.C6719i o(long r3) throws java.io.EOFException {
            r2 = this;
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 < 0) goto L32
            r0 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 > 0) goto L32
            long r0 = r2.f82414b
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 < 0) goto L2c
            r0 = 4096(0x1000, double:2.0237E-320)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 < 0) goto L22
            int r0 = (int) r3
            wk.i r0 = r2.G(r0)
            r2.C(r3)
            return r0
        L22:
            wk.i r0 = new wk.i
            byte[] r2 = r2.n(r3)
            r0.<init>(r2)
            return r0
        L2c:
            java.io.EOFException r2 = new java.io.EOFException
            r2.<init>()
            throw r2
        L32:
            java.lang.String r2 = "byteCount: "
            java.lang.String r2 = C3.J.b(r3, r2)
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }

    public final void o0(int r5) {
            r4 = this;
            r0 = 1
            wk.D r0 = r4.S(r0)
            int r1 = r0.f82382c
            int r2 = r1 + 1
            r0.f82382c = r2
            byte r5 = (byte) r5
            byte[] r0 = r0.f82380a
            r0[r1] = r5
            long r0 = r4.f82414b
            r2 = 1
            long r0 = r0 + r2
            r4.f82414b = r0
            return
    }

    public final long p() throws java.io.EOFException {
            r21 = this;
            r0 = r21
            r1 = 2
            r2 = 48
            long r5 = r0.f82414b
            r7 = 0
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 == 0) goto Lf9
            r5 = -7
            r9 = r7
            r11 = 0
            r12 = 0
            r13 = 0
        L13:
            wk.D r14 = r0.f82413a
            kotlin.jvm.internal.l.d(r14)
            int r15 = r14.f82381b
            r16 = 0
            int r3 = r14.f82382c
        L1e:
            if (r15 >= r3) goto L84
            r17 = 1
            byte[] r4 = r14.f82380a
            r4 = r4[r15]
            r18 = r2
            if (r4 < r2) goto L6b
            r2 = 57
            if (r4 > r2) goto L6b
            int r2 = 48 - r4
            r19 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            int r19 = (r9 > r19 ? 1 : (r9 == r19 ? 0 : -1))
            if (r19 < 0) goto L4b
            if (r19 != 0) goto L43
            r19 = r7
            long r7 = (long) r2
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r7 >= 0) goto L45
            goto L4b
        L43:
            r19 = r7
        L45:
            r7 = 10
            long r9 = r9 * r7
            long r7 = (long) r2
            long r9 = r9 + r7
            goto L78
        L4b:
            wk.f r0 = new wk.f
            r0.<init>()
            r0.v0(r9)
            r0.o0(r4)
            if (r12 != 0) goto L5b
            r0.m()
        L5b:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.String r0 = r0.z()
            java.lang.String r2 = "Number too large: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        L6b:
            r19 = r7
            r2 = 45
            if (r4 != r2) goto L81
            if (r11 != 0) goto L81
            r7 = 1
            long r5 = r5 - r7
            r12 = r17
        L78:
            int r15 = r15 + 1
            int r11 = r11 + 1
            r2 = r18
            r7 = r19
            goto L1e
        L81:
            r13 = r17
            goto L8a
        L84:
            r18 = r2
            r19 = r7
            r17 = 1
        L8a:
            if (r15 != r3) goto L96
            wk.D r2 = r14.a()
            r0.f82413a = r2
            wk.E.a(r14)
            goto L98
        L96:
            r14.f82381b = r15
        L98:
            if (r13 != 0) goto La5
            wk.D r2 = r0.f82413a
            if (r2 != 0) goto L9f
            goto La5
        L9f:
            r2 = r18
            r7 = r19
            goto L13
        La5:
            long r2 = r0.f82414b
            long r4 = (long) r11
            long r2 = r2 - r4
            r0.f82414b = r2
            if (r12 == 0) goto Laf
            r4 = r1
            goto Lb1
        Laf:
            r4 = r17
        Lb1:
            if (r11 >= r4) goto Lf4
            int r2 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r2 == 0) goto Lee
            if (r12 == 0) goto Lbc
            java.lang.String r2 = "Expected a digit"
            goto Lbe
        Lbc:
            java.lang.String r2 = "Expected a digit or '-'"
        Lbe:
            java.lang.NumberFormatException r3 = new java.lang.NumberFormatException
            java.lang.String r4 = " but was 0x"
            java.lang.StringBuilder r2 = A.e.e(r2, r4)
            r4 = r19
            byte r0 = r0.i(r4)
            char[] r4 = xk.b.f84140a
            int r5 = r0 >> 4
            r5 = r5 & 15
            char r5 = r4[r5]
            r0 = r0 & 15
            char r0 = r4[r0]
            char[] r1 = new char[r1]
            r1[r16] = r5
            r1[r17] = r0
            java.lang.String r0 = new java.lang.String
            r0.<init>(r1)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r3.<init>(r0)
            throw r3
        Lee:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        Lf4:
            if (r12 == 0) goto Lf7
            return r9
        Lf7:
            long r0 = -r9
            return r0
        Lf9:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
    }

    @Override // wk.I
    public final wk.J q() {
            r0 = this;
            wk.J$a r0 = wk.J.f82393d
            return r0
    }

    public final long r() throws java.io.EOFException {
            r18 = this;
            r0 = r18
            r1 = 4
            r2 = 48
            r3 = 0
            r4 = 1
            long r5 = r0.f82414b
            r7 = 0
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 == 0) goto Lab
            r9 = r3
            r10 = r9
            r5 = r7
        L12:
            wk.D r11 = r0.f82413a
            kotlin.jvm.internal.l.d(r11)
            int r12 = r11.f82381b
            int r13 = r11.f82382c
        L1b:
            if (r12 >= r13) goto L90
            byte[] r14 = r11.f82380a
            r14 = r14[r12]
            if (r14 < r2) goto L2a
            r15 = 57
            if (r14 > r15) goto L2a
            int r15 = r14 + (-48)
            goto L3f
        L2a:
            r15 = 97
            if (r14 < r15) goto L35
            r15 = 102(0x66, float:1.43E-43)
            if (r14 > r15) goto L35
            int r15 = r14 + (-87)
            goto L3f
        L35:
            r15 = 65
            if (r14 < r15) goto L68
            r15 = 70
            if (r14 > r15) goto L68
            int r15 = r14 + (-55)
        L3f:
            r16 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r16 = r5 & r16
            int r16 = (r16 > r7 ? 1 : (r16 == r7 ? 0 : -1))
            if (r16 != 0) goto L4d
            long r5 = r5 << r1
            long r14 = (long) r15
            long r5 = r5 | r14
            int r12 = r12 + r4
            int r9 = r9 + r4
            goto L1b
        L4d:
            wk.f r0 = new wk.f
            r0.<init>()
            r0.A0(r5)
            r0.o0(r14)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.String r0 = r0.z()
            java.lang.String r2 = "Number too large: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        L68:
            if (r9 == 0) goto L6c
            r10 = r4
            goto L90
        L6c:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            char[] r2 = xk.b.f84140a
            int r1 = r14 >> 4
            r1 = r1 & 15
            char r1 = r2[r1]
            r5 = r14 & 15
            char r2 = r2[r5]
            r5 = 2
            char[] r5 = new char[r5]
            r5[r3] = r1
            r5[r4] = r2
            java.lang.String r1 = new java.lang.String
            r1.<init>(r5)
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r1)
            throw r0
        L90:
            if (r12 != r13) goto L9c
            wk.D r12 = r11.a()
            r0.f82413a = r12
            wk.E.a(r11)
            goto L9e
        L9c:
            r11.f82381b = r12
        L9e:
            if (r10 != 0) goto La4
            wk.D r11 = r0.f82413a
            if (r11 != 0) goto L12
        La4:
            long r1 = r0.f82414b
            long r3 = (long) r9
            long r1 = r1 - r3
            r0.f82414b = r1
            return r5
        Lab:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(java.nio.ByteBuffer r7) throws java.io.IOException {
            r6 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.l.g(r7, r0)
            wk.D r0 = r6.f82413a
            if (r0 != 0) goto Lb
            r6 = -1
            return r6
        Lb:
            int r1 = r7.remaining()
            int r2 = r0.f82382c
            int r3 = r0.f82381b
            int r2 = r2 - r3
            int r1 = java.lang.Math.min(r1, r2)
            byte[] r2 = r0.f82380a
            int r3 = r0.f82381b
            r7.put(r2, r3, r1)
            int r7 = r0.f82381b
            int r7 = r7 + r1
            r0.f82381b = r7
            long r2 = r6.f82414b
            long r4 = (long) r1
            long r2 = r2 - r4
            r6.f82414b = r2
            int r2 = r0.f82382c
            if (r7 != r2) goto L37
            wk.D r7 = r0.a()
            r6.f82413a = r7
            wk.E.a(r0)
        L37:
            return r1
    }

    @Override // wk.InterfaceC6718h
    public final boolean s(long r3) {
            r2 = this;
            long r0 = r2.f82414b
            int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r2 < 0) goto L8
            r2 = 1
            return r2
        L8:
            r2 = 0
            return r2
    }

    public final int t() throws java.io.EOFException {
            r9 = this;
            long r0 = r9.f82414b
            r2 = 4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L71
            wk.D r0 = r9.f82413a
            kotlin.jvm.internal.l.d(r0)
            int r1 = r0.f82381b
            int r4 = r0.f82382c
            int r5 = r4 - r1
            long r5 = (long) r5
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 >= 0) goto L3a
            byte r0 = r9.m()
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r0 = r0 << 24
            byte r1 = r9.m()
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 16
            r0 = r0 | r1
            byte r1 = r9.m()
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 8
            r0 = r0 | r1
            byte r9 = r9.m()
            r9 = r9 & 255(0xff, float:3.57E-43)
            r9 = r9 | r0
            return r9
        L3a:
            int r5 = r1 + 1
            byte[] r6 = r0.f82380a
            r7 = r6[r1]
            r7 = r7 & 255(0xff, float:3.57E-43)
            int r7 = r7 << 24
            int r8 = r1 + 2
            r5 = r6[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r5 = r5 << 16
            r5 = r5 | r7
            int r7 = r1 + 3
            r8 = r6[r8]
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r8 = r8 << 8
            r5 = r5 | r8
            int r1 = r1 + 4
            r6 = r6[r7]
            r6 = r6 & 255(0xff, float:3.57E-43)
            r5 = r5 | r6
            long r6 = r9.f82414b
            long r6 = r6 - r2
            r9.f82414b = r6
            if (r1 != r4) goto L6e
            wk.D r1 = r0.a()
            r9.f82413a = r1
            wk.E.a(r0)
            return r5
        L6e:
            r0.f82381b = r1
            return r5
        L71:
            java.io.EOFException r9 = new java.io.EOFException
            r9.<init>()
            throw r9
    }

    @Override // wk.InterfaceC6717g
    public final /* bridge */ /* synthetic */ wk.InterfaceC6717g t0(int r1, byte[] r2) {
            r0 = this;
            r0.c0(r1, r2)
            return r0
    }

    public final java.lang.String toString() {
            r4 = this;
            long r0 = r4.f82414b
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 > 0) goto L13
            int r0 = (int) r0
            wk.i r4 = r4.G(r0)
            java.lang.String r4 = r4.toString()
            return r4
        L13:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "size > Int.MAX_VALUE: "
            r0.<init>(r1)
            long r1 = r4.f82414b
            r0.append(r1)
            java.lang.String r4 = r0.toString()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
    }

    public final short v() throws java.io.EOFException {
            r9 = this;
            long r0 = r9.f82414b
            r2 = 2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L4c
            wk.D r0 = r9.f82413a
            kotlin.jvm.internal.l.d(r0)
            int r1 = r0.f82381b
            int r4 = r0.f82382c
            int r5 = r4 - r1
            r6 = 2
            if (r5 >= r6) goto L27
            byte r0 = r9.m()
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r0 = r0 << 8
            byte r9 = r9.m()
            r9 = r9 & 255(0xff, float:3.57E-43)
            r9 = r9 | r0
            short r9 = (short) r9
            return r9
        L27:
            int r5 = r1 + 1
            byte[] r7 = r0.f82380a
            r8 = r7[r1]
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r8 = r8 << 8
            int r1 = r1 + r6
            r5 = r7[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            r5 = r5 | r8
            long r6 = r9.f82414b
            long r6 = r6 - r2
            r9.f82414b = r6
            if (r1 != r4) goto L48
            wk.D r1 = r0.a()
            r9.f82413a = r1
            wk.E.a(r0)
            goto L4a
        L48:
            r0.f82381b = r1
        L4a:
            short r9 = (short) r5
            return r9
        L4c:
            java.io.EOFException r9 = new java.io.EOFException
            r9.<init>()
            throw r9
    }

    public final void v0(long r14) {
            r13 = this;
            r0 = 0
            int r2 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r2 != 0) goto Lc
            r14 = 48
            r13.o0(r14)
            return
        Lc:
            r3 = 1
            if (r2 >= 0) goto L1c
            long r14 = -r14
            int r2 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r2 >= 0) goto L1a
            java.lang.String r14 = "-9223372036854775808"
            r13.M0(r14)
            return
        L1a:
            r2 = r3
            goto L1d
        L1c:
            r2 = 0
        L1d:
            r4 = 100000000(0x5f5e100, double:4.94065646E-316)
            int r4 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            r5 = 10
            if (r4 >= 0) goto L6b
            r6 = 10000(0x2710, double:4.9407E-320)
            int r4 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r4 >= 0) goto L49
            r6 = 100
            int r4 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r4 >= 0) goto L3d
            r6 = 10
            int r4 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r4 >= 0) goto L3a
            goto Le2
        L3a:
            r3 = 2
            goto Le2
        L3d:
            r3 = 1000(0x3e8, double:4.94E-321)
            int r3 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r3 >= 0) goto L46
            r3 = 3
            goto Le2
        L46:
            r3 = 4
            goto Le2
        L49:
            r3 = 1000000(0xf4240, double:4.940656E-318)
            int r3 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r3 >= 0) goto L5d
            r3 = 100000(0x186a0, double:4.94066E-319)
            int r3 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r3 >= 0) goto L5a
            r3 = 5
            goto Le2
        L5a:
            r3 = 6
            goto Le2
        L5d:
            r3 = 10000000(0x989680, double:4.9406565E-317)
            int r3 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r3 >= 0) goto L67
            r3 = 7
            goto Le2
        L67:
            r3 = 8
            goto Le2
        L6b:
            r3 = 1000000000000(0xe8d4a51000, double:4.94065645841E-312)
            int r3 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r3 >= 0) goto L98
            r3 = 10000000000(0x2540be400, double:4.9406564584E-314)
            int r3 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r3 >= 0) goto L89
            r3 = 1000000000(0x3b9aca00, double:4.94065646E-315)
            int r3 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r3 >= 0) goto L87
            r3 = 9
            goto Le2
        L87:
            r3 = r5
            goto Le2
        L89:
            r3 = 100000000000(0x174876e800, double:4.9406564584E-313)
            int r3 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r3 >= 0) goto L95
            r3 = 11
            goto Le2
        L95:
            r3 = 12
            goto Le2
        L98:
            r3 = 1000000000000000(0x38d7ea4c68000, double:4.940656458412465E-309)
            int r3 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r3 >= 0) goto Lbc
            r3 = 10000000000000(0x9184e72a000, double:4.9406564584125E-311)
            int r3 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r3 >= 0) goto Lad
            r3 = 13
            goto Le2
        Lad:
            r3 = 100000000000000(0x5af3107a4000, double:4.94065645841247E-310)
            int r3 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r3 >= 0) goto Lb9
            r3 = 14
            goto Le2
        Lb9:
            r3 = 15
            goto Le2
        Lbc:
            r3 = 100000000000000000(0x16345785d8a0000, double:5.620395787888205E-302)
            int r3 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r3 >= 0) goto Ld4
            r3 = 10000000000000000(0x2386f26fc10000, double:5.431165199810528E-308)
            int r3 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r3 >= 0) goto Ld1
            r3 = 16
            goto Le2
        Ld1:
            r3 = 17
            goto Le2
        Ld4:
            r3 = 1000000000000000000(0xde0b6b3a7640000, double:7.832953389245686E-242)
            int r3 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r3 >= 0) goto Le0
            r3 = 18
            goto Le2
        Le0:
            r3 = 19
        Le2:
            if (r2 == 0) goto Le6
            int r3 = r3 + 1
        Le6:
            wk.D r4 = r13.S(r3)
            int r6 = r4.f82382c
            int r6 = r6 + r3
        Led:
            int r7 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            byte[] r8 = r4.f82380a
            if (r7 == 0) goto L101
            long r9 = (long) r5
            long r11 = r14 % r9
            int r7 = (int) r11
            int r6 = r6 + (-1)
            byte[] r11 = xk.a.f84139a
            r7 = r11[r7]
            r8[r6] = r7
            long r14 = r14 / r9
            goto Led
        L101:
            if (r2 == 0) goto L109
            int r6 = r6 + (-1)
            r14 = 45
            r8[r6] = r14
        L109:
            int r14 = r4.f82382c
            int r14 = r14 + r3
            r4.f82382c = r14
            long r14 = r13.f82414b
            long r0 = (long) r3
            long r14 = r14 + r0
            r13.f82414b = r14
            return
    }

    public final short w() throws java.io.EOFException {
            r1 = this;
            short r1 = r1.v()
            r0 = 65280(0xff00, float:9.1477E-41)
            r0 = r0 & r1
            int r0 = r0 >>> 8
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 8
            r1 = r1 | r0
            short r1 = (short) r1
            return r1
    }

    @Override // wk.InterfaceC6718h
    public final java.lang.String w0(java.nio.charset.Charset r3) {
            r2 = this;
            long r0 = r2.f82414b
            java.lang.String r2 = r2.x(r0, r3)
            return r2
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(java.nio.ByteBuffer r7) throws java.io.IOException {
            r6 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r7, r0)
            int r0 = r7.remaining()
            r1 = r0
        La:
            if (r1 <= 0) goto L27
            r2 = 1
            wk.D r2 = r6.S(r2)
            int r3 = r2.f82382c
            int r3 = 8192 - r3
            int r3 = java.lang.Math.min(r1, r3)
            byte[] r4 = r2.f82380a
            int r5 = r2.f82382c
            r7.get(r4, r5, r3)
            int r1 = r1 - r3
            int r4 = r2.f82382c
            int r4 = r4 + r3
            r2.f82382c = r4
            goto La
        L27:
            long r1 = r6.f82414b
            long r3 = (long) r0
            long r1 = r1 + r3
            r6.f82414b = r1
            return r0
    }

    public final java.lang.String x(long r7, java.nio.charset.Charset r9) throws java.io.EOFException {
            r6 = this;
            java.lang.String r0 = "charset"
            kotlin.jvm.internal.l.g(r9, r0)
            r0 = 0
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 < 0) goto L5d
            r1 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 > 0) goto L5d
            long r1 = r6.f82414b
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 < 0) goto L57
            if (r0 != 0) goto L1d
            java.lang.String r6 = ""
            return r6
        L1d:
            wk.D r0 = r6.f82413a
            kotlin.jvm.internal.l.d(r0)
            int r1 = r0.f82381b
            long r2 = (long) r1
            long r2 = r2 + r7
            int r4 = r0.f82382c
            long r4 = (long) r4
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L37
            java.lang.String r0 = new java.lang.String
            byte[] r6 = r6.n(r7)
            r0.<init>(r6, r9)
            return r0
        L37:
            java.lang.String r2 = new java.lang.String
            int r3 = (int) r7
            byte[] r4 = r0.f82380a
            r2.<init>(r4, r1, r3, r9)
            int r9 = r0.f82381b
            int r9 = r9 + r3
            r0.f82381b = r9
            long r3 = r6.f82414b
            long r3 = r3 - r7
            r6.f82414b = r3
            int r7 = r0.f82382c
            if (r9 != r7) goto L56
            wk.D r7 = r0.a()
            r6.f82413a = r7
            wk.E.a(r0)
        L56:
            return r2
        L57:
            java.io.EOFException r6 = new java.io.EOFException
            r6.<init>()
            throw r6
        L5d:
            java.lang.String r6 = "byteCount: "
            java.lang.String r6 = C3.J.b(r7, r6)
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
    }

    @Override // wk.InterfaceC6718h
    public final int x0(wk.x r4) {
            r3 = this;
            java.lang.String r0 = "options"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 0
            int r0 = xk.a.b(r3, r4, r0)
            r1 = -1
            if (r0 != r1) goto Le
            return r1
        Le:
            wk.i[] r4 = r4.f82451a
            r4 = r4[r0]
            int r4 = r4.n()
            long r1 = (long) r4
            r3.C(r1)
            return r0
    }

    public final java.lang.String z() {
            r3 = this;
            long r0 = r3.f82414b
            java.nio.charset.Charset r2 = Gj.C1150b.f5517b
            java.lang.String r3 = r3.x(r0, r2)
            return r3
    }
}
