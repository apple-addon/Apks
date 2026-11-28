package p195j3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f60010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f60011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f60012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F9.g f60013d;

    public F() {
            r8 = this;
            int r0 = Hj.a.f6551d
            Hj.c r0 = Hj.c.SECONDS
            r1 = 45
            long r1 = Gj.C1149a.u(r1, r0)
            r3 = 5
            long r4 = Gj.C1149a.u(r3, r0)
            long r6 = Gj.C1149a.u(r3, r0)
            F9.g r0 = p195j3.D.f60007a
            r8.<init>()
            r8.f60010a = r1
            r8.f60011b = r4
            r8.f60012c = r6
            r8.f60013d = r0
            return
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            if (r6 != r7) goto L3
            goto L30
        L3:
            boolean r0 = r7 instanceof p195j3.F
            r1 = 0
            if (r0 != 0) goto L9
            goto L2f
        L9:
            j3.F r7 = (p195j3.F) r7
            long r2 = r7.f60010a
            int r0 = Hj.a.f6551d
            long r4 = r6.f60010a
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 != 0) goto L32
            long r2 = r6.f60011b
            long r4 = r7.f60011b
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L32
            long r2 = r6.f60012c
            long r4 = r7.f60012c
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L32
            F9.g r6 = r6.f60013d
            F9.g r7 = r7.f60013d
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
            if (r6 != 0) goto L30
        L2f:
            return r1
        L30:
            r6 = 1
            return r6
        L32:
            return r1
    }

    public final int hashCode() {
            r4 = this;
            int r0 = Hj.a.f6551d
            long r0 = r4.f60010a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.f60011b
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f60012c
            int r0 = F9.h.b(r0, r1, r2)
            F9.g r4 = r4.f60013d
            int r4 = r4.hashCode()
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TimeoutOptions(initialTimeout="
            r0.<init>(r1)
            long r1 = r3.f60010a
            java.lang.String r1 = Hj.a.u(r1)
            r0.append(r1)
            java.lang.String r1 = ", additionalTime="
            r0.append(r1)
            long r1 = r3.f60011b
            java.lang.String r1 = Hj.a.u(r1)
            r0.append(r1)
            java.lang.String r1 = ", idleTimeout="
            r0.append(r1)
            long r1 = r3.f60012c
            java.lang.String r1 = Hj.a.u(r1)
            r0.append(r1)
            java.lang.String r1 = ", timeSource="
            r0.append(r1)
            F9.g r3 = r3.f60013d
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
