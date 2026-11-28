package p466x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f82552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f82553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f82555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f82556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f82557f;

    public P(int r1, int r2, int r3, int r4, long r5) {
            r0 = this;
            r0.<init>()
            r0.f82552a = r1
            r0.f82553b = r2
            r0.f82554c = r3
            r0.f82555d = r4
            r0.f82556e = r5
            long r1 = (long) r3
            r3 = 86400000(0x5265c00, double:4.2687272E-316)
            long r1 = r1 * r3
            long r1 = r1 + r5
            r3 = 1
            long r1 = r1 - r3
            r0.f82557f = r1
            return
    }

    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof p466x0.P
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            x0.P r6 = (p466x0.P) r6
            int r1 = r6.f82552a
            int r3 = r5.f82552a
            if (r3 == r1) goto L13
            return r2
        L13:
            int r1 = r5.f82553b
            int r3 = r6.f82553b
            if (r1 == r3) goto L1a
            return r2
        L1a:
            int r1 = r5.f82554c
            int r3 = r6.f82554c
            if (r1 == r3) goto L21
            return r2
        L21:
            int r1 = r5.f82555d
            int r3 = r6.f82555d
            if (r1 == r3) goto L28
            return r2
        L28:
            long r3 = r5.f82556e
            long r5 = r6.f82556e
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 == 0) goto L31
            return r2
        L31:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            int r0 = r3.f82552a
            int r0 = java.lang.Integer.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f82553b
            int r0 = I.W.a(r2, r0, r1)
            int r2 = r3.f82554c
            int r0 = I.W.a(r2, r0, r1)
            int r2 = r3.f82555d
            int r0 = I.W.a(r2, r0, r1)
            long r1 = r3.f82556e
            int r3 = java.lang.Long.hashCode(r1)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CalendarMonth(year="
            r0.<init>(r1)
            int r1 = r3.f82552a
            r0.append(r1)
            java.lang.String r1 = ", month="
            r0.append(r1)
            int r1 = r3.f82553b
            r0.append(r1)
            java.lang.String r1 = ", numberOfDays="
            r0.append(r1)
            int r1 = r3.f82554c
            r0.append(r1)
            java.lang.String r1 = ", daysFromStartOfWeekToFirstOfMonth="
            r0.append(r1)
            int r1 = r3.f82555d
            r0.append(r1)
            java.lang.String r1 = ", startUtcTimeMillis="
            r0.append(r1)
            long r1 = r3.f82556e
            r0.append(r1)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
