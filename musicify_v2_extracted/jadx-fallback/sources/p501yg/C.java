package p501yg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C extends yg.G.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f85269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f85270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f85271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f85272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f85273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p385sg.d f85274f;

    public C(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, int r5, p385sg.d r6) {
            r0 = this;
            r0.<init>()
            if (r1 == 0) goto L30
            r0.f85269a = r1
            if (r2 == 0) goto L28
            r0.f85270b = r2
            if (r3 == 0) goto L20
            r0.f85271c = r3
            if (r4 == 0) goto L18
            r0.f85272d = r4
            r0.f85273e = r5
            r0.f85274f = r6
            return
        L18:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null installUuid"
            r0.<init>(r1)
            throw r0
        L20:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null versionName"
            r0.<init>(r1)
            throw r0
        L28:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null versionCode"
            r0.<init>(r1)
            throw r0
        L30:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null appIdentifier"
            r0.<init>(r1)
            throw r0
    }

    @Override // yg.G.a
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.f85269a
            return r0
    }

    @Override // yg.G.a
    public final int b() {
            r0 = this;
            int r0 = r0.f85273e
            return r0
    }

    @Override // yg.G.a
    public final p385sg.d c() {
            r0 = this;
            sg.d r0 = r0.f85274f
            return r0
    }

    @Override // yg.G.a
    public final java.lang.String d() {
            r0 = this;
            java.lang.String r0 = r0.f85272d
            return r0
    }

    @Override // yg.G.a
    public final java.lang.String e() {
            r0 = this;
            java.lang.String r0 = r0.f85270b
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L4d
        L3:
            boolean r0 = r3 instanceof yg.G.a
            if (r0 == 0) goto L4f
            yg.G$a r3 = (yg.G.a) r3
            java.lang.String r0 = r3.a()
            java.lang.String r1 = r2.f85269a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L4f
            java.lang.String r0 = r2.f85270b
            java.lang.String r1 = r3.e()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L4f
            java.lang.String r0 = r2.f85271c
            java.lang.String r1 = r3.f()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L4f
            java.lang.String r0 = r2.f85272d
            java.lang.String r1 = r3.d()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L4f
            int r0 = r2.f85273e
            int r1 = r3.b()
            if (r0 != r1) goto L4f
            sg.d r2 = r2.f85274f
            sg.d r3 = r3.c()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L4f
        L4d:
            r2 = 1
            return r2
        L4f:
            r2 = 0
            return r2
    }

    @Override // yg.G.a
    public final java.lang.String f() {
            r0 = this;
            java.lang.String r0 = r0.f85271c
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f85269a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            java.lang.String r2 = r3.f85270b
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            java.lang.String r2 = r3.f85271c
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            java.lang.String r2 = r3.f85272d
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            int r2 = r3.f85273e
            r0 = r0 ^ r2
            int r0 = r0 * r1
            sg.d r3 = r3.f85274f
            int r3 = r3.hashCode()
            r3 = r3 ^ r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AppData{appIdentifier="
            r0.<init>(r1)
            java.lang.String r1 = r2.f85269a
            r0.append(r1)
            java.lang.String r1 = ", versionCode="
            r0.append(r1)
            java.lang.String r1 = r2.f85270b
            r0.append(r1)
            java.lang.String r1 = ", versionName="
            r0.append(r1)
            java.lang.String r1 = r2.f85271c
            r0.append(r1)
            java.lang.String r1 = ", installUuid="
            r0.append(r1)
            java.lang.String r1 = r2.f85272d
            r0.append(r1)
            java.lang.String r1 = ", deliveryMechanism="
            r0.append(r1)
            int r1 = r2.f85273e
            r0.append(r1)
            java.lang.String r1 = ", developmentPlatformProvider="
            r0.append(r1)
            sg.d r2 = r2.f85274f
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
