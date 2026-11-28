package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z0 {
    public static final boolean a(V0.X r4, float r5, float r6) {
            U0.d r0 = new U0.d
            r1 = 1000593162(0x3ba3d70a, float:0.005)
            float r2 = r5 - r1
            float r3 = r6 - r1
            float r5 = r5 + r1
            float r6 = r6 + r1
            r0.<init>(r2, r3, r5, r6)
            V0.k r5 = V0.C2547m.a()
            V0.X.H(r5, r0)
            V0.k r6 = V0.C2547m.a()
            r0 = 1
            r6.b(r4, r5, r0)
            android.graphics.Path r4 = r6.f23283a
            boolean r4 = r4.isEmpty()
            r6.reset()
            r5.reset()
            r4 = r4 ^ r0
            return r4
    }

    public static final boolean b(float r2, float r3, float r4, float r5, long r6) {
            float r2 = r2 - r4
            float r3 = r3 - r5
            r4 = 32
            long r4 = r6 >> r4
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r6 & r0
            int r5 = (int) r5
            float r5 = java.lang.Float.intBitsToFloat(r5)
            float r2 = r2 * r2
            float r4 = r4 * r4
            float r2 = r2 / r4
            float r3 = r3 * r3
            float r5 = r5 * r5
            float r3 = r3 / r5
            float r3 = r3 + r2
            r2 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 > 0) goto L26
            r2 = 1
            return r2
        L26:
            r2 = 0
            return r2
    }
}
