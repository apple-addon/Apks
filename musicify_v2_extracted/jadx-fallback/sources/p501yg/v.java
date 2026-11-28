package p501yg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends yg.F.e.d.AbstractC0905d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f85613a;

    public v(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f85613a = r1
            return
    }

    @Override // yg.F.e.d.AbstractC0905d
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.f85613a
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r2 != r1) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof yg.F.e.d.AbstractC0905d
            if (r0 == 0) goto L15
            yg.F$e$d$d r2 = (yg.F.e.d.AbstractC0905d) r2
            java.lang.String r1 = r1.f85613a
            java.lang.String r2 = r2.a()
            boolean r1 = r1.equals(r2)
            return r1
        L15:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r1 = r1.f85613a
            int r1 = r1.hashCode()
            r0 = 1000003(0xf4243, float:1.401303E-39)
            r1 = r1 ^ r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Log{content="
            r0.<init>(r1)
            java.lang.String r2 = r2.f85613a
            java.lang.String r1 = "}"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
