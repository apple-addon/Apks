package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q extends X2.m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public X2.s f27676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f27677e;

    @Override // X2.k
    public final X2.s a() {
        return this.f27676d;
    }

    @Override // X2.k
    public final X2.k b() {
        Q q2 = new Q();
        q2.f27676d = X2.s.a.f25535a;
        q2.f27677e = true;
        q2.f27676d = this.f27676d;
        q2.f27677e = this.f27677e;
        q2.f25532a = this.f25532a;
        q2.f25533b = this.f25533b;
        q2.f25534c = this.f25534c;
        return q2;
    }

    @Override // X2.k
    public final void c(X2.s sVar) {
        this.f27676d = sVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EmittableRadioButton(");
        sb2.append(this.f25532a);
        sb2.append(", modifier=");
        sb2.append(this.f27676d);
        sb2.append(", checked=false, enabled=");
        sb2.append(this.f27677e);
        sb2.append(", text=");
        sb2.append(this.f25532a);
        sb2.append(", style=");
        sb2.append(this.f25533b);
        sb2.append(", colors=null, maxLines=");
        return G8.m.b(this.f25534c, ", )", sb2);
    }
}
