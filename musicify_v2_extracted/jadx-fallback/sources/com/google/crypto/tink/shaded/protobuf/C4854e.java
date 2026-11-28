package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4854e {

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f55429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f55430b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.Object f55431c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final com.google.crypto.tink.shaded.protobuf.C4864o f55432d;

        public a(com.google.crypto.tink.shaded.protobuf.C4864o r1) {
                r0 = this;
                r0.<init>()
                r1.getClass()
                r0.f55432d = r1
                return
        }
    }

    public static int a(byte[] r2, int r3, com.google.crypto.tink.shaded.protobuf.C4854e.a r4) throws com.google.crypto.tink.shaded.protobuf.C4874z {
            int r3 = k(r2, r3, r4)
            int r0 = r4.f55429a
            if (r0 < 0) goto L20
            int r1 = r2.length
            int r1 = r1 - r3
            if (r0 > r1) goto L1b
            if (r0 != 0) goto L13
            com.google.crypto.tink.shaded.protobuf.h$f r2 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f55442b
            r4.f55431c = r2
            return r3
        L13:
            com.google.crypto.tink.shaded.protobuf.h$f r2 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f(r2, r3, r0)
            r4.f55431c = r2
            int r3 = r3 + r0
            return r3
        L1b:
            com.google.crypto.tink.shaded.protobuf.z r2 = com.google.crypto.tink.shaded.protobuf.C4874z.f()
            throw r2
        L20:
            com.google.crypto.tink.shaded.protobuf.z r2 = com.google.crypto.tink.shaded.protobuf.C4874z.d()
            throw r2
    }

    public static int b(int r2, byte[] r3) {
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

    public static long c(int r7, byte[] r8) {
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

    public static int d(com.google.crypto.tink.shaded.protobuf.f0 r7, byte[] r8, int r9, int r10, int r11, com.google.crypto.tink.shaded.protobuf.C4854e.a r12) throws java.io.IOException {
            r0 = r7
            com.google.crypto.tink.shaded.protobuf.T r0 = (com.google.crypto.tink.shaded.protobuf.T) r0
            java.lang.Object r1 = r0.d()
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            int r7 = r0.G(r1, r2, r3, r4, r5, r6)
            r0.b(r1)
            r6.f55431c = r1
            return r7
    }

    public static int e(com.google.crypto.tink.shaded.protobuf.f0 r6, byte[] r7, int r8, int r9, com.google.crypto.tink.shaded.protobuf.C4854e.a r10) throws java.io.IOException {
            int r0 = r8 + 1
            r8 = r7[r8]
            if (r8 >= 0) goto Lc
            int r0 = j(r8, r7, r0, r10)
            int r8 = r10.f55429a
        Lc:
            r3 = r0
            if (r8 < 0) goto L24
            int r9 = r9 - r3
            if (r8 > r9) goto L24
            java.lang.Object r1 = r6.d()
            int r4 = r3 + r8
            r0 = r6
            r2 = r7
            r5 = r10
            r0.a(r1, r2, r3, r4, r5)
            r0.b(r1)
            r5.f55431c = r1
            return r4
        L24:
            com.google.crypto.tink.shaded.protobuf.z r6 = com.google.crypto.tink.shaded.protobuf.C4874z.f()
            throw r6
    }

    public static int f(com.google.crypto.tink.shaded.protobuf.f0<?> r2, int r3, byte[] r4, int r5, int r6, com.google.crypto.tink.shaded.protobuf.C4873y.d<?> r7, com.google.crypto.tink.shaded.protobuf.C4854e.a r8) throws java.io.IOException {
            int r5 = e(r2, r4, r5, r6, r8)
            java.lang.Object r0 = r8.f55431c
            r7.add(r0)
        L9:
            if (r5 >= r6) goto L1e
            int r0 = k(r4, r5, r8)
            int r1 = r8.f55429a
            if (r3 == r1) goto L14
            goto L1e
        L14:
            int r5 = e(r2, r4, r0, r6, r8)
            java.lang.Object r0 = r8.f55431c
            r7.add(r0)
            goto L9
        L1e:
            return r5
    }

    public static int g(byte[] r3, int r4, com.google.crypto.tink.shaded.protobuf.C4854e.a r5) throws com.google.crypto.tink.shaded.protobuf.C4874z {
            int r4 = k(r3, r4, r5)
            int r0 = r5.f55429a
            if (r0 < 0) goto L1a
            if (r0 != 0) goto Lf
            java.lang.String r3 = ""
            r5.f55431c = r3
            return r4
        Lf:
            java.lang.String r1 = new java.lang.String
            java.nio.charset.Charset r2 = com.google.crypto.tink.shaded.protobuf.C4873y.f55538a
            r1.<init>(r3, r4, r0, r2)
            r5.f55431c = r1
            int r4 = r4 + r0
            return r4
        L1a:
            com.google.crypto.tink.shaded.protobuf.z r3 = com.google.crypto.tink.shaded.protobuf.C4874z.d()
            throw r3
    }

    public static int h(byte[] r2, int r3, com.google.crypto.tink.shaded.protobuf.C4854e.a r4) throws com.google.crypto.tink.shaded.protobuf.C4874z {
            int r3 = k(r2, r3, r4)
            int r0 = r4.f55429a
            if (r0 < 0) goto L19
            if (r0 != 0) goto Lf
            java.lang.String r2 = ""
            r4.f55431c = r2
            return r3
        Lf:
            com.google.crypto.tink.shaded.protobuf.q0$b r1 = com.google.crypto.tink.shaded.protobuf.q0.f55518a
            java.lang.String r2 = r1.a(r2, r3, r0)
            r4.f55431c = r2
            int r3 = r3 + r0
            return r3
        L19:
            com.google.crypto.tink.shaded.protobuf.z r2 = com.google.crypto.tink.shaded.protobuf.C4874z.d()
            throw r2
    }

    public static int i(int r8, byte[] r9, int r10, int r11, com.google.crypto.tink.shaded.protobuf.m0 r12, com.google.crypto.tink.shaded.protobuf.C4854e.a r13) throws com.google.crypto.tink.shaded.protobuf.C4874z {
            int r0 = r8 >>> 3
            java.lang.String r1 = "Protocol message contained an invalid tag (zero)."
            if (r0 == 0) goto La0
            r0 = r8 & 7
            if (r0 == 0) goto L90
            r2 = 1
            if (r0 == r2) goto L81
            r2 = 2
            if (r0 == r2) goto L58
            r2 = 3
            if (r0 == r2) goto L2a
            r11 = 5
            if (r0 != r11) goto L24
            int r9 = b(r10, r9)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r12.b(r8, r9)
            int r10 = r10 + 4
            return r10
        L24:
            com.google.crypto.tink.shaded.protobuf.z r8 = new com.google.crypto.tink.shaded.protobuf.z
            r8.<init>(r1)
            throw r8
        L2a:
            com.google.crypto.tink.shaded.protobuf.m0 r6 = new com.google.crypto.tink.shaded.protobuf.m0
            r6.<init>()
            r0 = r8 & (-8)
            r0 = r0 | 4
            r1 = 0
        L34:
            if (r10 >= r11) goto L40
            int r4 = k(r9, r10, r13)
            int r2 = r13.f55429a
            if (r2 != r0) goto L42
            r1 = r2
            r10 = r4
        L40:
            r5 = r11
            goto L4b
        L42:
            r3 = r9
            r5 = r11
            r7 = r13
            int r10 = i(r2, r3, r4, r5, r6, r7)
            r1 = r2
            goto L34
        L4b:
            if (r10 > r5) goto L53
            if (r1 != r0) goto L53
            r12.b(r8, r6)
            return r10
        L53:
            com.google.crypto.tink.shaded.protobuf.z r8 = com.google.crypto.tink.shaded.protobuf.C4874z.e()
            throw r8
        L58:
            r3 = r9
            r7 = r13
            int r9 = k(r3, r10, r7)
            int r10 = r7.f55429a
            if (r10 < 0) goto L7c
            int r11 = r3.length
            int r11 = r11 - r9
            if (r10 > r11) goto L77
            if (r10 != 0) goto L6e
            com.google.crypto.tink.shaded.protobuf.h$f r11 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f55442b
            r12.b(r8, r11)
            goto L75
        L6e:
            com.google.crypto.tink.shaded.protobuf.h$f r11 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f(r3, r9, r10)
            r12.b(r8, r11)
        L75:
            int r9 = r9 + r10
            return r9
        L77:
            com.google.crypto.tink.shaded.protobuf.z r8 = com.google.crypto.tink.shaded.protobuf.C4874z.f()
            throw r8
        L7c:
            com.google.crypto.tink.shaded.protobuf.z r8 = com.google.crypto.tink.shaded.protobuf.C4874z.d()
            throw r8
        L81:
            r3 = r9
            long r0 = c(r10, r3)
            java.lang.Long r9 = java.lang.Long.valueOf(r0)
            r12.b(r8, r9)
            int r10 = r10 + 8
            return r10
        L90:
            r3 = r9
            r7 = r13
            int r9 = m(r3, r10, r7)
            long r10 = r7.f55430b
            java.lang.Long r10 = java.lang.Long.valueOf(r10)
            r12.b(r8, r10)
            return r9
        La0:
            com.google.crypto.tink.shaded.protobuf.z r8 = new com.google.crypto.tink.shaded.protobuf.z
            r8.<init>(r1)
            throw r8
    }

    public static int j(int r2, byte[] r3, int r4, com.google.crypto.tink.shaded.protobuf.C4854e.a r5) {
            r2 = r2 & 127(0x7f, float:1.78E-43)
            int r0 = r4 + 1
            r1 = r3[r4]
            if (r1 < 0) goto Le
            int r3 = r1 << 7
            r2 = r2 | r3
            r5.f55429a = r2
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
            r5.f55429a = r2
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
            r5.f55429a = r2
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
            r5.f55429a = r2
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
            r5.f55429a = r2
            return r0
    }

    public static int k(byte[] r1, int r2, com.google.crypto.tink.shaded.protobuf.C4854e.a r3) {
            int r0 = r2 + 1
            r2 = r1[r2]
            if (r2 < 0) goto L9
            r3.f55429a = r2
            return r0
        L9:
            int r1 = j(r2, r1, r0, r3)
            return r1
    }

    public static int l(int r2, byte[] r3, int r4, int r5, com.google.crypto.tink.shaded.protobuf.C4873y.d<?> r6, com.google.crypto.tink.shaded.protobuf.C4854e.a r7) {
            com.google.crypto.tink.shaded.protobuf.x r6 = (com.google.crypto.tink.shaded.protobuf.C4872x) r6
            int r4 = k(r3, r4, r7)
            int r0 = r7.f55429a
            r6.e(r0)
        Lb:
            if (r4 >= r5) goto L20
            int r0 = k(r3, r4, r7)
            int r1 = r7.f55429a
            if (r2 == r1) goto L16
            goto L20
        L16:
            int r4 = k(r3, r0, r7)
            int r0 = r7.f55429a
            r6.e(r0)
            goto Lb
        L20:
            return r4
    }

    public static int m(byte[] r9, int r10, com.google.crypto.tink.shaded.protobuf.C4854e.a r11) {
            int r0 = r10 + 1
            r1 = r9[r10]
            long r1 = (long) r1
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 < 0) goto Le
            r11.f55430b = r1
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
            r11.f55430b = r1
            return r10
    }

    public static int n(int r3, byte[] r4, int r5, int r6, com.google.crypto.tink.shaded.protobuf.C4854e.a r7) throws com.google.crypto.tink.shaded.protobuf.C4874z {
            int r0 = r3 >>> 3
            java.lang.String r1 = "Protocol message contained an invalid tag (zero)."
            if (r0 == 0) goto L4e
            r0 = r3 & 7
            if (r0 == 0) goto L49
            r2 = 1
            if (r0 == r2) goto L46
            r2 = 2
            if (r0 == r2) goto L3e
            r2 = 3
            if (r0 == r2) goto L1f
            r3 = 5
            if (r0 != r3) goto L19
            int r5 = r5 + 4
            return r5
        L19:
            com.google.crypto.tink.shaded.protobuf.z r3 = new com.google.crypto.tink.shaded.protobuf.z
            r3.<init>(r1)
            throw r3
        L1f:
            r3 = r3 & (-8)
            r3 = r3 | 4
            r0 = 0
        L24:
            if (r5 >= r6) goto L34
            int r5 = k(r4, r5, r7)
            int r0 = r7.f55429a
            if (r0 != r3) goto L2f
            goto L34
        L2f:
            int r5 = n(r0, r4, r5, r6, r7)
            goto L24
        L34:
            if (r5 > r6) goto L39
            if (r0 != r3) goto L39
            return r5
        L39:
            com.google.crypto.tink.shaded.protobuf.z r3 = com.google.crypto.tink.shaded.protobuf.C4874z.e()
            throw r3
        L3e:
            int r3 = k(r4, r5, r7)
            int r4 = r7.f55429a
            int r3 = r3 + r4
            return r3
        L46:
            int r5 = r5 + 8
            return r5
        L49:
            int r3 = m(r4, r5, r7)
            return r3
        L4e:
            com.google.crypto.tink.shaded.protobuf.z r3 = new com.google.crypto.tink.shaded.protobuf.z
            r3.<init>(r1)
            throw r3
    }
}
