package O1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f14399a;

    public /* synthetic */ h(long r1) {
            r0 = this;
            r0.<init>()
            r0.f14399a = r1
            return
    }

    public static long a(float r2, float r3, int r4, long r5) {
            r0 = r4 & 1
            if (r0 == 0) goto L8
            float r2 = c(r5)
        L8:
            r4 = r4 & 2
            if (r4 == 0) goto L10
            float r3 = b(r5)
        L10:
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r4 = (long) r2
            int r2 = java.lang.Float.floatToRawIntBits(r3)
            long r2 = (long) r2
            r6 = 32
            long r4 = r4 << r6
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            long r2 = r2 | r4
            return r2
    }

    public static final float b(long r2) {
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            return r2
    }

    public static final float c(long r1) {
            r0 = 32
            long r1 = r1 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            return r1
    }

    public static java.lang.String d(long r2) {
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L2e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            float r1 = c(r2)
            java.lang.String r1 = O1.f.g(r1)
            r0.append(r1)
            java.lang.String r1 = " x "
            r0.append(r1)
            float r2 = b(r2)
            java.lang.String r2 = O1.f.g(r2)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
        L2e:
            java.lang.String r2 = "DpSize.Unspecified"
            return r2
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof O1.h
            if (r0 != 0) goto L5
            goto Lf
        L5:
            O1.h r3 = (O1.h) r3
            long r0 = r3.f14399a
            long r2 = r2.f14399a
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 == 0) goto L11
        Lf:
            r2 = 0
            return r2
        L11:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r2 = this;
            long r0 = r2.f14399a
            int r2 = java.lang.Long.hashCode(r0)
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            long r0 = r2.f14399a
            java.lang.String r2 = d(r0)
            return r2
    }
}
