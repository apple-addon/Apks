package p501yg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends yg.F.e.d.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<yg.F.e.d.AbstractC0906e> f85625a;

    public y() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public y(java.util.List r1) {
            r0 = this;
            r0.<init>()
            r0.f85625a = r1
            return
    }

    @Override // yg.F.e.d.f
    public final java.util.List<yg.F.e.d.AbstractC0906e> a() {
            r0 = this;
            java.util.List<yg.F$e$d$e> r0 = r0.f85625a
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r2 != r1) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof yg.F.e.d.f
            if (r0 == 0) goto L15
            yg.F$e$d$f r2 = (yg.F.e.d.f) r2
            java.util.List<yg.F$e$d$e> r1 = r1.f85625a
            java.util.List r2 = r2.a()
            boolean r1 = r1.equals(r2)
            return r1
        L15:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r1 = this;
            java.util.List<yg.F$e$d$e> r1 = r1.f85625a
            int r1 = r1.hashCode()
            r0 = 1000003(0xf4243, float:1.401303E-39)
            r1 = r1 ^ r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RolloutsState{rolloutAssignments="
            r0.<init>(r1)
            java.util.List<yg.F$e$d$e> r2 = r2.f85625a
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
