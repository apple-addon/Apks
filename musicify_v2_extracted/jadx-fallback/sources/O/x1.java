package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public O.D0 f14313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f14314b;

    public x1(long r1, O.D0 r3) {
            r0 = this;
            r0.<init>()
            r0.f14313a = r3
            r0.f14314b = r1
            return
    }

    public /* synthetic */ x1(O.D0 r3) {
            r2 = this;
            r0 = 0
            r2.<init>(r0, r3)
            return
    }

    public final long a(long r6, long r8, float r10) {
            r5 = this;
            long r6 = U0.c.e(r6, r8)
            long r8 = r5.f14314b
            long r6 = U0.c.f(r8, r6)
            r5.f14314b = r6
            O.D0 r8 = r5.f14313a
            if (r8 != 0) goto L15
            float r6 = U0.c.c(r6)
            goto L1d
        L15:
            float r6 = r5.b(r6)
            float r6 = java.lang.Math.abs(r6)
        L1d:
            int r6 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r6 < 0) goto L9f
            O.D0 r6 = r5.f14313a
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r9 = 32
            if (r6 != 0) goto L5b
            long r0 = r5.f14314b
            float r6 = U0.c.c(r0)
            long r2 = r0 >> r9
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r2 = r2 / r6
            long r0 = r0 & r7
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            float r0 = r0 / r6
            int r6 = java.lang.Float.floatToRawIntBits(r2)
            long r1 = (long) r6
            int r6 = java.lang.Float.floatToRawIntBits(r0)
            long r3 = (long) r6
            long r0 = r1 << r9
            long r6 = r3 & r7
            long r6 = r6 | r0
            long r6 = U0.c.g(r6, r10)
            long r8 = r5.f14314b
            long r5 = U0.c.e(r8, r6)
            return r5
        L5b:
            long r0 = r5.f14314b
            float r6 = r5.b(r0)
            long r0 = r5.f14314b
            float r0 = r5.b(r0)
            float r0 = java.lang.Math.signum(r0)
            float r0 = r0 * r10
            float r6 = r6 - r0
            long r0 = r5.f14314b
            O.D0 r10 = r5.f14313a
            O.D0 r2 = O.D0.Horizontal
            if (r10 != r2) goto L7c
            long r0 = r0 & r7
        L76:
            int r10 = (int) r0
            float r10 = java.lang.Float.intBitsToFloat(r10)
            goto L7e
        L7c:
            long r0 = r0 >> r9
            goto L76
        L7e:
            O.D0 r5 = r5.f14313a
            if (r5 != r2) goto L90
            int r5 = java.lang.Float.floatToRawIntBits(r6)
            long r5 = (long) r5
            int r10 = java.lang.Float.floatToRawIntBits(r10)
            long r0 = (long) r10
            long r5 = r5 << r9
            long r7 = r7 & r0
            long r5 = r5 | r7
            return r5
        L90:
            int r5 = java.lang.Float.floatToRawIntBits(r10)
            long r0 = (long) r5
            int r5 = java.lang.Float.floatToRawIntBits(r6)
            long r5 = (long) r5
            long r9 = r0 << r9
            long r5 = r5 & r7
            long r5 = r5 | r9
            return r5
        L9f:
            r5 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            return r5
    }

    public final float b(long r3) {
            r2 = this;
            O.D0 r2 = r2.f14313a
            O.D0 r0 = O.D0.Horizontal
            if (r2 != r0) goto L10
            r2 = 32
            long r2 = r3 >> r2
        La:
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            return r2
        L10:
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r3 & r0
            goto La
    }
}
