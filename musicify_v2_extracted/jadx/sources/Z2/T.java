package Z2;

import J3.C1366x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T extends X2.m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public X2.s f27683d;

    @Override // X2.k
    public final X2.s a() {
        return this.f27683d;
    }

    @Override // X2.k
    public final X2.k b() {
        T t9 = new T();
        t9.f27683d = X2.s.a.f25535a;
        t9.f27683d = this.f27683d;
        t9.f25532a = this.f25532a;
        t9.f25533b = this.f25533b;
        t9.f25534c = this.f25534c;
        return t9;
    }

    @Override // X2.k
    public final void c(X2.s sVar) {
        this.f27683d = sVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EmittableSwitch(");
        sb2.append(this.f25532a);
        sb2.append(", modifier=");
        sb2.append(this.f27683d);
        sb2.append(", checked=false, style=");
        sb2.append(this.f25533b);
        sb2.append(", colors=null, maxLines=");
        return C1366x.d(sb2, this.f25534c, ')');
    }
}
