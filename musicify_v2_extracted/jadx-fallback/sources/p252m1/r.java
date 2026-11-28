package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r extends p252m1.F0 {
    @Override // p252m1.F0
    public final float a(float r5, p252m1.A r6, p252m1.A r7) {
            r4 = this;
            long r0 = r6.a()
            r4 = 32
            long r0 = r0 >> r4
            int r0 = (int) r0
            float r0 = (float) r0
            r1 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r1
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r0
            int r5 = java.lang.Float.floatToRawIntBits(r5)
            long r2 = (long) r5
            long r4 = r0 << r4
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            long r4 = r4 | r2
            long r4 = r7.q(r6, r4)
            long r4 = r4 & r0
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            return r4
    }
}
