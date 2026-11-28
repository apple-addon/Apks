package p481xg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends p481xg.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f83853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f83854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f83855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f83856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f83857f;

    public b(long r1, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
            r0 = this;
            r0.<init>()
            if (r3 == 0) goto L2e
            r0.f83853b = r3
            if (r4 == 0) goto L26
            r0.f83854c = r4
            if (r5 == 0) goto L1e
            r0.f83855d = r5
            if (r6 == 0) goto L16
            r0.f83856e = r6
            r0.f83857f = r1
            return
        L16:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null variantId"
            r0.<init>(r1)
            throw r0
        L1e:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null parameterValue"
            r0.<init>(r1)
            throw r0
        L26:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null parameterKey"
            r0.<init>(r1)
            throw r0
        L2e:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null rolloutId"
            r0.<init>(r1)
            throw r0
    }

    @Override // p481xg.l
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = r0.f83854c
            return r0
    }

    @Override // p481xg.l
    public final java.lang.String c() {
            r0 = this;
            java.lang.String r0 = r0.f83855d
            return r0
    }

    @Override // p481xg.l
    public final java.lang.String d() {
            r0 = this;
            java.lang.String r0 = r0.f83853b
            return r0
    }

    @Override // p481xg.l
    public final long e() {
            r2 = this;
            long r0 = r2.f83857f
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L43
        L3:
            boolean r0 = r3 instanceof p481xg.l
            if (r0 == 0) goto L45
            xg.l r3 = (p481xg.l) r3
            java.lang.String r0 = r3.d()
            java.lang.String r1 = r2.f83853b
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L45
            java.lang.String r0 = r2.f83854c
            java.lang.String r1 = r3.b()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L45
            java.lang.String r0 = r2.f83855d
            java.lang.String r1 = r3.c()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L45
            java.lang.String r0 = r2.f83856e
            java.lang.String r1 = r3.f()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L45
            long r0 = r2.f83857f
            long r2 = r3.e()
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L45
        L43:
            r2 = 1
            return r2
        L45:
            r2 = 0
            return r2
    }

    @Override // p481xg.l
    public final java.lang.String f() {
            r0 = this;
            java.lang.String r0 = r0.f83856e
            return r0
    }

    public final int hashCode() {
            r6 = this;
            java.lang.String r0 = r6.f83853b
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            java.lang.String r2 = r6.f83854c
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            java.lang.String r2 = r6.f83855d
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            java.lang.String r2 = r6.f83856e
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            r1 = 32
            long r2 = r6.f83857f
            long r4 = r2 >>> r1
            long r1 = r4 ^ r2
            int r6 = (int) r1
            r6 = r6 ^ r0
            return r6
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RolloutAssignment{rolloutId="
            r0.<init>(r1)
            java.lang.String r1 = r3.f83853b
            r0.append(r1)
            java.lang.String r1 = ", parameterKey="
            r0.append(r1)
            java.lang.String r1 = r3.f83854c
            r0.append(r1)
            java.lang.String r1 = ", parameterValue="
            r0.append(r1)
            java.lang.String r1 = r3.f83855d
            r0.append(r1)
            java.lang.String r1 = ", variantId="
            r0.append(r1)
            java.lang.String r1 = r3.f83856e
            r0.append(r1)
            java.lang.String r1 = ", templateVersion="
            r0.append(r1)
            long r1 = r3.f83857f
            java.lang.String r3 = "}"
            java.lang.String r3 = F9.k.b(r1, r3, r0)
            return r3
    }
}
