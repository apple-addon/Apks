package p466x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L implements java.lang.Comparable<p466x0.L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f82542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f82543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f82545d;

    public L(int r1, int r2, long r3, int r5) {
            r0 = this;
            r0.<init>()
            r0.f82542a = r1
            r0.f82543b = r2
            r0.f82544c = r5
            r0.f82545d = r3
            return
    }

    @Override // java.lang.Comparable
    public final int compareTo(p466x0.L r3) {
            r2 = this;
            x0.L r3 = (p466x0.L) r3
            long r0 = r2.f82545d
            long r2 = r3.f82545d
            int r2 = kotlin.jvm.internal.l.i(r0, r2)
            return r2
    }

    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof p466x0.L
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            x0.L r6 = (p466x0.L) r6
            int r1 = r6.f82542a
            int r3 = r5.f82542a
            if (r3 == r1) goto L13
            return r2
        L13:
            int r1 = r5.f82543b
            int r3 = r6.f82543b
            if (r1 == r3) goto L1a
            return r2
        L1a:
            int r1 = r5.f82544c
            int r3 = r6.f82544c
            if (r1 == r3) goto L21
            return r2
        L21:
            long r3 = r5.f82545d
            long r5 = r6.f82545d
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 == 0) goto L2a
            return r2
        L2a:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            int r0 = r3.f82542a
            int r0 = java.lang.Integer.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f82543b
            int r0 = I.W.a(r2, r0, r1)
            int r2 = r3.f82544c
            int r0 = I.W.a(r2, r0, r1)
            long r1 = r3.f82545d
            int r3 = java.lang.Long.hashCode(r1)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CalendarDate(year="
            r0.<init>(r1)
            int r1 = r3.f82542a
            r0.append(r1)
            java.lang.String r1 = ", month="
            r0.append(r1)
            int r1 = r3.f82543b
            r0.append(r1)
            java.lang.String r1 = ", dayOfMonth="
            r0.append(r1)
            int r1 = r3.f82544c
            r0.append(r1)
            java.lang.String r1 = ", utcTimeMillis="
            r0.append(r1)
            long r1 = r3.f82545d
            r0.append(r1)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
