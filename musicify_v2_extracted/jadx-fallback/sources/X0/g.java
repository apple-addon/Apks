package X0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface g {
    static /* synthetic */ void e(X0.g r2, float r3, float r4, int r5) {
            r0 = r5 & 1
            r1 = 0
            if (r0 == 0) goto L6
            r3 = r1
        L6:
            r5 = r5 & 2
            if (r5 == 0) goto Lb
            r4 = r1
        Lb:
            r2.a(r3, r4)
            return
    }

    void a(float r1, float r2);

    void b(float r1, float r2, long r3);

    long c();

    void d(long r1, float r3);

    default long t() {
            r7 = this;
            long r0 = r7.c()
            r2 = 32
            long r0 = r0 >> r2
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r1 = 2
            float r1 = (float) r1
            float r0 = r0 / r1
            long r3 = r7.c()
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            int r7 = (int) r3
            float r7 = java.lang.Float.intBitsToFloat(r7)
            float r7 = r7 / r1
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r0
            int r7 = java.lang.Float.floatToRawIntBits(r7)
            long r3 = (long) r7
            long r0 = r0 << r2
            long r2 = r3 & r5
            long r0 = r0 | r2
            return r0
    }
}
