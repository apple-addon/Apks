package O1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final O1.r[] f14408b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f14409c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f14410a;

    static {
            O1.r r0 = new O1.r
            r1 = 0
            r0.<init>(r1)
            O1.r r3 = new O1.r
            r4 = 4294967296(0x100000000, double:2.121995791E-314)
            r3.<init>(r4)
            O1.r r4 = new O1.r
            r5 = 8589934592(0x200000000, double:4.243991582E-314)
            r4.<init>(r5)
            O1.r[] r0 = new O1.r[]{r0, r3, r4}
            O1.p.f14408b = r0
            r0 = 2143289344(0x7fc00000, float:NaN)
            long r0 = O1.q.p(r1, r0)
            O1.p.f14409c = r0
            return
    }

    public /* synthetic */ p(long r1) {
            r0 = this;
            r0.<init>()
            r0.f14410a = r1
            return
    }

    public static final boolean a(long r0, long r2) {
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public static final long b(long r3) {
            O1.r[] r0 = O1.p.f14408b
            r1 = 1095216660480(0xff00000000, double:5.41108926696E-312)
            long r3 = r3 & r1
            r1 = 32
            long r3 = r3 >>> r1
            int r3 = (int) r3
            r3 = r0[r3]
            long r3 = r3.f14412a
            return r3
    }

    public static final float c(long r2) {
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            return r2
    }

    public static final boolean d(long r2) {
            r0 = 1095216660480(0xff00000000, double:5.41108926696E-312)
            long r2 = r2 & r0
            r0 = 4294967296(0x100000000, double:2.121995791E-314)
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto L11
            r2 = 1
            return r2
        L11:
            r2 = 0
            return r2
    }

    public static java.lang.String e(long r4) {
            long r0 = b(r4)
            r2 = 0
            boolean r2 = O1.r.a(r0, r2)
            if (r2 == 0) goto Lf
            java.lang.String r4 = "Unspecified"
            return r4
        Lf:
            r2 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r2 = O1.r.a(r0, r2)
            if (r2 == 0) goto L30
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            float r4 = c(r4)
            r0.append(r4)
            java.lang.String r4 = ".sp"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
        L30:
            r2 = 8589934592(0x200000000, double:4.243991582E-314)
            boolean r0 = O1.r.a(r0, r2)
            if (r0 == 0) goto L51
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            float r4 = c(r4)
            r0.append(r4)
            java.lang.String r4 = ".em"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
        L51:
            java.lang.String r4 = "Invalid"
            return r4
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof O1.p
            if (r0 != 0) goto L5
            goto Lf
        L5:
            O1.p r3 = (O1.p) r3
            long r0 = r3.f14410a
            long r2 = r2.f14410a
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
            long r0 = r2.f14410a
            int r2 = java.lang.Long.hashCode(r0)
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            long r0 = r2.f14410a
            java.lang.String r2 = e(r0)
            return r2
    }
}
