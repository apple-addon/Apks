package Ad;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j extends Ad.l {
    private static final long serialVersionUID = 1;
    public p303od.g l;

    public j() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p303od.g
    public final p303od.g A1(java.lang.Class<?> r1, Ad.m r2, p303od.g r3, p303od.g[] r4) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p303od.g
    public final p303od.g B1(p303od.g r1) {
            r0 = this;
            return r0
    }

    @Override // p303od.g
    public final p303od.g C1(p440vd.d r1) {
            r0 = this;
            return r0
    }

    @Override // p303od.g
    public final p303od.g E1() {
            r0 = this;
            return r0
    }

    @Override // p303od.g
    public final p303od.g F1(java.lang.Object r1) {
            r0 = this;
            return r0
    }

    @Override // p303od.g
    public final p303od.g G1(java.lang.Object r1) {
            r0 = this;
            return r0
    }

    @Override // p303od.g
    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            if (r1 != r0) goto L4
            r0 = 1
            return r0
        L4:
            r0 = 0
            return r0
    }

    @Override // Ad.l, p303od.g
    public final Ad.m k1() {
            r1 = this;
            od.g r0 = r1.l
            if (r0 == 0) goto L9
            Ad.m r1 = r0.k1()
            return r1
        L9:
            Ad.m r1 = r1.f436j
            return r1
    }

    @Override // p303od.g
    public final java.lang.StringBuilder m1(java.lang.StringBuilder r1) {
            r0 = this;
            od.g r0 = r0.l
            if (r0 == 0) goto L9
            java.lang.StringBuilder r0 = r0.m1(r1)
            return r0
        L9:
            java.lang.String r0 = "?"
            r1.append(r0)
            return r1
    }

    @Override // Ad.l, p303od.g
    public final p303od.g r1() {
            r1 = this;
            od.g r0 = r1.l
            if (r0 == 0) goto L9
            od.g r1 = r0.r1()
            return r1
        L9:
            od.g r1 = r1.f434g
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 40
            r0.<init>(r1)
            java.lang.String r1 = "[recursive type; "
            r0.append(r1)
            od.g r2 = r2.l
            if (r2 != 0) goto L16
            java.lang.String r2 = "UNRESOLVED"
            r0.append(r2)
            goto L1f
        L16:
            java.lang.Class<?> r2 = r2.f67370b
            java.lang.String r2 = r2.getName()
            r0.append(r2)
        L1f:
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // p303od.g
    public final boolean x1() {
            r0 = this;
            r0 = 0
            return r0
    }
}
