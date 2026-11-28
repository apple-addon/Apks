package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E {
    public static final O0.i a(float r1, long r2, O0.i r4, V0.f0 r5) {
            V0.i0 r0 = new V0.i0
            r0.<init>(r2)
            K.L r2 = new K.L
            r2.<init>(r1, r0, r5)
            O0.i r1 = r4.d1(r2)
            return r1
    }

    public static final long b(long r5, float r7) {
            r0 = 32
            long r1 = r5 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            float r1 = r1 - r7
            r2 = 0
            float r1 = java.lang.Math.max(r2, r1)
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r3
            int r5 = (int) r5
            float r5 = java.lang.Float.intBitsToFloat(r5)
            float r5 = r5 - r7
            float r5 = java.lang.Math.max(r2, r5)
            int r6 = java.lang.Float.floatToRawIntBits(r1)
            long r6 = (long) r6
            int r5 = java.lang.Float.floatToRawIntBits(r5)
            long r1 = (long) r5
            long r5 = r6 << r0
            long r0 = r1 & r3
            long r5 = r5 | r0
            return r5
    }
}
