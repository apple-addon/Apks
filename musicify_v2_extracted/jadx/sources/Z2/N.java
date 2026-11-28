package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N implements X2.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public X2.s f27667a = X2.s.a.f25535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p254m3.c f27668b = W0.f27691a;

    @Override // X2.k
    public final X2.s a() {
        return this.f27667a;
    }

    @Override // X2.k
    public final X2.k b() {
        N n10 = new N();
        n10.f27667a = this.f27667a;
        n10.f27668b = this.f27668b;
        return n10;
    }

    @Override // X2.k
    public final void c(X2.s sVar) {
        this.f27667a = sVar;
    }

    public final String toString() {
        return "EmittableCircularProgressIndicator(modifier=" + this.f27667a + ", color=" + this.f27668b + ')';
    }
}
