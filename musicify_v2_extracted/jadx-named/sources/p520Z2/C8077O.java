package p520Z2;

import p480X2.InterfaceC7608k;
import p480X2.InterfaceC7616s;

/* JADX INFO: renamed from: Z2.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8077O implements InterfaceC7608k {

    /* JADX INFO: renamed from: a */
    public InterfaceC7616s f28062a = InterfaceC7616s.a.f25880a;

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: a */
    public final InterfaceC7616s mo10106a() {
        return this.f28062a;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: b */
    public final InterfaceC7608k mo10107b() {
        C8077O c8077o = new C8077O();
        c8077o.f28062a = this.f28062a;
        return c8077o;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: c */
    public final void mo10108c(InterfaceC7616s interfaceC7616s) {
        this.f28062a = interfaceC7616s;
    }
}
