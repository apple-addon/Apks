package Hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k extends Hd.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Hd.l f6268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f6269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ed.a f6270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ed.g<?, byte[]> f6271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ed.c f6272e;

    public k(Hd.l r1, java.lang.String r2, Ed.a r3, Ed.g r4, Ed.c r5) {
            r0 = this;
            r0.<init>()
            r0.f6268a = r1
            r0.f6269b = r2
            r0.f6270c = r3
            r0.f6271d = r4
            r0.f6272e = r5
            return
    }

    @Override // Hd.t
    public final Ed.c a() {
            r0 = this;
            Ed.c r0 = r0.f6272e
            return r0
    }

    @Override // Hd.t
    public final Ed.d<?> b() {
            r0 = this;
            Ed.a r0 = r0.f6270c
            return r0
    }

    @Override // Hd.t
    public final Ed.g<?, byte[]> c() {
            r0 = this;
            Ed.g<?, byte[]> r0 = r0.f6271d
            return r0
    }

    @Override // Hd.t
    public final Hd.u d() {
            r0 = this;
            Hd.l r0 = r0.f6268a
            return r0
    }

    @Override // Hd.t
    public final java.lang.String e() {
            r0 = this;
            java.lang.String r0 = r0.f6269b
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L45
        L3:
            boolean r0 = r3 instanceof Hd.t
            if (r0 == 0) goto L47
            Hd.t r3 = (Hd.t) r3
            Hd.u r0 = r3.d()
            Hd.l r1 = r2.f6268a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L47
            java.lang.String r0 = r2.f6269b
            java.lang.String r1 = r3.e()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L47
            Ed.a r0 = r2.f6270c
            Ed.d r1 = r3.b()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L47
            Ed.g<?, byte[]> r0 = r2.f6271d
            Ed.g r1 = r3.c()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L47
            Ed.c r2 = r2.f6272e
            Ed.c r3 = r3.a()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L47
        L45:
            r2 = 1
            return r2
        L47:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            Hd.l r0 = r3.f6268a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            java.lang.String r2 = r3.f6269b
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            Ed.a r2 = r3.f6270c
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            Ed.g<?, byte[]> r2 = r3.f6271d
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            Ed.c r3 = r3.f6272e
            int r3 = r3.hashCode()
            r3 = r3 ^ r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SendRequest{transportContext="
            r0.<init>(r1)
            Hd.l r1 = r2.f6268a
            r0.append(r1)
            java.lang.String r1 = ", transportName="
            r0.append(r1)
            java.lang.String r1 = r2.f6269b
            r0.append(r1)
            java.lang.String r1 = ", event="
            r0.append(r1)
            Ed.a r1 = r2.f6270c
            r0.append(r1)
            java.lang.String r1 = ", transformer="
            r0.append(r1)
            Ed.g<?, byte[]> r1 = r2.f6271d
            r0.append(r1)
            java.lang.String r1 = ", encoding="
            r0.append(r1)
            Ed.c r2 = r2.f6272e
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
