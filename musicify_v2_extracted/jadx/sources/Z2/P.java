package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P implements X2.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public X2.s f27672a = X2.s.a.f25535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p254m3.c f27673b = W0.f27691a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p254m3.c f27674c = W0.f27692b;

    @Override // X2.k
    public final X2.s a() {
        return this.f27672a;
    }

    @Override // X2.k
    public final X2.k b() {
        P p8 = new P();
        p8.f27672a = this.f27672a;
        p8.f27673b = this.f27673b;
        p8.f27674c = this.f27674c;
        return p8;
    }

    @Override // X2.k
    public final void c(X2.s sVar) {
        this.f27672a = sVar;
    }

    public final String toString() {
        return "EmittableLinearProgressIndicator(modifier=" + this.f27672a + ", progress=0.0, indeterminate=false, color=" + this.f27673b + ", backgroundColor=" + this.f27674c + ')';
    }
}
