package Z2;

import J3.C1366x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M extends X2.m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public X2.s f27662d;

    @Override // X2.k
    public final X2.s a() {
        return this.f27662d;
    }

    @Override // X2.k
    public final X2.k b() {
        M m10 = new M();
        m10.f27662d = X2.s.a.f25535a;
        m10.f27662d = this.f27662d;
        m10.f25532a = this.f25532a;
        m10.f25533b = this.f25533b;
        m10.f25534c = this.f25534c;
        return m10;
    }

    @Override // X2.k
    public final void c(X2.s sVar) {
        this.f27662d = sVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EmittableCheckBox(modifier=");
        sb2.append(this.f27662d);
        sb2.append(", checked=false, text=");
        sb2.append(this.f25532a);
        sb2.append(", style=");
        sb2.append(this.f25533b);
        sb2.append(", colors=null, maxLines=");
        return C1366x.d(sb2, this.f25534c, ')');
    }
}
