package V0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j0 extends V0.d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f23280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList f23281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.ArrayList f23282e;

    public j0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public j0(java.util.ArrayList r3, java.util.ArrayList r4) {
            r2 = this;
            r2.<init>()
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r2.f23280c = r0
            r2.f23281d = r3
            r2.f23282e = r4
            return
    }

    @Override // V0.d0
    public final android.graphics.Shader b(long r11) {
            r10 = this;
            long r0 = r10.f23280c
            r2 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r2 = r2 & r0
            r4 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r5 = 32
            if (r2 != 0) goto L1d
            long r11 = J2.a.g(r11)
            goto L53
        L1d:
            long r6 = r0 >> r5
            int r2 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r2)
            r7 = 2139095040(0x7f800000, float:Infinity)
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 != 0) goto L2d
            long r8 = r11 >> r5
            int r2 = (int) r8
        L2d:
            float r2 = java.lang.Float.intBitsToFloat(r2)
            long r0 = r0 & r3
            int r0 = (int) r0
            float r1 = java.lang.Float.intBitsToFloat(r0)
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 != 0) goto L42
            long r11 = r11 & r3
            int r11 = (int) r11
            float r11 = java.lang.Float.intBitsToFloat(r11)
            goto L46
        L42:
            float r11 = java.lang.Float.intBitsToFloat(r0)
        L46:
            int r12 = java.lang.Float.floatToRawIntBits(r2)
            long r0 = (long) r12
            int r11 = java.lang.Float.floatToRawIntBits(r11)
            long r11 = (long) r11
            long r0 = r0 << r5
            long r11 = r11 & r3
            long r11 = r11 | r0
        L53:
            java.util.ArrayList r0 = r10.f23281d
            java.util.ArrayList r10 = r10.f23282e
            V0.C2549o.c(r10, r0)
            android.graphics.SweepGradient r1 = new android.graphics.SweepGradient
            long r5 = r11 >> r5
            int r2 = (int) r5
            float r2 = java.lang.Float.intBitsToFloat(r2)
            long r11 = r11 & r3
            int r11 = (int) r11
            float r11 = java.lang.Float.intBitsToFloat(r11)
            int[] r12 = V0.C2549o.a(r0)
            float[] r10 = V0.C2549o.b(r10, r0)
            r1.<init>(r2, r11, r12, r10)
            return r1
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L3
            goto L2c
        L3:
            boolean r0 = r5 instanceof V0.j0
            if (r0 != 0) goto L8
            goto L2a
        L8:
            V0.j0 r5 = (V0.j0) r5
            long r0 = r5.f23280c
            long r2 = r4.f23280c
            boolean r0 = U0.c.b(r2, r0)
            if (r0 != 0) goto L15
            goto L2a
        L15:
            java.util.ArrayList r0 = r4.f23281d
            java.util.ArrayList r1 = r5.f23281d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L20
            goto L2a
        L20:
            java.util.ArrayList r4 = r4.f23282e
            java.util.ArrayList r5 = r5.f23282e
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2c
        L2a:
            r4 = 0
            return r4
        L2c:
            r4 = 1
            return r4
    }

    public final int hashCode() {
            r2 = this;
            long r0 = r2.f23280c
            int r0 = java.lang.Long.hashCode(r0)
            int r0 = r0 * 31
            java.util.ArrayList r1 = r2.f23281d
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            java.util.ArrayList r2 = r2.f23282e
            if (r2 == 0) goto L1a
            int r2 = r2.hashCode()
            goto L1b
        L1a:
            r2 = 0
        L1b:
            int r1 = r1 + r2
            return r1
    }

    public final java.lang.String toString() {
            r6 = this;
            long r0 = r6.f23280c
            r2 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r2 = r2 & r0
            r4 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L29
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "center="
            r2.<init>(r3)
            java.lang.String r0 = U0.c.h(r0)
            r2.append(r0)
            java.lang.String r0 = ", "
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            goto L2b
        L29:
            java.lang.String r0 = ""
        L2b:
            java.lang.String r1 = "SweepGradient("
            java.lang.String r2 = "colors="
            java.lang.StringBuilder r0 = H.C1151a.h(r1, r0, r2)
            java.util.ArrayList r1 = r6.f23281d
            r0.append(r1)
            java.lang.String r1 = ", stops="
            r0.append(r1)
            java.util.ArrayList r6 = r6.f23282e
            r0.append(r6)
            r6 = 41
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            return r6
    }
}
