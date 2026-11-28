package p501yg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends yg.F.e.d.a.b.AbstractC0901d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f85577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f85578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.List<yg.F.e.d.a.b.AbstractC0901d.AbstractC0902a> f85579c;

    public r() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public r(int r1, java.lang.String r2, java.util.List r3) {
            r0 = this;
            r0.<init>()
            r0.f85577a = r2
            r0.f85578b = r1
            r0.f85579c = r3
            return
    }

    @Override // yg.F.e.d.a.b.AbstractC0901d
    public final java.util.List<yg.F.e.d.a.b.AbstractC0901d.AbstractC0902a> a() {
            r0 = this;
            java.util.List<yg.F$e$d$a$b$d$a> r0 = r0.f85579c
            return r0
    }

    @Override // yg.F.e.d.a.b.AbstractC0901d
    public final int b() {
            r0 = this;
            int r0 = r0.f85578b
            return r0
    }

    @Override // yg.F.e.d.a.b.AbstractC0901d
    public final java.lang.String c() {
            r0 = this;
            java.lang.String r0 = r0.f85577a
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L29
        L3:
            boolean r0 = r3 instanceof yg.F.e.d.a.b.AbstractC0901d
            if (r0 == 0) goto L2b
            yg.F$e$d$a$b$d r3 = (yg.F.e.d.a.b.AbstractC0901d) r3
            java.lang.String r0 = r3.c()
            java.lang.String r1 = r2.f85577a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2b
            int r0 = r2.f85578b
            int r1 = r3.b()
            if (r0 != r1) goto L2b
            java.util.List<yg.F$e$d$a$b$d$a> r2 = r2.f85579c
            java.util.List r3 = r3.a()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L2b
        L29:
            r2 = 1
            return r2
        L2b:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f85577a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            int r2 = r3.f85578b
            r0 = r0 ^ r2
            int r0 = r0 * r1
            java.util.List<yg.F$e$d$a$b$d$a> r3 = r3.f85579c
            int r3 = r3.hashCode()
            r3 = r3 ^ r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Thread{name="
            r0.<init>(r1)
            java.lang.String r1 = r2.f85577a
            r0.append(r1)
            java.lang.String r1 = ", importance="
            r0.append(r1)
            int r1 = r2.f85578b
            r0.append(r1)
            java.lang.String r1 = ", frames="
            r0.append(r1)
            java.util.List<yg.F$e$d$a$b$d$a> r2 = r2.f85579c
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
