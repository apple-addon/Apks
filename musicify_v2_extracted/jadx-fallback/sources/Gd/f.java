package Gd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends Gd.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Gd.i f5362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Gd.p.a f5363b;

    public f(Gd.i r1, Gd.p.a r2) {
            r0 = this;
            r0.<init>()
            r0.f5362a = r1
            r0.f5363b = r2
            return
    }

    @Override // Gd.p
    public final Gd.s a() {
            r0 = this;
            Gd.i r0 = r0.f5362a
            return r0
    }

    @Override // Gd.p
    public final Gd.p.a b() {
            r0 = this;
            Gd.p$a r0 = r0.f5363b
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L33
        L3:
            boolean r0 = r3 instanceof Gd.p
            if (r0 == 0) goto L35
            Gd.p r3 = (Gd.p) r3
            Gd.i r0 = r2.f5362a
            if (r0 != 0) goto L14
            Gd.s r0 = r3.a()
            if (r0 != 0) goto L35
            goto L1e
        L14:
            Gd.s r1 = r3.a()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L35
        L1e:
            Gd.p$a r2 = r2.f5363b
            if (r2 != 0) goto L29
            Gd.p$a r2 = r3.b()
            if (r2 != 0) goto L35
            goto L33
        L29:
            Gd.p$a r3 = r3.b()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L35
        L33:
            r2 = 1
            return r2
        L35:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            Gd.i r1 = r3.f5362a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            r2 = 1000003(0xf4243, float:1.401303E-39)
            r1 = r1 ^ r2
            int r1 = r1 * r2
            Gd.p$a r3 = r3.f5363b
            if (r3 != 0) goto L15
            goto L19
        L15:
            int r0 = r3.hashCode()
        L19:
            r3 = r1 ^ r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ComplianceData{privacyContext="
            r0.<init>(r1)
            Gd.i r1 = r2.f5362a
            r0.append(r1)
            java.lang.String r1 = ", productIdOrigin="
            r0.append(r1)
            Gd.p$a r2 = r2.f5363b
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
