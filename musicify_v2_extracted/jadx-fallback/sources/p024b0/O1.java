package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p507z1.Q f34333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p252m1.A f34334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p252m1.A f34335c;

    public O1(p252m1.A r1, p507z1.Q r2) {
            r0 = this;
            r0.<init>()
            r0.f34333a = r2
            r2 = 0
            r0.f34334b = r2
            r0.f34335c = r1
            return
    }

    public final long a(long r7) {
            r6 = this;
            m1.A r0 = r6.f34334b
            U0.d r1 = U0.d.f21744e
            if (r0 == 0) goto L1d
            boolean r2 = r0.b()
            if (r2 == 0) goto L18
            m1.A r6 = r6.f34335c
            if (r6 == 0) goto L16
            r2 = 1
            U0.d r6 = r6.N(r0, r2)
            goto L19
        L16:
            r6 = 0
            goto L19
        L18:
            r6 = r1
        L19:
            if (r6 != 0) goto L1c
            goto L1d
        L1c:
            r1 = r6
        L1d:
            r6 = 32
            long r2 = r7 >> r6
            int r0 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r0)
            float r3 = r1.f21745a
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 >= 0) goto L2d
            goto L3c
        L2d:
            float r2 = java.lang.Float.intBitsToFloat(r0)
            float r3 = r1.f21747c
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto L38
            goto L3c
        L38:
            float r3 = java.lang.Float.intBitsToFloat(r0)
        L3c:
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r4
            int r7 = (int) r7
            float r8 = java.lang.Float.intBitsToFloat(r7)
            float r0 = r1.f21746b
            int r8 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r8 >= 0) goto L4e
            goto L5d
        L4e:
            float r8 = java.lang.Float.intBitsToFloat(r7)
            float r0 = r1.f21748d
            int r8 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r8 <= 0) goto L59
            goto L5d
        L59:
            float r0 = java.lang.Float.intBitsToFloat(r7)
        L5d:
            int r7 = java.lang.Float.floatToRawIntBits(r3)
            long r7 = (long) r7
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r0
            long r6 = r7 << r6
            long r0 = r0 & r4
            long r6 = r6 | r0
            return r6
    }

    public final int b(long r1, boolean r3) {
            r0 = this;
            if (r3 == 0) goto L6
            long r1 = r0.a(r1)
        L6:
            long r1 = r0.d(r1)
            z1.Q r0 = r0.f34333a
            z1.s r0 = r0.f86314b
            int r0 = r0.g(r1)
            return r0
    }

    public final boolean c(long r3) {
            r2 = this;
            long r3 = r2.a(r3)
            long r3 = r2.d(r3)
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r3
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            z1.Q r2 = r2.f34333a
            z1.s r1 = r2.f86314b
            int r0 = r1.e(r0)
            r1 = 32
            long r3 = r3 >> r1
            int r3 = (int) r3
            float r4 = java.lang.Float.intBitsToFloat(r3)
            float r1 = r2.f(r0)
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 < 0) goto L39
            float r3 = java.lang.Float.intBitsToFloat(r3)
            float r2 = r2.g(r0)
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 > 0) goto L39
            r2 = 1
            return r2
        L39:
            r2 = 0
            return r2
    }

    public final long d(long r4) {
            r3 = this;
            m1.A r0 = r3.f34334b
            if (r0 == 0) goto L23
            boolean r1 = r0.b()
            r2 = 0
            if (r1 == 0) goto Lc
            goto Ld
        Lc:
            r0 = r2
        Ld:
            if (r0 != 0) goto L10
            goto L23
        L10:
            m1.A r3 = r3.f34335c
            if (r3 == 0) goto L23
            boolean r1 = r3.b()
            if (r1 == 0) goto L1b
            r2 = r3
        L1b:
            if (r2 != 0) goto L1e
            goto L23
        L1e:
            long r3 = r0.q(r2, r4)
            return r3
        L23:
            return r4
    }

    public final long e(long r4) {
            r3 = this;
            m1.A r0 = r3.f34334b
            if (r0 == 0) goto L23
            boolean r1 = r0.b()
            r2 = 0
            if (r1 == 0) goto Lc
            goto Ld
        Lc:
            r0 = r2
        Ld:
            if (r0 != 0) goto L10
            goto L23
        L10:
            m1.A r3 = r3.f34335c
            if (r3 == 0) goto L23
            boolean r1 = r3.b()
            if (r1 == 0) goto L1b
            r2 = r3
        L1b:
            if (r2 != 0) goto L1e
            goto L23
        L1e:
            long r3 = r2.q(r0, r4)
            return r3
        L23:
            return r4
    }
}
