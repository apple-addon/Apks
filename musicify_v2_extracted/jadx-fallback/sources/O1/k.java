package O1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final O1.k f14401e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f14405d;

    static {
            O1.k r0 = new O1.k
            r1 = 0
            r0.<init>(r1, r1, r1, r1)
            O1.k.f14401e = r0
            return
    }

    public k(int r1, int r2, int r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f14402a = r1
            r0.f14403b = r2
            r0.f14404c = r3
            r0.f14405d = r4
            return
    }

    public final long a() {
            r6 = this;
            int r0 = r6.d()
            int r0 = r0 / 2
            int r1 = r6.f14402a
            int r0 = r0 + r1
            int r1 = r6.b()
            int r1 = r1 / 2
            int r6 = r6.f14403b
            int r1 = r1 + r6
            long r2 = (long) r0
            r6 = 32
            long r2 = r2 << r6
            long r0 = (long) r1
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            long r0 = r0 | r2
            return r0
    }

    public final int b() {
            r1 = this;
            int r0 = r1.f14405d
            int r1 = r1.f14403b
            int r0 = r0 - r1
            return r0
    }

    public final long c() {
            r6 = this;
            int r0 = r6.f14402a
            long r0 = (long) r0
            r2 = 32
            long r0 = r0 << r2
            int r6 = r6.f14403b
            long r2 = (long) r6
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            long r0 = r0 | r2
            return r0
    }

    public final int d() {
            r1 = this;
            int r0 = r1.f14404c
            int r1 = r1.f14402a
            int r0 = r0 - r1
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof O1.k
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            O1.k r5 = (O1.k) r5
            int r1 = r5.f14402a
            int r3 = r4.f14402a
            if (r3 == r1) goto L13
            return r2
        L13:
            int r1 = r4.f14403b
            int r3 = r5.f14403b
            if (r1 == r3) goto L1a
            return r2
        L1a:
            int r1 = r4.f14404c
            int r3 = r5.f14404c
            if (r1 == r3) goto L21
            return r2
        L21:
            int r4 = r4.f14405d
            int r5 = r5.f14405d
            if (r4 == r5) goto L28
            return r2
        L28:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            int r0 = r3.f14402a
            int r0 = java.lang.Integer.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f14403b
            int r0 = I.W.a(r2, r0, r1)
            int r2 = r3.f14404c
            int r0 = I.W.a(r2, r0, r1)
            int r3 = r3.f14405d
            int r3 = java.lang.Integer.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "IntRect.fromLTRB("
            r0.<init>(r1)
            int r1 = r3.f14402a
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            int r2 = r3.f14403b
            r0.append(r2)
            r0.append(r1)
            int r2 = r3.f14404c
            r0.append(r2)
            r0.append(r1)
            int r3 = r3.f14405d
            r1 = 41
            java.lang.String r3 = J3.C1366x.d(r0, r3, r1)
            return r3
    }
}
