package p507z1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class W {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f86327b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f86328c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f86329a;

    static {
            r0 = 0
            long r0 = Nj.C1727u0.d(r0, r0)
            p507z1.W.f86327b = r0
            return
    }

    public /* synthetic */ W(long r1) {
            r0 = this;
            r0.<init>()
            r0.f86329a = r1
            return
    }

    public static final boolean a(long r4, long r6) {
            int r0 = g(r4)
            int r1 = g(r6)
            r2 = 0
            r3 = 1
            if (r0 > r1) goto Le
            r0 = r3
            goto Lf
        Le:
            r0 = r2
        Lf:
            int r6 = f(r6)
            int r4 = f(r4)
            if (r6 > r4) goto L1a
            r2 = r3
        L1a:
            r4 = r0 & r2
            return r4
    }

    public static boolean b(long r4, java.lang.Object r6) {
            boolean r0 = r6 instanceof p507z1.W
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            z1.W r6 = (p507z1.W) r6
            long r2 = r6.f86329a
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto Lf
            return r1
        Lf:
            r4 = 1
            return r4
    }

    public static final boolean c(long r0, long r2) {
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public static final boolean d(long r3) {
            r0 = 32
            long r0 = r3 >> r0
            int r0 = (int) r0
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r1
            int r3 = (int) r3
            if (r0 != r3) goto L10
            r3 = 1
            return r3
        L10:
            r3 = 0
            return r3
    }

    public static final int e(long r1) {
            int r0 = f(r1)
            int r1 = g(r1)
            int r0 = r0 - r1
            return r0
    }

    public static final int f(long r3) {
            r0 = 32
            long r0 = r3 >> r0
            int r0 = (int) r0
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r1
            int r3 = (int) r3
            int r3 = java.lang.Math.max(r0, r3)
            return r3
    }

    public static final int g(long r3) {
            r0 = 32
            long r0 = r3 >> r0
            int r0 = (int) r0
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r1
            int r3 = (int) r3
            int r3 = java.lang.Math.min(r0, r3)
            return r3
    }

    public static final boolean h(long r3) {
            r0 = 32
            long r0 = r3 >> r0
            int r0 = (int) r0
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r1
            int r3 = (int) r3
            if (r0 <= r3) goto L10
            r3 = 1
            return r3
        L10:
            r3 = 0
            return r3
    }

    public static java.lang.String i(long r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextRange("
            r0.<init>(r1)
            r1 = 32
            long r1 = r3 >> r1
            int r1 = (int) r1
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r1
            int r3 = (int) r3
            r4 = 41
            java.lang.String r3 = J3.C1366x.d(r0, r3, r4)
            return r3
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            long r0 = r2.f86329a
            boolean r2 = b(r0, r3)
            return r2
    }

    public final int hashCode() {
            r2 = this;
            long r0 = r2.f86329a
            int r2 = java.lang.Long.hashCode(r0)
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            long r0 = r2.f86329a
            java.lang.String r2 = i(r0)
            return r2
    }
}
