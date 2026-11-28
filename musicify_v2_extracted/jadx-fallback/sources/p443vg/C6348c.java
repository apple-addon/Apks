package p443vg;

/* JADX INFO: renamed from: vg.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6348c extends p443vg.L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f77805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f77806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f77807c;

    public C6348c(java.lang.String r1, java.lang.String r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            if (r1 == 0) goto Lc
            r0.f77805a = r1
            r0.f77806b = r2
            r0.f77807c = r3
            return
        Lc:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null crashlyticsInstallId"
            r0.<init>(r1)
            throw r0
    }

    @Override // p443vg.L
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.f77805a
            return r0
    }

    @Override // p443vg.L
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = r0.f77807c
            return r0
    }

    @Override // p443vg.L
    public final java.lang.String c() {
            r0 = this;
            java.lang.String r0 = r0.f77806b
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L3f
        L3:
            boolean r0 = r3 instanceof p443vg.L
            if (r0 == 0) goto L41
            vg.L r3 = (p443vg.L) r3
            java.lang.String r0 = r3.a()
            java.lang.String r1 = r2.f77805a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L41
            java.lang.String r0 = r2.f77806b
            if (r0 != 0) goto L20
            java.lang.String r0 = r3.c()
            if (r0 != 0) goto L41
            goto L2a
        L20:
            java.lang.String r1 = r3.c()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L41
        L2a:
            java.lang.String r2 = r2.f77807c
            if (r2 != 0) goto L35
            java.lang.String r2 = r3.b()
            if (r2 != 0) goto L41
            goto L3f
        L35:
            java.lang.String r3 = r3.b()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L41
        L3f:
            r2 = 1
            return r2
        L41:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f77805a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            r2 = 0
            java.lang.String r3 = r4.f77806b
            if (r3 != 0) goto L12
            r3 = r2
            goto L16
        L12:
            int r3 = r3.hashCode()
        L16:
            r0 = r0 ^ r3
            int r0 = r0 * r1
            java.lang.String r4 = r4.f77807c
            if (r4 != 0) goto L1d
            goto L21
        L1d:
            int r2 = r4.hashCode()
        L21:
            r4 = r0 ^ r2
            return r4
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "InstallIds{crashlyticsInstallId="
            r0.<init>(r1)
            java.lang.String r1 = r2.f77805a
            r0.append(r1)
            java.lang.String r1 = ", firebaseInstallationId="
            r0.append(r1)
            java.lang.String r1 = r2.f77806b
            r0.append(r1)
            java.lang.String r1 = ", firebaseAuthenticationToken="
            r0.append(r1)
            java.lang.String r2 = r2.f77807c
            java.lang.String r1 = "}"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
