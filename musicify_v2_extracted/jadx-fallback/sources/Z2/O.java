package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O implements X2.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public X2.s f27670a;

    public O() {
            r1 = this;
            r1.<init>()
            X2.s$a r0 = X2.s.a.f25535a
            r1.f27670a = r0
            return
    }

    @Override // X2.k
    public final X2.s a() {
            r0 = this;
            X2.s r0 = r0.f27670a
            return r0
    }

    @Override // X2.k
    public final X2.k b() {
            r1 = this;
            Z2.O r0 = new Z2.O
            r0.<init>()
            X2.s r1 = r1.f27670a
            r0.f27670a = r1
            return r0
    }

    @Override // X2.k
    public final void c(X2.s r1) {
            r0 = this;
            r0.f27670a = r1
            return
    }
}
