package Nd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends Nd.e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f13384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f13385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.Set<Nd.e.b> f13386c;

    public c(long r1, long r3, java.util.Set r5) {
            r0 = this;
            r0.<init>()
            r0.f13384a = r1
            r0.f13385b = r3
            r0.f13386c = r5
            return
    }

    @Override // Nd.e.a
    public final long a() {
            r2 = this;
            long r0 = r2.f13384a
            return r0
    }

    @Override // Nd.e.a
    public final java.util.Set<Nd.e.b> b() {
            r0 = this;
            java.util.Set<Nd.e$b> r0 = r0.f13386c
            return r0
    }

    @Override // Nd.e.a
    public final long c() {
            r2 = this;
            long r0 = r2.f13385b
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r5 != r4) goto L3
            goto L29
        L3:
            boolean r0 = r5 instanceof Nd.e.a
            if (r0 == 0) goto L2b
            Nd.e$a r5 = (Nd.e.a) r5
            long r0 = r5.a()
            long r2 = r4.f13384a
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L2b
            long r0 = r4.f13385b
            long r2 = r5.c()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L2b
            java.util.Set<Nd.e$b> r4 = r4.f13386c
            java.util.Set r5 = r5.b()
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L2b
        L29:
            r4 = 1
            return r4
        L2b:
            r4 = 0
            return r4
    }

    public final int hashCode() {
            r7 = this;
            long r0 = r7.f13384a
            r2 = 32
            long r3 = r0 >>> r2
            long r0 = r0 ^ r3
            int r0 = (int) r0
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            long r3 = r7.f13385b
            long r5 = r3 >>> r2
            long r2 = r5 ^ r3
            int r2 = (int) r2
            r0 = r0 ^ r2
            int r0 = r0 * r1
            java.util.Set<Nd.e$b> r7 = r7.f13386c
            int r7 = r7.hashCode()
            r7 = r7 ^ r0
            return r7
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ConfigValue{delta="
            r0.<init>(r1)
            long r1 = r3.f13384a
            r0.append(r1)
            java.lang.String r1 = ", maxAllowedDelay="
            r0.append(r1)
            long r1 = r3.f13385b
            r0.append(r1)
            java.lang.String r1 = ", flags="
            r0.append(r1)
            java.util.Set<Nd.e$b> r3 = r3.f13386c
            r0.append(r3)
            java.lang.String r3 = "}"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
