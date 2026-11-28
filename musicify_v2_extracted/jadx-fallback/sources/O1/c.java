package O1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface c {
    default float A1(float r1) {
            r0 = this;
            float r0 = r0.getDensity()
            float r0 = r0 * r1
            return r0
    }

    default long B(float r4) {
            r3 = this;
            float[] r0 = P1.b.f15278a
            float r0 = r3.y1()
            r1 = 1065604874(0x3f83d70a, float:1.03)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto Lf
            r0 = 1
            goto L10
        Lf:
            r0 = 0
        L10:
            r1 = 4294967296(0x100000000, double:2.121995791E-314)
            if (r0 != 0) goto L21
            float r3 = r3.y1()
            float r4 = r4 / r3
            long r3 = O1.q.p(r1, r4)
            return r3
        L21:
            float r0 = r3.y1()
            P1.a r0 = P1.b.a(r0)
            if (r0 == 0) goto L30
            float r3 = r0.a(r4)
            goto L36
        L30:
            float r3 = r3.y1()
            float r3 = r4 / r3
        L36:
            long r3 = O1.q.p(r1, r3)
            return r3
    }

    default long C(long r4) {
            r3 = this;
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 == 0) goto L2a
            r0 = 32
            long r0 = r4 >> r0
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            float r0 = r3.r1(r0)
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r1
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            float r3 = r3.r1(r4)
            long r3 = Ei.k0.b(r0, r3)
            return r3
        L2a:
            return r0
    }

    default float H0(long r5) {
            r4 = this;
            long r0 = O1.p.b(r5)
            r2 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r0 = O1.r.a(r0, r2)
            if (r0 != 0) goto L14
            java.lang.String r0 = "Only Sp can convert to Px"
            O1.i.b(r0)
        L14:
            float r5 = r4.K(r5)
            float r4 = r4.A1(r5)
            return r4
    }

    default float K(long r5) {
            r4 = this;
            long r0 = O1.p.b(r5)
            r2 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r0 = O1.r.a(r0, r2)
            if (r0 != 0) goto L14
            java.lang.String r0 = "Only Sp can convert to Px"
            O1.i.b(r0)
        L14:
            float[] r0 = P1.b.f15278a
            float r0 = r4.y1()
            r1 = 1065604874(0x3f83d70a, float:1.03)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L3e
            float r0 = r4.y1()
            P1.a r0 = P1.b.a(r0)
            if (r0 != 0) goto L35
            float r5 = O1.p.c(r5)
            float r4 = r4.y1()
            float r4 = r4 * r5
            return r4
        L35:
            float r4 = O1.p.c(r5)
            float r4 = r0.b(r4)
            return r4
        L3e:
            float r5 = O1.p.c(r5)
            float r4 = r4.y1()
            float r4 = r4 * r5
            return r4
    }

    default long U(float r1) {
            r0 = this;
            float r1 = r0.r1(r1)
            long r0 = r0.B(r1)
            return r0
    }

    default long U1(long r5) {
            r4 = this;
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 == 0) goto L2f
            float r0 = O1.h.c(r5)
            float r0 = r4.A1(r0)
            float r5 = O1.h.b(r5)
            float r4 = r4.A1(r5)
            int r5 = java.lang.Float.floatToRawIntBits(r0)
            long r5 = (long) r5
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r0 = (long) r4
            r4 = 32
            long r4 = r5 << r4
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            long r4 = r4 | r0
            return r4
        L2f:
            return r0
    }

    float getDensity();

    default float q1(int r1) {
            r0 = this;
            float r1 = (float) r1
            float r0 = r0.getDensity()
            float r1 = r1 / r0
            return r1
    }

    default float r1(float r1) {
            r0 = this;
            float r0 = r0.getDensity()
            float r1 = r1 / r0
            return r1
    }

    default int x0(float r1) {
            r0 = this;
            float r0 = r0.A1(r1)
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 == 0) goto Le
            r0 = 2147483647(0x7fffffff, float:NaN)
            return r0
        Le:
            int r0 = java.lang.Math.round(r0)
            return r0
    }

    float y1();
}
