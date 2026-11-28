package p520Z2;

import p480X2.InterfaceC7608k;
import p480X2.InterfaceC7616s;
import p759m3.C20571c;

/* JADX INFO: renamed from: Z2.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8079P implements InterfaceC7608k {

    /* JADX INFO: renamed from: a */
    public InterfaceC7616s f28064a = InterfaceC7616s.a.f25880a;

    /* JADX INFO: renamed from: b */
    public C20571c f28065b = C8093W0.f28083a;

    /* JADX INFO: renamed from: c */
    public C20571c f28066c = C8093W0.f28084b;

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: a */
    public final InterfaceC7616s mo10106a() {
        return this.f28064a;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: b */
    public final InterfaceC7608k mo10107b() {
        C8079P c8079p = new C8079P();
        c8079p.f28064a = this.f28064a;
        c8079p.f28065b = this.f28065b;
        c8079p.f28066c = this.f28066c;
        return c8079p;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: c */
    public final void mo10108c(InterfaceC7616s interfaceC7616s) {
        this.f28064a = interfaceC7616s;
    }

    public final String toString() {
        return "EmittableLinearProgressIndicator(modifier=" + this.f28064a + ", progress=0.0, indeterminate=false, color=" + this.f28065b + ", backgroundColor=" + this.f28066c + ')';
    }
}
