package U5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f22155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22156b;

    public r(java.lang.String r2, int r3) {
            r1 = this;
            java.lang.String r0 = "workSpecId"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f22155a = r2
            r1.f22156b = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof U5.r
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            U5.r r5 = (U5.r) r5
            java.lang.String r1 = r5.f22155a
            java.lang.String r3 = r4.f22155a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r4 = r4.f22156b
            int r5 = r5.f22156b
            if (r4 == r5) goto L1e
            return r2
        L1e:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f22155a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            int r1 = r1.f22156b
            int r1 = java.lang.Integer.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "WorkGenerationalId(workSpecId="
            r0.<init>(r1)
            java.lang.String r1 = r2.f22155a
            r0.append(r1)
            java.lang.String r1 = ", generation="
            r0.append(r1)
            int r2 = r2.f22156b
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
