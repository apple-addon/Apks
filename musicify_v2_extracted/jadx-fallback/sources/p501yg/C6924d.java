package p501yg;

/* JADX INFO: renamed from: yg.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6924d extends yg.F.a.AbstractC0896a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f85475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f85476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f85477c;

    public C6924d(java.lang.String r1, java.lang.String r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f85475a = r1
            r0.f85476b = r2
            r0.f85477c = r3
            return
    }

    @Override // yg.F.a.AbstractC0896a
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.f85475a
            return r0
    }

    @Override // yg.F.a.AbstractC0896a
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = r0.f85477c
            return r0
    }

    @Override // yg.F.a.AbstractC0896a
    public final java.lang.String c() {
            r0 = this;
            java.lang.String r0 = r0.f85476b
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L2d
        L3:
            boolean r0 = r3 instanceof yg.F.a.AbstractC0896a
            if (r0 == 0) goto L2f
            yg.F$a$a r3 = (yg.F.a.AbstractC0896a) r3
            java.lang.String r0 = r3.a()
            java.lang.String r1 = r2.f85475a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2f
            java.lang.String r0 = r2.f85476b
            java.lang.String r1 = r3.c()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L2f
            java.lang.String r2 = r2.f85477c
            java.lang.String r3 = r3.b()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L2f
        L2d:
            r2 = 1
            return r2
        L2f:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f85475a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            java.lang.String r2 = r3.f85476b
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            java.lang.String r3 = r3.f85477c
            int r3 = r3.hashCode()
            r3 = r3 ^ r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BuildIdMappingForArch{arch="
            r0.<init>(r1)
            java.lang.String r1 = r2.f85475a
            r0.append(r1)
            java.lang.String r1 = ", libraryName="
            r0.append(r1)
            java.lang.String r1 = r2.f85476b
            r0.append(r1)
            java.lang.String r1 = ", buildId="
            r0.append(r1)
            java.lang.String r2 = r2.f85477c
            java.lang.String r1 = "}"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
