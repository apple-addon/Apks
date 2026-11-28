package p233l0;

/* JADX INFO: renamed from: l0.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5291l0 {
    public static final long a(long r5, java.lang.CharSequence r7) {
            int r0 = p507z1.W.f86328c
            r0 = 32
            long r0 = r5 >> r0
            int r0 = (int) r0
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r5
            int r1 = (int) r1
            r2 = 10
            if (r0 <= 0) goto L17
            int r3 = java.lang.Character.codePointBefore(r7, r0)
            goto L18
        L17:
            r3 = r2
        L18:
            int r4 = r7.length()
            if (r1 >= r4) goto L22
            int r2 = java.lang.Character.codePointAt(r7, r1)
        L22:
            boolean r4 = n(r3)
            if (r4 == 0) goto L4a
            boolean r4 = m(r2)
            if (r4 != 0) goto L34
            boolean r4 = l(r2)
            if (r4 == 0) goto L4a
        L34:
            int r5 = java.lang.Character.charCount(r3)
            int r0 = r0 - r5
            if (r0 == 0) goto L45
            int r3 = java.lang.Character.codePointBefore(r7, r0)
            boolean r5 = n(r3)
            if (r5 != 0) goto L34
        L45:
            long r5 = Nj.C1727u0.d(r0, r1)
            return r5
        L4a:
            boolean r4 = n(r2)
            if (r4 == 0) goto L75
            boolean r4 = m(r3)
            if (r4 != 0) goto L5c
            boolean r3 = l(r3)
            if (r3 == 0) goto L75
        L5c:
            int r5 = java.lang.Character.charCount(r2)
            int r1 = r1 + r5
            int r5 = r7.length()
            if (r1 == r5) goto L71
            int r2 = java.lang.Character.codePointAt(r7, r1)
            boolean r5 = n(r2)
            if (r5 != 0) goto L5c
        L71:
            long r5 = Nj.C1727u0.d(r0, r1)
        L75:
            return r5
    }

    public static final long b(p507z1.Q r1, long r2, long r4, p252m1.A r6, p312p1.p1 r7) {
            if (r1 == 0) goto L64
            if (r6 != 0) goto L5
            goto L64
        L5:
            long r2 = r6.m(r2)
            long r4 = r6.m(r4)
            z1.s r1 = r1.f86314b
            int r6 = h(r1, r2, r7)
            int r7 = h(r1, r4, r7)
            r0 = -1
            if (r6 != r0) goto L1f
            if (r7 != r0) goto L27
            long r1 = p507z1.W.f86327b
            return r1
        L1f:
            if (r7 != r0) goto L22
            goto L26
        L22:
            int r6 = java.lang.Math.min(r6, r7)
        L26:
            r7 = r6
        L27:
            float r6 = r1.f(r7)
            float r7 = r1.b(r7)
            float r7 = r7 + r6
            r6 = 2
            float r6 = (float) r6
            float r7 = r7 / r6
            U0.d r6 = new U0.d
            r0 = 32
            long r2 = r2 >> r0
            int r2 = (int) r2
            float r3 = java.lang.Float.intBitsToFloat(r2)
            long r4 = r4 >> r0
            int r4 = (int) r4
            float r5 = java.lang.Float.intBitsToFloat(r4)
            float r3 = java.lang.Math.min(r3, r5)
            r5 = 1036831949(0x3dcccccd, float:0.1)
            float r0 = r7 - r5
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r4 = java.lang.Float.intBitsToFloat(r4)
            float r2 = java.lang.Math.max(r2, r4)
            float r7 = r7 + r5
            r6.<init>(r3, r0, r2, r7)
            J3.J r2 = z1.O.a.f86301a
            r3 = 0
            long r1 = r1.h(r6, r3, r2)
            return r1
        L64:
            long r1 = p507z1.W.f86327b
            return r1
    }

    public static final long c(p024b0.U0 r2, U0.d r3, U0.d r4, int r5) {
            long r0 = j(r2, r3, r5)
            boolean r3 = p507z1.W.d(r0)
            if (r3 == 0) goto Ld
            long r2 = p507z1.W.f86327b
            return r2
        Ld:
            long r2 = j(r2, r4, r5)
            boolean r4 = p507z1.W.d(r2)
            if (r4 == 0) goto L1a
            long r2 = p507z1.W.f86327b
            return r2
        L1a:
            r4 = 32
            long r4 = r0 >> r4
            int r4 = (int) r4
            int r4 = java.lang.Math.min(r4, r4)
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            int r2 = (int) r2
            int r2 = java.lang.Math.max(r2, r2)
            long r2 = Nj.C1727u0.d(r4, r2)
            return r2
    }

    public static final long d(p233l0.l1 r2, U0.d r3, U0.d r4, int r5) {
            long r0 = k(r2, r3, r5)
            boolean r3 = p507z1.W.d(r0)
            if (r3 == 0) goto Ld
            long r2 = p507z1.W.f86327b
            return r2
        Ld:
            long r2 = k(r2, r4, r5)
            boolean r4 = p507z1.W.d(r2)
            if (r4 == 0) goto L1a
            long r2 = p507z1.W.f86327b
            return r2
        L1a:
            r4 = 32
            long r4 = r0 >> r4
            int r4 = (int) r4
            int r4 = java.lang.Math.min(r4, r4)
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            int r2 = (int) r2
            int r2 = java.lang.Math.max(r2, r2)
            long r2 = Nj.C1727u0.d(r4, r2)
            return r2
    }

    public static final boolean e(p507z1.Q r5, int r6) {
            z1.s r0 = r5.f86314b
            int r1 = r0.d(r6)
            int r2 = r5.h(r1)
            r3 = 0
            r4 = 1
            if (r6 == r2) goto L21
            int r0 = r0.c(r1, r3)
            if (r6 != r0) goto L15
            goto L21
        L15:
            K1.g r0 = r5.a(r6)
            int r6 = r6 - r4
            K1.g r5 = r5.a(r6)
            if (r0 == r5) goto L2c
            goto L2b
        L21:
            K1.g r0 = r5.i(r6)
            K1.g r5 = r5.a(r6)
            if (r0 == r5) goto L2c
        L2b:
            return r4
        L2c:
            return r3
    }

    public static final long f(int r3, java.lang.CharSequence r4) {
            r0 = r3
        L1:
            if (r0 <= 0) goto L14
            int r1 = java.lang.Character.codePointBefore(r4, r0)
            boolean r2 = m(r1)
            if (r2 != 0) goto Le
            goto L14
        Le:
            int r1 = java.lang.Character.charCount(r1)
            int r0 = r0 - r1
            goto L1
        L14:
            int r1 = r4.length()
            if (r3 >= r1) goto L2b
            int r1 = java.lang.Character.codePointAt(r4, r3)
            boolean r2 = m(r1)
            if (r2 != 0) goto L25
            goto L2b
        L25:
            int r1 = java.lang.Character.charCount(r1)
            int r3 = r3 + r1
            goto L14
        L2b:
            long r3 = Nj.C1727u0.d(r0, r3)
            return r3
    }

    public static final long g(android.graphics.PointF r6) {
            float r0 = r6.x
            float r6 = r6.y
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r0
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r2 = (long) r6
            r6 = 32
            long r0 = r0 << r6
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            long r0 = r0 | r2
            return r0
    }

    public static final int h(p507z1.C7030s r4, long r5, p312p1.p1 r7) {
            if (r7 == 0) goto L7
            float r7 = r7.h()
            goto L8
        L7:
            r7 = 0
        L8:
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r5
            int r0 = (int) r0
            float r1 = java.lang.Float.intBitsToFloat(r0)
            int r1 = r4.e(r1)
            float r2 = java.lang.Float.intBitsToFloat(r0)
            float r3 = r4.f(r1)
            float r3 = r3 - r7
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 < 0) goto L4c
            float r0 = java.lang.Float.intBitsToFloat(r0)
            float r2 = r4.b(r1)
            float r2 = r2 + r7
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L32
            goto L4c
        L32:
            r0 = 32
            long r5 = r5 >> r0
            int r5 = (int) r5
            float r6 = java.lang.Float.intBitsToFloat(r5)
            float r0 = -r7
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 < 0) goto L4c
            float r5 = java.lang.Float.intBitsToFloat(r5)
            float r4 = r4.f86400d
            float r4 = r4 + r7
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r4 <= 0) goto L4b
            goto L4c
        L4b:
            return r1
        L4c:
            r4 = -1
            return r4
    }

    public static final int i(p507z1.C7030s r1, long r2, p252m1.A r4, p312p1.p1 r5) {
            r0 = -1
            if (r4 == 0) goto L24
            long r2 = r4.m(r2)
            int r4 = h(r1, r2, r5)
            if (r4 != r0) goto Le
            goto L24
        Le:
            float r5 = r1.f(r4)
            float r4 = r1.b(r4)
            float r4 = r4 + r5
            r5 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r5
            r5 = 1
            long r2 = U0.c.a(r2, r4, r5)
            int r1 = r1.g(r2)
            return r1
        L24:
            return r0
    }

    public static final long j(p024b0.U0 r4, U0.d r5, int r6) {
            b0.O1 r0 = r4.d()
            if (r0 == 0) goto Lb
            z1.Q r0 = r0.f34333a
            z1.s r0 = r0.f86314b
            goto Lc
        Lb:
            r0 = 0
        Lc:
            m1.A r4 = r4.c()
            J3.c r1 = z1.O.a.f86302b
            if (r0 == 0) goto L26
            if (r4 != 0) goto L17
            goto L26
        L17:
            r2 = 0
            long r2 = r4.m(r2)
            U0.d r4 = r5.k(r2)
            long r4 = r0.h(r4, r6, r1)
            return r4
        L26:
            long r4 = p507z1.W.f86327b
            return r4
    }

    public static final long k(p233l0.l1 r4, U0.d r5, int r6) {
            z1.Q r0 = r4.c()
            if (r0 == 0) goto L9
            z1.s r0 = r0.f86314b
            goto La
        L9:
            r0 = 0
        La:
            m1.A r4 = r4.e()
            J3.c r1 = z1.O.a.f86302b
            if (r0 == 0) goto L24
            if (r4 != 0) goto L15
            goto L24
        L15:
            r2 = 0
            long r2 = r4.m(r2)
            U0.d r4 = r5.k(r2)
            long r4 = r0.h(r4, r6, r1)
            return r4
        L24:
            long r4 = p507z1.W.f86327b
            return r4
    }

    public static final boolean l(int r1) {
            int r1 = java.lang.Character.getType(r1)
            r0 = 23
            if (r1 == r0) goto L23
            r0 = 20
            if (r1 == r0) goto L23
            r0 = 22
            if (r1 == r0) goto L23
            r0 = 30
            if (r1 == r0) goto L23
            r0 = 29
            if (r1 == r0) goto L23
            r0 = 24
            if (r1 == r0) goto L23
            r0 = 21
            if (r1 != r0) goto L21
            goto L23
        L21:
            r1 = 0
            return r1
        L23:
            r1 = 1
            return r1
    }

    public static final boolean m(int r1) {
            boolean r0 = java.lang.Character.isWhitespace(r1)
            if (r0 != 0) goto Ld
            r0 = 160(0xa0, float:2.24E-43)
            if (r1 != r0) goto Lb
            goto Ld
        Lb:
            r1 = 0
            return r1
        Ld:
            r1 = 1
            return r1
    }

    public static final boolean n(int r2) {
            boolean r0 = m(r2)
            if (r0 == 0) goto L19
            int r0 = java.lang.Character.getType(r2)
            r1 = 14
            if (r0 == r1) goto L19
            r1 = 13
            if (r0 == r1) goto L19
            r0 = 10
            if (r2 != r0) goto L17
            goto L19
        L17:
            r2 = 1
            return r2
        L19:
            r2 = 0
            return r2
    }
}
