package Z2;

/* JADX INFO: renamed from: Z2.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2789y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z2.G0 f27927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27929c;

    public C2789y(Z2.G0 r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f27927a = r1
            r0.f27928b = r2
            r0.f27929c = r3
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L1d
        L3:
            boolean r0 = r3 instanceof Z2.C2789y
            if (r0 != 0) goto L8
            goto L1f
        L8:
            Z2.y r3 = (Z2.C2789y) r3
            Z2.G0 r0 = r3.f27927a
            Z2.G0 r1 = r2.f27927a
            if (r1 == r0) goto L11
            goto L1f
        L11:
            int r0 = r2.f27928b
            int r1 = r3.f27928b
            if (r0 != r1) goto L1f
            int r2 = r2.f27929c
            int r3 = r3.f27929c
            if (r2 != r3) goto L1f
        L1d:
            r2 = 1
            return r2
        L1f:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            Z2.G0 r0 = r3.f27927a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f27928b
            int r0 = I.W.a(r2, r0, r1)
            int r3 = r3.f27929c
            int r3 = java.lang.Integer.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BoxChildSelector(type="
            r0.<init>(r1)
            Z2.G0 r1 = r2.f27927a
            r0.append(r1)
            java.lang.String r1 = ", horizontalAlignment="
            r0.append(r1)
            int r1 = r2.f27928b
            java.lang.String r1 = p135g3.C4987a.C0691a.b(r1)
            r0.append(r1)
            java.lang.String r1 = ", verticalAlignment="
            r0.append(r1)
            int r2 = r2.f27929c
            java.lang.String r2 = p135g3.C4987a.b.b(r2)
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
