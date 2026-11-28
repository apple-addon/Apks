package Nd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends Nd.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Qd.a f13382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashMap f13383b;

    public b(Qd.a r1, java.util.HashMap r2) {
            r0 = this;
            r0.<init>()
            r0.f13382a = r1
            r0.f13383b = r2
            return
    }

    @Override // Nd.e
    public final Qd.a a() {
            r0 = this;
            Qd.a r0 = r0.f13382a
            return r0
    }

    @Override // Nd.e
    public final java.util.Map<Ed.e, Nd.e.a> c() {
            r0 = this;
            java.util.HashMap r0 = r0.f13383b
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L21
        L3:
            boolean r0 = r3 instanceof Nd.e
            if (r0 == 0) goto L23
            Nd.e r3 = (Nd.e) r3
            Qd.a r0 = r3.a()
            Qd.a r1 = r2.f13382a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L23
            java.util.HashMap r2 = r2.f13383b
            java.util.Map r3 = r3.c()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L23
        L21:
            r2 = 1
            return r2
        L23:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r2 = this;
            Qd.a r0 = r2.f13382a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            java.util.HashMap r2 = r2.f13383b
            int r2 = r2.hashCode()
            r2 = r2 ^ r0
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SchedulerConfig{clock="
            r0.<init>(r1)
            Qd.a r1 = r2.f13382a
            r0.append(r1)
            java.lang.String r1 = ", values="
            r0.append(r1)
            java.util.HashMap r2 = r2.f13383b
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
