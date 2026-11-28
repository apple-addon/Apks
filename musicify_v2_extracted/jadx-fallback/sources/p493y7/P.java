package p493y7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f84938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f84939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f84940c;

    public P(boolean r1, boolean r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f84938a = r1
            r0.f84939b = r2
            r0.f84940c = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p493y7.P
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            y7.P r5 = (p493y7.P) r5
            boolean r1 = r5.f84938a
            boolean r3 = r4.f84938a
            if (r3 == r1) goto L13
            return r2
        L13:
            boolean r1 = r4.f84939b
            boolean r3 = r5.f84939b
            if (r1 == r3) goto L1a
            return r2
        L1a:
            boolean r4 = r4.f84940c
            boolean r5 = r5.f84940c
            if (r4 == r5) goto L21
            return r2
        L21:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            boolean r0 = r3.f84938a
            int r0 = java.lang.Boolean.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f84939b
            int r0 = F9.j.b(r0, r1, r2)
            boolean r3 = r3.f84940c
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TrackRowCapabilities(isDimmed="
            r0.<init>(r1)
            boolean r1 = r2.f84938a
            r0.append(r1)
            java.lang.String r1 = ", isSwipeEnabled="
            r0.append(r1)
            boolean r1 = r2.f84939b
            r0.append(r1)
            java.lang.String r1 = ", isTapEnabled="
            r0.append(r1)
            boolean r2 = r2.f84940c
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }
}
