package p501yg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x extends yg.F.e.d.AbstractC0906e.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f85623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f85624b;

    public x(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f85623a = r1
            r0.f85624b = r2
            return
    }

    @Override // yg.F.e.d.AbstractC0906e.b
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.f85623a
            return r0
    }

    @Override // yg.F.e.d.AbstractC0906e.b
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = r0.f85624b
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L21
        L3:
            boolean r0 = r3 instanceof yg.F.e.d.AbstractC0906e.b
            if (r0 == 0) goto L23
            yg.F$e$d$e$b r3 = (yg.F.e.d.AbstractC0906e.b) r3
            java.lang.String r0 = r3.a()
            java.lang.String r1 = r2.f85623a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L23
            java.lang.String r2 = r2.f85624b
            java.lang.String r3 = r3.b()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L23
        L21:
            r2 = 1
            return r2
        L23:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.f85623a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            java.lang.String r2 = r2.f85624b
            int r2 = r2.hashCode()
            r2 = r2 ^ r0
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RolloutVariant{rolloutId="
            r0.<init>(r1)
            java.lang.String r1 = r2.f85623a
            r0.append(r1)
            java.lang.String r1 = ", variantId="
            r0.append(r1)
            java.lang.String r2 = r2.f85624b
            java.lang.String r1 = "}"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
