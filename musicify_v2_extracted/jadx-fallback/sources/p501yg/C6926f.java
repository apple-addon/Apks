package p501yg;

/* JADX INFO: renamed from: yg.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6926f extends yg.F.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<yg.F.d.a> f85480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f85481b;

    public C6926f() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public C6926f(java.util.List r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f85480a = r1
            r0.f85481b = r2
            return
    }

    @Override // yg.F.d
    public final java.util.List<yg.F.d.a> a() {
            r0 = this;
            java.util.List<yg.F$d$a> r0 = r0.f85480a
            return r0
    }

    @Override // yg.F.d
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = r0.f85481b
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L2a
        L3:
            boolean r0 = r3 instanceof yg.F.d
            if (r0 == 0) goto L2c
            yg.F$d r3 = (yg.F.d) r3
            java.util.List r0 = r3.a()
            java.util.List<yg.F$d$a> r1 = r2.f85480a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2c
            java.lang.String r2 = r2.f85481b
            if (r2 != 0) goto L20
            java.lang.String r2 = r3.b()
            if (r2 != 0) goto L2c
            goto L2a
        L20:
            java.lang.String r3 = r3.b()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L2c
        L2a:
            r2 = 1
            return r2
        L2c:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r2 = this;
            java.util.List<yg.F$d$a> r0 = r2.f85480a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            java.lang.String r2 = r2.f85481b
            if (r2 != 0) goto L11
            r2 = 0
            goto L15
        L11:
            int r2 = r2.hashCode()
        L15:
            r2 = r2 ^ r0
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FilesPayload{files="
            r0.<init>(r1)
            java.util.List<yg.F$d$a> r1 = r2.f85480a
            r0.append(r1)
            java.lang.String r1 = ", orgId="
            r0.append(r1)
            java.lang.String r2 = r2.f85481b
            java.lang.String r1 = "}"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
