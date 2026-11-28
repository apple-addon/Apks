package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y {
    public static final boolean a(long r2, U0.d r4) {
            r0 = 32
            long r0 = r2 >> r0
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            float r1 = r4.f21745a
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 > 0) goto L2e
            float r1 = r4.f21747c
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L2e
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r3 = r4.f21746b
            int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r3 > 0) goto L2e
            float r3 = r4.f21748d
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 > 0) goto L2e
            r2 = 1
            return r2
        L2e:
            r2 = 0
            return r2
    }

    public static final U0.d b(p252m1.A r9) {
            r0 = 1
            U0.d r0 = Gj.C1149a.g(r9, r0)
            long r1 = r0.f()
            long r1 = r9.i(r1)
            float r3 = r0.f21747c
            int r3 = java.lang.Float.floatToRawIntBits(r3)
            long r3 = (long) r3
            float r0 = r0.f21748d
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r5 = (long) r0
            r0 = 32
            long r3 = r3 << r0
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r7
            long r3 = r3 | r5
            long r3 = r9.i(r3)
            U0.d r9 = L0.a.d(r1, r3)
            return r9
    }
}
