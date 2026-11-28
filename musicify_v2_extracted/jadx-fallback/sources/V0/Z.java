package V0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z extends V0.d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.List<V0.C2558y> f23209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList f23210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f23211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f23212f;

    public Z() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public Z(float r1, long r2, java.util.ArrayList r4, java.util.List r5) {
            r0 = this;
            r0.<init>()
            r0.f23209c = r5
            r0.f23210d = r4
            r0.f23211e = r2
            r0.f23212f = r1
            return
    }

    @Override // V0.d0
    public final android.graphics.Shader b(long r10) {
            r9 = this;
            long r0 = r9.f23211e
            r2 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r2 = r2 & r0
            r4 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r3 = 2139095040(0x7f800000, float:Infinity)
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r6 = 32
            if (r2 != 0) goto L2c
            long r0 = J2.a.g(r10)
            long r7 = r0 >> r6
            int r2 = (int) r7
            float r2 = java.lang.Float.intBitsToFloat(r2)
            long r0 = r0 & r4
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            goto L4f
        L2c:
            long r7 = r0 >> r6
            int r2 = (int) r7
            float r7 = java.lang.Float.intBitsToFloat(r2)
            int r7 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r7 != 0) goto L3a
            long r7 = r10 >> r6
            int r2 = (int) r7
        L3a:
            float r2 = java.lang.Float.intBitsToFloat(r2)
            long r0 = r0 & r4
            int r0 = (int) r0
            float r1 = java.lang.Float.intBitsToFloat(r0)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L4b
            long r0 = r10 & r4
            int r0 = (int) r0
        L4b:
            float r0 = java.lang.Float.intBitsToFloat(r0)
        L4f:
            int r1 = java.lang.Float.floatToRawIntBits(r2)
            long r1 = (long) r1
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r7 = (long) r0
            long r0 = r1 << r6
            long r4 = r4 & r7
            long r0 = r0 | r4
            float r2 = r9.f23212f
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 != 0) goto L6b
            float r10 = U0.f.c(r10)
            r11 = 2
            float r11 = (float) r11
            float r2 = r10 / r11
        L6b:
            java.util.ArrayList r10 = r9.f23210d
            java.util.List<V0.y> r9 = r9.f23209c
            android.graphics.RadialGradient r9 = Qd.b.e(r2, r0, r10, r9)
            return r9
    }

    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof V0.Z
            if (r1 != 0) goto L9
            goto L35
        L9:
            V0.Z r6 = (V0.Z) r6
            java.util.List<V0.y> r1 = r6.f23209c
            java.util.List<V0.y> r2 = r5.f23209c
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 != 0) goto L16
            goto L35
        L16:
            java.util.ArrayList r1 = r5.f23210d
            java.util.ArrayList r2 = r6.f23210d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L21
            goto L35
        L21:
            long r1 = r5.f23211e
            long r3 = r6.f23211e
            boolean r1 = U0.c.b(r1, r3)
            if (r1 != 0) goto L2c
            goto L35
        L2c:
            float r5 = r5.f23212f
            float r6 = r6.f23212f
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 != 0) goto L35
            return r0
        L35:
            r5 = 0
            return r5
    }

    public final int hashCode() {
            r6 = this;
            java.util.List<V0.y> r0 = r6.f23209c
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.util.ArrayList r2 = r6.f23210d
            r3 = 0
            if (r2 == 0) goto L13
            int r2 = r2.hashCode()
            goto L14
        L13:
            r2 = r3
        L14:
            int r0 = r0 + r2
            int r0 = r0 * r1
            long r4 = r6.f23211e
            int r0 = F9.h.b(r0, r1, r4)
            float r6 = r6.f23212f
            int r6 = F9.g.b(r6, r0, r1)
            int r0 = java.lang.Integer.hashCode(r3)
            int r0 = r0 + r6
            return r0
    }

    public final java.lang.String toString() {
            r6 = this;
            long r0 = r6.f23211e
            r2 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r2 = r2 & r0
            r4 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            java.lang.String r3 = ""
            java.lang.String r4 = ", "
            if (r2 == 0) goto L2b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r5 = "center="
            r2.<init>(r5)
            java.lang.String r0 = U0.c.h(r0)
            r2.append(r0)
            r2.append(r4)
            java.lang.String r0 = r2.toString()
            goto L2c
        L2b:
            r0 = r3
        L2c:
            float r1 = r6.f23212f
            int r2 = java.lang.Float.floatToRawIntBits(r1)
            r5 = 2147483647(0x7fffffff, float:NaN)
            r2 = r2 & r5
            r5 = 2139095040(0x7f800000, float:Infinity)
            if (r2 >= r5) goto L4b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "radius="
            r2.<init>(r3)
            r2.append(r1)
            r2.append(r4)
            java.lang.String r3 = r2.toString()
        L4b:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "RadialGradient(colors="
            r1.<init>(r2)
            java.util.List<V0.y> r2 = r6.f23209c
            r1.append(r2)
            java.lang.String r2 = ", stops="
            r1.append(r2)
            java.util.ArrayList r6 = r6.f23210d
            r1.append(r6)
            r1.append(r4)
            r1.append(r0)
            r1.append(r3)
            java.lang.String r6 = "tileMode="
            r1.append(r6)
            r6 = 0
            java.lang.String r6 = V0.k0.a(r6)
            r1.append(r6)
            r6 = 41
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            return r6
    }
}
