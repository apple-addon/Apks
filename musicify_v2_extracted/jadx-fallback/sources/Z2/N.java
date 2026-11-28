package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N implements X2.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public X2.s f27667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p254m3.c f27668b;

    public N() {
            r1 = this;
            r1.<init>()
            X2.s$a r0 = X2.s.a.f25535a
            r1.f27667a = r0
            m3.c r0 = Z2.W0.f27691a
            r1.f27668b = r0
            return
    }

    @Override // X2.k
    public final X2.s a() {
            r0 = this;
            X2.s r0 = r0.f27667a
            return r0
    }

    @Override // X2.k
    public final X2.k b() {
            r2 = this;
            Z2.N r0 = new Z2.N
            r0.<init>()
            X2.s r1 = r2.f27667a
            r0.f27667a = r1
            m3.c r2 = r2.f27668b
            r0.f27668b = r2
            return r0
    }

    @Override // X2.k
    public final void c(X2.s r1) {
            r0 = this;
            r0.f27667a = r1
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EmittableCircularProgressIndicator(modifier="
            r0.<init>(r1)
            X2.s r1 = r2.f27667a
            r0.append(r1)
            java.lang.String r1 = ", color="
            r0.append(r1)
            m3.c r2 = r2.f27668b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
