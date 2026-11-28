package S8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f19184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19185b;

    public f(long r1, int r3) {
            r0 = this;
            r0.<init>()
            r0.f19184a = r1
            r0.f19185b = r3
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof S8.f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            S8.f r8 = (S8.f) r8
            long r3 = r8.f19184a
            long r5 = r7.f19184a
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 == 0) goto L15
            return r2
        L15:
            int r7 = r7.f19185b
            int r8 = r8.f19185b
            if (r7 == r8) goto L1c
            return r2
        L1c:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            long r0 = r2.f19184a
            int r0 = java.lang.Long.hashCode(r0)
            int r0 = r0 * 31
            int r2 = r2.f19185b
            int r2 = java.lang.Integer.hashCode(r2)
            int r2 = r2 + r0
            return r2
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SubscriptionInfo(account="
            r0.<init>(r1)
            long r1 = r3.f19184a
            r0.append(r1)
            java.lang.String r1 = ", state="
            r0.append(r1)
            int r3 = r3.f19185b
            r0.append(r3)
            java.lang.String r3 = ")"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
