package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T0 extends p252m1.F0 {
    @Override // p252m1.F0
    public final float a(float r6, p252m1.A r7, p252m1.A r8) {
            r5 = this;
            long r0 = r7.a()
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r5 = (int) r0
            float r5 = (float) r5
            r0 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 / r0
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r0 = (long) r6
            int r5 = java.lang.Float.floatToRawIntBits(r5)
            long r5 = (long) r5
            r4 = 32
            long r0 = r0 << r4
            long r5 = r5 & r2
            long r5 = r5 | r0
            long r5 = r8.q(r7, r5)
            long r5 = r5 >> r4
            int r5 = (int) r5
            float r5 = java.lang.Float.intBitsToFloat(r5)
            return r5
    }
}
