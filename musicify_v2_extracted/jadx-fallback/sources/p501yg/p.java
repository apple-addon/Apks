package p501yg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends yg.F.e.d.a.b.AbstractC0900b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f85569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f85570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.List<yg.F.e.d.a.b.AbstractC0901d.AbstractC0902a> f85571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final yg.F.e.d.a.b.AbstractC0900b f85572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f85573e;

    public p() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public p(java.lang.String r1, java.lang.String r2, java.util.List r3, yg.F.e.d.a.b.AbstractC0900b r4, int r5) {
            r0 = this;
            r0.<init>()
            r0.f85569a = r1
            r0.f85570b = r2
            r0.f85571c = r3
            r0.f85572d = r4
            r0.f85573e = r5
            return
    }

    @Override // yg.F.e.d.a.b.AbstractC0900b
    public final yg.F.e.d.a.b.AbstractC0900b a() {
            r0 = this;
            yg.F$e$d$a$b$b r0 = r0.f85572d
            return r0
    }

    @Override // yg.F.e.d.a.b.AbstractC0900b
    public final java.util.List<yg.F.e.d.a.b.AbstractC0901d.AbstractC0902a> b() {
            r0 = this;
            java.util.List<yg.F$e$d$a$b$d$a> r0 = r0.f85571c
            return r0
    }

    @Override // yg.F.e.d.a.b.AbstractC0900b
    public final int c() {
            r0 = this;
            int r0 = r0.f85573e
            return r0
    }

    @Override // yg.F.e.d.a.b.AbstractC0900b
    public final java.lang.String d() {
            r0 = this;
            java.lang.String r0 = r0.f85570b
            return r0
    }

    @Override // yg.F.e.d.a.b.AbstractC0900b
    public final java.lang.String e() {
            r0 = this;
            java.lang.String r0 = r0.f85569a
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L53
        L3:
            boolean r0 = r3 instanceof yg.F.e.d.a.b.AbstractC0900b
            if (r0 == 0) goto L55
            yg.F$e$d$a$b$b r3 = (yg.F.e.d.a.b.AbstractC0900b) r3
            java.lang.String r0 = r3.e()
            java.lang.String r1 = r2.f85569a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L55
            java.lang.String r0 = r2.f85570b
            if (r0 != 0) goto L20
            java.lang.String r0 = r3.d()
            if (r0 != 0) goto L55
            goto L2a
        L20:
            java.lang.String r1 = r3.d()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L55
        L2a:
            java.util.List<yg.F$e$d$a$b$d$a> r0 = r2.f85571c
            java.util.List r1 = r3.b()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L55
            yg.F$e$d$a$b$b r0 = r2.f85572d
            if (r0 != 0) goto L41
            yg.F$e$d$a$b$b r0 = r3.a()
            if (r0 != 0) goto L55
            goto L4b
        L41:
            yg.F$e$d$a$b$b r1 = r3.a()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L55
        L4b:
            int r2 = r2.f85573e
            int r3 = r3.c()
            if (r2 != r3) goto L55
        L53:
            r2 = 1
            return r2
        L55:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f85569a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            r2 = 0
            java.lang.String r3 = r4.f85570b
            if (r3 != 0) goto L12
            r3 = r2
            goto L16
        L12:
            int r3 = r3.hashCode()
        L16:
            r0 = r0 ^ r3
            int r0 = r0 * r1
            java.util.List<yg.F$e$d$a$b$d$a> r3 = r4.f85571c
            int r3 = r3.hashCode()
            r0 = r0 ^ r3
            int r0 = r0 * r1
            yg.F$e$d$a$b$b r3 = r4.f85572d
            if (r3 != 0) goto L25
            goto L29
        L25:
            int r2 = r3.hashCode()
        L29:
            r0 = r0 ^ r2
            int r0 = r0 * r1
            int r4 = r4.f85573e
            r4 = r4 ^ r0
            return r4
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Exception{type="
            r0.<init>(r1)
            java.lang.String r1 = r2.f85569a
            r0.append(r1)
            java.lang.String r1 = ", reason="
            r0.append(r1)
            java.lang.String r1 = r2.f85570b
            r0.append(r1)
            java.lang.String r1 = ", frames="
            r0.append(r1)
            java.util.List<yg.F$e$d$a$b$d$a> r1 = r2.f85571c
            r0.append(r1)
            java.lang.String r1 = ", causedBy="
            r0.append(r1)
            yg.F$e$d$a$b$b r1 = r2.f85572d
            r0.append(r1)
            java.lang.String r1 = ", overflowCount="
            r0.append(r1)
            int r2 = r2.f85573e
            java.lang.String r1 = "}"
            java.lang.String r2 = G8.m.b(r2, r1, r0)
            return r2
    }
}
