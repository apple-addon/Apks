package Q5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f15671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f15672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f15673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f15674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f15675e;

    public f(boolean r1, boolean r2, boolean r3, boolean r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.f15671a = r1
            r0.f15672b = r2
            r0.f15673c = r3
            r0.f15674d = r4
            r0.f15675e = r5
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Q5.f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Q5.f r5 = (Q5.f) r5
            boolean r1 = r5.f15671a
            boolean r3 = r4.f15671a
            if (r3 == r1) goto L13
            return r2
        L13:
            boolean r1 = r4.f15672b
            boolean r3 = r5.f15672b
            if (r1 == r3) goto L1a
            return r2
        L1a:
            boolean r1 = r4.f15673c
            boolean r3 = r5.f15673c
            if (r1 == r3) goto L21
            return r2
        L21:
            boolean r1 = r4.f15674d
            boolean r3 = r5.f15674d
            if (r1 == r3) goto L28
            return r2
        L28:
            boolean r4 = r4.f15675e
            boolean r5 = r5.f15675e
            if (r4 == r5) goto L2f
            return r2
        L2f:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            boolean r0 = r3.f15671a
            int r0 = java.lang.Boolean.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f15672b
            int r0 = F9.j.b(r0, r1, r2)
            boolean r2 = r3.f15673c
            int r0 = F9.j.b(r0, r1, r2)
            boolean r2 = r3.f15674d
            int r0 = F9.j.b(r0, r1, r2)
            boolean r3 = r3.f15675e
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "NetworkState(isConnected="
            r0.<init>(r1)
            boolean r1 = r2.f15671a
            r0.append(r1)
            java.lang.String r1 = ", isValidated="
            r0.append(r1)
            boolean r1 = r2.f15672b
            r0.append(r1)
            java.lang.String r1 = ", isMetered="
            r0.append(r1)
            boolean r1 = r2.f15673c
            r0.append(r1)
            java.lang.String r1 = ", isNotRoaming="
            r0.append(r1)
            boolean r1 = r2.f15674d
            r0.append(r1)
            java.lang.String r1 = ", isBlocked="
            r0.append(r1)
            boolean r2 = r2.f15675e
            r1 = 41
            java.lang.String r2 = I8.a.a(r0, r2, r1)
            return r2
    }
}
