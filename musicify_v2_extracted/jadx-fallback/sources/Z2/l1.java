package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z2.E0 f27811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z2.E0 f27812b;

    public l1(Z2.E0 r1, Z2.E0 r2) {
            r0 = this;
            r0.<init>()
            r0.f27811a = r1
            r0.f27812b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Z2.l1
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Z2.l1 r5 = (Z2.l1) r5
            Z2.E0 r1 = r5.f27811a
            Z2.E0 r3 = r4.f27811a
            if (r3 == r1) goto L13
            return r2
        L13:
            Z2.E0 r4 = r4.f27812b
            Z2.E0 r5 = r5.f27812b
            if (r4 == r5) goto L1a
            return r2
        L1a:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            Z2.E0 r0 = r1.f27811a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            Z2.E0 r1 = r1.f27812b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SizeSelector(width="
            r0.<init>(r1)
            Z2.E0 r1 = r2.f27811a
            r0.append(r1)
            java.lang.String r1 = ", height="
            r0.append(r1)
            Z2.E0 r2 = r2.f27812b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
