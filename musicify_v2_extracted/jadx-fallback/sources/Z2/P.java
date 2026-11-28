package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P implements X2.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public X2.s f27672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p254m3.c f27673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p254m3.c f27674c;

    public P() {
            r1 = this;
            r1.<init>()
            X2.s$a r0 = X2.s.a.f25535a
            r1.f27672a = r0
            m3.c r0 = Z2.W0.f27691a
            r1.f27673b = r0
            m3.c r0 = Z2.W0.f27692b
            r1.f27674c = r0
            return
    }

    @Override // X2.k
    public final X2.s a() {
            r0 = this;
            X2.s r0 = r0.f27672a
            return r0
    }

    @Override // X2.k
    public final X2.k b() {
            r2 = this;
            Z2.P r0 = new Z2.P
            r0.<init>()
            X2.s r1 = r2.f27672a
            r0.f27672a = r1
            m3.c r1 = r2.f27673b
            r0.f27673b = r1
            m3.c r2 = r2.f27674c
            r0.f27674c = r2
            return r0
    }

    @Override // X2.k
    public final void c(X2.s r1) {
            r0 = this;
            r0.f27672a = r1
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EmittableLinearProgressIndicator(modifier="
            r0.<init>(r1)
            X2.s r1 = r2.f27672a
            r0.append(r1)
            java.lang.String r1 = ", progress=0.0, indeterminate=false, color="
            r0.append(r1)
            m3.c r1 = r2.f27673b
            r0.append(r1)
            java.lang.String r1 = ", backgroundColor="
            r0.append(r1)
            m3.c r2 = r2.f27674c
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
