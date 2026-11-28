package p443vg;

/* JADX INFO: renamed from: vg.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6347b extends p443vg.C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p501yg.C6922b f77802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f77803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.io.File f77804c;

    public C6347b(p501yg.C6922b r1, java.lang.String r2, java.io.File r3) {
            r0 = this;
            r0.<init>()
            r0.f77802a = r1
            if (r2 == 0) goto L16
            r0.f77803b = r2
            if (r3 == 0) goto Le
            r0.f77804c = r3
            return
        Le:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null reportFile"
            r0.<init>(r1)
            throw r0
        L16:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null sessionId"
            r0.<init>(r1)
            throw r0
    }

    @Override // p443vg.C
    public final p501yg.F a() {
            r0 = this;
            yg.b r0 = r0.f77802a
            return r0
    }

    @Override // p443vg.C
    public final java.io.File b() {
            r0 = this;
            java.io.File r0 = r0.f77804c
            return r0
    }

    @Override // p443vg.C
    public final java.lang.String c() {
            r0 = this;
            java.lang.String r0 = r0.f77803b
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L2d
        L3:
            boolean r0 = r3 instanceof p443vg.C
            if (r0 == 0) goto L2f
            vg.C r3 = (p443vg.C) r3
            yg.F r0 = r3.a()
            yg.b r1 = r2.f77802a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2f
            java.lang.String r0 = r2.f77803b
            java.lang.String r1 = r3.c()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L2f
            java.io.File r2 = r2.f77804c
            java.io.File r3 = r3.b()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L2f
        L2d:
            r2 = 1
            return r2
        L2f:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            yg.b r0 = r3.f77802a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            java.lang.String r2 = r3.f77803b
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            java.io.File r3 = r3.f77804c
            int r3 = r3.hashCode()
            r3 = r3 ^ r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CrashlyticsReportWithSessionId{report="
            r0.<init>(r1)
            yg.b r1 = r2.f77802a
            r0.append(r1)
            java.lang.String r1 = ", sessionId="
            r0.append(r1)
            java.lang.String r1 = r2.f77803b
            r0.append(r1)
            java.lang.String r1 = ", reportFile="
            r0.append(r1)
            java.io.File r2 = r2.f77804c
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
