package U0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final U0.d f21744e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f21745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f21746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f21747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f21748d;

    static {
            U0.d r0 = new U0.d
            r1 = 0
            r0.<init>(r1, r1, r1, r1)
            U0.d.f21744e = r0
            return
    }

    public d(float r1, float r2, float r3, float r4) {
            r0 = this;
            r0.<init>()
            r0.f21745a = r1
            r0.f21746b = r2
            r0.f21747c = r3
            r0.f21748d = r4
            return
    }

    public static U0.d b(U0.d r2, float r3, float r4, int r5) {
            r0 = r5 & 1
            if (r0 == 0) goto L6
            float r3 = r2.f21745a
        L6:
            r0 = r5 & 2
            if (r0 == 0) goto Ld
            float r0 = r2.f21746b
            goto Lf
        Ld:
            r0 = -8388608(0xffffffffff800000, float:-Infinity)
        Lf:
            r1 = r5 & 4
            if (r1 == 0) goto L15
            float r4 = r2.f21747c
        L15:
            r5 = r5 & 8
            if (r5 == 0) goto L1c
            float r2 = r2.f21748d
            goto L1e
        L1c:
            r2 = 2139095040(0x7f800000, float:Infinity)
        L1e:
            U0.d r5 = new U0.d
            r5.<init>(r3, r0, r4, r2)
            return r5
    }

    public final boolean a(long r5) {
            r4 = this;
            r0 = 32
            long r0 = r5 >> r0
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r1
            int r5 = (int) r5
            float r5 = java.lang.Float.intBitsToFloat(r5)
            float r6 = r4.f21745a
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            r1 = 0
            r2 = 1
            if (r6 < 0) goto L1e
            r6 = r2
            goto L1f
        L1e:
            r6 = r1
        L1f:
            float r3 = r4.f21747c
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L27
            r0 = r2
            goto L28
        L27:
            r0 = r1
        L28:
            r6 = r6 & r0
            float r0 = r4.f21746b
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 < 0) goto L31
            r0 = r2
            goto L32
        L31:
            r0 = r1
        L32:
            r6 = r6 & r0
            float r4 = r4.f21748d
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r4 >= 0) goto L3a
            r1 = r2
        L3a:
            r4 = r6 & r1
            return r4
    }

    public final long c() {
            r6 = this;
            float r0 = r6.f21747c
            float r1 = r6.f21745a
            float r0 = r0 - r1
            r2 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r2
            float r0 = r0 + r1
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r0
            float r6 = r6.f21748d
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r2 = (long) r6
            r6 = 32
            long r0 = r0 << r6
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            long r0 = r0 | r2
            return r0
    }

    public final long d() {
            r6 = this;
            float r0 = r6.f21747c
            float r1 = r6.f21745a
            float r0 = r0 - r1
            r2 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r2
            float r0 = r0 + r1
            float r1 = r6.f21748d
            float r6 = r6.f21746b
            float r1 = r1 - r6
            float r1 = r1 / r2
            float r1 = r1 + r6
            int r6 = java.lang.Float.floatToRawIntBits(r0)
            long r2 = (long) r6
            int r6 = java.lang.Float.floatToRawIntBits(r1)
            long r0 = (long) r6
            r6 = 32
            long r2 = r2 << r6
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            long r0 = r0 | r2
            return r0
    }

    public final long e() {
            r6 = this;
            float r0 = r6.f21747c
            float r1 = r6.f21745a
            float r0 = r0 - r1
            float r1 = r6.f21748d
            float r6 = r6.f21746b
            float r1 = r1 - r6
            int r6 = java.lang.Float.floatToRawIntBits(r0)
            long r2 = (long) r6
            int r6 = java.lang.Float.floatToRawIntBits(r1)
            long r0 = (long) r6
            r6 = 32
            long r2 = r2 << r6
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            long r0 = r0 | r2
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof U0.d
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            U0.d r5 = (U0.d) r5
            float r1 = r5.f21745a
            float r3 = r4.f21745a
            int r1 = java.lang.Float.compare(r3, r1)
            if (r1 == 0) goto L17
            return r2
        L17:
            float r1 = r4.f21746b
            float r3 = r5.f21746b
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L22
            return r2
        L22:
            float r1 = r4.f21747c
            float r3 = r5.f21747c
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L2d
            return r2
        L2d:
            float r4 = r4.f21748d
            float r5 = r5.f21748d
            int r4 = java.lang.Float.compare(r4, r5)
            if (r4 == 0) goto L38
            return r2
        L38:
            return r0
    }

    public final long f() {
            r6 = this;
            float r0 = r6.f21745a
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r0
            float r6 = r6.f21746b
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r2 = (long) r6
            r6 = 32
            long r0 = r0 << r6
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            long r0 = r0 | r2
            return r0
    }

    public final U0.d g(U0.d r6) {
            r5 = this;
            U0.d r0 = new U0.d
            float r1 = r6.f21745a
            float r2 = r5.f21745a
            float r1 = java.lang.Math.max(r2, r1)
            float r2 = r5.f21746b
            float r3 = r6.f21746b
            float r2 = java.lang.Math.max(r2, r3)
            float r3 = r5.f21747c
            float r4 = r6.f21747c
            float r3 = java.lang.Math.min(r3, r4)
            float r5 = r5.f21748d
            float r6 = r6.f21748d
            float r5 = java.lang.Math.min(r5, r6)
            r0.<init>(r1, r2, r3, r5)
            return r0
    }

    public final boolean h() {
            r4 = this;
            float r0 = r4.f21745a
            float r1 = r4.f21747c
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r1 = 0
            r2 = 1
            if (r0 < 0) goto Lc
            r0 = r2
            goto Ld
        Lc:
            r0 = r1
        Ld:
            float r3 = r4.f21746b
            float r4 = r4.f21748d
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r4 < 0) goto L16
            r1 = r2
        L16:
            r4 = r0 | r1
            return r4
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f21745a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f21746b
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f21747c
            int r0 = F9.g.b(r2, r0, r1)
            float r3 = r3.f21748d
            int r3 = java.lang.Float.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final boolean i(U0.d r6) {
            r5 = this;
            float r0 = r6.f21747c
            float r1 = r5.f21745a
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            r1 = 0
            r2 = 1
            if (r0 >= 0) goto Lc
            r0 = r2
            goto Ld
        Lc:
            r0 = r1
        Ld:
            float r3 = r6.f21745a
            float r4 = r5.f21747c
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto L17
            r3 = r2
            goto L18
        L17:
            r3 = r1
        L18:
            r0 = r0 & r3
            float r3 = r5.f21746b
            float r4 = r6.f21748d
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto L23
            r3 = r2
            goto L24
        L23:
            r3 = r1
        L24:
            r0 = r0 & r3
            float r6 = r6.f21746b
            float r5 = r5.f21748d
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 >= 0) goto L2e
            r1 = r2
        L2e:
            r5 = r0 & r1
            return r5
    }

    public final U0.d j(float r5, float r6) {
            r4 = this;
            U0.d r0 = new U0.d
            float r1 = r4.f21745a
            float r1 = r1 + r5
            float r2 = r4.f21746b
            float r2 = r2 + r6
            float r3 = r4.f21747c
            float r3 = r3 + r5
            float r4 = r4.f21748d
            float r4 = r4 + r6
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public final U0.d k(long r6) {
            r5 = this;
            U0.d r0 = new U0.d
            r1 = 32
            long r1 = r6 >> r1
            int r1 = (int) r1
            float r2 = java.lang.Float.intBitsToFloat(r1)
            float r3 = r5.f21745a
            float r2 = r2 + r3
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r3
            int r6 = (int) r6
            float r7 = java.lang.Float.intBitsToFloat(r6)
            float r3 = r5.f21746b
            float r7 = r7 + r3
            float r3 = r5.f21747c
            float r1 = java.lang.Float.intBitsToFloat(r1)
            float r1 = r1 + r3
            float r5 = r5.f21748d
            float r6 = java.lang.Float.intBitsToFloat(r6)
            float r6 = r6 + r5
            r0.<init>(r2, r7, r1, r6)
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Rect.fromLTRB("
            r0.<init>(r1)
            float r1 = r3.f21745a
            java.lang.String r1 = G4.L.f(r1)
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            float r2 = r3.f21746b
            java.lang.String r2 = G4.L.f(r2)
            r0.append(r2)
            r0.append(r1)
            float r2 = r3.f21747c
            java.lang.String r2 = G4.L.f(r2)
            r0.append(r2)
            r0.append(r1)
            float r3 = r3.f21748d
            java.lang.String r3 = G4.L.f(r3)
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
