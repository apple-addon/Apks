package p501yg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends yg.F.e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f85507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f85508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f85509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f85510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f85511e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f85512f;

    public i(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
            r0 = this;
            r0.<init>()
            r0.f85507a = r1
            r0.f85508b = r2
            r0.f85509c = r3
            r0.f85510d = r4
            r0.f85511e = r5
            r0.f85512f = r6
            return
    }

    @Override // yg.F.e.a
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.f85511e
            return r0
    }

    @Override // yg.F.e.a
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = r0.f85512f
            return r0
    }

    @Override // yg.F.e.a
    public final java.lang.String c() {
            r0 = this;
            java.lang.String r0 = r0.f85509c
            return r0
    }

    @Override // yg.F.e.a
    public final java.lang.String d() {
            r0 = this;
            java.lang.String r0 = r0.f85507a
            return r0
    }

    @Override // yg.F.e.a
    public final java.lang.String e() {
            r0 = this;
            java.lang.String r0 = r0.f85510d
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L4
            goto L7c
        L4:
            boolean r0 = r3 instanceof yg.F.e.a
            if (r0 == 0) goto L7e
            yg.F$e$a r3 = (yg.F.e.a) r3
            java.lang.String r0 = r3.d()
            java.lang.String r1 = r2.f85507a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7e
            java.lang.String r0 = r2.f85508b
            java.lang.String r1 = r3.g()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L7e
            java.lang.String r0 = r2.f85509c
            if (r0 != 0) goto L2d
            java.lang.String r0 = r3.c()
            if (r0 != 0) goto L7e
            goto L37
        L2d:
            java.lang.String r1 = r3.c()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L7e
        L37:
            yg.F$e$a$a r0 = r3.f()
            if (r0 != 0) goto L7e
            java.lang.String r0 = r2.f85510d
            if (r0 != 0) goto L48
            java.lang.String r0 = r3.e()
            if (r0 != 0) goto L7e
            goto L52
        L48:
            java.lang.String r1 = r3.e()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L7e
        L52:
            java.lang.String r0 = r2.f85511e
            if (r0 != 0) goto L5d
            java.lang.String r0 = r3.a()
            if (r0 != 0) goto L7e
            goto L67
        L5d:
            java.lang.String r1 = r3.a()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L7e
        L67:
            java.lang.String r2 = r2.f85512f
            if (r2 != 0) goto L72
            java.lang.String r2 = r3.b()
            if (r2 != 0) goto L7e
            goto L7c
        L72:
            java.lang.String r3 = r3.b()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L7e
        L7c:
            r2 = 1
            return r2
        L7e:
            r2 = 0
            return r2
    }

    @Override // yg.F.e.a
    public final yg.F.e.a.AbstractC0897a f() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // yg.F.e.a
    public final java.lang.String g() {
            r0 = this;
            java.lang.String r0 = r0.f85508b
            return r0
    }

    public final int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f85507a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            java.lang.String r2 = r4.f85508b
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            r2 = 0
            java.lang.String r3 = r4.f85509c
            if (r3 != 0) goto L1a
            r3 = r2
            goto L1e
        L1a:
            int r3 = r3.hashCode()
        L1e:
            r0 = r0 ^ r3
            r3 = -721379959(0xffffffffd5009d89, float:-8.838381E12)
            int r0 = r0 * r3
            java.lang.String r3 = r4.f85510d
            if (r3 != 0) goto L29
            r3 = r2
            goto L2d
        L29:
            int r3 = r3.hashCode()
        L2d:
            r0 = r0 ^ r3
            int r0 = r0 * r1
            java.lang.String r3 = r4.f85511e
            if (r3 != 0) goto L35
            r3 = r2
            goto L39
        L35:
            int r3 = r3.hashCode()
        L39:
            r0 = r0 ^ r3
            int r0 = r0 * r1
            java.lang.String r4 = r4.f85512f
            if (r4 != 0) goto L40
            goto L44
        L40:
            int r2 = r4.hashCode()
        L44:
            r4 = r0 ^ r2
            return r4
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Application{identifier="
            r0.<init>(r1)
            java.lang.String r1 = r2.f85507a
            r0.append(r1)
            java.lang.String r1 = ", version="
            r0.append(r1)
            java.lang.String r1 = r2.f85508b
            r0.append(r1)
            java.lang.String r1 = ", displayVersion="
            r0.append(r1)
            java.lang.String r1 = r2.f85509c
            r0.append(r1)
            java.lang.String r1 = ", organization=null, installationUuid="
            r0.append(r1)
            java.lang.String r1 = r2.f85510d
            r0.append(r1)
            java.lang.String r1 = ", developmentPlatform="
            r0.append(r1)
            java.lang.String r1 = r2.f85511e
            r0.append(r1)
            java.lang.String r1 = ", developmentPlatformVersion="
            r0.append(r1)
            java.lang.String r2 = r2.f85512f
            java.lang.String r1 = "}"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
