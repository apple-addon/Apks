package p326pg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p326pg.u<?> f68588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f68589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f68590c;

    public k(int r1, int r2, java.lang.Class r3) {
            r0 = this;
            pg.u r3 = p326pg.u.a(r3)
            r0.<init>(r3, r1, r2)
            return
    }

    public k(p326pg.u<?> r2, int r3, int r4) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "Null dependency anInterface."
            p423ue.a.d(r2, r0)
            r1.f68588a = r2
            r1.f68589b = r3
            r1.f68590c = r4
            return
    }

    public static p326pg.k a(java.lang.Class<?> r3) {
            pg.k r0 = new pg.k
            r1 = 1
            r2 = 0
            r0.<init>(r1, r2, r3)
            return r0
    }

    public static p326pg.k b(p326pg.u<?> r3) {
            pg.k r0 = new pg.k
            r1 = 1
            r2 = 0
            r0.<init>(r3, r1, r2)
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof p326pg.k
            if (r0 == 0) goto L1e
            pg.k r3 = (p326pg.k) r3
            pg.u<?> r0 = r3.f68588a
            pg.u<?> r1 = r2.f68588a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1e
            int r0 = r2.f68589b
            int r1 = r3.f68589b
            if (r0 != r1) goto L1e
            int r2 = r2.f68590c
            int r3 = r3.f68590c
            if (r2 != r3) goto L1e
            r2 = 1
            return r2
        L1e:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            pg.u<?> r0 = r3.f68588a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            int r2 = r3.f68589b
            r0 = r0 ^ r2
            int r0 = r0 * r1
            int r3 = r3.f68590c
            r3 = r3 ^ r0
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Dependency{anInterface="
            r0.<init>(r1)
            pg.u<?> r1 = r3.f68588a
            r0.append(r1)
            java.lang.String r1 = ", type="
            r0.append(r1)
            int r1 = r3.f68589b
            r2 = 1
            if (r1 != r2) goto L19
            java.lang.String r1 = "required"
            goto L20
        L19:
            if (r1 != 0) goto L1e
            java.lang.String r1 = "optional"
            goto L20
        L1e:
            java.lang.String r1 = "set"
        L20:
            r0.append(r1)
            java.lang.String r1 = ", injection="
            r0.append(r1)
            int r3 = r3.f68590c
            if (r3 == 0) goto L43
            if (r3 == r2) goto L40
            r1 = 2
            if (r3 != r1) goto L34
            java.lang.String r3 = "deferred"
            goto L45
        L34:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            java.lang.String r1 = "Unsupported injection: "
            java.lang.String r3 = F9.c.a(r3, r1)
            r0.<init>(r3)
            throw r0
        L40:
            java.lang.String r3 = "provider"
            goto L45
        L43:
            java.lang.String r3 = "direct"
        L45:
            java.lang.String r1 = "}"
            java.lang.String r3 = J3.B.a(r0, r3, r1)
            return r3
    }
}
