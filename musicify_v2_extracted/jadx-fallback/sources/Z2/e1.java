package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z2.G0 f27750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f27751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f27752c;

    public e1(Z2.G0 r1, boolean r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f27750a = r1
            r0.f27751b = r2
            r0.f27752c = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Z2.e1
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Z2.e1 r5 = (Z2.e1) r5
            Z2.G0 r1 = r5.f27750a
            Z2.G0 r3 = r4.f27750a
            if (r3 == r1) goto L13
            return r2
        L13:
            boolean r1 = r4.f27751b
            boolean r3 = r5.f27751b
            if (r1 == r3) goto L1a
            return r2
        L1a:
            boolean r4 = r4.f27752c
            boolean r5 = r5.f27752c
            if (r4 == r5) goto L21
            return r2
        L21:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            Z2.G0 r0 = r3.f27750a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f27751b
            int r0 = F9.j.b(r0, r1, r2)
            boolean r3 = r3.f27752c
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RowColumnChildSelector(type="
            r0.<init>(r1)
            Z2.G0 r1 = r2.f27750a
            r0.append(r1)
            java.lang.String r1 = ", expandWidth="
            r0.append(r1)
            boolean r1 = r2.f27751b
            r0.append(r1)
            java.lang.String r1 = ", expandHeight="
            r0.append(r1)
            boolean r2 = r2.f27752c
            r1 = 41
            java.lang.String r2 = I8.a.a(r0, r2, r1)
            return r2
    }
}
