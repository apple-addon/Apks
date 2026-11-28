package Kf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s extends Kf.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Integer f11004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Integer f11005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Integer f11006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.Date f11007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.Integer f11008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f11009f;

    public /* synthetic */ s(java.lang.Integer r1, java.lang.Integer r2, java.lang.Integer r3, java.util.Date r4, java.lang.Integer r5, java.lang.String r6) {
            r0 = this;
            r0.<init>()
            r0.f11004a = r1
            r0.f11005b = r2
            r0.f11006c = r3
            r0.f11007d = r4
            r0.f11008e = r5
            r0.f11009f = r6
            return
    }

    @Override // Kf.g
    public final java.lang.Integer a() {
            r0 = this;
            java.lang.Integer r0 = r0.f11005b
            return r0
    }

    @Override // Kf.g
    public final java.lang.Integer b() {
            r0 = this;
            java.lang.Integer r0 = r0.f11004a
            return r0
    }

    @Override // Kf.g
    public final java.lang.Integer c() {
            r0 = this;
            java.lang.Integer r0 = r0.f11006c
            return r0
    }

    @Override // Kf.g
    public final java.lang.String d() {
            r0 = this;
            java.lang.String r0 = r0.f11009f
            return r0
    }

    @Override // Kf.g
    public final java.util.Date e() {
            r0 = this;
            java.util.Date r0 = r0.f11007d
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L4
            goto L89
        L4:
            boolean r0 = r3 instanceof Kf.g
            if (r0 == 0) goto L8b
            Kf.g r3 = (Kf.g) r3
            java.lang.Integer r0 = r2.f11004a
            if (r0 != 0) goto L15
            java.lang.Integer r0 = r3.b()
            if (r0 != 0) goto L8b
            goto L1f
        L15:
            java.lang.Integer r1 = r3.b()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L8b
        L1f:
            java.lang.Integer r0 = r2.f11005b
            if (r0 != 0) goto L2a
            java.lang.Integer r0 = r3.a()
            if (r0 != 0) goto L8b
            goto L34
        L2a:
            java.lang.Integer r1 = r3.a()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L8b
        L34:
            java.lang.Integer r0 = r2.f11006c
            if (r0 != 0) goto L3f
            java.lang.Integer r0 = r3.c()
            if (r0 != 0) goto L8b
            goto L49
        L3f:
            java.lang.Integer r1 = r3.c()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L8b
        L49:
            java.util.Date r0 = r2.f11007d
            if (r0 != 0) goto L54
            java.util.Date r0 = r3.e()
            if (r0 != 0) goto L8b
            goto L5e
        L54:
            java.util.Date r1 = r3.e()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L8b
        L5e:
            java.lang.Integer r0 = r2.f11008e
            if (r0 != 0) goto L69
            java.lang.Integer r0 = r3.f()
            if (r0 != 0) goto L8b
            goto L73
        L69:
            java.lang.Integer r1 = r3.f()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L8b
        L73:
            java.lang.String r2 = r2.f11009f
            if (r2 != 0) goto L7e
            java.lang.String r2 = r3.d()
            if (r2 != 0) goto L8b
            goto L89
        L7e:
            java.lang.String r3 = r3.d()
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L89
            goto L8b
        L89:
            r2 = 1
            return r2
        L8b:
            r2 = 0
            return r2
    }

    @Override // Kf.g
    public final java.lang.Integer f() {
            r0 = this;
            java.lang.Integer r0 = r0.f11008e
            return r0
    }

    public final int hashCode() {
            r5 = this;
            r0 = 0
            java.lang.Integer r1 = r5.f11004a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            java.lang.Integer r2 = r5.f11005b
            if (r2 != 0) goto L11
            r2 = r0
            goto L15
        L11:
            int r2 = r2.hashCode()
        L15:
            r3 = 1000003(0xf4243, float:1.401303E-39)
            r1 = r1 ^ r3
            java.lang.Integer r4 = r5.f11006c
            if (r4 != 0) goto L1f
            r4 = r0
            goto L23
        L1f:
            int r4 = r4.hashCode()
        L23:
            int r1 = r1 * r3
            r1 = r1 ^ r2
            int r1 = r1 * r3
            r1 = r1 ^ r4
            int r1 = r1 * r3
            java.util.Date r2 = r5.f11007d
            if (r2 != 0) goto L2e
            r2 = r0
            goto L32
        L2e:
            int r2 = r2.hashCode()
        L32:
            r1 = r1 ^ r2
            int r1 = r1 * r3
            java.lang.Integer r2 = r5.f11008e
            if (r2 != 0) goto L3a
            r2 = r0
            goto L3e
        L3a:
            int r2 = r2.hashCode()
        L3e:
            r1 = r1 ^ r2
            int r1 = r1 * r3
            java.lang.String r5 = r5.f11009f
            if (r5 != 0) goto L45
            goto L49
        L45:
            int r0 = r5.hashCode()
        L49:
            r5 = r1 ^ r0
            return r5
    }

    public final java.lang.String toString() {
            r3 = this;
            java.util.Date r0 = r3.f11007d
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "AgeSignalsResult{ageRangeSource="
            r1.<init>(r2)
            java.lang.Integer r2 = r3.f11004a
            r1.append(r2)
            java.lang.String r2 = ", ageLower="
            r1.append(r2)
            java.lang.Integer r2 = r3.f11005b
            r1.append(r2)
            java.lang.String r2 = ", ageUpper="
            r1.append(r2)
            java.lang.Integer r2 = r3.f11006c
            r1.append(r2)
            java.lang.String r2 = ", significantChangeApprovalDate="
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = ", significantChangeStatus="
            r1.append(r0)
            java.lang.Integer r0 = r3.f11008e
            r1.append(r0)
            java.lang.String r0 = ", installId="
            r1.append(r0)
            java.lang.String r3 = r3.f11009f
            java.lang.String r0 = "}"
            java.lang.String r3 = J3.B.a(r1, r3, r0)
            return r3
    }
}
