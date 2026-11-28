package F;

/* JADX INFO: renamed from: F.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class C1100h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3635a;

    public /* synthetic */ C1100h(long r1) {
            r0 = this;
            r0.<init>()
            r0.f3635a = r1
            return
    }

    public static long a(int r4, int r5) {
            long r0 = (long) r4
            r4 = 32
            long r0 = r0 << r4
            long r4 = (long) r5
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            return r4
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof F.C1100h
            if (r0 != 0) goto L5
            goto Lf
        L5:
            F.h r3 = (F.C1100h) r3
            long r0 = r3.f3635a
            long r2 = r2.f3635a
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
            long r0 = r2.f3635a
            int r2 = java.lang.Long.hashCode(r0)
            return r2
    }

    public final java.lang.String toString() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "("
            r0.<init>(r1)
            r1 = 32
            long r2 = r6.f3635a
            long r4 = r2 >> r1
            int r6 = (int) r4
            r0.append(r6)
            java.lang.String r6 = ", "
            r0.append(r6)
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r2 & r4
            int r6 = (int) r1
            r1 = 41
            java.lang.String r6 = J3.C1366x.d(r0, r6, r1)
            return r6
    }
}
