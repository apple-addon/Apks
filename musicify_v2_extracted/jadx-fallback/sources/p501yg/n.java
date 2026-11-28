package p501yg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends yg.F.e.d.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<yg.F.e.d.a.b.AbstractC0901d> f85560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p501yg.p f85561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final yg.F.a f85562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p501yg.q f85563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.List<yg.F.e.d.a.b.AbstractC0899a> f85564e;

    public n() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public n(java.util.List r1, p501yg.p r2, yg.F.a r3, p501yg.q r4, java.util.List r5) {
            r0 = this;
            r0.<init>()
            r0.f85560a = r1
            r0.f85561b = r2
            r0.f85562c = r3
            r0.f85563d = r4
            r0.f85564e = r5
            return
    }

    @Override // yg.F.e.d.a.b
    public final yg.F.a a() {
            r0 = this;
            yg.F$a r0 = r0.f85562c
            return r0
    }

    @Override // yg.F.e.d.a.b
    public final java.util.List<yg.F.e.d.a.b.AbstractC0899a> b() {
            r0 = this;
            java.util.List<yg.F$e$d$a$b$a> r0 = r0.f85564e
            return r0
    }

    @Override // yg.F.e.d.a.b
    public final yg.F.e.d.a.b.AbstractC0900b c() {
            r0 = this;
            yg.p r0 = r0.f85561b
            return r0
    }

    @Override // yg.F.e.d.a.b
    public final yg.F.e.d.a.b.c d() {
            r0 = this;
            yg.q r0 = r0.f85563d
            return r0
    }

    @Override // yg.F.e.d.a.b
    public final java.util.List<yg.F.e.d.a.b.AbstractC0901d> e() {
            r0 = this;
            java.util.List<yg.F$e$d$a$b$d> r0 = r0.f85560a
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L60
        L3:
            boolean r0 = r3 instanceof yg.F.e.d.a.b
            if (r0 == 0) goto L62
            yg.F$e$d$a$b r3 = (yg.F.e.d.a.b) r3
            java.util.List<yg.F$e$d$a$b$d> r0 = r2.f85560a
            if (r0 != 0) goto L14
            java.util.List r0 = r3.e()
            if (r0 != 0) goto L62
            goto L1e
        L14:
            java.util.List r1 = r3.e()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L62
        L1e:
            yg.p r0 = r2.f85561b
            if (r0 != 0) goto L29
            yg.F$e$d$a$b$b r0 = r3.c()
            if (r0 != 0) goto L62
            goto L33
        L29:
            yg.F$e$d$a$b$b r1 = r3.c()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L62
        L33:
            yg.F$a r0 = r2.f85562c
            if (r0 != 0) goto L3e
            yg.F$a r0 = r3.a()
            if (r0 != 0) goto L62
            goto L48
        L3e:
            yg.F$a r1 = r3.a()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L62
        L48:
            yg.F$e$d$a$b$c r0 = r3.d()
            yg.q r1 = r2.f85563d
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L62
            java.util.List<yg.F$e$d$a$b$a> r2 = r2.f85564e
            java.util.List r3 = r3.b()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L62
        L60:
            r2 = 1
            return r2
        L62:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r4 = this;
            r0 = 0
            java.util.List<yg.F$e$d$a$b$d> r1 = r4.f85560a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            r2 = 1000003(0xf4243, float:1.401303E-39)
            r1 = r1 ^ r2
            int r1 = r1 * r2
            yg.p r3 = r4.f85561b
            if (r3 != 0) goto L16
            r3 = r0
            goto L1a
        L16:
            int r3 = r3.hashCode()
        L1a:
            r1 = r1 ^ r3
            int r1 = r1 * r2
            yg.F$a r3 = r4.f85562c
            if (r3 != 0) goto L21
            goto L25
        L21:
            int r0 = r3.hashCode()
        L25:
            r0 = r0 ^ r1
            int r0 = r0 * r2
            yg.q r1 = r4.f85563d
            int r1 = r1.hashCode()
            r0 = r0 ^ r1
            int r0 = r0 * r2
            java.util.List<yg.F$e$d$a$b$a> r4 = r4.f85564e
            int r4 = r4.hashCode()
            r4 = r4 ^ r0
            return r4
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Execution{threads="
            r0.<init>(r1)
            java.util.List<yg.F$e$d$a$b$d> r1 = r2.f85560a
            r0.append(r1)
            java.lang.String r1 = ", exception="
            r0.append(r1)
            yg.p r1 = r2.f85561b
            r0.append(r1)
            java.lang.String r1 = ", appExitInfo="
            r0.append(r1)
            yg.F$a r1 = r2.f85562c
            r0.append(r1)
            java.lang.String r1 = ", signal="
            r0.append(r1)
            yg.q r1 = r2.f85563d
            r0.append(r1)
            java.lang.String r1 = ", binaries="
            r0.append(r1)
            java.util.List<yg.F$e$d$a$b$a> r2 = r2.f85564e
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
