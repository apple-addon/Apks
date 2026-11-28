package p501yg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends yg.F.e.d.a.b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f85574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f85575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f85576c;

    public q(java.lang.String r1, java.lang.String r2, long r3) {
            r0 = this;
            r0.<init>()
            r0.f85574a = r1
            r0.f85575b = r2
            r0.f85576c = r3
            return
    }

    @Override // yg.F.e.d.a.b.c
    public final long a() {
            r2 = this;
            long r0 = r2.f85576c
            return r0
    }

    @Override // yg.F.e.d.a.b.c
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = r0.f85575b
            return r0
    }

    @Override // yg.F.e.d.a.b.c
    public final java.lang.String c() {
            r0 = this;
            java.lang.String r0 = r0.f85574a
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L2b
        L3:
            boolean r0 = r3 instanceof yg.F.e.d.a.b.c
            if (r0 == 0) goto L2d
            yg.F$e$d$a$b$c r3 = (yg.F.e.d.a.b.c) r3
            java.lang.String r0 = r3.c()
            java.lang.String r1 = r2.f85574a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2d
            java.lang.String r0 = r2.f85575b
            java.lang.String r1 = r3.b()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L2d
            long r0 = r2.f85576c
            long r2 = r3.a()
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L2d
        L2b:
            r2 = 1
            return r2
        L2d:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r6 = this;
            java.lang.String r0 = r6.f85574a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            java.lang.String r2 = r6.f85575b
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            r1 = 32
            long r2 = r6.f85576c
            long r4 = r2 >>> r1
            long r1 = r4 ^ r2
            int r6 = (int) r1
            r6 = r6 ^ r0
            return r6
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Signal{name="
            r0.<init>(r1)
            java.lang.String r1 = r3.f85574a
            r0.append(r1)
            java.lang.String r1 = ", code="
            r0.append(r1)
            java.lang.String r1 = r3.f85575b
            r0.append(r1)
            java.lang.String r1 = ", address="
            r0.append(r1)
            long r1 = r3.f85576c
            java.lang.String r3 = "}"
            java.lang.String r3 = F9.k.b(r1, r3, r0)
            return r3
    }
}
