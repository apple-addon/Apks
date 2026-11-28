package Q9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15771c;

    public n(int r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f15769a = r1
            r0.f15770b = r2
            r0.f15771c = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Q9.n
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Q9.n r5 = (Q9.n) r5
            int r1 = r5.f15769a
            int r3 = r4.f15769a
            if (r3 == r1) goto L13
            return r2
        L13:
            int r1 = r4.f15770b
            int r3 = r5.f15770b
            if (r1 == r3) goto L1a
            return r2
        L1a:
            int r4 = r4.f15771c
            int r5 = r5.f15771c
            if (r4 == r5) goto L21
            return r2
        L21:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            int r0 = r3.f15769a
            int r0 = java.lang.Integer.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f15770b
            int r0 = I.W.a(r2, r0, r1)
            int r3 = r3.f15771c
            int r3 = java.lang.Integer.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "WhatsNewFeature(imageRes="
            r0.<init>(r1)
            int r1 = r2.f15769a
            r0.append(r1)
            java.lang.String r1 = ", titleRes="
            r0.append(r1)
            int r1 = r2.f15770b
            r0.append(r1)
            java.lang.String r1 = ", messageRes="
            r0.append(r1)
            int r2 = r2.f15771c
            java.lang.String r1 = ")"
            java.lang.String r2 = G8.m.b(r2, r1, r0)
            return r2
    }
}
