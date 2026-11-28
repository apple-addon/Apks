package p520Z2;

import p480X2.InterfaceC7608k;
import p480X2.InterfaceC7616s;
import p759m3.C20571c;

/* JADX INFO: renamed from: Z2.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8075N implements InterfaceC7608k {

    /* JADX INFO: renamed from: a */
    public InterfaceC7616s f28059a = InterfaceC7616s.a.f25880a;

    /* JADX INFO: renamed from: b */
    public C20571c f28060b = C8093W0.f28083a;

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: a */
    public final InterfaceC7616s mo10106a() {
        return this.f28059a;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: b */
    public final InterfaceC7608k mo10107b() {
        C8075N c8075n = new C8075N();
        c8075n.f28059a = this.f28059a;
        c8075n.f28060b = this.f28060b;
        return c8075n;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: c */
    public final void mo10108c(InterfaceC7616s interfaceC7616s) {
        this.f28059a = interfaceC7616s;
    }

    public final String toString() {
        return "EmittableCircularProgressIndicator(modifier=" + this.f28059a + ", color=" + this.f28060b + ')';
    }
}
